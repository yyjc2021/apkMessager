package p000X;

import android.util.Pair;
import java.io.Closeable;

/* renamed from: X.2Ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50552Ko extends AbstractC90374Jr {
    public final C4KP A00;

    public C50552Ko(C4KP c4kp, C44S c44s, InterfaceC88784By interfaceC88784By) {
        super(c44s, interfaceC88784By, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt", false);
        this.A00 = c4kp;
    }

    @Override // p000X.AbstractC90374Jr
    public /* bridge */ /* synthetic */ Pair A00(C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        return Pair.create(this.A00.AbV(c46j.A07, c46j.A08), c46j.A06);
    }

    @Override // p000X.AbstractC90374Jr
    public /* bridge */ /* synthetic */ Closeable A01(Closeable closeable) {
        return C2D2.A02((C2D2) closeable);
    }
}
