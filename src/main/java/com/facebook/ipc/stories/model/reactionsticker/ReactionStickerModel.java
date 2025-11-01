package com.facebook.ipc.stories.model.reactionsticker;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class ReactionStickerModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(2);
    public int A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x003b, B:16:0x0043, B:17:0x004f, B:19:0x0057, B:20:0x005f, B:22:0x0067, B:23:0x0071, B:25:0x0079, B:26:0x007e, B:28:0x008a, B:8:0x0020), top: B:34:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1712611956:
                                if (!strA1q.equals(ECE.A00(34))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, ECE.A00(19));
                                    break;
                                }
                            case -653132753:
                                if (strA1q.equals("total_reactions")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -109978597:
                                if (strA1q.equals("static_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "staticUri");
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "id");
                                    break;
                                }
                                break;
                            case 340531358:
                                if (strA1q.equals("animation_assets")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, KeyFrameInfo.class);
                                    C2N6.A07(immutableListM410of, "animationAssets");
                                    break;
                                }
                                break;
                            case 1360037569:
                                if (strA1q.equals("sticker_accessibility_label")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "stickerAccessibilityLabel");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ReactionStickerModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ReactionStickerModel(immutableListM410of, strA04, strA042, strA043, strA044, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ReactionStickerModel reactionStickerModel = (ReactionStickerModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "animation_assets", reactionStickerModel.A01);
            AbstractC39481nm.A0E(c4mk, "id", reactionStickerModel.A02);
            AbstractC39481nm.A0E(c4mk, "static_uri", reactionStickerModel.A03);
            AbstractC39481nm.A0E(c4mk, "sticker_accessibility_label", reactionStickerModel.A04);
            AbstractC39481nm.A0E(c4mk, ECE.A00(34), reactionStickerModel.A05);
            int i = reactionStickerModel.A00;
            c4mk.A16("total_reactions");
            c4mk.A0q(i);
            c4mk.A0j();
        }
    }

    public ReactionStickerModel(ImmutableList immutableList, String str, String str2, String str3, String str4, int i) {
        C2N6.A07(immutableList, "animationAssets");
        this.A01 = immutableList;
        C2N6.A07(str, "id");
        this.A02 = str;
        C2N6.A07(str2, "staticUri");
        this.A03 = str2;
        C2N6.A07(str3, "stickerAccessibilityLabel");
        this.A04 = str3;
        C2N6.A07(str4, ECE.A00(19));
        this.A05 = str4;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReactionStickerModel) {
                ReactionStickerModel reactionStickerModel = (ReactionStickerModel) obj;
                if (!C24750yX.areEqual(this.A01, reactionStickerModel.A01) || !C24750yX.areEqual(this.A02, reactionStickerModel.A02) || !C24750yX.areEqual(this.A03, reactionStickerModel.A03) || !C24750yX.areEqual(this.A04, reactionStickerModel.A04) || !C24750yX.areEqual(this.A05, reactionStickerModel.A05) || this.A00 != reactionStickerModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))))) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((KeyFrameInfo) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A00);
    }
}
