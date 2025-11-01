package com.facebook.stories.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AvailablePageVoice implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(38);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x0044, B:19:0x0050, B:20:0x005a, B:22:0x0062, B:23:0x006c, B:25:0x0074, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -803548981:
                                if (!strA0q.equals("page_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "pageId");
                                    break;
                                }
                            case 359407374:
                                if (strA0q.equals("page_access_token")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "pageAccessToken");
                                    break;
                                }
                                break;
                            case 715085080:
                                if (strA0q.equals(C18M.A00(52))) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "profilePictureUrl");
                                    break;
                                }
                                break;
                            case 883692091:
                                if (strA0q.equals("page_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "pageName");
                                    break;
                                }
                                break;
                            case 1240735753:
                                if (strA0q.equals("can_see_c_t_a_in_u_e_g")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AvailablePageVoice.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AvailablePageVoice availablePageVoice = new AvailablePageVoice();
            availablePageVoice.A04 = zA1S;
            C2N6.A07(strA04, "pageAccessToken");
            availablePageVoice.A00 = strA04;
            C2N6.A07(strA042, "pageId");
            availablePageVoice.A01 = strA042;
            C2N6.A07(strA043, "pageName");
            availablePageVoice.A02 = strA043;
            C2N6.A07(strA044, "profilePictureUrl");
            availablePageVoice.A03 = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return availablePageVoice;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AvailablePageVoice availablePageVoice = (AvailablePageVoice) obj;
            c4mk.A0m();
            boolean z = availablePageVoice.A04;
            c4mk.A16("can_see_c_t_a_in_u_e_g");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "page_access_token", availablePageVoice.A00);
            AbstractC39481nm.A0E(c4mk, "page_id", availablePageVoice.A01);
            AbstractC39481nm.A0E(c4mk, "page_name", availablePageVoice.A02);
            AbstractC39481nm.A0E(c4mk, C18M.A00(52), availablePageVoice.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AvailablePageVoice) {
                AvailablePageVoice availablePageVoice = (AvailablePageVoice) obj;
                if (this.A04 != availablePageVoice.A04 || !C24750yX.areEqual(this.A00, availablePageVoice.A00) || !C24750yX.areEqual(this.A01, availablePageVoice.A01) || !C24750yX.areEqual(this.A02, availablePageVoice.A02) || !C24750yX.areEqual(this.A03, availablePageVoice.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A05(this.A04)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
