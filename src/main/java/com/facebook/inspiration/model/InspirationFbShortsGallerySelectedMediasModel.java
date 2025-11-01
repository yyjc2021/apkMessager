package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53708QYo;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationFbShortsGallerySelectedMediasModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(67);
    public int A00;
    public int A01;
    public int A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableMap A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0018 A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:47:0x0005, B:49:0x000d, B:50:0x0015, B:51:0x0018, B:55:0x0025, B:57:0x002d, B:58:0x0034, B:60:0x003c, B:61:0x0043, B:63:0x004b, B:64:0x0059, B:66:0x0061, B:67:0x0068, B:69:0x0070, B:70:0x007a, B:72:0x0082, B:73:0x0089, B:75:0x0091, B:76:0x00a6, B:78:0x00ae, B:52:0x001b), top: B:84:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53708QYo c53708QYo = new C53708QYo();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2095953095:
                                if (!strA0q.equals("selected_media_ids")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    ImmutableList immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53708QYo.A05 = immutableListA0X;
                                    C2N6.A07(immutableListA0X, "selectedMediaIds");
                                    break;
                                }
                            case -2095949347:
                                if (strA0q.equals("selected_media_map")) {
                                    ImmutableMap immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), Integer.class);
                                    c53708QYo.A06 = immutableMapA0Z;
                                    C2N6.A07(immutableMapA0Z, "selectedMediaMap");
                                    break;
                                }
                                break;
                            case -779799744:
                                if (strA0q.equals("scroll_to_index")) {
                                    c53708QYo.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -550188215:
                                if (strA0q.equals("selected_media_data")) {
                                    c53708QYo.A00(AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class));
                                    break;
                                }
                                break;
                            case 159076343:
                                if (strA0q.equals("preview_scroll_index")) {
                                    c53708QYo.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 541381265:
                                if (strA0q.equals("position_indices")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    c53708QYo.A03 = immutableListA01;
                                    C2N6.A07(immutableListA01, "positionIndices");
                                    break;
                                }
                                break;
                            case 800858638:
                                if (strA0q.equals("preview_scroll_offset")) {
                                    c53708QYo.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 939062596:
                                if (strA0q.equals("preview_changed_done")) {
                                    c53708QYo.A07 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationFbShortsGallerySelectedMediasModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationFbShortsGallerySelectedMediasModel(c53708QYo);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationFbShortsGallerySelectedMediasModel inspirationFbShortsGallerySelectedMediasModel = (InspirationFbShortsGallerySelectedMediasModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "position_indices", inspirationFbShortsGallerySelectedMediasModel.A03);
            boolean z = inspirationFbShortsGallerySelectedMediasModel.A07;
            c4mk.A16("preview_changed_done");
            c4mk.A1D(z);
            int i = inspirationFbShortsGallerySelectedMediasModel.A00;
            c4mk.A16("preview_scroll_index");
            c4mk.A0q(i);
            int i2 = inspirationFbShortsGallerySelectedMediasModel.A01;
            c4mk.A16("preview_scroll_offset");
            c4mk.A0q(i2);
            int i3 = inspirationFbShortsGallerySelectedMediasModel.A02;
            c4mk.A16("scroll_to_index");
            c4mk.A0q(i3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "selected_media_data", inspirationFbShortsGallerySelectedMediasModel.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "selected_media_ids", inspirationFbShortsGallerySelectedMediasModel.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationFbShortsGallerySelectedMediasModel.A06, "selected_media_map");
            c4mk.A0j();
        }
    }

    public InspirationFbShortsGallerySelectedMediasModel(C53708QYo c53708QYo) {
        ImmutableList immutableList = c53708QYo.A03;
        C2N6.A07(immutableList, "positionIndices");
        this.A03 = immutableList;
        this.A07 = c53708QYo.A07;
        this.A00 = c53708QYo.A00;
        this.A01 = c53708QYo.A01;
        this.A02 = c53708QYo.A02;
        ImmutableList immutableList2 = c53708QYo.A04;
        C2N6.A07(immutableList2, "selectedMediaData");
        this.A04 = immutableList2;
        ImmutableList immutableList3 = c53708QYo.A05;
        C2N6.A07(immutableList3, "selectedMediaIds");
        this.A05 = immutableList3;
        ImmutableMap immutableMap = c53708QYo.A06;
        C2N6.A07(immutableMap, "selectedMediaMap");
        this.A06 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationFbShortsGallerySelectedMediasModel) {
                InspirationFbShortsGallerySelectedMediasModel inspirationFbShortsGallerySelectedMediasModel = (InspirationFbShortsGallerySelectedMediasModel) obj;
                if (!C24750yX.areEqual(this.A03, inspirationFbShortsGallerySelectedMediasModel.A03) || this.A07 != inspirationFbShortsGallerySelectedMediasModel.A07 || this.A00 != inspirationFbShortsGallerySelectedMediasModel.A00 || this.A01 != inspirationFbShortsGallerySelectedMediasModel.A01 || this.A02 != inspirationFbShortsGallerySelectedMediasModel.A02 || !C24750yX.areEqual(this.A04, inspirationFbShortsGallerySelectedMediasModel.A04) || !C24750yX.areEqual(this.A05, inspirationFbShortsGallerySelectedMediasModel.A05) || !C24750yX.areEqual(this.A06, inspirationFbShortsGallerySelectedMediasModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, (((((C2N6.A02(C2N6.A03(this.A03), this.A07) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a));
        }
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A04);
        while (c4ggA0a2.hasNext()) {
            AbstractC50866Og1.A18(parcel, c4ggA0a2, i);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A05);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A06);
        while (c4ggA0Y.hasNext()) {
            AbstractC44814L6t.A16(parcel, (Number) ECL.A0B(parcel, c4ggA0Y));
        }
    }
}
