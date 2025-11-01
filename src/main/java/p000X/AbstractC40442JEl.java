package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.JEl */
/* loaded from: classes8.dex */
public abstract class AbstractC40442JEl {
    public static C42731KJe A00(JOA joa, InterfaceC44590KzA interfaceC44590KzA, L02 l02, C118825ig c118825ig, String str, String str2) {
        C42731KJe c42731KJeA00 = AbstractC40440JEj.A00(50456, 10);
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(joa.A00));
        arrayListA0v.add(AbstractC10760Rg.A0N(str, ':'));
        C42617KEm c42617KEm = new C42617KEm();
        c42617KEm.A00 = interfaceC44590KzA;
        c42617KEm.A01 = arrayListA0v;
        AbstractC36939Hfp.A00(c118825ig);
        C118825ig c118825igA05 = AbstractC42032JuC.A05(c118825ig.A00, (FbUserSession) c118825ig.A00(R.id._name_removed__res_0x7f0b026b), AbstractC42032JuC.A01(c118825ig), c118825ig, AbstractC42032JuC.A06(c118825ig), C42033JuD.A03("forEachChild", AbstractC42032JuC.A09(c118825ig)), AbstractC42032JuC.A08(c118825ig), false);
        C36599HaA c36599HaAA04 = AbstractC42032JuC.A04(c118825igA05);
        C0CO.A06(AnonymousClass001.A1T(c36599HaAA04.A00), "Cannot set alias key multiple times on the same context");
        c36599HaAA04.A00 = str;
        if (str2 != null) {
            C36599HaA c36599HaAA042 = AbstractC42032JuC.A04(c118825igA05);
            Map map = c36599HaAA042.A02;
            if (map.containsKey(str2)) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put(str2, c42617KEm);
                c36599HaAA042.A03(c118825ig, mapA0w);
            } else {
                map.put(str2, c42617KEm);
            }
        }
        AbstractC36436HSr.A1T(c118825ig);
        c118825igA05.hashCode();
        c42731KJeA00.put(51, c118825igA05);
        c42731KJeA00.put(32, AbstractC41936Js2.A01(c118825igA05, Collections.singletonList(l02)));
        c42731KJeA00.put(131, str);
        AbstractC42003Jtb.A03(new C42620KEp(c118825igA05), c42731KJeA00);
        AbstractC42032JuC.A03(c118825igA05).A06(c42731KJeA00);
        return c42731KJeA00;
    }
}
