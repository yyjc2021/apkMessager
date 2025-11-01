package p000X;

import android.content.Intent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MXB {
    public InterfaceC76673fl A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;

    public void A00(MH9 mh9, String str, String str2, String str3) {
        C1GO c1go = (C1GO) C272118f.A01(65725);
        if (c1go.A0I()) {
            return;
        }
        synchronized (c1go) {
        }
        AbstractC44810L6p.A1K(C1CO.A08(), 2342156330636418059L);
        MXy mXy = (MXy) this.A02.get();
        if (mXy.A01 != null || mXy.A02 != null) {
            MTZ mtz = ((MXy) this.A02.get()).A01;
            if (mtz == null || str.equals(mtz.A02)) {
                return;
            }
            String strA0v = C18N.A0v(C1CO.A08(), 36876271376007909L);
            if (AbstractC29281Ij.A0A(strA0v)) {
                return;
            }
            List listA1C = AbstractC44812L6r.A1C(strA0v);
            if (!listA1C.contains(str)) {
                return;
            }
            String str4 = mtz.A02;
            if (listA1C.contains(str4) && listA1C.indexOf(str) >= listA1C.indexOf(str4)) {
                return;
            }
        }
        C18Q.A0W(str, str3, str2);
        MTZ mtz2 = new MTZ();
        mtz2.A02 = str;
        mtz2.A01 = str3;
        mtz2.A03 = str2;
        mtz2.A00 = mh9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mXy.A01 = mtz2;
        AbstractC44815L6u.A1G((C58402jW) this.A01.get(), true);
        C49Y c49y = (C49Y) AbstractC93734aB.A12(ECF.A0A(this.A00));
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.ixttriggers.INTEGRITY_REQUIRED");
        c49y.Cur(intentA03);
    }
}
