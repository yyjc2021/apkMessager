package com.facebook.inspiration.model;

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
import p000X.AbstractC50866Og1;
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
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.EnumC52226Pgp;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe implements Parcelable {
    public static volatile EnumC52226Pgp A04;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(99);
    public float A00;
    public EnumC52226Pgp A01;
    public Float A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[Catch: Exception -> 0x0077, TRY_LEAVE, TryCatch #0 {Exception -> 0x0077, blocks: (B:3:0x0007, B:5:0x000f, B:20:0x0058, B:22:0x0060, B:26:0x006d, B:12:0x0027, B:14:0x0030, B:15:0x0035, B:17:0x003d, B:19:0x0050, B:23:0x0064), top: B:32:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC52226Pgp enumC52226Pgp = null;
            float fA1e = 0.0f;
            Float fA0k = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1926771596) {
                            if (iHashCode != 111972721) {
                                if (iHashCode == 568958414 && strA0q.equals("normalized_timestamp")) {
                                    fA1e = abstractC78133k5.A1e();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("value")) {
                                fA0k = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                            }
                        } else if (strA0q.equals("animation_curve")) {
                            enumC52226Pgp = (EnumC52226Pgp) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52226Pgp.class);
                            C2N6.A07(enumC52226Pgp, "animationCurve");
                            if (!hashSetA0x.contains("animationCurve")) {
                                hashSetA0x = C18N.A0y(hashSetA0x);
                                hashSetA0x.add("animationCurve");
                            }
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe(enumC52226Pgp, fA0k, hashSetA0x, fA1e);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe = (InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A00(), "animation_curve");
            float f = inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A00;
            c4mk.A16("normalized_timestamp");
            c4mk.A0p(f);
            AbstractC39481nm.A0B(c4mk, inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A02, "value");
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe(EnumC52226Pgp enumC52226Pgp, Float f, Set set, float f2) {
        this.A01 = enumC52226Pgp;
        this.A00 = f2;
        this.A02 = f;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC52226Pgp A00() {
        if (this.A03.contains("animationCurve")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC52226Pgp.A01;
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
            if (obj instanceof InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe) {
                InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe = (InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe) obj;
                if (A00() != inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A00() || this.A00 != inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A00 || !C24750yX.areEqual(this.A02, inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, AbstractC36440HSv.A05(AbstractC165647oU.A08(A00()) + 31, this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        parcel.writeFloat(this.A00);
        AbstractC50866Og1.A13(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
