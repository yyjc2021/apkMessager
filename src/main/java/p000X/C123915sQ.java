package p000X;

import java.util.Set;
import java.util.UUID;

/* renamed from: X.5sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123915sQ {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public C101884pM A05;
    public C101854pJ A06;
    public C101854pJ A07;
    public C7TM A08;
    public EnumC101844pI A09;
    public Set A0A;
    public UUID A0B;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        C123915sQ c123915sQ = (C123915sQ) obj;
        if (this.A01 == c123915sQ.A01 && this.A00 == c123915sQ.A00 && C24750yX.areEqual(this.A0B, c123915sQ.A0B) && this.A09 == c123915sQ.A09 && C24750yX.areEqual(this.A06, c123915sQ.A06) && C24750yX.areEqual(this.A05, c123915sQ.A05) && this.A03 == c123915sQ.A03 && C24750yX.areEqual(this.A08, c123915sQ.A08) && this.A04 == c123915sQ.A04 && this.A02 == c123915sQ.A02 && C24750yX.areEqual(this.A0A, c123915sQ.A0A)) {
            return C24750yX.areEqual(this.A07, c123915sQ.A07);
        }
        return false;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A04, (AnonymousClass002.A01(this.A03, AnonymousClass002.A03(this.A05, (((AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A0A, AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A09, C18N.A06(this.A0B))))) + this.A01) * 31) + this.A00) * 31)) + AnonymousClass001.A03(this.A08)) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WorkInfo{id='");
        sbA0k.append(this.A0B);
        sbA0k.append("', state=");
        sbA0k.append(this.A09);
        sbA0k.append(", outputData=");
        sbA0k.append(this.A06);
        sbA0k.append(", tags=");
        sbA0k.append(this.A0A);
        sbA0k.append(AnonymousClass000.A00(87));
        sbA0k.append(this.A07);
        sbA0k.append(", runAttemptCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", generation=");
        sbA0k.append(this.A00);
        sbA0k.append(", constraints=");
        sbA0k.append(this.A05);
        sbA0k.append(", initialDelayMillis=");
        sbA0k.append(this.A03);
        sbA0k.append(", periodicityInfo=");
        sbA0k.append(this.A08);
        sbA0k.append(", nextScheduleTimeMillis=");
        sbA0k.append(this.A04);
        sbA0k.append("}, stopReason=");
        return AbstractC93734aB.A1A(sbA0k, this.A02);
    }
}
