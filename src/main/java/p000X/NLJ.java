package p000X;

import com.facebook.common.util.TriState;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class NLJ {
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final LinkedList A01 = C18N.A11();

    public static final void A00(BSi bSi, NLJ nlj) {
        if (A01()) {
            LinkedList linkedList = nlj.A01;
            synchronized (linkedList) {
                while (linkedList.size() >= 200) {
                    linkedList.removeFirst();
                }
                linkedList.add(bSi);
            }
        }
    }

    public static final boolean A01() {
        return AnonymousClass001.A1U(C272118f.A01(131145)) && TriState.YES == AbstractC272018e.A05(66263);
    }

    public final void A02(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (A01()) {
            A00(new BSi(C0RG.A01, str, str2, null, 8, C273418w.A00(this.A00)), this);
        }
    }
}
