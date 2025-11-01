package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GDu */
/* loaded from: classes7.dex */
public final class C34232GDu {
    public final C273418w A00 = C273518x.A00(284);
    public final C273418w A02 = C273318u.A00(66265);
    public final C273418w A01 = AbstractC165607oQ.A0O();

    public final Uri A00(Long l, String str, String str2) {
        String strA03 = ((C0C9) C273418w.A0D(this.A00)).A03(l, str, str2);
        Uri uriA04 = null;
        if (strA03 == null) {
            return null;
        }
        try {
            uriA04 = C0C4.A04(strA03);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A01(C2LD c2ld, Integer num, String str, String str2) {
        boolean z;
        C2ME c2me = new C2ME();
        AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
        C1CS c1csA00 = C2LF.A00(str2 != null ? AbstractC18180ln.A0e(str2) : null);
        C79113lz c79113lzA0l = ECF.A0l();
        c79113lzA0l.A0C = c1csA00;
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        ECF.A1T(c79113lzA0l, enumC27841Bf, str);
        if (num != null) {
            z = num.intValue() == 22;
        }
        c79113lzA0l.A0P = z;
        c2me.A01(c79113lzA0l.A00());
        if (c2ld == null) {
            c2ld = C2LD.A0L;
        }
        c2me.A03(c2ld);
        ThreadParticipant threadParticipant = new ThreadParticipant(c2me);
        C2ME c2me2 = new C2ME();
        C1CS c1cs = ECH.A0i(this.A02).A0s;
        C79113lz c79113lzA0l2 = ECF.A0l();
        c79113lzA0l2.A0C = c1cs;
        ECF.A1T(c79113lzA0l2, enumC27841Bf, ECH.A0i(this.A02).A17);
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) threadParticipant, (Object) ECI.A0Q(c79113lzA0l2, c2me2));
        C24750yX.A0C(immutableListM412of);
        return immutableListM412of;
    }

