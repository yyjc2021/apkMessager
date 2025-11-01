package com.facebook.messenger.plugins.channelhealthapphttpproberplugin;

import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginCallbacks;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p000X.C0K8;
import p000X.C114095Ww;
import p000X.C114115Wz;
import p000X.C24080wt;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes4.dex */
public final class ChannelHealthAppHttpProberPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C24080wt(ChannelHealthAppHttpProberPluginPostmailbox.class, "httpProber", "<v#0>", 0)};
    public static final C114095Ww Companion = new C114095Ww();
    public static final long PROBE_TIMEOUT_MS = 8000;
    public static final String TAG = "ChannelHealthAppHttpProberPluginPostmailbox";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelHealthAppHttpProberPluginPostmailbox(AccountSession accountSession) {
        super(accountSession);
        C24750yX.A0G(accountSession, 1);
    }

    /* renamed from: ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpPerformProbe$lambda$0 */
    public static final C114115Wz m100xc0a9e65e(C273418w c273418w) {
        return (C114115Wz) c273418w.A00.get();
    }

    @Override // com.facebook.messenger.plugins.channelhealthapphttpproberplugin.Postmailbox
    /* renamed from: ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpIsProberAvailable */
    public boolean mo102x15d9d633() {
        return true;
    }

    @Override // com.facebook.messenger.plugins.channelhealthapphttpproberplugin.Postmailbox
    /* renamed from: ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpPerformProbe */
    public void mo103x8861b079(final Object obj, final ChannelHealthAppHttpProberPluginCallbacks.ChannelHealthAppHttpPerformProbeCallback channelHealthAppHttpPerformProbeCallback) {
        C24750yX.A0G(channelHealthAppHttpPerformProbeCallback, 1);
        Executor executor = (Executor) C272118f.A01(16422);
        final C273418w c273418wA00 = C273318u.A00(68885);
        executor.execute(new Runnable() { // from class: X.5Wy
            public static final String __redex_internal_original_name = "ChannelHealthAppHttpProberPluginPostmailbox$ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpPerformProbe$1";

            @Override // java.lang.Runnable
            public final void run() {
                final C0BN c0bn = new C0BN();
                try {
                    c0bn.element = ((Boolean) ChannelHealthAppHttpProberPluginPostmailbox.m100xc0a9e65e(c273418wA00).A00().get(ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS, TimeUnit.MILLISECONDS)).booleanValue();
                } catch (Exception e) {
                    e.getMessage();
                }
                final ChannelHealthAppHttpProberPluginCallbacks.ChannelHealthAppHttpPerformProbeCallback channelHealthAppHttpPerformProbeCallback2 = channelHealthAppHttpPerformProbeCallback;
                final Object obj2 = obj;
                Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.5X1
                    public static final String __redex_internal_original_name = "ChannelHealthAppHttpProberPluginPostmailbox$ChannelHealthAppHttpProberPlugin_ChannelHealthAppHttpPerformProbe$1$1";

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("ChannelHealthAppHttpPerformProbe");
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        channelHealthAppHttpPerformProbeCallback2.run(obj2, c0bn.element, C05A.A0E());
                    }
                }, 0, 0L, false);
            }
        });
    }
}
