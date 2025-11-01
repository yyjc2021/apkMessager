package p000X;

/* renamed from: X.9gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201329gt {
    public C137236bs A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201329gt)) {
                C201329gt c201329gt = (C201329gt) obj;
                if (C24750yX.areEqual(this.A01, c201329gt.A01)) {
                    C137236bs c137236bs = this.A00;
                    C137236bs c137236bs2 = c201329gt.A00;
                    if (c137236bs != null) {
                        if (!c137236bs.equals(c137236bs2)) {
                        }
                    } else if (c137236bs2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
