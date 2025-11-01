package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public class HVX {
    public final double A00;
    public final double A01;
    public final double A02;
    public final long A03;
    public final String A04;
    public final List A05;

    public HVX(String str, List list, double d, double d2, double d3, long j) {
        this.A02 = d;
        this.A01 = d2;
        this.A00 = d3;
        this.A03 = j;
        this.A04 = str;
        this.A05 = list;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FrameRateData{small=");
        sbA0k.append(this.A02);
        sbA0k.append(", large=");
        sbA0k.append(this.A00);
        sbA0k.append(", timeSpent=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }
}
