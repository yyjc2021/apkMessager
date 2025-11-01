package p000X;

import java.text.BreakIterator;

/* loaded from: classes11.dex */
public final class S86 extends AbstractC58729Tbg {
    public static S86 A01;
    public BreakIterator A00;

    private final boolean A00(int i) {
        if (i < 0 || i >= AbstractC58729Tbg.A01(this)) {
            return false;
        }
        return Character.isLetterOrDigit(A02().codePointAt(i));
    }

    @Override // p000X.U9G
    public int[] AVC(int i) {
        if (AbstractC58729Tbg.A01(this) > 0 && i < AbstractC58729Tbg.A01(this)) {
            if (i < 0) {
                i = 0;
            }
            while (!A00(i) && (!A00(i) || (i != 0 && A00(i - 1)))) {
                BreakIterator breakIterator = this.A00;
                if (breakIterator == null) {
                    break;
                }
                i = breakIterator.following(i);
                if (i == -1) {
                    return null;
                }
            }
            BreakIterator breakIterator2 = this.A00;
            if (breakIterator2 != null) {
                int iFollowing = breakIterator2.following(i);
                if (iFollowing != -1 && iFollowing > 0 && A00(iFollowing - 1) && (iFollowing == AbstractC58729Tbg.A01(this) || !A00(iFollowing))) {
                    return A03(i, iFollowing);
                }
            }
            C24750yX.A0O("impl");
            throw C0RU.createAndThrow();
        }
        return null;
    }

    @Override // p000X.U9G
    public int[] CiC(int i) {
        int iA01 = AbstractC58729Tbg.A01(this);
        if (iA01 > 0 && i > 0) {
            if (i > iA01) {
                i = iA01;
            }
            while (i > 0) {
                int i2 = i - 1;
                if (!A00(i2) && (!A00(i2) || (i != AbstractC58729Tbg.A01(this) && A00(i)))) {
                    BreakIterator breakIterator = this.A00;
                    if (breakIterator == null) {
                        break;
                    }
                    i = breakIterator.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                } else {
                    break;
                }
            }
            BreakIterator breakIterator2 = this.A00;
            if (breakIterator2 != null) {
                int iPreceding = breakIterator2.preceding(i);
                if (iPreceding != -1 && A00(iPreceding) && (iPreceding == 0 || !A00(iPreceding - 1))) {
                    return A03(iPreceding, i);
                }
            }
            C24750yX.A0O("impl");
            throw C0RU.createAndThrow();
        }
        return null;
    }
}
