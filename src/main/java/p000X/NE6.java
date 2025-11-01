package p000X;

import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class NE6 {
    public Address A00;
    public ImmutableList A01;
    public Boolean A02;
    public Boolean A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;

    public NE6(CardDetails cardDetails) {
        C2N6.A06(cardDetails);
        this.A06 = cardDetails.A06;
        this.A00 = cardDetails.A00;
        this.A01 = cardDetails.A01;
        this.A07 = cardDetails.A07;
        this.A08 = cardDetails.A08;
        this.A09 = cardDetails.A09;
        this.A0A = cardDetails.A0A;
        this.A0B = cardDetails.A0B;
        this.A0C = cardDetails.A0C;
        this.A04 = cardDetails.A04;
        this.A05 = cardDetails.A05;
        this.A02 = cardDetails.A02;
        this.A03 = cardDetails.A03;
        this.A0D = cardDetails.A0D;
    }

    public NE6() {
    }
}
