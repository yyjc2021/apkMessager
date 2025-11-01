package com.meta.metaai.psi.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class MetaAIPsiQueryModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(74);
    public String A00;
    public List A01;
    public List A02;
    public List A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAIPsiQueryModel) {
                MetaAIPsiQueryModel metaAIPsiQueryModel = (MetaAIPsiQueryModel) obj;
                if (!C24750yX.areEqual(this.A03, metaAIPsiQueryModel.A03) || !C24750yX.areEqual(this.A01, metaAIPsiQueryModel.A01) || !C24750yX.areEqual(this.A00, metaAIPsiQueryModel.A00) || !C24750yX.areEqual(this.A02, metaAIPsiQueryModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AnonymousClass001.A00(this.A03) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIPsiQueryModel(queries=");
        sbA0k.append(this.A03);
        sbA0k.append(", conversationNames=");
        sbA0k.append(this.A01);
        sbA0k.append(", userPrompt=");
        sbA0k.append(this.A00);
        sbA0k.append(", conversationsQueried=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeStringList(this.A03);
        parcel.writeStringList(this.A01);
        parcel.writeString(this.A00);
        List list = this.A02;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, list);
        while (itA12.hasNext()) {
            ((MetaAIPsiConversationModel) itA12.next()).writeToParcel(parcel, i);
        }
    }
}
