package p000X;

import com.google.common.collect.ImmutableSet;
import java.util.Iterator;

/* renamed from: X.5nl */
/* loaded from: classes4.dex */
public final class C121435nl implements InterfaceC163827l7 {
    /* JADX WARN: Code restructure failed: missing block: B:38:0x002b, code lost:
    
        if (r6.A01.contains(r1) != false) goto L39;
     */
    @Override // p000X.InterfaceC163827l7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        String str;
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        ImmutableSet immutableSet = c121415nj.A0I;
        if (immutableSet.isEmpty()) {
            str = "No triggers";
        } else {
            str = "Unsupported trigger";
            if (immutableSet.size() == 1) {
                Object objA0O = AbstractC12100Xa.A0O(immutableSet);
                if (objA0O == null) {
                    throw AnonymousClass001.A0O();
                }
            } else {
                Iterator it = c119195jf.A01.iterator();
                while (it.hasNext()) {
                    if (immutableSet.contains(it.next())) {
                        return AbstractC124735u2.A00();
                    }
                }
            }
        }
        return AbstractC124735u2.A03(str);
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return null;
    }
}
