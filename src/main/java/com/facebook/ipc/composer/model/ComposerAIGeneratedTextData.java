package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC57470So1;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC56731STo;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerAIGeneratedTextData implements Parcelable {
    public static volatile GraphQLTextWithEntities A0B;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(22);
    public GraphQLTextWithEntities A00;
    public EnumC56731STo A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:3:0x000f, B:5:0x0017, B:6:0x001f, B:7:0x0022, B:11:0x002f, B:13:0x0037, B:14:0x003c, B:16:0x0048, B:17:0x004d, B:19:0x0055, B:20:0x005e, B:22:0x006a, B:23:0x006f, B:25:0x0077, B:26:0x007c, B:28:0x0084, B:29:0x008e, B:31:0x0096, B:32:0x009b, B:34:0x00a7, B:35:0x00ad, B:37:0x00b5, B:38:0x00c5, B:40:0x00d1, B:8:0x0025), top: B:46:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            EnumC56731STo enumC56731STo = null;
            boolean zA1S = false;
            String strA043 = null;
            String strA044 = null;
            GraphQLTextWithEntities graphQLTextWithEntities = null;
            String strA045 = null;
            String strA046 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA047 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1938614671:
                                if (!strA1q.equals(AbstractC44809L6o.A00(12))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1367861274:
                                if (strA1q.equals("original_generated_text_with_entities")) {
                                    graphQLTextWithEntities = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(graphQLTextWithEntities, "originalGeneratedTextWithEntities", hashSetA0x);
                                    break;
                                }
                                break;
                            case -1248642762:
                                if (strA1q.equals(ECE.A00(20))) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1130339546:
                                if (strA1q.equals("bottomsheet_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -236982773:
                                if (strA1q.equals("original_generated_text")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "originalGeneratedText");
                                    break;
                                }
                                break;
                            case -236732607:
                                if (strA1q.equals("is_pregenerated")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 762863301:
                                if (strA1q.equals(AbstractC50862Ofx.A00(38))) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1315662923:
                                if (strA1q.equals("generated_text_surface")) {
                                    enumC56731STo = (EnumC56731STo) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56731STo.class);
                                    break;
                                }
                                break;
                            case 1387593311:
                                if (strA1q.equals(AbstractC50862Ofx.A00(18))) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1494220390:
                                if (strA1q.equals("ai_generated_text_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerAIGeneratedTextData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerAIGeneratedTextData composerAIGeneratedTextData = new ComposerAIGeneratedTextData();
            composerAIGeneratedTextData.A02 = strA04;
            composerAIGeneratedTextData.A03 = strA042;
            composerAIGeneratedTextData.A01 = enumC56731STo;
            composerAIGeneratedTextData.A0A = zA1S;
            composerAIGeneratedTextData.A04 = strA043;
            composerAIGeneratedTextData.A05 = strA044;
            C2N6.A07(strA047, "originalGeneratedText");
            composerAIGeneratedTextData.A06 = strA047;
            composerAIGeneratedTextData.A00 = graphQLTextWithEntities;
            composerAIGeneratedTextData.A07 = strA045;
            composerAIGeneratedTextData.A08 = strA046;
            composerAIGeneratedTextData.A09 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerAIGeneratedTextData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerAIGeneratedTextData composerAIGeneratedTextData = (ComposerAIGeneratedTextData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "ai_generated_text_id", composerAIGeneratedTextData.A02);
            AbstractC39481nm.A0E(c4mk, "bottomsheet_id", composerAIGeneratedTextData.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerAIGeneratedTextData.A01, "generated_text_surface");
            boolean z = composerAIGeneratedTextData.A0A;
            c4mk.A16("is_pregenerated");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(18), composerAIGeneratedTextData.A04);
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(38), composerAIGeneratedTextData.A05);
            AbstractC39481nm.A0E(c4mk, "original_generated_text", composerAIGeneratedTextData.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerAIGeneratedTextData.A00(), "original_generated_text_with_entities");
            AbstractC39481nm.A0E(c4mk, ECE.A00(20), composerAIGeneratedTextData.A07);
            AbstractC39481nm.A0E(c4mk, AbstractC44809L6o.A00(12), composerAIGeneratedTextData.A08);
            c4mk.A0j();
        }
    }

    public GraphQLTextWithEntities A00() {
        if (this.A09.contains("originalGeneratedTextWithEntities")) {
            return this.A00;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    GraphQLTextWithEntities graphQLTextWithEntitiesA00 = AbstractC57470So1.A00("");
                    C24750yX.A0C(graphQLTextWithEntitiesA00);
                    A0B = graphQLTextWithEntitiesA00;
                }
            }
        }
        return A0B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerAIGeneratedTextData) {
                ComposerAIGeneratedTextData composerAIGeneratedTextData = (ComposerAIGeneratedTextData) obj;
                if (!C24750yX.areEqual(this.A02, composerAIGeneratedTextData.A02) || !C24750yX.areEqual(this.A03, composerAIGeneratedTextData.A03) || this.A01 != composerAIGeneratedTextData.A01 || this.A0A != composerAIGeneratedTextData.A0A || !C24750yX.areEqual(this.A04, composerAIGeneratedTextData.A04) || !C24750yX.areEqual(this.A05, composerAIGeneratedTextData.A05) || !C24750yX.areEqual(this.A06, composerAIGeneratedTextData.A06) || !C24750yX.areEqual(A00(), composerAIGeneratedTextData.A00()) || !C24750yX.areEqual(this.A07, composerAIGeneratedTextData.A07) || !C24750yX.areEqual(this.A08, composerAIGeneratedTextData.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(A00(), C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02((C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31) + AbstractC165647oU.A08(this.A01), this.A0A)))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerAIGeneratedTextData{aiGeneratedTextId=");
        sbA0k.append(this.A02);
        sbA0k.append(", bottomsheetId=");
        sbA0k.append(this.A03);
        sbA0k.append(", generatedTextSurface=");
        sbA0k.append(this.A01);
        sbA0k.append(", isPregenerated=");
        sbA0k.append(this.A0A);
        sbA0k.append(AbstractC36434HSp.A00(162));
        sbA0k.append(this.A04);
        sbA0k.append(", metagenResponseId=");
        sbA0k.append(this.A05);
        sbA0k.append(", originalGeneratedText=");
        sbA0k.append(this.A06);
        sbA0k.append(", originalGeneratedTextWithEntities=");
        sbA0k.append(A00());
        sbA0k.append(AbstractC36434HSp.A00(169));
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC36434HSp.A00(15));
        return AbstractC165647oU.A0b(this.A08, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A0x(parcel, this.A01);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
        AbstractC44815L6u.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
