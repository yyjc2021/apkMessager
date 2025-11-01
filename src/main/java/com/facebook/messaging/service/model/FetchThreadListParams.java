package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.MoreObjects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C61592qo;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;
import p000X.EnumC28211Dd;
import p000X.EnumC57382hd;

/* loaded from: classes2.dex */
public final class FetchThreadListParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(56);
    public final int A00;
    public final int A01;
    public final EnumC28211Dd A02;
    public final RequestPriority A03;
    public final EnumC28011By A04;
    public final EnumC28201Db A05;
    public final ThreadKey A06;
    public final EnumC57382hd A07;
    public final Integer A08;
    public final String A09;

    public FetchThreadListParams(EnumC28211Dd enumC28211Dd, RequestPriority requestPriority, EnumC28011By enumC28011By, EnumC28201Db enumC28201Db, ThreadKey threadKey, EnumC57382hd enumC57382hd, Integer num, String str, int i, int i2) {
        this.A02 = enumC28211Dd;
        this.A04 = enumC28011By;
        this.A06 = threadKey;
        this.A05 = enumC28201Db;
        this.A08 = num;
        this.A00 = i;
        this.A03 = requestPriority;
        this.A01 = i2;
        this.A09 = str;
        this.A07 = enumC57382hd;
        if (enumC28011By == null && threadKey == null && enumC57382hd == null) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
    }

    public FetchThreadListParams(Parcel parcel) {
        Integer num;
        String string = parcel.readString();
        this.A02 = string == null ? null : EnumC28211Dd.valueOf(string);
        String string2 = parcel.readString();
        this.A04 = string2 == null ? null : EnumC28011By.A00(string2);
        this.A06 = ThreadKey.A0Q(parcel.readString(), true);
        this.A05 = EnumC28201Db.valueOf(parcel.readString());
        String string3 = parcel.readString();
        if (string3.equals("NONE")) {
            num = C0RG.A00;
        } else {
            if (!string3.equals("STANDARD_GROUP")) {
                throw AnonymousClass001.A0L(string3);
            }
            num = C0RG.A01;
        }
        this.A08 = num;
        this.A00 = parcel.readInt();
        this.A03 = (RequestPriority) C18O.A07(parcel, RequestPriority.class);
        this.A01 = parcel.readInt();
        this.A09 = parcel.readString();
        String string4 = parcel.readString();
        this.A07 = Platform.stringIsNullOrEmpty(string4) ? null : EnumC57382hd.valueOf(string4);
    }

    public static String A00(Integer num) {
        return 1 - num.intValue() != 0 ? "NONE" : "STANDARD_GROUP";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                FetchThreadListParams fetchThreadListParams = (FetchThreadListParams) obj;
                if (this.A00 == fetchThreadListParams.A00 && this.A02 == fetchThreadListParams.A02) {
                    EnumC28011By enumC28011By = this.A04;
                    EnumC28011By enumC28011By2 = fetchThreadListParams.A04;
                    if (enumC28011By == null) {
                        if (enumC28011By2 == null) {
                        }
                    } else if (!enumC28011By.equals(enumC28011By2)) {
                        return false;
                    }
                    ThreadKey threadKey = this.A06;
                    ThreadKey threadKey2 = fetchThreadListParams.A06;
                    if (threadKey == null) {
                        if (threadKey2 != null) {
                            return false;
                        }
                    } else if (!threadKey.equals(threadKey2)) {
                        return false;
                    }
                    if (this.A05 == fetchThreadListParams.A05 && this.A08 == fetchThreadListParams.A08 && this.A03 == fetchThreadListParams.A03 && this.A07 == fetchThreadListParams.A07) {
                        String str = this.A09;
                        String str2 = fetchThreadListParams.A09;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (!str.equals(str2)) {
                            return false;
                        }
                        if (this.A01 == fetchThreadListParams.A01) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = ((((((AnonymousClass001.A03(this.A02) * 31) + AnonymousClass001.A03(this.A04)) * 31) + AnonymousClass001.A03(this.A06)) * 31) + AnonymousClass001.A03(this.A05)) * 31;
        Integer num = this.A08;
        int iA032 = (((((((((iA03 + (num != null ? C18Q.A03(num, A00(num)) : 0)) * 31) + this.A00) * 31) + AnonymousClass001.A03(this.A03)) * 31) + this.A01) * 31) + C18P.A06(this.A09)) * 31;
        EnumC57382hd enumC57382hd = this.A07;
        return iA032 + (enumC57382hd != null ? enumC57382hd.hashCode() : 0);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("dataFreshnessParam", this.A02);
        EnumC28011By enumC28011By = this.A04;
        stringHelper.add("folder", enumC28011By == null ? null : enumC28011By.name());
        ThreadKey threadKey = this.A06;
        stringHelper.add("parentThreadKey", threadKey != null ? threadKey.toString() : null);
        stringHelper.add("filter", this.A05.name());
        stringHelper.add("groupFilterType", A00(this.A08));
        stringHelper.add("maxToFetch", this.A00);
        stringHelper.add("requestPriority", this.A03.name());
        stringHelper.add("minToFetch", this.A01);
        stringHelper.add("pageAssignedAdminId", this.A09);
        stringHelper.add("virtualFolderName", this.A07);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        EnumC28211Dd enumC28211Dd = this.A02;
        parcel.writeString(enumC28211Dd == null ? null : enumC28211Dd.name());
        EnumC28011By enumC28011By = this.A04;
        parcel.writeString(enumC28011By == null ? null : enumC28011By.dbName);
        ThreadKey threadKey = this.A06;
        parcel.writeString(threadKey == null ? null : threadKey.toString());
        C18N.A1D(parcel, this.A05);
        parcel.writeString(A00(this.A08));
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A09);
        EnumC57382hd enumC57382hd = this.A07;
        parcel.writeString(enumC57382hd != null ? enumC57382hd.name() : null);
    }
}
