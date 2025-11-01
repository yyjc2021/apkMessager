package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;

/* renamed from: X.4dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95504dc {
    public final AbstractC64442vy A00;
    public final InterfaceC164767mj A01;
    public final C4J7 A02;

    @NeverInline
    public C95504dc(AbstractC64442vy abstractC64442vy, C4J7 c4j7, InterfaceC164767mj interfaceC164767mj) {
        this.A00 = abstractC64442vy;
        this.A01 = interfaceC164767mj;
        this.A02 = c4j7;
    }

    public static void A00(C95504dc c95504dc) throws IOException {
        if (c95504dc.A02.D8C() && c95504dc.A00.A0A()) {
            c95504dc.A01.Blh();
        }
        AbstractC64442vy abstractC64442vy = c95504dc.A00;
        if (abstractC64442vy.A09()) {
            abstractC64442vy.A05();
        }
    }

    @NeverInline
    public void A01(C1UH[] c1uhArr, int i) throws Throwable {
        int i2 = 0;
        while (i > 0) {
            AbstractC64442vy abstractC64442vy = this.A00;
            int iA01 = abstractC64442vy.A01(i);
            abstractC64442vy.A08(c1uhArr, i2, iA01);
            int i3 = i2 + iA01;
            InterfaceC164767mj interfaceC164767mj = this.A01;
            interfaceC164767mj.D0W(abstractC64442vy.A04());
            interfaceC164767mj.Blo(c1uhArr, i2, i3);
            A00(this);
            i2 = i3;
            i -= iA01;
        }
    }
}
