package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7qn */
/* loaded from: classes5.dex */
public final class C166767qn {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    public C166767qn(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 69217);
        this.A02 = C273518x.A00(67758);
    }

    public final InterfaceC17500kW A00(EnumC170477xf enumC170477xf) {
        if (!A03(enumC170477xf)) {
            return C17450kR.A00;
        }
        CSZ csz = (CSZ) C273418w.A0D(this.A01);
        C0M4 c0m4 = this.A02.A00;
        int iA08 = C18N.A08(C1CO.A04(c0m4), 72624387987342943L);
        int iA082 = C18N.A08(C1CO.A04(c0m4), 72624387987277406L);
        c0m4.get();
        int iA083 = C18N.A08(C1CO.A03(), 72624387987211869L);
        C9Sy c9Sy = (C9Sy) C273418w.A0D(csz.A01);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c9Sy, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59003Tga(c9Sy, mailboxFutureImplA04, iA08, iA082, iA083), false);
        return C0G6.A00(new C22378Ake(mailboxFutureImplA04, csz, (InterfaceC09350Kg) null, 16, 42));
    }

    public final void A01(Context context, C0X0 c0x0, C2ON c2on, EnumC25928CKa enumC25928CKa, ThreadKey threadKey, EnumC170477xf enumC170477xf, Function0 function0, Function0 function02, Function0 function03, Function1 function1, boolean z) {
        boolean zA0U = C24750yX.A0U(context, c0x0);
        C18O.A1P(threadKey, 6, c2on);
        C143036mS c143036mS = (C143036mS) AbstractC272018e.A07(context, 82658);
        c143036mS.A0K(context, c0x0, c2on, this.A00, enumC25928CKa, threadKey, function0, new C29748Dxh(c143036mS, context, this, c0x0, function02, function03, threadKey, c2on, enumC170477xf, function1, zA0U ? 1 : 0, z));
    }

    public final void A02(Context context, C0X0 c0x0, C2ON c2on, EnumC25928CKa enumC25928CKa, ThreadKey threadKey, EnumC170477xf enumC170477xf, Function0 function0, Function0 function02, boolean z) {
        C24750yX.A0I(context, c0x0);
        C24750yX.A0G(threadKey, 4);
        AbstractC93764aE.A14(c2on, enumC25928CKa, enumC170477xf);
        A01(context, c0x0, c2on, enumC25928CKa, threadKey, enumC170477xf, function02, C21700AXn.A00, C21701AXo.A00, new C29965E3g(function0, 24), z);
    }

    public final boolean A03(EnumC170477xf enumC170477xf) {
        C24750yX.A0G(enumC170477xf, 0);
        return ((C45401z8) C272118f.A01(67779)).A0Q(enumC170477xf);
    }
}
