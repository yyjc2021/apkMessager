package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GAH {
    public final C33307FnN A02 = (C33307FnN) AbstractC272018e.A05(99166);
    public final HTL A00 = (HTL) AbstractC272018e.A05(699);
    public final C51a A01 = (C51a) AbstractC272018e.A05(67325);

    public void A00(FbUserSession fbUserSession, InterfaceC36371HPw interfaceC36371HPw, C2B8 c2b8, GLC glc, Map map) {
        C1070951h c1070951h = new C1070951h(fbUserSession, c2b8);
        C30419EMh c30419EMh = new C30419EMh();
        c30419EMh.A01 = interfaceC36371HPw;
        c30419EMh.A00 = c1070951h;
        c30419EMh.A02 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList.Builder builder = glc.A07;
        builder.add((Object) c30419EMh);
        builder.add((Object) this.A00.A0x(fbUserSession, map));
    }
}
