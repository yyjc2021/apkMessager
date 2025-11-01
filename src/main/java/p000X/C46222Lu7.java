package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lu7, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46222Lu7 extends C7TS {
    public FbUserSession A00;
    public InterfaceC161457h9 A01;

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C46227LuL c46227LuL = new C46227LuL();
        c46227LuL.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46227LuL;
    }

    @Override // p000X.C7TS
    public String A01() {
        return AbstractC50862Ofx.A00(23);
    }

    @Override // p000X.C7TS
    public String A02() {
        return "business_inbox_appointment";
    }

    @Override // p000X.C7TS
    public String A03() {
        return "business_tools";
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
        C24750yX.A0G(abstractC42536KBi, 0);
        InterfaceC161457h9 interfaceC161457h9 = this.A01;
        C24750yX.A0G(interfaceC161457h9, 0);
        View view = abstractC42536KBi.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((C46225LuD) view).A02.A03 = interfaceC161457h9;
    }
}
