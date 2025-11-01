package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Csj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27326Csj {
    public int A00;
    public BSN A01;
    public JWW A02;
    public MigColorScheme A03;
    public C43961wV A04;
    public boolean A05;

    /* JADX WARN: Multi-variable type inference failed */
    public static final List A00(C27326Csj c27326Csj) {
        Object next;
        Object next2;
        BSN bsn = c27326Csj.A01;
        List list = (List) bsn.A02;
        if (!c27326Csj.A05) {
            return list;
        }
        boolean z = bsn.A01;
        Object obj = null;
        BTS[] btsArr = new BTS[2];
        Iterator it = list.iterator();
        if (!z) {
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((BTS) next).A01 == EnumC25919CJr.A04) {
                    break;
                }
            }
            btsArr[0] = next;
            for (Object obj2 : list) {
                if (((BTS) obj2).A01 == EnumC25919CJr.A05) {
                    obj = obj2;
                    break;
                }
            }
        } else {
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (((BTS) next2).A01 == EnumC25919CJr.A02) {
                    break;
                }
            }
            btsArr[0] = next2;
            for (Object obj22 : list) {
                if (((BTS) obj22).A01 == EnumC25919CJr.A03) {
                    obj = obj22;
                    break;
                }
            }
        }
        btsArr[1] = obj;
        return AbstractC93734aB.A1E(btsArr);
    }
}
