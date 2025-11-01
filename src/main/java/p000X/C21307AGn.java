package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.messagepicker.MessagePickerFragment;
import com.facebook.messaging.integrity.frx.messagepicker.model.MessagePickerPageData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.AGn */
/* loaded from: classes5.dex */
public final class C21307AGn implements InterfaceC163847l9 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C205699pM A01;
    public final /* synthetic */ MailboxThreadSourceKey A02;

    public C21307AGn(FbUserSession fbUserSession, C205699pM c205699pM, MailboxThreadSourceKey mailboxThreadSourceKey) {
        this.A00 = fbUserSession;
        this.A02 = mailboxThreadSourceKey;
        this.A01 = c205699pM;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C9MG A00(InterfaceC22249AiT interfaceC22249AiT) {
        ThreadThemeInfo threadThemeInfo;
        C24750yX.A0G(interfaceC22249AiT, 1);
        C21407ALn c21407ALn = new C21407ALn(((C112095Na) AbstractC29061Hl.A06(this.A00, 68019)).A00(this.A02));
        if (interfaceC22249AiT.Awf() != 1) {
            c21407ALn.Crz();
        }
        MessagePickerFragment messagePickerFragment = this.A01.A00;
        messagePickerFragment.A06 = interfaceC22249AiT;
        messagePickerFragment.A05 = c21407ALn;
        FbUserSession fbUserSession = messagePickerFragment.A00;
        if (fbUserSession != null) {
            C147916v2 c147916v2 = (C147916v2) C1C7.A05(fbUserSession, 65996);
            int i = C208279uh.A0R;
            Context contextRequireContext = messagePickerFragment.requireContext();
            C0K4 c0k4 = messagePickerFragment.A0E;
            ThreadKey threadKey = (ThreadKey) c0k4.getValue();
            MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) messagePickerFragment.A0D.getValue();
            FbUserSession fbUserSession2 = messagePickerFragment.A00;
            if (fbUserSession2 != null) {
                ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) AbstractC165617oR.A0l(messagePickerFragment, 66153);
                C96T c96t = new C96T(messagePickerFragment.requireContext());
                C5OA c5oaB9r = interfaceC22249AiT.B9r();
                if (c5oaB9r != null) {
                    threadThemeInfo = c5oaB9r.A00;
                } else {
                    AbstractC272018e.A05(68731);
                    C56762gV c56762gV = InterfaceC56752gU.A00;
                    threadThemeInfo = C56762gV.A00;
                }
                InterfaceC147926v3 interfaceC147926v3A00 = c147916v2.A00((ThreadKey) c0k4.getValue());
                AMZ amz = new AMZ(messagePickerFragment);
                FbUserSession fbUserSession3 = messagePickerFragment.A00;
                if (fbUserSession3 != null) {
                    boolean zA01 = AbstractC148016vC.A01(fbUserSession3, (ThreadKey) c0k4.getValue());
                    C18O.A1M(threadKey, 3, mailboxThreadSourceKey);
                    C24750yX.A0G(threadViewColorScheme, 6);
                    C208279uh c208279uh = new C208279uh();
                    c208279uh.A01 = messagePickerFragment;
                    c208279uh.A00 = contextRequireContext;
                    c208279uh.A04 = threadKey;
                    c208279uh.A07 = mailboxThreadSourceKey;
                    c208279uh.A02 = fbUserSession2;
                    c208279uh.A05 = threadViewColorScheme;
                    c208279uh.A08 = c96t;
                    c208279uh.A0B = threadThemeInfo;
                    c208279uh.A0C = interfaceC147926v3A00;
                    c208279uh.A09 = amz;
                    c208279uh.A0Q = zA01;
                    c208279uh.A0A = messagePickerFragment;
                    c208279uh.A03 = C273318u.A00(68602);
                    C33331bj c33331bj = C5NW.A01;
                    MigColorScheme migColorScheme = threadViewColorScheme.A0E;
                    C24750yX.A0C(migColorScheme);
                    c208279uh.A06 = new C5NW(migColorScheme);
                    c208279uh.A0P = C21742AZd.A00(C0RG.A01, c208279uh, 16);
                    Integer num = C0RG.A0C;
                    c208279uh.A0L = C21742AZd.A00(num, c208279uh, 12);
                    c208279uh.A0G = C21742AZd.A00(num, c208279uh, 10);
                    c208279uh.A0D = C21742AZd.A00(num, c208279uh, 7);
                    c208279uh.A0M = C21742AZd.A00(num, c208279uh, 13);
                    c208279uh.A0O = C21742AZd.A00(num, c208279uh, 15);
                    c208279uh.A0E = C21742AZd.A00(num, c208279uh, 8);
                    c208279uh.A0J = AnonymousClass016.A00(num, C21698AXl.A00);
                    c208279uh.A0F = C21742AZd.A00(num, c208279uh, 9);
                    c208279uh.A0N = C21742AZd.A00(num, c208279uh, 14);
                    c208279uh.A0H = AnonymousClass016.A00(num, C21696AXj.A00);
                    c208279uh.A0K = C21742AZd.A00(num, c208279uh, 11);
                    c208279uh.A0I = AnonymousClass016.A00(num, C21697AXk.A00);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession4 = messagePickerFragment.A00;
                    if (fbUserSession4 != null) {
                        MessagePickerPageData messagePickerPageData = messagePickerFragment.A03;
                        if (messagePickerPageData == null) {
                            messagePickerPageData = MessagePickerPageData.A04;
                        }
                        ThreadViewColorScheme threadViewColorScheme2 = (ThreadViewColorScheme) AbstractC165617oR.A0l(messagePickerFragment, 66153);
                        InterfaceC36401HRb interfaceC36401HRb = messagePickerFragment.A0C;
                        C199899cf c199899cf = messagePickerFragment.A0B;
                        C205689pL c205689pL = messagePickerFragment.A09;
                        C24750yX.A0G(threadViewColorScheme2, 3);
                        C18O.A1P(interfaceC36401HRb, 6, c199899cf);
                        C9MG c9mg = new C9MG();
                        c9mg.A00 = fbUserSession4;
                        c9mg.A03 = messagePickerPageData;
                        c9mg.A05 = threadViewColorScheme2;
                        c9mg.A08 = interfaceC22249AiT;
                        c9mg.A07 = c21407ALn;
                        c9mg.A06 = interfaceC36401HRb;
                        c9mg.A02 = c199899cf;
                        c9mg.A04 = c208279uh;
                        c9mg.A01 = c205689pL;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        messagePickerFragment.A04 = c9mg;
                        LithoView lithoView = messagePickerFragment.A02;
                        if (lithoView != null) {
                            lithoView.A11(c9mg);
                        }
                        C9MG c9mg2 = messagePickerFragment.A04;
                        if (c9mg2 != null) {
                            return c9mg2;
                        }
                        C24750yX.A0O("messagePickerComponent");
                    } else {
                        C24750yX.A0O("fbUserSession");
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163847l9
    public /* bridge */ /* synthetic */ C1GB Cpl(C41681s6 c41681s6, Object obj) {
        return A00((InterfaceC22249AiT) obj);
    }

    @Override // p000X.InterfaceC163847l9
    public C1GB Cq0(C41681s6 c41681s6) {
        return A00(InterfaceC142656lo.A00);
    }
}
