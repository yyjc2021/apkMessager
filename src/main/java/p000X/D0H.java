package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0H {
    public static final InterfaceC146816tC A00(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb, C137236bs c137236bs) {
        AbstractC93764aE.A13(c137236bs, abstractC90674Kz, fbUserSession);
        C146836tE c146836tEA0p = AbstractC22354AkF.A0p(c137236bs);
        DXE dxe = new DXE();
        dxe.A01 = fbUserSession;
        dxe.A0C = ebb;
        dxe.A0A = interfaceC161447h8;
        dxe.A0B = interfaceC161457h9;
        Context context = c137236bs.A00;
        dxe.A00 = context;
        dxe.A04 = C273318u.A01(context, 82801);
        dxe.A05 = C273518x.A00(16397);
        dxe.A03 = C273318u.A00(65947);
        dxe.A07 = C273318u.A00(82948);
        dxe.A08 = AbstractC93734aB.A0b();
        dxe.A02 = C273318u.A00(68497);
        dxe.A0H = new C147136ti();
        C28368DWn c28368DWn = new C28368DWn();
        c28368DWn.A01 = ebb;
        c28368DWn.A00 = C273518x.A00(16440);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dxe.A0D = c28368DWn;
        CR8 cr8 = new CR8();
        cr8.A00 = ebb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dxe.A0E = cr8;
        C28372DWx c28372DWx = new C28372DWx();
        c28372DWx.A00 = interfaceC161457h9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dxe.A0F = c28372DWx;
        dxe.A09 = C273318u.A01(context, 82160);
        dxe.A06 = C273318u.A00(69154);
        dxe.A0G = AbstractC137616cZ.A00;
        dxe.A0I = AnonymousClass016.A01(C22408Al8.A08(c137236bs, abstractC90674Kz, 48));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c146836tEA0p.A02 = dxe;
        return c146836tEA0p.A00(context);
    }
}
