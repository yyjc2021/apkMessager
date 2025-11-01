package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DxQ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1542$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DxQ(int i, Object obj, Object obj2, Object obj3, boolean z, boolean z2) {
        super(1);
        this.f1542$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
        this.A04 = z;
        this.A03 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x018e  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C74E c74e;
        String str;
        String str2;
        String str3;
        C18510mM c18510mM;
        C18610mX c18610mXA09;
        C18510mM c18510mM2;
        C18610mX c18610mXA092;
        C18510mM c18510mM3;
        C18610mX c18610mXA093;
        switch (this.f1542$t) {
            case 0:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C22E c22e = (C22E) this.A02;
                int[] iArr = (int[]) this.A01;
                C22E.A06(c22e, "FETCH_BACKUP_STATUS_GRAPHQL_REQUEST_FAIL", iArr);
                C22E.A05(c22e, "backup_state", "FETCH_BACKUP_STATUS_ERROR", iArr);
                String strA0Z = AbstractC10760Rg.A0Z("GRAPHQL_RESPONSE_ERROR: ", strA0v);
                for (int i : iArr) {
                    C10610Qo c10610QoA00 = C03L.A00(strA0v, AbstractC22352AkD.A0y("error=(.*?),"));
                    if (c10610QoA00 == null || (c18510mM3 = c10610QoA00.A02) == null || (c18610mXA093 = c18510mM3.A09(1)) == null || (str = c18610mXA093.A00) == null) {
                        str = "no type found";
                    }
                    C10610Qo c10610QoA002 = C03L.A00(strA0v, AbstractC22352AkD.A0y("errorDomain=(.*?),"));
                    if (c10610QoA002 == null || (c18510mM2 = c10610QoA002.A02) == null || (c18610mXA092 = c18510mM2.A09(1)) == null || (str2 = c18610mXA092.A00) == null) {
                        str2 = "no domain found";
                    }
                    C10610Qo c10610QoA003 = C03L.A00(strA0v, AbstractC22352AkD.A0y("domainErrorCode=(.*?)\\)"));
                    if (c10610QoA003 == null || (c18510mM = c10610QoA003.A02) == null || (c18610mXA09 = c18510mM.A09(1)) == null || (str3 = c18610mXA09.A00) == null) {
                        str3 = "no domain error found";
                    }
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c22e.A07;
                    lightweightQuickPerformanceLogger.markerAnnotate(i, "error_domain_code", str3);
                    lightweightQuickPerformanceLogger.markerAnnotate(i, AnonymousClass000.A00(69), str2);
                    lightweightQuickPerformanceLogger.markerAnnotate(i, "error_type", str);
                }
                C22I.A01((C22I) this.A00, new C26026COb());
                if (this.A04) {
                    C22E.A06(c22e, "NETWORK_PROBE_STARTED", iArr);
                    C22E.A06(c22e, AbstractC26224CZg.A00() ? "NETWORK_PROBE_SUCCEEDED" : "NETWORK_PROBE_FAILED", iArr);
                    C22E.A06(c22e, "NETWORK_PROBE_ENDED", iArr);
                }
                C22E.A07(c22e, strA0Z, iArr, this.A03);
                return C0Es.A00;
            case 1:
                C0K4 c0k4 = (C0K4) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                C147236tu c147236tuA00 = ((C147236tu) obj).A00((InterfaceC162987ji) C18N.A0q(c0k4));
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A02;
                c147236tuA00.A02(abstractC22421AlL.A04);
                c147236tuA00.A04(abstractC22421AlL.A0o);
                ThreadKey threadKey = abstractC22421AlL.A0a;
                c147236tuA00.A03(threadKey);
                c147236tuA00.A0B = true;
                c147236tuA00.A0F = true;
                if (abstractC22421AlL instanceof C4s) {
                    C4s c4s = (C4s) abstractC22421AlL;
                    HeterogeneousMap heterogeneousMap = c4s.A0N;
                    AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
                    if (threadViewAiBotParamsMetadata != null) {
                        Bundle bundle = c4s.A01;
                        Serializable serializable = bundle != null ? bundle.getSerializable("ai_bot_thread_view_state") : null;
                        if (!(serializable instanceof C74E) || (c74e = (C74E) serializable) == null) {
                            c74e = threadViewAiBotParamsMetadata.A00;
                        }
                    } else {
                        c74e = null;
                    }
                    z = true;
                    if (c74e == null || !c74e.A02()) {
                        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
                        if (threadViewAiBotParamsMetadata2 != null && threadViewAiBotParamsMetadata2.A0P) {
                            z = false;
                        }
                    } else {
                        C273418w.A0G(((AbstractC22421AlL) c4s).A07);
                        if (!C40501pk.A04(c4s.A04)) {
                        }
                    }
                } else {
                    z = abstractC22421AlL.A1D;
                }
                Object objValueOf = Boolean.valueOf(z);
                Object obj2 = objValueOf;
                if (objValueOf != null) {
                    c147236tuA00.A0E = z;
                    c147236tuA00.A01();
                    boolean z2 = this.A03;
                    Object objValueOf2 = Boolean.valueOf(z2);
                    obj2 = objValueOf2;
                    if (objValueOf2 != null) {
                        c147236tuA00.A0C = z2;
                        boolean z3 = abstractC22421AlL.A1E;
                        Object objValueOf3 = Boolean.valueOf(z3);
                        obj2 = objValueOf3;
                        if (objValueOf3 != null) {
                            c147236tuA00.A0J = z3;
                            boolean zA13 = threadKey.A13();
                            boolean z4 = false;
                            if (!zA13) {
                                boolean z5 = C18N.A1X(abstractC22421AlL.A0Q(), 36322589961899148L);
                                Boolean boolValueOf = Boolean.valueOf(z5);
                                obj2 = boolValueOf;
                                if (boolValueOf != null) {
                                    c147236tuA00.A09 = boolValueOf.booleanValue();
                                    if (zA13) {
                                        abstractC22421AlL.A0D();
                                        if (C34781ei.A0F()) {
                                            z4 = true;
                                        }
                                    }
                                    Boolean boolValueOf2 = Boolean.valueOf(z4);
                                    obj2 = boolValueOf2;
                                    if (boolValueOf2 != null) {
                                        c147236tuA00.A0A = boolValueOf2.booleanValue();
                                        int iCsH = abstractC22421AlL.A0Z().A03.CsH(C0RG.A0g);
                                        Object objValueOf4 = Integer.valueOf(iCsH);
                                        obj2 = objValueOf4;
                                        if (objValueOf4 != null) {
                                            c147236tuA00.A00 = iCsH;
                                            Integer numValueOf = Integer.valueOf(threadKey.A19() ? 13 : 1);
                                            obj2 = numValueOf;
                                            if (numValueOf != null) {
                                                c147236tuA00.A01 = numValueOf.intValue();
                                                c147236tuA00.A04 = abstractC22421AlL.A0K();
                                                c147236tuA00.A0G = true;
                                                c147236tuA00.A0D = true;
                                                boolean z6 = this.A04;
                                                Object objValueOf5 = Boolean.valueOf(z6);
                                                obj2 = objValueOf5;
                                                if (objValueOf5 != null) {
                                                    c147236tuA00.A0H = z6;
                                                    c147236tuA00.A08 = AbstractC22421AlL.A04(abstractC22421AlL);
                                                    c147236tuA00.A07 = C147286tz.A00;
                                                    return new C147296u0(c147236tuA00);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            default:
                EnumC39778Iul enumC39778Iul = (EnumC39778Iul) obj;
                C24750yX.A0G(enumC39778Iul, 0);
                return new JYC(enumC39778Iul, (Function0) this.A01, (Function0) this.A02, (Function1) this.A00, this.A04, this.A03);
        }
    }
}
