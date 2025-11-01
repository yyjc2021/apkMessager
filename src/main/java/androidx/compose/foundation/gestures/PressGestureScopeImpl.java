package androidx.compose.foundation.gestures;

import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C29009Dkz;
import p000X.C42911uX;
import p000X.C48M;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60173UCd;
import p000X.InterfaceC60178UCi;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class PressGestureScopeImpl implements InterfaceC60178UCi, InterfaceC60173UCd {
    public C48M A00 = new C42911uX();
    public boolean A01;
    public boolean A02;
    public /* synthetic */ InterfaceC60178UCi A03;

    @NeverInline
    public PressGestureScopeImpl(InterfaceC60178UCi interfaceC60178UCi) {
        this.A03 = interfaceC60178UCi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(3, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(this, interfaceC09350Kg, 3);
            }
        }
        Object obj = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C48M c48m = this.A00;
            c29009Dkz.A00 = 1;
            if (c48m.Bej(c29009Dkz) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        this.A02 = false;
        this.A01 = false;
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A03.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A03.ApI();
    }

    @Override // p000X.InterfaceC60178UCi
    public int Csv(float f) {
        return this.A03.Csv(f);
    }

    @Override // p000X.UAA
    public float DF4(long j) {
        return this.A03.DF4(j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF5(float f) {
        return this.A03.DF5(f);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF9(long j) {
        return this.A03.DF9(j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DFA(float f) {
        return this.A03.DFA(f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFD(long j) {
        return this.A03.DFD(j);
    }

    @Override // p000X.UAA
    public long DFE(float f) {
        return this.A03.DFE(f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFF(float f) {
        return this.A03.DFF(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    @Override // p000X.InterfaceC60173UCd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DG1(InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(4, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(this, interfaceC09350Kg, 4);
            }
        }
        Object obj = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (!this.A02 && !this.A01) {
                C48M c48m = this.A00;
                c29009Dkz.A00 = 1;
                if (c48m.Bej(c29009Dkz) == c0ay) {
                    return c0ay;
                }
            }
            return Boolean.valueOf(this.A02);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        this.A00.DGa(null);
        return Boolean.valueOf(this.A02);
    }
}
