package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Inb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39354Inb extends AbstractC22836AsU implements InterfaceC44596KzG {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39354Inb(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
        this.A01 = htz;
        this.A00 = c118825ig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private RecyclerView A05() {
        JK1.A00 = 0;
        JK1.A04 = false;
        JK1.A03 = new JKB();
        HTZ htz = this.A01;
        JK1.A01 = htz.getInt(38, 100);
        JK1.A05 = htz.getBoolean(36, false);
        C118825ig c118825ig = this.A00;
        Context context = c118825ig.A00;
        RecyclerView recyclerView = new RecyclerView(context);
        AbstractC22356AkH.A15(recyclerView, -1);
        C37526HsL c37526HsL = new C37526HsL();
        c37526HsL.A01 = this;
        c37526HsL.A00 = 3;
        c37526HsL.A02 = AbstractC16250gj.A1E(C37636HuB.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        recyclerView.A19(c37526HsL);
        recyclerView.A1D(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.A1G(new GridLayoutManager(context, 3));
        JK1.A02 = new C41004Jab();
        C24750yX.A0C(context);
        JKB jkb = JK1.A03;
        if (jkb == null) {
            C24750yX.A0O("photoViewModel");
            throw C0RU.createAndThrow();
        }
        jkb.A00.observe((LifecycleOwner) context, new HUD(new C43772Kku(14, context, c37526HsL), 1));
        JK1.A00(context);
        recyclerView.A1J(new C37554Hsn(c37526HsL, c118825ig, 0));
        return recyclerView;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        return A05();
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        C24750yX.A0G(view, 0);
        C43772Kku c43772Kku = new C43772Kku(12, this, view);
        C43772Kku c43772Kku2 = new C43772Kku(13, this, view);
        U3P u3p = new U3P(view, 49);
        K5T k5t = JIC.A00;
        k5t.A01 = c43772Kku;
        k5t.A02 = c43772Kku2;
        k5t.A00 = u3p;
        ((C476427v) C273418w.A0D(k5t.A03)).A01(k5t);
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        RecyclerView recyclerView = (RecyclerView) view;
        C24750yX.A0G(recyclerView, 0);
        C4K7 c4k7 = recyclerView.A0H;
        C24750yX.A0K(c4k7, "null cannot be cast to non-null type com.bloks.components.bkcomponentsavatareditorautogenmediagallery.MediaGridAdapter");
        ((C37526HsL) c4k7).A0J();
        K5T k5t = JIC.A00;
        ((C476427v) C273418w.A0D(k5t.A03)).A02(k5t);
    }

    @Override // p000X.InterfaceC44596KzG
    public void AEa(List list) {
    }

    @Override // p000X.InterfaceC44596KzG
    public void AEb(List list) {
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return A05();
    }

    @Override // p000X.InterfaceC44596KzG
    public boolean BWi() {
        return false;
    }

    @Override // p000X.InterfaceC44596KzG
    public void C0k(C37635HuA c37635HuA) {
        C24750yX.A0G(c37635HuA, 0);
        JKB jkb = JK1.A03;
        if (jkb == null) {
            C24750yX.A0O("photoViewModel");
            throw C0RU.createAndThrow();
        }
        List list = (List) jkb.A00.getValue();
        if (list != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC36440HSv.A1U(arrayListA0t, it);
            }
            ArrayList<C37635HuA> arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : arrayListA0t) {
                if (c37635HuA.equals(obj)) {
                    arrayListA0t2.add(obj);
                }
            }
            for (C37635HuA c37635HuA2 : arrayListA0t2) {
                c37635HuA2.A02 = true;
                c37635HuA2.A04 = false;
                c37635HuA2.A03 = false;
            }
        }
        Context context = this.A00.A00;
        C24750yX.A0C(context);
        HT8 ht8 = new HT8(context);
        ht8.A0M(2132030457);
        ht8.A05(2132030459);
        ht8.A04();
        ht8.A0D(DialogInterfaceOnClickListenerC42086JvF.A00, 2132030458);
        AbstractC22355AkG.A17(ht8);
    }

    @Override // p000X.InterfaceC44596KzG
    public void CD2(C37635HuA c37635HuA) {
        JKB jkb = JK1.A03;
        if (jkb == null) {
            C24750yX.A0O("photoViewModel");
            throw C0RU.createAndThrow();
        }
        List list = (List) jkb.A00.getValue();
        if (list != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC36440HSv.A1U(arrayListA0t, it);
            }
            ArrayList<C37635HuA> arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : arrayListA0t) {
                if (c37635HuA.equals(obj)) {
                    arrayListA0t2.add(obj);
                }
            }
            for (C37635HuA c37635HuA2 : arrayListA0t2) {
                c37635HuA2.A03 = true;
                c37635HuA2.A04 = false;
                c37635HuA2.A02 = false;
            }
        }
    }

    @Override // p000X.InterfaceC44596KzG
    public void CTA(Context context, C37635HuA c37635HuA) {
        if (c37635HuA != null) {
            JKB jkb = JK1.A03;
            if (jkb == null) {
                C24750yX.A0O("photoViewModel");
                throw C0RU.createAndThrow();
            }
            List list = (List) jkb.A00.getValue();
            if (list != null) {
                ArrayList<C37635HuA> arrayListA0t = AnonymousClass001.A0t();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC36440HSv.A1U(arrayListA0t, it);
                }
                for (C37635HuA c37635HuA2 : arrayListA0t) {
                    c37635HuA2.A04 = C24750yX.areEqual(c37635HuA2, c37635HuA);
                    c37635HuA2.A03 = false;
                }
            }
        }
        HTZ htz = this.A01;
        InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
        if (interfaceC44543KyPA0B != null) {
            C118825ig c118825ig = this.A00;
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A04(c37635HuA != null ? c37635HuA.A01 : null, 0);
            c36443HSz.A03(false);
            c36443HSz.A04(c118825ig, 2);
            AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz, interfaceC44543KyPA0B);
        }
    }

    @Override // p000X.InterfaceC44596KzG
    public void Cp1(List list) {
        JKB jkb = JK1.A03;
        if (jkb == null) {
            C24750yX.A0O("photoViewModel");
            throw C0RU.createAndThrow();
        }
        List list2 = (List) jkb.A00.getValue();
        if (list2 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                AbstractC36440HSv.A1U(arrayListA0t, it);
            }
            ArrayList<C37635HuA> arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : arrayListA0t) {
                if (list.contains(((C37635HuA) obj).A00.toString())) {
                    arrayListA0t2.add(obj);
                }
            }
            for (C37635HuA c37635HuA : arrayListA0t2) {
                c37635HuA.A02 = false;
                c37635HuA.A04 = false;
                c37635HuA.A03 = false;
            }
        }
    }
}
