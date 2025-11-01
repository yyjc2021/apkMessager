package p000X;

import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.List;

/* renamed from: X.2eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55742eN {
    public final ZonedValue A00;
    public final Integer A01;
    public final Integer A02;
    public final Long A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final List A0B;
    public final List A0C;

    public C55742eN(ZonedValue zonedValue, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2) {
        this.A02 = num;
        this.A06 = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A01 = num2;
        this.A0A = str4;
        this.A03 = l;
        this.A05 = str5;
        this.A0C = list;
        this.A07 = str6;
        this.A0B = list2;
        this.A04 = str7;
        this.A00 = zonedValue;
    }

    public final C55742eN A00(ZonePolicy zonePolicy) {
        String str;
        final ZonedValue zonedValue = this.A00;
        if (zonedValue == null || zonePolicy == null) {
            return this;
        }
        try {
            Integer num = C0RG.A04;
            final int i = 0;
            String str2 = (String) AbstractC130916Dv.A01(new InterfaceC162707jE(this, zonedValue, i) { // from class: X.3T8

                /* renamed from: $t */
                public final int f320$t;
                public final Object A00;
                public final Object A01;

                {
                    this.f320$t = i;
                    this.A00 = zonedValue;
                    this.A01 = this;
                }

                @Override // p000X.InterfaceC162707jE
                public /* bridge */ /* synthetic */ Object get() {
                    try {
                        if (this.f320$t != 0) {
                            C48442Bl c48442Bl = (C48442Bl) AbstractC130916Dv.A02((ZonedValue) this.A00);
                            return ((C55742eN) this.A01).A02 == C0RG.A00 ? c48442Bl.A05 : c48442Bl.A03;
                        }
                        C48442Bl c48442Bl2 = (C48442Bl) AbstractC130916Dv.A02((ZonedValue) this.A00);
                        return ((C55742eN) this.A01).A02 == C0RG.A00 ? c48442Bl2.A04 : c48442Bl2.A02;
                    } catch (C79413mX unused) {
                        return null;
                    }
                }
            }, zonePolicy, num);
            try {
                final int i2 = 1;
                str = (String) AbstractC130916Dv.A01(new InterfaceC162707jE(this, zonedValue, i2) { // from class: X.3T8

                    /* renamed from: $t */
                    public final int f320$t;
                    public final Object A00;
                    public final Object A01;

                    {
                        this.f320$t = i2;
                        this.A00 = zonedValue;
                        this.A01 = this;
                    }

                    @Override // p000X.InterfaceC162707jE
                    public /* bridge */ /* synthetic */ Object get() {
                        try {
                            if (this.f320$t != 0) {
                                C48442Bl c48442Bl = (C48442Bl) AbstractC130916Dv.A02((ZonedValue) this.A00);
                                return ((C55742eN) this.A01).A02 == C0RG.A00 ? c48442Bl.A05 : c48442Bl.A03;
                            }
                            C48442Bl c48442Bl2 = (C48442Bl) AbstractC130916Dv.A02((ZonedValue) this.A00);
                            return ((C55742eN) this.A01).A02 == C0RG.A00 ? c48442Bl2.A04 : c48442Bl2.A02;
                        } catch (C79413mX unused) {
                            return null;
                        }
                    }
                }, zonePolicy, num);
            } catch (C79413mX unused) {
                str = null;
            }
            if (str2 != null || str != null) {
                Integer num2 = this.A02;
                String str3 = this.A09;
                Integer num3 = this.A01;
                String str4 = this.A0A;
                return new C55742eN(zonedValue, num2, num3, this.A03, str2, str, str3, str4, this.A05, this.A07, str4, this.A0C, this.A0B);
            }
        } catch (C79413mX unused2) {
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C55742eN c55742eN = (C55742eN) obj;
                String str = this.A06;
                String str2 = c55742eN.A06;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                String str3 = this.A08;
                String str4 = c55742eN.A08;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
                Integer num = this.A01;
                Integer num2 = c55742eN.A01;
                if (num != null) {
                    if (!num.equals(num2)) {
                        return false;
                    }
                } else if (num2 != null) {
                    return false;
                }
                ZonedValue zonedValue = this.A00;
                ZonedValue zonedValue2 = c55742eN.A00;
                if (zonedValue != null) {
                    return zonedValue.equals(zonedValue2);
                }
                if (zonedValue2 == null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = ((((C18P.A06(this.A06) * 31) + C18P.A06(this.A08)) * 31) + C18P.A03(this.A01)) * 31;
        ZonedValue zonedValue = this.A00;
        return iA06 + (zonedValue != null ? zonedValue.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AttributionSurfaceScope{mClassName='");
        sbA0k.append(this.A06);
        sbA0k.append("', mModule='");
        sbA0k.append(this.A08);
        sbA0k.append("', mFragmentId=");
        sbA0k.append(this.A01);
        sbA0k.append(", mTapPoint='");
        sbA0k.append(this.A09);
        sbA0k.append("', mTimestamp='");
        sbA0k.append(this.A0A);
        sbA0k.append("', mBookmarkId=");
        sbA0k.append(this.A03);
        sbA0k.append(", mBookmarkTypeName='");
        sbA0k.append(this.A05);
        sbA0k.append("', mPrivateNavEventData='");
        sbA0k.append(AnonymousClass001.A1S(this.A00));
        return AnonymousClass001.A0e("'}", sbA0k);
    }
}
