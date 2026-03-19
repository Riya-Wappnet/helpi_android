package com.example.helpiandroid.ui.navigation

object Routes {

    // ── Auth ─────────────────────────────────────────────────────────────────
    const val LOGIN = "login"
    const val REGISTER = "register"

    // ── Bottom Nav Shell ─────────────────────────────────────────────────────
    const val BOTTOMBAR = "bottombar"

    // ── Tab roots (must match BottomNavItems routes) ─────────────────────────
    const val HOME = "home"
    const val CATEGORIES = "categories"
    const val BOOKINGS = "bookings"
    const val CART = "cart"
    const val PROFILE = "profile"

    // ── Sub-screens ───────────────────────────────────────────────────────────
    const val SERVICE_DETAIL = "service_detail/{serviceId}"
    const val CATEGORY_DETAIL = "category_detail/{categoryId}"
    const val BOOKING_DETAIL = "booking_detail/{bookingId}"

    // ── Helpers to build routes with args ─────────────────────────────────────
    fun serviceDetail(serviceId: String) = "service_detail/$serviceId"
    fun categoryDetail(categoryId: String) = "category_detail/$categoryId"
    fun bookingDetail(bookingId: String) = "booking_detail/$bookingId"
}