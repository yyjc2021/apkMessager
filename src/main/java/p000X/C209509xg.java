package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import redex.C$StoreFenceHelper;

/* renamed from: X.9xg */
/* loaded from: classes5.dex */
public final class C209509xg {
    public int A00;
    public Context A01;
    public Intent A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public boolean A0D;

    public static final void A00(C209509xg c209509xg, String str) {
        C273418w.A0G(c209509xg.A0C);
        C8NV c8nv = ((C185708oI) C272118f.A01(67696)).A00;
        if (c8nv == null) {
            C78343kV.A03.A06("RsysScreenShareLauncher", "ScreenShareController is null", new Object[0]);
            return;
        }
        AbstractC79973nY.A02(str).A00.invoke(new C23961BSy(true, 12));
        C273418w.A0G(c209509xg.A0B);
        Context context = c209509xg.A01;
        C24750yX.A0B(context);
        int i = c209509xg.A00;
        Intent intent = c209509xg.A02;
        C9s0 c9s0 = new C9s0(c209509xg, str);
        C200679fZ c200679fZ = new C200679fZ();
        c200679fZ.A01 = context;
        c200679fZ.A00 = i;
        c200679fZ.A02 = intent;
        c200679fZ.A08 = c9s0;
        C273418w c273418wA01 = C273318u.A01(context, 65552);
        c200679fZ.A07 = c273418wA01;
        AAT aat = new AAT(c200679fZ);
        c200679fZ.A03 = aat;
        c200679fZ.A06 = C273318u.A00(147619);
        c200679fZ.A05 = C273318u.A00(69077);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c273418wA01);
        C273418w.A0G(c200679fZ.A06);
        AHX ahx = (AHX) C273418w.A0D(c200679fZ.A05);
        C18O.A1M(fbUserSessionA04, 1, ahx);
        C21154AAk c21154AAk = new C21154AAk();
        c21154AAk.A01 = fbUserSessionA04;
        c21154AAk.A00 = context;
        InterfaceC22300AjN interfaceC22300AjN = (InterfaceC22300AjN) C273318u.A05(context, 66496);
        c21154AAk.A02 = interfaceC22300AjN;
        interfaceC22300AjN.D4F(aat);
        interfaceC22300AjN.D1C(ahx);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c200679fZ.A04 = c21154AAk;
        c21154AAk.D0y(str);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8nv.A01 = c200679fZ;
        if (Build.VERSION.SDK_INT < 34) {
            c209509xg.A01();
        }
    }

    public void A01() {
        C273418w.A0G(this.A0A);
        ScreenShareApi screenShareApiA00 = C209909yl.A00();
        if (screenShareApiA00 == null) {
            C78343kV.A03.A06("RsysScreenShareLauncher", "ScreenShareApi is null", new Object[0]);
            return;
        }
        AbstractC165607oQ.A1T(C78343kV.A03, "RsysScreenShareLauncher", "Enabling screensharing in rsys");
        C273418w.A0E(this.A06).execute(new ASC(screenShareApiA00, true));
        C8Pz c8Pz = (C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(this.A09));
        c8Pz.A01 = C273418w.A01(c8Pz.A06);
        C0M4 c0m4 = c8Pz.A08.A00;
        ((C199409bR) c0m4.get()).A00 = null;
        c8Pz.A02 = null;
        C8Pz.A00(c8Pz).A04(c8Pz.A04, "screen_sharing_mode_start", "SCREEN_SHARING");
        C199409bR c199409bR = (C199409bR) c0m4.get();
        String strA0e = c199409bR.A00;
        if (strA0e == null) {
            strA0e = C18O.A0e();
            c199409bR.A00 = strA0e;
        }
        C8Pz.A01(c8Pz, "session_start", null, strA0e, null, -1L);
        AbstractC165627oS.A0d(this.A04).DAQ(5);
    }

    public void A02(String str, Integer num) {
        C24750yX.A0G(num, 1);
        C273418w.A0G(this.A0A);
        ScreenShareApi screenShareApiA00 = C209909yl.A00();
        if (screenShareApiA00 != null) {
            ((C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(this.A09))).A02 = num;
            C273418w.A0E(this.A06).execute(new ASC(screenShareApiA00, false));
            InterfaceC22286Aj6 interfaceC22286Aj6 = ((C8GR) AbstractC165627oS.A0d(this.A04)).A08;
            if (interfaceC22286Aj6 != null && interfaceC22286Aj6.getType() == 5) {
                AbstractC165627oS.A0d(this.A04).Crs("none");
            }
            AbstractC79973nY.A01(null, str, false).A00.invoke(new C23961BSy(false, 12));
            if (!this.A0D) {
                ((C8GQ) C273418w.A0D(this.A05)).A03(null, null, "ScreenSharingLauncherControllerRsysImpl_switch_to_camera", false, false);
            }
        }
        this.A0D = false;
    }
}
