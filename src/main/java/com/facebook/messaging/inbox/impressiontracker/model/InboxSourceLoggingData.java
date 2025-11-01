package com.facebook.messaging.inbox.impressiontracker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC10760Rg;
import p000X.C0JW;
import p000X.C0RG;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C2L6;
import p000X.C61592qo;
import p000X.ECE;

/* loaded from: classes2.dex */
public final class InboxSourceLoggingData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(23);
    public final Integer A00;
    public final String A01;
    public final String A02;

    public InboxSourceLoggingData(String str, Integer num, String str2) {
        this.A02 = str;
        this.A00 = num;
        this.A01 = str2;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SEE_MORE";
            case 2:
                return "PLATFORM_TAB";
            case 3:
                return "PLATFORM_TAB_CATEGORY";
            case 4:
                return "DISCOVER_TAB_M4";
            case 5:
                return "GROUPS_TAB";
            case 6:
                return "WORKCHAT_DISCOVERY_TAB";
            case 7:
                return "MORE_DRAWER_BROWSE";
            case 8:
                return "RECENT_THREAD_LIST";
            case 9:
                return "BUSINESS_TAB";
            case 10:
                return "MESSAGE_REQUEST_LIST";
            case 11:
                return "FILTERED_REQUEST_LIST";
            case 12:
                return "FOLDER_THREAD_LIST";
            default:
                return "THREAD_LIST";
        }
    }

    public final void A01(C2L6 c2l6) {
        String str;
        c2l6.A0r("st", "MESSENGER_INBOX2");
        Integer num = C0RG.A00;
        Integer num2 = this.A00;
        if (num == num2 || num2 == null) {
            return;
        }
        switch (num2.intValue()) {
            case 1:
                str = "SEE_MORE";
                break;
            case 2:
                str = "PLATFORM_TAB";
                break;
            case 3:
                str = "PLATFORM_TAB_CATEGORY";
                break;
            case 4:
                str = "DISCOVER_TAB_M4";
                break;
            case 5:
                str = "GROUPS_TAB";
                break;
            case 6:
                str = "WORKCHAT_DISCOVERY_TAB";
                break;
            case 7:
                str = "MORE_DRAWER_BROWSE";
                break;
            case 8:
                str = "RECENT_THREAD_LIST";
                break;
            case 9:
                str = "BUSINESS_TAB";
                break;
            case 10:
                str = "MESSAGE_REQUEST_LIST";
                break;
            case 11:
                str = "FILTERED_REQUEST_LIST";
                break;
            case 12:
                str = "FOLDER_THREAD_LIST";
                break;
            default:
                str = "THREAD_LIST";
                break;
        }
        c2l6.A0r("src", str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InboxSourceLoggingData) {
                InboxSourceLoggingData inboxSourceLoggingData = (InboxSourceLoggingData) obj;
                if (!C24750yX.areEqual(this.A02, inboxSourceLoggingData.A02) || this.A00 != inboxSourceLoggingData.A00 || !C24750yX.areEqual(this.A01, inboxSourceLoggingData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = C18P.A05(this.A02) * 31;
        Integer num = this.A00;
        int iA03 = (iA05 + (num == null ? 0 : C18Q.A03(num, A00(num)))) * 31;
        String str = this.A01;
        return iA03 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.A02;
        String strA00 = ECE.A00(231);
        Integer num = this.A00;
        return AbstractC10760Rg.A14("InboxSourceLoggingData(serviceType=", str, strA00, num != null ? A00(num) : StrictModeDI.empty, ", categoryId=", this.A01, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
        parcel.writeString(this.A01);
    }

    public InboxSourceLoggingData() {
        this(null, null, null);
    }
}
