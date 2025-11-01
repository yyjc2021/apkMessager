package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes7.dex */
public final class GFX {
    public static final void A00(View view, FbUserSession fbUserSession) {
        C24750yX.A0I(view, fbUserSession);
        AbstractC272018e.A05(66848);
        InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) C1C7.A02(null, fbUserSession, 68165);
        CX6 cx6 = (CX6) C1C7.A02(null, fbUserSession, 81992);
        if (interfaceC22289Aj9.AXR() == 24) {
            cx6.A00(CLN.A02);
            return;
        }
        interfaceC22289Aj9.DAQ(24);
        CLN cln = CLN.A02;
        Stack stack = cx6.A03;
        stack.clear();
        stack.push(cln);
        Iterator it = cx6.A02.iterator();
        while (it.hasNext()) {
            ((C33874FxO) it.next()).A00.A0d(null, null);
        }
    }
}
