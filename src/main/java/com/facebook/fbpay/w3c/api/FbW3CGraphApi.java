package com.facebook.fbpay.w3c.api;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.user.model.User;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import com.google.common.base.Function;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.apache.http.message.BasicNameValuePair;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47414Mhj;
import p000X.AbstractC48235Mx0;
import p000X.AbstractC63382tr;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BTR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C185998pF;
import p000X.C18N;
import p000X.C1DO;
import p000X.C21746AZh;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29009Dkz;
import p000X.C2AH;
import p000X.C43993Koo;
import p000X.C49872O1y;
import p000X.C4BJ;
import p000X.ECI;
import p000X.InterfaceC09350Kg;
import p000X.L7T;
import p000X.M7X;
import p000X.NGK;
import p000X.NOo;
import p000X.O4C;

/* loaded from: classes9.dex */
public final class FbW3CGraphApi extends AbstractC48235Mx0 {
    public final Context A00;
    public final NOo A01;
    public final Function A08;
    public final C273418w A06 = C273318u.A00(65552);
    public final C273418w A04 = C273518x.A00(16631);
    public final C273418w A02 = C273518x.A00(66716);
    public final C273418w A03 = C273518x.A00(65648);
    public final C273418w A05 = AbstractC44810L6p.A0I();
    public final BTR A07 = new BTR((String) null, (Object) null, 2);

    public FbW3CGraphApi() {
        Context contextA0D = C18N.A0D();
        this.A00 = contextA0D;
        NOo nOoA00 = BlueFBPayGatingProvider.A00(contextA0D);
        C24750yX.A0C(nOoA00);
        this.A01 = nOoA00;
        this.A08 = O4C.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C49872O1y A00(FbUserSession fbUserSession, FbW3CGraphApi fbW3CGraphApi, String str, String str2, String str3, String str4) {
        C2AH c2ahA0o;
        if (C18N.A1V(C1DO.A09, AbstractC93744aC.A0L(fbW3CGraphApi.A01.A00), 36311728009514822L)) {
            SettableFuture settableFutureA0f = C18N.A0f();
            AbstractC42681u7.A02(null, null, new FbW3CGraphApi$sendBindCardMutationUsingGraphql$1(fbUserSession, fbW3CGraphApi, settableFutureA0f, str, str2, str4, str3, null), AbstractC43061un.A01(AbstractC43031uk.A00()), 3);
            c2ahA0o = settableFutureA0f;
        } else {
            SettableFuture settableFutureA01 = A01(fbW3CGraphApi, str, str2, str4, str3);
            c2ahA0o = ECI.A0o(((C185998pF) C273418w.A0D(fbW3CGraphApi.A02)).A00, new L7T((Function1) new C21746AZh(fbW3CGraphApi, fbUserSession, str4, str, str3, 0), 17), settableFutureA01);
        }
        return new C49872O1y(fbW3CGraphApi.A08, c2ahA0o);
    }

    public static final SettableFuture A01(FbW3CGraphApi fbW3CGraphApi, String str, String str2, String str3, String str4) {
        String str5 = str4;
        String strA0n = AbstractC10760Rg.A0n("proof.", str3, str2, '.');
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("cred_id", str);
        linkedHashMapA10.put("secret_and_key", strA0n);
        linkedHashMapA10.put("device_key", str3);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("secret_and_key");
        Context context = fbW3CGraphApi.A00;
        if (str4 == null) {
            str5 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        return AbstractC47414Mhj.A00(AbstractC48235Mx0.A07(context, str5, null, linkedHashMapA10, hashSetA0x, C18N.A1X(AbstractC93744aC.A0L(fbW3CGraphApi.A01.A00), 36324788986009493L)));
    }

    public static final SettableFuture A02(FbW3CGraphApi fbW3CGraphApi, String str, String str2, String str3, String str4) {
        M7X m7xA09 = fbW3CGraphApi.A09(str3);
        BTR btr = fbW3CGraphApi.A07;
        A05(btr, m7xA09);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("cred_id", str);
        linkedHashMapA10.put("device_key", AbstractC44812L6r.A16(m7xA09.A02()));
        NGK ngk = (NGK) btr.A00;
        C24750yX.A0K(ngk, AbstractC22351AkC.A00(173));
        linkedHashMapA10.put(AbstractC22351AkC.A00(188), AbstractC44812L6r.A16(ngk.A02()));
        String str5 = btr.A01;
        AbstractC44810L6p.A1J(str5);
        linkedHashMapA10.put("signature", str5);
        linkedHashMapA10.put("csc", str2);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("csc");
        return AbstractC47414Mhj.A00(AbstractC48235Mx0.A07(fbW3CGraphApi.A00, "IAB_AUTOFILL", str4, linkedHashMapA10, hashSetA0x, C18N.A1X(AbstractC93744aC.A0L(fbW3CGraphApi.A01.A00), 36323972942615626L)));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(FbUserSession fbUserSession, FbW3CGraphApi fbW3CGraphApi, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(18, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(fbW3CGraphApi, interfaceC09350Kg, 18);
            }
        }
        Object objA00 = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            FbW3CGraphApi$performBindCardMutation$2 fbW3CGraphApi$performBindCardMutation$2 = new FbW3CGraphApi$performBindCardMutation$2(fbUserSession, fbW3CGraphApi, str, str3, str4, str2, null);
            c29009Dkz.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29009Dkz, abstractC63382trA14, fbW3CGraphApi$performBindCardMutation$2);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C24750yX.A0E(objA00);
        return objA00;
    }

    public static final ArrayList A04(FbW3CGraphApi fbW3CGraphApi) {
        return AbstractC16250gj.A1E(new BasicNameValuePair("access_token", AbstractC44813L6s.A0C(fbW3CGraphApi.A03).mAuthToken));
    }

    public static final void A05(BTR btr, M7X m7x) {
        SecurityProviderEphemeral.A03.A00(new C43993Koo(34, btr, m7x), true);
    }

    public static final void A06(String str, String str2, List list) {
        list.add(new BasicNameValuePair(str, str2));
    }

    public M7X A09(String str) {
        User userAwz = ((C4BJ) C273418w.A0D(this.A03)).Awz();
        M7X m7x = new M7X(userAwz != null ? userAwz.A17 : null);
        if (!C24750yX.areEqual(str, AbstractC44812L6r.A16(m7x.A02()))) {
            if (C18N.A1V(C1DO.A09, AbstractC93744aC.A0L(this.A01.A00), 36311727995489968L)) {
                M7X m7x2 = new M7X("autofill_key");
                if (C24750yX.areEqual(str, AbstractC44812L6r.A16(m7x2.A02()))) {
                    return m7x2;
                }
            }
        }
        return m7x;
    }
}
