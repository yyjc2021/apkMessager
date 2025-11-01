package p000X;

import java.io.Serializable;

/* loaded from: classes9.dex */
public final class ME4 extends AbstractC63062tG implements Serializable {
    public static final long serialVersionUID = 0;
    public int hash;

    @Override // p000X.AbstractC63062tG
    public int A01() {
        return this.hash;
    }

    @Override // p000X.AbstractC63062tG
    public int A02() {
        return 32;
    }

    @Override // p000X.AbstractC63062tG
    public long A03() {
        throw AnonymousClass001.A0P("this HashCode only has 32 bits; cannot create a long");
    }

    @Override // p000X.AbstractC63062tG
    public boolean A04(AbstractC63062tG that) {
        return this.hash == that.A01();
    }

    @Override // p000X.AbstractC63062tG
    public byte[] A06() {
        int i = this.hash;
        return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
    }
}
