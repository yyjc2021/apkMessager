package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.contacts.graphql.Contact;
import com.facebook.fbservice.results.BaseResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.EnumC94414bQ;

/* loaded from: classes5.dex */
public final class FetchContactsResult extends BaseResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(2);
    public String A00;
    public final ImmutableList A01;

    public FetchContactsResult(Parcel parcel) {
        super(parcel);
        this.A01 = ImmutableList.copyOf((Collection) C18O.A0p(parcel, Contact.class));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FetchContactsResult: ");
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }

    @Override // com.facebook.fbservice.results.BaseResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.A01);
    }

    @NeverInline
    public FetchContactsResult(EnumC94414bQ enumC94414bQ, ImmutableList immutableList, String str, long j) {
        super(enumC94414bQ, j);
        if (immutableList != null) {
            this.A01 = immutableList;
            this.A00 = str;
        } else {
            Preconditions.checkNotNull(immutableList);
            throw C0RU.createAndThrow();
        }
    }
}
