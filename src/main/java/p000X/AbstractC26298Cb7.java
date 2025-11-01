package p000X;

import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;

/* renamed from: X.Cb7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26298Cb7 {
    public static void A00(C62112rg c62112rg, MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields) {
        String str;
        c62112rg.A7f(C18M.A00(32), "messenger_browser");
        c62112rg.A7f("page_id", messengerPlatformExtensibleShareContentFields.A0E);
        c62112rg.A7f("app_id", messengerPlatformExtensibleShareContentFields.A02);
        c62112rg.A7f("share_id", messengerPlatformExtensibleShareContentFields.A0F);
        switch (messengerPlatformExtensibleShareContentFields.A01.intValue()) {
            case 1:
                str = "SOURCE_SDK_SHARE";
                break;
            case 2:
                str = "SOURCE_MENU_SHARE";
                break;
            case 3:
                str = "SOURCE_CTA_EXTENSIBLE_SHARE";
                break;
            case 4:
                str = "SOURCE_M_SUGGESTION_SHARE";
                break;
            case 5:
                str = "SOURCE_ANDROID_NATIVE_SHARE";
                break;
            default:
                str = "SOURCE_ANDROID_SDK_SHARE";
                break;
        }
        c62112rg.A7f("trigger", str);
    }
}
