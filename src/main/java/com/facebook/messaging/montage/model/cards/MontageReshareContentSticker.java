package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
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
import p000X.ECI;
import p000X.ECJ;
import p000X.ECK;
import p000X.EIV;
import p000X.EnumC39391nP;
import p000X.FKS;
import p000X.GL9;
import p000X.SXW;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MontageReshareContentSticker implements Parcelable {
    public static volatile SXW A0A;
    public static volatile FKS A0B;
    public static final Parcelable.Creator CREATOR = EIV.A00(7);
    public final MontageStickerOverlayBounds A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final SXW A07;
    public final FKS A08;
    public final Set A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x00c2, TryCatch #0 {Exception -> 0x00c2, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0039, B:16:0x0041, B:17:0x0048, B:19:0x0050, B:20:0x0057, B:22:0x005f, B:23:0x0066, B:25:0x006e, B:26:0x0075, B:28:0x007d, B:29:0x0084, B:31:0x008c, B:32:0x0093, B:34:0x009b, B:35:0x00a8, B:37:0x00b0, B:8:0x001b), top: B:43:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            GL9 gl9 = new GL9();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2034615233:
                                if (!strA1q.equals("story_card_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    gl9.A01((SXW) AbstractC39481nm.A03(abstractC78133k5, c4mv, SXW.class));
                                    break;
                                }
                            case -1650554971:
                                if (strA1q.equals("actor_id")) {
                                    gl9.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1340245355:
                                if (strA1q.equals("actor_name")) {
                                    gl9.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -497512794:
                                if (strA1q.equals("actor_type_name")) {
                                    gl9.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -388807511:
                                if (strA1q.equals("content_url")) {
                                    gl9.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    gl9.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 264552097:
                                if (strA1q.equals("content_id")) {
                                    gl9.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 831846208:
                                if (strA1q.equals(TraceFieldType.ContentType)) {
                                    gl9.A02((FKS) AbstractC39481nm.A03(abstractC78133k5, c4mv, FKS.class));
                                    break;
                                }
                                break;
                            case 1900313591:
                                if (strA1q.equals("sticker_bounds")) {
                                    gl9.A02 = (MontageStickerOverlayBounds) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStickerOverlayBounds.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageReshareContentSticker.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageReshareContentSticker(gl9);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageReshareContentSticker montageReshareContentSticker = (MontageReshareContentSticker) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "actor_id", montageReshareContentSticker.A01);
            AbstractC39481nm.A0E(c4mk, "actor_name", montageReshareContentSticker.A02);
            AbstractC39481nm.A0E(c4mk, "actor_type_name", montageReshareContentSticker.A03);
            AbstractC39481nm.A0E(c4mk, "content_id", montageReshareContentSticker.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageReshareContentSticker.A01(), TraceFieldType.ContentType);
            AbstractC39481nm.A0E(c4mk, "content_url", montageReshareContentSticker.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageReshareContentSticker.A00, "sticker_bounds");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageReshareContentSticker.A00(), "story_card_type");
            AbstractC39481nm.A0E(c4mk, "title", montageReshareContentSticker.A06);
            c4mk.A0j();
        }
    }

    public MontageReshareContentSticker(Parcel parcel) {
        if (ECI.A03(parcel, this) == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A04 = null;
        } else {
            this.A04 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            this.A08 = FKS.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel);
        }
        this.A07 = parcel.readInt() != 0 ? SXW.values()[parcel.readInt()] : null;
        this.A06 = C18P.A0j(parcel);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        int iA02 = 0;
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A09 = Collections.unmodifiableSet(hashSetA0x);
    }

    @NeverInline
    public SXW A00() {
        if (this.A09.contains("storyCardType")) {
            return this.A07;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = SXW.A02;
                }
            }
        }
        return A0A;
    }

    @NeverInline
    public FKS A01() {
        if (this.A09.contains("contentType")) {
            return this.A08;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = FKS.A02;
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
            if (obj instanceof MontageReshareContentSticker) {
                MontageReshareContentSticker montageReshareContentSticker = (MontageReshareContentSticker) obj;
                if (!C24750yX.areEqual(this.A01, montageReshareContentSticker.A01) || !C24750yX.areEqual(this.A02, montageReshareContentSticker.A02) || !C24750yX.areEqual(this.A03, montageReshareContentSticker.A03) || !C24750yX.areEqual(this.A04, montageReshareContentSticker.A04) || A01() != montageReshareContentSticker.A01() || !C24750yX.areEqual(this.A05, montageReshareContentSticker.A05) || !C24750yX.areEqual(this.A00, montageReshareContentSticker.A00) || A00() != montageReshareContentSticker.A00() || !C24750yX.areEqual(this.A06, montageReshareContentSticker.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, (C2N6.A04(this.A00, C2N6.A04(this.A05, (C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))) * 31) + AbstractC165647oU.A08(A01()))) * 31) + ECJ.A01(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A0x(parcel, this.A08);
        C18P.A10(parcel, this.A05);
        ECK.A1M(parcel, this.A00, i);
        C18P.A0x(parcel, this.A07);
        C18P.A10(parcel, this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    public MontageReshareContentSticker(GL9 gl9) {
        this.A01 = gl9.A03;
        this.A02 = gl9.A04;
        this.A03 = gl9.A05;
        this.A04 = gl9.A06;
        this.A08 = gl9.A01;
        this.A05 = gl9.A07;
        this.A00 = gl9.A02;
        this.A07 = gl9.A00;
        this.A06 = gl9.A08;
        this.A09 = Collections.unmodifiableSet(gl9.A09);
    }
}
