package com.facebook.inspiration.magicmontage.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationMagicMontageBeatEvents {
    public final ImmutableList A00;
    public final String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.String] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            ImmutableList immutableList;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String str2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1291329255) {
                            if (iA03 == -101715831) {
                                str = "sourceMedia";
                                if (strA1q.equals("sourceMedia")) {
                                    ?? A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    str2 = A04;
                                    immutableList = A04;
                                    C2N6.A07(immutableList, str);
                                }
                            }
                            abstractC78133k5.A2B();
                        } else {
                            str = "events";
                            if (strA1q.equals("events")) {
                                ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationMagicMontageBeatData.class);
                                immutableListM410of = immutableListA01;
                                immutableList = immutableListA01;
                                C2N6.A07(immutableList, str);
                            }
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMagicMontageBeatEvents.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationMagicMontageBeatEvents(immutableListM410of, str2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationMagicMontageBeatEvents inspirationMagicMontageBeatEvents = (InspirationMagicMontageBeatEvents) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "events", inspirationMagicMontageBeatEvents.A00);
            AbstractC39481nm.A0E(c4mk, "sourceMedia", inspirationMagicMontageBeatEvents.A01);
            c4mk.A0j();
        }
    }

    public InspirationMagicMontageBeatEvents(ImmutableList immutableList, String str) {
        C2N6.A07(immutableList, "events");
        this.A00 = immutableList;
        C2N6.A07(str, "sourceMedia");
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationMagicMontageBeatEvents) {
                InspirationMagicMontageBeatEvents inspirationMagicMontageBeatEvents = (InspirationMagicMontageBeatEvents) obj;
                if (!C24750yX.areEqual(this.A00, inspirationMagicMontageBeatEvents.A00) || !C24750yX.areEqual(this.A01, inspirationMagicMontageBeatEvents.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
