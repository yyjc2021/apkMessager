package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.facebook.rsys.metaaivoicestate.gen.MetaAiConnectState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceCommand;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.metaaivoicestate.gen.UgcBotChangeResult;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22356AkH;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C24750yX;
import p000X.C25816CEc;
import p000X.C78333kU;
import p000X.C80113nm;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MetaAiVoiceStateProxyImpl extends MetaAiVoiceStateProxy {
    public C80113nm A00;
    public C0WC A01;
    public C0WC A02;
    public C0WC A03;
    public C0WF A04;
    public C0WF A05;

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onConnected(MetaAiConnectState metaAiConnectState) {
        C24750yX.A0G(metaAiConnectState, 0);
        AbstractC22356AkH.A1U(this.A01, metaAiConnectState);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onUgcBotChangeResult(UgcBotChangeResult ugcBotChangeResult) {
        C24750yX.A0G(ugcBotChangeResult, 0);
        AbstractC22356AkH.A1U(this.A03, ugcBotChangeResult);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onUpdate(MetaAiVoiceState metaAiVoiceState) {
        C24750yX.A0G(metaAiVoiceState, 0);
        Function1 function1 = this.A00.A00;
        int i = metaAiVoiceState.state;
        C25816CEc c25816CEc = new C25816CEc();
        c25816CEc.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c25816CEc);
        AbstractC22356AkH.A1U(this.A02, metaAiVoiceState);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onVoiceCommand(MetaAiVoiceCommand metaAiVoiceCommand) {
        C24750yX.A0G(metaAiVoiceCommand, 0);
        C78333kU.A00.A03("MetaAiVoiceStateProxyImpl", AbstractC10760Rg.A0H(metaAiVoiceCommand.commandType, "Received voice command: commandId=", metaAiVoiceCommand.commandId, ", commandType="));
    }
}
