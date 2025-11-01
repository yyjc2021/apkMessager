package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.KFp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42646KFp implements InterfaceC89214Ea {
    public final InterfaceC90814Lr A00;
    public final C118825ig A01;
    public final HTZ A02;

    @NeverInline
    public C42646KFp(C118825ig c118825ig, HTZ htz) {
        C24750yX.A0G(htz, 1);
        this.A02 = htz;
        this.A01 = c118825ig;
        C42641KFk c42641KFk = new C42641KFk();
        c42641KFk.A00 = htz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c42641KFk;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        long[] jArr;
        HTZ htz = (HTZ) obj2;
        C18P.A1I(obj, htz);
        C40886JWp c40886JWp = (C40886JWp) HYU.A03.A01();
        if (c40886JWp != null) {
            InterfaceC90814Lr interfaceC90814Lr = this.A00;
            C42121sv c42121sv = c40886JWp.A02;
            jArr = c42121sv != null ? (long[]) c42121sv.A04(interfaceC90814Lr) : null;
        } else {
            jArr = null;
        }
        C40917JXu c40917JXu = new C40917JXu(jArr);
        Object obj4 = AbstractC41189Jdd.A00()[1];
        AbstractC36435HSq.A1X(c40917JXu, 1);
        try {
            C24750yX.A0D(C36704Hbr.A00);
            HTZ htz2 = this.A02;
            try {
                AbstractC36438HSt.A1V(AbstractC10760Rg.A0V("bindExtension: ", htz2.A05));
                HY0.A00().A07.A0B(this.A01, htz2, htz, obj);
                if (c40886JWp == null) {
                    return null;
                }
                c40886JWp.A00(this.A00, c40917JXu.A01());
                return null;
            } finally {
                AbstractC36438HSt.A11();
            }
        } finally {
            AbstractC36435HSq.A1X(obj4, 1);
        }
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public InterfaceC90814Lr Aux() {
        return this.A00;
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        C40886JWp c40886JWp;
        long[] jArr;
        boolean zA0Q = C24750yX.A0Q(0, obj, obj2);
        if (obj == obj2 && (i = this.A02.A05) != 13656 && i != 13914 && i != 16529) {
            HYP hypA04 = HYL.A04(this.A01);
            C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
            C41973Jsq c41973Jsq = hypA04.A07;
            if (c41973Jsq != null && (c40886JWp = (C40886JWp) HYU.A03.A01()) != null) {
                InterfaceC90814Lr interfaceC90814Lr = this.A00;
                C42121sv c42121sv = c40886JWp.A02;
                if (c42121sv != null && (jArr = (long[]) c42121sv.A04(interfaceC90814Lr)) != null) {
                    if (c40886JWp.A00 == c41973Jsq.A00 || JGF.A00(c41973Jsq, jArr)) {
                        c40886JWp.A00(interfaceC90814Lr, jArr);
                    }
                }
            }
            return false;
        }
        return zA0Q;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        HTZ htz = (HTZ) obj2;
        C18P.A1I(obj, htz);
        C24750yX.A0D(C36704Hbr.A00);
        HTZ htz2 = this.A02;
        try {
            AbstractC36438HSt.A1V(AbstractC10760Rg.A0V("unbindExtension: ", htz2.A05));
            HY0.A00().A07.A0C(this.A01, htz2, htz, obj);
            if (AbstractC40851qU.A01.Bc3()) {
                AbstractC40851qU.A00();
            }
        } catch (Throwable th) {
            AbstractC36438HSt.A11();
            throw th;
        }
    }
}
