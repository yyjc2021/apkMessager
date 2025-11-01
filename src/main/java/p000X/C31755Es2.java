package p000X;

import android.content.Context;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Es2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31755Es2 extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final Context A06;
    public final GroupInviteLinkData A07;
    public final ThreadSummary A08;
    public final FN5 A09;
    public final InterfaceC36423HSd A0A;
    public final C30246EEu A0B;
    public final ImmutableList A0C;
    public final String A0D;
    public final boolean A0E;

    public C31755Es2(Context context, GroupInviteLinkData groupInviteLinkData, ThreadSummary threadSummary, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, ImmutableList immutableList, String str, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        C24750yX.A0J(interfaceC36423HSd, fn5);
        C24750yX.A0G(immutableList, 10);
        C24750yX.A0G(context, 14);
        this.A0B = c30246EEu;
        this.A0A = interfaceC36423HSd;
        this.A09 = fn5;
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A05 = i4;
        this.A04 = i5;
        this.A08 = threadSummary;
        this.A0C = immutableList;
        this.A0E = z;
        this.A00 = i6;
        this.A0D = str;
        this.A06 = context;
        this.A07 = groupInviteLinkData;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31755Es2) {
                C31755Es2 c31755Es2 = (C31755Es2) obj;
                if (!C24750yX.areEqual(this.A0B, c31755Es2.A0B) || !C24750yX.areEqual(this.A0A, c31755Es2.A0A) || this.A09 != c31755Es2.A09 || this.A01 != c31755Es2.A01 || this.A03 != c31755Es2.A03 || this.A02 != c31755Es2.A02 || this.A05 != c31755Es2.A05 || this.A04 != c31755Es2.A04 || !C24750yX.areEqual(this.A08, c31755Es2.A08) || !C24750yX.areEqual(this.A0C, c31755Es2.A0C) || this.A0E != c31755Es2.A0E || this.A00 != c31755Es2.A00 || !C24750yX.areEqual(this.A0D, c31755Es2.A0D) || !C24750yX.areEqual(this.A06, c31755Es2.A06) || !C24750yX.areEqual(this.A07, c31755Es2.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A06, (((AbstractC56782gY.A01(AnonymousClass002.A03(this.A0C, (((((((((((AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A0A, C18N.A06(this.A0B))) + this.A01) * 31) + this.A03) * 31) + this.A02) * 31) + this.A05) * 31) + this.A04) * 31) + AnonymousClass001.A00(this.A08)) * 31), this.A0E) + this.A00) * 31) + C18P.A05(this.A0D)) * 31) + AbstractC93734aB.A02(this.A07);
    }
}
