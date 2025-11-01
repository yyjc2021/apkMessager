package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.RestrictNuxFragment;
import com.facebook.user.model.User;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C4Q extends EDI {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public E8N A03;
    public User A04;
    public boolean A05;

    public C4Q() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C4Q c4q, User user) {
        boolean z;
        c4q.A04 = user;
        RestrictNuxFragment restrictNuxFragment = (RestrictNuxFragment) c4q.A04();
        if (user != null) {
            z = c4q.A05;
        }
        FbUserSession fbUserSession = c4q.A01;
        C24750yX.A0G(fbUserSession, 2);
        CVW cvw = (CVW) restrictNuxFragment.A02.getValue();
        boolean z2 = restrictNuxFragment.requireArguments().getBoolean("args_link_to_privacy_settings");
        LithoView lithoView = cvw.A05;
        String str = "lithoView";
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            BuI buI = new BuI();
            BY4 by4 = new BY4(buI, c41681s6, 0, 0);
            str = "onUpListener";
            by4.A03 = new String[]{"colorScheme", "confirmClickListener", "content", "fbUserSession", "linkToPrivacySettings", "onUpListener", "privacySettingsClickListener", "showTitleBar"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(8);
            by4.A02 = bitSetA1D;
            by4.A01 = buI;
            by4.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            by4.A2E(true);
            by4.A01.A04 = AbstractC165627oS.A0o(cvw.A03);
            by4.A02.set(0);
            CVA cva = (CVA) C273418w.A0D(cvw.A04);
            BuI buI2 = by4.A01;
            buI2.A03 = cva;
            BitSet bitSet = by4.A02;
            bitSet.set(2);
            buI2.A06 = user;
            buI2.A08 = z;
            bitSet.set(7);
            buI2.A07 = z2;
            bitSet.set(4);
            InterfaceC36401HRb interfaceC36401HRb = cvw.A06;
            if (interfaceC36401HRb != null) {
                buI2.A05 = interfaceC36401HRb;
                bitSet.set(5);
                View.OnClickListener onClickListener = cvw.A00;
                if (onClickListener == null) {
                    str = "confirmClickListener";
                } else {
                    buI2.A00 = onClickListener;
                    bitSet.set(1);
                    View.OnClickListener onClickListener2 = cvw.A01;
                    if (onClickListener2 != null) {
                        buI2.A01 = onClickListener2;
                        bitSet.set(6);
                        buI2.A02 = fbUserSession;
                        bitSet.set(3);
                        AbstractC88894Cm.A05(bitSet, by4.A03, 8);
                        by4.A0D();
                        lithoView.A10(by4.A01);
                        return;
                    }
                    str = "privacySettingsClickListener";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static void A01(C4Q c4q, boolean z) {
        E8N e8n = c4q.A03;
        if (e8n != null) {
            e8n.C17(z);
        }
        C09Z c09z = (C09Z) c4q.A04();
        if (c09z.mDialog != null || c09z.getParentFragmentManager().A0a("restrict_nux_fragment") == null) {
            c09z.A0z();
            return;
        }
        InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(c09z);
        if (interfaceC875145mA0J.Baj()) {
            interfaceC875145mA0J.Coh("restrict_nux_fragment");
        }
    }
}
