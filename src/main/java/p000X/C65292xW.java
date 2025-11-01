package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65292xW extends C89744Gn {
    public final List A00;

    @NeverInline
    public C65292xW(C89744Gn c89744Gn, C89744Gn c89744Gn2) {
        super(new C1GF(null, null), C1GE.A02, null, -1);
        this.A00 = AbstractC16250gj.A1D(c89744Gn, c89744Gn2);
    }

    @Override // p000X.C89744Gn
    public Object A00(Object obj) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((C89744Gn) list.get(i)).A00(obj);
        }
        return null;
    }

    @Override // p000X.C89744Gn
    /* renamed from: A01 */
    public boolean isEquivalentTo(C89744Gn c89744Gn) {
        C65292xW c65292xW;
        if (this != c89744Gn) {
            if (c89744Gn != null && C24750yX.A0T(c89744Gn, this)) {
                List list = null;
                if ((c89744Gn instanceof C65292xW) && (c65292xW = (C65292xW) c89744Gn) != null) {
                    list = c65292xW.A00;
                }
                List list2 = this.A00;
                int size = list2.size();
                if (list != null && size == list.size()) {
                    Iterable iterableA09 = AbstractC066207a.A09(0, size);
                    if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
                        Iterator it = iterableA09.iterator();
                        while (it.hasNext()) {
                            int iA00 = ((AbstractC09700Me) it).A00();
                            if (!((C89744Gn) list2.get(iA00)).isEquivalentTo((C89744Gn) list.get(iA00))) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
