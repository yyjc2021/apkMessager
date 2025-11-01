package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.nativepagereply.shortcuts.creation.BusinessInboxShortcutCreator$ShortcutMadeIntentReceiver;
import com.facebook.messaging.nativepagereply.shortcuts.router.HomeScreenShortcutRouterActivity;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashMap;

/* renamed from: X.GIv */
/* loaded from: classes7.dex */
public final class C34339GIv {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;

    public static void A00(Context context, C34339GIv c34339GIv, Integer num, String str, String str2) throws Resources.NotFoundException {
        String str3;
        int iAtr;
        if (A01(c34339GIv)) {
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c34339GIv.A01);
            C28051Cd c28051Cd = C30721Ph.A02;
            int iAtr2 = fbSharedPreferencesA0Q.Atr(AbstractC1083156q.A00(str, false), 0);
            if (num == C0RG.A0C && (!C121695oB.A01((ShortcutManager) context.getSystemService(ShortcutManager.class), AbstractC10760Rg.A0Z("BusinessInboxShortcut", str)) || (iAtr = C18N.A0Q(((C33841Fwj) c34339GIv.A00.get()).A00).Atr(C18N.A0S(C23A.A0P, str), -1)) == -1 || iAtr == iAtr2)) {
                return;
            }
            MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) c34339GIv.A03.get()).AX5(str);
            if (messengerAccountInfoAX5 == null || (str3 = messengerAccountInfoAX5.A05) == null) {
                C18960nH.A0G("BusinessInboxShortcutCreator", "Invalid page id provided for shortcut creation");
                return;
            }
            Intent intentA0E = C18N.A0E(context, HomeScreenShortcutRouterActivity.class);
            intentA0E.putExtra("EXTRA_TARGET_ACCOUNT_ID", str);
            intentA0E.putExtra("EXTRA_OWNER_ACCOUNT_ID", str2);
            String str4 = messengerAccountInfoAX5.A06;
            Uri uriA04 = null;
            if (str4 != null) {
                try {
                    uriA04 = C0C4.A04(str4);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            Drawable drawable = context.getResources().getDrawable(C01892.msgr_ic_messenger_user_badge_material_borderless);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("shortcut_receiver_page_id", str);
            C121695oB c121695oB = (C121695oB) c34339GIv.A02.get();
            Integer num2 = C0RG.A00;
            String strValueOf = (iAtr2 == 0 || !((C2AO) c34339GIv.A04.get()).A07()) ? null : String.valueOf(iAtr2);
            String strA0Z = AbstractC10760Rg.A0Z("BusinessInboxShortcut", str);
            FbUserSession fbUserSessionA0F = ECI.A0F(c121695oB.A00);
            if (uriA04 == null) {
                c121695oB.A06(intentA0E, c121695oB.A05(num2, strValueOf), drawable, BusinessInboxShortcutCreator$ShortcutMadeIntentReceiver.class, num, str3, "com.facebook.messaging.nativepagereply.shortcuts.creation.CREATE_SHORTCUT", strA0Z, mapA0w, true);
            } else {
                ((C2DT) c121695oB.A03.get()).A09(C2CD.A00(uriA04), C121695oB.A06).DDv(new C31708Er9(intentA0E, drawable, fbUserSessionA0F, c121695oB, num2, num, str3, strValueOf, strA0Z, mapA0w), C18N.A14(c121695oB.A05));
            }
            C48c c48cA0V = C18P.A0V(((C33841Fwj) c34339GIv.A00.get()).A00);
            c48cA0V.Ck8(C18N.A0S(C23A.A0P, str), iAtr2);
            c48cA0V.commit();
        }
    }

    public static boolean A01(C34339GIv c34339GIv) {
        ShortcutManager shortcutManager = (ShortcutManager) ((C121695oB) c34339GIv.A02.get()).A01.getSystemService(ShortcutManager.class);
        return (shortcutManager == null || !shortcutManager.isRequestPinShortcutSupported() || shortcutManager.isRateLimitingActive()) ? false : true;
    }
}
