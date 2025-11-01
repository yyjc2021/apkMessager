package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.Nmb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49351Nmb implements OWF {
    public static final C49351Nmb A00 = new C49351Nmb();

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ int AUv(NOW now, Object obj) {
        int iA06 = now.A06(obj.toString());
        now.A09(1);
        now.A0A(0, iA06);
        return now.A04();
    }

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ Object BTe(ByteBuffer byteBuffer, int i) {
        return C0C4.A04(NP5.A03(byteBuffer, i, 0));
    }
}
