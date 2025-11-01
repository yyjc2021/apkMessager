package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.849, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass849 implements InterfaceC22350AkB {
    public static final Set A03 = AbstractC23750vr.A07("view_single_ai_task", "view_all_ai_tasks");
    public final FbUserSession A00;
    public final C62082rd A01;
    public final ThreadKey A02;

    @NeverInline
    public AnonymousClass849(FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey) {
        C18Q.A0W(c62082rd, fbUserSession, threadKey);
        this.A01 = c62082rd;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Context contextRequireContext;
        ThreadKey threadKey;
        Function1 c187458rp;
        C24750yX.A0G(c130906Du, 2);
        Set set = A03;
        String str = c130906Du.A06;
        if (set.contains(str)) {
            if (C24750yX.areEqual(str, "view_single_ai_task")) {
                contextRequireContext = this.A01.requireContext();
                Long l = c130906Du.A05;
                if (l != null) {
                    long jLongValue = l.longValue();
                    threadKey = this.A02;
                    c187458rp = new C29714Dx7(5, jLongValue, contextRequireContext, this);
                    D8g.A00(contextRequireContext, threadKey, c187458rp);
                    return true;
                }
            } else if (C24750yX.areEqual(str, "view_all_ai_tasks")) {
                contextRequireContext = this.A01.requireContext();
                threadKey = this.A02;
                c187458rp = new C187458rp(this, 29);
                D8g.A00(contextRequireContext, threadKey, c187458rp);
                return true;
            }
        }
        return false;
    }
}
