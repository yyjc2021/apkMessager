package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34761eg {
    public final C34741ee A00;

    public C34761eg(C34741ee c34741ee) {
        this.A00 = c34741ee;
    }

    public void A00() {
        C34751ef c34751ef = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34751ef.A02;
        c1ye.A05("messaging.navigation.home.tabs.secondarydata.TabToolbarSecondaryDataInterfaceSpec", "subscribe");
        try {
            if (C34751ef.A01(c34751ef)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.highlightstab.activenow.buttons.loaderstoriestab.ActiveNowLoaderStoriesTabImpl", "subscribe");
                try {
                    try {
                        C3C4 c3c4 = c34751ef.A00.A02;
                        ((C48Q) ((EDR) C273418w.A0D(c3c4.A02))).A01 = new C63762uj(c3c4, 1);
                        ((C46M) C273418w.A0D(c3c4.A03)).A64(c3c4);
                        ((C46M) C273418w.A0D(c3c4.A03)).A7L(c3c4.A05);
                        ((C48Q) C273418w.A0D(c3c4.A02)).DCN(Boolean.valueOf(c3c4.A07));
                        c3c4.A07 = false;
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A01() {
        C34751ef c34751ef = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34751ef.A02;
        c1ye.A05("messaging.navigation.home.tabs.secondarydata.TabToolbarSecondaryDataInterfaceSpec", "unsubscribe");
        try {
            if (C34751ef.A01(c34751ef)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.highlightstab.activenow.buttons.loaderstoriestab.ActiveNowLoaderStoriesTabImpl", "unsubscribe");
                try {
                    try {
                        C3C4 c3c4 = c34751ef.A00.A02;
                        ((C46M) C273418w.A0D(c3c4.A03)).CpP(c3c4.A05);
                        ((C46M) C273418w.A0D(c3c4.A03)).Col(c3c4);
                        ((EDR) C273418w.A0D(c3c4.A02)).AEA();
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
