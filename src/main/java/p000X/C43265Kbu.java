package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kbu */
/* loaded from: classes8.dex */
public final class C43265Kbu implements Rp9 {
    public final List A00;
    public final int A01;
    public final boolean A02;

    public C43265Kbu(List list) {
        boolean z;
        this.A00 = list;
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer num = ((J7D) it.next()).A00;
            if (num != null) {
                iIntValue = num.intValue();
            }
            i += iIntValue;
        }
        this.A01 = i;
        List list2 = this.A00;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((J7D) it2.next()).A00 == null) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        this.A02 = z;
        List list3 = this.A00;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                Integer num2 = ((J7D) it3.next()).A00;
                if (num2 != null && num2.intValue() <= 0) {
                    throw AnonymousClass001.A0L(AnonymousClass000.A00(4));
                }
            }
        }
        List list4 = this.A00;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            return;
        }
        Iterator it4 = list4.iterator();
        int i2 = 0;
        while (it4.hasNext()) {
            if (((J7D) it4.next()).A00 == null && (i2 = i2 + 1) < 0) {
                AbstractC16250gj.A1K();
                throw C0RU.createAndThrow();
            }
        }
        if (i2 > 1) {
            List list5 = this.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list5) {
                if (((J7D) obj).A00 == null) {
                    arrayListA0t.add(obj);
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it5 = arrayListA0t.iterator();
            while (it5.hasNext()) {
                arrayListA1R.add(((J7D) it5.next()).A01);
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("At most one variable-length numeric field in a row is allowed, but got several: ");
            sbA0k.append(arrayListA1R);
            throw AnonymousClass001.A0M(". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.", sbA0k);
        }
    }

    public static final String A00(C43265Kbu c43265Kbu) {
        String strA0e;
        List<J7D> list = c43265Kbu.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (J7D j7d : list) {
            Integer num = j7d.A00;
            if (num == null) {
                strA0e = "at least one digit";
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(num);
                strA0e = AnonymousClass001.A0e(" digits", sbA0k);
            }
            arrayListA1R.add(AbstractC10760Rg.A0k(strA0e, " for ", j7d.A01));
        }
        boolean z = c43265Kbu.A02;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(z ? "a number with at least " : "a number with exactly ");
        sbA0k2.append(c43265Kbu.A01);
        return AnonymousClass001.A0Z(arrayListA1R, " digits: ", sbA0k2);
    }

    @Override // p000X.Rp9
    public Object AHy(CharSequence charSequence, Object obj, int i) {
        Function0 c43383KeV;
        Function0 hze;
        int i2 = this.A01;
        if (i2 + i > charSequence.length()) {
            hze = new HZH(this, 31);
        } else {
            C0CN c0cn = new C0CN();
            while (c0cn.element + i < charSequence.length() && JI6.A00(charSequence.charAt(c0cn.element + i))) {
                c0cn.element++;
            }
            if (c0cn.element >= i2) {
                List list = this.A00;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Integer num = ((J7D) list.get(i3)).A00;
                    int iIntValue = num != null ? num.intValue() : (c0cn.element - i2) + 1;
                    int i4 = i + iIntValue;
                    InterfaceC44403Kw6 interfaceC44403Kw6A00 = ((J7D) list.get(i3)).A00(charSequence, obj, i, i4);
                    if (interfaceC44403Kw6A00 != null) {
                        c43383KeV = new C43383KeV(this, interfaceC44403Kw6A00, AbstractC22356AkH.A0u(charSequence, i, i4), i3, 5);
                        return new QIC(c43383KeV, i);
                    }
                    i += iIntValue;
                }
                return Integer.valueOf(i);
            }
            hze = new HZE(18, this, c0cn);
        }
        c43383KeV = hze;
        return new QIC(c43383KeV, i);
    }

    public String toString() {
        return A00(this);
    }
}
