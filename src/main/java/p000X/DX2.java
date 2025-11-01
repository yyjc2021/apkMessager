package p000X;

import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.ImagineComposerEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAIBotDiscoverEvent;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class DX2 implements InterfaceC162977jh {
    public final /* synthetic */ C4s A00;

    public DX2(C4s c4s) {
        this.A00 = c4s;
    }

    @Override // p000X.InterfaceC162977jh
    public List CjW(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
        C72O c72o;
        C4s c4s = this.A00;
        ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) c4s.A0N.A00(ThreadViewAiBotParamsMetadata.A10);
        if (threadViewAiBotParamsMetadata != null && threadViewAiBotParamsMetadata.A0W) {
            return C17700kr.A00;
        }
        if (C4s.A03(c4s)) {
            long jA0B = C18N.A0B(c4s.A0Q(), 36605091435781584L);
            c72o = new C72O(null, new LaunchAIBotDiscoverEvent(), null, null, new C2ZU(jA0B == 1 ? EnumC34131dQ.A65 : jA0B == 2 ? EnumC34131dQ.A7v : jA0B == 3 ? EnumC34131dQ.A1N : EnumC34131dQ.A5D), 2132021711, -1, true);
        } else {
            c72o = null;
        }
        return AbstractC93734aB.A1E(new C72O[]{c72o, C4s.A0B(c4s) ? new C72O(null, new ImagineComposerEvent(), null, null, new C2ZU(EnumC34131dQ.A3y), 2132023738, -1, true) : null, C4s.A0A(c4s) ? AbstractC26580Cg5.A00(new C2ZU(EnumC34131dQ.A4Q)) : null, C4s.A00(c4s), C4s.A02(c4s, interfaceC1518978u), C4s.A01(c4s, capabilities, interfaceC1518978u)});
    }
}
