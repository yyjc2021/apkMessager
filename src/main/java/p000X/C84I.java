package p000X;

import android.content.Context;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84I, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84I implements InterfaceC22350AkB {
    public static final Set A01;
    public final Context A00;

    static {
        Set setSingleton = Collections.singleton("xma_view_messenger_community_event");
        C24750yX.A0C(setSingleton);
        A01 = setSingleton;
    }

    @NeverInline
    public C84I(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C24750yX.A0G(c130906Du, 2);
        if (!A01.contains(c130906Du.A06)) {
            return false;
        }
        Long l = c130906Du.A05;
        if (l == null) {
            C18960nH.A0G("ViewMessengerCommunityEventMtvXmaCtaHandler", "CTA target id is missing valid event id");
            return true;
        }
        ((C21081A4q) C272118f.A01(67852)).A03(this.A00, C0RG.A01, l.longValue());
        return true;
    }
}
