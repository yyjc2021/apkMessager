package p000X;

import android.os.Bundle;
import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.OHy */
/* loaded from: classes9.dex */
public final class C50238OHy implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3033$t;
    public final Object A00;

    public C50238OHy(Object obj, int i) {
        this.f3033$t = i;
        this.A00 = obj;
    }

    public static LiveData A00(LiveData liveData, Object obj, int i) {
        return Transformations.map(liveData, new C50238OHy(obj, i));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.L7o, int] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oCiQ;
        ArrayList arrayListA0t;
        OKA oka;
        Bundle bundle;
        Bundle bundle2;
        NPO npo;
        Object obj2;
        MPZ mpz;
        Object obj3;
        ?? r0 = this.f3033$t;
        try {
            switch (r0) {
                case 0:
                    Function1 function1 = (Function1) this.A00;
                    InterfaceC44831L7o interfaceC44831L7o = (InterfaceC44831L7o) obj;
                    C24750yX.A0G(interfaceC44831L7o, 1);
                    C48905Nd6 c48905Nd6 = new C48905Nd6();
                    c48905Nd6.A00 = interfaceC44831L7o;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(c48905Nd6);
                    return C0Es.A00;
                case 1:
                    AbstractC22352AkD.A1R(this.A00);
                    return C0Es.A00;
                case 2:
                    Pair pair = (Pair) obj;
                    return Transformations.map(((C45046LLo) this.A00).A00((C46754MOi) pair.first), new C50239OHz(pair, this, 3));
                case 3:
                    FY1 fy1 = (FY1) this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ(" \n      SELECT * FROM threads\n      LEFT JOIN ranking_scores ON threads.key = ranking_scores.contact_id\n      WHERE ranking_scores.score > 0\n      ");
                    int iA00 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "key");
                    int iA002 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, DevicePkeKeypairStoreImplKt.PRIVATE_KEY_JSON_KEY);
                    int iA003 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "type");
                    int iA004 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "name");
                    int iA005 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "default_name");
                    int iA006 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "secondary_default_name");
                    int iA007 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "default_name_without_nickname");
                    int iA008 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_urls");
                    int iA009 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_activity_timestamp");
                    int iA0010 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_id");
                    int iA0011 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "score");
                    int iA0012 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "odml_score");
                    int iA0013 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_type");
                    arrayListA0t = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        long j = interfaceC44831L7oCiQ.getLong(iA00);
                        List listA00 = null;
                        Long lValueOf = interfaceC44831L7oCiQ.isNull(iA002) ? null : Long.valueOf(interfaceC44831L7oCiQ.getLong(iA002));
                        int iA0014 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA003);
                        String strBIV = interfaceC44831L7oCiQ.BIV(iA004);
                        String strBIV2 = interfaceC44831L7oCiQ.isNull(iA005) ? null : interfaceC44831L7oCiQ.BIV(iA005);
                        String strBIV3 = interfaceC44831L7oCiQ.isNull(iA006) ? null : interfaceC44831L7oCiQ.BIV(iA006);
                        String strBIV4 = interfaceC44831L7oCiQ.isNull(iA007) ? null : interfaceC44831L7oCiQ.BIV(iA007);
                        String strBIV5 = interfaceC44831L7oCiQ.isNull(iA008) ? null : interfaceC44831L7oCiQ.BIV(iA008);
                        if (strBIV5 != null) {
                            listA00 = C32432FJz.A00(fy1, strBIV5);
                        }
                        AbstractC44812L6r.A1U(new C31754Es1(lValueOf, strBIV, strBIV2, strBIV3, strBIV4, listA00, iA0014, j, interfaceC44831L7oCiQ.getLong(iA009)), InterfaceC44831L7o.A01(interfaceC44831L7oCiQ, iA0010, iA0011, iA0012, iA0013), arrayListA0t, 33);
                    }
                    interfaceC44831L7oCiQ.close();
                    return arrayListA0t;
                case 4:
                    FY1 fy12 = (FY1) this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ(" \n      SELECT * FROM threads\n      LEFT JOIN ranking_scores ON threads.key = ranking_scores.contact_id\n      WHERE ranking_scores.odml_score > 0\n      ");
                    int iA0015 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "key");
                    int iA0016 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, DevicePkeKeypairStoreImplKt.PRIVATE_KEY_JSON_KEY);
                    int iA0017 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "type");
                    int iA0018 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "name");
                    int iA0019 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "default_name");
                    int iA0020 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "secondary_default_name");
                    int iA0021 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "default_name_without_nickname");
                    int iA0022 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_urls");
                    int iA0023 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_activity_timestamp");
                    int iA0024 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_id");
                    int iA0025 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "score");
                    int iA0026 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "odml_score");
                    int iA0027 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_type");
                    arrayListA0t = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        long j2 = interfaceC44831L7oCiQ.getLong(iA0015);
                        List listA002 = null;
                        Long lValueOf2 = interfaceC44831L7oCiQ.isNull(iA0016) ? null : Long.valueOf(interfaceC44831L7oCiQ.getLong(iA0016));
                        int iA0028 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0017);
                        String strBIV6 = interfaceC44831L7oCiQ.BIV(iA0018);
                        String strBIV7 = interfaceC44831L7oCiQ.isNull(iA0019) ? null : interfaceC44831L7oCiQ.BIV(iA0019);
                        String strBIV8 = interfaceC44831L7oCiQ.isNull(iA0020) ? null : interfaceC44831L7oCiQ.BIV(iA0020);
                        String strBIV9 = interfaceC44831L7oCiQ.isNull(iA0021) ? null : interfaceC44831L7oCiQ.BIV(iA0021);
                        String strBIV10 = interfaceC44831L7oCiQ.isNull(iA0022) ? null : interfaceC44831L7oCiQ.BIV(iA0022);
                        if (strBIV10 != null) {
                            listA002 = C32432FJz.A00(fy12, strBIV10);
                        }
                        AbstractC44812L6r.A1U(new C31754Es1(lValueOf2, strBIV6, strBIV7, strBIV8, strBIV9, listA002, iA0028, j2, interfaceC44831L7oCiQ.getLong(iA0023)), InterfaceC44831L7o.A01(interfaceC44831L7oCiQ, iA0024, iA0025, iA0026, iA0027), arrayListA0t, 33);
                    }
                    interfaceC44831L7oCiQ.close();
                    return arrayListA0t;
                case 5:
                    NPO npo2 = (NPO) obj;
                    int iA04 = ((LLs) this.A00).A00.A04(15);
                    if (iA04 != 0) {
                        oka = new OKA();
                        oka.code = iA04;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        if (!NPO.A07(npo2)) {
                            return NPO.A00(npo2, null);
                        }
                        Object obj4 = npo2.A01;
                        if (obj4 != null && !((List) obj4).isEmpty()) {
                            Object obj5 = npo2.A01;
                            C06D.A02(obj5);
                            return NPO.A02(C18N.A0p((List) obj5));
                        }
                        oka = new OKA();
                        oka.code = 100;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    return NPO.A03(null, oka);
                case 6:
                    MTW mtw = (MTW) obj;
                    return AbstractC46994MZq.A00(mtw.A02, mtw.A00, null, mtw.A03, 15, true);
                case 7:
                    LLr lLr = (LLr) this.A00;
                    return lLr.A07.A02((C46905MVr) obj, AbstractC44810L6p.A0h(lLr.A01, "PAYMENT_TYPE"));
                case 8:
                    C46905MVr c46905MVr = (C46905MVr) obj;
                    LLt lLt = (LLt) this.A00;
                    if (!LLt.A00(lLt) || (((bundle = lLt.A01) == null || !bundle.getBoolean("AUTH_FLOW_UTIL_PIN_FORGOT")) && ((bundle2 = lLt.A01) == null || !bundle2.getBoolean("AUTH_FLOW_UTIL_PIN_LOCKED")))) {
                        boolean zA00 = LLt.A00(lLt);
                        N2K n2k = lLt.A07;
                        String strA0h = AbstractC44810L6p.A0h(lLt.A01, "PAYMENT_TYPE");
                        return zA00 ? Transformations.map(NHU.A00(new C48859NcG(n2k, c46905MVr, strA0h, 1), n2k, n2k.A03, c46905MVr), new C50239OHz(c46905MVr, n2k, 9)) : n2k.A02(c46905MVr, strA0h);
                    }
                    N2K n2k2 = lLt.A07;
                    String strA0h2 = AbstractC44810L6p.A0h(lLt.A01, "PAYMENT_TYPE");
                    String strA0h3 = AbstractC44810L6p.A0h(lLt.A01, "AUTH_FLOW_UTIL_PASSWORD_ENTERED");
                    String str = lLt.A0A;
                    C06D.A02(str);
                    NCU ncu = n2k2.A03;
                    C48862NcJ c48862NcJ = new C48862NcJ(n2k2, c46905MVr, strA0h2, strA0h3, str);
                    N0O n0o = n2k2.A02;
                    NOo nOo = n2k2.A01;
                    C18Q.A0J(0, ncu, n0o, c46905MVr, nOo);
                    M7T m7t = new M7T(c48862NcJ, nOo, n0o, ncu, c46905MVr);
                    NKp.A03(m7t);
                    C45036LLe c45036LLe = ((NKp) m7t).A03;
                    N2K.A00(c45036LLe, n0o);
                    return c45036LLe;
                case 9:
                    npo = (NPO) obj;
                    obj2 = null;
                    if (!NPO.A07(npo)) {
                        if (!NPO.A05(npo)) {
                            if (!NPO.A06(npo)) {
                                throw AnonymousClass001.A0T("not possible");
                            }
                            return NPO.A01(obj2);
                        }
                        return NPO.A03(obj2, npo.A02);
                    }
                    return NPO.A02(obj2);
                case 10:
                    npo = (NPO) obj;
                    obj2 = null;
                    if (!NPO.A07(npo)) {
                        if (!NPO.A05(npo)) {
                            if (!NPO.A06(npo)) {
                                throw AnonymousClass001.A0T("not possible");
                            }
                            return NPO.A01(obj2);
                        }
                        return NPO.A03(obj2, npo.A02);
                    }
                    return NPO.A02(obj2);
                case 11:
                    NPO npo3 = (NPO) obj;
                    Object obj6 = npo3.A01;
                    if (obj6 != null) {
                        mpz = new MPZ();
                        mpz.A00 = (String) obj6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        mpz = null;
                    }
                    return NPO.A00(npo3, mpz);
                case 12:
                    NPO npo4 = (NPO) obj;
                    return NPO.A00(npo4, Boolean.valueOf(AnonymousClass001.A1S(npo4.A01)));
                case 13:
                    NPO npo5 = (NPO) obj;
                    if (!NPO.A07(npo5)) {
                        return NPO.A05(npo5) ? NPO.A03(C18N.A0g(), npo5.A02) : NPO.A01(Boolean.FALSE);
                    }
                    Object obj7 = npo5.A01;
                    C06D.A02(obj7);
                    return NPO.A02(Boolean.valueOf("ACTIVE".equalsIgnoreCase(((MPZ) obj7).A00)));
                default:
                    NPO npo6 = (NPO) obj;
                    Object obj8 = npo6.A01;
                    if (obj8 != null) {
                        obj3 = ((C82663sU) obj8).A00;
                        C06D.A02(obj3);
                    } else {
                        obj3 = null;
                    }
                    return NPO.A00(npo6, obj3);
            }
        } catch (Throwable th) {
            r0.close();
            throw th;
        }
    }
}
