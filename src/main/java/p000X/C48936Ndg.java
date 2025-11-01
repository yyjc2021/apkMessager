package p000X;

import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ndg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48936Ndg implements InterfaceC50435OSo {
    public C48047Msh A00;

    @Override // p000X.InterfaceC50435OSo
    public void CNZ(NEj nEj, List list) {
        Function1 function1;
        RandomAccess randomAccess;
        C24750yX.A0I(nEj, list);
        Nv2 nv2 = new Nv2(nEj);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new LxU((Purchase) it.next()));
        }
        C48047Msh c48047Msh = this.A00;
        if (nv2.A01 == MGn.A0A) {
            if (!c48047Msh.A02) {
                c48047Msh.A00.A00 = arrayListA1R;
            }
            AbstractC26547CfV.A00(c48047Msh.A00.A02, C0RG.A01, C104524v2.A04(nv2, arrayListA1R));
            function1 = c48047Msh.A01;
            randomAccess = arrayListA1R;
        } else {
            C104524v2 c104524v2 = c48047Msh.A00.A02;
            Integer num = C0RG.A0C;
            String str = nv2.A02;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put(MJX.A07.value, str);
            AbstractC48715NMr.A01(nv2, linkedHashMapA10);
            AbstractC26547CfV.A00(c104524v2, num, linkedHashMapA10);
            function1 = c48047Msh.A01;
            randomAccess = C17700kr.A00;
        }
        function1.invoke(C18N.A17(nv2, randomAccess));
    }
}