    public final ImmutableList A02(String str, String str2) {
        String[] strArrSplit;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        String str3 = ECH.A0i(this.A02).A17;
        String[] strArrSplit2 = str == null ? new String[]{str3} : TextUtils.split(AbstractC10760Rg.A0b(str3, str, ','), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        if (str2 == null) {
            strArrSplit = new String[]{String.valueOf(ECH.A0i(this.A02).A0s.dbValue)};
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(ECH.A0i(this.A02).A0s.dbValue);
            sbA0k.append(',');
            strArrSplit = TextUtils.split(AnonymousClass001.A0e(str2, sbA0k), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            C24750yX.A0C(strArrSplit);
        }
        int length = strArrSplit2.length;
        int length2 = strArrSplit.length;
        if (length != length2) {
            C273418w.A06(this.A01).DBI("MsysResultsFetcherHelper", AbstractC10760Rg.A0q("Lists of recipient ids (size of ", ") and participant restriction types (size of ", ") are of different lengths.", length, length2));
            return null;
        }
        for (int i = 0; i < length; i++) {
            C2ME c2me = new C2ME();
            AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
            C1CS c1csA00 = C2LF.A00(AbstractC18180ln.A0e(strArrSplit[i]));
            C79113lz c79113lzA0l = ECF.A0l();
            c79113lzA0l.A0C = c1csA00;
            ECF.A1T(c79113lzA0l, EnumC27841Bf.FACEBOOK, strArrSplit2[i]);
            builderA0x.add((Object) ECI.A0Q(c79113lzA0l, c2me));
        }
        return builderA0x.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A03(String str, String str2, String str3, String str4, String str5, String str6) {
        C0NH c0nhA06;
        StringBuilder sbA0k;
        String[] strArrSplit;
        int i;
        int length;
        int length2;
        boolean z;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0 || str4 == null || str4.length() == 0) {
            c0nhA06 = C273418w.A06(this.A01);
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("One or more of the required fields to parse group participants is null or empty.\nPicture URLs is null/empty: ");
            if (str2 != null) {
                boolean z2 = str2.length() == 0;
                sbA0k.append(z2);
                sbA0k.append(".\nFallback URLs null/empty: ");
                if (str3 != null) {
                    boolean z3 = str3.length() == 0;
                    sbA0k.append(z3);
                    sbA0k.append("\nURL expiration timestamps null/empty: ");
                    sbA0k.append(str4 == null || str4.length() == 0);
                }
            }
        } else {
            String str7 = ECH.A0i(this.A02).A17;
            String[] strArrSplit2 = str == null ? new String[]{str7} : TextUtils.split(AbstractC10760Rg.A0b(str7, str, ','), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String[] strArrSplit3 = TextUtils.split(str2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String[] strArrSplit4 = TextUtils.split(str3, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String[] strArrSplit5 = TextUtils.split(str4, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            if (str5 == null) {
                strArrSplit = new String[]{String.valueOf(ECH.A0i(this.A02).A0s.dbValue)};
            } else {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(ECH.A0i(this.A02).A0s.dbValue);
                sbA0k2.append(',');
                strArrSplit = TextUtils.split(AnonymousClass001.A0e(str5, sbA0k2), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            if (ECH.A0i(this.A02).A07) {
                i = 22;
            } else if (ECH.A0i(this.A02).A05) {
                i = 20;
            } else if (ECH.A0i(this.A02).A1z) {
                i = 3;
            } else if (ECH.A0i(this.A02).A2E) {
                i = 2;
            } else if (ECH.A0i(this.A02).A23) {
                i = 11;
            } else if (ECH.A0i(this.A02).A24) {
                i = 12;
            } else {
                C1CR c1cr = ECH.A0i(this.A02).A0X;
                C24750yX.A0C(c1cr);
                int iOrdinal = c1cr.ordinal();
                i = 1;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        i = 5;
                        if (iOrdinal != 2) {
                            i = 4;
                            if (iOrdinal != 5) {
                                i = 10;
                                if (iOrdinal != 6) {
                                    i = 0;
                                }
                            }
                        }
                    } else {
                        i = 7;
                    }
                }
            }
            String[] strArrSplit6 = str6 == null ? new String[]{String.valueOf(i)} : TextUtils.split(AbstractC10760Rg.A0Q(str6, ',', i), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            int length3 = strArrSplit2.length;
            int length4 = strArrSplit3.length;
            if (length3 == length4 && strArrSplit6.length == length3 && length4 == (length = strArrSplit4.length) && length == (length2 = strArrSplit5.length) && length2 == strArrSplit.length) {
                for (int i2 = 0; i2 < length3; i2++) {
                    C2ME c2me = new C2ME();
                    AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
                    String str8 = strArrSplit[i2];
                    C24750yX.A0A(str8);
                    C1CS c1csA00 = C2LF.A00(AbstractC18180ln.A0e(str8));
                    C79113lz c79113lzA0l = ECF.A0l();
                    c79113lzA0l.A0C = c1csA00;
                    ECF.A1T(c79113lzA0l, EnumC27841Bf.FACEBOOK, strArrSplit2[i2]);
                    C0C9 c0c9 = (C0C9) C273418w.A0D(this.A00);
                    String str9 = strArrSplit3[i2];
                    String str10 = strArrSplit4[i2];
                    String str11 = strArrSplit5[i2];
                    C24750yX.A0A(str11);
                    c79113lzA0l.A0G = c0c9.A03(AbstractC18180ln.A0g(str11), str9, str10);
                    String str12 = strArrSplit6[i2];
                    C24750yX.A0A(str12);
                    Integer numA0e = AbstractC18180ln.A0e(str12);
                    if (numA0e != null) {
                        z = true;
                        if (numA0e.intValue() != 22) {
                            z = false;
                        }
                    }
                    c79113lzA0l.A0P = z;
                    builderA0x.add((Object) ECI.A0Q(c79113lzA0l, c2me));
                }
                return builderA0x.build();
            }
            c0nhA06 = C273418w.A06(this.A01);
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Required fields to parse group participants are not all the same size.\nNumber of recipient ids: ");
            sbA0k.append(length3);
            sbA0k.append(".\nNumber of participant ContactExactTypes: ");
            sbA0k.append(strArrSplit6.length);
            sbA0k.append(".\nNumber of picture URLs: ");
            sbA0k.append(length4);
            sbA0k.append(".\nNumber of fallback URLs: ");
            sbA0k.append(strArrSplit4.length);
            sbA0k.append("\nNumber of URL expiration timestamps: ");
            sbA0k.append(strArrSplit5.length);
            sbA0k.append("\nNumber of participant restriction types: ");
            sbA0k.append(strArrSplit.length);
        }
        c0nhA06.DBI("MsysResultsFetcherHelper", AnonymousClass001.A0g(sbA0k, '.'));
        return null;
    }
}
