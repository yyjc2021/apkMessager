package com.facebook.messaging.memories.messagecontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MemoryMessageContext extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(7);
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;

    public MemoryMessageContext(String str, String str2, String str3, List list, long j) {
        C18P.A1I(str, str2);
        this.A02 = str;
        this.A01 = str2;
        this.A00 = j;
        this.A04 = list;
        this.A03 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryMessageContext) {
                MemoryMessageContext memoryMessageContext = (MemoryMessageContext) obj;
                if (!C24750yX.areEqual(this.A02, memoryMessageContext.A02) || !C24750yX.areEqual(this.A01, memoryMessageContext.A01) || this.A00 != memoryMessageContext.A00 || !C24750yX.areEqual(this.A04, memoryMessageContext.A04) || !C24750yX.areEqual(this.A03, memoryMessageContext.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02))) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeStringList(this.A04);
        parcel.writeString(this.A03);
    }
}
