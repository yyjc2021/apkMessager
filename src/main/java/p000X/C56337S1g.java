package p000X;

import android.content.Context;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.S1g, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56337S1g extends AnonymousClass794 {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final HOW A04;
    public final Context A05;
    public final OTMSContextualEntrypoint A06;
    public final MailboxThreadSourceKey A07;
    public final Boolean A08;
    public final Function0 A09;
    public volatile InterfaceC163977lN A0A;
    public volatile boolean A0B;

    public C56337S1g(Context context, OTMSContextualEntrypoint oTMSContextualEntrypoint, FbUserSession fbUserSession, ThreadKey threadKey, MailboxThreadSourceKey mailboxThreadSourceKey, Boolean bool, Function0 function0) {
        C18P.A1J(context, fbUserSession);
        this.A05 = context;
        this.A03 = threadKey;
        this.A01 = fbUserSession;
        this.A07 = mailboxThreadSourceKey;
        this.A06 = oTMSContextualEntrypoint;
        this.A09 = function0;
        this.A08 = bool;
        this.A02 = C273518x.A00(16414);
        this.A04 = new H6F(this, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC163977lN A00(C56337S1g c56337S1g, User user) {
        SN0 sn0;
        Object sn1;
        if (user.A0D()) {
            AbstractC272018e.A05(163992);
            Context contextA00 = FbInjector.A00();
            ThreadKey threadKey = c56337S1g.A03;
            FbUserSession fbUserSession = c56337S1g.A01;
            C24750yX.A0G(contextA00, 1);
            C25857CGz c25857CGz = new C25857CGz();
            c25857CGz.A00 = contextA00;
            c25857CGz.A04 = threadKey;
            c25857CGz.A01 = fbUserSession;
            c25857CGz.A02 = AbstractC165607oQ.A0J();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A05(163990);
            sn1 = new C5Nu(c25857CGz, GFH.A00(FbInjector.A00(), fbUserSession, threadKey), C60021U4h.A00);
        } else {
            if (AbstractC165627oS.A1a(c56337S1g.A09)) {
                AbstractC272018e.A05(163989);
                FbUserSession fbUserSession2 = c56337S1g.A01;
                C9WQ c9wq = new C9WQ();
                c9wq.A00 = fbUserSession2;
                sn0 = c9wq;
            } else {
                OTMSContextualEntrypoint oTMSContextualEntrypoint = c56337S1g.A06;
                if (oTMSContextualEntrypoint == null) {
                    AnonymousClass748 anonymousClass748 = AnonymousClass748.A00;
                    FbUserSession fbUserSession3 = c56337S1g.A01;
                    if (anonymousClass748.A00(fbUserSession3)) {
                        AbstractC272018e.A05(163991);
                        sn1 = new SN1(c56337S1g.A05, oTMSContextualEntrypoint, c56337S1g.A01, c56337S1g.A07);
                    } else if (AbstractC22359AkK.A1Y(c56337S1g.A08)) {
                        AbstractC272018e.A05(163993);
                        Context context = c56337S1g.A05;
                        ThreadKey threadKey2 = c56337S1g.A03;
                        SN0 sn02 = new SN0();
                        sn02.A00 = context;
                        sn02.A02 = threadKey2;
                        sn02.A01 = fbUserSession3;
                        sn0 = sn02;
                    } else {
                        sn1 = C112275Ns.A00;
                    }
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            sn1 = sn0;
        }
        return (InterfaceC163977lN) sn1;
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        this.A0B = true;
        if (this.A00) {
            InterfaceC163977lN interfaceC163977lN = this.A0A;
            if (interfaceC163977lN != null) {
                interfaceC163977lN.A6p(this.A04);
                return;
            }
            return;
        }
        this.A00 = true;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        C1E6.A0E(new S1W(this, 10), ((C2BR) C273318u.A05(contextA00, 66826)).A00(contextA00, this.A01, UserKey.A00(Long.valueOf(this.A03.A02))).A00(), C273418w.A0E(this.A02));
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        this.A0B = false;
        InterfaceC163977lN interfaceC163977lN = this.A0A;
        if (interfaceC163977lN != null) {
            interfaceC163977lN.Cp8(this.A04);
        }
    }
}
