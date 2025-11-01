package p000X;

import java.text.BreakIterator;

/* loaded from: classes11.dex */
public final class S84 extends AbstractC58729Tbg {
    public static S84 A01;
    public BreakIterator A00;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        p000X.C24750yX.A0O("impl");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    @Override // p000X.U9G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] AVC(int i) {
        int iA01 = AbstractC58729Tbg.A01(this);
        if (iA01 > 0 && i < iA01) {
            if (i < 0) {
                i = 0;
            }
            while (true) {
                BreakIterator breakIterator = this.A00;
                if (breakIterator == null) {
                    break;
                }
                boolean zIsBoundary = breakIterator.isBoundary(i);
                BreakIterator breakIterator2 = this.A00;
                if (!zIsBoundary) {
                    if (breakIterator2 == null) {
                        break;
                    }
                    i = breakIterator2.following(i);
                    if (i == -1) {
                        break;
                    }
                } else if (breakIterator2 != null) {
                    int iFollowing = breakIterator2.following(i);
                    if (iFollowing != -1) {
                        return A03(i, iFollowing);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        p000X.C24750yX.A0O("impl");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    @Override // p000X.U9G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] CiC(int i) {
        int iA01 = AbstractC58729Tbg.A01(this);
        if (iA01 > 0 && i > 0) {
            if (i > iA01) {
                i = iA01;
            }
            while (true) {
                BreakIterator breakIterator = this.A00;
                if (breakIterator == null) {
                    break;
                }
                boolean zIsBoundary = breakIterator.isBoundary(i);
                BreakIterator breakIterator2 = this.A00;
                if (!zIsBoundary) {
                    if (breakIterator2 == null) {
                        break;
                    }
                    i = breakIterator2.preceding(i);
                    if (i == -1) {
                        break;
                    }
                } else if (breakIterator2 != null) {
                    int iPreceding = breakIterator2.preceding(i);
                    if (iPreceding != -1) {
                        return A03(iPreceding, i);
                    }
                }
            }
        }
        return null;
    }
}
