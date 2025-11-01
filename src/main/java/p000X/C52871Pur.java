package p000X;

import android.graphics.Rect;

/* renamed from: X.Pur */
/* loaded from: classes10.dex */
public final class C52871Pur {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Rect A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52871Pur) {
                C52871Pur c52871Pur = (C52871Pur) obj;
                if (Float.compare(this.A00, c52871Pur.A00) != 0 || Float.compare(this.A01, c52871Pur.A01) != 0 || !C24750yX.areEqual(this.A04, c52871Pur.A04) || this.A03 != c52871Pur.A03 || this.A02 != c52871Pur.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A01) + AnonymousClass001.A00(this.A04)) * 31) + this.A03) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DetectedFace(xAngle=");
        sbA0k.append(this.A00);
        sbA0k.append(", yAngle=");
        sbA0k.append(this.A01);
        sbA0k.append(", faceRect=");
        sbA0k.append(this.A04);
        sbA0k.append(", containerWidth=");
        sbA0k.append(this.A03);
        sbA0k.append(", containerHeight=");
        return AbstractC36440HSv.A0h(sbA0k, this.A02);
    }
}
