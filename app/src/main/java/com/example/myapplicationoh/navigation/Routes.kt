package com.example.myapplicationoh.navigation


object Routes {
    const val LOGIN = "login"
    const val ADMIN_LOGIN = "admin_login"
    const val HOME = "home"
    const val BOOK_SPACE = "book_space"
    const val BOOKING_CONFIRMED = "booking_confirmed/{bookingRef}"
    const val BOOKING_FAILED = "booking_failed"
    const val MY_BOOKINGS = "my_bookings"
    const val MY_ISSUES = "my_issues"
    const val REPORT_ISSUE = "report_issue"
    const val ISSUE_REPORTED = "issue_reported/{issueRef}"
    const val ADMIN_DASHBOARD = "admin_dashboard"
    const val ADMIN_ISSUE_DETAIL = "admin_issue_detail/{issueId}"

    fun bookingConfirmed(ref: String) = "booking_confirmed/$ref"
    fun issueReported(ref: String) = "issue_reported/$ref"
    fun adminIssueDetail(issueId: String) = "admin_issue_detail/$issueId"
}