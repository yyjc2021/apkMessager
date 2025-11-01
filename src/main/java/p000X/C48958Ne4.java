package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ne4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48958Ne4 implements InterfaceC44628Kzm {
    public final /* synthetic */ LGO A00;
    public final /* synthetic */ C49946O5f A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ InterfaceC50496OVj A03;
    public final /* synthetic */ String A04;

    public C48958Ne4(LGO lgo, C49946O5f c49946O5f, HTZ htz, InterfaceC50496OVj interfaceC50496OVj, String str) {
        this.A04 = str;
        this.A02 = htz;
        this.A03 = interfaceC50496OVj;
        this.A00 = lgo;
        this.A01 = c49946O5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // p000X.InterfaceC44628Kzm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        String str;
        String str2;
        J8M j8m;
        C24750yX.A0G(context, 0);
        String str3 = this.A04;
        String strA05 = LFN.A05(this.A02);
        InterfaceC50496OVj interfaceC50496OVj = this.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LGO lgo = this.A00;
        C49946O5f c49946O5f = this.A01;
        HYD hyd = c49946O5f.A04;
        AbstractC22360AkL.A1N(str3, lgo);
        C44944LDo c44944LDoA03 = NO5.A00.A03(context, str3);
        if (c44944LDoA03 == null) {
            str = "CDSBloksBottomSheetController";
            str2 = "Cannot insert a new Screen without a valid bottom sheet - no bottom sheet contains the screen ID";
        } else {
            InterfaceC50568OZd interfaceC50568OZdA01 = NP3.A01(context, lgo, NP3.A00(c44944LDoA03), hyd, c49946O5f, strA05);
            Deque deque = c44944LDoA03.A04.A00.A0O;
            str = "CDSBloksBottomSheetDelegate";
            if (deque.isEmpty()) {
                str2 = "Attempting to insert a new Screen when the stack is empty. The new screen was not added.";
            } else {
                C44937LDf c44937LDf = (C44937LDf) deque.peekLast();
                if (c44937LDf == null || !C44937LDf.A00(c44937LDf, str3)) {
                    Iterator it = deque.iterator();
                    C24750yX.A0C(it);
                    int i = 0;
                    while (it.hasNext()) {
                        C44937LDf c44937LDf2 = (C44937LDf) it.next();
                        i++;
                        if (str3.equals(c44937LDf2.A03.Abw())) {
                            NH1 nh1A02 = c44937LDf2.A01;
                            ArrayList arrayListA0v = AnonymousClass001.A0v(deque);
                            C24750yX.A0G(C44945LDp.A05, 0);
                            MZS mzs = C44943LDn.A02(null).A03;
                            if (mzs != null) {
                                nh1A02 = nh1A02.A02(mzs);
                            }
                            arrayListA0v.add(i, new C44937LDf(interfaceC50568OZdA01, nh1A02, interfaceC50496OVj));
                            deque.clear();
                            deque.addAll(arrayListA0v);
                            j8m = C36687Hba.A00;
                            if (j8m == null) {
                                j8m.A01();
                                return;
                            }
                            return;
                        }
                    }
                    str2 = "Attempting to insert a new Screen insert before with an invalid screen ID. The new screen was not added.";
                } else {
                    str2 = "Attempting to insert a new Screen insert before the root screen in the stack. The new screen was not added.";
                }
            }
        }
        AbstractC36971HgL.A02(str, str2);
        j8m = C36687Hba.A00;
        if (j8m == null) {
        }
    }
}
