package com.facebook.p116ui.media.attachments.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44814L6t;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class AnimatedImageTranscodingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(58);
    public float A00;
    public float A01;
    public float A02;
    public ImmutableList A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x001c A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:38:0x0009, B:40:0x0011, B:41:0x0019, B:42:0x001c, B:46:0x0028, B:48:0x0030, B:49:0x003c, B:51:0x0044, B:52:0x004e, B:54:0x0056, B:55:0x005b, B:57:0x0063, B:58:0x0068, B:60:0x0070, B:43:0x001f), top: B:66:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            String strA04 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1696348497:
                                if (!strA1q.equals("rotation_center_x")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1696348496:
                                if (strA1q.equals("rotation_center_y")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -661613907:
                                if (strA1q.equals("rotation_degree")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 960965868:
                                if (strA1q.equals("animated_image_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "animatedImageUri");
                                    break;
                                }
                                break;
                            case 1065705728:
                                if (strA1q.equals("position_data")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Float.class);
                                    C2N6.A07(immutableListM410of, "positionData");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AnimatedImageTranscodingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AnimatedImageTranscodingData(immutableListM410of, strA04, fA1e, fA1e2, fA1e3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AnimatedImageTranscodingData animatedImageTranscodingData = (AnimatedImageTranscodingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "animated_image_uri", animatedImageTranscodingData.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "position_data", animatedImageTranscodingData.A03);
            float f = animatedImageTranscodingData.A00;
            c4mk.A16("rotation_center_x");
            c4mk.A0p(f);
            float f2 = animatedImageTranscodingData.A01;
            c4mk.A16("rotation_center_y");
            c4mk.A0p(f2);
            AbstractC44814L6t.A1M(c4mk, "rotation_degree", animatedImageTranscodingData.A02);
        }
    }

    public AnimatedImageTranscodingData(ImmutableList immutableList, String str, float f, float f2, float f3) {
        C2N6.A07(str, "animatedImageUri");
        this.A04 = str;
        C2N6.A07(immutableList, "positionData");
        this.A03 = immutableList;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        if (immutableList.size() != 8) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnimatedImageTranscodingData) {
                AnimatedImageTranscodingData animatedImageTranscodingData = (AnimatedImageTranscodingData) obj;
                if (!C24750yX.areEqual(this.A04, animatedImageTranscodingData.A04) || !C24750yX.areEqual(this.A03, animatedImageTranscodingData.A03) || this.A00 != animatedImageTranscodingData.A00 || this.A01 != animatedImageTranscodingData.A01 || this.A02 != animatedImageTranscodingData.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A04(this.A03, C2N6.A03(this.A04)), this.A00), this.A01), this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            AbstractC36440HSv.A0u(parcel, c4ggA0a);
        }
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
    }
}
