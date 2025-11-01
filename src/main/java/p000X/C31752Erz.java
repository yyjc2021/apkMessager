package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Erz */
/* loaded from: classes7.dex */
public final class C31752Erz extends C0JW {
    public final ThreadSummary A00;
    public final Integer A01;
    public final Integer A02;
    public final Integer A03;
    public final Long A04;
    public final String A05;
    public final String A06;

    public C31752Erz(ThreadSummary threadSummary, Integer num, Integer num2, Integer num3, Long l, String str, String str2) {
        C24750yX.A0G(num, 5);
        this.A05 = str;
        this.A04 = l;
        this.A00 = threadSummary;
        this.A06 = str2;
        this.A03 = num;
        this.A01 = num2;
        this.A02 = num3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31752Erz) {
                C31752Erz c31752Erz = (C31752Erz) obj;
                if (!C24750yX.areEqual(this.A05, c31752Erz.A05) || !C24750yX.areEqual(this.A04, c31752Erz.A04) || !C24750yX.areEqual(this.A00, c31752Erz.A00) || !C24750yX.areEqual(this.A06, c31752Erz.A06) || this.A03 != c31752Erz.A03 || !C24750yX.areEqual(this.A01, c31752Erz.A01) || this.A02 != c31752Erz.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iHashCode;
        int iA05 = ((((((C18P.A05(this.A05) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A06)) * 31;
        int iIntValue = this.A03.intValue();
        switch (iIntValue) {
            case 1:
                str = "MESSAGE_LIST";
                break;
            case 2:
                str = "THREAD_DEEPLINKING";
                break;
            case 3:
                str = "NO_RESULTS";
                break;
            case 4:
                str = "INTEGRATED_MESSAGE_SEARCH";
                break;
            case 5:
                str = "SEARCH_IN_CONVERSATION";
                break;
            default:
                str = "THREAD_LIST";
                break;
        }
        int iHashCode2 = (((iA05 + str.hashCode() + iIntValue) * 31) + AnonymousClass001.A00(this.A01)) * 31;
        Integer num = this.A02;
        if (num == null) {
            iHashCode = 0;
        } else {
            int iIntValue2 = num.intValue();
            iHashCode = (1 != iIntValue2 ? "PREV" : "NEXT").hashCode() + iIntValue2;
        }
        return (iHashCode2 + iHashCode) * 31;
    }
}
