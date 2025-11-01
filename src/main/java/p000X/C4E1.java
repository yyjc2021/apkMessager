package p000X;

/* renamed from: X.4E1, reason: invalid class name */
/* loaded from: classes3.dex */
public class C4E1 {
    public C2EG A00;
    public final C2B4 A01;
    public final C0K4 A08 = AnonymousClass016.A01(new C4MB(this, 2));
    public final C0K4 A03 = AnonymousClass016.A01(new C4MB(this, 3));
    public final C0K4 A04 = AnonymousClass016.A01(new C4MB(this, 4));
    public final C0K4 A05 = AnonymousClass016.A01(new C4MB(this, 5));
    public final C0K4 A02 = AnonymousClass016.A01(new C4MB(this, 1));
    public final C0K4 A06 = AnonymousClass016.A01(new C4MB(this, 6));
    public final C0K4 A09 = AnonymousClass016.A01(new C4MB(this, 7));
    public final C0K4 A07 = AnonymousClass016.A01(new C4MB(this, 8));

    public C4E1(C2B4 c2b4) {
        this.A01 = c2b4;
    }

    public InterfaceC88494Ak A00() {
        return (InterfaceC88494Ak) this.A08.getValue();
    }

    public final C2EG A01() {
        C2EG c2eg = this.A00;
        if (c2eg != null) {
            return c2eg;
        }
        C4GQ c4gq = (C4GQ) this.A05.getValue();
        if (c4gq == null) {
            throw AbstractC10760Rg.A03("failed to get pool for chunk type: ", 0);
        }
        C2EG c2eg2 = new C2EG((C2EF) this.A06.getValue(), c4gq);
        this.A00 = c2eg2;
        return c2eg2;
    }
}
