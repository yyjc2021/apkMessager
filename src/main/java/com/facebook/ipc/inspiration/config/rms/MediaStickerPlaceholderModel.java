package com.facebook.ipc.inspiration.config.rms;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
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
import p000X.C54143QqF;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52228Pgr;
import p000X.EnumC52229Pgs;
import p000X.EnumC52230Pgt;
import p000X.EnumC52231Pgu;
import p000X.EnumC52236Pgz;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaStickerPlaceholderModel implements Parcelable {
    public static volatile EnumC52228Pgr A0D;
    public static volatile EnumC52229Pgs A0E;
    public static volatile EnumC52230Pgt A0F;
    public static volatile EnumC52231Pgu A0G;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(77);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public EnumC52236Pgz A05;
    public EnumC52228Pgr A06;
    public EnumC52229Pgs A07;
    public EnumC52230Pgt A08;
    public EnumC52231Pgu A09;
    public String A0A;
    public String A0B;
    public Set A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0029 A[Catch: Exception -> 0x0134, TryCatch #0 {Exception -> 0x0134, blocks: (B:3:0x0012, B:5:0x001c, B:6:0x0026, B:7:0x0029, B:11:0x0036, B:13:0x003e, B:14:0x004d, B:16:0x0056, B:17:0x005b, B:19:0x0064, B:20:0x0069, B:22:0x0072, B:23:0x0077, B:25:0x007f, B:26:0x008c, B:28:0x0094, B:29:0x0099, B:31:0x00a1, B:32:0x00b1, B:34:0x00b9, B:35:0x00bf, B:37:0x00c7, B:38:0x00d7, B:40:0x00df, B:41:0x00e5, B:43:0x00ed, B:44:0x00f7, B:46:0x00ff, B:8:0x002c), top: B:52:0x0012 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            EnumC52229Pgs enumC52229Pgs = null;
            EnumC52230Pgt enumC52230Pgt = null;
            EnumC52231Pgu enumC52231Pgu = null;
            EnumC52236Pgz enumC52236Pgz = null;
            String strA04 = null;
            float fA1e2 = 0.0f;
            EnumC52228Pgr enumC52228Pgr = null;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            float fA1e5 = 0.0f;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1817104942:
                                if (!strA0q.equals("left_percentage")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1704600044:
                                if (strA0q.equals("label_position")) {
                                    enumC52236Pgz = (EnumC52236Pgz) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52236Pgz.class);
                                    break;
                                }
                                break;
                            case -1649494120:
                                if (strA0q.equals("label_text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1390460921:
                                if (strA0q.equals("icon_size")) {
                                    enumC52230Pgt = (EnumC52230Pgt) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52230Pgt.class);
                                    hashSetA0x = AbstractC22362AkN.A13("iconSize", hashSetA0x);
                                    break;
                                }
                                break;
                            case -361805646:
                                if (strA0q.equals("height_percentage")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -130389313:
                                if (strA0q.equals("icon_variant")) {
                                    enumC52231Pgu = (EnumC52231Pgu) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52231Pgu.class);
                                    hashSetA0x = AbstractC22362AkN.A13("iconVariant", hashSetA0x);
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 3226745:
                                if (strA0q.equals("icon")) {
                                    enumC52229Pgs = (EnumC52229Pgs) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52229Pgs.class);
                                    hashSetA0x = AbstractC22362AkN.A13("icon", hashSetA0x);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA0q.equals("title")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "title");
                                    break;
                                }
                                break;
                            case 720621508:
                                if (strA0q.equals("top_percentage")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 770040499:
                                if (strA0q.equals("width_percentage")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1220798758:
                                if (strA0q.equals("replacement_media_alignement")) {
                                    enumC52228Pgr = (EnumC52228Pgr) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52228Pgr.class);
                                    hashSetA0x = AbstractC22362AkN.A13("replacementMediaAlignement", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaStickerPlaceholderModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaStickerPlaceholderModel mediaStickerPlaceholderModel = new MediaStickerPlaceholderModel();
            mediaStickerPlaceholderModel.A00 = fA1e;
            mediaStickerPlaceholderModel.A07 = enumC52229Pgs;
            mediaStickerPlaceholderModel.A08 = enumC52230Pgt;
            mediaStickerPlaceholderModel.A09 = enumC52231Pgu;
            mediaStickerPlaceholderModel.A05 = enumC52236Pgz;
            mediaStickerPlaceholderModel.A0A = strA04;
            mediaStickerPlaceholderModel.A01 = fA1e2;
            mediaStickerPlaceholderModel.A06 = enumC52228Pgr;
            mediaStickerPlaceholderModel.A02 = fA1e3;
            C2N6.A07(strA0z, "title");
            mediaStickerPlaceholderModel.A0B = strA0z;
            mediaStickerPlaceholderModel.A03 = fA1e4;
            mediaStickerPlaceholderModel.A04 = fA1e5;
            mediaStickerPlaceholderModel.A0C = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaStickerPlaceholderModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaStickerPlaceholderModel mediaStickerPlaceholderModel = (MediaStickerPlaceholderModel) obj;
            c4mk.A0m();
            float f = mediaStickerPlaceholderModel.A00;
            c4mk.A16("height_percentage");
            c4mk.A0p(f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaStickerPlaceholderModel.A01(), "icon");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaStickerPlaceholderModel.A02(), "icon_size");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaStickerPlaceholderModel.A03(), "icon_variant");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaStickerPlaceholderModel.A05, "label_position");
            AbstractC39481nm.A0E(c4mk, "label_text", mediaStickerPlaceholderModel.A0A);
            float f2 = mediaStickerPlaceholderModel.A01;
            c4mk.A16("left_percentage");
            c4mk.A0p(f2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaStickerPlaceholderModel.A00(), "replacement_media_alignement");
            float f3 = mediaStickerPlaceholderModel.A02;
            c4mk.A16("rotation");
            c4mk.A0p(f3);
            AbstractC39481nm.A0E(c4mk, "title", mediaStickerPlaceholderModel.A0B);
            float f4 = mediaStickerPlaceholderModel.A03;
            c4mk.A16("top_percentage");
            c4mk.A0p(f4);
            AbstractC44814L6t.A1M(c4mk, "width_percentage", mediaStickerPlaceholderModel.A04);
        }
    }

    public EnumC52228Pgr A00() {
        if (this.A0C.contains("replacementMediaAlignement")) {
            return this.A06;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = EnumC52228Pgr.CENTER_CENTER;
                }
            }
        }
        return A0D;
    }

    public EnumC52229Pgs A01() {
        if (this.A0C.contains("icon")) {
            return this.A07;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = EnumC52229Pgs.PHOTO;
                }
            }
        }
        return A0E;
    }

    public EnumC52230Pgt A02() {
        if (this.A0C.contains("iconSize")) {
            return this.A08;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = EnumC52230Pgt.DP20;
                }
            }
        }
        return A0F;
    }

    public EnumC52231Pgu A03() {
        if (this.A0C.contains("iconVariant")) {
            return this.A09;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = EnumC52231Pgu.FILLED;
                }
            }
        }
        return A0G;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaStickerPlaceholderModel) {
                MediaStickerPlaceholderModel mediaStickerPlaceholderModel = (MediaStickerPlaceholderModel) obj;
                if (this.A00 != mediaStickerPlaceholderModel.A00 || A01() != mediaStickerPlaceholderModel.A01() || A02() != mediaStickerPlaceholderModel.A02() || A03() != mediaStickerPlaceholderModel.A03() || this.A05 != mediaStickerPlaceholderModel.A05 || !C24750yX.areEqual(this.A0A, mediaStickerPlaceholderModel.A0A) || this.A01 != mediaStickerPlaceholderModel.A01 || A00() != mediaStickerPlaceholderModel.A00() || this.A02 != mediaStickerPlaceholderModel.A02 || !C24750yX.areEqual(this.A0B, mediaStickerPlaceholderModel.A0B) || this.A03 != mediaStickerPlaceholderModel.A03 || this.A04 != mediaStickerPlaceholderModel.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A04(this.A0B, AbstractC36440HSv.A05((AbstractC36440HSv.A05(C2N6.A04(this.A0A, (((((((AbstractC50865Og0.A01(this.A00) * 31) + AbstractC165647oU.A08(A01())) * 31) + AbstractC165647oU.A08(A02())) * 31) + AbstractC165647oU.A08(A03())) * 31) + AbstractC165647oU.A08(this.A05)), this.A01) * 31) + ECJ.A01(A00()), this.A02)), this.A03), this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        C18P.A0x(parcel, this.A07);
        C18P.A0x(parcel, this.A08);
        C18P.A0x(parcel, this.A09);
        C18P.A0x(parcel, this.A05);
        C18P.A10(parcel, this.A0A);
        parcel.writeFloat(this.A01);
        C18P.A0x(parcel, this.A06);
        parcel.writeFloat(this.A02);
        parcel.writeString(this.A0B);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0C);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
