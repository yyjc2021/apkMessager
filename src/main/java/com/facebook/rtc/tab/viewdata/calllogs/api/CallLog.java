package com.facebook.rtc.tab.viewdata.calllogs.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;
import p000X.AbstractC165597oP;
import p000X.AbstractC165617oR;
import p000X.AbstractC36434HSp;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes7.dex */
public final class CallLog extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(50);
    public final long A00;
    public final ThreadKey A01;
    public final long A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;
    public final boolean A0A;

    public CallLog(ThreadKey threadKey, Integer num, String str, String str2, String str3, String str4, List list, long j, long j2, boolean z, boolean z2) {
        C18Q.A0W(threadKey, str, str2);
        AbstractC165617oR.A1V(num, 6, list);
        this.A01 = threadKey;
        this.A07 = str;
        this.A06 = str2;
        this.A00 = j;
        this.A02 = j2;
        this.A03 = num;
        this.A0A = z;
        this.A09 = z2;
        this.A05 = str3;
        this.A04 = str4;
        this.A08 = list;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return AbstractC36434HSp.A00(80);
            case 2:
                return "MISSED";
            default:
                return "INCOMING";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallLog) {
                CallLog callLog = (CallLog) obj;
                if (!C24750yX.areEqual(this.A01, callLog.A01) || !C24750yX.areEqual(this.A07, callLog.A07) || !C24750yX.areEqual(this.A06, callLog.A06) || this.A00 != callLog.A00 || this.A02 != callLog.A02 || this.A03 != callLog.A03 || this.A0A != callLog.A0A || this.A09 != callLog.A09 || !C24750yX.areEqual(this.A05, callLog.A05) || !C24750yX.areEqual(this.A04, callLog.A04) || !C24750yX.areEqual(this.A08, callLog.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A00, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, C18N.A06(this.A01)))));
        Integer num = this.A03;
        return C18N.A07(this.A08, (((AbstractC56782gY.A01(AbstractC56782gY.A01((iA01 + C18Q.A03(num, A00(num))) * 31, this.A0A), this.A09) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A04(this.A04)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallLog(threadKey=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC165597oP.A00(60));
        sbA0k.append(this.A07);
        sbA0k.append(", messageId=");
        sbA0k.append(this.A06);
        sbA0k.append(", callTime=");
        sbA0k.append(this.A00);
        sbA0k.append(", callDuration=");
        sbA0k.append(this.A02);
        sbA0k.append(", callState=");
        Integer num = this.A03;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(", isVideo=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isSeen=");
        sbA0k.append(this.A09);
        sbA0k.append(", itemTitle=");
        sbA0k.append(this.A05);
        sbA0k.append(", itemSubtitle=");
        sbA0k.append(this.A04);
        sbA0k.append(", groupedCallLogIDs=");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A02);
        parcel.writeString(A00(this.A03));
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeStringList(this.A08);
    }
}
