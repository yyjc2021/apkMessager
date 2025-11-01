package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84G, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84G implements InterfaceC22350AkB {
    public static final Set A01;
    public final ThreadKey A00;

    static {
        Set setSingleton = Collections.singleton("xma_prompt_open_viewer_for_text");
        C24750yX.A0C(setSingleton);
        A01 = setSingleton;
    }

    @NeverInline
    public C84G(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Long l;
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        if (!interfaceC875145mA00.Baj()) {
            return false;
        }
        C9IM c9im = (C9IM) c113955Wf.B09(C134006Qz.A00);
        B5M.A07.A00(interfaceC875145mA00, new PromptArgs(this.A00, c113955Wf.A0E, String.valueOf(c130906Du.A05), ((AbstractC187088rA) c113955Wf).A08, (c9im == null || (l = c9im.A00) == null) ? 0L : l.longValue(), ((AbstractC187088rA) c113955Wf).A0F, false));
        return true;
    }
}
