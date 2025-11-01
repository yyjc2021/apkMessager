package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes5.dex */
public final class MontageResharedFbShortsSticker implements Parcelable {
    public static volatile MontageStickerOverlayBounds A03;
    public static final Parcelable.Creator CREATOR = new C186178pZ(44);
    public final String A00;
    public final MontageStickerOverlayBounds A01;
    public final Set A02;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[Catch: Exception -> 0x0066, TRY_LEAVE, TryCatch #0 {Exception -> 0x0066, blocks: (B:3:0x0007, B:5:0x000f, B:9:0x0021, B:11:0x0029, B:13:0x002f, B:26:0x0061, B:27:0x0065, B:22:0x0054, B:14:0x0033, B:16:0x003b, B:18:0x0047, B:25:0x005e, B:19:0x004b), top: B:31:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MontageStickerOverlayBounds montageStickerOverlayBounds = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -832833298) {
                            if (iA03 == 116079 && strA1q.equals("url")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                if (strA04 == null) {
                                    C2N6.A07(strA04, "url");
                                    throw C0RU.createAndThrow();
                                }
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("montage_sticker_overlay_bounds")) {
                            montageStickerOverlayBounds = (MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class);
                            if (montageStickerOverlayBounds == null) {
                                C2N6.A07(montageStickerOverlayBounds, "montageStickerOverlayBounds");
                                throw C0RU.createAndThrow();
                            }
                            hashSetA0x = AbstractC22362AkN.A13("montageStickerOverlayBounds", hashSetA0x);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageResharedFbShortsSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageResharedFbShortsSticker(montageStickerOverlayBounds, strA04, hashSetA0x);
        }
    }

    /* loaded from: classes7.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageResharedFbShortsSticker montageResharedFbShortsSticker = (MontageResharedFbShortsSticker) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageResharedFbShortsSticker.A00(), "montage_sticker_overlay_bounds");
            AbstractC39481nm.A0E(c4mk, "url", montageResharedFbShortsSticker.A00);
            c4mk.A0j();
        }
    }

    public MontageResharedFbShortsSticker(Parcel parcel) {
        getClass().getClassLoader();
        this.A01 = parcel.readInt() == 0 ? null : (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel);
        this.A00 = parcel.readString();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            hashSetA0x.add(parcel.readString());
        }
        this.A02 = Collections.unmodifiableSet(hashSetA0x);
    }

    public MontageResharedFbShortsSticker(MontageStickerOverlayBounds montageStickerOverlayBounds, String str, Set set) {
        this.A01 = montageStickerOverlayBounds;
        if (str == null) {
            C2N6.A07(str, "url");
            throw C0RU.createAndThrow();
        }
        this.A00 = str;
        this.A02 = Collections.unmodifiableSet(set);
    }

    @NeverInline
    public MontageStickerOverlayBounds A00() {
        if (this.A02.contains("montageStickerOverlayBounds")) {
            return this.A01;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = new MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder().A00();
                }
            }
        }
        return A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageResharedFbShortsSticker) {
                MontageResharedFbShortsSticker montageResharedFbShortsSticker = (MontageResharedFbShortsSticker) obj;
                if (!C24750yX.areEqual(A00(), montageResharedFbShortsSticker.A00()) || !C24750yX.areEqual(this.A00, montageResharedFbShortsSticker.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        MontageStickerOverlayBounds montageStickerOverlayBounds = this.A01;
        if (montageStickerOverlayBounds == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageStickerOverlayBounds.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            parcel.writeString(AnonymousClass001.A0h(itA0v));
        }
    }
}
