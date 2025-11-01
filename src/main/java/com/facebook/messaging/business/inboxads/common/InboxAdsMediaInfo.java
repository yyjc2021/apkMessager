package com.facebook.messaging.business.inboxads.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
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
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.EnumC121795oN;
import p000X.EnumC121855oT;

/* loaded from: classes4.dex */
public final class InboxAdsMediaInfo implements Parcelable {
    public static volatile ImmutableList A0K;
    public static volatile ImmutableList A0L;
    public static final Parcelable.Creator CREATOR = new C186178pZ(17);
    public final double A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final AdCallToAction A04;
    public final InboxAdsImage A05;
    public final InboxAdsVideo A06;
    public final ImmutableList A07;
    public final ImmutableList A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final Set A0I;
    public final boolean A0J;

    public InboxAdsMediaInfo(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        int iA02 = 0;
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayListA0u.add(EnumC121855oT.values()[parcel.readInt()]);
            }
            this.A07 = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        this.A09 = parcel.readString();
        this.A0A = parcel.readString();
        this.A01 = parcel.readInt();
        this.A0B = parcel.readString();
        this.A0C = parcel.readString();
        this.A03 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            int i3 = parcel.readInt();
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayListA0u2.add(EnumC121795oN.values()[parcel.readInt()]);
            }
            this.A08 = ImmutableList.copyOf((Collection) arrayListA0u2);
        }
        this.A00 = parcel.readDouble();
        if (parcel.readInt() == 0) {
            this.A04 = null;
        } else {
            this.A04 = (AdCallToAction) AdCallToAction.CREATOR.createFromParcel(parcel);
        }
        this.A0D = parcel.readString();
        this.A0E = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = (InboxAdsImage) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0J = AbstractC93754aD.A1R(parcel.readInt());
        this.A0F = parcel.readString();
        this.A0G = parcel.readString();
        this.A0H = parcel.readString();
        this.A02 = parcel.readInt();
        this.A06 = parcel.readInt() != 0 ? (InboxAdsVideo) parcel.readParcelable(classLoaderA0Q) : null;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i5 = parcel.readInt();
        while (iA02 < i5) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0I = Collections.unmodifiableSet(hashSetA0x);
    }

    public InboxAdsMediaInfo(AdCallToAction adCallToAction, InboxAdsImage inboxAdsImage, InboxAdsVideo inboxAdsVideo, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Set set, double d, int i, int i2, long j, boolean z) {
        this.A07 = immutableList;
        if (str != null) {
            this.A09 = str;
            if (str2 != null) {
                this.A0A = str2;
                this.A01 = i;
                if (str3 != null) {
                    this.A0B = str3;
                    if (str4 != null) {
                        this.A0C = str4;
                        this.A03 = j;
                        this.A08 = immutableList2;
                        this.A00 = d;
                        this.A04 = adCallToAction;
                        if (str5 != null) {
                            this.A0D = str5;
                            if (str6 != null) {
                                this.A0E = str6;
                                this.A05 = inboxAdsImage;
                                this.A0J = z;
                                if (str7 != null) {
                                    this.A0F = str7;
                                    if (str8 != null) {
                                        this.A0G = str8;
                                        if (str9 != null) {
                                            this.A0H = str9;
                                            this.A02 = i2;
                                            this.A06 = inboxAdsVideo;
                                            this.A0I = Collections.unmodifiableSet(set);
                                            return;
                                        }
                                        C2N6.A07(str9, "title");
                                    } else {
                                        C2N6.A07(str8, "photoDescription");
                                    }
                                } else {
                                    C2N6.A07(str7, "pageId");
                                }
                            } else {
                                C2N6.A07(str6, "description");
                            }
                        } else {
                            C2N6.A07(str5, "cardDescription");
                        }
                    } else {
                        C2N6.A07(str4, "adToken");
                    }
                } else {
                    C2N6.A07(str3, "adTitle");
                }
            } else {
                C2N6.A07(str2, "adItemId");
            }
        } else {
            C2N6.A07(str, "adId");
        }
        throw C0RU.createAndThrow();
    }

    public ImmutableList A00() {
        if (this.A0I.contains("adCardTypes")) {
            return this.A07;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = ImmutableList.m410of();
                }
            }
        }
        return A0K;
    }

    public ImmutableList A01() {
        if (this.A0I.contains("adTypes")) {
            return this.A08;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = ImmutableList.m410of();
                }
            }
        }
        return A0L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InboxAdsMediaInfo) {
                InboxAdsMediaInfo inboxAdsMediaInfo = (InboxAdsMediaInfo) obj;
                if (!C24750yX.areEqual(A00(), inboxAdsMediaInfo.A00()) || !C24750yX.areEqual(this.A09, inboxAdsMediaInfo.A09) || !C24750yX.areEqual(this.A0A, inboxAdsMediaInfo.A0A) || this.A01 != inboxAdsMediaInfo.A01 || !C24750yX.areEqual(this.A0B, inboxAdsMediaInfo.A0B) || !C24750yX.areEqual(this.A0C, inboxAdsMediaInfo.A0C) || this.A03 != inboxAdsMediaInfo.A03 || !C24750yX.areEqual(A01(), inboxAdsMediaInfo.A01()) || this.A00 != inboxAdsMediaInfo.A00 || !C24750yX.areEqual(this.A04, inboxAdsMediaInfo.A04) || !C24750yX.areEqual(this.A0D, inboxAdsMediaInfo.A0D) || !C24750yX.areEqual(this.A0E, inboxAdsMediaInfo.A0E) || !C24750yX.areEqual(this.A05, inboxAdsMediaInfo.A05) || this.A0J != inboxAdsMediaInfo.A0J || !C24750yX.areEqual(this.A0F, inboxAdsMediaInfo.A0F) || !C24750yX.areEqual(this.A0G, inboxAdsMediaInfo.A0G) || !C24750yX.areEqual(this.A0H, inboxAdsMediaInfo.A0H) || this.A02 != inboxAdsMediaInfo.A02 || !C24750yX.areEqual(this.A06, inboxAdsMediaInfo.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, (C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A04, C2N6.A00(this.A00, C2N6.A04(A01(), C2N6.A01(C2N6.A04(this.A0C, C2N6.A04(this.A0B, (C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A03(A00()))) * 31) + this.A01)), this.A03))))))), this.A0J)))) * 31) + this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A07;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a = C18P.A0a(parcel, immutableList);
            while (c4ggA0a.hasNext()) {
                AbstractC93734aB.A1J(parcel, (EnumC121855oT) c4ggA0a.next());
            }
        }
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeLong(this.A03);
        ImmutableList immutableList2 = this.A08;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a2 = C18P.A0a(parcel, immutableList2);
            while (c4ggA0a2.hasNext()) {
                AbstractC93734aB.A1J(parcel, (EnumC121795oN) c4ggA0a2.next());
            }
        }
        parcel.writeDouble(this.A00);
        AdCallToAction adCallToAction = this.A04;
        if (adCallToAction == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            adCallToAction.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        C18P.A0w(parcel, this.A05, i);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A02);
        C18P.A0w(parcel, this.A06, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0I);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
