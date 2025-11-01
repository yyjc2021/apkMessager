package com.facebook.messaging.montage.logging;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C6HV;
import p000X.ECJ;
import p000X.ECL;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MontagePostReliabilityLogging implements Parcelable {
    public static volatile String A0D;
    public static final Parcelable.Creator CREATOR = EDQ.A00(76);
    public C6HV A00;
    public ImmutableMap A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Set A0C;

    public MontagePostReliabilityLogging(C6HV c6hv, ImmutableMap immutableMap, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Set set) {
        C2N6.A07(str, "composerEntryPicker");
        this.A03 = str;
        C2N6.A07(str2, "composerPostSource");
        this.A04 = str2;
        C2N6.A07(str3, "contentType");
        this.A05 = str3;
        this.A00 = c6hv;
        C2N6.A07(str4, "entryPointName");
        this.A06 = str4;
        C2N6.A07(str5, "offlineThreadingId");
        this.A07 = str5;
        this.A01 = immutableMap;
        this.A02 = num;
        C2N6.A07(str6, "sessionId");
        this.A08 = str6;
        C2N6.A07(str7, "sourceSurface");
        this.A09 = str7;
        this.A0A = str8;
        C2N6.A07(str9, "targetType");
        this.A0B = str9;
        this.A0C = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String A00() {
        if (this.A0C.contains("targetId")) {
            return this.A0A;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = "-1";
                }
            }
        }
        return A0D;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontagePostReliabilityLogging) {
                MontagePostReliabilityLogging montagePostReliabilityLogging = (MontagePostReliabilityLogging) obj;
                if (!C24750yX.areEqual(this.A03, montagePostReliabilityLogging.A03) || !C24750yX.areEqual(this.A04, montagePostReliabilityLogging.A04) || !C24750yX.areEqual(this.A05, montagePostReliabilityLogging.A05) || this.A00 != montagePostReliabilityLogging.A00 || !C24750yX.areEqual(this.A06, montagePostReliabilityLogging.A06) || !C24750yX.areEqual(this.A07, montagePostReliabilityLogging.A07) || !C24750yX.areEqual(this.A01, montagePostReliabilityLogging.A01) || this.A02 != montagePostReliabilityLogging.A02 || !C24750yX.areEqual(this.A08, montagePostReliabilityLogging.A08) || !C24750yX.areEqual(this.A09, montagePostReliabilityLogging.A09) || !C24750yX.areEqual(A00(), montagePostReliabilityLogging.A00()) || !C24750yX.areEqual(this.A0B, montagePostReliabilityLogging.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A01, C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A03(this.A03))) * 31) + AbstractC165647oU.A08(this.A00))));
        Integer num = this.A02;
        return C2N6.A04(this.A0B, C2N6.A04(A00(), C2N6.A04(this.A09, C2N6.A04(this.A08, (iA04 * 31) + (num != null ? num.intValue() : -1)))));
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MontagePostReliabilityLogging{composerEntryPicker=");
        sbA0k.append(this.A03);
        sbA0k.append(", composerPostSource=");
        sbA0k.append(this.A04);
        sbA0k.append(", contentType=");
        sbA0k.append(this.A05);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A00);
        sbA0k.append(", entryPointName=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC56223RyW.A00(0));
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC93724aA.A00(106));
        sbA0k.append(this.A01);
        sbA0k.append(", postLoggingStatus=");
        Integer num = this.A02;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "INIT";
                    break;
                case 2:
                    str = "POST";
                    break;
                case 3:
                    str = "CANCEL";
                    break;
                default:
                    str = "ENTRY";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(AbstractC93724aA.A00(54));
        sbA0k.append(this.A08);
        sbA0k.append(", sourceSurface=");
        sbA0k.append(this.A09);
        sbA0k.append(", targetId=");
        sbA0k.append(A00());
        sbA0k.append(", targetType=");
        return AbstractC165647oU.A0b(this.A0B, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        C18P.A0x(parcel, this.A00);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        ImmutableMap immutableMap = this.A01;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeLong(AnonymousClass001.A07(ECL.A0B(parcel, c4ggA0Y)));
            }
        }
        C18P.A0y(parcel, this.A02);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        C18P.A10(parcel, this.A0A);
        parcel.writeString(this.A0B);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0C);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
