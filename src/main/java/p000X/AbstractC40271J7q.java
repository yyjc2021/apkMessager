package p000X;

import android.view.View;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;

/* renamed from: X.J7q */
/* loaded from: classes8.dex */
public abstract class AbstractC40271J7q {
    public void A00(View view, int i) {
        if (this instanceof I0I) {
            DialogC39082Ift dialogC39082Ift = ((I0I) this).A01;
            if (dialogC39082Ift.A0E) {
                dialogC39082Ift.A02 = i;
                dialogC39082Ift.A03 = view.getTop();
                dialogC39082Ift.A01 = dialogC39082Ift.A0M ? dialogC39082Ift.A02 : view.getHeight();
                DialogC39082Ift.A03(dialogC39082Ift, dialogC39082Ift.A03, dialogC39082Ift.A02);
                return;
            }
            return;
        }
        if (this instanceof I0G) {
            float fA0N = AbstractC36435HSq.A0N(view, i) / i;
            SlidingViewGroup slidingViewGroup = ((I0G) this).A00.A00;
            if (slidingViewGroup == null) {
                C24750yX.A0O("slidingViewGroup");
                throw C0RU.createAndThrow();
            }
            slidingViewGroup.A03 = (((int) (((float) Math.min(1.0d, Math.max(0.0d, fA0N))) * 255.0f)) << 24) | (slidingViewGroup.A03 & 16777215);
            slidingViewGroup.postInvalidate();
        }
    }

    public void A01(InterfaceC44231KtD interfaceC44231KtD) {
        View view;
        View viewA01;
        if (!(this instanceof I0I)) {
            if (!(this instanceof I0H)) {
                I0G i0g = (I0G) this;
                if (interfaceC44231KtD == DialogC37022HhH.A06) {
                    DialogC37022HhH dialogC37022HhH = i0g.A00;
                    if (!dialogC37022HhH.A01) {
                        dialogC37022HhH.cancel();
                    }
                    dialogC37022HhH.A00();
                    return;
                }
                return;
            }
            I0H i0h = (I0H) this;
            if (interfaceC44231KtD == C41707JmA.A0R) {
                C41707JmA c41707JmA = i0h.A00;
                c41707JmA.A0D.setVisibility(8);
                c41707JmA.A0O.A04();
                JVM jvm = c41707JmA.A0J;
                if (jvm != null) {
                    C42041JuR c42041JuR = jvm.A00;
                    if (!AbstractC061004r.A0I(c42041JuR.A0s, new EnumC39851Ivw[]{EnumC39851Ivw.A0M, EnumC39851Ivw.A0K, EnumC39851Ivw.A02, EnumC39851Ivw.A0L})) {
                        C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
                    }
                    C2D2.A04(c41707JmA.A0B);
                    C2D2.A04(c41707JmA.A0A);
                    return;
                }
                return;
            }
            return;
        }
        I0I i0i = (I0I) this;
        DialogC39082Ift dialogC39082Ift = i0i.A01;
        dialogC39082Ift.A0K = true;
        InterfaceC44423KwR interfaceC44423KwR = dialogC39082Ift.A09;
        if (interfaceC44423KwR == null) {
            C24750yX.A0O("transitionConfiguration");
            throw C0RU.createAndThrow();
        }
        DialogC39082Ift.A01(interfaceC44423KwR.BCF(C0RG.A0C), dialogC39082Ift);
        if (interfaceC44231KtD == DialogC39082Ift.A0S) {
            if (!dialogC39082Ift.A0J) {
                dialogC39082Ift.A0A(C0RG.A00);
            }
            dialogC39082Ift.A04();
        } else if (AbstractC879047q.A00(i0i.A00) && dialogC39082Ift.A0L && (view = dialogC39082Ift.A04) != null && (viewA01 = AbstractC49542Gf.A01(view)) != null) {
            AbstractC49542Gf.A06(viewA01, 1000L);
        }
        AbstractC40246J6j abstractC40246J6j = dialogC39082Ift.A08;
        if (abstractC40246J6j != null) {
            abstractC40246J6j.A00(interfaceC44231KtD);
        }
        Runnable runnable = dialogC39082Ift.A0D;
        if (runnable != null) {
            runnable.run();
        }
        dialogC39082Ift.A0D = null;
    }
}
