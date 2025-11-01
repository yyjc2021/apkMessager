package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KCy */
/* loaded from: classes8.dex */
public final class C42578KCy implements InterfaceC44288Ku9 {
    public C42041JuR A00;
    public JVS A01;
    public C40903JXg A02;
    public C40653JMv A03;
    public InterfaceC44445Kwn A04;
    public EnumC131556Ha A05;

    public static final void A00(C42578KCy c42578KCy, C6HZ c6hz) {
        if (c42578KCy.A05 != null) {
            C40903JXg c40903JXg = c42578KCy.A02;
            if (c40903JXg.A00() != c6hz) {
                C42349K4c c42349K4c = c40903JXg.A00;
                CallerContext callerContext = C42349K4c.A1j;
                if (c42349K4c.A1D.A0B.A0I.contains(c6hz)) {
                    c42578KCy.A01.A00.A1G.A08(c6hz, false);
                }
            }
        }
    }

    @Override // p000X.InterfaceC44288Ku9
    public EnumC131556Ha Ahb() {
        return this.A05;
    }
}
