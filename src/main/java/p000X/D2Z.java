package p000X;

import android.view.View;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D2Z {
    public final /* synthetic */ CHT A00;

    public D2Z(CHT cht) {
        this.A00 = cht;
    }

    public static final void A00(View view, D2Z d2z, Function1 function1, int i) {
        CUw cUw;
        Integer numValueOf;
        CHT cht = d2z.A00;
        C27832D8p c27832D8p = cht.A01;
        c27832D8p.A02(view);
        HTZ htz = cht.A05;
        C06A c06a = cht.A00;
        Integer numValueOf2 = Integer.valueOf(i);
        Object objAnO = c06a.get(numValueOf2);
        if (objAnO == null) {
            objAnO = htz.AnO(i);
            c06a.put(numValueOf2, objAnO);
        }
        InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) objAnO;
        if (interfaceC44543KyP != null) {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b007d);
            if (!(tag instanceof HTZ) || tag == null || (cUw = (CUw) c27832D8p.A01.get(C27832D8p.A00(view))) == null || (numValueOf = Integer.valueOf(cUw.A04)) == null) {
                return;
            }
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(tag);
            C118825ig c118825ig = cht.A04;
            c36443HSzA0k.A03(c118825ig);
            c36443HSzA0k.A04(numValueOf, 2);
            function1.invoke(c36443HSzA0k);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
        }
    }
}
