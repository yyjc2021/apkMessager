package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Wn */
/* loaded from: classes4.dex */
public final class C135426Wn {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;

    public C135426Wn(Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A02 = C273518x.A00(65663);
        this.A01 = C273518x.A00(101072);
        this.A00 = C27791Ba.A00(context, 68367);
    }

    @NeverInline
    public static final C28051Cd A00() {
        C4JC c4jcA06 = AbstractC28041Cc.A03.A06("group_protections_nux/").A06("group_protections_visited_threads/");
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    @NeverInline
    public static final C28051Cd A01(ThreadKey threadKey) {
        return C18O.A0K(AbstractC28041Cc.A03.A06("group_protections_nux/").A06("group_protections_messages_tapped/"), AbstractC10760Rg.A0M(threadKey.A0z(), '/'));
    }

    public final C181488gO A02(FbUserSession fbUserSession, C181488gO c181488gO) {
        String str;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 1);
        if (!((C182088hX) C273418w.A0D(this.A00)).A01(fbUserSession, c181488gO, null) || (str = c181488gO.A03.A1f) == null || (threadSummary = c181488gO.A05) == null || (threadKey = threadSummary.A0i) == null) {
            return c181488gO;
        }
        C8YU c8yu = c181488gO.A04;
        boolean zA0V = AbstractC18130li.A0V(AbstractC93754aD.A0q(C273418w.A0B(this.A02), A00()), AbstractC93734aB.A14(threadKey), false);
        C7JO c7jo = new C7JO();
        c7jo.A00 = str;
        if (zA0V) {
            c7jo.A01 = true;
        } else {
            c7jo.A01 = false;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C8YU c8yu2 = C8YU.A02;
        C24750yX.A0F(c8yu);
        return AbstractC93764aE.A0J(c7jo, c8yu, c181488gO);
    }
}
