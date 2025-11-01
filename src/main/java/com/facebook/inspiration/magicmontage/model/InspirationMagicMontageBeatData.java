package com.facebook.inspiration.magicmontage.model;

import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
public final class InspirationMagicMontageBeatData {
    public final double A00;
    public final double A01;
    public final InspirationMagicMontageBeatAttributes A02;
    public final InspirationMagicMontageBeatStringAttributes A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0067, TryCatch #0 {Exception -> 0x0067, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x003f, B:19:0x0047, B:20:0x0050, B:22:0x0058, B:8:0x001c), top: B:28:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationMagicMontageBeatAttributes inspirationMagicMontageBeatAttributes = null;
            double dA12 = 0.0d;
            double dA122 = 0.0d;
            InspirationMagicMontageBeatStringAttributes inspirationMagicMontageBeatStringAttributes = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2129294769:
                                if (!strA1q.equals("startTime")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    dA122 = abstractC78133k5.A12();
                                    break;
                                }
                            case -1992012396:
                                if (strA1q.equals(TraceFieldType.Duration)) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 405645655:
                                if (strA1q.equals("attributes")) {
                                    inspirationMagicMontageBeatAttributes = (InspirationMagicMontageBeatAttributes) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMagicMontageBeatAttributes.class);
                                    break;
                                }
                                break;
                            case 969720904:
                                if (strA1q.equals("stringAttributes")) {
                                    inspirationMagicMontageBeatStringAttributes = (InspirationMagicMontageBeatStringAttributes) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMagicMontageBeatStringAttributes.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMagicMontageBeatData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationMagicMontageBeatData(inspirationMagicMontageBeatAttributes, inspirationMagicMontageBeatStringAttributes, dA12, dA122);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationMagicMontageBeatData inspirationMagicMontageBeatData = (InspirationMagicMontageBeatData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMagicMontageBeatData.A02, "attributes");
            double d = inspirationMagicMontageBeatData.A00;
            c4mk.A16(TraceFieldType.Duration);
            c4mk.A0o(d);
            double d2 = inspirationMagicMontageBeatData.A01;
            c4mk.A16("startTime");
            c4mk.A0o(d2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMagicMontageBeatData.A03, "stringAttributes");
            c4mk.A0j();
        }
    }

    public InspirationMagicMontageBeatData(InspirationMagicMontageBeatAttributes inspirationMagicMontageBeatAttributes, InspirationMagicMontageBeatStringAttributes inspirationMagicMontageBeatStringAttributes, double d, double d2) {
        this.A02 = inspirationMagicMontageBeatAttributes;
        this.A00 = d;
        this.A01 = d2;
        this.A03 = inspirationMagicMontageBeatStringAttributes;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationMagicMontageBeatData) {
                InspirationMagicMontageBeatData inspirationMagicMontageBeatData = (InspirationMagicMontageBeatData) obj;
                if (!C24750yX.areEqual(this.A02, inspirationMagicMontageBeatData.A02) || this.A00 != inspirationMagicMontageBeatData.A00 || this.A01 != inspirationMagicMontageBeatData.A01 || !C24750yX.areEqual(this.A03, inspirationMagicMontageBeatData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A00(this.A01, C2N6.A00(this.A00, C2N6.A03(this.A02))));
    }
}
