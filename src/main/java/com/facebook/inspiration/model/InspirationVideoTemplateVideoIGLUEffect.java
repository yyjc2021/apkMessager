package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53714QYv;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.Pe3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateVideoIGLUEffect implements Parcelable {
    public static volatile Pe3 A0A;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(97);
    public int A00;
    public int A01;
    public InspirationVideoTemplateTransitionContext A02;
    public Pe3 A03;
    public ImmutableList A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0018 A[Catch: Exception -> 0x00c9, TryCatch #0 {Exception -> 0x00c9, blocks: (B:50:0x0005, B:52:0x000d, B:53:0x0015, B:54:0x0018, B:58:0x0025, B:60:0x002d, B:61:0x0039, B:63:0x0041, B:64:0x004d, B:66:0x0056, B:67:0x0061, B:69:0x0069, B:70:0x0070, B:72:0x0078, B:73:0x007f, B:75:0x0087, B:76:0x008e, B:78:0x0096, B:79:0x009e, B:81:0x00a6, B:82:0x00ae, B:84:0x00b6, B:55:0x001b), top: B:90:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53714QYv c53714QYv = new C53714QYv();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -926053069:
                                if (!strA0q.equals("properties")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoIGLUEffectProperty.class);
                                    c53714QYv.A04 = immutableListA01;
                                    C2N6.A07(immutableListA01, "properties");
                                    break;
                                }
                            case -896505829:
                                if (strA0q.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                    c53714QYv.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -557632268:
                                if (strA0q.equals("end_time_ms")) {
                                    c53714QYv.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    c53714QYv.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1004698318:
                                if (strA0q.equals("clip_level_effect_index")) {
                                    c53714QYv.A05 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1106770299:
                                if (strA0q.equals("start_time_ms")) {
                                    c53714QYv.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1367221445:
                                if (strA0q.equals("transition_context")) {
                                    c53714QYv.A02 = (InspirationVideoTemplateTransitionContext) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoTemplateTransitionContext.class);
                                    break;
                                }
                                break;
                            case 1661264168:
                                if (strA0q.equals("effect_type")) {
                                    c53714QYv.A00((Pe3) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe3.class));
                                    break;
                                }
                                break;
                            case 1716145760:
                                if (strA0q.equals("effect_i_d")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53714QYv.A06 = strA04;
                                    C2N6.A07(strA04, "effectID");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateVideoIGLUEffect.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateVideoIGLUEffect(c53714QYv);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateVideoIGLUEffect inspirationVideoTemplateVideoIGLUEffect = (InspirationVideoTemplateVideoIGLUEffect) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, inspirationVideoTemplateVideoIGLUEffect.A05, "clip_level_effect_index");
            AbstractC39481nm.A0E(c4mk, "effect_i_d", inspirationVideoTemplateVideoIGLUEffect.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoTemplateVideoIGLUEffect.A00(), "effect_type");
            int i = inspirationVideoTemplateVideoIGLUEffect.A00;
            c4mk.A16("end_time_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "name", inspirationVideoTemplateVideoIGLUEffect.A07);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "properties", inspirationVideoTemplateVideoIGLUEffect.A04);
            AbstractC39481nm.A0E(c4mk, Property.SYMBOL_Z_ORDER_SOURCE, inspirationVideoTemplateVideoIGLUEffect.A08);
            int i2 = inspirationVideoTemplateVideoIGLUEffect.A01;
            c4mk.A16("start_time_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoTemplateVideoIGLUEffect.A02, "transition_context");
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplateVideoIGLUEffect(C53714QYv c53714QYv) {
        this.A05 = c53714QYv.A05;
        String str = c53714QYv.A06;
        C2N6.A07(str, "effectID");
        this.A06 = str;
        this.A03 = c53714QYv.A03;
        this.A00 = c53714QYv.A00;
        this.A07 = c53714QYv.A07;
        ImmutableList immutableList = c53714QYv.A04;
        C2N6.A07(immutableList, "properties");
        this.A04 = immutableList;
        this.A08 = c53714QYv.A08;
        this.A01 = c53714QYv.A01;
        this.A02 = c53714QYv.A02;
        this.A09 = Collections.unmodifiableSet(c53714QYv.A09);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pe3 A00() {
        if (this.A09.contains("effectType")) {
            return this.A03;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = Pe3.A02;
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateVideoIGLUEffect) {
                InspirationVideoTemplateVideoIGLUEffect inspirationVideoTemplateVideoIGLUEffect = (InspirationVideoTemplateVideoIGLUEffect) obj;
                if (!C24750yX.areEqual(this.A05, inspirationVideoTemplateVideoIGLUEffect.A05) || !C24750yX.areEqual(this.A06, inspirationVideoTemplateVideoIGLUEffect.A06) || A00() != inspirationVideoTemplateVideoIGLUEffect.A00() || this.A00 != inspirationVideoTemplateVideoIGLUEffect.A00 || !C24750yX.areEqual(this.A07, inspirationVideoTemplateVideoIGLUEffect.A07) || !C24750yX.areEqual(this.A04, inspirationVideoTemplateVideoIGLUEffect.A04) || !C24750yX.areEqual(this.A08, inspirationVideoTemplateVideoIGLUEffect.A08) || this.A01 != inspirationVideoTemplateVideoIGLUEffect.A01 || !C24750yX.areEqual(this.A02, inspirationVideoTemplateVideoIGLUEffect.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A04(this.A08, C2N6.A04(this.A04, C2N6.A04(this.A07, (((C2N6.A04(this.A06, C2N6.A03(this.A05)) * 31) + AbstractC165647oU.A08(A00())) * 31) + this.A00))) * 31) + this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A05);
        parcel.writeString(this.A06);
        C18P.A0x(parcel, this.A03);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A07);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A04);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoIGLUEffectProperty) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A08);
        parcel.writeInt(this.A01);
        C18P.A0w(parcel, this.A02, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
