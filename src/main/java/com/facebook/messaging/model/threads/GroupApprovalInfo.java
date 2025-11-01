package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C51T;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class GroupApprovalInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(36);
    public final ImmutableList A00;
    public final boolean A01;
    public final boolean A02;

    @NeverInline
    public GroupApprovalInfo(Parcel parcel) {
        this.A02 = C51T.A0L(parcel);
        this.A01 = C51T.A0L(parcel);
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(ThreadJoinRequest.CREATOR);
        if (arrayListCreateTypedArrayList == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = ImmutableList.copyOf((Collection) arrayListCreateTypedArrayList);
    }

    public GroupApprovalInfo(ImmutableList immutableList) {
        this.A02 = false;
        this.A01 = false;
        this.A00 = immutableList;
    }

    public GroupApprovalInfo(ImmutableList immutableList, boolean z, boolean z2) {
        this.A02 = z2;
        this.A01 = z;
        this.A00 = immutableList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                GroupApprovalInfo groupApprovalInfo = (GroupApprovalInfo) obj;
                if (this.A02 != groupApprovalInfo.A02 || this.A01 != groupApprovalInfo.A01 || !C24750yX.areEqual(this.A00, groupApprovalInfo.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean z = this.A02;
        boolean z2 = this.A01;
        return (((((z ? 1 : 0) + 31) * 31) + (z2 ? 1 : 0)) * 31) + this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeTypedList(this.A00);
    }
}
