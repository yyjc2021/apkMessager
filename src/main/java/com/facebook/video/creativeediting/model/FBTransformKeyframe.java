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
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PgC;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBTransformKeyframe implements Parcelable {
    public static volatile PgC A07;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(86);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public PgC A05;
    public Set A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:45:0x001e A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:41:0x000b, B:43:0x0013, B:44:0x001b, B:45:0x001e, B:49:0x002a, B:51:0x0032, B:52:0x0041, B:54:0x0049, B:55:0x004e, B:57:0x0056, B:58:0x005b, B:60:0x0063, B:61:0x0068, B:63:0x0071, B:64:0x0076, B:66:0x007f, B:46:0x0021), top: B:72:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            PgC pgC = null;
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            int iA1y = 0;
            float fA1e3 = 0.0f;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            float fA1e4 = 1.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1847753590:
                                if (!strA0q.equals("curve_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    pgC = (PgC) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgC.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pgC, "curveType", hashSetA0x);
                                    break;
                                }
                            case -1817104942:
                                if (strA0q.equals("left_percentage")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 109250890:
                                if (strA0q.equals("scale")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 720621508:
                                if (strA0q.equals("top_percentage")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1590012271:
                                if (strA0q.equals("timestamp_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBTransformKeyframe.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBTransformKeyframe(pgC, hashSetA0x, fA1e, fA1e2, fA1e4, fA1e3, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBTransformKeyframe fBTransformKeyframe = (FBTransformKeyframe) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBTransformKeyframe.A00(), "curve_type");
            float f = fBTransformKeyframe.A00;
            c4mk.A16("left_percentage");
            c4mk.A0p(f);
            float f2 = fBTransformKeyframe.A01;
            c4mk.A16("rotation");
            c4mk.A0p(f2);
            float f3 = fBTransformKeyframe.A02;
            c4mk.A16("scale");
            c4mk.A0p(f3);
            int i = fBTransformKeyframe.A04;
            c4mk.A16("timestamp_ms");
            c4mk.A0q(i);
            AbstractC44814L6t.A1M(c4mk, "top_percentage", fBTransformKeyframe.A03);
        }
    }

    public FBTransformKeyframe(PgC pgC, Set set, float f, float f2, float f3, float f4, int i) {
        this.A05 = pgC;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A04 = i;
        this.A03 = f4;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PgC A00() {
        if (this.A06.contains("curveType")) {
            return this.A05;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = PgC.A0B;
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
            if (obj instanceof FBTransformKeyframe) {
                FBTransformKeyframe fBTransformKeyframe = (FBTransformKeyframe) obj;
                if (A00() != fBTransformKeyframe.A00() || this.A00 != fBTransformKeyframe.A00 || this.A01 != fBTransformKeyframe.A01 || this.A02 != fBTransformKeyframe.A02 || this.A04 != fBTransformKeyframe.A04 || this.A03 != fBTransformKeyframe.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05((AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC165647oU.A08(A00()) + 31, this.A00), this.A01), this.A02) * 31) + this.A04, this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A05));
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeInt(this.A04);
        parcel.writeFloat(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
