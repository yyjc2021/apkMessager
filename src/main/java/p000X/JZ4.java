package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZ4 {
    public float A00;
    public EnumC39750IuJ A01;
    public boolean A02;

    public JZ4() {
        EnumC39750IuJ enumC39750IuJ = EnumC39750IuJ.A02;
        this.A00 = 6.0f;
        this.A01 = enumC39750IuJ;
        this.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ4) {
                JZ4 jz4 = (JZ4) obj;
                if (Float.compare(this.A00, jz4.A00) != 0 || this.A01 != jz4.A01 || this.A02 != jz4.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, AbstractC36435HSq.A09(this.A00)), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AssetData(radius=");
        sbA0k.append(this.A00);
        sbA0k.append(", assetType=");
        sbA0k.append(this.A01);
        sbA0k.append(", isActive=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
