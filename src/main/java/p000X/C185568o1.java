package p000X;

import android.net.Uri;
import java.util.Arrays;

/* renamed from: X.8o1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C185568o1 {
    public int A00;
    public Uri A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final boolean A05;

    public C185568o1(float f, float f2, float f3, int i, boolean z) {
        this.A00 = i;
        this.A05 = z;
        this.A02 = f;
        this.A04 = f2;
        this.A03 = f3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C185568o1 c185568o1 = (C185568o1) obj;
                if (this.A05 != c185568o1.A05 || this.A00 != c185568o1.A00 || Float.compare(c185568o1.A02, this.A02) != 0 || Float.compare(c185568o1.A04, this.A04) != 0 || Float.compare(c185568o1.A03, this.A03) != 0 || !C24750yX.areEqual(this.A01, c185568o1.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A05), false, this.A01, Integer.valueOf(this.A00), Float.valueOf(this.A02), Float.valueOf(this.A04), Float.valueOf(this.A03)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RtcTone{loop=");
        sbA0k.append(this.A05);
        AbstractC165647oU.A1K(sbA0k, ", isAsset=");
        sbA0k.append(", fileUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", resId=");
        sbA0k.append(this.A00);
        sbA0k.append(", earpieceVolume=");
        sbA0k.append(this.A02);
        sbA0k.append(", speakerVolume=");
        sbA0k.append(this.A04);
        sbA0k.append(", headsetVolume=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C185568o1(Uri uri, float f, float f2, float f3, boolean z) {
        this.A01 = uri;
        this.A05 = z;
        this.A02 = f;
        this.A04 = f2;
        this.A03 = f3;
    }
}
