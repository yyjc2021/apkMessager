package com.facebook.messaging.model.threads;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.workshared.syncedgroups.model.WorkSyncGroupModelData;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC30393ELc;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2Mz;
import p000X.C50902Mt;
import p000X.C51T;
import p000X.C5XY;
import p000X.C61592qo;
import p000X.EnumC30397ELg;

/* loaded from: classes2.dex */
public final class GroupThreadData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(37);
    public final long A00;
    public final long A01;
    public final long A02;
    public final MessengerJoinRequestApprovalSetting A03;
    public final GroupThreadAssociatedObject A04;
    public final C2Mz A05;
    public final JoinableInfo A06;
    public final SyncedGroupData A07;
    public final WorkSyncGroupModelData A08;
    public final ImmutableList A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public GroupThreadData(Parcel parcel) {
        ImmutableList immutableListCopyOf;
        this.A0A = parcel.readString();
        this.A04 = (GroupThreadAssociatedObject) C18O.A07(parcel, GroupThreadAssociatedObject.class);
        this.A0G = C51T.A0L(parcel);
        this.A01 = parcel.readLong();
        Parcelable parcelableA07 = C18O.A07(parcel, JoinableInfo.class);
        if (parcelableA07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A06 = (JoinableInfo) parcelableA07;
        this.A0B = parcel.readString();
        this.A0D = C51T.A0L(parcel);
        this.A02 = parcel.readLong();
        this.A0E = C51T.A0L(parcel);
        Enum enumA06 = C51T.A06(parcel, C2Mz.class);
        if (enumA06 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A05 = (C2Mz) enumA06;
        MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting = (MessengerJoinRequestApprovalSetting) C51T.A06(parcel, MessengerJoinRequestApprovalSetting.class);
        this.A03 = messengerJoinRequestApprovalSetting == null ? MessengerJoinRequestApprovalSetting.A04 : messengerJoinRequestApprovalSetting;
        this.A07 = (SyncedGroupData) C18O.A07(parcel, SyncedGroupData.class);
        this.A08 = (WorkSyncGroupModelData) C18O.A07(parcel, WorkSyncGroupModelData.class);
        this.A0H = C51T.A0L(parcel);
        this.A0F = C51T.A0L(parcel);
        this.A00 = parcel.readLong();
        this.A0C = parcel.readString();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = Build.VERSION.SDK_INT;
        ClassLoader classLoader = List.class.getClassLoader();
        if (i >= 33) {
            parcel.readList(arrayListA0t, classLoader, Serializable.class);
        } else {
            parcel.readList(arrayListA0t, classLoader);
        }
        if (arrayListA0t.isEmpty()) {
            immutableListCopyOf = null;
        } else {
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C24750yX.A0K(next, "null cannot be cast to non-null type kotlin.Int");
                arrayListA1R.add(next);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1R);
        }
        this.A09 = immutableListCopyOf;
    }

    public GroupThreadData(MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting, GroupThreadAssociatedObject groupThreadAssociatedObject, C2Mz c2Mz, JoinableInfo joinableInfo, SyncedGroupData syncedGroupData, WorkSyncGroupModelData workSyncGroupModelData, String str, String str2, long j, boolean z, boolean z2, boolean z3) {
        this.A0A = str;
        this.A04 = groupThreadAssociatedObject;
        this.A0G = z;
        this.A01 = j;
        this.A06 = joinableInfo;
        this.A0B = str2;
        this.A0D = z2;
        this.A02 = 0L;
        this.A0E = z3;
        this.A05 = c2Mz;
        this.A03 = messengerJoinRequestApprovalSetting;
        this.A07 = syncedGroupData;
        this.A08 = workSyncGroupModelData;
        this.A0H = false;
        this.A0F = false;
        this.A00 = 0L;
        this.A09 = null;
        this.A0C = null;
    }

    public final C5XY A00() {
        String str = this.A0B;
        return ("GROUP".equalsIgnoreCase(str) || !"CHAT_V2".equalsIgnoreCase(str)) ? C5XY.A03 : C5XY.A02;
    }

    public final boolean A01() {
        GroupThreadAssociatedObject groupThreadAssociatedObject = this.A04;
        if (groupThreadAssociatedObject == null) {
            return false;
        }
        EnumC30397ELg enumC30397ELg = EnumC30397ELg.A03;
        return AbstractC30393ELc.A00(groupThreadAssociatedObject.A02) == EnumC30397ELg.A03 && groupThreadAssociatedObject.A00 != null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                GroupThreadData groupThreadData = (GroupThreadData) obj;
                if (this.A0G != groupThreadData.A0G || this.A01 != groupThreadData.A01 || !C24750yX.areEqual(this.A0A, groupThreadData.A0A) || !C24750yX.areEqual(this.A04, groupThreadData.A04) || !C24750yX.areEqual(this.A06, groupThreadData.A06) || !C24750yX.areEqual(this.A0B, groupThreadData.A0B) || this.A0D != groupThreadData.A0D || this.A02 != groupThreadData.A02 || this.A0E != groupThreadData.A0E || this.A05 != groupThreadData.A05 || this.A03 != groupThreadData.A03 || !C24750yX.areEqual(this.A08, groupThreadData.A08) || this.A0H != groupThreadData.A0H || this.A0F != groupThreadData.A0F || this.A00 != groupThreadData.A00 || !C24750yX.areEqual(this.A09, groupThreadData.A09) || !C24750yX.areEqual(this.A0C, groupThreadData.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A0G), this.A0A, this.A04, this.A06, Long.valueOf(this.A01), this.A0B, Boolean.valueOf(this.A0D), Long.valueOf(this.A02), Boolean.valueOf(this.A0E), this.A05, this.A03, this.A08, Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0F), Long.valueOf(this.A00), this.A09, this.A0C});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0A);
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A0E ? 1 : 0);
        C51T.A0F(parcel, this.A05);
        C51T.A0F(parcel, this.A03);
        parcel.writeParcelable(this.A07, i);
        parcel.writeParcelable(this.A08, i);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A0C);
        parcel.writeList(this.A09);
    }

    public GroupThreadData(C50902Mt c50902Mt) {
        this.A0A = c50902Mt.A0B;
        this.A04 = c50902Mt.A04;
        this.A0G = c50902Mt.A0D;
        this.A01 = c50902Mt.A01;
        this.A06 = c50902Mt.A06;
        this.A0B = c50902Mt.A0C;
        this.A0D = c50902Mt.A0E;
        this.A02 = c50902Mt.A02;
        this.A0E = c50902Mt.A0F;
        this.A05 = c50902Mt.A05;
        this.A03 = c50902Mt.A03;
        this.A07 = c50902Mt.A07;
        this.A08 = c50902Mt.A08;
        this.A0H = c50902Mt.A0H;
        this.A0F = c50902Mt.A0G;
        this.A00 = c50902Mt.A00;
        this.A09 = c50902Mt.A09;
        this.A0C = c50902Mt.A0A;
    }
}
