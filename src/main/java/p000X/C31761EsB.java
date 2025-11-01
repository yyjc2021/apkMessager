package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.EsB */
/* loaded from: classes7.dex */
public final class C31761EsB extends C0JW {
    public final long A00;
    public final FOX A01;
    public final FOI A02;
    public final ThreadKey A03;
    public final Long A04;
    public final String A05;
    public final String A06;

    public /* synthetic */ C31761EsB(FOX fox, FOI foi, ThreadKey threadKey, Long l, String str, int i, long j) {
        threadKey = (i & 8) != 0 ? null : threadKey;
        foi = (i & 16) != 0 ? null : foi;
        String strA0e = C18O.A0e();
        l = (i & 64) != 0 ? null : l;
        C18O.A1O(fox, 3, strA0e);
        this.A00 = j;
        this.A06 = str;
        this.A01 = fox;
        this.A03 = threadKey;
        this.A02 = foi;
        this.A05 = strA0e;
        this.A04 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31761EsB) {
                C31761EsB c31761EsB = (C31761EsB) obj;
                if (this.A00 != c31761EsB.A00 || !C24750yX.areEqual(this.A06, c31761EsB.A06) || this.A01 != c31761EsB.A01 || !C24750yX.areEqual(this.A03, c31761EsB.A03) || this.A02 != c31761EsB.A02 || !C24750yX.areEqual(this.A05, c31761EsB.A05) || !C24750yX.areEqual(this.A04, c31761EsB.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A05, (((AnonymousClass002.A03(this.A01, (AbstractC22358AkJ.A03(this.A00) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessengerRestrictParams(userId=");
        sbA0k.append(this.A00);
        sbA0k.append(", userDisplayOrFullName=");
        sbA0k.append(this.A06);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC165597oP.A00(30));
        sbA0k.append(this.A03);
        sbA0k.append(", source=");
        sbA0k.append(this.A02);
        sbA0k.append(", requestId=");
        sbA0k.append(this.A05);
        sbA0k.append(", consistentThreadFbId=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
