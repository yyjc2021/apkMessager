package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateVideoIGLUEffectProperty implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(98);
    public ImmutableList A00;
    public Float A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[Catch: Exception -> 0x006e, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:3:0x0007, B:5:0x000f, B:18:0x004b, B:20:0x0057, B:24:0x0064, B:12:0x0027, B:14:0x002f, B:15:0x0039, B:17:0x0041, B:21:0x005b), top: B:30:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Float fA0k = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1446666299) {
                            if (iHashCode != -1019563339) {
                                if (iHashCode == 1318671859 && strA0q.equals(AbstractC76793hO.A00(28))) {
                                    fA0k = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("property_name")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "propertyName");
                            }
                        } else if (strA0q.equals("keyframes")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.class);
                            C2N6.A07(immutableListM410of, "keyframes");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateVideoIGLUEffectProperty.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateVideoIGLUEffectProperty(immutableListM410of, fA0k, strA04);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateVideoIGLUEffectProperty inspirationVideoTemplateVideoIGLUEffectProperty = (InspirationVideoTemplateVideoIGLUEffectProperty) obj;
            c4mk.A0m();
            AbstractC39481nm.A0B(c4mk, inspirationVideoTemplateVideoIGLUEffectProperty.A01, AbstractC76793hO.A00(28));
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "keyframes", inspirationVideoTemplateVideoIGLUEffectProperty.A00);
            AbstractC39481nm.A0E(c4mk, "property_name", inspirationVideoTemplateVideoIGLUEffectProperty.A02);
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplateVideoIGLUEffectProperty(ImmutableList immutableList, Float f, String str) {
        this.A01 = f;
        C2N6.A07(immutableList, "keyframes");
        this.A00 = immutableList;
        C2N6.A07(str, "propertyName");
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateVideoIGLUEffectProperty) {
                InspirationVideoTemplateVideoIGLUEffectProperty inspirationVideoTemplateVideoIGLUEffectProperty = (InspirationVideoTemplateVideoIGLUEffectProperty) obj;
                if (!C24750yX.areEqual(this.A01, inspirationVideoTemplateVideoIGLUEffectProperty.A01) || !C24750yX.areEqual(this.A00, inspirationVideoTemplateVideoIGLUEffectProperty.A00) || !C24750yX.areEqual(this.A02, inspirationVideoTemplateVideoIGLUEffectProperty.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Float f = this.A01;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A02);
    }
}
