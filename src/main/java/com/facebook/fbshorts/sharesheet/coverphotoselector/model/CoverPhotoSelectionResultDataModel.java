package com.facebook.fbshorts.sharesheet.coverphotoselector.model;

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
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.EnumC39391nP;
import p000X.EnumC52155Pdf;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CoverPhotoSelectionResultDataModel implements Parcelable {
    public static volatile EnumC52155Pdf A06;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(84);
    public EnumC52155Pdf A00;
    public Integer A01;
    public String A02;
    public String A03;
    public Set A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0031, B:14:0x0036, B:16:0x003e, B:17:0x0043, B:19:0x004b, B:20:0x005a, B:22:0x0062, B:23:0x0067, B:25:0x006f, B:8:0x001f), top: B:31:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC52155Pdf enumC52155Pdf = null;
            String strA04 = null;
            Integer numA0l = null;
            boolean zA1S = false;
            String strA042 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1231332168:
                                if (!strA0q.equals("video_download_path")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1169635669:
                                if (strA0q.equals("frame_progress_in_percent")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -295681456:
                                if (strA0q.equals("cover_photo_source")) {
                                    enumC52155Pdf = (EnumC52155Pdf) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52155Pdf.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52155Pdf, "coverPhotoSource", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1176230738:
                                if (strA0q.equals("is_cover_photo_valid")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1796349783:
                                if (strA0q.equals("cover_photo_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CoverPhotoSelectionResultDataModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CoverPhotoSelectionResultDataModel coverPhotoSelectionResultDataModel = new CoverPhotoSelectionResultDataModel();
            coverPhotoSelectionResultDataModel.A00 = enumC52155Pdf;
            coverPhotoSelectionResultDataModel.A02 = strA04;
            coverPhotoSelectionResultDataModel.A01 = numA0l;
            coverPhotoSelectionResultDataModel.A05 = zA1S;
            coverPhotoSelectionResultDataModel.A03 = strA042;
            coverPhotoSelectionResultDataModel.A04 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return coverPhotoSelectionResultDataModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CoverPhotoSelectionResultDataModel coverPhotoSelectionResultDataModel = (CoverPhotoSelectionResultDataModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, coverPhotoSelectionResultDataModel.A00(), "cover_photo_source");
            AbstractC39481nm.A0E(c4mk, "cover_photo_uri", coverPhotoSelectionResultDataModel.A02);
            AbstractC39481nm.A0C(c4mk, coverPhotoSelectionResultDataModel.A01, "frame_progress_in_percent");
            boolean z = coverPhotoSelectionResultDataModel.A05;
            c4mk.A16("is_cover_photo_valid");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "video_download_path", coverPhotoSelectionResultDataModel.A03);
            c4mk.A0j();
        }
    }

    public EnumC52155Pdf A00() {
        if (this.A04.contains("coverPhotoSource")) {
            return this.A00;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = EnumC52155Pdf.A03;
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
            if (obj instanceof CoverPhotoSelectionResultDataModel) {
                CoverPhotoSelectionResultDataModel coverPhotoSelectionResultDataModel = (CoverPhotoSelectionResultDataModel) obj;
                if (A00() != coverPhotoSelectionResultDataModel.A00() || !C24750yX.areEqual(this.A02, coverPhotoSelectionResultDataModel.A02) || !C24750yX.areEqual(this.A01, coverPhotoSelectionResultDataModel.A01) || this.A05 != coverPhotoSelectionResultDataModel.A05 || !C24750yX.areEqual(this.A03, coverPhotoSelectionResultDataModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A01, C2N6.A04(this.A02, AbstractC165647oU.A08(A00()) + 31)), this.A05));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A02);
        C18P.A0y(parcel, this.A01);
        parcel.writeInt(this.A05 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
