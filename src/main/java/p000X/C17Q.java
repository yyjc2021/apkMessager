package p000X;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C17Q extends C0RY {

    /* renamed from: $t */
    public final int f30$t = 1;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17Q(C0X0 c0x0) {
        super(false);
        this.A00 = c0x0;
    }

    @Override // p000X.C0RY
    public void A00() {
        final C0X0 c0x0;
        C0A7 c0a7;
        if (1 - this.f30$t != 0 || (c0a7 = (c0x0 = (C0X0) this.A00).A01) == null) {
            return;
        }
        c0a7.A0J = false;
        c0a7.A05();
        Runnable runnable = new Runnable() { // from class: X.0Ws
            public static final String __redex_internal_original_name = "FragmentManager$$ExternalSyntheticLambda5";

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = c0x0.A0A.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        };
        ArrayList arrayListA0t = c0a7.A0B;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            c0a7.A0B = arrayListA0t;
        }
        arrayListA0t.add(runnable);
        c0a7.A06();
        c0x0.A0C = true;
        c0x0.A0s();
        c0x0.A0C = false;
        c0x0.A01 = null;
    }

    @Override // p000X.C0RY
    public void A01() {
        if (1 - this.f30$t == 0) {
            final C0X0 c0x0 = (C0X0) this.A00;
            C0X0.A0H(c0x0);
            c0x0.A1K(new C0M8() { // from class: X.0Ww
                @Override // p000X.C0M8
                public boolean AVj(ArrayList arrayList, ArrayList arrayList2) {
                    C0X0 c0x02 = c0x0;
                    boolean zA1c = c0x02.A1c(arrayList, arrayList2);
                    ArrayList arrayList3 = c0x02.A0A;
                    if (!arrayList3.isEmpty() && arrayList.size() > 0) {
                        boolean zA1U = AnonymousClass001.A1U(arrayList2.get(arrayList.size() - 1));
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            linkedHashSet.addAll(C0X0.A06((C0A7) it.next()));
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            C0NN c0nn = (C0NN) it2.next();
                            Iterator it3 = linkedHashSet.iterator();
                            while (it3.hasNext()) {
                                c0nn.Bqy((Fragment) it3.next(), zA1U);
                            }
                        }
                    }
                    return zA1c;
                }
            }, false);
        }
    }

    @Override // p000X.C0RY
    public void A02() {
        if (this.f30$t != 0) {
            ((C0X0) this.A00).A0t();
        } else {
            ((Function1) this.A00).invoke(this);
        }
    }

    @Override // p000X.C0RY
    public void A03(C0RH c0rh) {
        C0X0 c0x0;
        C0A7 c0a7;
        if (1 - this.f30$t != 0 || (c0a7 = (c0x0 = (C0X0) this.A00).A01) == null) {
            return;
        }
        Iterator it = c0x0.A0i(AnonymousClass001.A0v(Collections.singletonList(c0a7)), 0, 1).iterator();
        while (it.hasNext()) {
            List list = ((AbstractC07570Bk) it.next()).A05;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AbstractC11850Vz.A05(((C07590Bm) it2.next()).A0A, arrayListA0t);
            }
            List listA0m = AbstractC12100Xa.A0m(AbstractC12100Xa.A0x(arrayListA0t));
            int size = listA0m.size();
            for (int i = 0; i < size; i++) {
                ((C0WJ) listA0m.get(i)).A07(c0rh);
            }
        }
        Iterator it3 = c0x0.A0A.iterator();
        while (it3.hasNext()) {
            it3.next();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17Q(Function1 function1) {
        super(true);
        this.A00 = function1;
    }
}
