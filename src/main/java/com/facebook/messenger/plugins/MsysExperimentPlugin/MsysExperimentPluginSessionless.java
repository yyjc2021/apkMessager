package com.facebook.messenger.plugins.MsysExperimentPlugin;

import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1DO;
import p000X.C273518x;
import p000X.InterfaceC88924Cq;

/* loaded from: classes2.dex */
public class MsysExperimentPluginSessionless extends Sessionless {
    public final C0M4 mSessionlesMobileConfig;

    public MsysExperimentPluginSessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        super(messengerSessionlessMCPContext);
        this.mSessionlesMobileConfig = C273518x.A00(131090);
    }

    @Override // com.facebook.messenger.plugins.MsysExperimentPlugin.Sessionless
    /* renamed from: MsysExperimentPluginImpl_MsysExperimentMCIDatabaseHealthSamplingRate */
    public int mo98xb24be9c5(int i, boolean z) {
        InterfaceC88924Cq interfaceC88924CqA0N = C18N.A0N(this.mSessionlesMobileConfig);
        long jA0B = z ? C18N.A0B(interfaceC88924CqA0N, 18582596913401455L) : C18N.A0A(C1DO.A0A, interfaceC88924CqA0N, 18582596913401455L);
        if (jA0B > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jA0B;
    }

    @Override // com.facebook.messenger.plugins.MsysExperimentPlugin.Sessionless
    public boolean MsysExperimentPluginImpl_MsysExperimentUseComputeMD5V2(boolean z, boolean z2) {
        return true;
    }
}
