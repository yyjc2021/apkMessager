package p000X;

/* renamed from: X.IJn */
/* loaded from: classes8.dex */
public final class C38390IJn extends AbstractC88894Cm {
    public C41681s6 A00;
    public C38693IVi A01;

    public static void A06(C38390IJn c38390IJn) {
        C38693IVi c38693IVi = c38390IJn.A01;
        C52052Sj c52052SjNewEventTrigger = c38693IVi.A0R;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(c38390IJn.A00, c38693IVi, 270236861);
        }
        C38693IVi c38693IVi2 = c38390IJn.A01;
        c38693IVi2.A0R = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c38693IVi2.A0Q;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(c38390IJn.A00, c38693IVi2, -1508228149);
        }
        c38390IJn.A01.A0Q = c52052SjNewEventTrigger2;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        A06(this);
        A0D();
        return this.A01;
    }
}
