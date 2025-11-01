package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35498GtN implements InterfaceC36384HQj {
    public Context A00;
    public FbUserSession A01;

    public C35498GtN(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC36384HQj
    public void AG1(C0X0 c0x0, FL5 fl5, User user, String str, String str2, String str3, int i, int i2) throws NumberFormatException {
        ELN eln = (ELN) C272118f.A01(99827);
        Integer num = C0RG.A0N;
        eln.A01(fl5, num, str, str2, str3, i, i2);
        ECK.A0b().A00(this.A00).A04(fl5, num, str, str2, str3, i, i2);
        C34424GQq c34424GQq = (C34424GQq) C273318u.A05(this.A00, 99573);
        C35599Gva c35599Gva = new C35599Gva(this, eln);
        C35602Gvd c35602Gvd = new C35602Gvd(this, eln, 2);
        FbUserSession fbUserSession = this.A01;
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        c34424GQq.A08(c0x0, fbUserSession, FNA.A09, EnumC32502FMu.A0J, c35599Gva, null, c35602Gvd, user);
    }

    @Override // p000X.InterfaceC36384HQj
    public void AG3(FL5 fl5, String str, String str2, String str3, int i, int i2) {
        ELL ellA00 = ECK.A0b().A00(this.A00);
        Integer num = C0RG.A0C;
        ellA00.A04(fl5, num, str, str2, str3, i, i2);
        FbUserSession fbUserSession = this.A01;
        ellA00.A03(fl5, num, str, str2, str3, i, i2);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99123);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C35648Gwx(mailboxFeature, mailboxFutureImplA04, str, i2, 5))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    @Override // p000X.InterfaceC36384HQj
    public void AG4(ThreadKey threadKey, FL5 fl5, String str, String str2, String str3, int i, int i2) {
        C18O.A1M(threadKey, 0, str);
        ELN eln = (ELN) C272118f.A01(99827);
        Integer num = C0RG.A01;
        eln.A01(fl5, num, str, str2, str3, i, i2);
        ECK.A0b().A00(this.A00).A04(fl5, num, str, str2, str3, i, i2);
        ((C1289265n) AbstractC165627oS.A12(this.A00, 68269)).A06(threadKey, "content_discovery_life_event");
    }

    @Override // p000X.InterfaceC36384HQj
    public void AG5(ThreadKey threadKey, FL5 fl5, MigColorScheme migColorScheme, String str, String str2, String str3, int i, int i2) {
        C18O.A1N(threadKey, 0, str);
        ELN eln = (ELN) C272118f.A01(99827);
        Integer num = C0RG.A0Y;
        eln.A01(fl5, num, str, str2, str3, i, i2);
        ECK.A0b().A00(this.A00).A04(fl5, num, str, str2, str3, i, i2);
        AbstractC272018e.A05(68401);
        Context context = this.A00;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(2132024677);
        c23061AwO.A05(2132024679);
        c23061AwO.A0C(GUH.A00, 2132024678);
        c23061AwO.A03();
    }
}
