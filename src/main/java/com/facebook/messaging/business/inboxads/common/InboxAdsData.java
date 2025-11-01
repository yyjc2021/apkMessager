package com.facebook.messaging.business.inboxads.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.C18O;
import p000X.C18P;
import p000X.C1CP;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C7ZP;
import p000X.EnumC121795oN;

/* loaded from: classes4.dex */
public final class InboxAdsData implements Parcelable {
    public static volatile Uri A0L;
    public static volatile Uri A0M;
    public static volatile Uri A0N;
    public static volatile Uri A0O;
    public static volatile Uri A0P;
    public static volatile InboxAdsImage A0Q;
    public static volatile User A0R;
    public static volatile ImmutableList A0S;
    public static volatile ImmutableList A0T;
    public static volatile ImmutableList A0U;
    public static final Parcelable.Creator CREATOR = new C186178pZ(15);
    public final Uri A00;
    public final Uri A01;
    public final Uri A02;
    public final Uri A03;
    public final Uri A04;
    public final InboxAdsImage A05;
    public final User A06;
    public final ImmutableList A07;
    public final ImmutableList A08;
    public final ImmutableList A09;
    public final Boolean A0A;
    public final Boolean A0B;
    public final Boolean A0C;
    public final Boolean A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final Set A0K;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007a A[PHI: r0 r1
      0x007a: PHI (r0v1 java.lang.String) = 
      (r0v0 java.lang.String)
      (r0v3 java.lang.String)
      (r0v4 java.lang.String)
      (r0v8 java.lang.String)
      (r0v9 java.lang.String)
      (r0v10 java.lang.String)
      (r0v11 java.lang.String)
     binds: [B:33:0x000e, B:35:0x001f, B:37:0x0028, B:45:0x0048, B:47:0x0053, B:49:0x005e, B:51:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x007a: PHI (r1v1 java.lang.Boolean) = 
      (r1v8 java.lang.Boolean)
      (r1v9 java.lang.Boolean)
      (r1v10 java.lang.Boolean)
      (r1v11 java.lang.Boolean)
      (r1v12 java.lang.Boolean)
      (r1v13 java.lang.Boolean)
      (r1v14 java.lang.Boolean)
     binds: [B:33:0x000e, B:35:0x001f, B:37:0x0028, B:45:0x0048, B:47:0x0053, B:49:0x005e, B:51:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InboxAdsData(Uri uri, Uri uri2, Uri uri3, Uri uri4, Uri uri5, InboxAdsImage inboxAdsImage, User user, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str, String str2, String str3, String str4, String str5, String str6, Set set) {
        this.A00 = uri;
        this.A01 = uri2;
        this.A02 = uri3;
        String str7 = "adId";
        String str8 = str;
        Boolean bool5 = str8;
        if (str != null) {
            this.A0E = str8;
            this.A07 = immutableList;
            this.A03 = uri4;
            this.A04 = uri5;
            this.A08 = immutableList2;
            str7 = "clientToken";
            String str9 = str2;
            bool5 = str9;
            if (str2 != null) {
                this.A0F = str9;
                str7 = "description";
                String str10 = str3;
                bool5 = str10;
                if (str3 != null) {
                    this.A0G = str10;
                    if (bool != null) {
                        this.A0A = bool;
                        if (bool2 != null) {
                            this.A0B = bool2;
                            if (bool3 != null) {
                                this.A0C = bool3;
                                this.A06 = user;
                                str7 = "postclickSocialContext";
                                String str11 = str4;
                                bool5 = str11;
                                if (str4 != null) {
                                    this.A0H = str11;
                                    this.A09 = immutableList3;
                                    str7 = "shouldShowGetStarted";
                                    Boolean bool6 = bool4;
                                    bool5 = bool6;
                                    if (bool4 != null) {
                                        this.A0D = bool6;
                                        this.A05 = inboxAdsImage;
                                        str7 = "title";
                                        String str12 = str5;
                                        bool5 = str12;
                                        if (str5 != null) {
                                            this.A0I = str12;
                                            str7 = "welcomeMessage";
                                            String str13 = str6;
                                            bool5 = str13;
                                            if (str6 != null) {
                                                this.A0J = str13;
                                                this.A0K = Collections.unmodifiableSet(set);
                                                return;
                                            }
                                        }
                                    }
                                }
                                C2N6.A07(bool5, str7);
                            } else {
                                C2N6.A07(bool3, "isEligibleForHybridPostClick");
                            }
                        } else {
                            C2N6.A07(bool2, "isDefaultWelcomeMessage");
                        }
                    } else {
                        C2N6.A07(bool, "isBusinessActive");
                    }
                } else {
                    C2N6.A07(bool5, str7);
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public InboxAdsData(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0E = parcel.readString();
        int iA02 = 0;
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int iA01 = 0;
            while (iA01 < i) {
                iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
            }
            this.A07 = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A04 = null;
        } else {
            this.A04 = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            int i2 = parcel.readInt();
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                arrayListA0u2.add(EnumC121795oN.values()[parcel.readInt()]);
            }
            this.A08 = ImmutableList.copyOf((Collection) arrayListA0u2);
        }
        this.A0F = parcel.readString();
        this.A0G = parcel.readString();
        this.A0A = Boolean.valueOf(AnonymousClass001.A1P(parcel.readInt(), 1));
        this.A0B = Boolean.valueOf(C18P.A1T(parcel));
        this.A0C = Boolean.valueOf(C18P.A1T(parcel));
        if (parcel.readInt() == 0) {
            this.A06 = null;
        } else {
            this.A06 = (User) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0H = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            int i4 = parcel.readInt();
            ArrayList arrayListA0u3 = AnonymousClass001.A0u(i4);
            int iA012 = 0;
            while (iA012 < i4) {
                iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u3, iA012);
            }
            this.A09 = ImmutableList.copyOf((Collection) arrayListA0u3);
        }
        this.A0D = Boolean.valueOf(parcel.readInt() == 1);
        this.A05 = parcel.readInt() != 0 ? (InboxAdsImage) parcel.readParcelable(classLoaderA0Q) : null;
        this.A0I = parcel.readString();
        this.A0J = parcel.readString();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i5 = parcel.readInt();
        while (iA02 < i5) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0K = Collections.unmodifiableSet(hashSetA0x);
    }

    private Uri A01() {
        if (this.A0K.contains("adHideUri")) {
            return this.A01;
        }
        if (A0M == null) {
            synchronized (this) {
                if (A0M == null) {
                    A0M = Uri.EMPTY;
                }
            }
        }
        return A0M;
    }

    private Uri A04() {
        if (this.A0K.contains("adReportUri")) {
            return this.A04;
        }
        if (A0P == null) {
            synchronized (this) {
                if (A0P == null) {
                    A0P = Uri.EMPTY;
                }
            }
        }
        return A0P;
    }

    public Uri A00() {
        if (this.A0K.contains("adHelpUri")) {
            return this.A00;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = Uri.EMPTY;
                }
            }
        }
        return A0L;
    }

    public Uri A02() {
        if (this.A0K.contains("adIconUri")) {
            return this.A02;
        }
        if (A0N == null) {
            synchronized (this) {
                if (A0N == null) {
                    A0N = Uri.EMPTY;
                }
            }
        }
        return A0N;
    }

    public Uri A03() {
        if (this.A0K.contains("adPreferenceUri")) {
            return this.A03;
        }
        if (A0O == null) {
            synchronized (this) {
                if (A0O == null) {
                    A0O = Uri.EMPTY;
                }
            }
        }
        return A0O;
    }

    public InboxAdsImage A05() {
        if (this.A0K.contains("thumbnailImage")) {
            return this.A05;
        }
        if (A0Q == null) {
            synchronized (this) {
                if (A0Q == null) {
                    A0Q = new InboxAdsImage(new C7ZP());
                }
            }
        }
        return A0Q;
    }

    public User A06() {
        if (this.A0K.contains("page")) {
            return this.A06;
        }
        if (A0R == null) {
            synchronized (this) {
                if (A0R == null) {
                    C1CP c1cp = new C1CP();
                    c1cp.A04("-1");
                    A0R = new User(c1cp);
                }
            }
        }
        return A0R;
    }

    public ImmutableList A07() {
        if (this.A0K.contains("adMediaInfos")) {
            return this.A07;
        }
        if (A0S == null) {
            synchronized (this) {
                if (A0S == null) {
                    A0S = ImmutableList.m410of();
                }
            }
        }
        return A0S;
    }

    public ImmutableList A08() {
        if (this.A0K.contains("adTypes")) {
            return this.A08;
        }
        if (A0T == null) {
            synchronized (this) {
                if (A0T == null) {
                    A0T = ImmutableList.m410of();
                }
            }
        }
        return A0T;
    }

    public ImmutableList A09() {
        if (this.A0K.contains("quickReplies")) {
            return this.A09;
        }
        if (A0U == null) {
            synchronized (this) {
                if (A0U == null) {
                    A0U = ImmutableList.m410of();
                }
            }
        }
        return A0U;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InboxAdsData) {
                InboxAdsData inboxAdsData = (InboxAdsData) obj;
                if (!C24750yX.areEqual(A00(), inboxAdsData.A00()) || !C24750yX.areEqual(A01(), inboxAdsData.A01()) || !C24750yX.areEqual(A02(), inboxAdsData.A02()) || !C24750yX.areEqual(this.A0E, inboxAdsData.A0E) || !C24750yX.areEqual(A07(), inboxAdsData.A07()) || !C24750yX.areEqual(A03(), inboxAdsData.A03()) || !C24750yX.areEqual(A04(), inboxAdsData.A04()) || !C24750yX.areEqual(A08(), inboxAdsData.A08()) || !C24750yX.areEqual(this.A0F, inboxAdsData.A0F) || !C24750yX.areEqual(this.A0G, inboxAdsData.A0G) || !C24750yX.areEqual(this.A0A, inboxAdsData.A0A) || !C24750yX.areEqual(this.A0B, inboxAdsData.A0B) || !C24750yX.areEqual(this.A0C, inboxAdsData.A0C) || !C24750yX.areEqual(A06(), inboxAdsData.A06()) || !C24750yX.areEqual(this.A0H, inboxAdsData.A0H) || !C24750yX.areEqual(A09(), inboxAdsData.A09()) || !C24750yX.areEqual(this.A0D, inboxAdsData.A0D) || !C24750yX.areEqual(A05(), inboxAdsData.A05()) || !C24750yX.areEqual(this.A0I, inboxAdsData.A0I) || !C24750yX.areEqual(this.A0J, inboxAdsData.A0J)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A04(A05(), C2N6.A04(this.A0D, C2N6.A04(A09(), C2N6.A04(this.A0H, C2N6.A04(A06(), C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(A08(), C2N6.A04(A04(), C2N6.A04(A03(), C2N6.A04(A07(), C2N6.A04(this.A0E, C2N6.A04(A02(), C2N6.A04(A01(), C2N6.A03(A00()))))))))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A02, i);
        parcel.writeString(this.A0E);
        ImmutableList immutableList = this.A07;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a = C18P.A0a(parcel, immutableList);
            while (c4ggA0a.hasNext()) {
                parcel.writeParcelable((InboxAdsMediaInfo) c4ggA0a.next(), i);
            }
        }
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A04, i);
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
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0A.booleanValue() ? 1 : 0);
        parcel.writeInt(this.A0B.booleanValue() ? 1 : 0);
        parcel.writeInt(this.A0C.booleanValue() ? 1 : 0);
        C18P.A0w(parcel, this.A06, i);
        parcel.writeString(this.A0H);
        ImmutableList immutableList3 = this.A09;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a3 = C18P.A0a(parcel, immutableList3);
            while (c4ggA0a3.hasNext()) {
                parcel.writeParcelable((InboxAdsQuickReply) c4ggA0a3.next(), i);
            }
        }
        parcel.writeInt(this.A0D.booleanValue() ? 1 : 0);
        C18P.A0w(parcel, this.A05, i);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0J);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0K);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
