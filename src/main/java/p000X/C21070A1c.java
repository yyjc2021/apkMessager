package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.publicchats.messageaspage.voiceswitch.MessageAsPageDisclosureBottomsheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.orca.R$style.C01942;
import com.facebook.prefs.shared.FbSharedPreferences;
import redex.C$StoreFenceHelper;

/* renamed from: X.A1c, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21070A1c {
    public static final C21070A1c A02 = new C21070A1c();
    public static final C273418w A01 = C273518x.A00(69438);
    public static final C273418w A00 = C273318u.A00(163894);

    public final void A00(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, C194959Hk c194959Hk, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 3);
        if (AbstractC31971Xk.A00(context)) {
            ((C93834aM) AbstractC272018e.A07(context, 67082)).A03(view, migColorScheme, AbstractC165627oS.A14(context, c194959Hk.A01, c194959Hk.A00 ? 2132035328 : 2132025695));
            return;
        }
        if (c194959Hk.A03) {
            C0M4 c0m4 = A01.A00;
            C209339xO c209339xO = (C209339xO) c0m4.get();
            if (!c209339xO.A01) {
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c209339xO.A02);
                C28051Cd c28051Cd = C1DM.A1H;
                if (!fbSharedPreferencesA0B.Ac7(c28051Cd, false)) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    String str = c194959Hk.A01;
                    String str2 = c194959Hk.A02;
                    C24750yX.A0G(str, 0);
                    MessageAsPageDisclosureBottomsheet messageAsPageDisclosureBottomsheet = new MessageAsPageDisclosureBottomsheet();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("thread_image_url", str2);
                    bundleA0G.putString("profile_name", str);
                    messageAsPageDisclosureBottomsheet.setArguments(bundleA0G);
                    messageAsPageDisclosureBottomsheet.A0x(c0x0, "VoiceSwitchDisclosureBottomsheet");
                    C18P.A14(((C209339xO) c0m4.get()).A02.A00, c28051Cd, true);
                    return;
                }
            }
        }
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        boolean z = c194959Hk.A00;
        String str3 = c194959Hk.A01;
        String str4 = c194959Hk.A02;
        C24750yX.A0G(str3, 4);
        C9LJ c9lj = new C9LJ();
        c9lj.A00 = fbUserSession;
        c9lj.A01 = migColorScheme;
        c9lj.A04 = z;
        c9lj.A02 = str3;
        c9lj.A03 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c9lj);
        C57336Sla c57336SlaA00 = ((C58420TEo) C273418w.A0D(A00)).A00(lithoView, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS);
        c57336SlaA00.A00 = C01942._name_removed__res_0x7f1f00e4;
        c57336SlaA00.A02 = new A8E(c57336SlaA00, 1);
        c57336SlaA00.A03();
    }
}
