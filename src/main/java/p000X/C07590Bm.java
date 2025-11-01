package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Bm */
/* loaded from: classes.dex */
public final class C07590Bm {
    public Integer A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Fragment A07;
    public final List A08;
    public final List A09;
    public final List A0A;
    public final C069408q A0B;

    public C07590Bm(C069408q c069408q, Integer num, Integer num2) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 2);
        Fragment fragmentA04 = c069408q.A04();
        this.A00 = num;
        this.A01 = num2;
        this.A07 = fragmentA04;
        this.A09 = new ArrayList();
        this.A02 = true;
        ArrayList arrayList = new ArrayList();
        this.A08 = arrayList;
        this.A0A = arrayList;
        this.A0B = c069408q;
    }

    public void A01() {
        this.A06 = false;
        if (!this.A04) {
            this.A04 = true;
            Iterator it = this.A09.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.A07.mTransitioning = false;
        this.A0B.A07();
    }

    public final void A03(ViewGroup viewGroup) {
        this.A06 = false;
        if (this.A03) {
            return;
        }
        this.A03 = true;
        if (this.A08.isEmpty()) {
            A01();
            return;
        }
        for (C0WJ c0wj : AbstractC12100Xa.A0m(this.A0A)) {
            if (!c0wj.A00) {
                c0wj.A05(viewGroup);
            }
            c0wj.A00 = true;
        }
    }

    public final void A05(Integer num, Integer num2) {
        Integer num3;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(num2, 1);
        int iIntValue = num2.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 0 || this.A00 == C0RG.A00) {
                    return;
                }
                this.A00 = num;
                return;
            }
            this.A00 = C0RG.A00;
            num3 = C0RG.A0C;
        } else {
            if (this.A00 != C0RG.A00) {
                return;
            }
            num3 = C0RG.A01;
            this.A00 = num3;
        }
        this.A01 = num3;
        this.A02 = true;
    }

    public final Fragment A00() {
        return this.A07;
    }

    public void A02() {
        if (this.A06) {
            return;
        }
        this.A06 = true;
        Integer num = this.A01;
        if (num != C0RG.A01) {
            if (num == C0RG.A0C) {
                View viewRequireView = this.A0B.A04().requireView();
                if (C0X0.A0N(2)) {
                    viewRequireView.findFocus();
                }
                viewRequireView.clearFocus();
                return;
            }
            return;
        }
        C069408q c069408q = this.A0B;
        Fragment fragmentA04 = c069408q.A04();
        View viewFindFocus = fragmentA04.mView.findFocus();
        if (viewFindFocus != null) {
            fragmentA04.setFocusedView(viewFindFocus);
        }
        View viewRequireView2 = this.A07.requireView();
        if (viewRequireView2.getParent() == null) {
            c069408q.A05();
            viewRequireView2.setAlpha(0.0f);
        }
        if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
            viewRequireView2.setVisibility(4);
        }
        viewRequireView2.setAlpha(fragmentA04.getPostOnViewCreatedAlpha());
    }

    public final void A04(C0WJ c0wj) {
        List list = this.A08;
        if (list.remove(c0wj) && list.isEmpty()) {
            A01();
        }
    }

    public String toString() {
        String str;
        String str2;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Operation {");
        sbA0k.append(hexString);
        sbA0k.append("} {finalState = ");
        switch (this.A00.intValue()) {
            case 0:
                str = "REMOVED";
                break;
            case 1:
                str = "VISIBLE";
                break;
            case 2:
                str = "GONE";
                break;
            default:
                str = "INVISIBLE";
                break;
        }
        sbA0k.append(str);
        sbA0k.append(" lifecycleImpact = ");
        switch (this.A01.intValue()) {
            case 0:
                str2 = "NONE";
                break;
            case 1:
                str2 = "ADDING";
                break;
            default:
                str2 = "REMOVING";
                break;
        }
        sbA0k.append(str2);
        sbA0k.append(" fragment = ");
        sbA0k.append(this.A07);
        return AnonymousClass001.A0f(sbA0k);
    }
}
