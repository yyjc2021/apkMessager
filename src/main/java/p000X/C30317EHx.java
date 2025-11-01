package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.EHx */
/* loaded from: classes7.dex */
public final class C30317EHx {
    public final AnonymousClass061 A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final EnumSet A04;
    public final EHy A05;
    public final AtomicBoolean A06 = new AtomicBoolean();

    public C30317EHx() {
        EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC30323EIe.class);
        C24750yX.A0C(enumSetNoneOf);
        this.A04 = enumSetNoneOf;
        this.A00 = new AnonymousClass061();
        this.A01 = AbstractC93734aB.A0W();
        this.A02 = C273318u.A00(101136);
        this.A03 = C273318u.A00(101137);
        this.A05 = new EHy(this);
    }

    private final void A00(boolean z, boolean z2) {
        HXO hxoA0V;
        String str;
        if (z != z2) {
            try {
                AnonymousClass061 anonymousClass061 = this.A00;
                Iterator it = anonymousClass061.A00().iterator();
                while (it.hasNext()) {
                    EGJ egj = ((EHF) it.next()).A00;
                    if (egj.A1k()) {
                        EHU ehu = egj.A0W;
                        if (z2) {
                            ehu.A06(true);
                            hxoA0V = ECG.A0V(egj);
                            str = "long_press_start";
                        } else {
                            ehu.A06(false);
                            hxoA0V = ECG.A0V(egj);
                            str = "long_press_end";
                        }
                        hxoA0V.A00(str);
                        EGJ.A0n(egj);
                        EGJ.A0m(egj);
                    }
                }
                anonymousClass061.A01();
            } catch (Throwable th) {
                this.A00.A01();
                throw th;
            }
        }
    }

    public final void A01(EnumC30323EIe enumC30323EIe) {
        ECI.A1M(this.A01);
        EnumSet enumSet = this.A04;
        synchronized (enumSet) {
            if (enumSet.isEmpty()) {
                return;
            }
            boolean zA03 = A03();
            enumSet.remove(enumC30323EIe);
            A00(zA03, A03());
        }
    }

    public final void A02(EnumC30323EIe enumC30323EIe) {
        boolean zA03;
        boolean zA032;
        ECI.A1M(this.A01);
        EnumSet enumSet = this.A04;
        synchronized (enumSet) {
            zA03 = A03();
            enumSet.add(enumC30323EIe);
            zA032 = A03();
        }
        A00(zA03, zA032);
    }

    @NeverInline
    public final boolean A03() {
        boolean z;
        if (this.A06.get()) {
            return true;
        }
        EnumSet enumSet = this.A04;
        synchronized (enumSet) {
            z = !enumSet.isEmpty();
        }
        return z;
    }
}
