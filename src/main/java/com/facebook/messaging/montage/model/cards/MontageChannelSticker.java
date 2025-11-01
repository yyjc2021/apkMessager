package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EDQ;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MontageChannelSticker implements Parcelable {
    public static volatile MontageStickerOverlayBounds A07;
    public static final Parcelable.Creator CREATOR = EDQ.A00(97);
    public MontageStickerOverlayBounds A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x0036, B:16:0x003e, B:17:0x0047, B:19:0x004f, B:20:0x0061, B:22:0x0069, B:23:0x006e, B:25:0x0076, B:26:0x007b, B:28:0x0083, B:8:0x0020), top: B:34:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MontageStickerOverlayBounds montageStickerOverlayBounds = null;
            String strA04 = null;
            String strA042 = null;
            Integer num = null;
            String strA043 = null;
            String strA044 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1562235024:
                                if (!strA1q.equals("thread_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1132110017:
                                if (strA1q.equals("thread_member_count")) {
                                    num = (Integer) AbstractC39481nm.A03(abstractC78133k5, c4mv, Integer.class);
                                    break;
                                }
                                break;
                            case -832833298:
                                if (strA1q.equals("montage_sticker_overlay_bounds")) {
                                    montageStickerOverlayBounds = (MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class);
                                    C2N6.A07(montageStickerOverlayBounds, "montageStickerOverlayBounds");
                                    hashSetA0x = AbstractC22362AkN.A13("montageStickerOverlayBounds", hashSetA0x);
                                    break;
                                }
                                break;
                            case -235130553:
                                if (strA1q.equals("thread_description")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 217141241:
                                if (strA1q.equals("thread_picture_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1930845088:
                                if (strA1q.equals("thread_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageChannelSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageChannelSticker(montageStickerOverlayBounds, num, strA04, strA042, strA043, strA044, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageChannelSticker montageChannelSticker = (MontageChannelSticker) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageChannelSticker.A00(), "montage_sticker_overlay_bounds");
            AbstractC39481nm.A0E(c4mk, "thread_description", montageChannelSticker.A02);
            AbstractC39481nm.A0E(c4mk, "thread_id", montageChannelSticker.A03);
            AbstractC39481nm.A0C(c4mk, montageChannelSticker.A01, "thread_member_count");
            AbstractC39481nm.A0E(c4mk, "thread_name", montageChannelSticker.A04);
            AbstractC39481nm.A0E(c4mk, "thread_picture_url", montageChannelSticker.A05);
            c4mk.A0j();
        }
    }

    public MontageChannelSticker(MontageStickerOverlayBounds montageStickerOverlayBounds, Integer num, String str, String str2, String str3, String str4, Set set) {
        this.A00 = montageStickerOverlayBounds;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = num;
        this.A04 = str3;
        this.A05 = str4;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public MontageStickerOverlayBounds A00() {
        if (this.A06.contains("montageStickerOverlayBounds")) {
            return this.A00;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = ECK.A0Z();
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageChannelSticker) {
                MontageChannelSticker montageChannelSticker = (MontageChannelSticker) obj;
                if (!C24750yX.areEqual(A00(), montageChannelSticker.A00()) || !C24750yX.areEqual(this.A02, montageChannelSticker.A02) || !C24750yX.areEqual(this.A03, montageChannelSticker.A03) || !C24750yX.areEqual(this.A01, montageChannelSticker.A01) || !C24750yX.areEqual(this.A04, montageChannelSticker.A04) || !C24750yX.areEqual(this.A05, montageChannelSticker.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(A00()))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1M(parcel, this.A00, i);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A0y(parcel, this.A01);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
