package com.facebook.messaging.encryptedbackups.blockstore.setup;

import android.content.Context;
import android.content.pm.PackageManager;
import com.encryptedbackups.statemanager.model.ApiCacheNotInitializedException;
import com.encryptedbackups.statemanager.model.UserNotAllowedException;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26221CZd;
import p000X.AbstractC26222CZe;
import p000X.AbstractC42681u7;
import p000X.AbstractC62092re;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass224;
import p000X.C066807l;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0UP;
import p000X.C0V2;
import p000X.C0XT;
import p000X.C11260To;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1DM;
import p000X.C1V;
import p000X.C1W;
import p000X.C22388Ako;
import p000X.C22938AuA;
import p000X.C22A;
import p000X.C22B;
import p000X.C22C;
import p000X.C22E;
import p000X.C22I;
import p000X.C23227AzL;
import p000X.C23230AzO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29000Dkq;
import p000X.C29007Dkx;
import p000X.C42911uX;
import p000X.C48M;
import p000X.C48c;
import p000X.C56253Rz5;
import p000X.C93844aN;
import p000X.CLS;
import p000X.CMQ;
import p000X.CP8;
import p000X.CPM;
import p000X.Cr0;
import p000X.DMT;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.THD;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BlockStoreSetupManager {
    public static final C48M A07 = new C42911uX();
    public Context A00;
    public THD A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    /* JADX WARN: Removed duplicated region for block: B:128:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0126 A[PHI: r1 r5
      0x0126: PHI (r1v3 kotlin.jvm.functions.Function1) = (r1v0 kotlin.jvm.functions.Function1), (r1v4 kotlin.jvm.functions.Function1) binds: [B:159:0x0124, B:211:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x0126: PHI (r5v14 java.lang.String) = (r5v7 java.lang.String), (r5v16 java.lang.String) binds: [B:159:0x0124, B:211:0x024a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x015a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(BlockStoreSetupManager blockStoreSetupManager, EnumC25999CMt enumC25999CMt, Map map, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C29007Dkx c29007Dkx;
        String string;
        String str;
        C22I c22iA00;
        Exception apiCacheNotInitializedException;
        Object c93844aN;
        CP8 cp8;
        BlockStoreSetupManager blockStoreSetupManager2 = blockStoreSetupManager;
        Function1 function12 = function1;
        if (C29007Dkx.A03(3, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(blockStoreSetupManager, interfaceC09350Kg, 3);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            DMT dmt = (DMT) C273418w.A0D(blockStoreSetupManager2.A03);
            C24750yX.A0G(enumC25999CMt, 0);
            C0M4 c0m4 = dmt.A01.A00;
            long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(231354962);
            Long lValueOf = Long.valueOf(jGenerateNewFlowId);
            dmt.A00 = lValueOf;
            if (lValueOf != null) {
                UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m4);
                String string2 = enumC25999CMt.toString();
                AbstractC22355AkG.A1T(userFlowLoggerA0b, string2, jGenerateNewFlowId, false);
                AbstractC22360AkL.A17(c0m4, string2, jGenerateNewFlowId);
            }
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    ((DMT) C273418w.A0D(blockStoreSetupManager2.A03)).AV0(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
            }
            C273418w.A0G(blockStoreSetupManager2.A02);
            Context context = blockStoreSetupManager2.A00;
            C24750yX.A0G(context, 0);
            Long lValueOf2 = null;
            if (context.getPackageManager() != null) {
                try {
                    lValueOf2 = Long.valueOf(context.getPackageManager().getPackageInfo(AnonymousClass000.A00(121), 0).getLongVersionCode());
                } catch (PackageManager.NameNotFoundException e) {
                    C18960nH.A0H("BlockStoreAvailability", "Failed to get play services version", e);
                    e.printStackTrace();
                }
            } else {
                C18960nH.A0E("BlockStoreAvailability", "Failed to get play services version, empty package manager");
            }
            DMT dmt2 = (DMT) C273418w.A0D(blockStoreSetupManager2.A03);
            if (lValueOf2 == null || (string = lValueOf2.toString()) == null) {
                string = "-1";
            }
            Long l = dmt2.A00;
            if (l != null) {
                AbstractC93744aC.A0O(dmt2.A01).flowAnnotateWithCrucialData(l.longValue(), "GPLAY_SERVICE_VERSION", string);
            }
            THD thd = blockStoreSetupManager2.A01;
            if (thd == null) {
                if (!((C066807l) C273418w.A0D(blockStoreSetupManager2.A02)).A00(context)) {
                    ((DMT) C273418w.A0D(blockStoreSetupManager2.A03)).A01("SETUP_BLOCK_STORE_GPLAY_VERSION_TOO_LOW");
                }
                str = "SETUP_BLOCK_STORE_NOT_AVAILABLE";
                DMT.A00((DMT) C273418w.A0D(blockStoreSetupManager2.A03), "SETUP_BLOCK_STORE_NOT_AVAILABLE");
                if (function1 != null) {
                }
                C1V c1v = new C1V();
                c1v.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c1v;
            }
            C22I c22iA03 = thd.A03();
            C29007Dkx.A00(blockStoreSetupManager2, function12, c29007Dkx, 1);
            objA01 = CompletableFutureExtensionsKt.A01(c22iA03, c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        function12 = (Function1) c29007Dkx.A02;
                        blockStoreSetupManager2 = (BlockStoreSetupManager) c29007Dkx.A01;
                        C0AX.A01(objA01);
                        cp8 = (CP8) objA01;
                        if (cp8 instanceof C93844aN) {
                            DMT.A00((DMT) C273418w.A0D(blockStoreSetupManager2.A03), "SETUP_BLOCK_STORE_CHECK_VD_ERROR");
                            C29007Dkx.A02(c29007Dkx, 5);
                        } else {
                            if (AnonymousClass001.A1U(((C93844aN) cp8).A00)) {
                                str = "SETUP_BLOCK_STORE_RC_EXIST";
                                ((DMT) C273418w.A0D(blockStoreSetupManager2.A03)).A01("SETUP_BLOCK_STORE_RC_EXIST");
                                DMT dmt3 = (DMT) C273418w.A0D(blockStoreSetupManager2.A03);
                                Long l2 = dmt3.A00;
                                if (l2 != null) {
                                    AbstractC22360AkL.A1A(dmt3.A01, l2.longValue());
                                    dmt3.A00 = null;
                                }
                                if (function12 != null) {
                                    function12.invoke(str);
                                }
                                C1V c1v2 = new C1V();
                                c1v2.A00 = str;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c1v2;
                            }
                            C29007Dkx.A02(c29007Dkx, 4);
                        }
                        Object objA02 = A02(blockStoreSetupManager2, c29007Dkx, function12);
                        return objA02 != c0ay ? objA02 : c0ay;
                    }
                    if (i2 != 4 && i2 != 5) {
                        throw AnonymousClass001.A0N();
                    }
                }
                C0AX.A01(objA01);
                return objA01;
            }
            function12 = (Function1) c29007Dkx.A02;
            blockStoreSetupManager2 = (BlockStoreSetupManager) c29007Dkx.A01;
            C0AX.A01(objA01);
        }
        if (objA01 instanceof C23230AzO) {
            C29007Dkx.A02(c29007Dkx, 2);
            Object objA022 = A02(blockStoreSetupManager2, c29007Dkx, function12);
            if (objA022 != c0ay) {
            }
        } else {
            C22A c22aA0M = AbstractC22358AkJ.A0M(blockStoreSetupManager2.A05);
            CLS cls = CLS.A04;
            if (c22aA0M.A05) {
                C22E c22e = c22aA0M.A01;
                c22iA00 = C22I.A00();
                if (c22e.A04.A00()) {
                    AnonymousClass224 anonymousClass224 = c22e.A00;
                    if (anonymousClass224.A08) {
                        List list = anonymousClass224.A06;
                        if (list == null) {
                            C24750yX.A0O("virtualDevicesList");
                            throw C0RU.createAndThrow();
                        }
                        boolean z = false;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                CMQ cmq = (CMQ) EnumHelper.A00(C18O.A0m(AbstractC26222CZe.A00(C0RG.A0N), (Map) it.next()), CMQ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                C24750yX.A0C(cmq);
                                if (cls == AbstractC26221CZd.A00(cmq)) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        c93844aN = new C93844aN(Boolean.valueOf(z));
                        c22iA00.A05(c93844aN);
                    } else {
                        apiCacheNotInitializedException = new ApiCacheNotInitializedException();
                    }
                } else {
                    apiCacheNotInitializedException = new UserNotAllowedException();
                }
                c93844aN = C23227AzL.A00(apiCacheNotInitializedException);
                c22iA00.A05(c93844aN);
            } else {
                C22B c22b = c22aA0M.A00;
                c22iA00 = C22I.A00();
                if (c22b.A03.A00()) {
                    C22C c22c = c22b.A04;
                    Number number = cls.type;
                    C22388Ako c22388AkoA00 = C22388Ako.A00(c22iA00, 0);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
                    C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C56253Rz5(6, c22c, mailboxFutureImplA06, number));
                } else {
                    C22B.A04(c22iA00);
                }
            }
            C29007Dkx.A00(blockStoreSetupManager2, function12, c29007Dkx, 3);
            objA01 = CompletableFutureExtensionsKt.A01(c22iA00, c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
            cp8 = (CP8) objA01;
            if (cp8 instanceof C93844aN) {
            }
            Object objA0222 = A02(blockStoreSetupManager2, c29007Dkx, function12);
            if (objA0222 != c0ay) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(BlockStoreSetupManager blockStoreSetupManager, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C29007Dkx c29007Dkx;
        if (C29007Dkx.A03(4, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(blockStoreSetupManager, interfaceC09350Kg, 4);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            ((DMT) C273418w.A0D(blockStoreSetupManager.A03)).A01("SETUP_BLOCK_STORE_SAVE_RC_SUCCESS");
            if (function1 != null) {
                function1.invoke("SETUP_BLOCK_STORE_SAVE_RC_SUCCESS");
            }
            C22I c22iA04 = C22A.A04(AbstractC22358AkJ.A0M(blockStoreSetupManager.A05), AbstractC22361AkM.A0s(blockStoreSetupManager.A06));
            C29007Dkx.A00(blockStoreSetupManager, function1, c29007Dkx, 1);
            objA01 = CompletableFutureExtensionsKt.A01(c22iA04, c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            function1 = (Function1) c29007Dkx.A02;
            blockStoreSetupManager = (BlockStoreSetupManager) c29007Dkx.A01;
            C0AX.A01(objA01);
        }
        boolean z = objA01 instanceof C93844aN;
        DMT dmt = (DMT) C273418w.A0D(blockStoreSetupManager.A03);
        if (!z) {
            DMT.A00(dmt, "SETUP_BLOCK_STORE_ADD_VD_ERROR");
            if (function1 != null) {
                function1.invoke("SETUP_BLOCK_STORE_ADD_VD_ERROR");
            }
            THD thd = blockStoreSetupManager.A01;
            if (thd == null) {
                C24750yX.A0O("localStorageManager");
                throw C0RU.createAndThrow();
            }
            thd.A01();
            C1V c1v = new C1V();
            c1v.A00 = "SETUP_BLOCK_STORE_ADD_VD_ERROR";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c1v;
        }
        dmt.A01("SETUP_BLOCK_STORE_ADD_VD_SUCCESS");
        if (function1 != null) {
            function1.invoke("SETUP_BLOCK_STORE_ADD_VD_SUCCESS");
        }
        DMT dmt2 = (DMT) C273418w.A0D(blockStoreSetupManager.A03);
        Long l = dmt2.A00;
        if (l != null) {
            AbstractC22360AkL.A1A(dmt2.A01, l.longValue());
            dmt2.A00 = null;
        }
        Cr0 cr0 = (Cr0) C273418w.A0D(blockStoreSetupManager.A04);
        AbstractC22354AkF.A1X(C273418w.A0A(cr0.A01), AbstractC93754aD.A0a(cr0.A02, C1DM.A5Y), true);
        Cr0 cr02 = (Cr0) C273418w.A0D(blockStoreSetupManager.A04);
        C48c c48cA0A = C273418w.A0A(cr02.A01);
        c48cA0A.CkB(AbstractC93754aD.A0a(cr02.A02, C1DM.A5b), C273418w.A00(cr02.A00));
        c48cA0A.commitImmediately();
        return C1W.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x004b, code lost:
    
        if (r7 == r3) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(BlockStoreSetupManager blockStoreSetupManager, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C29007Dkx c29007Dkx;
        DMT dmt;
        String str;
        C0V2 c0v2;
        if (C29007Dkx.A03(5, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(blockStoreSetupManager, interfaceC09350Kg, 5);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C22I c22iA0D = AbstractC22358AkJ.A0M(blockStoreSetupManager.A05).A0D(CLS.A04);
            C29007Dkx.A00(blockStoreSetupManager, function1, c29007Dkx, 1);
            objA01 = CompletableFutureExtensionsKt.A01(c22iA0D, c29007Dkx);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return objA01;
                }
                function1 = (Function1) c29007Dkx.A02;
                blockStoreSetupManager = (BlockStoreSetupManager) c29007Dkx.A01;
                C0AX.A01(objA01);
                c0v2 = (C0V2) objA01;
                if (!(c0v2 instanceof C11260To)) {
                    C29007Dkx.A02(c29007Dkx, 3);
                    Object objA012 = A01(blockStoreSetupManager, c29007Dkx, function1);
                    return objA012 != c0ay ? objA012 : c0ay;
                }
                if ((c0v2 instanceof C0UP) && (((C0UP) c0v2).A00 instanceof C0XT)) {
                    ((DMT) C273418w.A0D(blockStoreSetupManager.A03)).A01("SETUP_BLOCK_STORE_SAVE_RC_OUT_OF_STORAGE");
                }
                dmt = (DMT) C273418w.A0D(blockStoreSetupManager.A03);
                str = "SETUP_BLOCK_STORE_SAVE_RC_ERROR";
                DMT.A00(dmt, str);
                if (function1 != null) {
                    function1.invoke(str);
                }
                C1V c1v = new C1V();
                c1v.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c1v;
            }
            function1 = (Function1) c29007Dkx.A02;
            blockStoreSetupManager = (BlockStoreSetupManager) c29007Dkx.A01;
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        boolean z = cp8 instanceof C93844aN;
        dmt = (DMT) C273418w.A0D(blockStoreSetupManager.A03);
        if (!z) {
            str = "SETUP_BLOCK_STORE_GENERATE_RC_ERROR";
            DMT.A00(dmt, str);
            if (function1 != null) {
            }
            C1V c1v2 = new C1V();
            c1v2.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c1v2;
        }
        dmt.A01("SETUP_BLOCK_STORE_GENERATE_RC_SUCCESS");
        THD thd = blockStoreSetupManager.A01;
        if (thd == null) {
            C24750yX.A0O("localStorageManager");
            throw C0RU.createAndThrow();
        }
        C22I c22iA05 = thd.A05((String) ((C93844aN) cp8).A00);
        C29007Dkx.A00(blockStoreSetupManager, function1, c29007Dkx, 2);
        objA01 = CompletableFutureExtensionsKt.A00(c22iA05, c29007Dkx);
        if (objA01 == c0ay) {
            return c0ay;
        }
        c0v2 = (C0V2) objA01;
        if (!(c0v2 instanceof C11260To)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(EnumC25999CMt enumC25999CMt, Map map, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C29000Dkq c29000Dkq;
        C48M c48m;
        BlockStoreSetupManager blockStoreSetupManager;
        if (C29000Dkq.A00(0, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i = c29000Dkq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29000Dkq.A00 = i - Integer.MIN_VALUE;
            } else {
                c29000Dkq = new C29000Dkq(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c29000Dkq.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = c29000Dkq.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                c48m = A07;
                if (c48m.BYt()) {
                    ((DMT) C273418w.A0D(this.A03)).AV3("SETUP_BLOCK_STORE_ALREADY_RUNNING");
                    C1V c1v = new C1V();
                    c1v.A00 = "SETUP_BLOCK_STORE_ALREADY_RUNNING";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c1v;
                }
                c29000Dkq.A01 = this;
                c29000Dkq.A02 = enumC25999CMt;
                c29000Dkq.A03 = function1;
                c29000Dkq.A04 = map;
                c29000Dkq.A05 = c48m;
                c29000Dkq.A00 = 1;
                if (c48m.Bej(c29000Dkq) == c0ay) {
                    return c0ay;
                }
                blockStoreSetupManager = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c29000Dkq.A01;
                    try {
                        C0AX.A01(objA00);
                        CPM cpm = (CPM) objA00;
                        c48m.DGa(null);
                        return cpm;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c29000Dkq.A05;
                map = (Map) c29000Dkq.A04;
                function1 = (Function1) c29000Dkq.A03;
                enumC25999CMt = (EnumC25999CMt) c29000Dkq.A02;
                blockStoreSetupManager = (BlockStoreSetupManager) c29000Dkq.A01;
                C0AX.A01(objA00);
            }
            c29000Dkq.A01 = c48m;
            c29000Dkq.A02 = null;
            c29000Dkq.A03 = null;
            c29000Dkq.A04 = null;
            c29000Dkq.A05 = null;
            c29000Dkq.A00 = 2;
            objA00 = A00(blockStoreSetupManager, enumC25999CMt, map, c29000Dkq, function1);
            if (objA00 == c0ay) {
                return c0ay;
            }
            CPM cpm2 = (CPM) objA00;
            c48m.DGa(null);
            return cpm2;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    public final void A04(EnumC25999CMt enumC25999CMt, Function1 function1) {
        C24750yX.A0G(enumC25999CMt, 0);
        AbstractC42681u7.A02(null, null, new C22938AuA(this, enumC25999CMt, function1, (InterfaceC09350Kg) null, 46), AbstractC93754aD.A10(), 3);
    }
}
