package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TyH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59825TyH implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3438$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C59825TyH(Object obj, Object obj2, String str, int i) {
        this.f3438$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C101854pJ c101854pJA00;
        switch (this.f3438$t) {
            case 0:
                C48924NdQ c48924NdQ = (C48924NdQ) this.A00;
                String str = this.A02;
                Sf1 sf1 = (Sf1) this.A01;
                InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
                InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(str);
                try {
                    sf1.A01.invoke(interfaceC44831L7oCiQ);
                    C24750yX.A0G(interfaceC44831L7oCiQ, 0);
                    int iA00 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "id");
                    int iA002 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "state");
                    int iA003 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "output");
                    int iA004 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "initial_delay");
                    int iA005 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "interval_duration");
                    int iA006 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "flex_duration");
                    int iA007 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "run_attempt_count");
                    int iA008 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "backoff_policy");
                    int iA009 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "backoff_delay_duration");
                    int iA0010 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "last_enqueue_time");
                    int iA0011 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "period_count");
                    int iA0012 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "generation");
                    int iA0013 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "next_schedule_time_override");
                    int iA0014 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "stop_reason");
                    int iA0015 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "required_network_type");
                    int iA0016 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "required_network_request");
                    int iA0017 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "requires_charging");
                    int iA0018 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "requires_device_idle");
                    int iA0019 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "requires_battery_not_low");
                    int iA0020 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "requires_storage_not_low");
                    int iA0021 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "trigger_content_update_delay");
                    int iA0022 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "trigger_max_content_delay");
                    int iA0023 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "content_uri_triggers");
                    C06A c06a = new C06A(0);
                    C06A c06a2 = new C06A(0);
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV = interfaceC44831L7oCiQ.BIV(iA00);
                        if (!c06a.containsKey(strBIV)) {
                            c06a.put(strBIV, AnonymousClass001.A0t());
                        }
                        String strBIV2 = interfaceC44831L7oCiQ.BIV(iA00);
                        if (!c06a2.containsKey(strBIV2)) {
                            c06a2.put(strBIV2, AnonymousClass001.A0t());
                        }
                    }
                    interfaceC44831L7oCiQ.reset();
                    C48924NdQ.A01(c06a, interfaceC50857OfT, c48924NdQ);
                    C48924NdQ.A00(c06a2, interfaceC50857OfT, c48924NdQ);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV3 = iA00 == -1 ? null : interfaceC44831L7oCiQ.BIV(iA00);
                        EnumC101844pI enumC101844pIA02 = iA002 == -1 ? null : AbstractC103324sN.A02(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA002));
                        if (iA003 == -1) {
                            c101854pJA00 = null;
                        } else {
                            byte[] blob = interfaceC44831L7oCiQ.getBlob(iA003);
                            C101854pJ c101854pJ = C101854pJ.A01;
                            c101854pJA00 = AbstractC101874pL.A00(blob);
                        }
                        long j = iA004 == -1 ? 0L : interfaceC44831L7oCiQ.getLong(iA004);
                        long j2 = iA005 == -1 ? 0L : interfaceC44831L7oCiQ.getLong(iA005);
                        long j3 = iA006 == -1 ? 0L : interfaceC44831L7oCiQ.getLong(iA006);
                        int iA0024 = iA007 == -1 ? 0 : InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA007);
                        Integer numA04 = iA008 == -1 ? null : AbstractC103324sN.A04(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA008));
                        long j4 = iA009 == -1 ? 0L : interfaceC44831L7oCiQ.getLong(iA009);
                        long j5 = iA0010 == -1 ? 0L : interfaceC44831L7oCiQ.getLong(iA0010);
                        int iA0025 = iA0011 == -1 ? 0 : InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0011);
                        int iA0026 = iA0012 == -1 ? 0 : InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0012);
                        long j6 = iA0013 == -1 ? 0L : interfaceC44831L7oCiQ.getLong(iA0013);
                        int iA0027 = iA0014 == -1 ? 0 : InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0014);
                        Integer numA05 = iA0015 == -1 ? null : AbstractC103324sN.A05(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0015));
                        C101794pD c101794pDA03 = iA0016 == -1 ? null : AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA0016));
                        boolean zA1N = iA0017 == -1 ? false : AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0017));
                        boolean zA1N2 = iA0018 == -1 ? false : AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0018));
                        boolean zA1N3 = iA0019 == -1 ? false : AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0019));
                        boolean zA1N4 = iA0020 == -1 ? false : AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0020));
                        arrayListA0t.add(new C123905sP(new C101884pM(c101794pDA03, numA05, iA0023 == -1 ? null : AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA0023)), iA0021 == -1 ? 0L : interfaceC44831L7oCiQ.getLong(iA0021), iA0022 != -1 ? interfaceC44831L7oCiQ.getLong(iA0022) : 0L, zA1N, zA1N2, zA1N3, zA1N4), c101854pJA00, enumC101844pIA02, numA04, strBIV3, (ArrayList) c06a.get(interfaceC44831L7oCiQ.BIV(iA00)), (ArrayList) c06a2.get(interfaceC44831L7oCiQ.BIV(iA00)), iA0024, iA0025, iA0026, iA0027, j, j2, j3, j4, j5, j6));
                    }
                    return arrayListA0t;
                } finally {
                    interfaceC44831L7oCiQ.close();
                }
            case 1:
                C42039JuN c42039JuN = (C42039JuN) this.A00;
                String str2 = this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C41878Jqy c41878Jqy = (C41878Jqy) c42039JuN.A0A.get();
                C28051Cd c28051CdA00 = C41878Jqy.A00(str2);
                if (c28051CdA00 != null) {
                    C48c c48cA0V = C18P.A0V(c41878Jqy.A01);
                    c48cA0V.CkB(c28051CdA00, 0L);
                    c48cA0V.commit();
                }
                C39293IlR c39293IlRA00 = C42039JuN.A00(c42039JuN, "on_click_banner_dismiss", null);
                C42039JuN.A04(fbUserSession, c42039JuN, c39293IlRA00, "on_click_banner_dismiss", null);
                C42039JuN.A0A(c42039JuN, c39293IlRA00, "end_on_click_banner_dismiss");
                return null;
            default:
                F3U f3u = (F3U) this.A00;
                String str3 = this.A02;
                G65 g65 = (G65) this.A01;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) obj);
                f3u.A05(g65, immutableListCopyOf, str3);
                f3u.A03.get();
                if (C18N.A1X(C1CO.A05(f3u.A00), 72341615931104568L)) {
                    f3u.A06(g65, immutableListCopyOf, str3);
                }
                if (!F3U.A02(f3u, str3)) {
                    return null;
                }
                f3u.A04(g65, immutableListCopyOf, str3);
                return null;
        }
    }
}
