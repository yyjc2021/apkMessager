package p000X;

import android.net.Uri;

/* renamed from: X.Jn5 */
/* loaded from: classes8.dex */
public final class C41760Jn5 {
    public final Uri A00;
    public final C29X A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;

    public C41760Jn5() {
        this(null, null, null, C0RG.A00, null, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41760Jn5) {
                C41760Jn5 c41760Jn5 = (C41760Jn5) obj;
                if (!C24750yX.areEqual(this.A03, c41760Jn5.A03) || !C24750yX.areEqual(this.A00, c41760Jn5.A00) || !C24750yX.areEqual(this.A02, c41760Jn5.A02) || !C24750yX.areEqual(this.A04, c41760Jn5.A04) || !C24750yX.areEqual(this.A01, c41760Jn5.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC36435HSq.A0C(((((((((AnonymousClass001.A00(this.A03) * 31) + AnonymousClass001.A00(this.A00)) * 31) + 2458420) * 31) - 1) * 31) + 1) * 31 * 31, AnonymousClass001.A00(this.A02)) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LottieAnimationViewArgs(rawRes=");
        sbA0k.append(this.A03);
        sbA0k.append(", url=");
        sbA0k.append(this.A00);
        sbA0k.append(", animationControl=");
        sbA0k.append("PLAY");
        sbA0k.append(AbstractC22351AkC.A00(216));
        sbA0k.append(-1);
        sbA0k.append(", repeatMode=");
        sbA0k.append(1);
        AbstractC36440HSv.A1R(sbA0k, ", minFrame=");
        sbA0k.append(", maxFrame=");
        sbA0k.append(this.A02);
        AbstractC36440HSv.A1R(sbA0k, ", animatorListener=");
        sbA0k.append(AbstractC165597oP.A00(257));
        sbA0k.append(this.A04);
        sbA0k.append(", style=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C41760Jn5(Uri uri, C29X c29x, Integer num, Integer num2, Integer num3, Integer num4) {
        C24750yX.A0G(num2, 3);
        this.A03 = num;
        this.A00 = uri;
        this.A02 = num3;
        this.A04 = num4;
        this.A01 = c29x;
    }
}
