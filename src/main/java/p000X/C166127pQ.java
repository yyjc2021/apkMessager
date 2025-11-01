package p000X;

import java.util.List;

/* renamed from: X.7pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166127pQ extends C0JW implements InterfaceC21909AcT {
    public int A00;
    public long A01;
    public EnumC56806SWo A02;
    public EnumC56806SWo A03;
    public EnumC198299Yk A04;
    public Integer A05;
    public String A06;
    public List A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C166127pQ) {
                C166127pQ c166127pQ = (C166127pQ) obj;
                if (this.A02 != c166127pQ.A02 || this.A03 != c166127pQ.A03 || this.A00 != c166127pQ.A00 || !C24750yX.areEqual(this.A06, c166127pQ.A06) || this.A05 != c166127pQ.A05 || this.A01 != c166127pQ.A01 || this.A04 != c166127pQ.A04 || this.A08 != c166127pQ.A08 || !C24750yX.areEqual(this.A07, c166127pQ.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = AnonymousClass001.A04(this.A06, (((C18N.A06(this.A02) + AnonymousClass001.A00(this.A03)) * 31) + this.A00) * 31);
        int iIntValue = this.A05.intValue();
        switch (iIntValue) {
            case 1:
                str = "REQUIRES_ACCOUNT_IDENTIFICATION";
                break;
            case 2:
                str = "REQUIRES_CLAIM";
                break;
            case 3:
                str = "REQUIRES_PAYMENT";
                break;
            case 4:
                str = "PROCESSING";
                break;
            case 5:
                str = "CANCELLED";
                break;
            case 6:
                str = "REJECTED";
                break;
            case 7:
                str = "DECLINED";
                break;
            case 8:
                str = "EXPIRED";
                break;
            case 9:
                str = "FAILED";
                break;
            case 10:
                str = "SUCCESSFUL";
                break;
            case 11:
                str = "REFUNDED";
                break;
            default:
                str = "INITIATED";
                break;
        }
        return C18N.A07(this.A07, AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, AnonymousClass002.A01(this.A01, AbstractC93754aD.A05(str, iIntValue, iA04))), this.A08));
    }
}
