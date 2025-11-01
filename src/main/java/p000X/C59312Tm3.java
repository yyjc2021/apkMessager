package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tm3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59312Tm3 implements U8a {
    public TRn A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) throws NumberFormatException {
        String strA00;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNY) {
            TRn tRn = this.A00;
            SNY sny = (SNY) abstractC57240SjS;
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) tRn.A00.get(), AbstractC93724aA.A00(344));
            if (c62112rgA0A.isSampled()) {
                FbUserSession fbUserSessionA01 = C1BN.A01();
                tRn.A01.get();
                String strA01 = C30451Nw.A01(fbUserSessionA01) ? sny.A06 : TRn.A01(tRn);
                Integer num = sny.A05;
                c62112rgA0A.A6X("count_all", Long.valueOf(sny.A02));
                c62112rgA0A.A6X("count_error", Long.valueOf(sny.A00));
                c62112rgA0A.A6X(AbstractC93724aA.A00(1084), Long.valueOf(sny.A04));
                c62112rgA0A.A5N("was_state_changed", Boolean.valueOf(C18O.A1T(sny.A03)));
                c62112rgA0A.A6X(AbstractC93724aA.A00(1083), Long.valueOf(sny.A01));
                long j = 0;
                if (strA01 != null) {
                    try {
                        j = Long.parseLong(strA01);
                    } catch (NumberFormatException unused) {
                    }
                }
                c62112rgA0A.A6X("carrier_id", Long.valueOf(j));
                if (num != null) {
                    switch (num.intValue()) {
                        case 1:
                            strA00 = "SUCCESS";
                            break;
                        case 2:
                            strA00 = AbstractC93724aA.A00(592);
                            break;
                        default:
                            strA00 = AbstractC76793hO.A00(110);
                            break;
                    }
                } else {
                    strA00 = null;
                }
                c62112rgA0A.A7f("state", strA00);
                c62112rgA0A.Beo();
            }
        }
        if (abstractC57240SjS instanceof SNZ) {
            TRn tRn2 = this.A00;
            SNZ snz = (SNZ) abstractC57240SjS;
            C62112rg c62112rgA0A2 = C18O.A0A((InterfaceC12540aG) tRn2.A00.get(), C18M.A00(413));
            if (c62112rgA0A2.isSampled()) {
                FbUserSession fbUserSessionA012 = C1BN.A01();
                tRn2.A01.get();
                String strA012 = C30451Nw.A01(fbUserSessionA012) ? snz.A01 : TRn.A01(tRn2);
                c62112rgA0A2.A5N("is_success", Boolean.valueOf(snz.A06));
                c62112rgA0A2.A7f("key", snz.A03);
                c62112rgA0A2.A7f("url", snz.A04);
                long j2 = 0;
                if (strA012 != null) {
                    try {
                        j2 = Long.parseLong(strA012);
                    } catch (NumberFormatException unused2) {
                    }
                }
                c62112rgA0A2.A6X("carrier_id", Long.valueOf(j2));
                c62112rgA0A2.A7f("error", snz.A02);
                c62112rgA0A2.A6X(AbstractC93724aA.A00(1196), Long.valueOf(snz.A00));
                c62112rgA0A2.A5N("was_state_changed", Boolean.valueOf(snz.A05));
                c62112rgA0A2.Beo();
            }
        }
        if (abstractC57240SjS instanceof SOR) {
            TRn tRn3 = this.A00;
            SOR sor = (SOR) abstractC57240SjS;
            C62112rg c62112rgA0A3 = C18O.A0A((InterfaceC12540aG) tRn3.A00.get(), "carrier_signal_ping_funnel_client_ping_start");
            if (c62112rgA0A3.isSampled()) {
                c62112rgA0A3.A7f("ping_group_id", sor.A02);
                c62112rgA0A3.A7f("ping_id", sor.A03);
                c62112rgA0A3.A7f("carrier_signal_url", sor.A01.A02);
                String strA013 = TRn.A01(tRn3);
                long j3 = 0;
                if (strA013 != null) {
                    try {
                        j3 = Long.parseLong(strA013);
                    } catch (NumberFormatException unused3) {
                    }
                }
                c62112rgA0A3.A6X("carrier_id", Long.valueOf(j3));
                c62112rgA0A3.Beo();
            }
        }
        if (abstractC57240SjS instanceof C46465M2x) {
            TRn tRn4 = this.A00;
            SOR sor2 = (SOR) ((AbstractC56666SNx) ((C46465M2x) abstractC57240SjS)).A00;
            C62112rg c62112rgA0A4 = C18O.A0A((InterfaceC12540aG) tRn4.A00.get(), "carrier_signal_ping_funnel_client_ping_end");
            if (c62112rgA0A4.isSampled()) {
                c62112rgA0A4.A7f("ping_group_id", sor2.A02);
                c62112rgA0A4.A7f("ping_id", sor2.A03);
                c62112rgA0A4.A7f("carrier_signal_url", sor2.A01.A02);
                String strA014 = TRn.A01(tRn4);
                long j4 = 0;
                if (strA014 != null) {
                    try {
                        j4 = Long.parseLong(strA014);
                    } catch (NumberFormatException unused4) {
                    }
                }
                c62112rgA0A4.A6X("carrier_id", Long.valueOf(j4));
                c62112rgA0A4.A6X("ping_response_status", Long.valueOf(r8.A00));
                c62112rgA0A4.Beo();
            }
        }
    }
}
