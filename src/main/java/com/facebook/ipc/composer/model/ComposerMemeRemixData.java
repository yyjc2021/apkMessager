package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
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
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerMemeRemixData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(80);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0091, TryCatch #0 {Exception -> 0x0091, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0036, B:16:0x003e, B:17:0x0048, B:19:0x0050, B:20:0x005a, B:22:0x0062, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1387916447:
                                if (!strA1q.equals("original_author_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "originalAuthorId");
                                    break;
                                }
                            case 548824236:
                                if (strA1q.equals("original_post_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "originalPostId");
                                    break;
                                }
                                break;
                            case 1947273041:
                                if (strA1q.equals("original_author_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "originalAuthorName");
                                    break;
                                }
                                break;
                            case 2097041654:
                                if (strA1q.equals("original_photo_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "originalPhotoId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMemeRemixData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMemeRemixData composerMemeRemixData = new ComposerMemeRemixData();
            C2N6.A07(strA04, "originalAuthorId");
            composerMemeRemixData.A00 = strA04;
            C2N6.A07(strA042, "originalAuthorName");
            composerMemeRemixData.A01 = strA042;
            C2N6.A07(strA043, "originalPhotoId");
            composerMemeRemixData.A02 = strA043;
            C2N6.A07(strA044, "originalPostId");
            composerMemeRemixData.A03 = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMemeRemixData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMemeRemixData composerMemeRemixData = (ComposerMemeRemixData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "original_author_id", composerMemeRemixData.A00);
            AbstractC39481nm.A0E(c4mk, "original_author_name", composerMemeRemixData.A01);
            AbstractC39481nm.A0E(c4mk, "original_photo_id", composerMemeRemixData.A02);
            AbstractC39481nm.A0E(c4mk, "original_post_id", composerMemeRemixData.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMemeRemixData) {
                ComposerMemeRemixData composerMemeRemixData = (ComposerMemeRemixData) obj;
                if (!C24750yX.areEqual(this.A00, composerMemeRemixData.A00) || !C24750yX.areEqual(this.A01, composerMemeRemixData.A01) || !C24750yX.areEqual(this.A02, composerMemeRemixData.A02) || !C24750yX.areEqual(this.A03, composerMemeRemixData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
