package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C186178pZ;
import p000X.C18M;
import p000X.C3KF;
import p000X.C4GG;
import p000X.C51T;

/* loaded from: classes5.dex */
public final class MarkThreadsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(64);
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final Integer A02;
    public final boolean A03;

    public MarkThreadsParams(Parcel parcel) {
        Integer num;
        String string = parcel.readString();
        if (string == null) {
            num = null;
        } else if (string.equals("READ")) {
            num = C0RG.A00;
        } else if (string.equals(C18M.A00(124))) {
            num = C0RG.A01;
        } else if (string.equals("SPAM")) {
            num = C0RG.A0C;
        } else if (string.equals("OTHER")) {
            num = C0RG.A0N;
        } else if (string.equals("INBOX")) {
            num = C0RG.A0Y;
        } else {
            if (!string.equals("PAGE_FOLLOW_UP")) {
                throw AnonymousClass001.A0L(string);
            }
            num = C0RG.A0j;
        }
        this.A02 = num;
        this.A03 = C51T.A0L(parcel);
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(MarkThreadFields.CREATOR);
        Preconditions.checkNotNull(arrayListCreateTypedArrayList);
        this.A00 = ImmutableList.copyOf((Collection) arrayListCreateTypedArrayList);
        ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(ThreadKey.CREATOR);
        Preconditions.checkNotNull(arrayListCreateTypedArrayList2);
        this.A01 = ImmutableList.copyOf((Collection) arrayListCreateTypedArrayList2);
    }

    public MarkThreadsParams(ImmutableList.Builder builder, Integer num, boolean z) {
        this.A02 = num;
        this.A03 = z;
        this.A00 = builder.build();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG it = this.A00.iterator();
        while (it.hasNext()) {
            builder2.add((Object) ((MarkThreadFields) it.next()).A06);
        }
        this.A01 = builder2.build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Integer num = this.A02;
        parcel.writeString(num == null ? null : C3KF.A01(num));
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeTypedList(this.A00);
        parcel.writeTypedList(this.A01);
    }
}
