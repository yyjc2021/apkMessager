package com.facebook.xapp.messaging.feature.threadpreview.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C18N;
import p000X.C24750yX;
import p000X.Pj8;

/* loaded from: classes4.dex */
public final class ThreadPreviewParams extends C0JW implements Parcelable, ThreadInitParamsMetadata {
    public static final AnonymousClass289 A04;
    public static final Parcelable.Creator CREATOR = new C186168pY(17);
    public final int A00;
    public final Pj8 A01;
    public final String A02;
    public final boolean A03;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A04 = new AnonymousClass289(ThreadPreviewParams.class, null);
    }

    public ThreadPreviewParams(Pj8 pj8, String str, int i, boolean z) {
        C24750yX.A0G(str, 3);
        this.A03 = z;
        this.A00 = i;
        this.A02 = str;
        this.A01 = pj8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadPreviewParams) {
                ThreadPreviewParams threadPreviewParams = (ThreadPreviewParams) obj;
                if (this.A03 != threadPreviewParams.A03 || this.A00 != threadPreviewParams.A00 || !C24750yX.areEqual(this.A02, threadPreviewParams.A02) || this.A01 != threadPreviewParams.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, (AbstractC93734aB.A06(this.A03) + this.A00) * 31) + AnonymousClass001.A00(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
        Pj8 pj8 = this.A01;
        if (pj8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, pj8);
        }
    }
}
