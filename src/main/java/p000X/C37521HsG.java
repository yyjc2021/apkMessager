package p000X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsG */
/* loaded from: classes8.dex */
public final class C37521HsG extends C4K7 {
    public JXF A00;
    public Function2 A02;
    public boolean A03;
    public final Object A04 = AnonymousClass001.A0S();
    public List A01 = AnonymousClass001.A0t();
    public final List A05 = AnonymousClass001.A0t();

    public static int A00(C37521HsG c37521HsG, int i, int i2) {
        return (!c37521HsG.A03 || c37521HsG.A01.isEmpty()) ? i2 : i % c37521HsG.A01.size();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0F(C44C c44c) {
        C37574Ht8 c37574Ht8 = (C37574Ht8) c44c;
        C24750yX.A0G(c37574Ht8, 0);
        C40717JPk c40717JPk = c37574Ht8.A00;
        J8E j8e = c40717JPk.A01;
        if (j8e != null) {
            ((C38754IXr) j8e).A02(c40717JPk.A00);
        }
        c40717JPk.A01 = null;
    }

    public final int A0J(Object obj) {
        C2IO.A02(null);
        Iterator it = this.A01.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (C24750yX.areEqual(((J8E) it.next()).A01.AiD("id"), obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final List A0K() {
        List list;
        synchronized (this.A04) {
            list = this.A01;
        }
        return list;
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        int iA01;
        int iA00;
        C37574Ht8 c37574Ht8 = (C37574Ht8) c44c;
        C24750yX.A0G(c37574Ht8, 0);
        J8E j8e = (J8E) this.A01.get(A00(this, i, i));
        C40717JPk c40717JPk = c37574Ht8.A00;
        C24750yX.A0K(j8e, "null cannot be cast to non-null type com.facebook.litho.widget.collection.CollectionItem<android.view.View>");
        c40717JPk.A01 = j8e;
        JXF jxf = this.A00;
        if (jxf != null) {
            JU9 ju9A00 = jxf.A00();
            View view = c37574Ht8.A0I;
            long jA01 = AbstractC41815Jo8.A01(j8e, ju9A00, ju9A00.A02);
            if (C49502Gb.A08(jA01)) {
                iA01 = C49502Gb.A01(jA01);
            } else {
                iA01 = -2;
                if (ju9A00.A06) {
                    iA01 = -1;
                }
            }
            if (C49502Gb.A07(jA01)) {
                iA00 = C49502Gb.A00(jA01);
            } else {
                iA00 = -1;
                if (ju9A00.A06) {
                    iA00 = -2;
                }
            }
            view.setLayoutParams(new C2Rn(iA01, iA00, AbstractC49512Gc.A03(jA01), AbstractC49512Gc.A02(jA01), j8e.A01.BXt()));
            ((C38754IXr) j8e).A03(c40717JPk.A00, ju9A00);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        Function2 function2 = this.A02;
        if (function2 == null) {
            throw AnonymousClass001.A0P("viewHolderCreator must be set before creating the view holders");
        }
        C40717JPk c40717JPk = (C40717JPk) function2.invoke(viewGroup, Integer.valueOf(i));
        List list = C44C.A0J;
        C24750yX.A0K(c40717JPk, "null cannot be cast to non-null type com.facebook.litho.widget.collection.CollectionItemRootHostHolder<android.view.View, com.facebook.litho.widget.collection.CollectionItem<android.view.View>>");
        C24750yX.A0G(c40717JPk, 1);
        C37574Ht8 c37574Ht8 = new C37574Ht8(c40717JPk.A00);
        c37574Ht8.A00 = c40717JPk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37574Ht8;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        int size = this.A01.size();
        if (!this.A03 || size <= 0) {
            return size;
        }
        return Integer.MAX_VALUE;
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return ((J8E) this.A01.get(i)).A00;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        List list = this.A01;
        if (this.A03 && !list.isEmpty()) {
            i = AbstractC36435HSq.A0P(this.A01, i);
        }
        list.get(i);
        return 0;
    }
}
