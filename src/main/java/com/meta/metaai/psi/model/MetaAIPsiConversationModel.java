package com.meta.metaai.psi.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class MetaAIPsiConversationModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(73);
    public String A00;
    public String A01;
    public List A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAIPsiConversationModel) {
                MetaAIPsiConversationModel metaAIPsiConversationModel = (MetaAIPsiConversationModel) obj;
                if (!C24750yX.areEqual(this.A00, metaAIPsiConversationModel.A00) || !C24750yX.areEqual(this.A01, metaAIPsiConversationModel.A01) || !C24750yX.areEqual(this.A02, metaAIPsiConversationModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIPsiConversationModel(conversationName=");
        sbA0k.append(this.A00);
        sbA0k.append(", conversationPictureUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", messages=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A02);
        while (itA12.hasNext()) {
            ((MetaAiPsiMessageModel) itA12.next()).writeToParcel(parcel, i);
        }
    }
}
