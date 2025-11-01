package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.EJe */
/* loaded from: classes7.dex */
public final class C30347EJe {
    public HQ6 A00;
    public String A01;
    public Context A02;
    public final FbUserSession A04;
    public final C0M4 A05 = C271918d.A00(244);
    public final C0M4 A03 = C271918d.A00(601);

    public C30347EJe(FbUserSession fbUserSession, Context context) {
        this.A04 = fbUserSession;
        this.A02 = context;
    }

    public void A00(String str, List list) {
        this.A01 = str;
        if (list == null || list.isEmpty()) {
            return;
        }
        C4MP c4mp = (C4MP) this.A05.get();
        FbUserSession fbUserSession = this.A04;
        Context context = this.A02;
        EDM edmA00 = EDM.A00(this, 48);
        String str2 = this.A01;
        AbstractC272018e.A0F(c4mp);
        try {
            C30350EJh c30350EJh = new C30350EJh(context, fbUserSession, edmA00, str2);
            AbstractC272018e.A0D();
            c30350EJh.A01(list);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
