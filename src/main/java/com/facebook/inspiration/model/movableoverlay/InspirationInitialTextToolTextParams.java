package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.Pij;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationInitialTextToolTextParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(39);
    public Pij A00;
    public InspirationGraphQLTextWithEntities A01;
    public Float A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0035, B:16:0x003d, B:17:0x0042, B:19:0x004a, B:20:0x004f, B:22:0x0057, B:23:0x0060, B:25:0x0068, B:8:0x001b), top: B:31:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            Float fA0k = null;
            InspirationGraphQLTextWithEntities inspirationGraphQLTextWithEntities = null;
            Pij pij = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -169948061:
                                if (!strA0q.equals("initial_text_with_entities")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    inspirationGraphQLTextWithEntities = (InspirationGraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationGraphQLTextWithEntities.class);
                                    break;
                                }
                            case -2795703:
                                if (strA0q.equals("initial_blocking_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 285815724:
                                if (strA0q.equals("initial_text_alignment")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 658202158:
                                if (strA0q.equals("selection_source")) {
                                    pij = (Pij) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pij.class);
                                    break;
                                }
                                break;
                            case 768119960:
                                if (strA0q.equals("initial_text_size")) {
                                    fA0k = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationInitialTextToolTextParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationInitialTextToolTextParams inspirationInitialTextToolTextParams = new InspirationInitialTextToolTextParams();
            inspirationInitialTextToolTextParams.A03 = strA04;
            inspirationInitialTextToolTextParams.A04 = strA042;
            inspirationInitialTextToolTextParams.A02 = fA0k;
            inspirationInitialTextToolTextParams.A01 = inspirationGraphQLTextWithEntities;
            inspirationInitialTextToolTextParams.A00 = pij;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationInitialTextToolTextParams;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationInitialTextToolTextParams inspirationInitialTextToolTextParams = (InspirationInitialTextToolTextParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "initial_blocking_type", inspirationInitialTextToolTextParams.A03);
            AbstractC39481nm.A0E(c4mk, "initial_text_alignment", inspirationInitialTextToolTextParams.A04);
            AbstractC39481nm.A0B(c4mk, inspirationInitialTextToolTextParams.A02, "initial_text_size");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationInitialTextToolTextParams.A01, "initial_text_with_entities");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationInitialTextToolTextParams.A00, "selection_source");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationInitialTextToolTextParams) {
                InspirationInitialTextToolTextParams inspirationInitialTextToolTextParams = (InspirationInitialTextToolTextParams) obj;
                if (!C24750yX.areEqual(this.A03, inspirationInitialTextToolTextParams.A03) || !C24750yX.areEqual(this.A04, inspirationInitialTextToolTextParams.A04) || !C24750yX.areEqual(this.A02, inspirationInitialTextToolTextParams.A02) || !C24750yX.areEqual(this.A01, inspirationInitialTextToolTextParams.A01) || this.A00 != inspirationInitialTextToolTextParams.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A04, C2N6.A03(this.A03))));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        AbstractC50866Og1.A13(parcel, this.A02);
        InspirationGraphQLTextWithEntities inspirationGraphQLTextWithEntities = this.A01;
        if (inspirationGraphQLTextWithEntities == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationGraphQLTextWithEntities.writeToParcel(parcel, i);
        }
        Pij pij = this.A00;
        if (pij == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, pij);
        }
    }
}
