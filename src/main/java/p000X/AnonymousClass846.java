package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.846 */
/* loaded from: classes5.dex */
public final class AnonymousClass846 implements InterfaceC22350AkB {
    public static final Set A05 = AbstractC23750vr.A07("contact_sharing_profile", "contact_sharing_message");
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;

    @NeverInline
    public AnonymousClass846(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(fbUserSession, context, threadKey);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = threadKey;
        this.A03 = C273518x.A00(49307);
        this.A02 = AbstractC165607oQ.A0Q();
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C187188rL c187188rL;
        C18P.A1I(c113955Wf, c130906Du);
        Set set = A05;
        String str = c130906Du.A06;
        if (!set.contains(str)) {
            return false;
        }
        String str2 = c113955Wf.A0F;
        if (str2.length() == 0) {
            return false;
        }
        if (C24750yX.areEqual(str, "contact_sharing_profile")) {
            Context context = this.A00;
            C8VI c8vi = (C8VI) C273318u.A05(context, 65790);
            FbUserSession fbUserSession = this.A01;
            C1CP c1cp = new C1CP();
            c1cp.A04(str2);
            User user = new User(c1cp);
            ThreadKey threadKey = this.A04;
            c8vi.A04(context, fbUserSession, threadKey, user, new ContextualProfileLoggingData(threadKey, RegularImmutableMap.A03, "thread_profile_picture", "share_contact_xma_view_profile", false));
            return true;
        }
        if (!C24750yX.areEqual(str, "contact_sharing_message")) {
            return true;
        }
        Context context2 = this.A00;
        Object objA0c = AbstractC93744aC.A0c(context2, 1, 65901);
        C2BR c2br = (C2BR) C273318u.A05(context2, 66826);
        UserKey userKeyA0a = C18N.A0a(str2);
        EnumC93794aH enumC93794aH = this.A04.A1T() ? EnumC93794aH.A13 : EnumC93794aH.A0i;
        FbUserSession fbUserSession2 = this.A01;
        C2BT c2btA00 = c2br.A00(context2, fbUserSession2, userKeyA0a);
        if (C18N.A1X(C1CO.A03(), 2378182417530946837L)) {
            C2BK c2bk = (C2BK) AbstractC29061Hl.A06(fbUserSession2, 66825);
            C2BW c2bw = (C2BW) AbstractC29061Hl.A06(fbUserSession2, 69180);
            c187188rL = new C187188rL(c2bk.A00(new C187188rL(c2bw.A00(c2bw.A01(C2BX.A00)), c2bk, 1)), c2bk, 0);
        } else {
            c187188rL = null;
        }
        c2btA00.A01 = c187188rL;
        c2btA00.A02(new AC4(1, userKeyA0a, enumC93794aH, this, objA0c));
        return true;
    }
}
