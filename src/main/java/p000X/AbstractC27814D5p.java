package p000X;

import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.D5p, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27814D5p {
    public static final int A00(C23896BPy c23896BPy, EnumC25960CLg enumC25960CLg) {
        Object obj;
        List list = c23896BPy.A02;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            EnumC25960CLg enumC25960CLg2 = (EnumC25960CLg) next;
            if (C24750yX.areEqual(enumC25960CLg2 != null ? enumC25960CLg2.stepName : null, enumC25960CLg.stepName)) {
                obj = next;
                break;
            }
        }
        int iIndexOf = list.indexOf(obj);
        if (iIndexOf != -1) {
            return iIndexOf + 1;
        }
        return -1;
    }

    public static final C23896BPy A01() {
        List listA1H = AbstractC16250gj.A1H(EnumC25960CLg.A09, EnumC25960CLg.A06, EnumC25960CLg.A02, EnumC25960CLg.A05, EnumC25960CLg.A04);
        C23896BPy c23896BPy = new C23896BPy();
        c23896BPy.A01 = "CUSTOM_AI_NO_VOICE_V0";
        c23896BPy.A00 = 5;
        c23896BPy.A02 = listA1H;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23896BPy;
    }

    public static final EnumC25960CLg A02(C23896BPy c23896BPy, EnumC25960CLg enumC25960CLg) {
        Object next;
        List list = c23896BPy.A02;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EnumC25960CLg enumC25960CLg2 = (EnumC25960CLg) next;
            if (C24750yX.areEqual(enumC25960CLg2 != null ? enumC25960CLg2.stepName : null, enumC25960CLg.stepName)) {
                break;
            }
        }
        int iIndexOf = list.indexOf(next);
        if (iIndexOf > 0) {
            return (EnumC25960CLg) list.get(iIndexOf - 1);
        }
        return null;
    }
}
