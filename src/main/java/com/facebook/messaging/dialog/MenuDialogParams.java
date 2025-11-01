package com.facebook.messaging.dialog;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C1518378o;
import p000X.C18N;
import p000X.C22441Alg;
import p000X.InterfaceC39441nf;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MenuDialogParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C22441Alg(86);
    public int A00;
    public ImmutableList A01;
    public Object A02;
    public String A03;
    public boolean A04;

    public MenuDialogParams(C1518378o c1518378o) {
        int i = c1518378o.A00;
        this.A00 = i;
        String str = c1518378o.A02;
        this.A03 = str;
        this.A04 = c1518378o.A04;
        this.A01 = ImmutableList.copyOf((Collection) c1518378o.A03);
        this.A02 = c1518378o.A01;
        Preconditions.checkArgument((str == null) ^ AnonymousClass001.A1O(i));
        Preconditions.checkArgument(!r2.isEmpty());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
        parcel.writeList(this.A01);
        Bundle bundleA0G = C18N.A0G();
        Object obj = this.A02;
        if (obj instanceof InterfaceC39441nf) {
            NQ3.A07(bundleA0G, (InterfaceC39441nf) obj, "extra_data");
        } else if (obj instanceof Parcelable) {
            bundleA0G.putParcelable("extra_data", (Parcelable) obj);
        } else if (obj != null) {
            throw new UnsupportedOperationException();
        }
        parcel.writeBundle(bundleA0G);
    }
}
