package p000X;

import java.util.Map;

/* renamed from: X.BQj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23906BQj extends C0JW {
    public C23941BRs A00;
    public C23941BRs A01;
    public C23941BRs A02;
    public C1CQ A03;
    public Boolean A04;
    public String A05;
    public String A06;
    public String A07;
    public Map A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23906BQj) {
                C23906BQj c23906BQj = (C23906BQj) obj;
                if (!C24750yX.areEqual(this.A07, c23906BQj.A07) || !C24750yX.areEqual(this.A05, c23906BQj.A05) || this.A03 != c23906BQj.A03 || !C24750yX.areEqual(this.A06, c23906BQj.A06) || !C24750yX.areEqual(this.A08, c23906BQj.A08) || !C24750yX.areEqual(this.A04, c23906BQj.A04) || !C24750yX.areEqual(this.A02, c23906BQj.A02) || !C24750yX.areEqual(this.A00, c23906BQj.A00) || !C24750yX.areEqual(this.A01, c23906BQj.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((C18P.A05(this.A07) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImmersiveProfileUserItem(userId=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC165597oP.A00(58));
        sbA0k.append(this.A05);
        sbA0k.append(", friendshipStatus=");
        sbA0k.append(this.A03);
        sbA0k.append(", profilePictureUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", profileUserItem=");
        sbA0k.append(this.A08);
        sbA0k.append(", isLockedProfile=");
        sbA0k.append(this.A04);
        sbA0k.append(", mutualFriends=");
        sbA0k.append(this.A02);
        sbA0k.append(", commonChats=");
        sbA0k.append(this.A00);
        sbA0k.append(", commonCommunities=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
