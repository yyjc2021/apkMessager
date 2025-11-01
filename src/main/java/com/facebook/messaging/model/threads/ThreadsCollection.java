package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2P5;
import p000X.C4GG;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class ThreadsCollection implements Parcelable {
    public static final ThreadsCollection A03;
    public static final Parcelable.Creator CREATOR;
    public String A00;
    public final ImmutableList A01;
    public final boolean A02;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        A03 = new ThreadsCollection(immutableListM410of, true);
        CREATOR = new C61592qo(45);
    }

    @NeverInline
    public ThreadsCollection(Parcel parcel) {
        ArrayList arrayListA0p = C18O.A0p(parcel, ThreadSummary.class);
        C24750yX.A0K(arrayListA0p, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.messaging.model.threads.ThreadSummary>");
        this.A01 = ImmutableList.copyOf((Collection) arrayListA0p);
        this.A02 = C18P.A1S(parcel);
    }

    public final ImmutableList A00() {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = this.A01.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            builder.add((Object) ((ThreadSummary) it.next()).A0i);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                ThreadsCollection threadsCollection = (ThreadsCollection) obj;
                if (this.A02 != threadsCollection.A02 || !C24750yX.areEqual(this.A01, threadsCollection.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, Boolean.valueOf(this.A02)});
    }

    public String toString() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(this.A01);
        while (c4ggA0e.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(c4ggA0e);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(threadSummaryA0M.A0i);
            sbA0k.append(':');
            sbA0k.append(C2P5.A0H(threadSummaryA0M));
            C18N.A1L(sbA0k, arrayListA0t);
        }
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("includesFirstThreadInFolder", this.A02);
        stringHelper.add("threadInfo", arrayListA0t);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadsCollection(ImmutableList immutableList, boolean z) {
        this(immutableList, z, true);
        C24750yX.A0G(immutableList, 1);
    }

    public ThreadsCollection(ImmutableList immutableList, boolean z, boolean z2) {
        this.A01 = immutableList;
        this.A02 = z;
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        boolean z3 = false;
        while (it.hasNext()) {
            if (!((ThreadSummary) it.next()).A2X) {
                z3 = true;
            }
        }
        if (z3) {
            C4GG it2 = immutableList.iterator();
            C24750yX.A0C(it2);
            ThreadSummary threadSummary = null;
            while (it2.hasNext()) {
                ThreadSummary threadSummary2 = (ThreadSummary) it2.next();
                if (threadSummary != null) {
                    long j = threadSummary2.A0N;
                    long j2 = threadSummary.A0N;
                    if (j > j2) {
                        C18960nH.A0G("ThreadsCollection", String.format("Threads were not in order, this[%s] timestamp=%d, last[%s] timestampMs=%d", threadSummary2.A0i, Long.valueOf(j), threadSummary.A0i, Long.valueOf(j2)));
                        return;
                    }
                }
                threadSummary = threadSummary2;
            }
        }
    }
}
