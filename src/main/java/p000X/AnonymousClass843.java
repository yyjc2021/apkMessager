package p000X;

import android.view.View;
import com.facebook.messaging.mentions.xma.MentionXMACTAFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: X.843, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass843 implements InterfaceC22350AkB {
    public static final Set A01;
    public final C62082rd A00;

    static {
        Set setSingleton = Collections.singleton("xma_mention_reshare_cta");
        C24750yX.A0C(setSingleton);
        A01 = setSingleton;
    }

    @NeverInline
    public AnonymousClass843(C62082rd c62082rd) {
        C24750yX.A0G(c62082rd, 1);
        this.A00 = c62082rd;
    }

    public static final void A00(AnonymousClass843 anonymousClass843, String str) {
        C24750yX.A0G(str, 0);
        MentionXMACTAFragment mentionXMACTAFragment = new MentionXMACTAFragment();
        mentionXMACTAFragment.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b("story_id", str)));
        mentionXMACTAFragment.A0x(anonymousClass843.A00.getChildFragmentManager(), "MentionXMACTAFragment");
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        List list;
        C186318pn c186318pn;
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (!A01.contains(c130906Du.A06)) {
            return false;
        }
        C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
        InterfaceC21909AcT interfaceC21909AcT = (c186288pk == null || (list = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) list.get(0)) == null) ? null : (InterfaceC21909AcT) c186318pn.A01;
        C24750yX.A0K(interfaceC21909AcT, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.customtemplate.mentions.MentionsXmaCustomTemplateProps");
        String str = ((C7pU) interfaceC21909AcT).A01;
        C62082rd c62082rd = this.A00;
        c62082rd.getChildFragmentManager().A1M(new DG5(this, str), c62082rd, "mention_xma_cta_result");
        A00(this, str);
        return true;
    }
}
