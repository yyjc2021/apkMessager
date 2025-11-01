package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.C5S0;

/* loaded from: classes4.dex */
public final class ThreadCriteria implements Parcelable {
    public static final C5S0 A02 = new C5S0();
    public static final Parcelable.Creator CREATOR = new C186178pZ(37);
    public final ImmutableSet A00;
    public final String A01;

    public ThreadCriteria(Parcel parcel) {
        Object[] objArrCreateTypedArray = parcel.createTypedArray(ThreadKey.CREATOR);
        this.A00 = objArrCreateTypedArray == null ? RegularImmutableSet.A05 : ImmutableSet.A09(objArrCreateTypedArray);
        this.A01 = parcel.readString();
    }

    public final ThreadKey A00() {
        ImmutableSet immutableSet = this.A00;
        if (immutableSet.isEmpty()) {
            return null;
        }
        return (ThreadKey) immutableSet.iterator().next();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                ThreadCriteria threadCriteria = (ThreadCriteria) obj;
                ImmutableSet immutableSet = this.A00;
                ImmutableSet immutableSet2 = threadCriteria.A00;
                if (!(immutableSet instanceof Collection) || !(immutableSet2 instanceof Collection) || immutableSet.size() == immutableSet2.size()) {
                    Iterator<E> it = immutableSet.iterator();
                    Iterator<E> it2 = immutableSet2.iterator();
                    do {
                        if (it.hasNext()) {
                            if (it2.hasNext()) {
                            }
                        } else if (!(!it2.hasNext()) || !C24750yX.areEqual(this.A01, threadCriteria.A01)) {
                        }
                    } while (Objects.equal(it.next(), it2.next()));
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = this.A01;
        if (str != null) {
            sbA0k.append("threadIdReferenceQuery: ");
            sbA0k.append(str);
        } else {
            sbA0k.append("threadkeys: [");
            C4GG c4ggA0e = C18N.A0e(this.A00);
            while (c4ggA0e.hasNext()) {
                sbA0k.append(c4ggA0e.next());
                AnonymousClass001.A1G(sbA0k);
            }
            sbA0k.append(']');
        }
        return C24750yX.A03(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        ImmutableSet immutableSet = this.A00;
        parcel.writeTypedArray((Parcelable[]) immutableSet.toArray(new ThreadKey[immutableSet.size()]), i);
        parcel.writeString(this.A01);
    }

    public ThreadCriteria(String str, Collection collection) {
        this.A00 = ImmutableSet.A08(collection);
        this.A01 = str;
    }
}
