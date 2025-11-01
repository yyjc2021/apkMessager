package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.PeN;
import p000X.PhT;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationGenAIMediaUploadInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(71);
    public PeN A00;
    public PhT A01;
    public MediaData A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x0014, B:7:0x0017, B:11:0x0023, B:13:0x002b, B:14:0x0034, B:16:0x003c, B:17:0x0041, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:8:0x001a), top: B:28:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MediaData mediaDataA0U = null;
            String strA04 = null;
            PhT phTA0O = null;
            PeN peN = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1404316825:
                                if (!strA0q.equals("original_media_upload_status")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    peN = (PeN) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeN.class);
                                    break;
                                }
                            case -553046383:
                                if (strA0q.equals("original_media_handle")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -224974716:
                                if (strA0q.equals("original_media_source")) {
                                    phTA0O = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1923742710:
                                if (strA0q.equals("original_media")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationGenAIMediaUploadInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationGenAIMediaUploadInfo(peN, phTA0O, mediaDataA0U, strA04);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationGenAIMediaUploadInfo inspirationGenAIMediaUploadInfo = (InspirationGenAIMediaUploadInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationGenAIMediaUploadInfo.A02, "original_media");
            AbstractC39481nm.A0E(c4mk, "original_media_handle", inspirationGenAIMediaUploadInfo.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationGenAIMediaUploadInfo.A01, "original_media_source");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationGenAIMediaUploadInfo.A00, "original_media_upload_status");
            c4mk.A0j();
        }
    }

    public InspirationGenAIMediaUploadInfo(PeN peN, PhT phT, MediaData mediaData, String str) {
        this.A02 = mediaData;
        this.A03 = str;
        this.A01 = phT;
        this.A00 = peN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationGenAIMediaUploadInfo) {
                InspirationGenAIMediaUploadInfo inspirationGenAIMediaUploadInfo = (InspirationGenAIMediaUploadInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationGenAIMediaUploadInfo.A02) || !C24750yX.areEqual(this.A03, inspirationGenAIMediaUploadInfo.A03) || this.A01 != inspirationGenAIMediaUploadInfo.A01 || this.A00 != inspirationGenAIMediaUploadInfo.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31) + AbstractC165647oU.A08(this.A01);
        return (iA04 * 31) + ECJ.A01(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC50866Og1.A0z(parcel, this.A02, i);
        C18P.A10(parcel, this.A03);
        C18P.A0x(parcel, this.A01);
        PeN peN = this.A00;
        if (peN == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, peN);
        }
    }
}
