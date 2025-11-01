package com.facebook.workchat.threadview.message.subthreadmetadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC118405he;

/* loaded from: classes8.dex */
public final class WorkChatSubthreadMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(19);
    public ImmutableList A00;
    public Integer A01;
    public Long A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WorkChatSubthreadMetadata) {
                WorkChatSubthreadMetadata workChatSubthreadMetadata = (WorkChatSubthreadMetadata) obj;
                if (!C24750yX.areEqual(this.A03, workChatSubthreadMetadata.A03) || !C24750yX.areEqual(this.A02, workChatSubthreadMetadata.A02) || !C24750yX.areEqual(this.A01, workChatSubthreadMetadata.A01) || !C24750yX.areEqual(this.A00, workChatSubthreadMetadata.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC93734aB.A03(this.A03) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        C18P.A0z(parcel, this.A02);
        C18P.A0y(parcel, this.A01);
        parcel.writeSerializable(this.A00);
    }
}
