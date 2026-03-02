package org.delcom.pam_p4_ifs23034.helper

class ConstHelper {
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Plants(path = "plants"),
        PlantsAdd(path = "plants/add"),
        PlantsDetail(path = "plants/{plantId}"),
        PlantsEdit(path = "plants/{plantId}/edit"),

        // Spice routes
        Spices(path = "spices"),
        SpicesAdd(path = "spices/add"),
        SpicesDetail(path = "spices/{spiceId}"),
        SpicesEdit(path = "spices/{spiceId}/edit"),
    }
}