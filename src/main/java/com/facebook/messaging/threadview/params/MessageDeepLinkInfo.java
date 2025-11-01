package com.facebook.messaging.threadview.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MessageDeepLinkInfo implements Parcelable {
    public static volatile ImmutableList A08;
    public static volatile ImmutableList A09;
    public static final Parcelable.Creator CREATOR = new GUZ(83);
    public long A00;
    public long A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public Set A06;
    public boolean A07;

    public MessageDeepLinkInfo(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, Set set, long j, long j2, boolean z) {
        this.A07 = z;
        this.A02 = immutableList;
        this.A04 = str;
        this.A03 = immutableList2;
        this.A00 = j;
        this.A05 = str2;
        this.A01 = j2;
        this.A06 = Collections.unmodifiableSet(set);
        String str3 = this.A04;
        if ((str3 == null || str3.length() == 0) && this.A01 == -1) {
            throw AbstractC93744aC.A0V();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public ImmutableList A00() {
        if (this.A06.contains("highlightRanges")) {
            return this.A02;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = C18N.A0c();
                }
            }
        }
        return A08;
    }

    public ImmutableList A01() {
        if (this.A06.contains("messageSearchMatchRanges")) {
            return this.A03;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = C18N.A0c();
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageDeepLinkInfo) {
                MessageDeepLinkInfo messageDeepLinkInfo = (MessageDeepLinkInfo) obj;
                if (this.A07 != messageDeepLinkInfo.A07 || !C24750yX.areEqual(A00(), messageDeepLinkInfo.A00()) || !C24750yX.areEqual(this.A04, messageDeepLinkInfo.A04) || !C24750yX.areEqual(A01(), messageDeepLinkInfo.A01()) || this.A00 != messageDeepLinkInfo.A00 || !C24750yX.areEqual(this.A05, messageDeepLinkInfo.A05) || this.A01 != messageDeepLinkInfo.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A05, C2N6.A01(C2N6.A04(A01(), C2N6.A04(this.A04, C2N6.A04(A00(), C2N6.A05(this.A07)))), this.A00)), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A07 ? 1 : 0);
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a = C18P.A0a(parcel, immutableList);
            while (c4ggA0a.hasNext()) {
                ((HighlightRange) c4ggA0a.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A10(parcel, this.A04);
        ImmutableList immutableList2 = this.A03;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a2 = C18P.A0a(parcel, immutableList2);
            while (c4ggA0a2.hasNext()) {
                ((MessageSearchMatchRangesModel) c4ggA0a2.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeLong(this.A00);
        parcel.writeString(this.A05);
        parcel.writeLong(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
