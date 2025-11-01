package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;

/* renamed from: X.9UY */
/* loaded from: classes5.dex */
public final class C9UY extends AbstractC91244Nt {
    public final long A00;
    public final CallSurfaceLoggingParams A01;
    public final boolean A02;
    public final boolean A03;
    public final ThreadKey A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9UY(ThreadKey threadKey, CallSurfaceLoggingParams callSurfaceLoggingParams, String str, String str2, String str3, String str4, String str5, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        super(threadKey);
        C18P.A1J(str, threadKey);
        C24750yX.A0G(str2, 5);
        this.A08 = str;
        this.A0A = z;
        this.A04 = threadKey;
        this.A00 = j;
        this.A05 = str2;
        this.A09 = str3;
        this.A06 = str4;
        this.A01 = callSurfaceLoggingParams;
        this.A0B = z2;
        this.A07 = str5;
        this.A02 = z3;
        this.A03 = z4;
    }

    @Override // p000X.AbstractC91244Nt
    public ThreadKey A00() {
        return this.A04;
    }

    @Override // p000X.AbstractC91244Nt
    public String A01() {
        return this.A05;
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
        return this.A08;
    }

    @Override // p000X.AbstractC91244Nt
    public String A05() {
        return this.A09;
    }

    @Override // p000X.AbstractC91244Nt
    public boolean A06() {
        return this.A0B;
    }

    @Override // p000X.AbstractC91244Nt
    public boolean A07() {
        return this.A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9UY) {
                C9UY c9uy = (C9UY) obj;
                if (!C24750yX.areEqual(this.A08, c9uy.A08) || this.A0A != c9uy.A0A || !C24750yX.areEqual(this.A04, c9uy.A04) || this.A00 != c9uy.A00 || !C24750yX.areEqual(this.A05, c9uy.A05) || !C24750yX.areEqual(this.A09, c9uy.A09) || !C24750yX.areEqual(this.A06, c9uy.A06) || !C24750yX.areEqual(this.A01, c9uy.A01) || this.A0B != c9uy.A0B || !C24750yX.areEqual(this.A07, c9uy.A07) || this.A02 != c9uy.A02 || this.A03 != c9uy.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AbstractC56782gY.A01((AnonymousClass001.A04(this.A06, (AnonymousClass001.A04(this.A05, AnonymousClass002.A01(this.A00, AnonymousClass002.A03(this.A04, AbstractC56782gY.A01(AbstractC93734aB.A03(this.A08), this.A0A)))) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A01)) * 31, this.A0B) + AbstractC93734aB.A04(this.A07)) * 31, this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OneToOne(localCallId=");
        sbA0k.append(this.A08);
        sbA0k.append(", isVideoCall=");
        sbA0k.append(this.A0A);
        sbA0k.append(", threadKey=");
        sbA0k.append(this.A04);
        sbA0k.append(", peerId=");
        sbA0k.append(this.A00);
        sbA0k.append(", callTrigger=");
        sbA0k.append(this.A05);
        sbA0k.append(", navigationTrigger=");
        sbA0k.append(this.A09);
        sbA0k.append(", connectFunnelOrigin=");
        sbA0k.append(this.A06);
        sbA0k.append(", callSurfaceLoggingParams=");
        sbA0k.append(this.A01);
        sbA0k.append(", showErrorDialog=");
        sbA0k.append(this.A0B);
        sbA0k.append(", firstPartyTrackingId=");
        sbA0k.append(this.A07);
        sbA0k.append(", isBackgroundCall=");
        sbA0k.append(this.A02);
        sbA0k.append(", showUnableToCallDialogInNewActivity=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }
}
