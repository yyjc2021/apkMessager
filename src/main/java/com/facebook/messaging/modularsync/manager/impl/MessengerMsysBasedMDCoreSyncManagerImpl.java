package com.facebook.messaging.modularsync.manager.impl;

import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC43111us;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.C0NX;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2C4;
import p000X.C43081up;
import p000X.C43330KdX;
import p000X.C57187SiI;
import p000X.C57260Sjs;
import p000X.C58337TAl;
import p000X.C59931U0m;
import p000X.ECD;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC44487KxT;
import p000X.InterfaceC60136UAa;
import p000X.InterfaceC880948m;
import p000X.U6v;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class MessengerMsysBasedMDCoreSyncManagerImpl implements InterfaceC44487KxT {
    public final InterfaceC60136UAa coreSyncEventListener;
    public final U6v debugLogger;
    public final C57260Sjs deltaQueue;
    public final AtomicBoolean hasDoneIsUpToDateWithMsysCheck;
    public final C57187SiI mdCoreSyncEngineRouter;
    public final ECD msysFirstSubscribedAtSeqId;
    public final C58337TAl syncEngineCallbacks;
    public final int syncGroupId;
    public final boolean useMqtt;

    public MessengerMsysBasedMDCoreSyncManagerImpl(InterfaceC60136UAa interfaceC60136UAa, boolean z, U6v u6v, C57187SiI c57187SiI, int i) {
        AbstractC93764aE.A0k(1, interfaceC60136UAa, u6v, c57187SiI);
        this.coreSyncEventListener = interfaceC60136UAa;
        this.useMqtt = z;
        this.debugLogger = u6v;
        this.mdCoreSyncEngineRouter = c57187SiI;
        this.syncGroupId = i;
        this.msysFirstSubscribedAtSeqId = new C2C4();
        this.hasDoneIsUpToDateWithMsysCheck = AbstractC93744aC.A10();
        Integer num = C0RG.A00;
        C43081up c43081upA01 = AbstractC43061un.A01(AbstractC43031uk.A02(num));
        C59931U0m c59931U0m = new C59931U0m(this, 2);
        C57260Sjs c57260Sjs = new C57260Sjs();
        c57260Sjs.A01 = c43081upA01;
        c57260Sjs.A00 = c59931U0m;
        c57260Sjs.A03 = AbstractC43111us.A00(num, Integer.MAX_VALUE);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.deltaQueue = c57260Sjs;
        this.syncEngineCallbacks = new C58337TAl(this);
        configureSyncManager();
    }

    private final void configureSyncManager() {
        C57187SiI c57187SiI = this.mdCoreSyncEngineRouter;
        int i = this.syncGroupId;
        C58337TAl c58337TAl = this.syncEngineCallbacks;
        synchronized (c57187SiI) {
            C24750yX.A0G(c58337TAl, 1);
            ConcurrentHashMap concurrentHashMap = c57187SiI.A05;
            Integer numValueOf = Integer.valueOf(i);
            if (concurrentHashMap.containsKey(numValueOf)) {
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c57187SiI.A01)).ACl("MDCoreSyncEngineRouter: setCallbacksForSyncGroup trying to override existing registration", 554572420);
                interfaceC09250JqACl.A8c("error_message", AbstractC10760Rg.A0i("MDCoreSyncEngineRouter: setCallbacksForSyncGroup called for syncGroupId=", " but it already has callbacks registered", i));
                interfaceC09250JqACl.report();
            } else {
                concurrentHashMap.put(numValueOf, c58337TAl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTag() {
        return AbstractC10760Rg.A0R("MessengerMsysBasedMDCoreSyncManagerImpl[syncGroupId=", ']', this.syncGroupId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processDelta(byte[] bArr) {
        this.coreSyncEventListener.COF(bArr);
    }

    public final InterfaceC60136UAa getCoreSyncEventListener() {
        return this.coreSyncEventListener;
    }

    public final U6v getDebugLogger() {
        return this.debugLogger;
    }

    public final C57187SiI getMdCoreSyncEngineRouter() {
        return this.mdCoreSyncEngineRouter;
    }

    public final int getSyncGroupId() {
        return this.syncGroupId;
    }

    public final boolean getUseMqtt() {
        return this.useMqtt;
    }

    public void triggerHighSignalSync() {
        C24750yX.A0I(getTag(), "triggerHighSignalSync");
    }

    @Override // p000X.InterfaceC44487KxT
    public synchronized void triggerSyncWithSequenceId(long j, MDCoreSyncConfig mDCoreSyncConfig, boolean z) {
        C24750yX.A0I(getTag(), AbstractC10760Rg.A0W("triggerSyncWithSequenceId with sequenceId: ", j));
        if (this.hasDoneIsUpToDateWithMsysCheck.getAndSet(true)) {
            C24750yX.A0I(getTag(), AbstractC10760Rg.A0W("isUpToDateWithMsys check has already been done, will start processing deltas. mdCoreSeqId=", j));
            this.deltaQueue.A00();
        } else {
            AbstractC42681u7.A02(null, null, new C43330KdX(this, null, 9, j), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
        }
    }

    @Override // p000X.InterfaceC44487KxT
    public synchronized void unsubscribeFromSync() {
        C24750yX.A0I(getTag(), "unsubscribeFromSync");
        C57260Sjs c57260Sjs = this.deltaQueue;
        synchronized (c57260Sjs) {
            InterfaceC880948m interfaceC880948m = c57260Sjs.A02;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            c57260Sjs.A02 = null;
        }
    }
}
