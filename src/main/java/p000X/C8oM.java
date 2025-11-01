package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8oM */
/* loaded from: classes5.dex */
public final class C8oM {
    public final C273418w A00 = C273318u.A00(67282);
    public final C0K4 A01;
    public final C0K4 A02;

    public C8oM() {
        Integer num = C0RG.A00;
        this.A02 = AnonymousClass016.A00(num, new C186628qL(this, 2));
        this.A01 = AnonymousClass016.A00(num, new C186628qL(this, 3));
    }

    @NeverInline
    public static InterfaceC22224Ai1 A00(C273418w c273418w) {
        return A01((C8oM) c273418w.A00.get());
    }

    public static final InterfaceC22224Ai1 A01(C8oM c8oM) {
        return (InterfaceC22224Ai1) c8oM.A02.getValue();
    }

    public static InterfaceC22336Ajx A02(C186958qt c186958qt) {
        return A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A);
    }

    @NeverInline
    public static InterfaceC22336Ajx A03(C40531pn c40531pn, C8BY c8by) {
        return A01(C8BY.A02(c8by)).BKZ(c40531pn.A0A);
    }

    @NeverInline
    public static InterfaceC22336Ajx A04(C8BY c8by) {
        return A01(C8BY.A02(c8by)).BKZ(c8by.A1W.A0A);
    }
}
