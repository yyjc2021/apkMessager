package com.facebook.media.upload.photo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class UploadFile implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(22);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x0090, TryCatch #0 {Exception -> 0x0090, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003f, B:17:0x0044, B:19:0x0050, B:20:0x0055, B:22:0x005d, B:23:0x0067, B:25:0x006f, B:26:0x0079, B:28:0x0085, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            String strA042 = "";
            String strA043 = "";
            boolean zA1S2 = true;
            boolean zA1S3 = true;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1596718857:
                                if (!strA1q.equals("fallback_input_path")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1349993885:
                                if (strA1q.equals(AbstractC50862Ofx.A00(100))) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -808882020:
                                if (strA1q.equals(AbstractC50862Ofx.A00(101))) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1385459856:
                                if (strA1q.equals("canonical_path")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "canonicalPath");
                                    break;
                                }
                                break;
                            case 1386550138:
                                if (strA1q.equals("input_path")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "inputPath");
                                    break;
                                }
                                break;
                            case 1850686456:
                                if (strA1q.equals(AbstractC50862Ofx.A00(128))) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, UploadFile.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new UploadFile(strA042, strA04, strA043, zA1S2, zA1S3, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            UploadFile uploadFile = (UploadFile) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "canonical_path", uploadFile.A00);
            AbstractC39481nm.A0E(c4mk, "fallback_input_path", uploadFile.A01);
            AbstractC39481nm.A0E(c4mk, "input_path", uploadFile.A02);
            String strA00 = AbstractC50862Ofx.A00(100);
            boolean z = uploadFile.A03;
            c4mk.A16(strA00);
            c4mk.A1D(z);
            String strA002 = AbstractC50862Ofx.A00(101);
            boolean z2 = uploadFile.A04;
            c4mk.A16(strA002);
            c4mk.A1D(z2);
            String strA003 = AbstractC50862Ofx.A00(128);
            boolean z3 = uploadFile.A05;
            c4mk.A16(strA003);
            c4mk.A1D(z3);
            c4mk.A0j();
        }
    }

    public UploadFile(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        C2N6.A07(str, "canonicalPath");
        this.A00 = str;
        this.A01 = str2;
        C2N6.A07(str3, "inputPath");
        this.A02 = str3;
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UploadFile) {
                UploadFile uploadFile = (UploadFile) obj;
                if (!C24750yX.areEqual(this.A00, uploadFile.A00) || !C24750yX.areEqual(this.A01, uploadFile.A01) || !C24750yX.areEqual(this.A02, uploadFile.A02) || this.A03 != uploadFile.A03 || this.A04 != uploadFile.A04 || this.A05 != uploadFile.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A03), this.A04), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
