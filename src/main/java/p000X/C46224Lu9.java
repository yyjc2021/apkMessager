package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.richmedia.keyboard.BusinessInboxSendFileKeyboardView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lu9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46224Lu9 extends C7TS {
    public C0X0 A00;
    public FbUserSession A01;

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        C46228LuM c46228LuM = new C46228LuM();
        c46228LuM.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46228LuM;
    }

    @Override // p000X.C7TS
    public String A01() {
        return "SEND_FILE";
    }

    @Override // p000X.C7TS
    public String A02() {
        return "business_inbox_send_file";
    }

    @Override // p000X.C7TS
    public String A03() {
        return "business_tools";
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
        C24750yX.A0G(abstractC42536KBi, 0);
        C0X0 c0x0 = this.A00;
        C24750yX.A0G(c0x0, 0);
        View view = abstractC42536KBi.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((BusinessInboxSendFileKeyboardView) view).A00 = c0x0;
    }
}
