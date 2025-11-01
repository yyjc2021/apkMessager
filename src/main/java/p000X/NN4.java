package p000X;

import android.content.Context;
import android.util.Patterns;
import com.facebook.growth.model.Birthday;
import com.facebook.growth.model.DeviceOwnerData;
import com.facebook.growth.model.FullName;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NN4 {
    public int A00;
    public Context A01;
    public C46758MOm A02;
    public C48690NKr A03;
    public C0M4 A04;
    public C0M4 A05;
    public PhoneNumberUtil A06;
    public String A07;
    public String[] A08;
    public volatile DeviceOwnerData A09;

    public static ListenableFuture A00(NN4 nn4) {
        if (nn4.A09 != null) {
            return C1E6.A09(nn4.A09);
        }
        nn4.A09 = new DeviceOwnerData();
        boolean zA1X = C18N.A1X(C18N.A0N(nn4.A05), 18300245762908807L);
        C4GA c4ga = (C4GA) nn4.A04.get();
        if (!zA1X) {
            return LAp.A00(c4ga, nn4, 10);
        }
        String strA0Y = AnonymousClass001.A0Y(nn4);
        Context context = nn4.A01;
        if (context != null) {
            strA0Y = AbstractC10760Rg.A0k(strA0Y, "_", AnonymousClass001.A0Y(context));
        }
        return c4ga.DCo(strA0Y, new LAp(nn4, 10));
    }

    private String A01(String str) {
        if (!AbstractC29281Ij.A09(str)) {
            String strTrimFrom = CharMatcher.Whitespace.INSTANCE.mo404or(CharMatcher.anyOf(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)).trimFrom(str);
            if (!AbstractC29281Ij.A09(strTrimFrom) && !C18O.A1V(strTrimFrom, Patterns.PHONE) && !C18O.A1V(strTrimFrom, Patterns.EMAIL_ADDRESS)) {
                for (String str2 : this.A08) {
                    if (!str2.equalsIgnoreCase(strTrimFrom)) {
                    }
                }
                return strTrimFrom;
            }
        }
        return null;
    }

    public static void A02(DeviceOwnerData deviceOwnerData, NN4 nn4) {
        Birthday birthday;
        ImmutableList immutableListCopyOf;
        ImmutableList immutableListCopyOf2;
        Birthday birthday2;
        if (deviceOwnerData != null) {
            DeviceOwnerData deviceOwnerData2 = nn4.A09;
            Preconditions.checkNotNull(deviceOwnerData2);
            synchronized (deviceOwnerData2) {
                birthday = deviceOwnerData2.A00;
            }
            if (birthday == null) {
                DeviceOwnerData deviceOwnerData3 = nn4.A09;
                Preconditions.checkNotNull(deviceOwnerData3);
                synchronized (deviceOwnerData) {
                    birthday2 = deviceOwnerData.A00;
                }
                synchronized (deviceOwnerData3) {
                    deviceOwnerData3.A00 = birthday2;
                }
            }
            C4GG it = deviceOwnerData.A00().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (!AbstractC29281Ij.A09(strA0h)) {
                    String strTrim = strA0h.trim();
                    if (C18O.A1V(strTrim, Patterns.EMAIL_ADDRESS)) {
                        DeviceOwnerData deviceOwnerData4 = nn4.A09;
                        Preconditions.checkNotNull(deviceOwnerData4);
                        deviceOwnerData4.A03(strTrim);
                    }
                }
            }
            synchronized (deviceOwnerData) {
                immutableListCopyOf = ImmutableList.copyOf((Collection) deviceOwnerData.A04);
            }
            C4GG it2 = immutableListCopyOf.iterator();
            while (it2.hasNext()) {
                FullName fullName = (FullName) it2.next();
                if (fullName != null) {
                    String strA01 = nn4.A01(fullName.A01);
                    String strA012 = nn4.A01(fullName.A03);
                    String strA013 = nn4.A01(fullName.A02);
                    if (!AbstractC29281Ij.A09(strA01) || !AbstractC29281Ij.A09(strA012) || !AbstractC29281Ij.A09(strA013)) {
                        DeviceOwnerData deviceOwnerData5 = nn4.A09;
                        Preconditions.checkNotNull(deviceOwnerData5);
                        String str = fullName.A00;
                        FullName fullName2 = new FullName();
                        fullName2.A01 = strA01;
                        fullName2.A03 = strA012;
                        fullName2.A02 = strA013;
                        fullName2.A00 = str;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        synchronized (deviceOwnerData5) {
                            deviceOwnerData5.A04.add(fullName2);
                        }
                    }
                }
            }
            synchronized (deviceOwnerData) {
                immutableListCopyOf2 = ImmutableList.copyOf((Collection) deviceOwnerData.A05);
            }
            C4GG it3 = immutableListCopyOf2.iterator();
            while (it3.hasNext()) {
                A03(nn4, AnonymousClass001.A0h(it3));
            }
            if (AbstractC29281Ij.A09(nn4.A09.A01())) {
                DeviceOwnerData deviceOwnerData6 = nn4.A09;
                Preconditions.checkNotNull(deviceOwnerData6);
                deviceOwnerData6.A04(deviceOwnerData.A01());
            }
        }
    }

    public static void A03(NN4 nn4, String str) {
        String string;
        if (AbstractC29281Ij.A09(str)) {
            return;
        }
        String str2 = null;
        try {
            PhoneNumberUtil phoneNumberUtil = nn4.A06;
            String regionCodeForNumber = nn4.A07;
            Phonenumber$PhoneNumber phonenumber$PhoneNumber = phoneNumberUtil.parse(str, regionCodeForNumber);
            string = Long.toString(phonenumber$PhoneNumber.nationalNumber_);
            try {
                int countryCodeForRegion = nn4.A00;
                if (countryCodeForRegion == -1) {
                    countryCodeForRegion = phoneNumberUtil.getCountryCodeForRegion(regionCodeForNumber);
                    nn4.A00 = countryCodeForRegion;
                }
                if (countryCodeForRegion == phonenumber$PhoneNumber.countryCode_) {
                    str2 = regionCodeForNumber;
                } else {
                    regionCodeForNumber = phoneNumberUtil.getRegionCodeForNumber(phonenumber$PhoneNumber);
                    if (regionCodeForNumber != null) {
                        if (!regionCodeForNumber.equals("ZZ")) {
                            str2 = regionCodeForNumber;
                        }
                    }
                }
            } catch (NumberParseException unused) {
            }
        } catch (NumberParseException unused2) {
            string = null;
        }
        if (!AbstractC29281Ij.A09(string)) {
            DeviceOwnerData deviceOwnerData = nn4.A09;
            Preconditions.checkNotNull(deviceOwnerData);
            synchronized (deviceOwnerData) {
                deviceOwnerData.A05.add(string);
            }
        }
        if (AbstractC29281Ij.A09(str2)) {
            return;
        }
        DeviceOwnerData deviceOwnerData2 = nn4.A09;
        Preconditions.checkNotNull(deviceOwnerData2);
        if (AbstractC29281Ij.A09(deviceOwnerData2.A01())) {
            DeviceOwnerData deviceOwnerData3 = nn4.A09;
            Preconditions.checkNotNull(deviceOwnerData3);
            deviceOwnerData3.A04(str2);
        }
    }
}
