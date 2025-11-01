package p000X;

import com.encryptedbackups.statemanager.model.ApiCacheNotInitializedException;
import com.encryptedbackups.statemanager.model.FetchAutoRestoreStatusException;
import com.encryptedbackups.statemanager.model.UserNotAllowedException;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.22A */
/* loaded from: classes2.dex */
public final class C22A {
    public final C22B A00;
    public final C22E A01;
    public final LightweightQuickPerformanceLogger A02;
    public final AtomicInteger A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C22A(InterfaceC90874Lz interfaceC90874Lz, AnonymousClass224 anonymousClass224, AnonymousClass225 anonymousClass225, AnonymousClass228 anonymousClass228, AnonymousClass229 anonymousClass229, AnonymousClass226 anonymousClass226, C4KV c4kv, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C18O.A1N(c4kv, 1, anonymousClass224);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 8);
        C22B c22b = new C22B(interfaceC90874Lz, anonymousClass226, c4kv);
        C22C c22c = new C22C(c4kv);
        C22E c22e = new C22E();
        c22e.A05 = c22c;
        c22e.A07 = lightweightQuickPerformanceLogger;
        c22e.A04 = anonymousClass226;
        c22e.A02 = anonymousClass228;
        c22e.A00 = anonymousClass224;
        c22e.A01 = anonymousClass225;
        c22e.A03 = anonymousClass229;
        c22e.A08 = z6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c22b;
        this.A01 = c22e;
        this.A05 = z;
        this.A06 = z2;
        this.A04 = z3;
        this.A02 = lightweightQuickPerformanceLogger;
        this.A07 = z4;
        this.A08 = z5;
        this.A03 = new AtomicInteger(0);
    }

    public static final C22I A00(C22A c22a) {
        C22I c22iA00 = C22I.A00();
        C66092yy c66092yy = new C66092yy(c22a.A02, 1021655799, c22a.A03.getAndIncrement());
        c66092yy.A05(null);
        c66092yy.A03("MSYS");
        C22B c22b = c22a.A00;
        C22I c22iA002 = C22I.A00();
        if (c22b.A03.A00()) {
            C22C c22c = c22b.A04;
            Integer numValueOf = Integer.valueOf(c66092yy.A01);
            C28284DTe c28284DTe = new C28284DTe(c22b, c22iA002, 0);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28284DTe);
            C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C56235Ryj(c22c, mailboxFutureImplA06, numValueOf, 2));
        } else {
            C22B.A04(c22iA002);
        }
        C22I.A02(c22iA002, c22iA00, c66092yy, 3);
        return c22iA00;
    }

    public static final C22I A01(C22A c22a) {
        C22I c22iA00;
        int i;
        C22I c22iA002 = C22I.A00();
        C23225AzJ c23225AzJ = new C23225AzJ(c22a.A02, 1021653501, c22a.A03.getAndIncrement());
        c23225AzJ.A05(null);
        if (c22a.A05) {
            c22iA00 = C22E.A00(EnumC25992CMm.GOOGLE_ONE_AUTO_BACKUP, c22a.A01, "fetchTPIDForAutoBackup");
            i = 6;
        } else {
            c22iA00 = C22B.A00(c22a.A00, 5);
            i = 7;
        }
        C22I.A02(c22iA00, c22iA002, c23225AzJ, i);
        return c22iA002;
    }

    public static final C22I A02(C22A c22a) {
        C22I c22iA00 = C22I.A00();
        C66112z0 c66112z0 = new C66112z0(c22a.A02, 1021642512, c22a.A03.getAndIncrement());
        c66112z0.A05(null);
        C22B c22b = c22a.A00;
        C22I c22iA002 = C22I.A00();
        if (c22b.A03.A00()) {
            C22C c22c = c22b.A04;
            C28284DTe c28284DTe = new C28284DTe(c22b, c22iA002, 6);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c28284DTe);
            C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C56234Ryi(c22c, mailboxFutureImplA06, 7));
        } else {
            C22B.A04(c22iA002);
        }
        C22I.A02(c22iA002, c66112z0, c22iA00, 9);
        return c22iA00;
    }

    public static final C22I A03(C22A c22a, CL2 cl2) {
        C22I c22iA00 = C22I.A00();
        C66122z1 c66122z1 = new C66122z1(c22a.A02, 1021654781, c22a.A03.getAndIncrement());
        c66122z1.A05(null);
        C22B c22b = c22a.A00;
        C22I c22iA002 = C22I.A00();
        C22C c22c = c22b.A04;
        Integer numValueOf = Integer.valueOf(cl2.decisionVal);
        C22366AkS c22366AkS = new C22366AkS(c22iA002, 6);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22366AkS);
        C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C56235Ryj(c22c, mailboxFutureImplA06, numValueOf, 3));
        C22I.A02(c22iA002, c66122z1, c22iA00, 8);
        return c22iA00;
    }

    public static final C22I A04(C22A c22a, String str) {
        C22I c22iA00 = C22I.A00();
        C66082yx c66082yx = new C66082yx(c22a.A02, 1021647318, c22a.A03.getAndIncrement());
        c66082yx.A05(null);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c66082yx.A02;
        int i = c66082yx.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(1021647318, i, "is_create_vd_unique", ConstantsKt.CAMERA_ID_FRONT);
        C22B c22b = c22a.A00;
        C22I c22iA002 = C22I.A00();
        if (c22b.A03.A00()) {
            lightweightQuickPerformanceLogger.markerPoint(1021647318, i, "eb_manager_create_virtual_device_begin");
            C22C c22c = c22b.A04;
            Integer numValueOf = Integer.valueOf(i);
            C22492AmW c22492AmW = new C22492AmW(1, c22b, c66082yx, c22iA002);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22492AmW);
            C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C56228Ryc(c22c, mailboxFutureImplA06, numValueOf, str, 1));
        } else {
            C22B.A04(c22iA002);
        }
        C22I.A02(c22iA002, c22iA00, c66082yx, 2);
        return c22iA00;
    }

    public static final C22I A05(C22A c22a, String str) {
        C24750yX.A0G(str, 0);
        C66132z2 c66132z2 = new C66132z2(c22a.A02, 1021652377, c22a.A03.getAndIncrement());
        c66132z2.A05(null);
        C22I c22iA00 = C22I.A00();
        c66132z2.A02.markerPoint(1021652377, c66132z2.A01, "validate_recovery_code_begin");
        C22B c22b = c22a.A00;
        C22I c22iA002 = C22I.A00();
        C22C c22c = c22b.A04;
        C22366AkS c22366AkS = new C22366AkS(c22iA002, 11);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22366AkS);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new L71(c22c, mailboxFutureImplA06, str, 2), false);
        c22iA002.A04(new C27983DHf(3, c22iA00, c66132z2, c22a));
        return c22iA00;
    }

    public final C22I A06() {
        C22B c22b = this.A00;
        C22I c22i = new C22I();
        C22C c22c = c22b.A04;
        C22366AkS c22366AkS = new C22366AkS(c22i, 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c22366AkS);
        if (!interfaceExecutorC879147rARm.CtE(new C56234Ryi(c22c, mailboxFutureImpl, 4))) {
            mailboxFutureImpl.A08();
        }
        return c22i;
    }

    public final C22I A07() {
        Object c93844aN;
        if (!this.A05) {
            C22B c22b = this.A00;
            C22I c22iA00 = C22I.A00();
            if (c22b.A03.A00()) {
                c22b.A04.A01(new C28284DTe(c22b, c22iA00, 2));
                return c22iA00;
            }
            C22B.A04(c22iA00);
            return c22iA00;
        }
        C22E c22e = this.A01;
        C22I c22iA002 = C22I.A00();
        if (c22e.A04.A00()) {
            AnonymousClass224 anonymousClass224 = c22e.A00;
            if (!anonymousClass224.A08) {
                C22I.A02(C22E.A01(c22e, "fetchVirtualDevicesMetadata", false, false, false, true, true), c22e, c22iA002, 0);
                return c22iA002;
            }
            List list = anonymousClass224.A06;
            if (list == null) {
                C24750yX.A0O("virtualDevicesList");
                throw C0RU.createAndThrow();
            }
            ArrayList arrayListA02 = C22E.A02(list);
            C24750yX.A0G(arrayListA02, 1);
            C26063CQg c26063CQg = new C26063CQg();
            c26063CQg.A00 = arrayListA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c93844aN = new C93844aN(c26063CQg);
        } else {
            c93844aN = new C23227AzL(new UserNotAllowedException());
        }
        c22iA002.A05(c93844aN);
        return c22iA002;
    }

    public final C22I A08() {
        C22I c22iA00;
        Object c93844aN;
        if (this.A05) {
            C22E c22e = this.A01;
            c22iA00 = C22I.A00();
            if (c22e.A04.A00()) {
                AnonymousClass224 anonymousClass224 = c22e.A00;
                if (!anonymousClass224.A08) {
                    C22I.A02(C22E.A01(c22e, "getIsAndroidAutoRestoreOptedOut", false, false, false, true, true), c22e, c22iA00, 1);
                    return c22iA00;
                }
                Boolean bool = anonymousClass224.A00;
                c93844aN = bool != null ? new C93844aN(bool) : new C23227AzL(new FetchAutoRestoreStatusException());
            } else {
                c93844aN = new C23227AzL(new UserNotAllowedException());
            }
            c22iA00.A05(c93844aN);
        } else {
            C22B c22b = this.A00;
            c22iA00 = C22I.A00();
            if (!c22b.A03.A00()) {
                C22B.A04(c22iA00);
                return c22iA00;
            }
            C22C c22c = c22b.A04;
            C22366AkS c22366AkS = new C22366AkS(c22iA00, 3);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22366AkS);
            if (!interfaceExecutorC879147rA0P.CtE(new C56235Ryj(c22c, mailboxFutureImplA06, (Number) 2, 5))) {
                mailboxFutureImplA06.A08();
                return c22iA00;
            }
        }
        return c22iA00;
    }

    public final C22I A09() {
        C22I c22iA00;
        C27625Cyq c27625Cyq;
        Object c93844aN;
        Object next;
        if (this.A05) {
            C22E c22e = this.A01;
            c22iA00 = C22I.A00();
            AnonymousClass224 anonymousClass224 = c22e.A00;
            if (anonymousClass224.A08) {
                Boolean bool = anonymousClass224.A01;
                if (bool == null || !bool.booleanValue()) {
                    c27625Cyq = new C27625Cyq(false, null);
                } else {
                    List list = anonymousClass224.A06;
                    if (list == null) {
                        C24750yX.A0O("virtualDevicesList");
                        throw C0RU.createAndThrow();
                    }
                    Iterator it = C22E.A02(list).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((CZH) next).A00 == CLS.A0D) {
                            break;
                        }
                    }
                    CZH czh = (CZH) next;
                    c27625Cyq = new C27625Cyq(true, czh != null ? czh.A06 : null);
                }
                c93844aN = new C93844aN(c27625Cyq);
            } else {
                c93844aN = new C23227AzL(new ApiCacheNotInitializedException());
            }
            c22iA00.A05(c93844aN);
        } else {
            C22B c22b = this.A00;
            c22iA00 = C22I.A00();
            C22C c22c = c22b.A04;
            C28284DTe c28284DTe = new C28284DTe(c22b, c22iA00, 5);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c28284DTe);
            if (!interfaceExecutorC879147rA0I.CtE(new C56234Ryi(c22c, mailboxFutureImplA06, 11))) {
                mailboxFutureImplA06.A08();
                return c22iA00;
            }
        }
        return c22iA00;
    }

    public final C22I A0A() {
        C22I c22iA00;
        Exception apiCacheNotInitializedException;
        Object c93844aN;
        if (this.A05) {
            C22E c22e = this.A01;
            c22iA00 = C22I.A00();
            if (c22e.A04.A00()) {
                AnonymousClass224 anonymousClass224 = c22e.A00;
                if (anonymousClass224.A08) {
                    c93844aN = new C93844aN(Boolean.valueOf(anonymousClass224.A09));
                    c22iA00.A05(c93844aN);
                } else {
                    apiCacheNotInitializedException = new ApiCacheNotInitializedException();
                }
            } else {
                apiCacheNotInitializedException = new UserNotAllowedException();
            }
            c93844aN = new C23227AzL(apiCacheNotInitializedException);
            c22iA00.A05(c93844aN);
        } else {
            C22B c22b = this.A00;
            c22iA00 = C22I.A00();
            if (!c22b.A03.A00()) {
                C22B.A04(c22iA00);
                return c22iA00;
            }
            C22C c22c = c22b.A04;
            C22366AkS c22366AkS = new C22366AkS(c22iA00, 4);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22366AkS);
            if (!interfaceExecutorC879147rA0I.CtE(new C56234Ryi(c22c, mailboxFutureImplA06, 6))) {
                mailboxFutureImplA06.A08();
                return c22iA00;
            }
        }
        return c22iA00;
    }

    public final C22I A0B() {
        C22B c22b = this.A00;
        C22I c22iA00 = C22I.A00();
        if (c22b.A03.A00()) {
            C22C c22c = c22b.A04;
            C22366AkS c22366AkS = new C22366AkS(c22iA00, 9);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22366AkS);
            if (!interfaceExecutorC879147rA0I.CtE(new C56234Ryi(c22c, mailboxFutureImplA06, 5))) {
                mailboxFutureImplA06.A08();
                return c22iA00;
            }
        } else {
            C22B.A04(c22iA00);
        }
        return c22iA00;
    }

    public final C22I A0C() {
        C22B c22b = this.A00;
        C22I c22iA00 = C22I.A00();
        C22C c22c = c22b.A04;
        C22366AkS c22366AkS = new C22366AkS(c22iA00, 2);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22366AkS);
        if (!interfaceExecutorC879147rA0P.CtE(new C56234Ryi(c22c, mailboxFutureImplA06, 9))) {
            mailboxFutureImplA06.A08();
        }
        return c22iA00;
    }

    public final C22I A0D(CLS cls) {
        C22B c22b = this.A00;
        C66142z3 c66142z3 = new C66142z3(this.A02, 1021655643, this.A03.getAndIncrement());
        c66142z3.A06(cls.name(), "generateRecoveryCode");
        C22I c22iA00 = C22I.A00();
        if (!c22b.A03.A00()) {
            c66142z3.A04("api disabled via gating");
            C22B.A04(c22iA00);
            return c22iA00;
        }
        c66142z3.A02.markerPoint(1021655643, c66142z3.A01, "eb_manager_generate_recovery_code_and_virtual_device_id_begin");
        c22b.A04.A02(new C28284DTe(c66142z3, c22iA00, 3), cls.type, null, null, null);
        return c22iA00;
    }

    public final C22I A0E(CLS cls, String str, String str2, String str3, String str4) {
        C22I c22iA00;
        int i;
        String strA0i = str4;
        C24750yX.A0G(str, 0);
        C23226AzK c23226AzK = new C23226AzK(this.A02, 1021646192, this.A03.getAndIncrement());
        String strName = cls.name();
        C24750yX.A0G(strName, 0);
        c23226AzK.A05(str3);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c23226AzK.A02;
        int i2 = c23226AzK.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(1021646192, i2, "vd_type", strName);
        if (str4 == null) {
            strA0i = C18P.A0i();
        }
        c23226AzK.A02(strA0i);
        C22I c22iA002 = C22I.A00();
        if (this.A04) {
            c23226AzK.A03("GRAPHQL");
            c22iA00 = C22I.A00();
            lightweightQuickPerformanceLogger.markerPoint(1021646192, i2, "parse_recovery_code_start");
            C22B c22b = this.A00;
            C22I c22iA003 = C22I.A00();
            C22C c22c = c22b.A04;
            Integer numValueOf = Integer.valueOf(i2);
            C22366AkS c22366AkS = new C22366AkS(c22iA003, 5);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22366AkS);
            C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C56228Ryc(c22c, mailboxFutureImplA06, numValueOf, str, 2));
            c22iA003.A04(new C27988DHk(this, c23226AzK, cls, c22iA00, strA0i, str, str2));
            i = 1;
        } else {
            c23226AzK.A03("MSYS");
            C22B c22b2 = this.A00;
            c22iA00 = C22I.A00();
            if (c22b2.A03.A00()) {
                lightweightQuickPerformanceLogger.markerPoint(1021646192, i2, "eb_manager_add_device_begin");
                C22C c22c2 = c22b2.A04;
                Number number = cls.type;
                Integer numValueOf2 = Integer.valueOf(i2);
                C22492AmW c22492AmW = new C22492AmW(0, c22b2, c23226AzK, c22iA00);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c2);
                MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22492AmW);
                C18P.A19(mailboxFutureImplA062, interfaceExecutorC879147rA0I, new C59043ThI(c22c2, mailboxFutureImplA062, number, numValueOf2, str, str2, strA0i));
            } else {
                C22B.A04(c22iA00);
            }
            i = 2;
        }
        c22iA00.A04(new C27983DHf(i, c23226AzK, c22iA002, cls));
        return c22iA002;
    }

    public final C22I A0F(String str) {
        C24750yX.A0G(str, 0);
        C22B c22b = this.A00;
        C22I c22iA00 = C22I.A00();
        if (c22b.A03.A00()) {
            C22C c22c = c22b.A04;
            C22366AkS c22366AkS = new C22366AkS(c22iA00, 10);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22366AkS);
            if (!interfaceExecutorC879147rA0I.CtE(new L71(c22c, mailboxFutureImplA06, str, 3))) {
                mailboxFutureImplA06.cancel(false);
                return c22iA00;
            }
        } else {
            C22B.A04(c22iA00);
        }
        return c22iA00;
    }

    public final C22I A0G(String str, boolean z, boolean z2, boolean z3) {
        C22I c22iA05;
        int i;
        C24750yX.A0G(str, 0);
        C22I c22iA00 = C22I.A00();
        boolean z4 = this.A05;
        C66102yz c66102yz = new C66102yz(this.A02, 1021652813, z4 ? 0 : this.A03.getAndIncrement());
        c66102yz.A05(str);
        if (z4) {
            c66102yz.A03("GRAPHQL");
            c22iA05 = C22E.A01(this.A01, str, z, false, false, false, z2);
            i = 4;
        } else {
            c66102yz.A03("MSYS");
            c22iA05 = this.A00.A05(Integer.valueOf(c66102yz.A01), z3);
            i = 5;
        }
        C22I.A02(c22iA05, c22iA00, c66102yz, i);
        return c22iA00;
    }

    @NeverInline
    public final void A0H(int i, boolean z) {
        C22C c22c = this.A00.A04;
        C5L9 c5l9 = new MailboxCallback() { // from class: X.5L9
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c5l9);
        if (interfaceExecutorC879147rARm.CtE(new C5LA(c22c, mailboxFutureImpl, i, z))) {
            return;
        }
        mailboxFutureImpl.A08();
    }

    public final void A0I(long j, boolean z) {
        C22C c22c = this.A00.A04;
        C72003Sl c72003Sl = new MailboxCallback() { // from class: X.3Sl
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c72003Sl);
        if (interfaceExecutorC879147rA0I.CtE(new C58996TgT(c22c, mailboxFutureImplA06, j, z))) {
            return;
        }
        mailboxFutureImplA06.A08();
    }

    public final void A0J(Integer num) {
        int i;
        C24750yX.A0G(num, 0);
        C22B c22b = this.A00;
        C22I c22iA00 = C22I.A00();
        if (!c22b.A03.A00()) {
            C18960nH.A0E("EncryptedBackupsManagerApi", "api disabled by GK");
            C22B.A04(c22iA00);
            return;
        }
        C22C c22c = c22b.A04;
        switch (num.intValue()) {
            case 3:
                i = 2;
                break;
            case 4:
                i = 3;
                break;
            case 5:
                i = 4;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            default:
                i = 9;
                break;
        }
        Integer numValueOf = Integer.valueOf(i);
        C22366AkS c22366AkS = new C22366AkS(c22iA00, 7);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22366AkS);
        if (interfaceExecutorC879147rA0I.CtE(new C56235Ryj(c22c, mailboxFutureImplA06, numValueOf, 4))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
