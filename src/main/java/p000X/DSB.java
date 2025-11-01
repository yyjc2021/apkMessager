package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import java.util.List;

/* loaded from: classes6.dex */
public final class DSB implements S2B {

    /* renamed from: $t */
    public final int f1305$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DSB(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1305$t = i;
        this.A03 = obj4;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00a8  */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        C22454Alu c22454Alu;
        Object value;
        boolean z;
        switch (this.f1305$t) {
            case 0:
                C25195Bs0 c25195Bs0 = (C25195Bs0) this.A03;
                if (!c25195Bs0.A0A) {
                    AbstractC27651CzM abstractC27651CzM = c25195Bs0.A01;
                    String strA0x = AbstractC22356AkH.A0x(this.A02);
                    List listA0m = AbstractC12100Xa.A0m((Iterable) AbstractC22352AkD.A0n(this.A00));
                    C0C c0c = (C0C) abstractC27651CzM;
                    C24750yX.A0G(strA0x, 0);
                    AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                    if (aiBotCreationViewModel != null && (c22456AlwA0Y = AbstractC22353AkE.A0Y((c0wc = aiBotCreationViewModel.A0G))) != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
                        C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, strA0x, null, null, null, null, listA0m, 319);
                        do {
                            value = c0wc.getValue();
                        } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
                    }
                    c0c.A04.Coh(c0c.A0D);
                    break;
                } else {
                    C2JG c2jg = (C2JG) this.A02;
                    String strA0q = AbstractC22352AkD.A0q(c2jg);
                    if (strA0q.length() > 0) {
                        z = strA0q.equals(c25195Bs0.A06) ? false : true;
                    }
                    String strA0q2 = null;
                    String strA0q3 = z ? AbstractC22352AkD.A0q(c2jg) : null;
                    C2JG c2jg2 = (C2JG) this.A00;
                    Object objA00 = C25195Bs0.A06(c25195Bs0, (List) c2jg2.A00()) ? c2jg2.A00() : null;
                    C2JG c2jg3 = (C2JG) this.A01;
                    String strA0q4 = AbstractC22352AkD.A0q(c2jg3);
                    if (!c25195Bs0.A09 || (strA0q4.length() > 0 && !strA0q4.equals(c25195Bs0.A04))) {
                        strA0q2 = AbstractC22352AkD.A0q(c2jg3);
                    }
                    String str = c25195Bs0.A05;
                    if (str != null) {
                        C0C c0c2 = (C0C) c25195Bs0.A01;
                        C29118DnR c29118DnR = new C29118DnR(c0c2, objA00, str, strA0q3, strA0q2, 0);
                        AiBotCreationViewModel aiBotCreationViewModel2 = c0c2.A0A;
                        if (aiBotCreationViewModel2 != null && aiBotCreationViewModel2.A0Y()) {
                            c29118DnR.invoke();
                            break;
                        } else {
                            C0C.A07(c0c2, c29118DnR);
                            break;
                        }
                    }
                }
                break;
            case 1:
                C24750yX.A0G(view, 0);
                ThreadSummary threadSummary = (ThreadSummary) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                if (threadSummary != null) {
                    AbstractC27701D0l.A01(context, view, fbUserSession, threadSummary);
                    break;
                } else {
                    ((C5Rw) C273318u.A05(context, 99300)).A02((ThreadKey) this.A02).A03(new DLx(5, context, view, fbUserSession));
                    break;
                }
            case 2:
                C24750yX.A0G(view, 0);
                ThreadKey threadKey = (ThreadKey) this.A03;
                EA0 ea0 = (EA0) this.A02;
                long j = threadKey.A04;
                ea0.BsJ(view, String.valueOf(j), 38);
                if (threadKey.A1J()) {
                    C22369AkV.A06(Long.valueOf(j), 14, 62, 3);
                    break;
                }
                break;
            default:
                NLB nlb = (NLB) this.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                nlb.A02(fbUserSession2, ML0.INIT, ML2.BUYER_EDUCATION, new McomThreadIds(null, "", "", 0, "", null, ""), null, "bae_open_help_center");
                ((GTB) this.A02).A0E(AbstractC480329m.A00((InterfaceC881248q) this.A03), D32.A02, fbUserSession2, new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A1V, new MessengerWebViewParams(null, null, 1.0d, false, false, false, true, false, false, true), null, null, null, null, null, null, false, false));
                break;
        }
    }
}
