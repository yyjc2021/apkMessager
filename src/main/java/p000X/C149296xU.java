package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.6xU */
/* loaded from: classes4.dex */
public final class C149296xU {
    public final Context A00;
    public final WeakReference A01;

    public C149296xU(Context context, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC90084Ig, 2);
        this.A00 = context;
        this.A01 = new WeakReference(interfaceC90084Ig);
    }

    public void A00(InterfaceC44359KvM interfaceC44359KvM, String str, int i) {
        C271818c c271818cA00 = C271818c.A00(16494);
        C79Y c79y = (C79Y) AbstractC272018e.A05(65780);
        InterfaceC90084Ig interfaceC90084Ig = (InterfaceC90084Ig) this.A01.get();
        C0X0 c0x0BjJ = interfaceC90084Ig != null ? interfaceC90084Ig.BjJ() : null;
        Context context = this.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        if (!c79y.A08(str) || c0x0BjJ == null) {
            interfaceC44359KvM.BxG();
            return;
        }
        if (AbstractC061004r.A0I(str, new String[]{"semi_free_messenger_placeholder", C18M.A00(48), C18M.A00(487), C18M.A00(483), C18M.A00(116), C18M.A00(54), C18M.A00(23), C18M.A00(29), C18M.A00(47)})) {
            ((QuickPerformanceLogger) c271818cA00.get()).markerStart(238949909);
            ((QuickPerformanceLogger) c271818cA00.get()).markerAnnotate(238949909, AbstractC36434HSp.A00(112), str);
        }
        String string = context.getString(i);
        C24750yX.A0G(fbUserSessionA0M, 1);
        K9E k9e = new K9E();
        k9e.A00 = fbUserSessionA0M;
        k9e.A01 = interfaceC44359KvM;
        k9e.A02 = AbstractC93734aB.A1C(interfaceC44359KvM);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c79y.A06(k9e, str, string);
        c79y.A05(c0x0BjJ, str);
    }
}
