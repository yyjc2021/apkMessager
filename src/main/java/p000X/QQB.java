package p000X;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QQB {
    public C54640REy A04 = C54640REy.A02;
    public PdR A01 = PdR.A00;
    public InterfaceC55584Rkr A00 = PjL.A00;
    public final Map A0A = AnonymousClass001.A0w();
    public final List A08 = AnonymousClass001.A0t();
    public final List A09 = AnonymousClass001.A0t();
    public boolean A06 = false;
    public boolean A05 = true;
    public InterfaceC55755Rnz A03 = Gson.A0H;
    public InterfaceC55755Rnz A02 = Gson.A0G;
    public final LinkedList A07 = C18N.A11();

    public Gson A00() {
        List list = this.A08;
        int size = list.size();
        List list2 = this.A09;
        ArrayList arrayListA0u = AnonymousClass001.A0u(size + list2.size() + 3);
        arrayListA0u.addAll(list);
        Collections.reverse(arrayListA0u);
        ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
        Collections.reverse(arrayListA0v);
        arrayListA0u.addAll(arrayListA0v);
        InterfaceC55755Rnz interfaceC55755Rnz = Gson.A0H;
        C54640REy c54640REy = this.A04;
        InterfaceC55584Rkr interfaceC55584Rkr = this.A00;
        HashMap mapA12 = AbstractC50863Ofy.A12(this.A0A);
        boolean z = this.A06;
        boolean z2 = this.A05;
        return new Gson(interfaceC55584Rkr, this.A01, this.A03, this.A02, c54640REy, new ArrayList(list), new ArrayList(list2), arrayListA0u, AnonymousClass001.A0v(this.A07), mapA12, z, z2);
    }

    public void A01(InterfaceC55756Ro0 interfaceC55756Ro0) {
        this.A08.add(interfaceC55756Ro0);
    }
}
