package com.facebook.inspiration.genai.aibackdrop.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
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
import p000X.C54144QqG;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.QlH;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AIBackdropImage implements Parcelable {
    public static volatile MediaData A0A;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(48);
    public InspirationStickerParams A00;
    public MediaData A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021 A[Catch: Exception -> 0x00bd, TryCatch #0 {Exception -> 0x00bd, blocks: (B:3:0x000e, B:5:0x0016, B:6:0x001e, B:7:0x0021, B:11:0x002e, B:13:0x0036, B:14:0x0040, B:16:0x0048, B:17:0x0051, B:19:0x0059, B:20:0x005e, B:22:0x0066, B:23:0x006b, B:25:0x0073, B:26:0x0078, B:28:0x0080, B:29:0x0085, B:31:0x008d, B:32:0x0092, B:34:0x009e, B:35:0x00a3, B:37:0x00ab, B:8:0x0024), top: B:43:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            String strA04 = null;
            MediaData mediaDataA0U = null;
            InspirationStickerParams inspirationStickerParams = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            String strA042 = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1940289573:
                                if (!strA0q.equals("network_uri")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "networkUri");
                                    break;
                                }
                            case -1890252483:
                                if (strA0q.equals("sticker")) {
                                    inspirationStickerParams = (InspirationStickerParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStickerParams.class);
                                    break;
                                }
                                break;
                            case -1204869480:
                                if (strA0q.equals("local_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -979805852:
                                if (strA0q.equals("prompt")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "prompt");
                                    break;
                                }
                                break;
                            case -800380333:
                                if (strA0q.equals("is_default_segments")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -347177867:
                                if (strA0q.equals("is_suggested_prompt")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "id");
                                    break;
                                }
                                break;
                            case 1921327075:
                                if (strA0q.equals(AbstractC44809L6o.A00(129))) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1939375909:
                                if (strA0q.equals("media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(mediaDataA0U, "mediaData", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AIBackdropImage.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AIBackdropImage(inspirationStickerParams, mediaDataA0U, strA0z, strA04, strA042, strA0z2, hashSetA0x, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AIBackdropImage aIBackdropImage = (AIBackdropImage) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", aIBackdropImage.A02);
            boolean z = aIBackdropImage.A07;
            c4mk.A16("is_default_segments");
            c4mk.A1D(z);
            String strA00 = AbstractC44809L6o.A00(129);
            boolean z2 = aIBackdropImage.A08;
            c4mk.A16(strA00);
            c4mk.A1D(z2);
            boolean z3 = aIBackdropImage.A09;
            c4mk.A16("is_suggested_prompt");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, "local_uri", aIBackdropImage.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, aIBackdropImage.A00(), "media_data");
            AbstractC39481nm.A0E(c4mk, "network_uri", aIBackdropImage.A04);
            AbstractC39481nm.A0E(c4mk, "prompt", aIBackdropImage.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, aIBackdropImage.A00, "sticker");
            c4mk.A0j();
        }
    }

    public AIBackdropImage(InspirationStickerParams inspirationStickerParams, MediaData mediaData, String str, String str2, String str3, String str4, Set set, boolean z, boolean z2, boolean z3) {
        ECF.A1W(str);
        this.A02 = str;
        this.A07 = z;
        this.A08 = z2;
        this.A09 = z3;
        this.A03 = str2;
        this.A01 = mediaData;
        C2N6.A07(str3, "networkUri");
        this.A04 = str3;
        C2N6.A07(str4, "prompt");
        this.A05 = str4;
        this.A00 = inspirationStickerParams;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MediaData A00() {
        if (this.A06.contains("mediaData")) {
            return this.A01;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = QlH.A00();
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
            if (obj instanceof AIBackdropImage) {
                AIBackdropImage aIBackdropImage = (AIBackdropImage) obj;
                if (!C24750yX.areEqual(this.A02, aIBackdropImage.A02) || this.A07 != aIBackdropImage.A07 || this.A08 != aIBackdropImage.A08 || this.A09 != aIBackdropImage.A09 || !C24750yX.areEqual(this.A03, aIBackdropImage.A03) || !C24750yX.areEqual(A00(), aIBackdropImage.A00()) || !C24750yX.areEqual(this.A04, aIBackdropImage.A04) || !C24750yX.areEqual(this.A05, aIBackdropImage.A05) || !C24750yX.areEqual(this.A00, aIBackdropImage.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(A00(), C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A02), this.A07), this.A08), this.A09))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        AbstractC50866Og1.A0z(parcel, this.A01, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        InspirationStickerParams inspirationStickerParams = this.A00;
        if (inspirationStickerParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationStickerParams.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
