package com.facebook.xapp.messaging.threadview.theme.custom.model;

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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class GradientParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(86);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: Exception -> 0x00c8, TryCatch #0 {Exception -> 0x00c8, blocks: (B:3:0x000f, B:5:0x0017, B:6:0x001f, B:7:0x0022, B:11:0x002e, B:13:0x0036, B:14:0x003b, B:16:0x0043, B:17:0x0048, B:19:0x0050, B:35:0x009c, B:20:0x0058, B:22:0x0060, B:23:0x0065, B:25:0x006d, B:26:0x0073, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:32:0x008d, B:34:0x0095, B:8:0x0025), top: B:41:0x000f }] */
        /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.String] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            ImmutableList immutableList;
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            float fA1e5 = 0.0f;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String str2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1897185317:
                                if (!strA1q.equals("start_x")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1897185316:
                                if (strA1q.equals("start_y")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1354842768:
                                str = "colors";
                                if (strA1q.equals("colors")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    immutableListM410of = immutableListA01;
                                    immutableList = immutableListA01;
                                    C2N6.A07(immutableList, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -29207793:
                                if (strA1q.equals("start_radius")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 3575610:
                                str = "type";
                                if (strA1q.equals("type")) {
                                    ?? A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    str2 = A04;
                                    immutableList = A04;
                                    C2N6.A07(immutableList, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 96651796:
                                if (strA1q.equals("end_x")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 96651797:
                                if (strA1q.equals("end_y")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1707117674:
                                str = "positions";
                                if (strA1q.equals("positions")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Float.class);
                                    immutableListM410of2 = immutableListA012;
                                    immutableList = immutableListA012;
                                    C2N6.A07(immutableList, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GradientParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GradientParams gradientParams = new GradientParams();
            C2N6.A07(immutableListM410of, "colors");
            gradientParams.A05 = immutableListM410of;
            gradientParams.A00 = fA1e;
            gradientParams.A01 = fA1e2;
            C2N6.A07(immutableListM410of2, "positions");
            gradientParams.A06 = immutableListM410of2;
            gradientParams.A02 = fA1e3;
            gradientParams.A03 = fA1e4;
            gradientParams.A04 = fA1e5;
            C2N6.A07(str2, "type");
            gradientParams.A07 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return gradientParams;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GradientParams gradientParams = (GradientParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "colors", gradientParams.A05);
            float f = gradientParams.A00;
            c4mk.A16("end_x");
            c4mk.A0p(f);
            float f2 = gradientParams.A01;
            c4mk.A16("end_y");
            c4mk.A0p(f2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "positions", gradientParams.A06);
            float f3 = gradientParams.A02;
            c4mk.A16("start_radius");
            c4mk.A0p(f3);
            float f4 = gradientParams.A03;
            c4mk.A16("start_x");
            c4mk.A0p(f4);
            float f5 = gradientParams.A04;
            c4mk.A16("start_y");
            c4mk.A0p(f5);
            AbstractC39481nm.A0E(c4mk, "type", gradientParams.A07);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GradientParams) {
                GradientParams gradientParams = (GradientParams) obj;
                if (!C24750yX.areEqual(this.A05, gradientParams.A05) || this.A00 != gradientParams.A00 || this.A01 != gradientParams.A01 || !C24750yX.areEqual(this.A06, gradientParams.A06) || this.A02 != gradientParams.A02 || this.A03 != gradientParams.A03 || this.A04 != gradientParams.A04 || !C24750yX.areEqual(this.A07, gradientParams.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A04(this.A06, AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A03(this.A05), this.A00), this.A01)), this.A02), this.A03), this.A04));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A05);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A06);
        while (c4ggA0a2.hasNext()) {
            AbstractC36440HSv.A0u(parcel, c4ggA0a2);
        }
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeString(this.A07);
    }
}
