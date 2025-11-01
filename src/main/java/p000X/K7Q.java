package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class K7Q implements InterfaceC44587Kz7 {
    public final C105014wG A00;
    public final C273418w A02 = C273318u.A00(16396);
    public final C273418w A01 = C273518x.A00(16422);
    public final C273418w A03 = C273518x.A00(49274);
    public final AtomicBoolean A0A = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A08 = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A07 = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A09 = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A06 = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A05 = AbstractC36435HSq.A1K(false);
    public final Set A04 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    public volatile Integer A0E = C0RG.A0C;
    public volatile EnumC105004wF A0D = EnumC105004wF.A04;
    public final AtomicReference A0C = new AtomicReference(null);
    public final AtomicInteger A0B = new AtomicInteger(0);

    public K7Q() {
        C105014wG c105014wG = (C105014wG) C272118f.A01(114727);
        Context contextA00 = FbInjector.A00();
        this.A00 = c105014wG;
        C24750yX.A0F(contextA00);
        ECH.A18(this.A01).submit(new KWH(contextA00, AbstractC93754aD.A0M(contextA00), this));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(K7Q k7q) {
        boolean z;
        EnumC105054wK enumC105054wK;
        boolean z2;
        boolean z3;
        AtomicBoolean atomicBoolean;
        EnumC105054wK enumC105054wK2;
        boolean z4;
        AtomicBoolean atomicBoolean2 = k7q.A08;
        C105014wG c105014wG = k7q.A00;
        atomicBoolean2.set(c105014wG.A04());
        if (atomicBoolean2.get() || !k7q.A09.get()) {
            z = false;
        } else {
            z = true;
            if (!k7q.A06.get()) {
            }
        }
        if ((c105014wG.A06() || c105014wG.A02.A03) && z) {
            enumC105054wK = EnumC105054wK.A08;
            z2 = false;
        } else if (atomicBoolean2.get() && k7q.A09.get()) {
            z3 = true;
            if (k7q.A06.get()) {
            }
            if (c105014wG.A06()) {
            }
            if (atomicBoolean2.get()) {
                if (atomicBoolean2.get()) {
                    return;
                } else {
                    return;
                }
            }
            if (atomicBoolean.get() == z4) {
            }
        } else {
            z3 = false;
            if (c105014wG.A06() || !z3) {
                if (atomicBoolean2.get() && k7q.A09.get()) {
                    atomicBoolean = k7q.A05;
                    if (atomicBoolean.get()) {
                        enumC105054wK2 = EnumC105054wK.A08;
                        z4 = false;
                    }
                } else {
                    if (atomicBoolean2.get() || !k7q.A09.get()) {
                        return;
                    }
                    atomicBoolean = k7q.A05;
                    if (atomicBoolean.get()) {
                        return;
                    }
                    enumC105054wK2 = EnumC105054wK.A08;
                    z4 = true;
                }
                if (atomicBoolean.get() == z4) {
                    atomicBoolean.set(z4);
                    C1BN.A09();
                    AbstractC93754aD.A0I(k7q.A02).post(new KUH(k7q, enumC105054wK2));
                    return;
                }
                return;
            }
            enumC105054wK = EnumC105054wK.A08;
            z2 = true;
        }
        k7q.D4o(enumC105054wK, null, z2);
    }

    public static void A01(K7Q k7q, EnumC105054wK enumC105054wK) {
        boolean zA1V;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        C104984wD c104984wD = (C104984wD) C272118f.A01(114753);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        AbstractC93754aD.A0I(k7q.A02).post(new KUH(k7q, enumC105054wK));
        if (c104984wD.A03) {
            zA1V = c104984wD.A02;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c104984wD.A04, 36322697338244416L);
            c104984wD.A02 = zA1V;
            c104984wD.A03 = true;
        }
        if (zA1V) {
            k7q.A00.A03(enumC105054wK, k7q.A06.get());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(K7Q k7q, boolean z) {
        AtomicBoolean atomicBoolean = k7q.A07;
        atomicBoolean.set(k7q.A00.A06());
        boolean z2 = false;
        if (k7q.A08.get()) {
            int iIntValue = k7q.A0E.intValue();
            if (iIntValue != 2) {
                if (iIntValue == 0) {
                    z2 = true;
                } else {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    if (z) {
                        z2 = k7q.A0A.get();
                    }
                }
            } else if (!k7q.A0A.get()) {
                z2 = atomicBoolean.get();
            }
        }
        AtomicBoolean atomicBoolean2 = k7q.A06;
        atomicBoolean2.set(z2);
        return atomicBoolean2.get();
    }

    @Override // p000X.InterfaceC44587Kz7
    public boolean BbM() {
        return this.A06.get();
    }

    @Override // p000X.InterfaceC44587Kz7
    public void Ccw() {
        AtomicReference atomicReference = this.A0C;
        EnumC105004wF enumC105004wF = (EnumC105004wF) atomicReference.get();
        if (enumC105004wF != null) {
            this.A0D = enumC105004wF;
            atomicReference.set(null);
        }
        boolean zA04 = this.A00.A04();
        AtomicBoolean atomicBoolean = this.A08;
        if (atomicBoolean.get() != zA04) {
            atomicBoolean.set(zA04);
            C1BN.A09();
            A00(this);
        }
    }

    @Override // p000X.InterfaceC44587Kz7
    public void Cd4() {
        this.A0C.set(this.A0D);
        this.A0D = EnumC105004wF.A04;
        this.A08.set(this.A00.A04());
    }

    @Override // p000X.InterfaceC44587Kz7
    public void Cm6(JWK jwk) {
        C24750yX.A0G(jwk, 0);
        Set set = this.A04;
        C24750yX.A0B(set);
        synchronized (set) {
            set.add(jwk);
        }
    }

    @Override // p000X.InterfaceC44587Kz7
    public void D4o(EnumC105054wK enumC105054wK, String str, boolean z) {
        C24750yX.A0G(enumC105054wK, 1);
        AtomicBoolean atomicBoolean = this.A06;
        if (atomicBoolean.get() != z) {
            if (enumC105054wK == EnumC105054wK.A2g) {
                ((C52R) C273418w.A0D(this.A03)).A0H(new RE8(this, 2), str);
            }
            this.A0E = z ? C0RG.A00 : C0RG.A01;
            atomicBoolean.set(z);
            A01(this, enumC105054wK);
        }
    }

    @Override // p000X.InterfaceC44587Kz7
    public void DGn(JWK jwk) {
        C24750yX.A0G(jwk, 0);
        Set set = this.A04;
        C24750yX.A0B(set);
        synchronized (set) {
            set.remove(jwk);
        }
    }
}
