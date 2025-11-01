package p000X;

import android.os.Build;

/* renamed from: X.5V4 */
/* loaded from: classes4.dex */
public final class C5V4 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C1Ae A04;

    public C5V4(C1Ae c1Ae) {
        this.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 69270);
        this.A03 = C273518x.A00(69272);
        this.A01 = C273318u.A03(interfaceC76673fl, 69271);
        this.A02 = C273518x.A00(68117);
    }

    public final InterfaceC164567mP A00() {
        return ((C40351pV) this.A02.A00.get()).A03() ? Build.VERSION.SDK_INT >= 30 ? (C5V5) this.A00.A00.get() : (C3S6) C273418w.A0D(this.A03) : (C158917cm) C273418w.A0D(this.A01);
    }
}
