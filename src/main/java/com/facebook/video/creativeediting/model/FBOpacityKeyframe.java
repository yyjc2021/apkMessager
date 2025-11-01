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
public final class FBOpacityKeyframe implements Parcelable {
    public static volatile PgC A04;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(82);
    public float A00;
    public int A01;
    public PgC A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0061 A[Catch: Exception -> 0x006b, TRY_LEAVE, TryCatch #0 {Exception -> 0x006b, blocks: (B:37:0x0007, B:39:0x000f, B:52:0x004b, B:54:0x0054, B:58:0x0061, B:46:0x0027, B:48:0x002f, B:49:0x0034, B:51:0x003c, B:55:0x0058), top: B:64:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            PgC pgC = null;
            float fA1e = 0.0f;
            int iA1y = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1847753590) {
                            if (iHashCode != -1267206133) {
                                if (iHashCode == 1590012271 && strA0q.equals("timestamp_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("opacity")) {
                                fA1e = abstractC78133k5.A1e();
                            }
                        } else if (strA0q.equals("curve_type")) {
                            pgC = (PgC) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgC.class);
                            hashSetA0x = AbstractC44815L6u.A0p(pgC, "curveType", hashSetA0x);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBOpacityKeyframe.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBOpacityKeyframe(pgC, hashSetA0x, fA1e, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBOpacityKeyframe fBOpacityKeyframe = (FBOpacityKeyframe) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBOpacityKeyframe.A00(), "curve_type");
            float f = fBOpacityKeyframe.A00;
            c4mk.A16("opacity");
            c4mk.A0p(f);
            ECK.A1W(c4mk, "timestamp_ms", fBOpacityKeyframe.A01);
        }
    }

    public FBOpacityKeyframe(PgC pgC, Set set, float f, int i) {
        this.A02 = pgC;
        this.A00 = f;
        this.A01 = i;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PgC A00() {
        if (this.A03.contains("curveType")) {
            return this.A02;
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBOpacityKeyframe) {
                FBOpacityKeyframe fBOpacityKeyframe = (FBOpacityKeyframe) obj;
                if (A00() != fBOpacityKeyframe.A00() || this.A00 != fBOpacityKeyframe.A00 || this.A01 != fBOpacityKeyframe.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC36440HSv.A05(AbstractC165647oU.A08(A00()) + 31, this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A02));
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
