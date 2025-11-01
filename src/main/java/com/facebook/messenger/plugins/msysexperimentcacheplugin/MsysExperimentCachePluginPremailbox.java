package com.facebook.messenger.plugins.msysexperimentcacheplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Map;
import p000X.AbstractC50862Ofx;
import p000X.C0RU;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C25040zi;
import p000X.C272118f;

/* loaded from: classes2.dex */
public final class MsysExperimentCachePluginPremailbox extends Premailbox {
    public final MobileConfigUnsafeContext mobileConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysExperimentCachePluginPremailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(messengerSessionedMCPContext);
        C24750yX.A0G(messengerSessionedMCPContext, 1);
        this.mobileConfig = (MobileConfigUnsafeContext) C272118f.A01(16391);
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCopyGKCache */
    public byte[] mo193xf2c57bb6() {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCreate */
    public void mo194x7105d10f(byte[] bArr, Map map, Map map2) {
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheCreateWithExistingCache */
    public void mo195xc248842(Object obj) {
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetGKValue */
    public int mo196xa268196a(int i, PrivacyContext privacyContext) {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetInternalObject_DO_NOT_USE */
    public Object mo197xfe9fe707() {
        throw new C25040zi(AbstractC50862Ofx.A00(20));
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigBoolean */
    public boolean mo198xfc5c6fe1(long j, boolean z, boolean z2) {
        return this.mobileConfig.AcE(z2 ? C1DO.A09 : C1DO.A0A, j, z);
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigBoolean__DEPRECATED */
    public boolean mo199x9abfabf4(String str, String str2, boolean z, boolean z2) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigCacheIsSet */
    public boolean mo200xae15261d() {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigDouble */
    public double mo201x34da9cf8(long j, double d, boolean z) {
        return this.mobileConfig.AkU(z ? C1DO.A09 : C1DO.A0A, d, j);
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigDouble__DEPRECATED */
    public double mo202x7c27ee8b(String str, String str2, double d, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt32 */
    public int mo203xc82bfc87(long j, int i, boolean z) {
        return (int) this.mobileConfig.AxT(z ? C1DO.A09 : C1DO.A0A, j, i);
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt32__DEPRECATED */
    public int mo204x78936f9a(String str, String str2, int i, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt64 */
    public long mo205xc82bfce6(long j, long j2, boolean z) {
        return this.mobileConfig.AxT(z ? C1DO.A09 : C1DO.A0A, j, j2);
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigInt64__DEPRECATED */
    public long mo206xfb32d979(String str, String str2, long j, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigString */
    public String mo207x4eb88138(long j, String str, boolean z) {
        String strBGV = this.mobileConfig.BGV(z ? C1DO.A09 : C1DO.A0A, "9&ITur@o#MI3uv38", j);
        if (strBGV != null) {
            return !strBGV.equals("9&ITur@o#MI3uv38") ? strBGV : str;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheGetMobileConfigString__DEPRECATED */
    public String mo208x51172cb(String str, String str2, String str3, boolean z) {
        throw new IllegalAccessError("Deprecated method should not be used.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogExperimentExposure */
    public void mo209x74604e15(String str) {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogMobileConfigExposure */
    public void mo210xb53fc15c(long j) {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheLogMobileConfigExposure__DEPRECATED */
    public void mo211x25259cef(String str, String str2) {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheSetGKCache */
    public void mo212x14cd84ef(byte[] bArr, PrivacyContext privacyContext) {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    /* renamed from: MCIExtensionExperimentCacheImpl_MCIExtensionExperimentCacheSetMobileConfigCache */
    public boolean mo213xa36759ef(Map map, Map map2, PrivacyContext privacyContext) {
        throw new C25040zi("This is not supposed to be used on Android.");
    }

    @Override // com.facebook.messenger.plugins.msysexperimentcacheplugin.Premailbox
    public void MsysExperimentCachePluginPremailboxExtensionsDestroy() {
    }
}
