package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$style.C01942;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.55T, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55T implements C45K {
    public InterfaceC879347t A00;
    public final C0M4 A01;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C02P A0E;
    public final C0M4 A0F;
    public final C0M4 A08 = C271818c.A00(16825);
    public final C0M4 A02 = C271818c.A00(98397);

    public C55T() {
        C271818c c271818cA00 = C271818c.A00(115157);
        this.A09 = c271818cA00;
        this.A03 = C271818c.A00(16691);
        this.A0A = C271818c.A00(49602);
        this.A01 = C271818c.A00(115158);
        this.A07 = C271918d.A00(148496);
        this.A05 = C271818c.A00(16494);
        this.A0F = C271918d.A00(16396);
        this.A0D = C271918d.A00(65997);
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A04 = c273418wA0b;
        this.A0C = C271818c.A00(16676);
        this.A06 = C271818c.A00(115176);
        this.A0B = C271818c.A00(115155);
        this.A0E = (C02P) AbstractC93734aB.A11();
        if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c273418wA0b), 36311277022284763L)) {
            return;
        }
        ((C55U) c271818cA00.get()).A02.add(this);
        AbstractC93764aE.A0g();
        this.A00 = new InterfaceC879347t() { // from class: X.55V
            @Override // p000X.InterfaceC879347t
            public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
            }

            @Override // p000X.InterfaceC879347t
            public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) {
                C55T c55t = this.A00;
                if (((ZeroBalancePingController) c55t.A08.get()).A08(fbUserSession) && c1o2 == C1O2.NORMAL) {
                    FbInjector.A00();
                    ((C55U) c55t.A09.get()).A01(fbUserSession);
                }
            }
        };
        ((C41771sF) C272118f.A01(16702)).A0M(this.A00);
    }

    public static void A00(C55T c55t, String str, int i) {
        View viewFindViewById;
        Activity activityA0C = AbstractC93754aD.A0C(c55t.A02);
        if (activityA0C == null || (viewFindViewById = activityA0C.findViewById(R.id.content)) == null) {
            return;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(activityA0C, C01942._name_removed__res_0x7f1f04b2);
        C24750yX.A0G(str, 2);
        Resources resources = viewFindViewById.getResources();
        C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(contextThemeWrapper, viewFindViewById, str, -2);
        c40986JaGA00.A04(resources.getColor(C01872._name_removed__res_0x7f180003));
        c40986JaGA00.A02(resources.getColor(i));
        c40986JaGA00.A05(new ViewOnClickListenerC42233Jzq(c40986JaGA00, c55t, 2), 2132029486);
        c40986JaGA00.A01();
    }

    public void A01(Activity activity, FbUserSession fbUserSession, C39296IlU c39296IlU) {
        c39296IlU.BiQ(c39296IlU.A08);
        AbstractC93734aB.A0I(this.A0F).post(new KVW(c39296IlU, this));
        A00(this, ((ZeroCmsUtil) this.A0A.get()).A04(fbUserSession, AbstractC36434HSp.A00(431), activity.getString(2132018930)), C01872._name_removed__res_0x7f18000c);
    }

    public void A02(Activity activity, boolean z) {
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(activity);
        if (((InterfaceC76493fQ) this.A0C.get()).D8b(fbUserSessionA0N)) {
            C41704Jm7 c41704Jm7 = (C41704Jm7) this.A01.get();
            synchronized (c41704Jm7) {
                DialogC39083Ifu dialogC39083Ifu = new DialogC39083Ifu(activity);
                ((AbstractDialogC37018HhD) dialogC39083Ifu).A00 = true;
                ((AbstractDialogC37018HhD) dialogC39083Ifu).A02 = false;
                ((AbstractDialogC37018HhD) dialogC39083Ifu).A01 = false;
                dialogC39083Ifu.A01 = C271818c.A00(16702);
                dialogC39083Ifu.A00 = fbUserSessionA0N;
                dialogC39083Ifu.A02 = new C27801Bb(activity, 132043);
                C41681s6 c41681s6 = new C41681s6(dialogC39083Ifu.getContext());
                IU5 iu5 = new IU5();
                C7KY c7ky = new C7KY(iu5, c41681s6, 0, 0);
                String[] strArr = {"fbUserSession", "hasBalance", "listener"};
                c7ky.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                c7ky.A02 = bitSetA1D;
                c7ky.A01 = iu5;
                c7ky.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                iu5.A00 = fbUserSessionA0N;
                bitSetA1D.set(0);
                iu5.A02 = z;
                bitSetA1D.set(1);
                iu5.A01 = dialogC39083Ifu;
                AbstractC93744aC.A1G(c7ky, bitSetA1D, strArr, 2, 3);
                dialogC39083Ifu.setContentView(LithoView.A04(c41681s6, ComponentTree.A01(c7ky.A01, c41681s6).A00()));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41704Jm7.A00 = dialogC39083Ifu;
                dialogC39083Ifu.setCancelable(false);
                dialogC39083Ifu.show();
            }
        }
    }

    public void A03(FbUserSession fbUserSession, C39296IlU c39296IlU) {
        C0M4 c0m4 = this.A03;
        if ((AbstractC93734aB.A0t(c0m4).A05(C18M.A00(187)) && C18N.A1X(C18N.A0N(this.A04), 36310632777647036L)) || AbstractC93734aB.A0t(c0m4).A05("external_zbd")) {
            c39296IlU.ARE("zero_balance_auto_switch_disabled");
            return;
        }
        c39296IlU.BiQ("should_show_zbd_dialog");
        c39296IlU.BiQ("zero_balance_dialog_flow_start");
        C41704Jm7 c41704Jm7 = (C41704Jm7) this.A01.get();
        synchronized (c41704Jm7) {
            C0M4 c0m42 = c41704Jm7.A04;
            Activity activityA0C = AbstractC93754aD.A0C(c0m42);
            if (activityA0C == null) {
                c39296IlU.ATB(AbstractC44809L6o.A00(96), null);
            } else {
                c39296IlU.BiQ("check_if_new_res_expired");
                if (((InterfaceC76493fQ) c41704Jm7.A0A.get()).D8b(fbUserSession)) {
                    c39296IlU.ARE("new_res_expiration_blocked_dialog");
                } else {
                    AbstractC93734aB.A0S(c0m42).A0M(c39296IlU, AbstractC41811sK.A00(C0RG.A0I));
                    if (C18N.A1X(C1CO.A08(), 36310632776205239L)) {
                        c0m42.get();
                        activityA0C.getApplicationContext();
                    }
                    activityA0C.runOnUiThread(new KY9(activityA0C, new K9R(c41704Jm7), c39296IlU, c41704Jm7));
                }
            }
        }
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        Activity activityA0C;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        if ((AbstractC93734aB.A0t(this.A03).A05("freemium_models") && C18N.A1X(C1CO.A03(), 72341998182539383L)) || this.A0E == C02P.A0Q) {
            return;
        }
        boolean zEquals = enumC57432hl.equals(EnumC57432hl.FULL_BALANCE);
        if (str.equals(C18M.A00(2209)) || str.equals(C18M.A00(2208)) || (activityA0C = AbstractC93754aD.A0C(this.A02)) == null || !C18N.A1X(C18N.A0N(this.A04), 36314244840497329L)) {
            return;
        }
        activityA0C.runOnUiThread(new KZ4(activityA0C, fbUserSessionA0N, this, str, zEquals));
    }
}
