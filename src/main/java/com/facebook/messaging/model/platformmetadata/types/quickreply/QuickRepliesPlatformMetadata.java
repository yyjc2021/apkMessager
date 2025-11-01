package com.facebook.messaging.model.platformmetadata.types.quickreply;

import android.os.Parcel;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.C187718sP;
import p000X.C18O;
import p000X.InterfaceC165127nN;

/* loaded from: classes5.dex */
public final class QuickRepliesPlatformMetadata extends PlatformMetadata {
    public static final InterfaceC165127nN CREATOR = new C187718sP(4);
    public final ImmutableList A00;

    public QuickRepliesPlatformMetadata(Parcel parcel) {
        ArrayList arrayListA0p = C18O.A0p(parcel, QuickReplyItem.class);
        this.A00 = arrayListA0p == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) arrayListA0p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A00);
    }

    public QuickRepliesPlatformMetadata(ImmutableList immutableList) {
        this.A00 = immutableList;
    }
}
