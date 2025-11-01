package com.facebook.messenger.plugins.scamdetectionplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.messenger.plugins.scamdetectionplugin.ScamDetectionPluginCallbacks;
import com.facebook.msys.mci.AccountSession;
import com.mcftypeholder.McfTypeHolder;
import p000X.MEQ;
import p000X.MER;

/* loaded from: classes9.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    private void ScamDetectionPlugin_ODIEScamPredictionPredictJNI(McfTypeHolder mcfTypeHolder, McfTypeHolder mcfTypeHolder2, ScamDetectionPluginCallbacks.ODIEScamPredictionCallback oDIEScamPredictionCallback) {
        ScamDetectionPlugin_ODIEScamPredictionPredict(new MEQ(-2043764435, mcfTypeHolder), new MER(389993721, mcfTypeHolder2), oDIEScamPredictionCallback);
    }

    public void ScamDetectionPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    public abstract void ScamDetectionPlugin_ODIEScamPredictionPredict(MEQ meq, MER mer, ScamDetectionPluginCallbacks.ODIEScamPredictionCallback oDIEScamPredictionCallback);
}
