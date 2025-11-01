package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC56223RyW;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBSubjectCutout implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(84);
    public int A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: Exception -> 0x0091, TryCatch #0 {Exception -> 0x0091, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x001d, B:7:0x0020, B:11:0x002c, B:13:0x0035, B:14:0x003a, B:16:0x0046, B:17:0x004b, B:19:0x0053, B:20:0x0058, B:22:0x0060, B:23:0x0065, B:25:0x006d, B:26:0x0079, B:28:0x0081, B:8:0x0023), top: B:34:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            boolean zA1S = false;
            String strA04 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1364013995:
                                if (!strA0q.equals("center")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Float.class);
                                    C2N6.A07(immutableListM410of2, "center");
                                    break;
                                }
                            case -468434768:
                                if (strA0q.equals("bounding_box")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Float.class);
                                    C2N6.A07(immutableListM410of, "boundingBox");
                                    break;
                                }
                                break;
                            case 94842723:
                                if (strA0q.equals("color")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "color");
                                    break;
                                }
                                break;
                            case 100346066:
                                if (strA0q.equals("index")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 456541712:
                                if (strA0q.equals(AbstractC56223RyW.A00(11))) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1330532588:
                                if (strA0q.equals("thumbnail")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBSubjectCutout.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBSubjectCutout(immutableListM410of, immutableListM410of2, strA0z, strA04, iA1y, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBSubjectCutout fBSubjectCutout = (FBSubjectCutout) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "bounding_box", fBSubjectCutout.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "center", fBSubjectCutout.A02);
            AbstractC39481nm.A0E(c4mk, "color", fBSubjectCutout.A03);
            int i = fBSubjectCutout.A00;
            c4mk.A16("index");
            c4mk.A0q(i);
            String strA00 = AbstractC56223RyW.A00(11);
            boolean z = fBSubjectCutout.A05;
            c4mk.A16(strA00);
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "thumbnail", fBSubjectCutout.A04);
            c4mk.A0j();
        }
    }

    public FBSubjectCutout(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, int i, boolean z) {
        C2N6.A07(immutableList, "boundingBox");
        this.A01 = immutableList;
        C2N6.A07(immutableList2, "center");
        this.A02 = immutableList2;
        C2N6.A07(str, "color");
        this.A03 = str;
        this.A00 = i;
        this.A05 = z;
        this.A04 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBSubjectCutout) {
                FBSubjectCutout fBSubjectCutout = (FBSubjectCutout) obj;
                if (!C24750yX.areEqual(this.A01, fBSubjectCutout.A01) || !C24750yX.areEqual(this.A02, fBSubjectCutout.A02) || !C24750yX.areEqual(this.A03, fBSubjectCutout.A03) || this.A00 != fBSubjectCutout.A00 || this.A05 != fBSubjectCutout.A05 || !C24750yX.areEqual(this.A04, fBSubjectCutout.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A02((C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))) * 31) + this.A00, this.A05));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            AbstractC36440HSv.A0u(parcel, c4ggA0a);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            AbstractC36440HSv.A0u(parcel, c4ggA0a2);
        }
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            AbstractC50866Og1.A14(parcel, str);
        }
    }
}
