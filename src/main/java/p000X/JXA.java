package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JXA {
    public Context A00;
    public Handler A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public Runnable A06;
    public boolean A07;

    public static final boolean A00(JXA jxa) {
        PackageManager packageManager = jxa.A00.getPackageManager();
        C24750yX.A0C(packageManager);
        boolean zA00 = NBT.A00(packageManager);
        C273418w c273418w = jxa.A04;
        if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c273418w), 18311743390374850L) || C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c273418w), 18310678238746709L) || zA00) {
            return false;
        }
        return !((C1E2) AbstractC272018e.A05(67710)).A02() || C18N.A1X((InterfaceC88924Cq) C273418w.A0D(jxa.A04), 18310678238550098L);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession, String str) {
        boolean z;
        String strA00;
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0C(this.A05).markerAnnotate(896612552, AbstractC56223RyW.A00(3), str);
        C273418w.A0C(this.A05).markerPoint(896612552, "launching_native_login_screen_start");
        Context context = this.A00;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            C273418w.A0C(this.A05).markerAnnotate(896612552, "activity_status", activity.isFinishing() ? "finishing" : activity.isDestroyed() ? "destroyed" : !activity.hasWindowFocus() ? "backgrounded" : "normal");
        }
        if (!C18N.A1X((InterfaceC88924Cq) C273418w.A0D(this.A04), 18311743390440387L)) {
            z = C85863zD.A00((C85863zD) C273418w.A0D(this.A03), false) >= 1;
        }
        EnumC44982LFw enumC44982LFw = EnumC44982LFw.A06;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LFq lFq = LG4.A0b;
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        LEA lea = LEA.A03;
        MU6 mu6A00 = AbstractC47448MiI.A00(CdsBottomSheetDimmingBehaviour.Default.A00, mja, lea, mj6, lFq, enumC44982LFw, null, enumC39955Ixc);
        if (z) {
            EnumC44982LFw enumC44982LFw2 = EnumC44982LFw.A0A;
            LFq lFq2 = LFq.A04;
            MJ6 mj62 = MJ6.A04;
            CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
            fixedAlpha.A00 = 0.0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mu6A00 = AbstractC47448MiI.A00(fixedAlpha, mja, lea, mj62, lFq2, enumC44982LFw2, new KKH(this), enumC39955Ixc);
        }
        int iA00 = C85863zD.A00((C85863zD) C273418w.A0D(this.A03), false);
        if (iA00 == 2 || iA00 == 4) {
            strA00 = MJG.A0T.A00(C85863zD.A00((C85863zD) C273418w.A0D(this.A03), false));
            C24750yX.A0C(strA00);
        } else {
            strA00 = "";
        }
        KUP kup = new KUP(this, z);
        C17700kr c17700kr = C17700kr.A00;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean z2 = this.A07;
        C24750yX.A0G(c17700kr, 2);
        C42776KKx c42776KKx = new C42776KKx();
        c42776KKx.A01 = kup;
        c42776KKx.A03 = c17700kr;
        c42776KKx.A00 = boolValueOf;
        c42776KKx.A04 = z2;
        c42776KKx.A02 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC47449MiJ.A00(this.A00, mu6A00, c42776KKx, fbUserSession, C43453Kfi.A00);
    }
}
