package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.stories.model.reactionsticker.ReactionStickerModel;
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
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.QKI;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationStickerInventory implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(82);
    public SubscribeStickerModel A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableList A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0036, B:16:0x003e, B:17:0x004c, B:19:0x0054, B:20:0x005f, B:22:0x0067, B:23:0x0075, B:25:0x007e, B:26:0x008d, B:28:0x0096, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QKI qki = new QKI();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1959446301:
                                if (!strA0q.equals("weekday_fun_sticker_models")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationWeekdayStickerModel.class);
                                    qki.A04 = immutableListA01;
                                    C2N6.A07(immutableListA01, "weekdayFunStickerModels");
                                    break;
                                }
                            case -1387480669:
                                if (strA0q.equals("weekday_sticker_models")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationWeekdayStickerModel.class);
                                    qki.A05 = immutableListA012;
                                    C2N6.A07(immutableListA012, "weekdayStickerModels");
                                    break;
                                }
                                break;
                            case -885512803:
                                if (strA0q.equals("static_sticker_models")) {
                                    ImmutableList immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationStaticStickerModel.class);
                                    qki.A03 = immutableListA013;
                                    C2N6.A07(immutableListA013, "staticStickerModels");
                                    break;
                                }
                                break;
                            case -860198030:
                                if (strA0q.equals("subscribe_sticker_model")) {
                                    qki.A00 = (SubscribeStickerModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, SubscribeStickerModel.class);
                                    break;
                                }
                                break;
                            case 170970242:
                                if (strA0q.equals("reaction_sticker_models")) {
                                    ImmutableList immutableListA014 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ReactionStickerModel.class);
                                    qki.A02 = immutableListA014;
                                    C2N6.A07(immutableListA014, "reactionStickerModels");
                                    break;
                                }
                                break;
                            case 1576248878:
                                if (strA0q.equals("live_bloks_stickers_models")) {
                                    qki.A01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, LiveBloksStickersModel.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationStickerInventory.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationStickerInventory(qki);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationStickerInventory inspirationStickerInventory = (InspirationStickerInventory) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "live_bloks_stickers_models", inspirationStickerInventory.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "reaction_sticker_models", inspirationStickerInventory.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "static_sticker_models", inspirationStickerInventory.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerInventory.A00, "subscribe_sticker_model");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "weekday_fun_sticker_models", inspirationStickerInventory.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "weekday_sticker_models", inspirationStickerInventory.A05);
            c4mk.A0j();
        }
    }

    public InspirationStickerInventory(QKI qki) {
        this.A01 = qki.A01;
        ImmutableList immutableList = qki.A02;
        C2N6.A07(immutableList, "reactionStickerModels");
        this.A02 = immutableList;
        ImmutableList immutableList2 = qki.A03;
        C2N6.A07(immutableList2, "staticStickerModels");
        this.A03 = immutableList2;
        this.A00 = qki.A00;
        ImmutableList immutableList3 = qki.A04;
        C2N6.A07(immutableList3, "weekdayFunStickerModels");
        this.A04 = immutableList3;
        ImmutableList immutableList4 = qki.A05;
        C2N6.A07(immutableList4, "weekdayStickerModels");
        this.A05 = immutableList4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationStickerInventory) {
                InspirationStickerInventory inspirationStickerInventory = (InspirationStickerInventory) obj;
                if (!C24750yX.areEqual(this.A01, inspirationStickerInventory.A01) || !C24750yX.areEqual(this.A02, inspirationStickerInventory.A02) || !C24750yX.areEqual(this.A03, inspirationStickerInventory.A03) || !C24750yX.areEqual(this.A00, inspirationStickerInventory.A00) || !C24750yX.areEqual(this.A04, inspirationStickerInventory.A04) || !C24750yX.areEqual(this.A05, inspirationStickerInventory.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((LiveBloksStickersModel) c4ggA16.next(), i);
            }
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            ((ReactionStickerModel) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationStaticStickerModel) c4ggA0a2.next(), i);
        }
        C18P.A0w(parcel, this.A00, i);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A04);
        while (c4ggA0a3.hasNext()) {
            parcel.writeParcelable((InspirationWeekdayStickerModel) c4ggA0a3.next(), i);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A05);
        while (c4ggA0a4.hasNext()) {
            parcel.writeParcelable((InspirationWeekdayStickerModel) c4ggA0a4.next(), i);
        }
    }
}
