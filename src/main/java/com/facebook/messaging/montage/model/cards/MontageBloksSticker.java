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
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C34165GAg;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes4.dex */
public final class MontageBloksSticker implements Parcelable {
    public static volatile MontageStickerOverlayBounds A04;
    public static final Parcelable.Creator CREATOR = new C186178pZ(41);
    public final String A00;
    public final String A01;
    public final MontageStickerOverlayBounds A02;
    public final Set A03;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x0048, B:20:0x0050, B:24:0x005f, B:12:0x0025, B:14:0x002d, B:15:0x0034, B:17:0x003c, B:21:0x0056), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C34165GAg c34165GAg = new C34165GAg();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -832833298) {
                            if (iA03 != 794783964) {
                                if (iA03 == 1886405885 && strA1q.equals("bloks_sticker_style")) {
                                    c34165GAg.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("bloks_payload")) {
                                c34165GAg.A01 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA1q.equals("montage_sticker_overlay_bounds")) {
                            c34165GAg.A00((MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class));
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageBloksSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageBloksSticker(c34165GAg);
        }
    }

    /* loaded from: classes7.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageBloksSticker montageBloksSticker = (MontageBloksSticker) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "bloks_payload", montageBloksSticker.A00);
            AbstractC39481nm.A0E(c4mk, "bloks_sticker_style", montageBloksSticker.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageBloksSticker.A00(), "montage_sticker_overlay_bounds");
            c4mk.A0j();
        }
    }

    public MontageBloksSticker(Parcel parcel) {
        getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        this.A02 = parcel.readInt() != 0 ? (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel) : null;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        int iA02 = 0;
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A03 = Collections.unmodifiableSet(hashSetA0x);
    }

    public MontageBloksSticker(MontageStickerOverlayBounds montageStickerOverlayBounds, String str, String str2, Set set) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = montageStickerOverlayBounds;
        this.A03 = Collections.unmodifiableSet(set);
    }

    @NeverInline
    public MontageStickerOverlayBounds A00() {
        if (this.A03.contains("montageStickerOverlayBounds")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = new MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder().A00();
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageBloksSticker) {
                MontageBloksSticker montageBloksSticker = (MontageBloksSticker) obj;
                if (!C24750yX.areEqual(this.A00, montageBloksSticker.A00) || !C24750yX.areEqual(this.A01, montageBloksSticker.A01) || !C24750yX.areEqual(A00(), montageBloksSticker.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        MontageStickerOverlayBounds montageStickerOverlayBounds = this.A02;
        if (montageStickerOverlayBounds == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageStickerOverlayBounds.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    public MontageBloksSticker(C34165GAg c34165GAg) {
        this.A00 = c34165GAg.A01;
        this.A01 = c34165GAg.A02;
        this.A02 = c34165GAg.A00;
        this.A03 = Collections.unmodifiableSet(c34165GAg.A03);
    }
}
