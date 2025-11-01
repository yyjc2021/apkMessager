package androidx.compose.p002ui.input.pointer;

import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36439HSu;
import p000X.AbstractC42681u7;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC58469THq;
import p000X.AbstractC58547TNg;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C22460Am0;
import p000X.C29009Dkz;
import p000X.C42811uK;
import p000X.C43330KdX;
import p000X.C56437S6m;
import p000X.C59902Tzb;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC60174UCe;
import p000X.InterfaceC60178UCi;
import p000X.InterfaceC880948m;
import p000X.InterfaceC89104Dm;
import p000X.S6O;
import p000X.SUB;
import p000X.TVU;

/* renamed from: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine */
/* loaded from: classes11.dex */
public final class C0002x1c3886a3 implements InterfaceC09350Kg, InterfaceC60178UCi, InterfaceC60174UCe {
    public InterfaceC89104Dm A01;
    public final InterfaceC09350Kg A02;
    public final /* synthetic */ S6O A04;
    public final /* synthetic */ S6O A05;
    public SUB A00 = SUB.A04;
    public final InterfaceC09530Lf A03 = C0AR.A00;

    public C0002x1c3886a3(S6O s6o, InterfaceC09350Kg interfaceC09350Kg) {
        this.A04 = s6o;
        this.A05 = s6o;
        this.A02 = interfaceC09350Kg;
    }

    @Override // p000X.InterfaceC60174UCe
    public Object AAj(SUB sub, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        this.A00 = sub;
        this.A01 = c42811uKA0u;
        return c42811uKA0u.A0F();
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A05.AjX();
    }

    @Override // p000X.InterfaceC60174UCe
    public long AnP() {
        S6O s6o = this.A04;
        long jA02 = AbstractC58547TNg.A02(s6o, TVU.A02(s6o).A0G.B0b());
        long j = s6o.A00;
        return AbstractC56226RyZ.A0S(Math.max(0.0f, AbstractC36439HSu.A01(jA02) - ((int) (j >> 32))) / 2.0f, Math.max(0.0f, AbstractC56224RyX.A04(jA02, KeyPairVersion.UINT32MAX) - ((int) (j & KeyPairVersion.UINT32MAX))) / 2.0f);
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A05.ApI();
    }

    @Override // p000X.InterfaceC60178UCi
    public int Csv(float f) {
        return AbstractC58547TNg.A01(this.A05, f);
    }

    @Override // p000X.UAA
    public float DF4(long j) {
        return AbstractC58469THq.A00(this.A05, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF5(float f) {
        return f / this.A05.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF9(long j) {
        return AbstractC58547TNg.A00(this.A05, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DFA(float f) {
        return f * this.A05.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFD(long j) {
        return AbstractC58547TNg.A02(this.A05, j);
    }

    @Override // p000X.UAA
    public long DFE(float f) {
        return AbstractC58469THq.A01(this.A05, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFF(float f) {
        return InterfaceC60178UCi.A00(this.A05, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0027  */
    @Override // p000X.InterfaceC60174UCe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DLv(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, long j) {
        C22460Am0 c22460Am0;
        InterfaceC880948m interfaceC880948mA02;
        InterfaceC89104Dm interfaceC89104Dm;
        if (C22460Am0.A02(9, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 9);
            }
        }
        Object objInvoke = c22460Am0.A02;
        Object obj = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objInvoke);
                if (j <= 0 && (interfaceC89104Dm = this.A01) != null) {
                    interfaceC89104Dm.resumeWith(C0AX.A00(new C59902Tzb(AbstractC10760Rg.A0X(AbstractC93724aA.A00(278), j, " ms"))));
                }
                interfaceC880948mA02 = AbstractC42681u7.A02(null, null, new C43330KdX(this, null, 5, j), this.A04.A07(), 3);
                c22460Am0.A01 = interfaceC880948mA02;
                c22460Am0.A00 = 1;
                objInvoke = function2.invoke(this, c22460Am0);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                interfaceC880948mA02 = (InterfaceC880948m) c22460Am0.A01;
                C0AX.A01(objInvoke);
            }
            return objInvoke;
        } finally {
            interfaceC880948mA02.ADv(C56437S6m.A00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0022  */
    @Override // p000X.InterfaceC60174UCe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DLw(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, long j) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(9, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(this, interfaceC09350Kg, 9);
            }
        }
        Object obj = c29009Dkz.A01;
        Object obj2 = C0AY.A02;
        int i2 = c29009Dkz.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            C0AX.A01(obj);
            c29009Dkz.A00 = 1;
            Object objDLv = DLv(c29009Dkz, function2, j);
            return objDLv == obj2 ? obj2 : objDLv;
        } catch (C59902Tzb unused) {
            return null;
        }
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return this.A03;
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        S6O s6o = this.A04;
        synchronized (s6o.A07) {
            s6o.A06.A0G(this);
        }
        this.A02.resumeWith(obj);
    }
}
