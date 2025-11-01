package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ExternalSongOverlayInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54143QqF(22);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public String A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00bb, TryCatch #0 {Exception -> 0x00bb, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x0036, B:16:0x003e, B:17:0x0043, B:19:0x004b, B:20:0x0050, B:22:0x0059, B:23:0x005e, B:25:0x0066, B:26:0x006b, B:28:0x0073, B:29:0x007d, B:31:0x0085, B:32:0x008a, B:34:0x0092, B:8:0x0020), top: B:40:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            float fA1e5 = 0.0f;
            String strA042 = "PILL";
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1615130333:
                                if (!strA1q.equals("linkout_view_height_percentage")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1411074055:
                                if (strA1q.equals("app_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -608054291:
                                if (strA1q.equals("linkout_view_rotation")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 116079:
                                if (strA1q.equals("url")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "url");
                                    break;
                                }
                                break;
                            case 5063923:
                                if (strA1q.equals("linkout_view_top_percentage")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 285947337:
                                if (strA1q.equals("overlay_type")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "overlayType");
                                    break;
                                }
                                break;
                            case 313968674:
                                if (strA1q.equals("linkout_view_width_percentage")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1770413699:
                                if (strA1q.equals("linkout_view_left_percentage")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ExternalSongOverlayInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ExternalSongOverlayInfo externalSongOverlayInfo = new ExternalSongOverlayInfo();
            externalSongOverlayInfo.A05 = strA04;
            externalSongOverlayInfo.A00 = fA1e;
            externalSongOverlayInfo.A01 = fA1e2;
            externalSongOverlayInfo.A02 = fA1e3;
            externalSongOverlayInfo.A03 = fA1e4;
            externalSongOverlayInfo.A04 = fA1e5;
            C2N6.A07(strA042, "overlayType");
            externalSongOverlayInfo.A06 = strA042;
            C2N6.A07(strA0z, "url");
            externalSongOverlayInfo.A07 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return externalSongOverlayInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ExternalSongOverlayInfo externalSongOverlayInfo = (ExternalSongOverlayInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "app_id", externalSongOverlayInfo.A05);
            float f = externalSongOverlayInfo.A00;
            c4mk.A16("linkout_view_height_percentage");
            c4mk.A0p(f);
            float f2 = externalSongOverlayInfo.A01;
            c4mk.A16("linkout_view_left_percentage");
            c4mk.A0p(f2);
            float f3 = externalSongOverlayInfo.A02;
            c4mk.A16("linkout_view_rotation");
            c4mk.A0p(f3);
            float f4 = externalSongOverlayInfo.A03;
            c4mk.A16("linkout_view_top_percentage");
            c4mk.A0p(f4);
            float f5 = externalSongOverlayInfo.A04;
            c4mk.A16("linkout_view_width_percentage");
            c4mk.A0p(f5);
            AbstractC39481nm.A0E(c4mk, "overlay_type", externalSongOverlayInfo.A06);
            AbstractC39481nm.A0E(c4mk, "url", externalSongOverlayInfo.A07);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ExternalSongOverlayInfo) {
                ExternalSongOverlayInfo externalSongOverlayInfo = (ExternalSongOverlayInfo) obj;
                if (!C24750yX.areEqual(this.A05, externalSongOverlayInfo.A05) || this.A00 != externalSongOverlayInfo.A00 || this.A01 != externalSongOverlayInfo.A01 || this.A02 != externalSongOverlayInfo.A02 || this.A03 != externalSongOverlayInfo.A03 || this.A04 != externalSongOverlayInfo.A04 || !C24750yX.areEqual(this.A06, externalSongOverlayInfo.A06) || !C24750yX.areEqual(this.A07, externalSongOverlayInfo.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A03(this.A05), this.A00), this.A01), this.A02), this.A03), this.A04)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A05);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
    }
}
