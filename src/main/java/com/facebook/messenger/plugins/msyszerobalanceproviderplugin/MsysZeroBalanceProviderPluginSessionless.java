package com.facebook.messenger.plugins.msyszerobalanceproviderplugin;

import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EnumC57432hl;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class MsysZeroBalanceProviderPluginSessionless extends Sessionless {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MsysZeroBalanceProviderPluginSessionless.class, "holder", "getHolder()Lcom/facebook/zero/zerobalance/holder/ZeroBalanceStateHolder;"), new C072509z(MsysZeroBalanceProviderPluginSessionless.class, "mobileConfig", "getMobileConfig()Lcom/facebook/mobileconfig/factory/module/UserIdMetaConfig;")};
    public final C273418w holder$delegate;
    public final C273418w mobileConfig$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysZeroBalanceProviderPluginSessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        super(messengerSessionlessMCPContext);
        C24750yX.A0G(messengerSessionlessMCPContext, 1);
        this.holder$delegate = C273518x.A00(65998);
        this.mobileConfig$delegate = C273518x.A00(131091);
    }

    private final ZeroBalancePingController getHolder() {
        return (ZeroBalancePingController) this.holder$delegate.A00.get();
    }

    private final InterfaceC90164Io getMobileConfig() {
        return (InterfaceC90164Io) this.mobileConfig$delegate.A00.get();
    }

    @Override // com.facebook.messenger.plugins.msyszerobalanceproviderplugin.Sessionless
    /* renamed from: MsysZeroBalanceProviderPluginImpl_MsysZeroBalanceProviderCopyZeroBalanceState */
    public String mo273xec960670() {
        if (!((MobileConfigUnsafeContext) getMobileConfig()).Ac4(36322967919152700L)) {
            return null;
        }
        ZeroBalancePingController holder = getHolder();
        return (holder.A03 ? holder.A05() : holder.A01).logEvent;
    }

    @Override // com.facebook.messenger.plugins.msyszerobalanceproviderplugin.Sessionless
    /* renamed from: MsysZeroBalanceProviderPluginImpl_MsysZeroBalanceProviderIsZeroBalance */
    public boolean mo274xfc20624c() {
        if (!((MobileConfigUnsafeContext) getMobileConfig()).Ac4(36322967919152700L)) {
            return false;
        }
        ZeroBalancePingController holder = getHolder();
        EnumC57432hl enumC57432hlA05 = holder.A03 ? holder.A05() : holder.A01;
        return enumC57432hlA05 == EnumC57432hl.NO_BALANCE || enumC57432hlA05 == EnumC57432hl.FB_BALANCE;
    }
}
