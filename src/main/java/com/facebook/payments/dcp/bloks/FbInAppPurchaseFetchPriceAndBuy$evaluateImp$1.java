package com.facebook.payments.dcp.bloks;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36680HbT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BRR;
import p000X.BT1;
import p000X.BTR;
import p000X.C03R;
import p000X.C05A;
import p000X.C08060Dl;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RU;
import p000X.C104494uz;
import p000X.C104794vW;
import p000X.C111075It;
import p000X.C18N;
import p000X.C18P;
import p000X.C194959Hk;
import p000X.C23962BSz;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C36443HSz;
import p000X.C36624HaZ;
import p000X.C42811uK;
import p000X.C46840MSf;
import p000X.C47797MoQ;
import p000X.C5I4;
import p000X.C5I5;
import p000X.C5IV;
import p000X.EnumC46557MFk;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164807mn;
import p000X.InterfaceC44543KyP;
import p000X.MHC;
import p000X.MHD;
import p000X.MSg;
import p000X.Nv7;
import p000X.NvC;
import p000X.NvF;
import p000X.NvH;

@DebugMetadata(m488c = "com.facebook.payments.dcp.bloks.FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1", m489f = "FbInAppPurchaseFetchPriceAndBuy.kt", i = {}, m490l = {AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 142, 182, 194, 204}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1 extends C0NU implements Function2 {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ String $appName;
    public final /* synthetic */ InterfaceC44543KyP $callback;
    public final /* synthetic */ MHC $catalogType;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $disableIapEnabledCheck;
    public final /* synthetic */ C36624HaZ $environment;
    public final /* synthetic */ String $mode;
    public final /* synthetic */ String $payeeId;
    public final /* synthetic */ Map $payload;
    public final /* synthetic */ boolean $preFetchProduct;
    public final /* synthetic */ String $productId;
    public final /* synthetic */ String $productType;
    public final /* synthetic */ List $purchaseTypes;
    public final /* synthetic */ InterfaceC164807mn $qplLogger;
    public final /* synthetic */ Map $response;
    public final /* synthetic */ String $sessionId;
    public final /* synthetic */ List $storeSkus;
    public Object L$0;
    public int label;
    public final /* synthetic */ MSg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1(Context context, FragmentActivity fragmentActivity, MSg mSg, InterfaceC164807mn interfaceC164807mn, MHC mhc, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, Map map, Map map2, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.$qplLogger = interfaceC164807mn;
        this.this$0 = mSg;
        this.$productType = str;
        this.$disableIapEnabledCheck = z;
        this.$context = context;
        this.$mode = str2;
        this.$response = map;
        this.$appName = str3;
        this.$sessionId = str4;
        this.$callback = interfaceC44543KyP;
        this.$environment = c36624HaZ;
        this.$purchaseTypes = list;
        this.$storeSkus = list2;
        this.$preFetchProduct = z2;
        this.$catalogType = mhc;
        this.$activity = fragmentActivity;
        this.$productId = str5;
        this.$payeeId = str6;
        this.$payload = map2;
    }

    public static void A00(FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1 fbInAppPurchaseFetchPriceAndBuy$evaluateImp$1) {
        InterfaceC44543KyP interfaceC44543KyP = fbInAppPurchaseFetchPriceAndBuy$evaluateImp$1.$callback;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(fbInAppPurchaseFetchPriceAndBuy$evaluateImp$1.$response, 0);
        AbstractC36680HbT.A00(fbInAppPurchaseFetchPriceAndBuy$evaluateImp$1.$environment, c36443HSz.A01(), interfaceC44543KyP);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC164807mn interfaceC164807mn = this.$qplLogger;
        MSg mSg = this.this$0;
        String str = this.$productType;
        boolean z = this.$disableIapEnabledCheck;
        Context context = this.$context;
        String str2 = this.$mode;
        Map map = this.$response;
        String str3 = this.$appName;
        String str4 = this.$sessionId;
        InterfaceC44543KyP interfaceC44543KyP = this.$callback;
        C36624HaZ c36624HaZ = this.$environment;
        List list = this.$purchaseTypes;
        List list2 = this.$storeSkus;
        boolean z2 = this.$preFetchProduct;
        return new FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1(context, this.$activity, mSg, interfaceC164807mn, this.$catalogType, c36624HaZ, interfaceC44543KyP, str, str2, str3, str4, this.$productId, this.$payeeId, list, list2, map, this.$payload, interfaceC09350Kg, z, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0174  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MSg mSg;
        C104794vW c104794vW;
        Object objA0F = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA0F);
            AbstractC272018e.A05(83194);
            this.$qplLogger.BiQ("base_controller_init_start");
            mSg = this.this$0;
            if (!C18N.A1X(C104494uz.A00(), 36314262021677249L)) {
                MSg mSg2 = this.this$0;
                String str = this.$productType;
                boolean z = this.$disableIapEnabledCheck;
                String str2 = this.$appName;
                Context context = this.$context;
                String str3 = this.$mode;
                Map map = this.$response;
                String str4 = this.$sessionId;
                this.L$0 = mSg;
                this.label = 2;
                if (mSg2.A00 != null && C24750yX.areEqual(mSg2.A02, str) && C24750yX.areEqual(mSg2.A01, str2)) {
                    C104794vW c104794vW2 = mSg2.A00;
                    if (c104794vW2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (c104794vW2.A01.BVb()) {
                        objA0F = mSg2.A00;
                    }
                    if (objA0F == c0ay) {
                    }
                    c104794vW = (C104794vW) objA0F;
                } else {
                    C104794vW c104794vW3 = (C104794vW) C273318u.A05(context, 131256);
                    C194959Hk c194959Hk = new C194959Hk(str, str4, z);
                    c104794vW3.onDestroy();
                    mSg2.A02 = str;
                    mSg2.A01 = str2;
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                    c104794vW3.A01.BTY(c194959Hk, new NvC(c104794vW3, str3, map, c42811uKA0w));
                    objA0F = c42811uKA0w.A0F();
                    if (objA0F == c0ay) {
                        return c0ay;
                    }
                    c104794vW = (C104794vW) objA0F;
                }
                return C0Es.A00;
            }
            C46840MSf c46840MSf = (C46840MSf) AbstractC29061Hl.A06(C18P.A0K(), 132565);
            String str5 = this.$productType;
            boolean z2 = this.$disableIapEnabledCheck;
            Context context2 = this.$context;
            String str6 = this.$mode;
            Map map2 = this.$response;
            this.L$0 = mSg;
            this.label = 1;
            C104794vW c104794vW4 = c46840MSf.A01;
            if (c104794vW4 != null && c104794vW4.A01.BVb() && C24750yX.areEqual(str5, c46840MSf.A02)) {
                C104794vW c104794vW5 = c46840MSf.A01;
                if (c104794vW5 == null) {
                    C24750yX.A0O("controller");
                    throw C0RU.createAndThrow();
                }
                objA0F = C18N.A17(c104794vW5, MHD.A03);
            } else {
                C104794vW c104794vW6 = (C104794vW) C273318u.A05(context2, 131256);
                C194959Hk c194959Hk2 = new C194959Hk(str5, z2);
                c46840MSf.A02 = str5;
                c104794vW6.onDestroy();
                C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(this);
                c104794vW6.A01.BTY(c194959Hk2, new NvF(c46840MSf, c104794vW6, str6, map2, c42811uKA0w2));
                objA0F = c42811uKA0w2.A0F();
            }
            if (objA0F == c0ay) {
                return c0ay;
            }
            C03R c03r = (C03R) objA0F;
            c104794vW = (C104794vW) c03r.first;
            this.$qplLogger.A8f("is_existing_singleton_controller", c03r.second != MHD.A03 ? "true" : "false");
            if (c104794vW != null) {
            }
        } else if (i == 1) {
            mSg = (MSg) this.L$0;
            C0AX.A01(objA0F);
            C03R c03r2 = (C03R) objA0F;
            c104794vW = (C104794vW) c03r2.first;
            this.$qplLogger.A8f("is_existing_singleton_controller", c03r2.second != MHD.A03 ? "true" : "false");
            if (c104794vW != null) {
                c104794vW.D2g(new C194959Hk(this.$productType, this.$disableIapEnabledCheck));
            }
        } else {
            if (i != 2) {
                if (i == 3) {
                    C0AX.A01(objA0F);
                    BTR btr = (BTR) objA0F;
                    this.$response.put("status", "INIT_COMPLETE");
                    this.$response.put("country_code", btr.A01);
                    this.$response.put("init_status", btr.A00);
                    A00(this);
                    return C0Es.A00;
                }
                if (i == 4) {
                    C0AX.A01(objA0F);
                    A00(this);
                    this.this$0.A00 = null;
                    return C0Es.A00;
                }
                if (i != 5) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                A00(this);
                this.this$0.A00 = null;
                return C0Es.A00;
            }
            mSg = (MSg) this.L$0;
            C0AX.A01(objA0F);
            c104794vW = (C104794vW) objA0F;
        }
        mSg.A00 = c104794vW;
        this.$qplLogger.BiQ("base_controller_init_end");
        if (this.this$0.A00 == null) {
            A00(this);
        } else if (this.$purchaseTypes.size() == this.$storeSkus.size() || ((C24750yX.areEqual(this.$mode, "PRE_FETCH_DATA") && !this.$preFetchProduct) || C24750yX.areEqual(this.$mode, "INIT"))) {
            EnumC46557MFk enumC46557MFk = (EnumC46557MFk) AbstractC12100Xa.A0U(this.$purchaseTypes);
            String str7 = this.$mode;
            switch (str7.hashCode()) {
                case -333295804:
                    if (str7.equals("FETCH_PRICE")) {
                        MSg mSg3 = this.this$0;
                        List list = this.$purchaseTypes;
                        List list2 = this.$storeSkus;
                        Map map3 = this.$response;
                        MHC mhc = this.$catalogType;
                        this.L$0 = null;
                        this.label = 4;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        int i2 = 0;
                        for (Object obj2 : list) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            EnumC46557MFk enumC46557MFk2 = EnumC46557MFk.A03;
                            Object obj3 = list2.get(i2);
                            if (obj2 == enumC46557MFk2) {
                                arrayListA0t2.add(obj3);
                            } else {
                                arrayListA0t.add(obj3);
                            }
                            i2 = i3;
                        }
                        C42811uK c42811uKA0w3 = AbstractC22360AkL.A0w(this);
                        C104794vW c104794vW7 = mSg3.A00;
                        if (c104794vW7 != null) {
                            c104794vW7.CkM(mhc, new Nv7(mSg3, list2, map3, c42811uKA0w3), new C08060Dl(arrayListA0t), new C08060Dl(arrayListA0t2));
                        }
                        if (c42811uKA0w3.A0F() == c0ay) {
                            return c0ay;
                        }
                        A00(this);
                        this.this$0.A00 = null;
                        break;
                    }
                    break;
                case 66150:
                    if (str7.equals("BUY")) {
                        MSg mSg4 = this.this$0;
                        FragmentActivity fragmentActivity = this.$activity;
                        String str8 = (String) AbstractC12100Xa.A0U(this.$storeSkus);
                        String str9 = this.$productId;
                        String str10 = this.$payeeId;
                        Map map4 = this.$payload;
                        Map map5 = this.$response;
                        this.L$0 = null;
                        this.label = 5;
                        LinkedHashMap linkedHashMapA04 = C05A.A04(map4);
                        linkedHashMapA04.put("product_id", str9);
                        linkedHashMapA04.put("payee_id", str10);
                        C42811uK c42811uKA0w4 = AbstractC22360AkL.A0w(this);
                        C104794vW c104794vW8 = mSg4.A00;
                        if (c104794vW8 != null) {
                            C5I5 c5i5 = C5I4.A03;
                            C5IV c5iv = C5IV.A01;
                            c104794vW8.BdP(fragmentActivity, new BRR(new C23962BSz(str10, 8), new BT1(AbstractC93734aB.A17("offer_id", linkedHashMapA04), 2), enumC46557MFk, str8, c5i5.A01(linkedHashMapA04, new C111075It(c5iv, c5iv)), str9, null, false), new NvH(map5, c42811uKA0w4));
                        }
                        if (c42811uKA0w4.A0F() == c0ay) {
                            return c0ay;
                        }
                        A00(this);
                        this.this$0.A00 = null;
                        break;
                    }
                    break;
                case 2252048:
                    if (str7.equals("INIT")) {
                        C194959Hk c194959Hk3 = new C194959Hk(this.$productType, this.$sessionId, this.$disableIapEnabledCheck);
                        MSg mSg5 = this.this$0;
                        Context context3 = this.$context;
                        this.L$0 = null;
                        this.label = 3;
                        C42811uK c42811uKA0w5 = AbstractC22360AkL.A0w(this);
                        C104794vW c104794vW9 = mSg5.A00;
                        if (c104794vW9 != null) {
                            c104794vW9.BTt(context3, c194959Hk3, new C47797MoQ(c42811uKA0w5));
                        }
                        objA0F = c42811uKA0w5.A0F();
                        if (objA0F == c0ay) {
                            return c0ay;
                        }
                        BTR btr2 = (BTR) objA0F;
                        this.$response.put("status", "INIT_COMPLETE");
                        this.$response.put("country_code", btr2.A01);
                        this.$response.put("init_status", btr2.A00);
                        A00(this);
                        break;
                    }
                    break;
                case 2146017643:
                    if (str7.equals("PRE_FETCH_DATA")) {
                        BRR brr = this.$preFetchProduct ? new BRR(null, new BT1(AnonymousClass001.A0c("offer_id", this.$payload), 2), enumC46557MFk, (String) AbstractC12100Xa.A0U(this.$storeSkus), null, this.$productId, null, false) : null;
                        C104794vW c104794vW10 = this.this$0.A00;
                        if (c104794vW10 != null) {
                            c104794vW10.Ci3(enumC46557MFk, brr, this.$productId);
                            break;
                        }
                    }
                    break;
            }
        } else {
            this.$response.put("status", "SIZE_MISMATCH");
            A00(this);
            this.this$0.A00 = null;
        }
        return C0Es.A00;
    }
}
