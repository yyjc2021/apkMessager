package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.InterfaceC56045Rut;
import p000X.NKR;
import p000X.PgC;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBMaskKeyframe implements Parcelable {
    public static volatile PgC A04;
    public static volatile FBMask A05;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(81);
    public int A00;
    public PgC A01;
    public FBMask A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:68:0x007e A[Catch: Exception -> 0x0088, TRY_LEAVE, TryCatch #0 {Exception -> 0x0088, blocks: (B:42:0x0007, B:44:0x000f, B:62:0x0068, B:64:0x0071, B:68:0x007e, B:51:0x0027, B:53:0x002f, B:55:0x0040, B:61:0x0064, B:56:0x0045, B:58:0x004d, B:60:0x0060, B:65:0x0075), top: B:74:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            PgC pgC = null;
            FBMask fBMask = null;
            int iA1y = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1847753590) {
                            if (iHashCode == 3344108) {
                                str = "mask";
                                if (strA0q.equals("mask")) {
                                    fBMask = (FBMask) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBMask.class);
                                    C2N6.A07(fBMask, "mask");
                                    if (!hashSetA0x.contains("mask")) {
                                        hashSetA0x = C18N.A0y(hashSetA0x);
                                        hashSetA0x.add(str);
                                    }
                                }
                            } else if (iHashCode == 1590012271 && strA0q.equals("timestamp_ms")) {
                                iA1y = abstractC78133k5.A1y();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("curve_type")) {
                            pgC = (PgC) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgC.class);
                            str = "curveType";
                            C2N6.A07(pgC, "curveType");
                            if (!hashSetA0x.contains("curveType")) {
                                hashSetA0x = C18N.A0y(hashSetA0x);
                                hashSetA0x.add(str);
                            }
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBMaskKeyframe.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBMaskKeyframe(pgC, fBMask, hashSetA0x, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBMaskKeyframe fBMaskKeyframe = (FBMaskKeyframe) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBMaskKeyframe.A00(), "curve_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBMaskKeyframe.A01(), "mask");
            ECK.A1W(c4mk, "timestamp_ms", fBMaskKeyframe.A00);
        }
    }

    public FBMaskKeyframe(PgC pgC, FBMask fBMask, Set set, int i) {
        this.A01 = pgC;
        this.A02 = fBMask;
        this.A00 = i;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PgC A00() {
        if (this.A03.contains("curveType")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = PgC.A0B;
                }
            }
        }
        return A04;
    }

    public FBMask A01() {
        if (this.A03.contains("mask")) {
            return this.A02;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    NKR nkr = InterfaceC56045Rut.A00;
                    A05 = NKR.A00;
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBMaskKeyframe) {
                FBMaskKeyframe fBMaskKeyframe = (FBMaskKeyframe) obj;
                if (A00() != fBMaskKeyframe.A00() || !C24750yX.areEqual(A01(), fBMaskKeyframe.A01()) || this.A00 != fBMaskKeyframe.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(A01(), AbstractC165647oU.A08(A00()) + 31) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        C18P.A0w(parcel, this.A02, i);
        parcel.writeInt(this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
