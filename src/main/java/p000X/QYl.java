package p000X;

import com.facebook.inspiration.model.movableoverlay.InspirationTextStyle;

/* loaded from: classes10.dex */
public final class QYl {
    public int A00;
    public int A01;
    public int A02;
    public Integer A03;
    public String A04;
    public boolean A05;

    public QYl(InspirationTextStyle inspirationTextStyle) {
        C2N6.A06(inspirationTextStyle);
        this.A05 = inspirationTextStyle.A05;
        this.A03 = inspirationTextStyle.A03;
        this.A00 = inspirationTextStyle.A00;
        this.A01 = inspirationTextStyle.A01;
        this.A04 = inspirationTextStyle.A04;
        this.A02 = inspirationTextStyle.A02;
    }

    public void A00(String str) {
        this.A04 = str;
        C2N6.A07(str, "textBlockingType");
    }

    public QYl() {
        this.A04 = "default";
    }
}
