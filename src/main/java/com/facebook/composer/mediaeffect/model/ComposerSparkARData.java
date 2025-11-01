package com.facebook.composer.mediaeffect.model;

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
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C45542Lfe;
import p000X.C45703Lij;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerSparkARData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(19);
    public C45703Lij A00;
    public ImmutableList A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x0078, TRY_LEAVE, TryCatch #0 {Exception -> 0x0078, blocks: (B:3:0x0006, B:5:0x000e, B:18:0x0047, B:20:0x004f, B:24:0x0060, B:12:0x0026, B:14:0x002e, B:15:0x003a, B:17:0x0042, B:21:0x0057), top: B:30:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C45703Lij c45703Lij = null;
            String strA04 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -861574989) {
                            if (iHashCode != -258179881) {
                                if (iHashCode == 1319521860 && strA0q.equals("mask_effect")) {
                                    c45703Lij = (C45703Lij) AbstractC39481nm.A03(abstractC78133k5, c4mv, C45703Lij.class);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("ar_effect_params_list")) {
                                immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, C45542Lfe.class);
                                C2N6.A07(immutableListM410of, "arEffectParamsList");
                            }
                        } else if (strA0q.equals("output_media_type")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerSparkARData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerSparkARData composerSparkARData = new ComposerSparkARData();
            C2N6.A07(immutableListM410of, "arEffectParamsList");
            composerSparkARData.A01 = immutableListM410of;
            composerSparkARData.A00 = c45703Lij;
            composerSparkARData.A02 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerSparkARData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerSparkARData composerSparkARData = (ComposerSparkARData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ar_effect_params_list", composerSparkARData.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerSparkARData.A00, "mask_effect");
            AbstractC39481nm.A0E(c4mk, "output_media_type", composerSparkARData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerSparkARData) {
                ComposerSparkARData composerSparkARData = (ComposerSparkARData) obj;
                if (!C24750yX.areEqual(this.A01, composerSparkARData.A01) || !C24750yX.areEqual(this.A00, composerSparkARData.A00) || !C24750yX.areEqual(this.A02, composerSparkARData.A02)) {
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
        NQ3.A0A(parcel, this.A01);
        AbstractC44815L6u.A0x(parcel, this.A00);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
