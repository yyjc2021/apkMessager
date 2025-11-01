package com.facebook.ipc.composer.model;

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
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CollaborativePromptsModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(20);
    public int A00;
    public int A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x00c9, TryCatch #0 {Exception -> 0x00c9, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0033, B:14:0x0038, B:16:0x0040, B:17:0x0045, B:19:0x004d, B:20:0x0057, B:22:0x005f, B:23:0x0069, B:25:0x0071, B:26:0x0076, B:28:0x007e, B:29:0x0083, B:31:0x008b, B:8:0x0021), top: B:41:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            int iA1y2 = 0;
            String strA042 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA0z = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1981546130:
                                if (!strA0q.equals("contributors_uris")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "contributorsUris");
                                    break;
                                }
                            case -1470605342:
                                if (strA0q.equals("media_picker_title")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -979805852:
                                if (strA0q.equals("prompt")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "prompt");
                                    break;
                                }
                                break;
                            case -798298666:
                                if (strA0q.equals("prompt_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "promptId");
                                    break;
                                }
                                break;
                            case 115008749:
                                if (strA0q.equals("attribution_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "attributionText");
                                    break;
                                }
                                break;
                            case 506361563:
                                if (strA0q.equals("group_id")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1815197715:
                                if (strA0q.equals("total_contributors")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CollaborativePromptsModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CollaborativePromptsModel collaborativePromptsModel = new CollaborativePromptsModel();
            C2N6.A07(strA042, "attributionText");
            collaborativePromptsModel.A03 = strA042;
            C2N6.A07(immutableListM410of, "contributorsUris");
            collaborativePromptsModel.A02 = immutableListM410of;
            collaborativePromptsModel.A00 = iA1y;
            collaborativePromptsModel.A04 = strA04;
            C2N6.A07(strA0z, "prompt");
            collaborativePromptsModel.A05 = strA0z;
            C2N6.A07(strA043, "promptId");
            collaborativePromptsModel.A06 = strA043;
            collaborativePromptsModel.A01 = iA1y2;
            if (collaborativePromptsModel.A05 == null) {
                throw AnonymousClass001.A0O();
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return collaborativePromptsModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CollaborativePromptsModel collaborativePromptsModel = (CollaborativePromptsModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "attribution_text", collaborativePromptsModel.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "contributors_uris", collaborativePromptsModel.A02);
            int i = collaborativePromptsModel.A00;
            c4mk.A16("group_id");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "media_picker_title", collaborativePromptsModel.A04);
            AbstractC39481nm.A0E(c4mk, "prompt", collaborativePromptsModel.A05);
            AbstractC39481nm.A0E(c4mk, "prompt_id", collaborativePromptsModel.A06);
            ECK.A1W(c4mk, "total_contributors", collaborativePromptsModel.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CollaborativePromptsModel) {
                CollaborativePromptsModel collaborativePromptsModel = (CollaborativePromptsModel) obj;
                if (!C24750yX.areEqual(this.A03, collaborativePromptsModel.A03) || !C24750yX.areEqual(this.A02, collaborativePromptsModel.A02) || this.A00 != collaborativePromptsModel.A00 || !C24750yX.areEqual(this.A04, collaborativePromptsModel.A04) || !C24750yX.areEqual(this.A05, collaborativePromptsModel.A05) || !C24750yX.areEqual(this.A06, collaborativePromptsModel.A06) || this.A01 != collaborativePromptsModel.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, (C2N6.A04(this.A02, C2N6.A03(this.A03)) * 31) + this.A00))) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeInt(this.A00);
        ECK.A1N(parcel, this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A01);
    }
}
