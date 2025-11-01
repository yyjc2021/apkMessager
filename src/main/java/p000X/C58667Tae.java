package p000X;

import android.graphics.Paint;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Tae */
/* loaded from: classes11.dex */
public final class C58667Tae implements InterfaceC60177UCh {
    public U9C A00;
    public U9C A01;
    public final C58450TGl A02;
    public final UBM A03;

    public C58667Tae() {
        InterfaceC60178UCi interfaceC60178UCi = AbstractC57762Suk.A00;
        EnumC56738STv enumC56738STv = EnumC56738STv.A02;
        C58650TaN c58650TaN = C58650TaN.A00;
        C58450TGl c58450TGl = new C58450TGl();
        c58450TGl.A02 = interfaceC60178UCi;
        c58450TGl.A03 = enumC56738STv;
        c58450TGl.A01 = c58650TaN;
        c58450TGl.A00 = 0L;
        this.A02 = c58450TGl;
        this.A03 = new C58666Tad(this);
    }

    private final U9C A00(AbstractC57097Sdo abstractC57097Sdo, SZ6 sz6, float f, int i, long j) {
        U9C u9cA01 = A01(sz6);
        if (f != 1.0f) {
            j = TSS.A02(TVs.A00(j) * f, j);
        }
        C58656TaT c58656TaT = (C58656TaT) u9cA01;
        long jA0I = AbstractC56224RyX.A0I(c58656TaT.A01.getColor());
        long j2 = TVs.A01;
        if (jA0I != j) {
            c58656TaT.A01.setColor(TSS.A01(j));
        }
        if (!C24750yX.areEqual(c58656TaT.A02, abstractC57097Sdo)) {
            c58656TaT.A02 = abstractC57097Sdo;
            c58656TaT.A01.setColorFilter(abstractC57097Sdo != null ? abstractC57097Sdo.A00 : null);
        }
        if (c58656TaT.A00 != i) {
            u9cA01.Cwg(i);
        }
        if (!c58656TaT.A01.isFilterBitmap()) {
            c58656TaT.A01.setFilterBitmap(true);
        }
        return u9cA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final U9C A01(SZ6 sz6) {
        int i;
        int i2;
        int i3;
        if (C24750yX.areEqual(sz6, C56430S6d.A00)) {
            U9C u9c = this.A00;
            if (u9c != null) {
                return u9c;
            }
            C58656TaT c58656TaT = new C58656TaT();
            c58656TaT.A01.setStyle(Paint.Style.FILL);
            this.A00 = c58656TaT;
            return c58656TaT;
        }
        if (!(sz6 instanceof C56429S6c)) {
            throw C18N.A16();
        }
        U9C u9c2 = this.A01;
        U9C u9c3 = u9c2;
        if (u9c2 == null) {
            C58656TaT c58656TaT2 = new C58656TaT();
            AbstractC36435HSq.A1Q(c58656TaT2.A01);
            this.A01 = c58656TaT2;
            u9c3 = c58656TaT2;
        }
        C58656TaT c58656TaT3 = (C58656TaT) u9c3;
        float strokeWidth = c58656TaT3.A01.getStrokeWidth();
        C56429S6c c56429S6c = (C56429S6c) sz6;
        float f = c56429S6c.A01;
        if (strokeWidth != f) {
            c58656TaT3.A01.setStrokeWidth(f);
        }
        Paint.Cap strokeCap = c58656TaT3.A01.getStrokeCap();
        if (strokeCap == null || (i3 = T8U.A00[strokeCap.ordinal()]) == 1) {
            i = 0;
        } else if (i3 != 2) {
            i = 2;
            if (i3 != 3) {
            }
        } else {
            i = 1;
        }
        int i4 = c56429S6c.A02;
        if (i != i4) {
            c58656TaT3.A01.setStrokeCap(i4 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
        }
        float strokeMiter = c58656TaT3.A01.getStrokeMiter();
        float f2 = c56429S6c.A00;
        if (strokeMiter != f2) {
            c58656TaT3.A01.setStrokeMiter(f2);
        }
        Paint.Join strokeJoin = c58656TaT3.A01.getStrokeJoin();
        if (strokeJoin == null || (i2 = T8U.A01[strokeJoin.ordinal()]) == 1) {
            return u9c3;
        }
        if (i2 != 2 && i2 != 3) {
            return u9c3;
        }
        c58656TaT3.A01.setStrokeJoin(Paint.Join.MITER);
        return u9c3;
    }

    @Override // p000X.InterfaceC60177UCh
    public void APY(SZ6 sz6, float f, float f2, long j, long j2, long j3) {
        UB7 ub7 = this.A02.A01;
        float fA01 = AbstractC36439HSu.A01(j2);
        float fA04 = AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX);
        ub7.APX(A00(null, sz6, 1.0f, 3, j), fA01, fA04, fA01 + AbstractC36439HSu.A01(j3), fA04 + AbstractC56224RyX.A04(j3, KeyPairVersion.UINT32MAX), f, f2);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APd(SZ6 sz6, float f, int i, long j, long j2) {
        this.A02.A01.APc(A00(null, sz6, 1.0f, i, j), f, j2);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APj(AbstractC57097Sdo abstractC57097Sdo, UBE ube, SZ6 sz6, float f, int i, long j, long j2) {
        UB7 ub7 = this.A02.A01;
        U9C u9cA01 = A01(sz6);
        C58656TaT c58656TaT = (C58656TaT) u9cA01;
        long jA0I = AbstractC56224RyX.A0I(c58656TaT.A01.getColor());
        long j3 = TVs.A01;
        if (jA0I != j3) {
            c58656TaT.A01.setColor(TSS.A01(j3));
        }
        if (c58656TaT.A01.getAlpha() / 255.0f != f) {
            u9cA01.Cw7(f);
        }
        if (!C24750yX.areEqual(c58656TaT.A02, abstractC57097Sdo)) {
            c58656TaT.A02 = abstractC57097Sdo;
            c58656TaT.A01.setColorFilter(abstractC57097Sdo != null ? abstractC57097Sdo.A00 : null);
        }
        if (c58656TaT.A00 != 3) {
            u9cA01.Cwg(3);
        }
        if (AbstractC50864Ofz.A1X(c58656TaT.A01.isFilterBitmap() ? 1 : 0) != i) {
            c58656TaT.A01.setFilterBitmap(!AnonymousClass001.A1P(i, 0));
        }
        ub7.APk(ube, u9cA01, j, j2);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APm(UBQ ubq, SZ6 sz6, long j) {
        this.A02.A01.APl(A00(null, sz6, 1.0f, 3, j), ubq);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APo(AbstractC57097Sdo abstractC57097Sdo, SZ6 sz6, float f, long j, long j2, long j3) {
        UB7 ub7 = this.A02.A01;
        float fA01 = AbstractC36439HSu.A01(j2);
        float fA04 = AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX);
        ub7.APn(A00(abstractC57097Sdo, sz6, f, 3, j), fA01, fA04, fA01 + AbstractC36439HSu.A01(j3), fA04 + AbstractC56224RyX.A04(j3, KeyPairVersion.UINT32MAX));
    }

    @Override // p000X.InterfaceC60177UCh
    public void APq(SZ6 sz6, long j, long j2, long j3, long j4) {
        UB7 ub7 = this.A02.A01;
        float fA01 = AbstractC36439HSu.A01(j2);
        float fA04 = AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX);
        ub7.APp(A00(null, sz6, 1.0f, 3, j), fA01, fA04, fA01 + AbstractC36439HSu.A01(j3), fA04 + AbstractC56224RyX.A04(j3, KeyPairVersion.UINT32MAX), AbstractC36439HSu.A01(j4), AbstractC56224RyX.A04(j4, KeyPairVersion.UINT32MAX));
    }

    @Override // p000X.InterfaceC60177UCh
    public /* synthetic */ long AeI() {
        return AbstractC57391SmV.A00(((C58666Tad) this.A03).A02.A02.A00);
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A02.A02.AjX();
    }

    @Override // p000X.InterfaceC60177UCh
    public UBM AkY() {
        return this.A03;
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A02.A02.ApI();
    }

    @Override // p000X.InterfaceC60177UCh
    public EnumC56738STv Avp() {
        return this.A02.A03;
    }

    @Override // p000X.InterfaceC60177UCh
    public /* synthetic */ long BEG() {
        return ((C58666Tad) this.A03).A02.A02.A00;
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFD(long j) {
        return AbstractC58547TNg.A02(this, j);
    }

    @Override // p000X.UAA
    public /* synthetic */ long DFE(float f) {
        return AbstractC58469THq.A01(this, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }
}
