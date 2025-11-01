package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;

/* renamed from: X.7ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166747ql implements InterfaceC30162EAw {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02 = C273518x.A00(67758);

    public C166747ql(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ Float AMW() {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93764aE.A13(context, interfaceC21908AcS, migColorScheme);
        EFW efwA0p = AbstractC165627oS.A0p();
        String strA0t = C18N.A0t(context, 2132026573);
        String strA0t2 = C18N.A0t(context, 2132026574);
        AbstractC30254EFd abstractC30254EFdA00 = efwA0p.A00(context, C8r4.A00(this, 22), C29V.A07, migColorScheme, C0RG.A00, strA0t2);
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        c0dkA0H.A03(strA0t);
        c0dkA0H.A03(". ");
        AbstractC165617oR.A15(c0dkA0H, strA0t2, abstractC30254EFdA00, 33);
        return c0dkA0H.A00();
    }

    @Override // p000X.InterfaceC30162EAw
    public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132026573;
    }

    @Override // p000X.InterfaceC30162EAw
    public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
        Integer num;
        C24750yX.A0G(interfaceC21908AcS, 0);
        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C1299469t.A00);
        return (botResponseMetadata == null || (num = botResponseMetadata.A06) == null || num.intValue() != 9) ? false : true;
    }

    @Override // p000X.InterfaceC30162EAw
    public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC30162EAw
    public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC30162EAw
    public boolean D9B() {
        return false;
    }
}
