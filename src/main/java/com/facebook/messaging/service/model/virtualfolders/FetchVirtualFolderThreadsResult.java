package com.facebook.messaging.service.model.virtualfolders;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.EnumC57382hd;

/* loaded from: classes4.dex */
public final class FetchVirtualFolderThreadsResult implements Parcelable {
    public static volatile DataFetchDisposition A06;
    public static volatile ThreadsCollection A07;
    public static final Parcelable.Creator CREATOR = new C186178pZ(65);
    public final long A00;
    public final EnumC57382hd A01;
    public final ImmutableList A02;
    public final DataFetchDisposition A03;
    public final ThreadsCollection A04;
    public final Set A05;

    public FetchVirtualFolderThreadsResult(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A00 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = (DataFetchDisposition) parcel.readParcelable(classLoaderA0Q);
        }
        this.A04 = parcel.readInt() != 0 ? (ThreadsCollection) ThreadsCollection.CREATOR.createFromParcel(parcel) : null;
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA02 = 0;
        int iA01 = 0;
        while (iA01 < i) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
        }
        this.A02 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A01 = EnumC57382hd.values()[parcel.readInt()];
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i2 = parcel.readInt();
        while (iA02 < i2) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A05 = Collections.unmodifiableSet(hashSetA0x);
    }

    public FetchVirtualFolderThreadsResult(DataFetchDisposition dataFetchDisposition, ThreadsCollection threadsCollection, EnumC57382hd enumC57382hd, ImmutableList immutableList, Set set, long j) {
        this.A00 = j;
        this.A03 = dataFetchDisposition;
        this.A04 = threadsCollection;
        if (immutableList == null) {
            C2N6.A07(immutableList, "users");
            throw C0RU.createAndThrow();
        }
        this.A02 = immutableList;
        this.A01 = enumC57382hd;
        this.A05 = Collections.unmodifiableSet(set);
    }

    public DataFetchDisposition A00() {
        if (this.A05.contains("disposition")) {
            return this.A03;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = DataFetchDisposition.A0I;
                }
            }
        }
        return A06;
    }

    public ThreadsCollection A01() {
        if (this.A05.contains("threadsCollection")) {
            return this.A04;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    Parcelable.Creator creator = ThreadsCollection.CREATOR;
                    A07 = new ThreadsCollection(C18N.A0c(), false);
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchVirtualFolderThreadsResult) {
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = (FetchVirtualFolderThreadsResult) obj;
                if (this.A00 != fetchVirtualFolderThreadsResult.A00 || !C24750yX.areEqual(A00(), fetchVirtualFolderThreadsResult.A00()) || !C24750yX.areEqual(A01(), fetchVirtualFolderThreadsResult.A01()) || !C24750yX.areEqual(this.A02, fetchVirtualFolderThreadsResult.A02) || this.A01 != fetchVirtualFolderThreadsResult.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A02, C2N6.A04(A01(), C2N6.A04(A00(), C18O.A00(this.A00) + 31)));
        EnumC57382hd enumC57382hd = this.A01;
        return (iA04 * 31) + (enumC57382hd == null ? -1 : enumC57382hd.ordinal());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        C18P.A0w(parcel, this.A03, i);
        ThreadsCollection threadsCollection = this.A04;
        if (threadsCollection == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadsCollection.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((User) c4ggA0a.next(), i);
        }
        AbstractC93734aB.A1J(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
