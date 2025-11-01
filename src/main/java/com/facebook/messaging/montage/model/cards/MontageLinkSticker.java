package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EIV;
import p000X.EnumC39391nP;
import p000X.GB1;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MontageLinkSticker implements Parcelable {
    public static volatile MontageStickerOverlayBounds A06;
    public static final Parcelable.Creator CREATOR = EIV.A00(4);
    public MontageStickerOverlayBounds A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0038, B:16:0x0040, B:20:0x0055, B:17:0x0047, B:19:0x004f, B:21:0x0059, B:23:0x0061, B:24:0x0068, B:26:0x0070, B:8:0x001b), top: B:32:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04;
            GB1 gb1 = new GB1();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -832833298:
                                if (!strA1q.equals("montage_sticker_overlay_bounds")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    gb1.A00((MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class));
                                    break;
                                }
                            case 116079:
                                str = "url";
                                if (strA1q.equals("url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    gb1.A04 = strA04;
                                    C2N6.A07(strA04, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 109780401:
                                str = "style";
                                if (strA1q.equals("style")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    gb1.A03 = strA04;
                                    C2N6.A07(strA04, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1108410966:
                                if (strA1q.equals("integrity_context_title")) {
                                    gb1.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1806572395:
                                if (strA1q.equals("integrity_context_identifier")) {
                                    gb1.A01 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageLinkSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageLinkSticker(gb1);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageLinkSticker montageLinkSticker = (MontageLinkSticker) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "integrity_context_identifier", montageLinkSticker.A01);
            AbstractC39481nm.A0E(c4mk, "integrity_context_title", montageLinkSticker.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageLinkSticker.A00(), "montage_sticker_overlay_bounds");
            AbstractC39481nm.A0E(c4mk, "style", montageLinkSticker.A03);
            AbstractC39481nm.A0E(c4mk, "url", montageLinkSticker.A04);
            c4mk.A0j();
        }
    }

    public MontageLinkSticker(GB1 gb1) {
        this.A01 = gb1.A01;
        this.A02 = gb1.A02;
        this.A00 = gb1.A00;
        String str = gb1.A03;
        C2N6.A07(str, "style");
        this.A03 = str;
        String str2 = gb1.A04;
        C2N6.A07(str2, "url");
        this.A04 = str2;
        this.A05 = Collections.unmodifiableSet(gb1.A05);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MontageLinkSticker(MontageStickerOverlayBounds montageStickerOverlayBounds, String str, String str2, String str3, Set set) {
        this.A01 = str;
        this.A02 = null;
        this.A00 = montageStickerOverlayBounds;
        C2N6.A07(str2, "style");
        this.A03 = str2;
        C2N6.A07(str3, "url");
        this.A04 = str3;
        this.A05 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public MontageStickerOverlayBounds A00() {
        if (this.A05.contains("montageStickerOverlayBounds")) {
            return this.A00;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = ECK.A0Z();
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageLinkSticker) {
                MontageLinkSticker montageLinkSticker = (MontageLinkSticker) obj;
                if (!C24750yX.areEqual(this.A01, montageLinkSticker.A01) || !C24750yX.areEqual(this.A02, montageLinkSticker.A02) || !C24750yX.areEqual(A00(), montageLinkSticker.A00()) || !C24750yX.areEqual(this.A03, montageLinkSticker.A03) || !C24750yX.areEqual(this.A04, montageLinkSticker.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(A00(), C2N6.A04(this.A02, C2N6.A03(this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        ECK.A1M(parcel, this.A00, i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
