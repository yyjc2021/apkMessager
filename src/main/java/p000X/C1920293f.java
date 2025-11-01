package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.93f */
/* loaded from: classes5.dex */
public final class C1920293f extends AbstractC91244Nt {
    public final ThreadKey A00;
    public final ImmutableList A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1920293f(ThreadKey threadKey, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3) {
        super(threadKey);
        AbstractC165617oR.A1V(str, 3, str6);
        this.A09 = z;
        this.A00 = threadKey;
        this.A03 = str;
        this.A01 = immutableList;
        this.A02 = str2;
        this.A08 = str3;
        this.A06 = str4;
        this.A0A = z2;
        this.A07 = str5;
        this.A05 = z3;
        this.A04 = str6;
    }

    @Override // p000X.AbstractC91244Nt
    public ThreadKey A00() {
        return this.A00;
    }

    @Override // p000X.AbstractC91244Nt
    public String A01() {
        return this.A02;
    }

    @Override // p000X.AbstractC91244Nt
    public String A02() {
        return this.A06;
    }

    @Override // p000X.AbstractC91244Nt
    public String A03() {
        return this.A07;
    }

    @Override // p000X.AbstractC91244Nt
    public String A04() {
        return this.A04;
    }

    @Override // p000X.AbstractC91244Nt
    public String A05() {
        return this.A08;
    }

    @Override // p000X.AbstractC91244Nt
    public boolean A06() {
        return this.A0A;
    }

    @Override // p000X.AbstractC91244Nt
    public boolean A07() {
        return this.A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1920293f) {
                C1920293f c1920293f = (C1920293f) obj;
                if (this.A09 != c1920293f.A09 || !C24750yX.areEqual(this.A00, c1920293f.A00) || !C24750yX.areEqual(this.A03, c1920293f.A03) || !C24750yX.areEqual(this.A01, c1920293f.A01) || !C24750yX.areEqual(this.A02, c1920293f.A02) || !C24750yX.areEqual(this.A08, c1920293f.A08) || !C24750yX.areEqual(this.A06, c1920293f.A06) || this.A0A != c1920293f.A0A || !C24750yX.areEqual(this.A07, c1920293f.A07) || this.A05 != c1920293f.A05 || !C24750yX.areEqual(this.A04, c1920293f.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A04, AbstractC56782gY.A01((AbstractC56782gY.A01(AnonymousClass001.A04(this.A06, (AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A00, AbstractC93734aB.A06(this.A09))))) + C18P.A05(this.A08)) * 31), this.A0A) + AbstractC93734aB.A04(this.A07)) * 31, this.A05));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Group(isVideoCall=");
        sbA0k.append(this.A09);
        sbA0k.append(", threadKey=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC22351AkC.A00(18));
        sbA0k.append(this.A03);
        sbA0k.append(", participantIds=");
        sbA0k.append(this.A01);
        sbA0k.append(", callTrigger=");
        sbA0k.append(this.A02);
        sbA0k.append(", navigationTrigger=");
        sbA0k.append(this.A08);
        sbA0k.append(", connectFunnelOrigin=");
        sbA0k.append(this.A06);
        sbA0k.append(", showErrorDialog=");
        sbA0k.append(this.A0A);
        sbA0k.append(", firstPartyTrackingId=");
        sbA0k.append(this.A07);
        sbA0k.append(", showGroupCallCountdown=");
        sbA0k.append(this.A05);
        sbA0k.append(", localCallId=");
        sbA0k.append(this.A04);
        return C18P.A0o(sbA0k);
    }
}
