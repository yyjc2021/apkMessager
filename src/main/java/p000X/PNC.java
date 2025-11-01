package p000X;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class PNC extends AbstractC54610RDs {
    public static final Map zzb = AbstractC50863Ofy.A15();
    public int zzd = -1;
    public C54067Qna zzc = C54067Qna.A00();

    private final int A06() {
        return AbstractC50864Ofz.A0f(this).DNh(this);
    }

    private final int A07() {
        return AbstractC50864Ofz.A0f(this).DNT(this);
    }

    public static PNC A08(NN0 nn0, PNC pnc, byte[] bArr) throws Throwable {
        PNC pncA09 = A09(nn0, pnc, bArr, bArr.length);
        if (pncA09 == null || pncA09.A0Q()) {
            return pncA09;
        }
        Pd6 pd6A00 = new C55185Rc5().A00();
        pd6A00.A06(pncA09);
        throw pd6A00;
    }

    public static PNC A09(NN0 nn0, PNC pnc, byte[] bArr, int i) throws Throwable {
        Pd6 e;
        if (i == 0) {
            return pnc;
        }
        PNC pncA0L = pnc.A0L();
        try {
            InterfaceC55988Rtp interfaceC55988RtpA0f = AbstractC50864Ofz.A0f(pncA0L);
            interfaceC55988RtpA0f.DOU(new C53687QWv(nn0), pncA0L, bArr, 0, i);
            interfaceC55988RtpA0f.DOI(pncA0L);
            return pncA0L;
        } catch (Pd6 e2) {
            e = e2;
            e.A06(pncA0L);
            throw e;
        } catch (C55185Rc5 e3) {
            e = e3.A00();
            e.A06(pncA0L);
            throw e;
        } catch (IOException e4) {
            if (e4.getCause() instanceof Pd6) {
                throw e4.getCause();
            }
            e = new Pd6(e4);
            e.A06(pncA0L);
            throw e;
        } catch (IndexOutOfBoundsException unused) {
            e = Pd6.A05();
            e.A06(pncA0L);
            throw e;
        }
    }

    public static PNC A0A(Class cls) {
        Map map = zzb;
        PNC pnc = (PNC) map.get(cls);
        if (pnc == null) {
            try {
                AbstractC50865Og0.A1S(cls);
                pnc = (PNC) map.get(cls);
                if (pnc == null) {
                    pnc = (PNC) ((PNC) C54095Qou.A05(cls)).A0M(6);
                    if (pnc == null) {
                        throw AbstractC50863Ofy.A0g();
                    }
                    map.put(cls, pnc);
                }
            } catch (ClassNotFoundException e) {
                throw AbstractC50863Ofy.A0h("Class initialization cannot fail.", e);
            }
        }
        return pnc;
    }

    public static C51901PMi A0B() {
        return C51901PMi.A00();
    }

    public static C51903PMk A0C() {
        return C51903PMk.A00();
    }

    public static C54606RDo A0D(InterfaceC56188Rxm interfaceC56188Rxm, String str, Object[] objArr) {
        return new C54606RDo(interfaceC56188Rxm, str, objArr);
    }

    public static Object A0E(Object obj, Method method, Object... objArr) throws Throwable {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw C18N.A0r("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if ((cause instanceof RuntimeException) || (cause instanceof Error)) {
                throw cause;
            }
            throw C18N.A0r("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void A0F(PNC pnc, Class cls) {
        pnc.A0O();
        zzb.put(cls, pnc);
    }

    public static final boolean A0G(PNC pnc) {
        byte bByteValue = ((Number) pnc.A0M(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zDOe = AbstractC50864Ofz.A0f(pnc).DOe(pnc);
        pnc.A0M(2);
        return zDOe;
    }

    @Override // p000X.AbstractC54610RDs
    public final int A0I(InterfaceC55988Rtp interfaceC55988Rtp) {
        if (A0R()) {
            int iDNT = interfaceC55988Rtp.DNT(this);
            if (iDNT >= 0) {
                return iDNT;
            }
            throw C18O.A0V("serialized size must be non-negative, was ", iDNT);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iDNT2 = interfaceC55988Rtp.DNT(this);
        if (iDNT2 < 0) {
            throw C18O.A0V("serialized size must be non-negative, was ", iDNT2);
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iDNT2;
        return iDNT2;
    }

    public final PN0 A0J() {
        PN0 pn0 = (PN0) A0M(5);
        pn0.A07(this);
        return pn0;
    }

    public final PN0 A0K() {
        return (PN0) A0M(5);
    }

    public final PNC A0L() {
        return (PNC) A0M(4);
    }

    public abstract Object A0M(int i);

    public final void A0N() {
        AbstractC50864Ofz.A0f(this).DOI(this);
        A0O();
    }

    public final void A0O() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void A0P() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean A0Q() {
        return A0G(this);
    }

    public final boolean A0R() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // p000X.InterfaceC56188Rxm
    public final /* synthetic */ PN0 DNI() {
        return (PN0) A0M(5);
    }

    @Override // p000X.InterfaceC56188Rxm
    public final void DOC(C51904PMl c51904PMl) {
        AbstractC50864Ofz.A0f(this).DOX(C54615RDx.A00(c51904PMl), this);
    }

    @Override // p000X.InterfaceC56188Rxm
    public final int DOF() {
        int iA07;
        if (A0R()) {
            iA07 = A07();
            if (iA07 < 0) {
                throw C18O.A0V("serialized size must be non-negative, was ", iA07);
            }
        } else {
            iA07 = this.zzd & Integer.MAX_VALUE;
            if (iA07 == Integer.MAX_VALUE) {
                int iA072 = A07();
                if (iA072 < 0) {
                    throw C18O.A0V("serialized size must be non-negative, was ", iA072);
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iA072;
                return iA072;
            }
        }
        return iA07;
    }

    @Override // p000X.InterfaceC55748Rns
    public final /* synthetic */ InterfaceC56188Rxm DOP() {
        return (AbstractC54610RDs) A0M(6);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj == null || (cls = getClass()) != obj.getClass()) {
            return false;
        }
        return C53889Qi4.A00().A01(cls).DOa(this, obj);
    }

    public final int hashCode() {
        if (A0R()) {
            return A06();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iA06 = A06();
        this.zza = iA06;
        return iA06;
    }

    public final String toString() {
        return AbstractC54005Qld.A00(this, super.toString());
    }
}
