package p000X;

import android.graphics.Bitmap;

/* renamed from: X.Jmu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41749Jmu {
    public final Bitmap A00;
    public final Integer A01;
    public final String A02;

    public C41749Jmu(Bitmap bitmap, Integer num, String str) {
        this.A01 = num;
        this.A00 = bitmap;
        this.A02 = str;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "RIGHT";
            case 2:
                return "CENTER";
            case 3:
                return "CAMERA_ROLL";
            default:
                return "LEFT";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41749Jmu) {
                C41749Jmu c41749Jmu = (C41749Jmu) obj;
                if (this.A01 != c41749Jmu.A01 || !C24750yX.areEqual(this.A00, c41749Jmu.A00) || !C24750yX.areEqual(this.A02, c41749Jmu.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return (((C18Q.A03(num, A00(num)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MEmuPoseData(memuPose=");
        sbA0k.append(A00(this.A01));
        sbA0k.append(", bitmap=");
        sbA0k.append(this.A00);
        sbA0k.append(", uploadHandle=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
