package p000X;

/* renamed from: X.IJo */
/* loaded from: classes8.dex */
public final class C38391IJo extends AbstractC88894Cm {
    public C41681s6 A00;
    public C38692IVh A01;

    public static void A06(C38391IJo c38391IJo) {
        C38692IVh c38692IVh = c38391IJo.A01;
        C52052Sj c52052SjNewEventTrigger = c38692IVh.A0R;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(c38391IJo.A00, c38692IVh, 1670729240);
        }
        C38692IVh c38692IVh2 = c38391IJo.A01;
        c38692IVh2.A0R = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c38692IVh2.A0Q;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(c38391IJo.A00, c38692IVh2, -1050780906);
        }
        C38692IVh c38692IVh3 = c38391IJo.A01;
        c38692IVh3.A0Q = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c38692IVh3.A0S;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(c38391IJo.A00, c38692IVh3, 638451776);
        }
        c38391IJo.A01.A0S = c52052SjNewEventTrigger3;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        A06(this);
        A0D();
        return this.A01;
    }

    public void A2O(float f) {
        this.A01.A0G = this.A02.A02(f);
    }
}
