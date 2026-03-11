package com.example.myapplicationoh.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.myapplicationoh.screens.AdminDashboardScreen
import com.example.myapplicationoh.screens.AdminIssueDetailScreen
import com.example.myapplicationoh.screens.AdminLoginScreen
import com.example.myapplicationoh.screens.BookSpaceScreen
import com.example.myapplicationoh.screens.BookingConfirmedScreen
import com.example.myapplicationoh.screens.BookingFailedScreen
import com.example.myapplicationoh.screens.HomeScreen
import com.example.myapplicationoh.screens.IssueReportedScreen
import com.example.myapplicationoh.screens.LoginScreen
import com.example.myapplicationoh.screens.MyBookingsScreen
import com.example.myapplicationoh.screens.MyIssuesScreen
import com.example.myapplicationoh.screens.ReportIssueScreen
import com.example.myapplicationoh.viewmodel.AdminViewModel
import com.example.myapplicationoh.viewmodel.AuthViewModel
import com.example.myapplicationoh.viewmodel.BookingViewModel
import com.example.myapplicationoh.viewmodel.IssueViewModel


@Composable
fun OfficeHubNavGraph(navController: NavHostController) {
    val authViewModel: AuthViewModel = viewModel()
    val bookingViewModel: BookingViewModel = viewModel()
    val issueViewModel: IssueViewModel = viewModel()
    val adminViewModel: AdminViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.LOGIN) {

        composable(Routes.LOGIN) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onAdminPortal = { navController.navigate(Routes.ADMIN_LOGIN) }
            )
        }

        composable(Routes.ADMIN_LOGIN) {
            AdminLoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.ADMIN_DASHBOARD) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                viewModel = authViewModel,
                bookingViewModel = bookingViewModel,
                onBookSpace = { navController.navigate(Routes.BOOK_SPACE) },
                onReportIssue = { navController.navigate(Routes.REPORT_ISSUE) },
                onMyBookings = { navController.navigate(Routes.MY_BOOKINGS) },
                onMyIssues = { navController.navigate(Routes.MY_ISSUES) },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0)
                    }
                }

            )
        }

        composable(Routes.BOOK_SPACE) {
            BookSpaceScreen(
                viewModel = bookingViewModel,
                onBack = { navController.popBackStack() },
                onBookingConfirmed = { ref -> navController.navigate(Routes.bookingConfirmed(ref)) },
                onBookingFailed = { navController.navigate(Routes.BOOKING_FAILED) }
            )
        }

        composable(
            route = Routes.BOOKING_CONFIRMED,
            arguments = listOf(navArgument("bookingRef") { type = NavType.StringType })
        ) { backStackEntry ->
            val ref = backStackEntry.arguments?.getString("bookingRef") ?: ""
            BookingConfirmedScreen(
                bookingRef = ref,
                viewModel = bookingViewModel,
                onBackToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
                onViewBookings = { navController.navigate(Routes.MY_BOOKINGS) }
            )
        }

        composable(Routes.BOOKING_FAILED) {
            BookingFailedScreen(
                onTryAnotherSlot = { navController.popBackStack(Routes.BOOK_SPACE, false) },
                onBackToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.MY_BOOKINGS) {
            MyBookingsScreen(
                viewModel = bookingViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.MY_ISSUES) {
            MyIssuesScreen(
                viewModel = issueViewModel,
                onBack = { navController.popBackStack() },
                onAddIssue = { navController.navigate(Routes.REPORT_ISSUE) }
            )
        }

        composable(Routes.REPORT_ISSUE) {
            ReportIssueScreen(
                viewModel = issueViewModel,
                onBack = { navController.popBackStack() },
                onIssueSubmitted = { ref -> navController.navigate(Routes.issueReported(ref)) }
            )
        }

        composable(
            route = Routes.ISSUE_REPORTED,
            arguments = listOf(navArgument("issueRef") { type = NavType.StringType })
        ) { backStackEntry ->
            val ref = backStackEntry.arguments?.getString("issueRef") ?: ""
            IssueReportedScreen(
                issueRef = ref,
                viewModel = issueViewModel,
                onBackToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.ADMIN_DASHBOARD) {
            AdminDashboardScreen(
                viewModel = adminViewModel,
                onIssueClick = { issueId -> navController.navigate(Routes.adminIssueDetail(issueId)) },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable(
            route = Routes.ADMIN_ISSUE_DETAIL,
            arguments = listOf(navArgument("issueId") { type = NavType.StringType })
        ) { backStackEntry ->
            val issueId = backStackEntry.arguments?.getString("issueId") ?: ""
            AdminIssueDetailScreen(
                issueId = issueId,
                viewModel = adminViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}