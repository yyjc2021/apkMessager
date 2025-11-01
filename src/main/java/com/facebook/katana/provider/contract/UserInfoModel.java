package com.facebook.katana.provider.contract;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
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
public final class UserInfoModel {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x003e, B:19:0x0046, B:20:0x004b, B:22:0x0053, B:23:0x0058, B:25:0x0064, B:8:0x001b), top: B:31:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1677176261:
                                if (!strA1q.equals("full_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -713857324:
                                if (strA1q.equals("primary_email_address")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -265713450:
                                if (strA1q.equals("username")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1782139044:
                                if (strA1q.equals(AbstractC93724aA.A00(47))) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, UserInfoModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            UserInfoModel userInfoModel = new UserInfoModel();
            userInfoModel.A00 = strA04;
            userInfoModel.A01 = strA042;
            userInfoModel.A02 = strA043;
            userInfoModel.A03 = strA044;
            userInfoModel.A04 = strA045;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return userInfoModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            UserInfoModel userInfoModel = (UserInfoModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "full_name", userInfoModel.A00);
            AbstractC39481nm.A0E(c4mk, "id", userInfoModel.A01);
            AbstractC39481nm.A0E(c4mk, "primary_email_address", userInfoModel.A02);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(47), userInfoModel.A03);
            AbstractC39481nm.A0E(c4mk, "username", userInfoModel.A04);
            c4mk.A0j();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UserInfoModel) {
                UserInfoModel userInfoModel = (UserInfoModel) obj;
                if (!C24750yX.areEqual(this.A00, userInfoModel.A00) || !C24750yX.areEqual(this.A01, userInfoModel.A01) || !C24750yX.areEqual(this.A02, userInfoModel.A02) || !C24750yX.areEqual(this.A03, userInfoModel.A03) || !C24750yX.areEqual(this.A04, userInfoModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))));
    }
}
