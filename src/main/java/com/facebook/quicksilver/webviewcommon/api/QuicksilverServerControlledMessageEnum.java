package com.facebook.quicksilver.webviewcommon.api;

import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes9.dex */
public abstract class QuicksilverServerControlledMessageEnum {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "registerscreenshotprovider";
            case 1:
                return "requestscreenshot";
            case 2:
                return "gameswitch";
            case 3:
                return "subscribebotasync";
            case 4:
                return "cancreateshortcutasync";
            case 5:
                return "createshortcutasync";
            case 6:
                return "cameraloadeffectasync";
            case 7:
                return "camerashoweffectasync";
            case 8:
                return "navigatetocamerawitheffectasync";
            case 9:
                return "loadbanneradasync";
            case 10:
                return "hidebanneradasync";
            case 11:
                return "getinterstitialadasync";
            case 12:
                return "getrewardedvideoasync";
            case 13:
                return "getrewardedinterstitialasync";
            case 14:
                return "loadadasync";
            case 15:
                return "showadasync";
            case 16:
                return "paymentsfetchcatalogasync";
            case 17:
                return "paymentsfetchpurchasesasync";
            case 18:
                return "paymentspurchaseasync";
            case 19:
                return "paymentsconsumepurchaseasync";
            case 20:
                return "authorizeasync";
            case 21:
                return "setclipboardtextasync";
            case 22:
                return "getclipboardtextasync";
            case 23:
                return "createcontextcardasync";
            case 24:
                return "createbottomsheetasync";
            case 25:
                return "dismissbottomsheetasync";
            case 26:
                return "showtoastasync";
            case 27:
                return "openurlasync";
            case 28:
                return "createplayertabasync";
            case 29:
                return "plugingamebottomsheetcreateasync";
            case 30:
                return "plugingamebottomsheetdismissasync";
            case 31:
                return "plugingamebottomsheetsendmessageasync";
            case 32:
                return "createsplitscreenbottomsheetasync";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "dismisssplitscreenbottomsheetasync";
            case 34:
                return "plugineventupdatesubscriptionasync";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "fbgcomponentreplace";
            case 36:
                return "createchatmessageasync";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "requeststarsendasync";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "pluginqueryasync";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "plugingetcontentidasync";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "createcontextualelementasync";
            default:
                return "quit";
        }
    }
}
