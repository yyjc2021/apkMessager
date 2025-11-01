package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H66 implements HOV {
    public int A00;
    public C32819Fcg A01;

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj3;
        Capabilities capabilities;
        boolean zA15;
        Boolean boolBZU;
        C31753Es0 c31753Es0 = (C31753Es0) obj;
        C24750yX.A0G(c31753Es0, 0);
        C32819Fcg c32819Fcg = this.A01;
        Context context = c32819Fcg.A00;
        C33680Fti c33680Fti = (C33680Fti) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_sectionfooter_SectionFooterInterfaceSpec", "SectionFooters", new Object[]{AbstractC93754aD.A0M(context), context, c32819Fcg.A08.A01, c31753Es0.A00});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i2 = this.A00;
        C32802FcG c32802FcG = c33680Fti.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c32802FcG.A05;
        c1ye.A05("messaging.threadsettings.sectionfooter.SectionFooterInterfaceSpec", "getSectionFooter");
        if (i2 == 1) {
            try {
                if (c32802FcG.A07 == null) {
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = c32802FcG.A05;
                    c1ye2.A02("messaging.wellbeing.unknowncontact.messagerequests.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter");
                    try {
                        try {
                            C4H2 c4h2 = c32802FcG.A02;
                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadsettings.ThreadSettingsKillSwitch")) == null) {
                                int i3 = C1Y5.A00;
                                int i4 = FS6.A00;
                                if (i4 != i3 || (bool = FS6.A01) == null) {
                                    if (FS6.A01 == null || i4 != i3) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2.A03("messaging.wellbeing.unknowncontact.messagerequests.threadsettings.ThreadSettingsKillSwitch");
                                        try {
                                            try {
                                                AbstractC272018e.A05(68380);
                                                C271918d c271918dA00 = C271918d.A00(99214);
                                                FbUserSession fbUserSessionA0K = C18P.A0K();
                                                boolean z = false;
                                                C4A5 c4a5A0o = AbstractC93734aB.A0o(fbUserSessionA0K, 0);
                                                C1DO c1do = C1DO.A0A;
                                                if (!C18N.A1V(c1do, c4a5A0o, 72339781981113235L) && !C18N.A1V(c1do, C1CO.A03(), 72340980275288300L)) {
                                                    c271918dA00.get();
                                                    if (GJT.A00(fbUserSessionA0K)) {
                                                    }
                                                    FS6.A01 = Boolean.valueOf(z);
                                                    FS6.A00 = i3;
                                                }
                                                z = true;
                                                FS6.A01 = Boolean.valueOf(z);
                                                FS6.A00 = i3;
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            c1ye2.A01();
                                        }
                                    }
                                    zBooleanValue = FS6.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolBZU.booleanValue();
                            }
                            if (zBooleanValue) {
                                Context context2 = c32802FcG.A00;
                                ThreadSummary threadSummary = c32802FcG.A04;
                                C24750yX.A0G(c32802FcG.A01, 2);
                                AbstractC272018e.A05(68380);
                                if (threadSummary != null && C141176j1.A01(threadSummary)) {
                                    ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
                                    if (C18P.A1O()) {
                                        zA15 = AbstractC12100Xa.A15(AbstractC16250gj.A1H(C2LD.A01, C2LD.A02, C2LD.A03), threadParticipantA02 != null ? threadParticipantA02.A01() : null);
                                    } else if (C141176j1.A00(threadParticipantA02) && ((capabilities = threadSummary.A13) == null || !capabilities.A00(21))) {
                                        if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72340980275353837L)) {
                                            zA15 = AbstractC12100Xa.A15(AbstractC16250gj.A1H(C2LD.A07, C2LD.A06, C2LD.A0F), threadParticipantA02 != null ? threadParticipantA02.A01() : null);
                                        }
                                    }
                                    if (zA15) {
                                        C24750yX.A0G(context2, 1);
                                        ThreadSettingsMessageRequestInfoSectionFooter threadSettingsMessageRequestInfoSectionFooter = new ThreadSettingsMessageRequestInfoSectionFooter();
                                        threadSettingsMessageRequestInfoSectionFooter.A00 = context2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c32802FcG.A06 = threadSettingsMessageRequestInfoSectionFooter;
                                        obj3 = C1Y5.A02;
                                    }
                                    c32802FcG.A07 = obj3;
                                    C18P.A17(c1ye2);
                                }
                            }
                            obj3 = C1Y5.A03;
                            c32802FcG.A07 = obj3;
                            C18P.A17(c1ye2);
                        } catch (Exception e2) {
                            c32802FcG.A07 = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c32802FcG.A07 != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadsettings.footertext.ThreadSettingsMessageRequestInfoSectionFooter", "getSectionFooter");
                    try {
                        try {
                            String string = c32802FcG.A06.A00.getString(2132034422);
                            C2N6.A07(string, "message");
                            C2N6.A07(string, "message");
                            if (string == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C18P.A18(c1ye);
                            c1ye.A00();
                            C31783EtJ c31783EtJ = new C31783EtJ();
                            c31783EtJ.A00 = string;
                            c31783EtJ.A01 = AbstractC10760Rg.A0Z("Footer_", string);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c31783EtJ;
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                c1ye.A00();
                throw th3;
            }
        }
        c1ye.A00();
        return null;
    }
}
