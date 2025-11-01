package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.ANq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21462ANq implements InterfaceC22350AkB {
    public static final Set A05 = C18N.A13("show_marketplace_safe_meetup_bottom_sheet");
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C208349uq A03;
    public final C168827uu A04;

    @NeverInline
    public C21462ANq(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C208349uq c208349uq, C168827uu c168827uu) {
        C18Q.A0J(1, fbUserSession, context, threadKey, c208349uq);
        C24750yX.A0G(c168827uu, 5);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
        this.A03 = c208349uq;
        this.A04 = c168827uu;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C24750yX.A0G(c130906Du, 2);
        if (!A05.contains(c130906Du.A06)) {
            return false;
        }
        C168827uu c168827uu = this.A04;
        ThreadKey threadKey = this.A02;
        C168827uu.A00(c168827uu, null, null, threadKey.A04, 13L, 2L, false);
        this.A03.A00(this.A00, c130906Du.A05, C18O.A0g(threadKey));
        return true;
    }
}
