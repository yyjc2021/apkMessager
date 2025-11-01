package p000X;

/* renamed from: X.SHt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56562SHt extends C0JW implements U8T {

    /* renamed from: $t */
    public final int f3324$t;
    public final long A00;
    public final String A01;
    public final boolean A02;

    public C56562SHt(long j, int i, boolean z, String str) {
        this.f3324$t = i;
        this.A00 = j;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // p000X.U8T
    public long BD4() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f3324$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C56562SHt)) {
            return false;
        }
        C56562SHt c56562SHt = (C56562SHt) obj;
        return c56562SHt.f3324$t == i && this.A00 == c56562SHt.A00 && C24750yX.areEqual(this.A01, c56562SHt.A01) && this.A02 == c56562SHt.A02;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A01, AbstractC22358AkJ.A03(this.A00)), this.A02);
    }

    public String toString() {
        String str;
        int i = this.f3324$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i != 0) {
            sbA0k.append("MDCoreToggleTypingIndicatorDelta(sequenceId=");
            AbstractC56225RyY.A17(this.A00, sbA0k);
            sbA0k.append(this.A01);
            str = ", isTypingIndicatorDisabled=";
        } else {
            sbA0k.append("MDCoreToggleReadReceiptsDelta(sequenceId=");
            AbstractC56225RyY.A17(this.A00, sbA0k);
            sbA0k.append(this.A01);
            str = ", isReadReceiptsDisabled=";
        }
        sbA0k.append(str);
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
