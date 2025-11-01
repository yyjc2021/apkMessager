package com.facebook.messenger.plugins.msysmobileconfigsessionedplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C272118f;

/* loaded from: classes2.dex */
public final class MsysMobileConfigSessionedPluginPremailbox extends Premailbox {
    public final MobileConfigUnsafeContext mobileConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysMobileConfigSessionedPluginPremailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(messengerSessionedMCPContext);
        C24750yX.A0G(messengerSessionedMCPContext, 1);
        this.mobileConfig = (MobileConfigUnsafeContext) C272118f.A01(16391);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigsessionedplugin.Premailbox
    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetBoolean */
    public boolean mo247x73914691(long j, boolean z) {
        return this.mobileConfig.AcD(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigsessionedplugin.Premailbox
    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetDouble */
    public double mo248xcd583048(long j, boolean z) {
        return this.mobileConfig.AkV(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigsessionedplugin.Premailbox
    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetInt32 */
    public int mo249x8b06bf37(long j, boolean z) {
        return (int) this.mobileConfig.AxU(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigsessionedplugin.Premailbox
    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetInt64 */
    public long mo250x8b06bf96(long j, boolean z) {
        return this.mobileConfig.AxU(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigsessionedplugin.Premailbox
    /* renamed from: MsysMobileConfigSessionedImpl_MCIMobileConfigExtensionSessionedGetString */
    public String mo251xe7361488(long j, boolean z) {
        return this.mobileConfig.BGU(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigsessionedplugin.Premailbox
    public void MsysMobileConfigSessionedPluginPremailboxExtensionsDestroy() {
    }
}
