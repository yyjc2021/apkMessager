package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37526HsL extends C4K7 implements InterfaceC44596KzG {
    public int A00;
    public InterfaceC44596KzG A01;
    public List A02;

    public final void A0J() {
        List list = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t, it);
        }
        ArrayList<C37635HuA> arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : arrayListA0t) {
            C37635HuA c37635HuA = (C37635HuA) obj;
            if (c37635HuA.A04 || c37635HuA.A03) {
                arrayListA0t2.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
        for (C37635HuA c37635HuA2 : arrayListA0t2) {
            c37635HuA2.A04 = false;
            c37635HuA2.A03 = false;
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AbstractC36440HSv.A1U(arrayListA0t3, it2);
            }
            A08(arrayListA0t3.indexOf(c37635HuA2));
            arrayListA1R.add(C0Es.A00);
        }
    }

    @Override // p000X.InterfaceC44596KzG
    public void AEa(List list) {
        List list2 = this.A02;
        ArrayList<C37635HuA> arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t, it);
        }
        for (C37635HuA c37635HuA : arrayListA0t) {
            if (C24750yX.areEqual(c37635HuA.A01, list.get(0))) {
                C0k(c37635HuA);
                return;
            }
        }
        throw new NoSuchElementException(AbstractC22351AkC.A00(5));
    }

    @Override // p000X.InterfaceC44596KzG
    public void AEb(List list) {
        List list2 = this.A02;
        ArrayList<C37635HuA> arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t, it);
        }
        for (C37635HuA c37635HuA : arrayListA0t) {
            if (C24750yX.areEqual(c37635HuA.A01, list.get(0))) {
                CD2(c37635HuA);
                return;
            }
        }
        throw new NoSuchElementException(AbstractC22351AkC.A00(5));
    }

    @Override // p000X.InterfaceC44596KzG
    public boolean BWi() {
        List list = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t, it);
        }
        if (!(arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                if (((C37635HuA) it2.next()).A03) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        AbstractC37595HtU abstractC37595HtU = (AbstractC37595HtU) c44c;
        C24750yX.A0G(abstractC37595HtU, 0);
        try {
            abstractC37595HtU.A0A((J0E) this.A02.get(i));
        } catch (Exception e) {
            C18960nH.A0E("MediaGridAdapter", e.toString());
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        if (i != 0) {
            if (i != 1) {
                throw AbstractC10760Rg.A03("View type not supported ", i);
            }
            List list = C44C.A0J;
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e039a, viewGroup, false);
            viewInflate.getLayoutParams().height = viewGroup.getMeasuredWidth() / this.A00;
            viewInflate.setClipToOutline(true);
            return new C37633Hu8(viewInflate);
        }
        List list2 = C44C.A0J;
        View viewInflate2 = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e063c, viewGroup, false);
        viewInflate2.getLayoutParams().height = viewGroup.getMeasuredWidth() / this.A00;
        viewInflate2.setClipToOutline(true);
        C37634Hu9 c37634Hu9 = new C37634Hu9(viewInflate2);
        c37634Hu9.A03 = this;
        View viewFindViewById = viewInflate2.findViewById(R.id._name_removed__res_0x7f0b0a3a);
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById;
        appCompatImageView.setClipToOutline(true);
        C24750yX.A0C(viewFindViewById);
        c37634Hu9.A02 = appCompatImageView;
        c37634Hu9.A01 = (FrameLayout) AbstractC22353AkE.A0G(viewInflate2, R.id._name_removed__res_0x7f0b1425);
        c37634Hu9.A00 = (FrameLayout) AbstractC22353AkE.A0G(viewInflate2, R.id._name_removed__res_0x7f0b0ccb);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37634Hu9;
    }

    @Override // p000X.InterfaceC44596KzG
    public void C0k(C37635HuA c37635HuA) {
        C24750yX.A0G(c37635HuA, 0);
        List list = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t, it);
        }
        Iterator it2 = arrayListA0t.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (C24750yX.areEqual(it2.next(), c37635HuA)) {
                break;
            } else {
                i++;
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t2, it3);
        }
        ArrayList<C37635HuA> arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj : arrayListA0t2) {
            if (C24750yX.areEqual(obj, c37635HuA)) {
                arrayListA0t3.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t3);
        for (C37635HuA c37635HuA2 : arrayListA0t3) {
            c37635HuA2.A02 = true;
            c37635HuA2.A03 = false;
            c37635HuA2.A04 = false;
            arrayListA1R.add(C0Es.A00);
        }
        A08(i);
        this.A01.C0k(c37635HuA);
    }

    @Override // p000X.InterfaceC44596KzG
    public void CD2(C37635HuA c37635HuA) {
        List list = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t, it);
        }
        Iterator it2 = arrayListA0t.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (C24750yX.areEqual(it2.next(), c37635HuA)) {
                break;
            } else {
                i++;
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t2, it3);
        }
        ArrayList<C37635HuA> arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj : arrayListA0t2) {
            if (C24750yX.areEqual(obj, c37635HuA)) {
                arrayListA0t3.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t3);
        for (C37635HuA c37635HuA2 : arrayListA0t3) {
            c37635HuA2.A03 = true;
            c37635HuA2.A02 = false;
            c37635HuA2.A04 = false;
            arrayListA1R.add(C0Es.A00);
        }
        A08(i);
        this.A01.CD2(c37635HuA);
    }

    @Override // p000X.InterfaceC44596KzG
    public void CTA(Context context, C37635HuA c37635HuA) {
        A0J();
        if (c37635HuA != null) {
            String string = c37635HuA.A00.toString();
            List list = this.A02;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC36440HSv.A1U(arrayListA0t, it);
            }
            Iterator it2 = arrayListA0t.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                } else if (C24750yX.areEqual(it2.next(), c37635HuA)) {
                    break;
                } else {
                    i++;
                }
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                AbstractC36440HSv.A1U(arrayListA0t2, it3);
            }
            ArrayList<C37635HuA> arrayListA0t3 = AnonymousClass001.A0t();
            for (Object obj : arrayListA0t2) {
                if (C24750yX.areEqual(obj, c37635HuA)) {
                    arrayListA0t3.add(obj);
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t3);
            for (C37635HuA c37635HuA2 : arrayListA0t3) {
                c37635HuA2.A04 = true;
                c37635HuA2.A03 = false;
                c37635HuA2.A02 = false;
                c37635HuA2.A01 = string;
                arrayListA1R.add(C0Es.A00);
            }
            A08(i);
        }
        this.A01.CTA(context, c37635HuA);
    }

    @Override // p000X.InterfaceC44596KzG
    public void Cp1(List list) {
        List list2 = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t, it);
        }
        Iterator it2 = arrayListA0t.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (C24750yX.areEqual(((C37635HuA) it2.next()).A01, list.get(0))) {
                break;
            } else {
                i++;
            }
        }
        ArrayList<C37635HuA> arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            AbstractC36440HSv.A1U(arrayListA0t2, it3);
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
        for (C37635HuA c37635HuA : arrayListA0t2) {
            c37635HuA.A04 = false;
            c37635HuA.A03 = false;
            arrayListA1R.add(C0Es.A00);
        }
        A08(i);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A02.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Object obj = this.A02.get(i);
        if (obj instanceof C37635HuA) {
            return 0;
        }
        if (obj instanceof C37636HuB) {
            return 1;
        }
        throw C18N.A16();
    }
}
