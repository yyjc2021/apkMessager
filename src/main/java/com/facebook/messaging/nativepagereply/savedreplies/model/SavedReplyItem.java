package com.facebook.messaging.nativepagereply.savedreplies.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165637oT;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EIV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class SavedReplyItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(38);
    public long A00;
    public Long A01;
    public Long A02;
    public Long A03;
    public Long A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0028 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:62:0x0011, B:64:0x001b, B:65:0x0025, B:66:0x0028, B:70:0x0035, B:72:0x0041, B:73:0x0046, B:75:0x004e, B:76:0x0053, B:78:0x005b, B:79:0x0060, B:81:0x0068, B:82:0x006d, B:84:0x0075, B:85:0x007a, B:87:0x0082, B:88:0x0087, B:90:0x008f, B:91:0x0094, B:93:0x009c, B:94:0x00a1, B:96:0x00a9, B:97:0x00af, B:99:0x00b7, B:100:0x00bd, B:102:0x00c5, B:103:0x00cb, B:105:0x00d7, B:106:0x00dd, B:108:0x00e5, B:67:0x002b), top: B:114:0x0011 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            Long lA19 = null;
            String strA044 = null;
            Long lA192 = null;
            Long lA193 = null;
            String strA045 = null;
            Long lA194 = null;
            long jA16 = 0;
            String strA046 = null;
            Long lA195 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1670470950:
                                if (!strA1q.equals(AbstractC76793hO.A00(78))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    lA193 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1149342680:
                                if (strA1q.equals("full_screen_image_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -913759271:
                                if (strA1q.equals("composer_preview_url")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -279630989:
                                if (strA1q.equals("list_preview_image_url")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 532481107:
                                if (strA1q.equals("attachment_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 550550692:
                                if (strA1q.equals("saved_reply_fetched_time_in_seconds")) {
                                    lA194 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 598896994:
                                if (strA1q.equals("attachment_fb_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 954925063:
                                if (strA1q.equals("message")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "message");
                                    break;
                                }
                                break;
                            case 1058395014:
                                if (strA1q.equals("last_time_used")) {
                                    lA192 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1235465457:
                                if (strA1q.equals("usage_count")) {
                                    lA195 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1932333101:
                                if (strA1q.equals(C18M.A00(172))) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2027792712:
                                if (strA1q.equals("saved_reply_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SavedReplyItem.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SavedReplyItem savedReplyItem = new SavedReplyItem();
            savedReplyItem.A06 = strA04;
            savedReplyItem.A07 = strA042;
            savedReplyItem.A08 = strA043;
            savedReplyItem.A01 = lA19;
            savedReplyItem.A09 = strA044;
            savedReplyItem.A02 = lA192;
            savedReplyItem.A03 = lA193;
            savedReplyItem.A0A = strA045;
            C2N6.A07(strA0z, "message");
            savedReplyItem.A0B = strA0z;
            savedReplyItem.A04 = lA194;
            savedReplyItem.A00 = jA16;
            savedReplyItem.A0C = strA046;
            savedReplyItem.A05 = lA195;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return savedReplyItem;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SavedReplyItem savedReplyItem = (SavedReplyItem) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "attachment_fb_id", savedReplyItem.A06);
            AbstractC39481nm.A0E(c4mk, "attachment_url", savedReplyItem.A07);
            AbstractC39481nm.A0E(c4mk, "composer_preview_url", savedReplyItem.A08);
            AbstractC39481nm.A0D(c4mk, savedReplyItem.A01, C18M.A00(172));
            AbstractC39481nm.A0E(c4mk, "full_screen_image_url", savedReplyItem.A09);
            AbstractC39481nm.A0D(c4mk, savedReplyItem.A02, "last_time_used");
            AbstractC39481nm.A0D(c4mk, savedReplyItem.A03, AbstractC76793hO.A00(78));
            AbstractC39481nm.A0E(c4mk, "list_preview_image_url", savedReplyItem.A0A);
            AbstractC39481nm.A0E(c4mk, "message", savedReplyItem.A0B);
            AbstractC39481nm.A0D(c4mk, savedReplyItem.A04, "saved_reply_fetched_time_in_seconds");
            long j = savedReplyItem.A00;
            c4mk.A16("saved_reply_id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "title", savedReplyItem.A0C);
            AbstractC39481nm.A0D(c4mk, savedReplyItem.A05, "usage_count");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SavedReplyItem) {
                SavedReplyItem savedReplyItem = (SavedReplyItem) obj;
                if (!C24750yX.areEqual(this.A06, savedReplyItem.A06) || !C24750yX.areEqual(this.A07, savedReplyItem.A07) || !C24750yX.areEqual(this.A08, savedReplyItem.A08) || !C24750yX.areEqual(this.A01, savedReplyItem.A01) || !C24750yX.areEqual(this.A09, savedReplyItem.A09) || !C24750yX.areEqual(this.A02, savedReplyItem.A02) || !C24750yX.areEqual(this.A03, savedReplyItem.A03) || !C24750yX.areEqual(this.A0A, savedReplyItem.A0A) || !C24750yX.areEqual(this.A0B, savedReplyItem.A0B) || !C24750yX.areEqual(this.A04, savedReplyItem.A04) || this.A00 != savedReplyItem.A00 || !C24750yX.areEqual(this.A0C, savedReplyItem.A0C) || !C24750yX.areEqual(this.A05, savedReplyItem.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A0C, C2N6.A01(C2N6.A04(this.A04, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A09, C2N6.A04(this.A01, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A03(this.A06)))))))))), this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SavedReplyItem{attachmentFbId=");
        sbA0k.append(this.A06);
        sbA0k.append(", attachmentUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(", composerPreviewUrl=");
        sbA0k.append(this.A08);
        sbA0k.append(", creationTime=");
        sbA0k.append(this.A01);
        sbA0k.append(", fullScreenImageUrl=");
        sbA0k.append(this.A09);
        sbA0k.append(", lastTimeUsed=");
        sbA0k.append(this.A02);
        sbA0k.append(", lastUpdatedTime=");
        sbA0k.append(this.A03);
        sbA0k.append(", listPreviewImageUrl=");
        sbA0k.append(this.A0A);
        sbA0k.append(AbstractC36434HSp.A00(14));
        sbA0k.append(this.A0B);
        sbA0k.append(", savedReplyFetchedTimeInSeconds=");
        sbA0k.append(this.A04);
        sbA0k.append(", savedReplyId=");
        sbA0k.append(this.A00);
        sbA0k.append(", title=");
        sbA0k.append(this.A0C);
        sbA0k.append(", usageCount=");
        return AbstractC165637oT.A0v(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A0z(parcel, this.A01);
        C18P.A10(parcel, this.A09);
        C18P.A0z(parcel, this.A02);
        C18P.A0z(parcel, this.A03);
        C18P.A10(parcel, this.A0A);
        parcel.writeString(this.A0B);
        C18P.A0z(parcel, this.A04);
        parcel.writeLong(this.A00);
        C18P.A10(parcel, this.A0C);
        Long l = this.A05;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
