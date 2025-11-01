package p000X;

import android.graphics.Rect;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.KDk */
/* loaded from: classes8.dex */
public final class C42590KDk implements L6E {
    public static volatile Rect A07;
    public float A00;
    public Rect A01;
    public ImmutableList A02;
    public Set A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.L6E
    public Rect BOl() {
        if (this.A03.contains("windowInsetsPadding")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = AbstractC36435HSq.A0Y();
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42590KDk) {
                C42590KDk c42590KDk = (C42590KDk) obj;
                if (this.A04 != c42590KDk.A04 || this.A05 != c42590KDk.A05 || this.A00 != c42590KDk.A00 || !C24750yX.areEqual(this.A02, c42590KDk.A02) || this.A06 != c42590KDk.A06 || !C24750yX.areEqual(BOl(), c42590KDk.BOl())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BOl(), C2N6.A02(C2N6.A04(this.A02, AbstractC36440HSv.A05(C2N6.A02(C2N6.A05(this.A04), this.A05), this.A00)), this.A06));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChicletParticipantsViewState{isPlayerIncluded=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC165597oP.A00(115));
        sbA0k.append(this.A05);
        sbA0k.append(", marginTopRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(254));
        sbA0k.append(this.A02);
        sbA0k.append(", shouldUseTransparentBackground=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC165597oP.A00(258));
        return AbstractC165637oT.A0v(BOl(), sbA0k);
    }
}
