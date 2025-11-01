package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.K9x, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42499K9x implements InterfaceC44256Ktd {
    public final /* synthetic */ JAW A00;
    public final /* synthetic */ C2JG A01;

    @NeverInline
    public C42499K9x(JAW jaw, C2JG c2jg) {
        this.A00 = jaw;
        this.A01 = c2jg;
    }

    @Override // p000X.InterfaceC44256Ktd
    public final void Cr6(C70193Js c70193Js) {
        JAW jaw = this.A00;
        synchronized (jaw) {
            C20H c20h = jaw.A05;
            if (c20h != null) {
                C2y1.A02(c70193Js, c20h);
            }
        }
        if (c70193Js.A04) {
            return;
        }
        boolean z = c70193Js.A02;
        C2JG c2jg = this.A01;
        if (z) {
            c2jg.A03(AnonymousClass001.A0S());
        } else {
            c2jg.A04(AnonymousClass001.A0S());
        }
    }
}
