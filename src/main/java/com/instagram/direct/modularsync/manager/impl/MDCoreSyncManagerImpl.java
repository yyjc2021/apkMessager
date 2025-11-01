package com.instagram.direct.modularsync.manager.impl;

import com.facebook.msys.mci.AccountSession;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncEngineTarget;
import com.instagram.direct.modularsync.sploader.MDCoreSpLoader;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgejniDispatcher;
import com.msys.mci.executionMCFBridgejniDispatcher;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC53297QAy;
import p000X.AbstractC56275RzR;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C18N;
import p000X.C1RM;
import p000X.C24750yX;
import p000X.C50250OIm;
import p000X.C56698SSh;
import p000X.C56699SSi;
import p000X.C56701SSk;
import p000X.C56703SSm;
import p000X.C56705SSo;
import p000X.C56707SSq;
import p000X.C56709SSs;
import p000X.C56711SSu;
import p000X.C56713SSw;
import p000X.C56714SSx;
import p000X.C57723Sty;
import p000X.C5I4;
import p000X.InterfaceC44487KxT;
import p000X.InterfaceC44626Kzk;
import p000X.InterfaceC60136UAa;
import p000X.InterfaceC60206UDl;
import p000X.TRd;
import p000X.U6v;

/* loaded from: classes11.dex */
public final class MDCoreSyncManagerImpl implements InterfaceC44487KxT {
    public static final C57723Sty Companion = new C57723Sty();
    public final String DEBUG_LOG_TAG;
    public final AccountSession accountSession;
    public final InterfaceC60136UAa coreSyncEventListener;
    public final U6v debugLogger;
    public final int kMemoryCacheCapacityBytes;
    public C56698SSh mdCoreSyncEngine;
    public final MDCoreSyncEngineTarget targetNetwork;
    public final boolean useMqtt;

    public MDCoreSyncManagerImpl(AccountSession accountSession, InterfaceC60136UAa interfaceC60136UAa, boolean z, MDCoreSyncEngineTarget mDCoreSyncEngineTarget, U6v u6v) {
        this.accountSession = accountSession;
        this.coreSyncEventListener = interfaceC60136UAa;
        this.useMqtt = z;
        this.targetNetwork = mDCoreSyncEngineTarget;
        this.debugLogger = u6v;
        this.kMemoryCacheCapacityBytes = 51200;
        this.DEBUG_LOG_TAG = "MDCoreSyncManagerImpl";
    }

