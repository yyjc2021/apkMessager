package p000X;

import java.util.List;

/* renamed from: X.JnA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41765JnA {
    public final J9X A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final List A05;

    public C41765JnA() {
        this(null, null, null, null, null, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41765JnA) {
                C41765JnA c41765JnA = (C41765JnA) obj;
                if (!C24750yX.areEqual(this.A00, c41765JnA.A00) || !C24750yX.areEqual(this.A04, c41765JnA.A04) || !C24750yX.areEqual(this.A03, c41765JnA.A03) || !C24750yX.areEqual(this.A05, c41765JnA.A05) || !C24750yX.areEqual(this.A01, c41765JnA.A01) || !C24750yX.areEqual(this.A02, c41765JnA.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIChatSections(summarize=");
        sbA0k.append(this.A00);
        sbA0k.append(", suggestedActions=");
        sbA0k.append(this.A04);
        sbA0k.append(", madeForThisChat=");
        sbA0k.append(this.A03);
        sbA0k.append(", whatToSay=");
        sbA0k.append(this.A05);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A01);
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }

    public C41765JnA(J9X j9x, String str, String str2, List list, List list2, List list3) {
        this.A00 = j9x;
        this.A04 = list;
        this.A03 = list2;
        this.A05 = list3;
        this.A01 = str;
        this.A02 = str2;
    }
}
