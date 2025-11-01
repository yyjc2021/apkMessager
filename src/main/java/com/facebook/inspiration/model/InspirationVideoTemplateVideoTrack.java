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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateVideoTrack implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(0);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[Catch: Exception -> 0x0082, TryCatch #0 {Exception -> 0x0082, blocks: (B:3:0x0010, B:5:0x0018, B:6:0x0020, B:7:0x0023, B:11:0x002f, B:13:0x0037, B:14:0x0041, B:16:0x0049, B:17:0x0055, B:19:0x005d, B:20:0x0069, B:22:0x0072, B:8:0x0026), top: B:28:0x0010 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            ImmutableList immutableListM410of4 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1909310018:
                                if (!strA0q.equals("transitions")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of4 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoTransition.class);
                                    C2N6.A07(immutableListM410of4, "transitions");
                                    break;
                                }
                            case -1249023244:
                                if (strA0q.equals("ar_effects")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoAREffect.class);
                                    C2N6.A07(immutableListM410of, "arEffects");
                                    break;
                                }
                                break;
                            case 23286762:
                                if (strA0q.equals("iglu_effects")) {
                                    immutableListM410of3 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoIGLUEffect.class);
                                    C2N6.A07(immutableListM410of3, "igluEffects");
                                    break;
                                }
                                break;
                            case 94750499:
                                if (strA0q.equals("clips")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoClip.class);
                                    C2N6.A07(immutableListM410of2, "clips");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateVideoTrack.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateVideoTrack(immutableListM410of, immutableListM410of2, immutableListM410of3, immutableListM410of4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateVideoTrack inspirationVideoTemplateVideoTrack = (InspirationVideoTemplateVideoTrack) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ar_effects", inspirationVideoTemplateVideoTrack.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "clips", inspirationVideoTemplateVideoTrack.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "iglu_effects", inspirationVideoTemplateVideoTrack.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "transitions", inspirationVideoTemplateVideoTrack.A03);
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplateVideoTrack(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4) {
        C2N6.A07(immutableList, "arEffects");
        this.A00 = immutableList;
        C2N6.A07(immutableList2, "clips");
        this.A01 = immutableList2;
        C2N6.A07(immutableList3, "igluEffects");
        this.A02 = immutableList3;
        C2N6.A07(immutableList4, "transitions");
        this.A03 = immutableList4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateVideoTrack) {
                InspirationVideoTemplateVideoTrack inspirationVideoTemplateVideoTrack = (InspirationVideoTemplateVideoTrack) obj;
                if (!C24750yX.areEqual(this.A00, inspirationVideoTemplateVideoTrack.A00) || !C24750yX.areEqual(this.A01, inspirationVideoTemplateVideoTrack.A01) || !C24750yX.areEqual(this.A02, inspirationVideoTemplateVideoTrack.A02) || !C24750yX.areEqual(this.A03, inspirationVideoTemplateVideoTrack.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoAREffect) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoClip) c4ggA0a2.next(), i);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a3.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoIGLUEffect) c4ggA0a3.next(), i);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a4.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoTransition) c4ggA0a4.next(), i);
        }
    }
}
