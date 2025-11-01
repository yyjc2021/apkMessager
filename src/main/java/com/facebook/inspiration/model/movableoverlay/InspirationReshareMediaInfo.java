package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.EnumC52177Peh;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationReshareMediaInfo implements Parcelable {
    public static volatile EnumC52177Peh A09;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(71);
    public float A00;
    public int A01;
    public EnumC52177Peh A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public Set A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[Catch: Exception -> 0x00b9, TryCatch #0 {Exception -> 0x00b9, blocks: (B:3:0x0012, B:5:0x001a, B:6:0x0022, B:7:0x0025, B:11:0x0032, B:13:0x003a, B:14:0x0049, B:16:0x0051, B:17:0x0056, B:19:0x005f, B:20:0x0064, B:22:0x006d, B:23:0x0072, B:25:0x007a, B:26:0x007f, B:28:0x0087, B:29:0x008c, B:31:0x0094, B:32:0x00a0, B:34:0x00a8, B:8:0x0028), top: B:40:0x0012 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            float fA1e = 0.0f;
            EnumC52177Peh enumC52177Peh = null;
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1442735893:
                                if (!strA0q.equals("image_uris")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "imageUris");
                                    break;
                                }
                            case -5622318:
                                if (strA0q.equals("media_grids")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, PersistableRect.class);
                                    C2N6.A07(immutableListM410of2, "mediaGrids");
                                    break;
                                }
                                break;
                            case 41439794:
                                if (strA0q.equals("should_force_original_aspect_ratio")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 804991432:
                                if (strA0q.equals("image_aspect_ratio")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1151387487:
                                if (strA0q.equals(TraceFieldType.VideoId)) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1333285800:
                                if (strA0q.equals("video_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1535114460:
                                if (strA0q.equals("additional_media_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1939875509:
                                if (strA0q.equals("media_type")) {
                                    enumC52177Peh = (EnumC52177Peh) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52177Peh.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52177Peh, "mediaType", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationReshareMediaInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationReshareMediaInfo(enumC52177Peh, immutableListM410of, immutableListM410of2, strA04, strA042, hashSetA0x, fA1e, iA1y, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationReshareMediaInfo inspirationReshareMediaInfo = (InspirationReshareMediaInfo) obj;
            c4mk.A0m();
            int i = inspirationReshareMediaInfo.A01;
            c4mk.A16("additional_media_count");
            c4mk.A0q(i);
            float f = inspirationReshareMediaInfo.A00;
            c4mk.A16("image_aspect_ratio");
            c4mk.A0p(f);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "image_uris", inspirationReshareMediaInfo.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "media_grids", inspirationReshareMediaInfo.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareMediaInfo.A00(), "media_type");
            boolean z = inspirationReshareMediaInfo.A08;
            c4mk.A16("should_force_original_aspect_ratio");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.VideoId, inspirationReshareMediaInfo.A05);
            AbstractC39481nm.A0E(c4mk, "video_uri", inspirationReshareMediaInfo.A06);
            c4mk.A0j();
        }
    }

    public InspirationReshareMediaInfo(EnumC52177Peh enumC52177Peh, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, Set set, float f, int i, boolean z) {
        this.A01 = i;
        this.A00 = f;
        C2N6.A07(immutableList, "imageUris");
        this.A03 = immutableList;
        C2N6.A07(immutableList2, "mediaGrids");
        this.A04 = immutableList2;
        this.A02 = enumC52177Peh;
        this.A08 = z;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = Collections.unmodifiableSet(set);
        EnumC52177Peh enumC52177PehA00 = A00();
        if (enumC52177PehA00 == EnumC52177Peh.A02) {
            throw AnonymousClass001.A0P("MediaType must be explicitly set to a valid value");
        }
        if (enumC52177PehA00 == EnumC52177Peh.A04) {
            if (this.A04.isEmpty()) {
                throw AnonymousClass001.A0P("Media grids required for multiphoto reshare.");
            }
            if (this.A01 < 0) {
                throw AnonymousClass001.A0P("Invalid additional media count for reshare.");
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC52177Peh A00() {
        if (this.A07.contains("mediaType")) {
            return this.A02;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = EnumC52177Peh.A02;
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationReshareMediaInfo) {
                InspirationReshareMediaInfo inspirationReshareMediaInfo = (InspirationReshareMediaInfo) obj;
                if (this.A01 != inspirationReshareMediaInfo.A01 || this.A00 != inspirationReshareMediaInfo.A00 || !C24750yX.areEqual(this.A03, inspirationReshareMediaInfo.A03) || !C24750yX.areEqual(this.A04, inspirationReshareMediaInfo.A04) || A00() != inspirationReshareMediaInfo.A00() || this.A08 != inspirationReshareMediaInfo.A08 || !C24750yX.areEqual(this.A05, inspirationReshareMediaInfo.A05) || !C24750yX.areEqual(this.A06, inspirationReshareMediaInfo.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A02((C2N6.A04(this.A04, C2N6.A04(this.A03, AbstractC36440HSv.A05(this.A01 + 31, this.A00))) * 31) + AbstractC165647oU.A08(A00()), this.A08)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeFloat(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A04);
        while (c4ggA0a2.hasNext()) {
            ((PersistableRect) c4ggA0a2.next()).writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
