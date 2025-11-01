package com.facebook.xapp.messaging.threadview.model.groupedmessages;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22351AkC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC118405he;

/* loaded from: classes4.dex */
public final class GroupedMessageForwardMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C186168pY(28);
    public final String A00;
    public final List A01;
    public final List A02;

    @NeverInline
    public GroupedMessageForwardMetadata(String str, List list, List list2) {
        C24750yX.A0G(list, 1);
        C24750yX.A0G(list2, 2);
        this.A01 = list;
        this.A02 = list2;
        this.A00 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GroupedMessageForwardMetadata) {
                GroupedMessageForwardMetadata groupedMessageForwardMetadata = (GroupedMessageForwardMetadata) obj;
                if (!C24750yX.areEqual(this.A01, groupedMessageForwardMetadata.A01) || !C24750yX.areEqual(this.A02, groupedMessageForwardMetadata.A02) || !C24750yX.areEqual(this.A00, groupedMessageForwardMetadata.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, C18N.A06(this.A01)) + C18P.A05(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GroupedMessageForwardMetadata(messageIds=");
        sbA0k.append(this.A01);
        sbA0k.append(", messageTimeStamps=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(18));
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeStringList(this.A01);
        List list = this.A02;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            parcel.writeLong(AnonymousClass001.A07(it.next()));
        }
        parcel.writeString(this.A00);
    }
}
