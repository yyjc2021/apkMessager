package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.KEp */
/* loaded from: classes8.dex */
public final class C42620KEp implements InterfaceC44313KuY {
    public C41623Jke A00;
    public C41676Jlb A01;
    public C36599HaA A02;
    public InterfaceC44313KuY A03;
    public C118825ig A04;
    public List A05;
    public List A06;

    public C42620KEp(C118825ig c118825ig) {
        C41676Jlb c41676Jlb = AbstractC42032JuC.A03(c118825ig).A01;
        C36599HaA c36599HaAA04 = AbstractC42032JuC.A04(c118825ig);
        C41623Jke c41623Jke = new C41623Jke();
        this.A06 = C18N.A11();
        this.A05 = C18N.A11();
        this.A04 = c118825ig;
        this.A01 = c41676Jlb;
        this.A02 = c36599HaAA04;
        this.A03 = null;
        this.A00 = c41623Jke;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public JU1 A00(List list) {
        C42731KJe c42731KJeA00;
        if (list.isEmpty() || !((C42731KJe) C18N.A0p(list)).A02) {
            c42731KJeA00 = AbstractC40440JEj.A00(56, 10);
            c42731KJeA00.put(32, list);
        } else {
            c42731KJeA00 = AbstractC40440JEj.A00(56, 10);
            c42731KJeA00.put(32, list);
            c42731KJeA00.A02 = true;
            c42731KJeA00.A03 = HYY.A00.incrementAndGet();
        }
        C41676Jlb c41676Jlb = this.A01;
        List list2 = this.A06;
        List list3 = this.A05;
        C36599HaA c36599HaA = this.A02;
        C41623Jke c41623Jke = this.A00;
        Set set = c41623Jke.A05;
        String str = c41623Jke.A02;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        JU1 ju1 = new JU1();
        ju1.A02 = c42731KJeA00;
        ju1.A00 = c41676Jlb;
        ju1.A05 = Collections.unmodifiableList(list2);
        ju1.A04 = Collections.unmodifiableList(list3);
        ju1.A01 = c36599HaA;
        ju1.A06 = set;
        ju1.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ju1;
    }

    @Override // p000X.InterfaceC44313KuY
    public Object Ack(String str) {
        InterfaceC44313KuY interfaceC44313KuY = this.A03;
        if (interfaceC44313KuY == null) {
            return null;
        }
        return interfaceC44313KuY.Ack(str);
    }
}
