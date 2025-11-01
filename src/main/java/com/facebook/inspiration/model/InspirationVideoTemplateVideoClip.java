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
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateVideoClip implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(96);
    public int A00;
    public ImmutableList A01;
    public ImmutableList A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:3:0x0009, B:5:0x0011, B:18:0x004a, B:20:0x0052, B:24:0x0066, B:12:0x0029, B:14:0x0031, B:15:0x003d, B:17:0x0045, B:21:0x005d), top: B:30:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1934549882) {
                            if (iHashCode != -1249023244) {
                                if (iHashCode == 23286762 && strA0q.equals("iglu_effects")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoIGLUEffect.class);
                                    C2N6.A07(immutableListM410of2, "igluEffects");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("ar_effects")) {
                                immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoAREffect.class);
                                C2N6.A07(immutableListM410of, "arEffects");
                            }
                        } else if (strA0q.equals("durations_ms")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateVideoClip.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateVideoClip(immutableListM410of, immutableListM410of2, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateVideoClip inspirationVideoTemplateVideoClip = (InspirationVideoTemplateVideoClip) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ar_effects", inspirationVideoTemplateVideoClip.A01);
            int i = inspirationVideoTemplateVideoClip.A00;
            c4mk.A16("durations_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "iglu_effects", inspirationVideoTemplateVideoClip.A02);
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplateVideoClip(ImmutableList immutableList, ImmutableList immutableList2, int i) {
        C2N6.A07(immutableList, "arEffects");
        this.A01 = immutableList;
        this.A00 = i;
        C2N6.A07(immutableList2, "igluEffects");
        this.A02 = immutableList2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateVideoClip) {
                InspirationVideoTemplateVideoClip inspirationVideoTemplateVideoClip = (InspirationVideoTemplateVideoClip) obj;
                if (!C24750yX.areEqual(this.A01, inspirationVideoTemplateVideoClip.A01) || this.A00 != inspirationVideoTemplateVideoClip.A00 || !C24750yX.areEqual(this.A02, inspirationVideoTemplateVideoClip.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoAREffect) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A00);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoIGLUEffect) c4ggA0a2.next(), i);
        }
    }
}
