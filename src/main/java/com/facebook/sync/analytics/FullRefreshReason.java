package com.facebook.sync.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19000nL;
import p000X.AbstractC29281Ij;
import p000X.C51248OoS;
import p000X.FLA;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FullRefreshReason implements Parcelable {
    public FLA A00;
    public String A01;
    public static final FullRefreshReason A06 = new FullRefreshReason(FLA.NO_EXISTING_SYNC_TOKEN, null);
    public static final FullRefreshReason A05 = new FullRefreshReason(FLA.NO_EXISTING_SEQUENCE_ID, null);
    public static final FullRefreshReason A03 = new FullRefreshReason(FLA.ERROR_CODE_FROM_SERVER, null);
    public static final FullRefreshReason A08 = new FullRefreshReason(FLA.USER_REQUESTED, null);
    public static final FullRefreshReason A07 = new FullRefreshReason(FLA.RECOVERY_FROM_UNCAUGHT_EXCEPTION, null);
    public static final FullRefreshReason A04 = new FullRefreshReason(FLA.NONE, null);
    public static final FullRefreshReason A02 = new FullRefreshReason(FLA.AFTER_HIGH_MESSAGES_PER_SECOND, "force full refresh after app exits High Messages Per Second mode");
    public static final Parcelable.Creator CREATOR = new C51248OoS(48);

    public FullRefreshReason(FLA fla, String str) {
        this.A00 = fla;
        this.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static FullRefreshReason A00(String str) {
        if (!AbstractC29281Ij.A0A(str)) {
            String[] strArrSplit = str.split(":", 2);
            if (strArrSplit.length == 2) {
                try {
                    return new FullRefreshReason(FLA.valueOf(strArrSplit[0]), strArrSplit[1]);
                } catch (Exception e) {
                    AbstractC19000nL.A03("FullRefreshReason", "Failed to parse FullRefreshReason from string: %s", e, str);
                    return A04;
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String strA0Z = AbstractC10760Rg.A0Z(this.A00.toString(), ":");
        String str = this.A01;
        return str == null ? strA0Z : AbstractC10760Rg.A0Z(strA0Z, str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A01);
    }
}
