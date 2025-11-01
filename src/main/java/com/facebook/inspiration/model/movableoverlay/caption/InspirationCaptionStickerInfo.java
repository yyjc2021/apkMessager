package com.facebook.inspiration.model.movableoverlay.caption;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53503QKo;
import p000X.C54145QqH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.InterfaceC56041Rup;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationCaptionStickerInfo implements Parcelable, InterfaceC56041Rup {
    public static volatile InspirationOverlayPosition A0A;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(90);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public InspirationOverlayPosition A06;
    public ImmutableList A07;
    public Set A08;
    public boolean A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0018 A[Catch: Exception -> 0x00d5, TryCatch #0 {Exception -> 0x00d5, blocks: (B:52:0x0005, B:54:0x000d, B:55:0x0015, B:56:0x0018, B:60:0x0025, B:62:0x002d, B:63:0x003b, B:65:0x0043, B:66:0x004a, B:68:0x0053, B:69:0x005a, B:71:0x0062, B:72:0x0069, B:74:0x006f, B:76:0x0082, B:77:0x008e, B:79:0x0096, B:80:0x009e, B:82:0x00a6, B:83:0x00ae, B:85:0x00b6, B:86:0x00be, B:88:0x00c7, B:57:0x001b), top: B:94:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53503QKo c53503QKo = new C53503QKo();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2115337775:
                                if (!strA0q.equals("text_color")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53503QKo.A05 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1632817201:
                                if (strA0q.equals("font_scale_in_percentage")) {
                                    c53503QKo.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1164004183:
                                if (strA0q.equals("is_in_loading_state")) {
                                    c53503QKo.A09 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -621560187:
                                if (strA0q.equals("clip_end_time_ms")) {
                                    c53503QKo.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA0q)) {
                                    InspirationOverlayPosition inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    c53503QKo.A06 = inspirationOverlayPositionA0M;
                                    C2N6.A07(inspirationOverlayPositionA0M, "overlayPosition");
                                    if (!c53503QKo.A08.contains("overlayPosition")) {
                                        HashSet hashSetA0y = C18N.A0y(c53503QKo.A08);
                                        c53503QKo.A08 = hashSetA0y;
                                        hashSetA0y.add("overlayPosition");
                                        break;
                                    }
                                }
                                break;
                            case -198417716:
                                if (strA0q.equals("clip_start_time_ms")) {
                                    c53503QKo.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -76203982:
                                if (strA0q.equals("text_background_style")) {
                                    c53503QKo.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1462626351:
                                if (strA0q.equals("sticker_style")) {
                                    c53503QKo.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1508227472:
                                if (strA0q.equals("detailed_transcriptions")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, AudioTranscriptionTokenParam.class);
                                    c53503QKo.A07 = immutableListA01;
                                    C2N6.A07(immutableListA01, "detailedTranscriptions");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationCaptionStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationCaptionStickerInfo(c53503QKo);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationCaptionStickerInfo inspirationCaptionStickerInfo = (InspirationCaptionStickerInfo) obj;
            c4mk.A0m();
            int i = inspirationCaptionStickerInfo.A01;
            c4mk.A16("clip_end_time_ms");
            c4mk.A0q(i);
            int i2 = inspirationCaptionStickerInfo.A02;
            c4mk.A16("clip_start_time_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "detailed_transcriptions", inspirationCaptionStickerInfo.A07);
            float f = inspirationCaptionStickerInfo.A00;
            c4mk.A16("font_scale_in_percentage");
            c4mk.A0p(f);
            boolean z = inspirationCaptionStickerInfo.A09;
            c4mk.A16("is_in_loading_state");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationCaptionStickerInfo.A00(), "overlay_position");
            int i3 = inspirationCaptionStickerInfo.A03;
            c4mk.A16("sticker_style");
            c4mk.A0q(i3);
            int i4 = inspirationCaptionStickerInfo.A04;
            c4mk.A16("text_background_style");
            c4mk.A0q(i4);
            ECK.A1W(c4mk, "text_color", inspirationCaptionStickerInfo.A05);
        }
    }

    public InspirationCaptionStickerInfo(C53503QKo c53503QKo) {
        this.A01 = c53503QKo.A01;
        this.A02 = c53503QKo.A02;
        ImmutableList immutableList = c53503QKo.A07;
        C2N6.A07(immutableList, "detailedTranscriptions");
        this.A07 = immutableList;
        this.A00 = c53503QKo.A00;
        this.A09 = c53503QKo.A09;
        this.A06 = c53503QKo.A06;
        this.A03 = c53503QKo.A03;
        this.A04 = c53503QKo.A04;
        this.A05 = c53503QKo.A05;
        this.A08 = Collections.unmodifiableSet(c53503QKo.A08);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A08)) {
            return this.A06;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationCaptionStickerInfo) {
                InspirationCaptionStickerInfo inspirationCaptionStickerInfo = (InspirationCaptionStickerInfo) obj;
                if (this.A01 != inspirationCaptionStickerInfo.A01 || this.A02 != inspirationCaptionStickerInfo.A02 || !C24750yX.areEqual(this.A07, inspirationCaptionStickerInfo.A07) || this.A00 != inspirationCaptionStickerInfo.A00 || this.A09 != inspirationCaptionStickerInfo.A09 || !C24750yX.areEqual(A00(), inspirationCaptionStickerInfo.A00()) || this.A03 != inspirationCaptionStickerInfo.A03 || this.A04 != inspirationCaptionStickerInfo.A04 || this.A05 != inspirationCaptionStickerInfo.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C2N6.A04(A00(), C2N6.A02(AbstractC36440HSv.A05(C2N6.A04(this.A07, ((this.A01 + 31) * 31) + this.A02), this.A00), this.A09)) * 31) + this.A03) * 31) + this.A04) * 31) + this.A05;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A07);
        while (c4ggA0a.hasNext()) {
            ((AudioTranscriptionTokenParam) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A09 ? 1 : 0);
        AbstractC44815L6u.A0z(parcel, this.A06, i);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A05);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
