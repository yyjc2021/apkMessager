package p000X;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;

/* renamed from: X.7AQ */
/* loaded from: classes4.dex */
public abstract class C7AQ implements InterfaceC165017nC {
    public final C6LW A00 = new C6LW();

    public void A0L(int i, long j) {
        long jA01;
        C132586Ll c132586Ll = (C132586Ll) this;
        C132586Ll.A0E(c132586Ll);
        if (i != -1) {
            AbstractC116205dI.A05(C18O.A1S(i));
            c132586Ll.A0o.Bmh();
            Timeline timeline = c132586Ll.A0G.A05;
            if (timeline.A0D() || i < timeline.A02()) {
                c132586Ll.A03++;
                if (c132586Ll.Ba6()) {
                    AbstractC116545dq.A04("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    C132716Ly c132716Ly = c132586Ll.A0G;
                    C6M8 c6m8 = new C6M8();
                    c6m8.A03 = c132716Ly;
                    c6m8.A00(1);
                    C132586Ll c132586Ll2 = ((C132706Lx) c132586Ll.A0l).A00;
                    AbstractC93734aB.A1W(new C6NJ(c132586Ll2, c6m8), c132586Ll2.A0i);
                    return;
                }
                C132586Ll.A0E(c132586Ll);
                int i2 = c132586Ll.A0G.A00 != 1 ? 2 : 1;
                if (c132586Ll.A0t) {
                    C132586Ll.A0E(c132586Ll);
                    i2 = c132586Ll.A0G.A00;
                }
                int iAhj = c132586Ll.Ahj();
                C132716Ly c132716LyA01 = c132586Ll.A0G.A01(i2);
                if (c132586Ll.A0v) {
                    timeline = c132716LyA01.A05;
                }
                C132716Ly c132716LyA07 = C132586Ll.A07(C132586Ll.A04(timeline, c132586Ll, i, j), timeline, c132586Ll, c132716LyA01);
                c132586Ll.A0m.A0L.Bmz(new C6PZ(timeline, i, Util.A0B(j)), 3).A01();
                if (c132586Ll.A0u) {
                    try {
                        jA01 = C132586Ll.A01(c132586Ll, c132716LyA07);
                    } catch (Exception e) {
                        AbstractC116545dq.A06("ExoPlayerImpl", "Encountered error in periodUid whilst retrieving current position", e);
                        jA01 = -9223372036854775807L;
                    }
                } else {
                    jA01 = C132586Ll.A01(c132586Ll, c132716LyA07);
                }
                C132586Ll.A0H(c132586Ll, c132716LyA07, 1, 1, iAhj, jA01, true);
            }
        }
    }

    @Override // p000X.InterfaceC165017nC
    public final void CuY(long j) {
        A0L(Ahj(), j);
    }
}
