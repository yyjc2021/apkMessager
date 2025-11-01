package com.facebook.messaging.msys.thread.componentcreator.threadview.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class ThreadViewQuickReplyTrayParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A02;
    public static final Parcelable.Creator CREATOR = EIV.A00(26);
    public Integer A00;
    public boolean A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(ThreadViewQuickReplyTrayParamsMetadata.class, null);
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "PROMINENT_BUBBLE_CARD";
            case 2:
                return "PROMINENT_INTENT_CARD";
            case 3:
                return "STICKY_H_SCROLL";
            default:
                return "H_SCROLL_BUBBLE_CARD";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadViewQuickReplyTrayParamsMetadata) {
                ThreadViewQuickReplyTrayParamsMetadata threadViewQuickReplyTrayParamsMetadata = (ThreadViewQuickReplyTrayParamsMetadata) obj;
                if (this.A01 != threadViewQuickReplyTrayParamsMetadata.A01 || this.A00 != threadViewQuickReplyTrayParamsMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = AbstractC93734aB.A06(this.A01);
        Integer num = this.A00;
        return iA06 + (num == null ? 0 : C18Q.A03(num, A00(num)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
    }
}
