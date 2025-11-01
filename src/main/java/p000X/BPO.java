package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Stack;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPO extends AbstractC878046y {
    public static final CX6 A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        CX6 cx6 = new CX6();
        cx6.A00 = fbUserSessionA0A;
        cx6.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 82458);
        Stack stack = new Stack();
        cx6.A03 = stack;
        cx6.A02 = AbstractC165607oQ.A1B();
        stack.push(CLN.A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cx6;
    }
}
