package com.instagram.direct.modularsync.orchestrator;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.meta.foa.performancelogging.messagingready.FOAMessagingReadyLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC22352AkD;
import p000X.AbstractC41991JtM;
import p000X.AbstractC42501to;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC56275RzR;
import p000X.AnonymousClass001;
import p000X.C06E;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C142236l4;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C29000Dkq;
import p000X.C29005Dkv;
import p000X.C36497HVq;
import p000X.C39412Ioc;
import p000X.C43336Kdd;
import p000X.C46070LpX;
import p000X.C46071LpY;
import p000X.C46959MYd;
import p000X.C4D0;
import p000X.C56714SSx;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44802L6g;
import p000X.InterfaceC60206UDl;
import p000X.J2V;
import p000X.JGG;
import p000X.OYv;
import p000X.TRd;
import p000X.U6v;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MDCoreResnapshotHandler {
    public MessengerMsysDbNetworkFetcher A00;
    public U6v A01;
    public OYv A02;
    public AtomicBoolean A03;
    public AtomicBoolean A04;
    public AtomicLong A05;
    public C4D0 A06;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MDCoreResnapshotHandler mDCoreResnapshotHandler, Integer num, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C29000Dkq c29000Dkq;
        FOAMessagingReadyLogger fOAMessagingReadyLogger;
        InterfaceC60206UDl interfaceC60206UDlA00;
        MDCoreResnapshotHandler mDCoreResnapshotHandler2 = mDCoreResnapshotHandler;
        if (C29000Dkq.A00(7, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i = c29000Dkq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29000Dkq.A00 = i - Integer.MIN_VALUE;
            } else {
                c29000Dkq = new C29000Dkq(mDCoreResnapshotHandler, interfaceC09350Kg, 7);
            }
        }
        Object objA03 = c29000Dkq.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = c29000Dkq.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            C06E c06e = AbstractC41991JtM.A01;
            fOAMessagingReadyLogger = null;
            AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
            AbstractC41991JtM.A03(num, "resnapshot", awakeTimeSinceBootClock.now());
            interfaceC60206UDlA00 = TRd.A00();
            if (interfaceC60206UDlA00 != null) {
                C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
                AbstractC56275RzR.A05(c56714SSx.A0A, "load_inbox", c56714SSx);
            }
            AbstractC41991JtM.A03(num, "resnapshot_network_fetch", awakeTimeSinceBootClock.now());
            MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = mDCoreResnapshotHandler2.A00;
            c29000Dkq.A01 = mDCoreResnapshotHandler2;
            c29000Dkq.A02 = function1;
            c29000Dkq.A03 = num;
            c29000Dkq.A04 = interfaceC60206UDlA00;
            c29000Dkq.A05 = null;
            c29000Dkq.A00 = 1;
            objA03 = messengerMsysDbNetworkFetcher.A03("inbox", c29000Dkq);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                return C0Es.A00;
            }
            fOAMessagingReadyLogger = (FOAMessagingReadyLogger) c29000Dkq.A05;
            interfaceC60206UDlA00 = (InterfaceC60206UDl) c29000Dkq.A04;
            num = (Integer) c29000Dkq.A03;
            function1 = (Function1) c29000Dkq.A02;
            mDCoreResnapshotHandler2 = (MDCoreResnapshotHandler) c29000Dkq.A01;
            C0AX.A01(objA03);
        }
        C46070LpX c46070LpX = (C46070LpX) objA03;
        C06E c06e2 = AbstractC41991JtM.A01;
        AwakeTimeSinceBootClock awakeTimeSinceBootClock2 = AwakeTimeSinceBootClock.INSTANCE;
        AbstractC41991JtM.A02(num, "resnapshot_network_fetch", awakeTimeSinceBootClock2.now());
        if (c46070LpX == null) {
            if (num != null) {
                AbstractC41991JtM.A01(num, num, "inbox_resnapshot_request_failure");
            }
            InterfaceC44802L6g interfaceC44802L6gA00 = JGG.A00().A00(num);
            if (interfaceC44802L6gA00 != null) {
                interfaceC44802L6gA00.onEndFlowFail("resnapshot_network_fetch");
            }
            Integer num2 = C0RG.A01;
            C24750yX.A0G(num2, 1);
            J2V j2v = new J2V();
            j2v.A00 = num2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(j2v);
            C24750yX.A0I("MDCoreResnapshotHandler", "Inbox resnapshot failed");
            C18960nH.A0E("MDCoreResnapshotHandler", "Inbox resnapshot failed");
        } else {
            if (interfaceC60206UDlA00 != null) {
                C56714SSx c56714SSx2 = (C56714SSx) interfaceC60206UDlA00;
                AbstractC56275RzR.A04(c56714SSx2.A0A, "load_inbox", c56714SSx2);
            }
            if (fOAMessagingReadyLogger != null) {
                fOAMessagingReadyLogger.onLoadInboxSuccess();
            }
            if (interfaceC60206UDlA00 != null) {
                C56714SSx c56714SSx3 = (C56714SSx) interfaceC60206UDlA00;
                AbstractC56275RzR.A05(c56714SSx3.A0A, "resnapshot_clear_auth_store", c56714SSx3);
            }
            if (fOAMessagingReadyLogger != null) {
                fOAMessagingReadyLogger.onReSnapshotClearAuthStoreStart();
            }
            AbstractC41991JtM.A03(num, "resnapshot_clear_store", awakeTimeSinceBootClock2.now());
            OYv oYv = mDCoreResnapshotHandler2.A02;
            MDCoreResnapshotHandler$resnapshot$2 mDCoreResnapshotHandler$resnapshot$2 = new MDCoreResnapshotHandler$resnapshot$2(c46070LpX, interfaceC60206UDlA00, mDCoreResnapshotHandler2, fOAMessagingReadyLogger, num, null, function1);
            c29000Dkq.A01 = null;
            c29000Dkq.A02 = null;
            c29000Dkq.A03 = null;
            c29000Dkq.A04 = null;
            c29000Dkq.A05 = null;
            c29000Dkq.A00 = 2;
            MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) oYv;
            synchronized (mDCoreAuthoritativeStoreV1Impl) {
                mDCoreAuthoritativeStoreV1Impl.A09.clear();
                mDCoreAuthoritativeStoreV1Impl.A08.clear();
                mDCoreAuthoritativeStoreV1Impl.A0I = null;
                mDCoreAuthoritativeStoreV1Impl.A06.clear();
                mDCoreAuthoritativeStoreV1Impl.A07.clear();
            }
            C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
            if (c46959MYd == null) {
                C24750yX.A0O("diskSerialCoroutineExecutor");
                throw C0RU.createAndThrow();
            }
            c46959MYd.A01(new C36497HVq(mDCoreResnapshotHandler$resnapshot$2, mDCoreAuthoritativeStoreV1Impl, (InterfaceC09350Kg) null, 14));
        }
        return C0Es.A00;
    }

    public static final void A01(MDCoreResnapshotHandler mDCoreResnapshotHandler, Integer num, Function1 function1) {
        if (mDCoreResnapshotHandler.A03.compareAndSet(false, true)) {
            C06E c06e = AbstractC41991JtM.A01;
            AbstractC41991JtM.A03(num, "execute_resnapshot", AwakeTimeSinceBootClock.INSTANCE.now());
            C24750yX.A0I("MDCoreResnapshotHandler", "Executing resnapshot");
            AbstractC42681u7.A02(null, null, new C43336Kdd(num, mDCoreResnapshotHandler, function1, (InterfaceC09350Kg) null, 1), AbstractC42831uN.A02(AbstractC42501to.A00), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29005Dkv c29005Dkv;
        MDCoreResnapshotHandler mDCoreResnapshotHandler;
        C46071LpY c46071LpY;
        Integer numA0k;
        Integer numA0k2;
        String str3;
        InterfaceC44802L6g interfaceC44802L6gA00;
        if (C29005Dkv.A01(7, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i2 = c29005Dkv.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(this, interfaceC09350Kg, 7);
            }
        }
        Object objA02 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i3 = c29005Dkv.A01;
        if (i3 == 0) {
            C0AX.A01(objA02);
            if (!this.A03.get()) {
                C06E c06e = AbstractC41991JtM.A01;
                AbstractC41991JtM.A01(AbstractC22352AkD.A0k(i), true, "thread_resnapshot");
                AbstractC41991JtM.A01(AbstractC22352AkD.A0k(i), str2, "resnapshot_reason");
                MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = this.A00;
                c29005Dkv.A02 = this;
                c29005Dkv.A03 = str;
                c29005Dkv.A00 = i;
                c29005Dkv.A01 = 1;
                objA02 = messengerMsysDbNetworkFetcher.A02(str, c29005Dkv);
                if (objA02 == c0ay) {
                    return c0ay;
                }
                mDCoreResnapshotHandler = this;
            }
            return C0Es.A00;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw AnonymousClass001.A0N();
                }
                i = c29005Dkv.A00;
                C0AX.A01(objA02);
                C06E c06e2 = AbstractC41991JtM.A01;
                numA0k = AbstractC22352AkD.A0k(i);
                numA0k2 = AbstractC22352AkD.A0k(i);
                str3 = "thread_resnapshot_request_success";
                AbstractC41991JtM.A01(numA0k2, numA0k, str3);
                AbstractC41991JtM.A02(AbstractC22352AkD.A0k(i), "thread_resnapshot", AwakeTimeSinceBootClock.INSTANCE.now());
                interfaceC44802L6gA00 = JGG.A00().A00(AbstractC22352AkD.A0k(i));
                if (interfaceC44802L6gA00 != null) {
                    C39412Ioc c39412Ioc = (C39412Ioc) interfaceC44802L6gA00;
                    C142236l4 c142236l4 = c39412Ioc.A03;
                    C24750yX.A0G(c142236l4, 0);
                    ((AbstractC56275RzR) c39412Ioc).A01.succeedForUserFlow(c142236l4, c39412Ioc, null);
                    C39412Ioc.A00(c39412Ioc);
                }
                return C0Es.A00;
            }
            i = c29005Dkv.A00;
            c46071LpY = (C46071LpY) c29005Dkv.A03;
            mDCoreResnapshotHandler = (MDCoreResnapshotHandler) c29005Dkv.A02;
            C0AX.A01(objA02);
            if (c46071LpY != null) {
                C06E c06e3 = AbstractC41991JtM.A01;
                numA0k = AbstractC22352AkD.A0k(i);
                numA0k2 = AbstractC22352AkD.A0k(i);
                str3 = "thread_resnapshot_request_failure";
                AbstractC41991JtM.A01(numA0k2, numA0k, str3);
                AbstractC41991JtM.A02(AbstractC22352AkD.A0k(i), "thread_resnapshot", AwakeTimeSinceBootClock.INSTANCE.now());
                interfaceC44802L6gA00 = JGG.A00().A00(AbstractC22352AkD.A0k(i));
                if (interfaceC44802L6gA00 != null) {
                }
                return C0Es.A00;
            }
            OYv oYv = mDCoreResnapshotHandler.A02;
            c29005Dkv.A02 = null;
            c29005Dkv.A03 = null;
            c29005Dkv.A00 = i;
            c29005Dkv.A01 = 3;
            if (oYv.DDc(c46071LpY, c29005Dkv) == c0ay) {
                return c0ay;
            }
            C06E c06e22 = AbstractC41991JtM.A01;
            numA0k = AbstractC22352AkD.A0k(i);
            numA0k2 = AbstractC22352AkD.A0k(i);
            str3 = "thread_resnapshot_request_success";
            AbstractC41991JtM.A01(numA0k2, numA0k, str3);
            AbstractC41991JtM.A02(AbstractC22352AkD.A0k(i), "thread_resnapshot", AwakeTimeSinceBootClock.INSTANCE.now());
            interfaceC44802L6gA00 = JGG.A00().A00(AbstractC22352AkD.A0k(i));
            if (interfaceC44802L6gA00 != null) {
            }
            return C0Es.A00;
        }
        i = c29005Dkv.A00;
        str = (String) c29005Dkv.A03;
        mDCoreResnapshotHandler = (MDCoreResnapshotHandler) c29005Dkv.A02;
        C0AX.A01(objA02);
        C46071LpY c46071LpY2 = (C46071LpY) objA02;
        OYv oYv2 = mDCoreResnapshotHandler.A02;
        c29005Dkv.A02 = mDCoreResnapshotHandler;
        c29005Dkv.A03 = c46071LpY2;
        c29005Dkv.A00 = i;
        c29005Dkv.A01 = 2;
        oYv2.ANh(null, str);
        c46071LpY = c46071LpY2;
        if (c46071LpY != null) {
        }
    }
}
