package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.GEo */
/* loaded from: classes7.dex */
public final class C34245GEo {
    /* JADX WARN: Finally extract failed */
    public static Fh4 A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36343HOu interfaceC36343HOu, InterfaceC36344HOv interfaceC36344HOv) {
        C24750yX.A0G(context, 2);
        Fh4 fh4 = new Fh4();
        fh4.A01 = fbUserSession;
        fh4.A00 = context;
        C4MP c4mp = (C4MP) AbstractC272018e.A05(693);
        C4MP c4mp2 = (C4MP) AbstractC272018e.A07(context, 695);
        C4MP c4mp3 = (C4MP) AbstractC272018e.A05(694);
        AbstractC272018e.A0F(c4mp);
        try {
            C32631FSd c32631FSd = new C32631FSd();
            c32631FSd.A00 = c0x0;
            AbstractC272018e.A0D();
            fh4.A02 = c32631FSd;
            AbstractC272018e.A0F(c4mp2);
            FX0 fx0 = new FX0();
            fx0.A00 = context;
            fx0.A01 = interfaceC36344HOv;
            fx0.A02 = FKL.A03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            fh4.A04 = fx0;
            AbstractC272018e.A0F(c4mp3);
            FfE ffE = new FfE();
            ffE.A01 = fbUserSession;
            ffE.A00 = context;
            ffE.A04 = interfaceC36343HOu;
            ffE.A03 = new C33758FvC(ffE);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            fh4.A03 = ffE;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return fh4;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
