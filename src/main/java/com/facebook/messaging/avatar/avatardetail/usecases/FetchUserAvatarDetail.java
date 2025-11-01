package com.facebook.messaging.avatar.avatardetail.usecases;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.user.model.UserKey;
import p000X.AbstractC26201CYi;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.BTS;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C0V;
import p000X.C0W;
import p000X.C22455Alv;
import p000X.C22938AuA;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27579Cxx;
import p000X.C27626Cys;
import p000X.C28999Dkp;
import p000X.C5U2;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class FetchUserAvatarDetail {
    public final C273418w A00 = C273518x.A00(82645);

    /* JADX WARN: Removed duplicated region for block: B:58:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, UserKey userKey, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C28999Dkp c28999Dkp;
        boolean zAreEqual;
        C27579Cxx c27579CxxA00;
        FetchUserAvatarDetail fetchUserAvatarDetail;
        AbstractC26201CYi abstractC26201CYi;
        String message;
        C27579Cxx c27579CxxA002;
        C22455Alv c22455Alv;
        Object obj;
        Throwable thA02;
        BTS bts;
        if (C28999Dkp.A00(2, interfaceC09350Kg)) {
            c28999Dkp = (C28999Dkp) interfaceC09350Kg;
            int i = c28999Dkp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28999Dkp.A00 = i - Integer.MIN_VALUE;
            } else {
                c28999Dkp = new C28999Dkp(this, interfaceC09350Kg, 2);
            }
        }
        Object objA03 = c28999Dkp.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c28999Dkp.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            AvatarDetailConfigRepository avatarDetailConfigRepository = (AvatarDetailConfigRepository) AbstractC29061Hl.A06(fbUserSession, 82575);
            zAreEqual = C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, userKey.f3830id);
            c27579CxxA00 = ((C27626Cys) C273418w.A0D(this.A00)).A00(C0RG.A01);
            c28999Dkp.A01 = this;
            c28999Dkp.A02 = fbUserSession;
            c28999Dkp.A03 = c27579CxxA00;
            c28999Dkp.A05 = zAreEqual;
            c28999Dkp.A00 = 1;
            objA03 = avatarDetailConfigRepository.A03(userKey, c28999Dkp);
            if (objA03 == c0ay) {
                return c0ay;
            }
            fetchUserAvatarDetail = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c27579CxxA002 = (C27579Cxx) c28999Dkp.A02;
                abstractC26201CYi = (AbstractC26201CYi) c28999Dkp.A01;
                C0AX.A01(objA03);
                bts = (BTS) objA03;
                if (bts != null) {
                    c27579CxxA002.A01("default config not found");
                    thA02 = abstractC26201CYi.A02();
                    if (thA02 == null) {
                        thA02 = new Throwable("Missing full body avatar");
                    }
                    return new C0W(thA02);
                }
                c27579CxxA002.A00();
                c22455Alv = (C22455Alv) bts.A01;
                obj = bts.A00;
                BTS bts2 = new BTS(c22455Alv, (C22455Alv) obj, 13);
                C0V c0v = new C0V();
                c0v.A00 = bts2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c0v;
            }
            zAreEqual = c28999Dkp.A05;
            c27579CxxA00 = (C27579Cxx) c28999Dkp.A03;
            fbUserSession = (FbUserSession) c28999Dkp.A02;
            fetchUserAvatarDetail = (FetchUserAvatarDetail) c28999Dkp.A01;
            C0AX.A01(objA03);
        }
        abstractC26201CYi = (AbstractC26201CYi) objA03;
        BTS bts3 = (BTS) abstractC26201CYi.A00();
        if (bts3 != null) {
            c27579CxxA00.A00();
            c22455Alv = (C22455Alv) bts3.A01;
            obj = bts3.A00;
            BTS bts22 = new BTS(c22455Alv, (C22455Alv) obj, 13);
            C0V c0v2 = new C0V();
            c0v2.A00 = bts22;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c0v2;
        }
        Throwable thA022 = abstractC26201CYi.A02();
        if (thA022 == null || (message = thA022.getMessage()) == null) {
            message = "";
        }
        c27579CxxA00.A01(message);
        if (zAreEqual) {
            c27579CxxA002 = ((C27626Cys) C273418w.A0D(fetchUserAvatarDetail.A00)).A00(C0RG.A0C);
            c28999Dkp.A01 = abstractC26201CYi;
            c28999Dkp.A02 = c27579CxxA002;
            c28999Dkp.A03 = null;
            c28999Dkp.A00 = 2;
            objA03 = C5U2.A00(c28999Dkp, new C22938AuA(fbUserSession, null), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            if (objA03 == c0ay) {
                return c0ay;
            }
            bts = (BTS) objA03;
            if (bts != null) {
            }
        }
        thA02 = abstractC26201CYi.A02();
        if (thA02 == null) {
        }
        return new C0W(thA02);
    }
}
