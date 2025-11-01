package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class QQq {
    public long A00;
    public final C2R7 A01;
    public final C0Js A02;
    public final Map A03;

    public QQq(C0Js c0Js, String str, String str2) {
        C24750yX.A0G(c0Js, 3);
        C2R7 c2r7 = new C2R7(C18M.A00(1813));
        this.A01 = c2r7;
        this.A02 = c0Js;
        this.A03 = AnonymousClass001.A0w();
        this.A00 = -1L;
        c2r7.A0E(AbstractC93724aA.A00(32), str);
        c2r7.A0E(AbstractC93724aA.A00(152), str2);
        c2r7.A0E("cpu_arch", System.getProperty("os.arch"));
    }

    public final void A00() {
        long jNow = this.A02.now();
        long j = this.A00;
        long j2 = jNow - j;
        if (j == -1) {
            throw C18N.A0k();
        }
        this.A01.A0D("transcoder_duration", j2);
    }

    public final void A01(Pe1 pe1) {
        this.A00 = this.A02.now();
        this.A01.A0A(pe1, "transcoder_name");
    }

    public final void A02(Exception exc) {
        C2R7 c2r7 = this.A01;
        c2r7.A0E("transcoder_exception", AnonymousClass001.A0Y(exc));
        c2r7.A0E("transcoder_exception_message", exc.getMessage());
    }
}
