package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;
import p000X.EnumC40011Iya;

/* loaded from: classes7.dex */
public final class BookingRequestDetail implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(38);
    public long A00;
    public EnumC40011Iya A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                BookingRequestDetail bookingRequestDetail = (BookingRequestDetail) obj;
                if (this.A00 == bookingRequestDetail.A00) {
                    String str = this.A07;
                    String str2 = bookingRequestDetail.A07;
                    if (str != null) {
                        if (str.equals(str2)) {
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    String str3 = this.A08;
                    String str4 = bookingRequestDetail.A08;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
                    if (this.A01 == bookingRequestDetail.A01) {
                        String str5 = this.A02;
                        String str6 = bookingRequestDetail.A02;
                        if (str5 != null) {
                            if (!str5.equals(str6)) {
                                return false;
                            }
                        } else if (str6 != null) {
                            return false;
                        }
                        String str7 = this.A05;
                        String str8 = bookingRequestDetail.A05;
                        if (str7 != null) {
                            if (!str7.equals(str8)) {
                                return false;
                            }
                        } else if (str8 != null) {
                            return false;
                        }
                        String str9 = this.A04;
                        String str10 = bookingRequestDetail.A04;
                        if (str9 != null) {
                            if (!str9.equals(str10)) {
                                return false;
                            }
                        } else if (str10 != null) {
                            return false;
                        }
                        String str11 = this.A03;
                        String str12 = bookingRequestDetail.A03;
                        if (str11 != null) {
                            if (!str11.equals(str12)) {
                                return false;
                            }
                        } else if (str12 != null) {
                            return false;
                        }
                        String str13 = this.A06;
                        String str14 = bookingRequestDetail.A06;
                        if (str13 != null) {
                            if (!str13.equals(str14)) {
                                return false;
                            }
                        } else if (str14 != null) {
                            return false;
                        }
                        String str15 = this.A09;
                        String str16 = bookingRequestDetail.A09;
                        if (str15 != null) {
                            if (!str15.equals(str16)) {
                                return false;
                            }
                        } else if (str16 != null) {
                            return false;
                        }
                        String str17 = this.A0A;
                        String str18 = bookingRequestDetail.A0A;
                        if (str17 != null) {
                            return str17.equals(str18);
                        }
                        if (str18 == null) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = (((((((((AbstractC22364AkP.A00(this.A00, ((((((C18P.A06(this.A07) * 31) + C18P.A06(this.A08)) * 31) + AnonymousClass001.A03(this.A01)) * 31) + C18P.A06(this.A02)) * 31) + C18P.A06(this.A05)) * 31) + C18P.A06(this.A04)) * 31) + C18P.A06(this.A03)) * 31) + C18P.A06(this.A06)) * 31) + C18P.A06(this.A09)) * 31;
        String str = this.A0A;
        return iA00 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String strA03;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        EnumC40011Iya enumC40011Iya = this.A01;
        if (enumC40011Iya == null || (strA03 = enumC40011Iya.toString()) == null) {
            strA03 = C24750yX.A03(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        }
        parcel.writeString(strA03);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A06);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
    }
}
