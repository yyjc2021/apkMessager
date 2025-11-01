package com.facebook.messaging.communitymessaging.adminactions.logging;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class AdminActionsLoggingExtras extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(1);
    public final String A00;
    public final String A01;
    public final String A02;
    public final Map A03;

    public AdminActionsLoggingExtras(String str, String str2, String str3, Map map) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str3;
        this.A03 = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdminActionsLoggingExtras) {
                AdminActionsLoggingExtras adminActionsLoggingExtras = (AdminActionsLoggingExtras) obj;
                if (!C24750yX.areEqual(this.A01, adminActionsLoggingExtras.A01) || !C24750yX.areEqual(this.A02, adminActionsLoggingExtras.A02) || !C24750yX.areEqual(this.A00, adminActionsLoggingExtras.A00) || !C24750yX.areEqual(this.A03, adminActionsLoggingExtras.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C18P.A05(this.A01) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A02(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        Map map = this.A03;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            parcel.writeString(AnonymousClass001.A0j(entry));
            parcel.writeString(AnonymousClass001.A0i(entry));
        }
    }

    public AdminActionsLoggingExtras() {
        this(null, null, null, null);
    }
}
