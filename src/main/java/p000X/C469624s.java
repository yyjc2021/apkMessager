package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAmount;

/* renamed from: X.24s */
/* loaded from: classes2.dex */
public final class C469624s {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public C469624s(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = C273518x.A00(67219);
        this.A05 = C273318u.A00(67914);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 82163);
        this.A01 = C273518x.A00(67915);
        this.A02 = C273318u.A00(163843);
        this.A03 = C273518x.A00(131160);
    }

    public final AbstractC63672uT A00() {
        EnumC469724t enumC469724t;
        int iOrdinal;
        CIp cIp;
        Instant instantOfEpochMilli;
        C463021w c463021w = new C463021w();
        try {
            C21n c21nA01 = ((C462121l) this.A01.A00.get()).A01();
            if (c21nA01 == null || (iOrdinal = c21nA01.ordinal()) == -1 || iOrdinal == 3) {
                enumC469724t = EnumC469724t.A0E;
            } else {
                if (iOrdinal != 2 && iOrdinal != 1) {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    Context contextA00 = FbInjector.A00();
                    C066807l c066807l = (C066807l) this.A02.A00.get();
                    C24750yX.A0F(contextA00);
                    C24750yX.A0G(contextA00, 0);
                    if (c066807l.A00(contextA00)) {
                        C0M4 c0m4 = this.A04.A00;
                        if (AbstractC77113i3.A00((AnonymousClass223) c0m4.get())) {
                            C0M4 c0m42 = this.A05.A00;
                            if (!((C22F) c0m42.get()).A0L()) {
                                C0M4 c0m43 = this.A00.A00;
                                C21y c21y = (C21y) c0m43.get();
                                C21y.A04(c21y);
                                InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) c21y.A0G.getValue();
                                if (interfaceC89114Dn instanceof C463522c) {
                                    if (AnonymousClass001.A1U(((C463522c) interfaceC89114Dn).A00)) {
                                        long jA0A = ((C22F) c0m42.get()).A0A();
                                        InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(c0m4);
                                        C1DO c1doA03 = AbstractC62132rj.A03();
                                        if (jA0A < C18N.A0A(c1doA03, interfaceC90164IoA01, 36597201596321502L)) {
                                            C22F c22f = (C22F) c0m42.get();
                                            long jAxM = C22F.A03(c22f).AxM(AbstractC462821t.A00(c22f, C1DM.A5w), -1L);
                                            if (jAxM != -1 && (instantOfEpochMilli = Instant.ofEpochMilli(jAxM)) != null) {
                                                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(this.A03);
                                                C24750yX.A0G(interfaceC17960lN, 0);
                                                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(interfaceC17960lN.now());
                                                C24750yX.A0C(instantOfEpochMilli2);
                                                long jA0A2 = C18N.A0A(c1doA03, AnonymousClass223.A01(c0m4), 36597201595076310L);
                                                Duration durationOfSeconds = Duration.ofSeconds(C065606s.A07(C06q.A08, jA0A2 >= 0 ? AbstractC065506r.A03(C06q.A06, jA0A2) : 0L), C065606s.A01(r2));
                                                C24750yX.A0C(durationOfSeconds);
                                                if (instantOfEpochMilli2.minus((TemporalAmount) durationOfSeconds).compareTo(instantOfEpochMilli) < 0) {
                                                    enumC469724t = EnumC469724t.A04;
                                                }
                                            }
                                            cIp = CIp.A02;
                                        } else {
                                            enumC469724t = EnumC469724t.A07;
                                        }
                                    } else {
                                        enumC469724t = EnumC469724t.A08;
                                    }
                                } else if (C24750yX.areEqual(interfaceC89114Dn, C28107DMd.A00)) {
                                    enumC469724t = EnumC469724t.A0A;
                                } else if (C24750yX.areEqual(interfaceC89114Dn, AnonymousClass222.A00)) {
                                    if (AbstractC77113i3.A00((AnonymousClass223) c0m4.get())) {
                                        ((C21y) c0m43.get()).A05("DefaultEbUpsellFlowHelper");
                                    }
                                    enumC469724t = EnumC469724t.A0B;
                                } else {
                                    if (!C24750yX.areEqual(interfaceC89114Dn, C28106DMc.A00)) {
                                        throw C18N.A16();
                                    }
                                    enumC469724t = EnumC469724t.A09;
                                }
                            } else if (!C3KC.A01((C22F) c0m42.get(), (AnonymousClass223) c0m4.get())) {
                                c463021w.Cka(EnumC469724t.A0C);
                            } else if (C3KC.A00((InterfaceC17960lN) C273418w.A0D(this.A03), (C22F) c0m42.get(), (AnonymousClass223) c0m4.get())) {
                                cIp = CIp.A03;
                            } else {
                                c463021w.Cka(EnumC469724t.A0D);
                            }
                            c463021w.A00();
                            return new C22X(cIp);
                        }
                        c463021w.Cka(EnumC469724t.A05);
                    } else {
                        c463021w.Cka(EnumC469724t.A03);
                    }
                    throw C0RU.createAndThrow();
                }
                enumC469724t = EnumC469724t.A02;
            }
            c463021w.Cka(enumC469724t);
            throw C0RU.createAndThrow();
        } catch (AbstractC79343mQ e) {
            c463021w.A00();
            return new C22W(C22V.A00(c463021w, e));
        } catch (Throwable th) {
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }
}
