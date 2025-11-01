package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RB1 implements InterfaceC55544RkD {
    public QQX A00;

    public RB1() {
        QQX qqx = QQX.A01;
        C24750yX.A0G(qqx, 5);
        this.A00 = qqx;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && AbstractC18580mU.A00(0.0f, 0.0f) && AbstractC18580mU.A00(1.0f, 1.0f));
    }

    public int hashCode() {
        Float fA0o = AbstractC22355AkG.A0o();
        return Arrays.hashCode(new Object[]{fA0o, fA0o, Float.valueOf(1.0f), fA0o});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CropMediaEffectKeyFrame(positionX=");
        sbA0k.append(0.0f);
        sbA0k.append(AbstractC44809L6o.A00(176));
        sbA0k.append(0.0f);
        sbA0k.append(", scale=");
        sbA0k.append(1.0f);
        sbA0k.append(", rotation=");
        sbA0k.append(0.0f);
        return C18P.A0o(sbA0k);
    }
}
