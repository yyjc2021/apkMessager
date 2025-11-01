package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.scripting.ScriptingPackageMetadata;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nn4 */
/* loaded from: classes9.dex */
public final class C49380Nn4 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2890$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C49380Nn4(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f2890$t = i;
        this.A02 = obj;
        this.A03 = str;
        this.A00 = obj2;
        this.A01 = obj3;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        InterfaceC50789OeJ interfaceC50789OeJAZc;
        QuickPerformanceLogger quickPerformanceLogger;
        Object obj;
        Object obj2;
        C99014ju c99014ju;
        Object obj3;
        Object obj4;
        switch (this.f2890$t) {
            case 0:
                try {
                    Ni4 ni4 = (Ni4) this.A02;
                    if (interfaceC50532OXf == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str = this.A03;
                    Object objBAr = interfaceC50532OXf.BAr();
                    InterfaceC50685Ocd interfaceC50685Ocd = (InterfaceC50685Ocd) objBAr;
                    if (interfaceC50685Ocd == null || interfaceC50685Ocd.AZa() == null) {
                        throw AnonymousClass001.A0P("server response is null");
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C24750yX.A0F(objBAr);
                    InterfaceC50684Occ interfaceC50684OccAZa = interfaceC50685Ocd.AZa();
                    C24750yX.A0F(interfaceC50684OccAZa);
                    C4GG c4ggA0e = C18N.A0e(interfaceC50684OccAZa.Abo());
                    while (c4ggA0e.hasNext()) {
                        InterfaceC50785OeF interfaceC50785OeF = (InterfaceC50785OeF) c4ggA0e.next();
                        if (interfaceC50785OeF.Abk() == null || interfaceC50785OeF.AbO() == null) {
                            throw C18O.A0W("block id/metadata is null. requested id:", str);
                        }
                        InterfaceC50683Ocb interfaceC50683OcbAbO = interfaceC50785OeF.AbO();
                        C24750yX.A0F(interfaceC50683OcbAbO);
                        InterfaceC50784OeE interfaceC50784OeEA9X = interfaceC50683OcbAbO.A9X();
                        if (interfaceC50784OeEA9X.getId() == null || interfaceC50784OeEA9X.B48() == null) {
                            throw C18O.A0W("bestInstance fragment is missing critical data. block id:", interfaceC50785OeF.Abk());
                        }
                        InterfaceC50815Oej interfaceC50815OejB48 = interfaceC50784OeEA9X.B48();
                        C24750yX.A0F(interfaceC50815OejB48);
                        if (interfaceC50815OejB48.Ad3() == null || interfaceC50815OejB48.Afe() == null || interfaceC50815OejB48.getUri() == null) {
                            throw C18O.A0W("bestInstance asset fragment is missing critical data. instance id:", interfaceC50784OeEA9X.getId());
                        }
                        String strAbk = interfaceC50785OeF.Abk();
                        C24750yX.A0F(strAbk);
                        C24750yX.A0F(interfaceC50784OeEA9X.getId());
                        String strAd3 = interfaceC50815OejB48.Ad3();
                        C24750yX.A0F(strAd3);
                        String uri = interfaceC50815OejB48.getUri();
                        C24750yX.A0F(uri);
                        MIV mivAfe = interfaceC50815OejB48.Afe();
                        C24750yX.A0F(mivAfe);
                        String strName = mivAfe.name();
                        interfaceC50815OejB48.AyF();
                        interfaceC50815OejB48.Aoo();
                        C18Q.A0J(0, strAbk, strAd3, uri, strName);
                        MTR mtr = new MTR();
                        mtr.A02 = strAbk;
                        mtr.A00 = strAd3;
                        mtr.A03 = uri;
                        mtr.A01 = strName;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) mtr);
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    if (immutableListA01.isEmpty()) {
                        ((Function1) this.A01).invoke(AnonymousClass001.A0P("server responds with empty blockv5 metadata"));
                        return;
                    } else {
                        ni4.A03.put(str, immutableListA01.get(0));
                        ((C48244Mxn) this.A00).A00((MTR) AbstractC93744aC.A0g(immutableListA01, 0));
                        return;
                    }
                } catch (IllegalStateException e) {
                    AbstractC22352AkD.A1V(this.A01, e);
                    return;
                }
            case 1:
                InterfaceC50698Ocq interfaceC50698Ocq = (InterfaceC50698Ocq) interfaceC50532OXf.BAr();
                if (interfaceC50698Ocq == null || (interfaceC50789OeJAZc = interfaceC50698Ocq.AZc()) == null) {
                    ((Function1) this.A01).invoke(AnonymousClass001.A0P("Graphql result is null."));
                    return;
                }
                Function1 function1 = (Function1) this.A01;
                String str2 = this.A03;
                NiT niT = (NiT) this.A02;
                C47679MmP c47679MmP = (C47679MmP) this.A00;
                String strAeG = interfaceC50789OeJAZc.AeG();
                if (strAeG == null) {
                    function1.invoke(AnonymousClass001.A0P("Graphql result CdnUri is null."));
                    return;
                }
                ScriptingPackageMetadata scriptingPackageMetadata = new ScriptingPackageMetadata(str2, interfaceC50789OeJAZc.BB2(), strAeG);
                niT.A02.put(str2, scriptingPackageMetadata);
                c47679MmP.A00.onSuccess(scriptingPackageMetadata);
                return;
            case 2:
                C99024jv c99024jv = (C99024jv) this.A02;
                String strA0t = null;
                if (!C24750yX.areEqual((interfaceC50532OXf == null || (obj3 = (InterfaceC50657OcB) interfaceC50532OXf.BAr()) == null || (obj4 = (InterfaceC50656OcA) ((HT4) obj3).A0L(1179378443, C45921LmT.class, 1933330394)) == null) ? null : ((HT4) obj4).A0t(-892481550), "TokenNotFound")) {
                    if (interfaceC50532OXf != null && (obj = (InterfaceC50657OcB) interfaceC50532OXf.BAr()) != null) {
                        HT4 ht4 = (HT4) obj;
                        Object obj5 = (InterfaceC50656OcA) ht4.A0L(1179378443, C45921LmT.class, 1933330394);
                        if (obj5 != null && (obj2 = (InterfaceC50655Oc9) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x((HT4) obj5, C45920LmS.class, 817386800, 304163958))) != null) {
                            QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) this.A01;
                            C0CN c0cn = (C0CN) this.A00;
                            if (quickPerformanceLogger2 != null) {
                                HT4 ht42 = (HT4) obj2;
                                quickPerformanceLogger2.markerAnnotate(c0cn.element, AbstractC76793hO.A00(42), ht42.A0t(2077230558));
                                quickPerformanceLogger2.markerAnnotate(c0cn.element, "error_message", ht42.A0t(-1938755376));
                                quickPerformanceLogger2.markerAnnotate(c0cn.element, TraceFieldType.ErrorCode, ht42.A0t(1635686852));
                            }
                        }
                        Object obj6 = (InterfaceC50656OcA) ht4.A0L(1179378443, C45921LmT.class, 1933330394);
                        if (obj6 != null) {
                            strA0t = ((HT4) obj6).A0t(-892481550);
                        }
                    }
                    if (!C24750yX.areEqual(strA0t, "Success") || (quickPerformanceLogger = (QuickPerformanceLogger) this.A01) == null) {
                        return;
                    }
                    quickPerformanceLogger.markerPoint(((C0CN) this.A00).element, "initiate_pushability_check_mutation_success");
                    return;
                }
                QuickPerformanceLogger quickPerformanceLogger3 = (QuickPerformanceLogger) this.A01;
                if (quickPerformanceLogger3 != null) {
                    quickPerformanceLogger3.markerAnnotate(((C0CN) this.A00).element, "error_message", "Token not found for app/device/user by pushability healthcheck mutation");
                }
                String str3 = this.A03;
                if (!C24750yX.areEqual(str3, "FCM")) {
                    C24750yX.areEqual(str3, "FBNS");
                } else if (c99024jv.A03.BDu() && (c99014ju = c99024jv.A02) != null) {
                    QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                    if (qPLInstance != null) {
                        qPLInstance.markerAnnotate(875301323, "preferences_selector_token_empty_before", AnonymousClass001.A1O(AbstractC44810L6p.A01(c99014ju.A04.A02())));
                        C32171Yi c32171Yi = c99014ju.A03;
                        qPLInstance.markerAnnotate(875301323, "is_registered_with_fb_server_before", c32171Yi.A0D());
                        qPLInstance.markerAnnotate(875301323, "last_registration_time_before", c32171Yi.A01());
                    }
                    C4FF c4ff = (C4FF) C273418w.A0D(c99014ju.A02);
                    FbUserSession fbUserSession = c99014ju.A00;
                    boolean zBn1 = c4ff.Bn1(fbUserSession, "Failed pushability healthcheck");
                    if (qPLInstance != null) {
                        qPLInstance.markerAnnotate(875301323, "should_retry_obtain_token", zBn1);
                    }
                    ((C5JA) C273418w.A0D(c99014ju.A01)).A09(fbUserSession, new NyJ(), EnumC32161Yh.FCM);
                    if (qPLInstance != null) {
                        C32171Yi c32171Yi2 = c99014ju.A03;
                        qPLInstance.markerAnnotate(875301323, "is_registered_with_fb_server_after", c32171Yi2.A0D());
                        qPLInstance.markerAnnotate(875301323, "last_registration_time_after ", c32171Yi2.A01());
                        qPLInstance.markerAnnotate(875301323, "preferences_selector_token_empty_after", AbstractC44810L6p.A01(c99014ju.A04.A02()) == 0);
                    }
                }
                if (quickPerformanceLogger3 != null) {
                    quickPerformanceLogger3.markerEnd(((C0CN) this.A00).element, (short) 3);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
