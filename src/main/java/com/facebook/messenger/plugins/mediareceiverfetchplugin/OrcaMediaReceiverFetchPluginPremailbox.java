package com.facebook.messenger.plugins.mediareceiverfetchplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.messenger.plugins.mediareceiverfetchplugin.OrcaMediaReceiverFetchPluginCallbacks;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.C24750yX;
import p000X.C34813Gfn;
import p000X.C58942TfQ;
import p000X.C66T;

/* loaded from: classes11.dex */
public final class OrcaMediaReceiverFetchPluginPremailbox extends Premailbox {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrcaMediaReceiverFetchPluginPremailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(messengerSessionedMCPContext);
        C24750yX.A0G(messengerSessionedMCPContext, 1);
    }

    @Override // com.facebook.messenger.plugins.mediareceiverfetchplugin.Premailbox
    public void OrcaMediaReceiverFetchPluginPremailboxExtensionsDestroy() {
    }

    @Override // com.facebook.messenger.plugins.mediareceiverfetchplugin.Premailbox
    public void OrcaMediaReceiverFetchPlugin_MediaReceiverFetchExecute(String str, OrcaMediaReceiverFetchPluginCallbacks.MediaReceiverFetchExecutionCallback mediaReceiverFetchExecutionCallback) {
        C24750yX.A0I(str, mediaReceiverFetchExecutionCallback);
        C66T c66t = (C66T) AbstractC29061Hl.A06(this.mAppContext.fbUserSession, 99496);
        c66t.A02.A02(new C34813Gfn(c66t, new C58942TfQ(mediaReceiverFetchExecutionCallback), str), null, null, AbstractC93724aA.A00(757));
    }
}
