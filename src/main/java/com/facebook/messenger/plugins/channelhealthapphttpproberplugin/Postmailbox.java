package com.facebook.messenger.plugins.channelhealthapphttpproberplugin;

import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginCallbacks;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes4.dex */
public abstract class Postmailbox {
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession) {
        this.mPluginContext = accountSession;
    }

    /* renamed from: ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpIsProberAvailableJNI */
    private boolean m104xd0e6b872() {
        return true;
    }

    /* renamed from: ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpPerformProbeJNI */
    private void m105xe038706c(Object obj, ChannelHealthAppHttpProberPluginCallbacks.ChannelHealthAppHttpPerformProbeCallback channelHealthAppHttpPerformProbeCallback) {
        mo103x8861b079(obj, channelHealthAppHttpPerformProbeCallback);
    }

    public void ChannelHealthAppHttpProberPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    /* renamed from: ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpIsProberAvailable */
    public abstract boolean mo102x15d9d633();

    /* renamed from: ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpPerformProbe */
    public abstract void mo103x8861b079(Object obj, ChannelHealthAppHttpProberPluginCallbacks.ChannelHealthAppHttpPerformProbeCallback channelHealthAppHttpPerformProbeCallback);
}
