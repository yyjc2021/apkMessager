package p000X;

import android.text.TextUtils;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.logging.FBPayLoggerData;
import com.google.common.base.Functions$IdentityFunction;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.NcG */
/* loaded from: classes9.dex */
public final class C48859NcG implements C0L8 {

    /* renamed from: $t */
    public final int f2851$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C48859NcG(N2K n2k, C46905MVr c46905MVr, String str, int i) {
        this.f2851$t = i;
        this.A00 = n2k;
        if (i != 0) {
            this.A01 = c46905MVr;
            this.A02 = str;
        } else {
            this.A02 = str;
            this.A01 = c46905MVr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01ac  */
    @Override // p000X.C0L8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws Exception {
        C0TY c0ty;
        InterfaceC76663fk interfaceC76663fkA00;
        C95224d5 c95224d5A00;
        int i;
        String str;
        String str2;
        InterfaceC89604Fx interfaceC89604FxA00;
        C95224d5 c95224d5A002;
        int i2;
        int i3 = this.f2851$t;
        C82663sU c82663sU = (C82663sU) obj;
        N2K n2k = (N2K) this.A00;
        switch (i3) {
            case 0:
                C7S5 c7s5 = n2k.A00;
                c0ty = (C0TY) c82663sU.A01;
                String str3 = this.A02;
                Object obj2 = c82663sU.A00;
                C06D.A02(obj2);
                Map mapUnmodifiableMap = Collections.unmodifiableMap(((C46905MVr) this.A01).A07);
                String strA0l = AbstractC44814L6t.A0l(c7s5);
                C49412Nnf c49412NnfA00 = AbstractC47398MhT.A00();
                EZI eziA0G = AbstractC44815L6u.A0G(95);
                eziA0G.A0A("actor_id", strA0l);
                AbstractC44815L6u.A1E(eziA0G, "platform_trust_token", (String) obj2, str3, mapUnmodifiableMap);
                interfaceC76663fkA00 = InterfaceC50832Of0.A00(eziA0G, c49412NnfA00.A01, c49412NnfA00);
                if (NOo.A03(FbInjector.A00())) {
                    BlueFBPayGatingProvider.A00(FbInjector.A00());
                    C24750yX.A0I(interfaceC76663fkA00, C0RG.A00);
                    interfaceC76663fkA00.setOverrideRequestURL(EnumC84823wx.A08);
                }
                c95224d5A00 = NCU.A00();
                i = 6;
                break;
            case 1:
                C7S5 c7s52 = n2k.A00;
                c0ty = (C0TY) c82663sU.A01;
                C46905MVr c46905MVr = (C46905MVr) this.A01;
                String str4 = this.A02;
                Object obj3 = c82663sU.A00;
                C06D.A02(obj3);
                Map mapUnmodifiableMap2 = Collections.unmodifiableMap(c46905MVr.A07);
                String strA0l2 = AbstractC44814L6t.A0l(c7s52);
                EZI eziA0G2 = AbstractC44815L6u.A0G(96);
                eziA0G2.A0A("format_type", "NUM_4_DIGITS");
                eziA0G2.A0A("logging_id", AbstractC104534v3.A03(mapUnmodifiableMap2));
                eziA0G2.A0A("actor_id", strA0l2);
                eziA0G2.A0A("platform_trust_token", (String) obj3);
                AbstractC44813L6s.A11(eziA0G2, str4);
                try {
                    Object objA0n = AbstractC93754aD.A0n(N5L.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebookpay.auth.graphql.FBPayCreatePINMutation.BuilderForInput");
                    C49413Nng c49413Nng = (C49413Nng) objA0n;
                    interfaceC76663fkA00 = InterfaceC50832Of0.A00(eziA0G2, c49413Nng.A01, c49413Nng);
                    if (NOo.A03(FbInjector.A00())) {
                        BlueFBPayGatingProvider.A00(FbInjector.A00());
                        C24750yX.A0I(interfaceC76663fkA00, C0RG.A00);
                        interfaceC76663fkA00.setOverrideRequestURL(EnumC84823wx.A08);
                    }
                    c95224d5A00 = NCU.A00();
                    i = 2;
                    break;
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e);
                    }
                    throw e;
                }
            case 2:
                C7S5 c7s53 = n2k.A00;
                C0TY c0ty2 = (C0TY) c82663sU.A01;
                C46905MVr c46905MVr2 = (C46905MVr) this.A01;
                String str5 = c46905MVr2.A03;
                String str6 = this.A02;
                Object obj4 = c82663sU.A00;
                C06D.A02(obj4);
                String str7 = (String) obj4;
                Map mapUnmodifiableMap3 = Collections.unmodifiableMap(c46905MVr2.A07);
                String strA0l3 = AbstractC44814L6t.A0l(c7s53);
                L7T l7t = new L7T(c7s53, 11);
                if (strA0l3.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                    EZI eziA0G3 = AbstractC44815L6u.A0G(92);
                    AbstractC44813L6s.A11(eziA0G3, str6);
                    eziA0G3.A0A("platform_trust_token", str7);
                    if (!TextUtils.isEmpty(str5)) {
                        eziA0G3.A0A("payment_account_id", str5);
                    }
                    try {
                        Object objA0n2 = AbstractC93754aD.A0n(N5I.class);
                        C24750yX.A0K(objA0n2, "null cannot be cast to non-null type com.facebookpay.ptt.graphql.FBPayAuthFactorLoggedOutVerificationMutation.BuilderForData");
                        C49411Nne c49411Nne = (C49411Nne) objA0n2;
                        c49411Nne.A01.A01(eziA0G3, "data");
                        interfaceC89604FxA00 = C49411Nne.A00(c49411Nne);
                        c95224d5A002 = NCU.A00();
                        i2 = 9;
                    } catch (Exception e2) {
                        if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                            throw AnonymousClass001.A0U(e2);
                        }
                        throw e2;
                    }
                } else {
                    EZI eziA0G4 = AbstractC44815L6u.A0G(93);
                    eziA0G4.A0A("logging_id", AbstractC104534v3.A03(mapUnmodifiableMap3));
                    AbstractC44813L6s.A11(eziA0G4, str6);
                    eziA0G4.A0A("platform_trust_token", str7);
                    C24750yX.A0G(mapUnmodifiableMap3, 0);
                    if (mapUnmodifiableMap3.containsKey("logger_data")) {
                        FBPayLoggerData fBPayLoggerData = (FBPayLoggerData) mapUnmodifiableMap3.get("logger_data");
                        if (fBPayLoggerData == null) {
                            throw AnonymousClass001.A0O();
                        }
                        str = fBPayLoggerData.A04;
                        if (str == null || str.length() == 0) {
                        }
                        eziA0G4.A0A("product_id", str);
                        if (mapUnmodifiableMap3.containsKey("logger_data")) {
                        }
                    } else {
                        str = null;
                        eziA0G4.A0A("product_id", str);
                        if (mapUnmodifiableMap3.containsKey("logger_data")) {
                            FBPayLoggerData fBPayLoggerData2 = (FBPayLoggerData) mapUnmodifiableMap3.get("logger_data");
                            if (fBPayLoggerData2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            str2 = fBPayLoggerData2.A05;
                            if (str2 == null || str2.length() == 0) {
                            }
                            eziA0G4.A0A("receiver_id", str2);
                            eziA0G4.A0A("actor_id", strA0l3);
                            if (!TextUtils.isEmpty(str5)) {
                            }
                            Object objA0n3 = AbstractC93754aD.A0n(N5R.class);
                            C24750yX.A0K(objA0n3, "null cannot be cast to non-null type com.facebookpay.auth.graphql.FBPayVerifyFactorMutation.BuilderForInput");
                            C49419Nnm c49419Nnm = (C49419Nnm) objA0n3;
                            interfaceC89604FxA00 = InterfaceC50832Of0.A00(eziA0G4, c49419Nnm.A01, c49419Nnm);
                            c95224d5A002 = NCU.A00();
                            i2 = 8;
                        } else {
                            str2 = null;
                            eziA0G4.A0A("receiver_id", str2);
                            eziA0G4.A0A("actor_id", strA0l3);
                            if (!TextUtils.isEmpty(str5)) {
                                eziA0G4.A0A("target_account_id", str5);
                            }
                            try {
                                Object objA0n32 = AbstractC93754aD.A0n(N5R.class);
                                C24750yX.A0K(objA0n32, "null cannot be cast to non-null type com.facebookpay.auth.graphql.FBPayVerifyFactorMutation.BuilderForInput");
                                C49419Nnm c49419Nnm2 = (C49419Nnm) objA0n32;
                                interfaceC89604FxA00 = InterfaceC50832Of0.A00(eziA0G4, c49419Nnm2.A01, c49419Nnm2);
                                c95224d5A002 = NCU.A00();
                                i2 = 8;
                            } catch (Exception e3) {
                                if ((e3 instanceof ClassNotFoundException) || (e3 instanceof IllegalAccessException) || (e3 instanceof InstantiationException) || (e3 instanceof InvocationTargetException) || (e3 instanceof NoSuchMethodException)) {
                                    throw AnonymousClass001.A0U(e3);
                                }
                                throw e3;
                            }
                        }
                    }
                }
                return M7R.A00(c0ty2, c95224d5A002, interfaceC89604FxA00, new O44(i2), l7t);
            case 3:
                C7S5 c7s54 = n2k.A00;
                c0ty = (C0TY) c82663sU.A01;
                C46905MVr c46905MVr3 = (C46905MVr) this.A01;
                String str8 = this.A02;
                String str9 = (String) c82663sU.A00;
                Map mapUnmodifiableMap4 = Collections.unmodifiableMap(c46905MVr3.A07);
                String strA0l4 = AbstractC44814L6t.A0l(c7s54);
                try {
                    Object objA0n4 = AbstractC93754aD.A0n(N5O.class);
                    C24750yX.A0K(objA0n4, "null cannot be cast to non-null type com.facebookpay.auth.graphql.FBPayEnablePINMutation.BuilderForInput");
                    C49416Nnj c49416Nnj = (C49416Nnj) objA0n4;
                    EZI eziA0G5 = AbstractC44815L6u.A0G(99);
                    eziA0G5.A0A("actor_id", strA0l4);
                    AbstractC44815L6u.A1E(eziA0G5, "platform_trust_token", str9, str8, mapUnmodifiableMap4);
                    interfaceC76663fkA00 = InterfaceC50832Of0.A00(eziA0G5, c49416Nnj.A01, c49416Nnj);
                    c95224d5A00 = NCU.A00();
                    i = 3;
                    break;
                } catch (Exception e4) {
                    if ((e4 instanceof ClassNotFoundException) || (e4 instanceof IllegalAccessException) || (e4 instanceof InstantiationException) || (e4 instanceof InvocationTargetException) || (e4 instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e4);
                    }
                    throw e4;
                }
            default:
                C7S5 c7s55 = n2k.A00;
                c0ty = (C0TY) c82663sU.A01;
                C46905MVr c46905MVr4 = (C46905MVr) this.A01;
                String str10 = this.A02;
                String str11 = (String) c82663sU.A00;
                Map mapUnmodifiableMap5 = Collections.unmodifiableMap(c46905MVr4.A07);
                String strA0l5 = AbstractC44814L6t.A0l(c7s55);
                try {
                    Object objA0n5 = AbstractC93754aD.A0n(N5N.class);
                    C24750yX.A0K(objA0n5, "null cannot be cast to non-null type com.facebookpay.auth.graphql.FBPayDisablePINMutation.BuilderForInput");
                    C49415Nni c49415Nni = (C49415Nni) objA0n5;
                    EZI eziA0G6 = AbstractC44815L6u.A0G(98);
                    eziA0G6.A0A("actor_id", strA0l5);
                    AbstractC44815L6u.A1E(eziA0G6, "platform_trust_token", str11, str10, mapUnmodifiableMap5);
                    interfaceC76663fkA00 = InterfaceC50832Of0.A00(eziA0G6, c49415Nni.A01, c49415Nni);
                    c95224d5A00 = NCU.A00();
                    i = 4;
                    break;
                } catch (Exception e5) {
                    if ((e5 instanceof ClassNotFoundException) || (e5 instanceof IllegalAccessException) || (e5 instanceof InstantiationException) || (e5 instanceof InvocationTargetException) || (e5 instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e5);
                    }
                    throw e5;
                }
        }
        return M7R.A00(c0ty, c95224d5A00, interfaceC76663fkA00, new O44(i), Functions$IdentityFunction.INSTANCE);
    }
}
