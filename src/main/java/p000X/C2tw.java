package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.2tw */
/* loaded from: classes2.dex */
public final class C2tw implements C0NN {

    /* renamed from: $t */
    public final int f226$t;
    public final Object A00;

    public C2tw(Object obj, int i) {
        this.f226$t = i;
        this.A00 = obj;
    }

    public static void A00(C34061dI c34061dI, AbstractCollection abstractCollection, int i) {
        Fragment fragmentA00 = C34061dI.A00(c34061dI, i);
        if (fragmentA00 != null) {
            abstractCollection.add(fragmentA00);
        }
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqx(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqy(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public void onBackStackChanged() throws InterruptedException {
        if (this.f226$t == 0) {
            C41161r5 c41161r5 = (C41161r5) this.A00;
            InterfaceC78143k6 interfaceC78143k6 = c41161r5.A03;
            if (interfaceC78143k6 != null && c41161r5.A01.A0T() == 0) {
                interfaceC78143k6.CHg();
                return;
            }
            int iA00 = C41161r5.A00(c41161r5, false);
            if (iA00 != -1) {
                C41161r5.A05(c41161r5, iA00);
                return;
            }
            return;
        }
        C34011dC c34011dC = (C34011dC) this.A00;
        boolean zA1T = C18O.A1T(c34011dC.A06.A0T());
        int i = zA1T ? 4 : 0;
        C41151r4 c41151r4 = c34011dC.A02;
        if (c41151r4 == null) {
            C24750yX.A0O("viewHolder");
            throw C0RU.createAndThrow();
        }
        c41151r4.A04.setImportantForAccessibility(i);
        c41151r4.A00.setImportantForAccessibility(i);
        c41151r4.A02.setImportantForAccessibility(i);
        c41151r4.A05.setImportantForAccessibility(i);
        c41151r4.A01.setImportantForAccessibility(i);
        c41151r4.A03.setImportantForAccessibility(i);
        C34061dI c34061dI = c34011dC.A0O;
        ArrayList arrayListA0u = AnonymousClass001.A0u(6);
        A00(c34061dI, arrayListA0u, R.id._name_removed__res_0x7f0b16cc);
        A00(c34061dI, arrayListA0u, R.id._name_removed__res_0x7f0b0a42);
        A00(c34061dI, arrayListA0u, R.id._name_removed__res_0x7f0b0f06);
        A00(c34061dI, arrayListA0u, R.id._name_removed__res_0x7f0b13d4);
        A00(c34061dI, arrayListA0u, R.id._name_removed__res_0x7f0b08c8);
        A00(c34061dI, arrayListA0u, R.id._name_removed__res_0x7f0b16eb);
        Fragment fragmentA01 = C34061dI.A01(c34061dI, new C62002rU("main_content_fragment_tag", c34061dI, 1));
        if (fragmentA01 != null) {
            arrayListA0u.add(fragmentA01);
        }
        Iterator it = arrayListA0u.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).setUserVisibleHint(!zA1T);
        }
        if (c34061dI.A03() == null && !zA1T) {
            c34011dC.A0B();
        }
        String strA09 = c34011dC.A09();
        if (strA09 != null) {
            ((C25U) C273418w.A0D(c34011dC.A0G)).A01(c34011dC.A07, strA09);
        }
    }
}
