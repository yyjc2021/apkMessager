package com.facebook.abtest.p003qe.protocol.sync.user;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C48760NRu;
import p000X.ECI;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class SyncQuickExperimentUserInfoResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(50);
    public ImmutableMap A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public SyncQuickExperimentUserInfoResult(Parcel parcel) {
        this.A01 = parcel.readString();
        this.A02 = parcel.readString();
        this.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A04 = ECI.A1Z(parcel);
        this.A03 = parcel.readString();
        this.A00 = ImmutableMap.copyOf((Map) parcel.readHashMap(SyncQuickExperimentUserInfoResult.class.getClassLoader()));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SyncQuickExperimentUserInfoResult)) {
            return false;
        }
        SyncQuickExperimentUserInfoResult syncQuickExperimentUserInfoResult = (SyncQuickExperimentUserInfoResult) obj;
        return Objects.equal(this.A01, syncQuickExperimentUserInfoResult.A01) && Objects.equal(this.A02, syncQuickExperimentUserInfoResult.A02) && this.A05 == syncQuickExperimentUserInfoResult.A05 && this.A04 == syncQuickExperimentUserInfoResult.A04 && Objects.equal(this.A03, syncQuickExperimentUserInfoResult.A03) && Objects.equal(this.A00, ImmutableMap.copyOf((Map) syncQuickExperimentUserInfoResult.A00));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, Boolean.valueOf(this.A05), Boolean.valueOf(this.A04), this.A03, this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A03);
        parcel.writeMap(this.A00);
    }
}
