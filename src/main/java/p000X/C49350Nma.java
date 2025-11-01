package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.Nma */
/* loaded from: classes9.dex */
public final class C49350Nma implements OWF {
    public static final C49350Nma A00 = new C49350Nma();

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ int AUv(NOW now, Object obj) {
        Boolean bool = (Boolean) obj;
        now.A09(1);
        now.A0B(0, bool == null ? false : bool.booleanValue());
        return now.A04();
    }

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ Object BTe(ByteBuffer byteBuffer, int i) {
        int iA00 = NP5.A00(byteBuffer, i, 0);
        return Boolean.valueOf(iA00 != 0 ? AbstractC93754aD.A1R(byteBuffer.get(iA00)) : false);
    }
}
