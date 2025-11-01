package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.D3d, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27768D3d {
    public final Handler A00;
    public final C26757Cj4 A01;
    public final C113475Ty A02;
    public final C113475Ty A03;
    public final C113475Ty A04;
    public final C865641e A05;
    public final C865641e A06;
    public final Runnable A07;
    public final C0K4 A08;
    public final FbUserSession A09;
    public final EGG A0A;
    public final EGG A0B;
    public final C39045IfH A0C;

    public C27768D3d(FbUserSession fbUserSession, C26757Cj4 c26757Cj4) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        this.A01 = c26757Cj4;
        this.A00 = AnonymousClass001.A09();
        this.A07 = new RunnableC28584DdC(this);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29235DpM.A00);
        this.A08 = c0k4A00;
        C39045IfH c39045IfH = new C39045IfH(this, 1);
        this.A0C = c39045IfH;
        EGG egg = new EGG(this, 1);
        this.A0B = egg;
        EGG egg2 = new EGG(this, 0);
        this.A0A = egg2;
        C865641e c865641eA03 = C865641e.A03(40.0d, 6.0d);
        this.A06 = c865641eA03;
        this.A05 = C865641e.A03(40.0d, 40.0d);
        C113475Ty c113475Ty = new C113475Ty((C113465Tw) c0k4A00.getValue());
        c113475Ty.A09(c865641eA03);
        c113475Ty.A05 = false;
        c113475Ty.A0A(c39045IfH);
        this.A02 = c113475Ty;
        C113475Ty c113475Ty2 = new C113475Ty((C113465Tw) this.A08.getValue());
        c113475Ty2.A09(C865641e.A02(20.0d, 10.0d));
        c113475Ty2.A05 = false;
        c113475Ty2.A03();
        c113475Ty2.A0A(egg);
        this.A04 = c113475Ty2;
        C113475Ty c113475Ty3 = new C113475Ty((C113465Tw) this.A08.getValue());
        c113475Ty3.A09(C865641e.A03(200.0d, 20.0d));
        c113475Ty3.A0A(egg2);
        this.A03 = c113475Ty3;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BQC A00(C27768D3d c27768D3d) {
        boolean z;
        C113475Ty c113475Ty = c27768D3d.A02;
        double d = c113475Ty.A09.A00;
        float f = ((float) d) * 180.0f;
        float fAbs = Math.abs(f) % 360.0f;
        EnumC25888CIi enumC25888CIi = (fAbs < 90.0f || fAbs > 270.0f) ? EnumC25888CIi.A03 : EnumC25888CIi.A02;
        if (enumC25888CIi == EnumC25888CIi.A02) {
            f -= 180.0f;
        }
        double d2 = c27768D3d.A04.A09.A00;
        if (d2 < 0.9d) {
            d2 = 0.9d;
        }
        float f2 = (float) d2;
        float f3 = 1.0f - 0.0f;
        float f4 = 0.8f + ((f3 != 0.0f ? (((float) c27768D3d.A03.A09.A00) - 0.0f) / f3 : 0.0f) * (1.0f - 0.8f));
        if (!c113475Ty.A0C()) {
            double d3 = c113475Ty.A03;
            double d4 = c113475Ty.A01;
            z = (d3 < d4 && d > d4) || (d3 > d4 && d < d4);
        }
        boolean zAreEqual = C24750yX.areEqual(c113475Ty.A04, c27768D3d.A05);
        BQC bqc = new BQC();
        bqc.A03 = enumC25888CIi;
        bqc.A02 = f;
        bqc.A01 = f2;
        bqc.A00 = f4;
        bqc.A05 = z;
        bqc.A04 = zAreEqual;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bqc;
    }
}