    private final void configureSyncManagerWithAccountSession(MDCoreSyncEngineTarget mDCoreSyncEngineTarget, boolean z) {
        int i;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Configure syncManager: targetNetwork=");
        sbA0k.append(mDCoreSyncEngineTarget);
        C24750yX.A0I("MDCoreSyncManagerImpl", AbstractC50864Ofz.A17(", isSkipSyncIfNoNetwork=", sbA0k, z));
        InterfaceC60206UDl interfaceC60206UDlA00 = TRd.A00();
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A05(c56714SSx.A0A, "configure_sync_manager_with_account_session", c56714SSx);
        }
        int iOrdinal = mDCoreSyncEngineTarget.ordinal();
        if (iOrdinal == 0) {
            i = 0;
        } else if (iOrdinal == 1) {
            i = 1;
        } else if (iOrdinal == 2) {
            i = 3;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            i = 2;
        }
        C02M.A05("MDCSM.executionSessionQueued", -266304973);
        C56699SSi c56699SSi = new C56699SSi(-225111308, executionMCFBridgejniDispatcher.MCIAccountSessionGetMCIExecutionSessionedQueueForDatabaseNative(this.accountSession));
        C02M.A00(1615748812);
        C02M.A05("MDCSM.spLoader", 393972228);
        Object objCreateSpLoaderFunction = MDCoreSpLoader.createSpLoaderFunction();
        Object objCreateSpLoaderContext = MDCoreSpLoader.createSpLoaderContext(this.kMemoryCacheCapacityBytes);
        C02M.A00(281089967);
        C02M.A05("MDCSM.SyncEngineCreate", 508151558);
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx2 = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A05(c56714SSx2.A0A, "sync_engine_create", c56714SSx2);
        }
        this.mdCoreSyncEngine = new C56698SSh(18887674, MDCoreSyncEngineMCFBridgejniDispatcher.MDCoreSyncEngineCreateNative(this.accountSession, c56699SSi, i, new C56711SSu(this), new C56705SSo(this), new C56707SSq(this), new C56701SSk(this), new C56703SSm(this), new C56709SSs(this), new C56713SSw(this), objCreateSpLoaderFunction, objCreateSpLoaderContext, z));
        C02M.A00(-471995652);
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx3 = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A04(c56714SSx3.A0A, "sync_engine_create", c56714SSx3);
        }
        C02M.A05("MDCSM.SyncEngineOpen", 1496850003);
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx4 = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A05(c56714SSx4.A0A, "sync_engine_open_and_configure", c56714SSx4);
        }
        C56698SSh c56698SSh = this.mdCoreSyncEngine;
        C1RM.A00(c56698SSh);
        MDCoreSyncEngineMCFBridgejniDispatcher.MDCoreSyncEngineOpenAndConfigureNative(c56698SSh, this.accountSession, this.useMqtt);
        C02M.A00(-799281419);
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx5 = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A04(c56714SSx5.A0A, "sync_engine_open_and_configure", c56714SSx5);
            if (c56714SSx5.A07 != null) {
                C56714SSx.A06(c56714SSx5, "is_app_backgrounded_debugging_on_sync_manager", false);
            }
            AbstractC56275RzR.A04(c56714SSx5.A0A, "configure_sync_manager_with_account_session", c56714SSx5);
        }
    }

    public static final MDCoreSyncManagerImpl createInstance(AccountSession accountSession, InterfaceC60136UAa interfaceC60136UAa, boolean z, U6v u6v) {
        C24750yX.A0I(accountSession, interfaceC60136UAa);
        C24750yX.A0G(u6v, 3);
        return new MDCoreSyncManagerImpl(accountSession, interfaceC60136UAa, z, MDCoreSyncEngineTarget.A03, u6v);
    }

    private final C56705SSo deltaCallback() {
        return new C56705SSo(this);
    }

    private final C56709SSs fatalErrorHandler() {
        return new C56709SSs(this);
    }

    private final C56701SSk irisSubscribeCallback() {
        return new C56701SSk(this);
    }

    private final C56703SSm irisUnsubscribeCallback() {
        return new C56703SSm(this);
    }

    private final C56711SSu requestCallback() {
        return new C56711SSu(this);
    }

    private final C56707SSq resnapshotCallback() {
        return new C56707SSq(this);
    }

    private final C56713SSw shouldExecuteSyncCallback() {
        return new C56713SSw(this);
    }

    private final void triggerSyncWithIgnitionSyncManager(long j, MDCoreSyncConfig mDCoreSyncConfig, boolean z) {
        C24750yX.A0I(this.DEBUG_LOG_TAG, AbstractC10760Rg.A0W("MDCoreSyncManagerImpl triggerSyncWithIgnitionSyncManager with sequenceId: ", j));
        String strA01 = C5I4.A03.A01(mDCoreSyncConfig.A01, AbstractC53297QAy.A00(C50250OIm.A00));
        InterfaceC44626Kzk.A00.A00(this.accountSession.getAuthData().getFacebookUserID());
        InterfaceC60206UDl interfaceC60206UDlA00 = TRd.A00();
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A05(c56714SSx.A0A, "sync_engine_execute_sync", c56714SSx);
        }
        C56698SSh c56698SSh = this.mdCoreSyncEngine;
        C1RM.A00(c56698SSh);
        MDCoreSyncEngineMCFBridgejniDispatcher.MDCoreSyncEngineExecuteSyncNative(c56698SSh, Long.valueOf(j), strA01, z, null);
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx2 = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A04(c56714SSx2.A0A, "sync_engine_execute_sync", c56714SSx2);
        }
    }

    public static /* synthetic */ void triggerSyncWithIgnitionSyncManager$default(MDCoreSyncManagerImpl mDCoreSyncManagerImpl, long j, MDCoreSyncConfig mDCoreSyncConfig, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        mDCoreSyncManagerImpl.triggerSyncWithIgnitionSyncManager(j, mDCoreSyncConfig, z);
    }

    public final AccountSession getAccountSession() {
        return this.accountSession;
    }

    public final InterfaceC60136UAa getCoreSyncEventListener() {
        return this.coreSyncEventListener;
    }

    public final U6v getDebugLogger() {
        return this.debugLogger;
    }

    public final MDCoreSyncEngineTarget getTargetNetwork() {
        return this.targetNetwork;
    }

    public final boolean getUseMqtt() {
        return this.useMqtt;
    }

    public void triggerHighSignalSync() {
        C56698SSh c56698SSh = this.mdCoreSyncEngine;
        if (c56698SSh != null) {
            C24750yX.A0I(this.DEBUG_LOG_TAG, "Triggering high signal sync");
            MDCoreSyncEngineMCFBridgejniDispatcher.MDCoreSyncEngineExecuteHighSignalSyncNative(c56698SSh);
        }
    }

    @Override // p000X.InterfaceC44487KxT
    public synchronized void triggerSyncWithSequenceId(long j, MDCoreSyncConfig mDCoreSyncConfig, boolean z) {
        C24750yX.A0G(mDCoreSyncConfig, 1);
        if (this.mdCoreSyncEngine == null) {
            configureSyncManagerWithAccountSession(this.targetNetwork, mDCoreSyncConfig.A02);
        }
        C02M.A05("MDCSM.triggerSync", 923092752);
        String str = this.DEBUG_LOG_TAG;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Triggering sync with seqId ");
        sbA0k.append(j);
        C24750yX.A0I(str, AbstractC50864Ofz.A17(", skipSequenceIdComparison ", sbA0k, z));
        if (this.mdCoreSyncEngine != null) {
            triggerSyncWithIgnitionSyncManager(j, mDCoreSyncConfig, z);
        }
        C02M.A00(-1382580572);
    }

    @Override // p000X.InterfaceC44487KxT
    public synchronized void unsubscribeFromSync() {
        C24750yX.A0I(this.DEBUG_LOG_TAG, "MDCoreSyncManagerImpl unsubscribeFromSync");
        C56698SSh c56698SSh = this.mdCoreSyncEngine;
        if (c56698SSh != null) {
            MDCoreSyncEngineMCFBridgejniDispatcher.MDCoreSyncEngineUnsubscribeNative(c56698SSh);
        }
    }

    public /* synthetic */ MDCoreSyncManagerImpl(AccountSession accountSession, InterfaceC60136UAa interfaceC60136UAa, boolean z, MDCoreSyncEngineTarget mDCoreSyncEngineTarget, U6v u6v, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(accountSession, interfaceC60136UAa, z, (i & 8) != 0 ? MDCoreSyncEngineTarget.A03 : mDCoreSyncEngineTarget, u6v);
    }

    public /* synthetic */ MDCoreSyncManagerImpl(AccountSession accountSession, InterfaceC60136UAa interfaceC60136UAa, boolean z, MDCoreSyncEngineTarget mDCoreSyncEngineTarget, U6v u6v, DefaultConstructorMarker defaultConstructorMarker) {
        this(accountSession, interfaceC60136UAa, z, mDCoreSyncEngineTarget, u6v);
    }
}
