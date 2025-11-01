package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Stack;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5S extends AD0 {
    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "HaloDetails";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        C25242Bsv c25242Bsv = new C25242Bsv(context, null);
        Integer num = C0RG.A0C;
        c25242Bsv.A02 = AnonymousClass016.A00(num, new EGH(c25242Bsv, 36));
        c25242Bsv.A01 = AnonymousClass016.A00(num, new C90W(15, context, c25242Bsv));
        c25242Bsv.A00 = C273318u.A01(context, 66204);
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(c25242Bsv), c25242Bsv, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25242Bsv;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean BY0() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060 A[LOOP:0: B:34:0x005a->B:36:0x0060, LOOP_END] */
    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D7q(FbUserSession fbUserSession) {
        Iterator it;
        CX6 cx6 = (CX6) C1C7.A02(null, fbUserSession, 81992);
        Stack stack = cx6.A03;
        if (stack.size() == 1) {
            return false;
        }
        CLN cln = (CLN) stack.peek();
        C24750yX.A0F(cln);
        if (cln.ordinal() == 3) {
            C27610CyY c27610CyY = (C27610CyY) C273418w.A0D(cx6.A01);
            FbUserSession fbUserSession2 = cx6.A00;
            C24750yX.A0G(fbUserSession2, 0);
            C26997Cmz c26997Cmz = c27610CyY.A04;
            if (c26997Cmz == null) {
                stack.pop();
                it = cx6.A02.iterator();
                while (it.hasNext()) {
                    ((C33874FxO) it.next()).A00.A0d(null, true);
                }
            } else if (c27610CyY.A06 != null) {
                c27610CyY.A06 = null;
                C27610CyY.A00(fbUserSession2, c27610CyY);
            } else {
                ((C27610CyY) C273418w.A0D(F32.A07(c26997Cmz.A00).A01)).A02(null);
                stack.pop();
                it = cx6.A02.iterator();
                while (it.hasNext()) {
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 24;
    }
}
