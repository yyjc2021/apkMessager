package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.initparams.AiComposerPreviewMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZF implements InterfaceC164527mK {
    public HashSet A00 = null;
    public boolean A01;
    public final ThreadKey A02;
    public final HeterogeneousMap A03;
    public final Map A04;

    public DZF(ThreadKey threadKey, HeterogeneousMap heterogeneousMap, Map map) {
        this.A04 = map;
        this.A02 = threadKey;
        this.A03 = heterogeneousMap;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(MessageSentEvent.class);
        this.A00 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiComposerPreviewPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        AiComposerPreviewMetadata aiComposerPreviewMetadata;
        EnumC52252Pix enumC52252PixA01;
        if (composerEvent instanceof MessageSentEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            ThreadKey threadKey = this.A02;
            Map map = this.A04;
            HeterogeneousMap heterogeneousMap = this.A03;
            C24750yX.A0I(interfaceC1518978u, threadKey);
            interfaceC1518978u.Cvj(new C70q(null));
            InterfaceC118405he interfaceC118405he = map != null ? (InterfaceC118405he) map.get(C28486Dbc.A00) : null;
            GenAIPromptContextMetadata genAIPromptContextMetadata = interfaceC118405he instanceof GenAIPromptContextMetadata ? (GenAIPromptContextMetadata) interfaceC118405he : null;
            OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = (OnThreadOpenLoadPreviewParamsMetadata) heterogeneousMap.A00(OnThreadOpenLoadPreviewParamsMetadata.A01);
            if (onThreadOpenLoadPreviewParamsMetadata == null || (aiComposerPreviewMetadata = onThreadOpenLoadPreviewParamsMetadata.A00) == null || aiComposerPreviewMetadata.A02 != C0RG.A01 || genAIPromptContextMetadata == null) {
                return;
            }
            String str = genAIPromptContextMetadata.A06;
            Integer num = genAIPromptContextMetadata.A01;
            if (str == null || num == null) {
                return;
            }
            FbUserSession fbUserSessionA02 = C1BN.A02();
            C113225St c113225St = (C113225St) C272118f.A01(68529);
            String str2 = aiComposerPreviewMetadata.A05;
            if (str2 != null) {
                Pio pioA03 = AbstractC53952Qjk.A03(str2);
                String str3 = aiComposerPreviewMetadata.A03;
                if (str3 == null || (enumC52252PixA01 = AbstractC53952Qjk.A01(str3)) == null) {
                    return;
                }
                C24750yX.A0G(fbUserSessionA02, 0);
                C113225St.A00(enumC52252PixA01, pioA03, null, EnumC40070Izk.A0C, EnumC26019CNt.BOTTOM_SHEET, CO1.A01, threadKey, c113225St, null);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
