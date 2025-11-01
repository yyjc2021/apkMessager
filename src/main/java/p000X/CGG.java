package p000X;

import android.content.Context;
import android.text.Spannable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.getinfo.contextmenu.AiBotGetInfoContextMenuFragment;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import java.util.List;

/* loaded from: classes6.dex */
public final class CGG extends AbstractC1930899b {
    public boolean A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ Spannable A03;
    public final /* synthetic */ Fragment A04;
    public final /* synthetic */ BTI A05;
    public final /* synthetic */ List A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CGG(Spannable spannable, Fragment fragment, BTI bti, List list, int i, int i2) {
        this();
        this.A03 = spannable;
        this.A02 = i;
        this.A01 = i2;
        this.A05 = bti;
        this.A04 = fragment;
        this.A06 = list;
    }

    @Override // p000X.AbstractC1930899b
    public final void A00(View view, MotionEvent motionEvent) {
        PhD phD;
        if (motionEvent.getAction() == 1 && this.A00) {
            this.A00 = false;
            view.postDelayed(new RunnableC28666Dep(this), 500L);
            Spannable spannable = this.A03;
            int i = this.A02;
            String strA0u = AbstractC22356AkH.A0u(spannable, i, this.A01 + i);
            C78P c78p = (C78P) this.A05.A00;
            Fragment fragment = this.A04;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            List list = this.A06;
            AbstractC93764aE.A0k(0, fragment, list, strA0u);
            AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) AbstractC12100Xa.A0V(list);
            if (aiBotGetInfoModel == null || (phD = aiBotGetInfoModel.A01) == null) {
                return;
            }
            Pio pioA02 = AbstractC53952Qjk.A02(phD);
            Object objA01 = C272118f.A01(67919);
            FbUserSession fbUserSession = c78p.A00;
            boolean zA1X = C18N.A1X(C1CO.A08(), 36323766785626752L);
            C113225St c113225St = c78p.A02;
            ThreadKey threadKey = c78p.A01;
            c113225St.A03(zA1X ? EnumC52252Pix.RESPONSE_CARD : null, pioA02, EnumC26019CNt.THREADVIEW, threadKey);
            if (zA1X) {
                Object objA0U = AbstractC12100Xa.A0U(list);
                Context context = fragment.getContext();
                if (context != null) {
                    C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 82658);
                    C0X0 c0x0BjJ = c78p.A04.BjJ();
                    if (c0x0BjJ != null) {
                        ((C143036mS) c271918dA0J.get()).A0S(c0x0BjJ, C2ON.A07, fbUserSession, threadKey, new C29128Dnb(c78p, context, fragment, c0x0BjJ, objA01, objA0U, strA0u, 0), false);
                        return;
                    }
                    return;
                }
                return;
            }
            C0X0 c0x0BjJ2 = c78p.A04.BjJ();
            if (c0x0BjJ2 != null) {
                AiBotGetInfoContextMenuFragment aiBotGetInfoContextMenuFragment = new AiBotGetInfoContextMenuFragment();
                AbstractC22362AkN.A1A(aiBotGetInfoContextMenuFragment, AbstractC93724aA.A00(577), threadKey, C18N.A17(AbstractC93724aA.A00(576), list));
                C143536nK c143536nK = c78p.A03;
                if (c143536nK != null && C18N.A1X(C1CO.A08(), 36323766783988342L)) {
                    aiBotGetInfoContextMenuFragment.A1K(new C5EZ(c143536nK));
                }
                aiBotGetInfoContextMenuFragment.A1V(c0x0BjJ2, Integer.valueOf(C09670Ly.A01(rawX)), "AiBotGetInfoContextMenuFragment_tag", C09670Ly.A01(rawY));
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C78P c78p = (C78P) this.A05.A00;
        List list = this.A06;
        C24750yX.A0G(list, 0);
        AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) AbstractC12100Xa.A0V(list);
        if (aiBotGetInfoModel != null) {
            Pio pioA02 = AbstractC53952Qjk.A02(aiBotGetInfoModel.A01);
            c78p.A02.A04(pioA02, EnumC26019CNt.THREADVIEW, c78p.A01, aiBotGetInfoModel.A05, aiBotGetInfoModel.A04);
        }
    }

    public CGG() {
        this.A00 = true;
    }
}
