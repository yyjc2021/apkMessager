package com.facebook.photos.simplepicker.controller.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.N3E;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class Folder implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(77);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x0030, B:14:0x0038, B:16:0x0040, B:17:0x0047, B:19:0x004f, B:20:0x0056, B:22:0x005e, B:23:0x0066, B:25:0x006e, B:8:0x001b), top: B:31:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            N3E n3e = new N3E();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1165864931:
                                if (!strA1q.equals(ECE.A00(26))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    n3e.A00(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                            case -1136857437:
                                if (strA1q.equals("folder_media_count")) {
                                    n3e.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 40659079:
                                if (strA1q.equals("is_smart_gallery")) {
                                    n3e.A04 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1023456281:
                                if (strA1q.equals("folder_display_name")) {
                                    n3e.A02(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 1837164432:
                                if (strA1q.equals("bucket_id")) {
                                    n3e.A01(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, Folder.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new Folder(n3e);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            Folder folder = (Folder) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, ECE.A00(26), folder.A01);
            AbstractC39481nm.A0E(c4mk, "bucket_id", folder.A02);
            AbstractC39481nm.A0E(c4mk, "folder_display_name", folder.A03);
            int i = folder.A00;
            c4mk.A16("folder_media_count");
            c4mk.A0q(i);
            boolean z = folder.A04;
            c4mk.A16("is_smart_gallery");
            c4mk.A1D(z);
            c4mk.A0j();
        }
    }

    public Folder(N3E n3e) {
        String str = n3e.A01;
        C2N6.A07(str, "bucketDisplayName");
        this.A01 = str;
        String str2 = n3e.A02;
        C2N6.A07(str2, "bucketId");
        this.A02 = str2;
        String str3 = n3e.A03;
        C2N6.A07(str3, "folderDisplayName");
        this.A03 = str3;
        this.A00 = n3e.A00;
        this.A04 = n3e.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Folder(String str, int i, String str2, String str3) {
        C2N6.A07(str, "bucketDisplayName");
        this.A01 = str;
        C2N6.A07(str2, "bucketId");
        this.A02 = str2;
        C2N6.A07(str3, "folderDisplayName");
        this.A03 = str3;
        this.A00 = i;
        this.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Folder) {
                Folder folder = (Folder) obj;
                if (!C24750yX.areEqual(this.A01, folder.A01) || !C24750yX.areEqual(this.A02, folder.A02) || !C24750yX.areEqual(this.A03, folder.A03) || this.A00 != folder.A00 || this.A04 != folder.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02((C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))) * 31) + this.A00, this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
