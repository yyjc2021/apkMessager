package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kbs */
/* loaded from: classes8.dex */
public final class C43263Kbs implements Rp9 {
    public String A00;
    public InterfaceC44503Kxl A01;
    public JR9 A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.JR9] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    public static final void A00(JR9 jr9) {
        List list = jr9.A00;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A00((JR9) AbstractC22353AkE.A12(it).second);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C03R c03rA12 = AbstractC22353AkE.A12(it2);
            String strA0Z = (String) c03rA12.first;
            Object obj = (JR9) c03rA12.second;
            if (!obj.A01 && obj.A00.size() == 1) {
                C03R c03r = (C03R) AbstractC12100Xa.A0Y(obj.A00);
                String str = (String) c03r.first;
                obj = c03r.second;
                strA0Z = AbstractC10760Rg.A0Z(strA0Z, str);
            }
            AbstractC22356AkH.A1V(strA0Z, obj, arrayListA0t);
        }
        list.clear();
        list.addAll(AbstractC12100Xa.A0s(arrayListA0t, new HZX(10)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x004d, code lost:
    
        r1 = r13.element + r6.length();
        r13.element = r1;
     */
    @Override // p000X.Rp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object AHy(CharSequence charSequence, Object obj, int i) {
        Function0 c43756Kke;
        boolean zA0U;
        JR9 jr9 = this.A02;
        C0CN c0cn = new C0CN();
        c0cn.element = i;
        int length = i;
        Integer numValueOf = null;
        loop0: while (length <= charSequence.length()) {
            if (jr9.A01) {
                numValueOf = Integer.valueOf(c0cn.element);
            }
            Iterator it = jr9.A00.iterator();
            while (it.hasNext()) {
                C03R c03rA12 = AbstractC22353AkE.A12(it);
                String str = (String) c03rA12.first;
                jr9 = (JR9) c03rA12.second;
                int i2 = c0cn.element;
                C24750yX.A0G(str, 1);
                if (charSequence instanceof String) {
                    String str2 = (String) charSequence;
                    C24750yX.A0G(str2, 0);
                    zA0U = str2.startsWith(str, i2);
                } else {
                    zA0U = AbstractC18130li.A0U(charSequence, str, i2, 0, str.length(), false);
                }
                if (zA0U) {
                    break;
                }
            }
        }
        if (numValueOf != null) {
            InterfaceC44503Kxl interfaceC44503Kxl = this.A01;
            int iIntValue = numValueOf.intValue();
            String strA0u = AbstractC22356AkH.A0u(charSequence, i, iIntValue);
            Object objDGB = interfaceC44503Kxl.DGB(obj, strA0u);
            if (objDGB == null) {
                return Integer.valueOf(iIntValue);
            }
            c43756Kke = new C43375KeN(2, objDGB, strA0u, interfaceC44503Kxl);
        } else {
            c43756Kke = new C43756Kke(i, 10, c0cn, this, charSequence);
        }
        return new QIC(c43756Kke, i);
    }
}
