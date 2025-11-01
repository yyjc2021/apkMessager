package com.facebook.messaging.omnipicker.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22354AkF;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1YA;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EIV;
import p000X.FLD;
import p000X.GLM;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class M4OmnipickerParam implements Parcelable {
    public static volatile ImmutableList A0h;
    public static volatile Integer A0i;
    public static volatile Integer A0j;
    public static volatile Integer A0k;
    public static final Parcelable.Creator CREATOR = EIV.A00(93);
    public ThreadKey A00;
    public FLD A01;
    public MediaResource A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableMap A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public Set A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;

    public M4OmnipickerParam(GLM glm) {
        this.A0A = glm.A07;
        this.A0B = glm.A08;
        this.A0C = glm.A09;
        String str = glm.A0A;
        C2N6.A07(str, "bcfShareSource");
        this.A0D = str;
        this.A0E = glm.A0B;
        FLD fld = glm.A01;
        C2N6.A07(fld, "entryPoint");
        this.A01 = fld;
        this.A0F = glm.A0C;
        this.A0G = null;
        this.A0H = null;
        this.A0I = glm.A0D;
        this.A02 = null;
        this.A06 = glm.A03;
        this.A07 = glm.A04;
        this.A08 = glm.A05;
        this.A0O = glm.A0J;
        this.A0P = glm.A0K;
        this.A0Q = glm.A0L;
        this.A0R = glm.A0M;
        this.A0S = glm.A0N;
        this.A0T = glm.A0O;
        this.A0U = glm.A0P;
        this.A0V = glm.A0Q;
        this.A0W = glm.A0R;
        this.A0X = glm.A0S;
        this.A0Y = glm.A0T;
        this.A0Z = glm.A0U;
        this.A0a = glm.A0V;
        this.A0b = glm.A0W;
        this.A0c = false;
        this.A0d = false;
        this.A05 = glm.A02;
        this.A0J = glm.A0E;
        this.A09 = glm.A06;
        this.A0e = false;
        this.A0f = glm.A0X;
        this.A0g = glm.A0Y;
        this.A00 = glm.A00;
        this.A0K = glm.A0F;
        this.A0L = glm.A0G;
        this.A0M = glm.A0H;
        this.A03 = null;
        this.A04 = null;
        this.A0N = Collections.unmodifiableSet(glm.A0I);
        if (A02() <= 0) {
            throw C18N.A0k();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A00() {
        Integer num;
        if (this.A0N.contains("headerButtonTextResId")) {
            num = this.A07;
        } else {
            if (A0i == null) {
                synchronized (this) {
                    if (A0i == null) {
                        A0i = 2132029511;
                    }
                }
            }
            num = A0i;
        }
        return num.intValue();
    }

    public int A01() {
        Integer num;
        if (this.A0N.contains("headerTextResId")) {
            num = this.A08;
        } else {
            if (A0j == null) {
                synchronized (this) {
                    if (A0j == null) {
                        A0j = Integer.valueOf(((C1YA) C272118f.A01(67656)).A00() ? 2132027080 : 2132027079);
                    }
                }
            }
            num = A0j;
        }
        return num.intValue();
    }

    public int A02() {
        Integer num;
        if (this.A0N.contains("pickedUserCountForGroupCreateOnly")) {
            num = this.A09;
        } else {
            if (A0k == null) {
                synchronized (this) {
                    if (A0k == null) {
                        A0k = AbstractC22354AkF.A0s();
                    }
                }
            }
            num = A0k;
        }
        return num.intValue();
    }

    public ImmutableList A03() {
        if (this.A0N.contains("whitelistUserIds")) {
            return this.A04;
        }
        if (A0h == null) {
            synchronized (this) {
                if (A0h == null) {
                    A0h = C18N.A0c();
                }
            }
        }
        return A0h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4OmnipickerParam) {
                M4OmnipickerParam m4OmnipickerParam = (M4OmnipickerParam) obj;
                if (!C24750yX.areEqual(this.A0A, m4OmnipickerParam.A0A) || !C24750yX.areEqual(this.A0B, m4OmnipickerParam.A0B) || !C24750yX.areEqual(this.A0C, m4OmnipickerParam.A0C) || !C24750yX.areEqual(this.A0D, m4OmnipickerParam.A0D) || !C24750yX.areEqual(this.A0E, m4OmnipickerParam.A0E) || this.A01 != m4OmnipickerParam.A01 || !C24750yX.areEqual(this.A0F, m4OmnipickerParam.A0F) || !C24750yX.areEqual(this.A0G, m4OmnipickerParam.A0G) || !C24750yX.areEqual(this.A0H, m4OmnipickerParam.A0H) || !C24750yX.areEqual(this.A0I, m4OmnipickerParam.A0I) || !C24750yX.areEqual(this.A02, m4OmnipickerParam.A02) || !C24750yX.areEqual(this.A06, m4OmnipickerParam.A06) || A00() != m4OmnipickerParam.A00() || A01() != m4OmnipickerParam.A01() || this.A0O != m4OmnipickerParam.A0O || this.A0P != m4OmnipickerParam.A0P || this.A0Q != m4OmnipickerParam.A0Q || this.A0R != m4OmnipickerParam.A0R || this.A0S != m4OmnipickerParam.A0S || this.A0T != m4OmnipickerParam.A0T || this.A0U != m4OmnipickerParam.A0U || this.A0V != m4OmnipickerParam.A0V || this.A0W != m4OmnipickerParam.A0W || this.A0X != m4OmnipickerParam.A0X || this.A0Y != m4OmnipickerParam.A0Y || this.A0Z != m4OmnipickerParam.A0Z || this.A0a != m4OmnipickerParam.A0a || this.A0b != m4OmnipickerParam.A0b || this.A0c != m4OmnipickerParam.A0c || this.A0d != m4OmnipickerParam.A0d || !C24750yX.areEqual(this.A05, m4OmnipickerParam.A05) || !C24750yX.areEqual(this.A0J, m4OmnipickerParam.A0J) || A02() != m4OmnipickerParam.A02() || this.A0e != m4OmnipickerParam.A0e || this.A0f != m4OmnipickerParam.A0f || this.A0g != m4OmnipickerParam.A0g || !C24750yX.areEqual(this.A00, m4OmnipickerParam.A00) || !C24750yX.areEqual(this.A0K, m4OmnipickerParam.A0K) || !C24750yX.areEqual(this.A0L, m4OmnipickerParam.A0L) || !C24750yX.areEqual(this.A0M, m4OmnipickerParam.A0M) || !C24750yX.areEqual(this.A03, m4OmnipickerParam.A03) || !C24750yX.areEqual(A03(), m4OmnipickerParam.A03())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A03(), C2N6.A04(this.A03, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A0J, C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((((C2N6.A04(this.A06, C2N6.A04(this.A02, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A04(this.A0F, (C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A03(this.A0A))))) * 31) + AbstractC165647oU.A08(this.A01))))))) * 31) + A00()) * 31) + A01(), this.A0O), this.A0P), this.A0Q), this.A0R), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X), this.A0Y), this.A0Z), this.A0a), this.A0b), this.A0c), this.A0d))) * 31) + A02(), this.A0e), this.A0f), this.A0g)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        parcel.writeString(this.A0D);
        C18P.A10(parcel, this.A0E);
        AbstractC93734aB.A1J(parcel, this.A01);
        C18P.A10(parcel, this.A0F);
        C18P.A10(parcel, this.A0G);
        C18P.A10(parcel, this.A0H);
        C18P.A10(parcel, this.A0I);
        MediaResource mediaResource = this.A02;
        if (mediaResource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaResource.writeToParcel(parcel, i);
        }
        C18P.A0y(parcel, this.A06);
        C18P.A0y(parcel, this.A07);
        C18P.A0y(parcel, this.A08);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        ImmutableMap immutableMap = this.A05;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        C18P.A10(parcel, this.A0J);
        C18P.A0y(parcel, this.A09);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0f ? 1 : 0);
        parcel.writeInt(this.A0g ? 1 : 0);
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0K);
        C18P.A10(parcel, this.A0L);
        C18P.A10(parcel, this.A0M);
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        ImmutableList immutableList2 = this.A04;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0N);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
