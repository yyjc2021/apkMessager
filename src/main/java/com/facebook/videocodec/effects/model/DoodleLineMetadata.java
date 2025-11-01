package com.facebook.videocodec.effects.model;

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
import p000X.AbstractC22362AkN;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC40020Iyj;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class DoodleLineMetadata implements Parcelable {
    public static volatile EnumC40020Iyj A04;
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(0);
    public float A00;
    public int A01;
    public EnumC40020Iyj A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0063 A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:3:0x0007, B:5:0x000f, B:18:0x0041, B:20:0x0049, B:24:0x0063, B:12:0x0027, B:14:0x002f, B:15:0x0034, B:17:0x003c, B:21:0x005a), top: B:30:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC40020Iyj enumC40020Iyj = null;
            int iA1y = 0;
            float fA1e = 0.0f;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3530753) {
                            if (iA03 != 94842723) {
                                if (iA03 == 2127963423 && strA1q.equals("brush_type")) {
                                    enumC40020Iyj = (EnumC40020Iyj) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC40020Iyj.class);
                                    C2N6.A07(enumC40020Iyj, "brushType");
                                    hashSetA0x = AbstractC22362AkN.A13("brushType", hashSetA0x);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("color")) {
                                iA1y = abstractC78133k5.A1y();
                            }
                        } else if (strA1q.equals("size")) {
                            fA1e = abstractC78133k5.A1e();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, DoodleLineMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            DoodleLineMetadata doodleLineMetadata = new DoodleLineMetadata();
            doodleLineMetadata.A02 = enumC40020Iyj;
            doodleLineMetadata.A01 = iA1y;
            doodleLineMetadata.A00 = fA1e;
            doodleLineMetadata.A03 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return doodleLineMetadata;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            DoodleLineMetadata doodleLineMetadata = (DoodleLineMetadata) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, doodleLineMetadata.A00(), "brush_type");
            int i = doodleLineMetadata.A01;
            c4mk.A16("color");
            c4mk.A0q(i);
            float f = doodleLineMetadata.A00;
            c4mk.A16("size");
            c4mk.A0p(f);
            c4mk.A0j();
        }
    }

    public EnumC40020Iyj A00() {
        if (this.A03.contains("brushType")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC40020Iyj.A03;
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
            if (obj instanceof DoodleLineMetadata) {
                DoodleLineMetadata doodleLineMetadata = (DoodleLineMetadata) obj;
                if (A00() != doodleLineMetadata.A00() || this.A01 != doodleLineMetadata.A01 || this.A00 != doodleLineMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(((AbstractC165647oU.A08(A00()) + 31) * 31) + this.A01, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A02));
        parcel.writeInt(this.A01);
        parcel.writeFloat(this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
