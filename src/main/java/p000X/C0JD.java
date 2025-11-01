package p000X;

/* renamed from: X.0JD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JD extends C0Kd {
    public static final C0JD A01 = new C0JD();
    public boolean A00;

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0JC();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0JC c0jc = (C0JC) abstractC14600ds;
        synchronized (this) {
            C24750yX.A0G(c0jc, 0);
            if (!this.A00) {
                return false;
            }
            C0Ll c0Ll = C0Ll.A05;
            synchronized (c0Ll) {
                long jNow = c0Ll.A04.now();
                long j = c0Ll.A01;
                if (j > 0) {
                    c0Ll.A03.chatHeadExpandedDuration += jNow - j;
                    c0Ll.A01 = jNow;
                }
                long j2 = c0Ll.A00;
                if (j2 > 0) {
                    c0Ll.A03.chatHeadCollapsedDuration += jNow - j2;
                    c0Ll.A00 = jNow;
                }
                long j3 = c0Ll.A02;
                if (j3 > 0) {
                    c0Ll.A03.gamesActiveDuration += jNow - j3;
                    c0Ll.A02 = jNow;
                }
                c0jc.A0A(c0Ll.A03);
            }
            return true;
        }
    }
}
