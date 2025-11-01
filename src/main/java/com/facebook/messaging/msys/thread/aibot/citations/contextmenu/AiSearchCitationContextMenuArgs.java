package com.facebook.messaging.msys.thread.aibot.citations.contextmenu;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes6.dex */
public final class AiSearchCitationContextMenuArgs extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(24);
    public ThreadKey A00;
    public AISearchSource A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiSearchCitationContextMenuArgs) {
                AiSearchCitationContextMenuArgs aiSearchCitationContextMenuArgs = (AiSearchCitationContextMenuArgs) obj;
                if (!C24750yX.areEqual(this.A01, aiSearchCitationContextMenuArgs.A01) || !C24750yX.areEqual(this.A00, aiSearchCitationContextMenuArgs.A00) || !C24750yX.areEqual(this.A02, aiSearchCitationContextMenuArgs.A02) || !C24750yX.areEqual(this.A03, aiSearchCitationContextMenuArgs.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A00, C18N.A06(this.A01)) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
