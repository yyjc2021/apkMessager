package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBSubjectEffectData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(85);
    public ImmutableList A00;
    public ImmutableMap A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:45:0x001e A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:41:0x000b, B:43:0x0013, B:44:0x001b, B:45:0x001e, B:49:0x002a, B:51:0x0032, B:52:0x0044, B:54:0x004c, B:55:0x0058, B:57:0x0061, B:58:0x0066, B:60:0x006e, B:61:0x0078, B:63:0x0080, B:64:0x0085, B:66:0x008d, B:46:0x0021), top: B:72:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA0l = null;
            String strA04 = null;
            String strA042 = null;
            ImmutableMap immutableMapA0Z = RegularImmutableMap.A03;
            String strA043 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -648230841:
                                if (!strA0q.equals("original_mask_uri")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -56419531:
                                if (strA0q.equals("effect_color")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1233961579:
                                if (strA0q.equals("generation_prompt")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "generationPrompt");
                                    break;
                                }
                                break;
                            case 1239095321:
                                if (strA0q.equals("upload_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1260313620:
                                if (strA0q.equals("subject_cutouts")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBSubjectCutout.class);
                                    C2N6.A07(immutableListM410of, "subjectCutouts");
                                    break;
                                }
                                break;
                            case 1404670830:
                                if (strA0q.equals("effect_customizations")) {
                                    immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), Float.class);
                                    C2N6.A07(immutableMapA0Z, "effectCustomizations");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBSubjectEffectData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBSubjectEffectData(immutableListM410of, immutableMapA0Z, numA0l, strA043, strA04, strA042);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBSubjectEffectData fBSubjectEffectData = (FBSubjectEffectData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, fBSubjectEffectData.A02, "effect_color");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBSubjectEffectData.A01, "effect_customizations");
            AbstractC39481nm.A0E(c4mk, "generation_prompt", fBSubjectEffectData.A03);
            AbstractC39481nm.A0E(c4mk, "original_mask_uri", fBSubjectEffectData.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "subject_cutouts", fBSubjectEffectData.A00);
            AbstractC39481nm.A0E(c4mk, "upload_id", fBSubjectEffectData.A05);
            c4mk.A0j();
        }
    }

    public FBSubjectEffectData(ImmutableList immutableList, ImmutableMap immutableMap, Integer num, String str, String str2, String str3) {
        this.A02 = num;
        C2N6.A07(immutableMap, "effectCustomizations");
        this.A01 = immutableMap;
        C2N6.A07(str, "generationPrompt");
        this.A03 = str;
        this.A04 = str2;
        C2N6.A07(immutableList, "subjectCutouts");
        this.A00 = immutableList;
        this.A05 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBSubjectEffectData) {
                FBSubjectEffectData fBSubjectEffectData = (FBSubjectEffectData) obj;
                if (!C24750yX.areEqual(this.A02, fBSubjectEffectData.A02) || !C24750yX.areEqual(this.A01, fBSubjectEffectData.A01) || !C24750yX.areEqual(this.A03, fBSubjectEffectData.A03) || !C24750yX.areEqual(this.A04, fBSubjectEffectData.A04) || !C24750yX.areEqual(this.A00, fBSubjectEffectData.A00) || !C24750yX.areEqual(this.A05, fBSubjectEffectData.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A03(this.A02))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A02);
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A01);
        while (c4ggA0Y.hasNext()) {
            parcel.writeFloat(C18N.A00(ECL.A0B(parcel, c4ggA0Y)));
        }
        parcel.writeString(this.A03);
        C18P.A10(parcel, this.A04);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((FBSubjectCutout) c4ggA0a.next(), i);
        }
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
