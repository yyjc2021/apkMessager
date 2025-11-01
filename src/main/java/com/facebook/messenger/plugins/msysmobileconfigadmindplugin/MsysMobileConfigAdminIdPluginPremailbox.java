package com.facebook.messenger.plugins.msysmobileconfigadmindplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C272118f;

/* loaded from: classes4.dex */
public final class MsysMobileConfigAdminIdPluginPremailbox extends Premailbox {
    public final MobileConfigUnsafeContext mobileConfigAdminId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysMobileConfigAdminIdPluginPremailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(messengerSessionedMCPContext);
        C24750yX.A0G(messengerSessionedMCPContext, 1);
        this.mobileConfigAdminId = (MobileConfigUnsafeContext) C272118f.A01(65775);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigadmindplugin.Premailbox
    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetBoolean */
    public boolean mo237x3cc55b3b(long j, boolean z) {
        if (z) {
            this.mobileConfigAdminId.AcD(C1DO.A09, j);
        }
        return this.mobileConfigAdminId.AcD(C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigadmindplugin.Premailbox
    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetDouble */
    public double mo238xe459de5e(long j, boolean z) {
        return this.mobileConfigAdminId.AkV(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigadmindplugin.Premailbox
    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetInt32 */
    public int mo239x28abf661(long j, boolean z) {
        return (int) this.mobileConfigAdminId.AxU(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigadmindplugin.Premailbox
    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetInt64 */
    public long mo240x28abf6c0(long j, boolean z) {
        return this.mobileConfigAdminId.AxU(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigadmindplugin.Premailbox
    /* renamed from: MsysMobileConfigAdminIdImpl_MCIMobileConfigExtensionAdminIdGetString */
    public String mo241xfe37c29e(long j, boolean z) {
        return this.mobileConfigAdminId.BGU(z ? C1DO.A09 : C1DO.A0A, j);
    }

    @Override // com.facebook.messenger.plugins.msysmobileconfigadmindplugin.Premailbox
    public void MsysMobileConfigAdminIdPluginPremailboxExtensionsDestroy() {
    }
}
