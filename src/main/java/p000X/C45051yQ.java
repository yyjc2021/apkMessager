package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fury.context.ReqContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.1yQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45051yQ {
    public final C0X0 A00;
    public final FbUserSession A01;
    public final C45041yP A02;
    public final C45J A03;

    public C45051yQ(C0X0 c0x0, FbUserSession fbUserSession, C45041yP c45041yP) {
        C24750yX.A0G(c0x0, 3);
        this.A02 = c45041yP;
        this.A01 = fbUserSession;
        this.A00 = c0x0;
        this.A03 = new C45J() { // from class: X.1yR
            @Override // p000X.C45J
            public final void Buc() {
                C45051yQ c45051yQ = this.A00;
                ReqContext reqContextA04 = C03H.A04("InboxSearchBarFactory", 0);
                try {
                    C34871er c34871er = c45051yQ.A02.A00;
                    CallerContext callerContext = C34871er.A1R;
                    c34871er.A0M.Cfx(C0RG.A00);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(reqContextA04, th);
                        throw th2;
                    }
                }
            }
        };
    }

    public final AbstractC63432tz A00(final C41681s6 c41681s6, EnumC28201Db enumC28201Db, MigColorScheme migColorScheme, final boolean z) {
        C1GB c77133i5;
        FbUserSession fbUserSession = this.A01;
        C35331fn c35331fn = (C35331fn) AbstractC29061Hl.A06(fbUserSession, 69567);
        C271918d c271918d = new C271918d(68092);
        if (c35331fn.A01()) {
            C36711iD c36711iD = (C36711iD) c271918d.get();
            FbUserSession fbUserSession2 = c35331fn.A02;
            if (!c36711iD.A01(fbUserSession2) && (!((C36711iD) C273418w.A0D(c35331fn.A04)).A05(fbUserSession2) || c35331fn.A00 != EnumC28201Db.A06)) {
                AbstractC272018e.A05(67985);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                Context context = c41681s6.A0C;
                C24750yX.A0C(context);
                String strA0f = C18O.A0f(context, AbstractC37051iq.A00(context, fbUserSession, enumC28201Db), 2132032653);
                anonymousClass273A012.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A03, migColorScheme, null, strA0f, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
                EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                anonymousClass273A012.A1s(anonymousClass277, enumC45451zD.A00());
                anonymousClass273A012.A2R(C28u.FLEX_START);
                anonymousClass273A012.A0Y(1.0f);
                anonymousClass273A01.A2P(anonymousClass273A012.A00);
                anonymousClass273A01.A0L();
                C18O.A13(anonymousClass273A01, enumC45451zD, anonymousClass277);
                C18O.A13(anonymousClass273A01, enumC45451zD, AnonymousClass277.END);
                anonymousClass273A01.A0a(36.0f);
                anonymousClass273A01.A2U();
                return anonymousClass273A01.A00;
            }
        }
        C479829g c479829g = new C479829g(migColorScheme);
        C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
        C40501pk c40501pk = (C40501pk) C272118f.A01(67782);
        AbstractC272018e.A05(68418);
        C480129k c480129kA05 = C29h.A05(c41681s6);
        c480129kA05.A2P(fbUserSession);
        c480129kA05.A2R(c479829g);
        c480129kA05.A15(migColorScheme.BHB());
        c480129kA05.A2Q(this.A03);
        AbstractC272018e.A05(66085);
        C480529p c480529p = new C480529p(fbUserSession, new C480429o(new C34631eO(2000L), c41681s6, this, z));
        C29h c29h = c480129kA05.A01;
        c29h.A02 = c480529p.makeShallowCopy();
        c29h.A0A = C41321rL.A00(c41321rL).A0n() ? c41681s6.A0P(2132032652) : null;
        c29h.A0D = C41321rL.A00(c41321rL).A0n();
        c29h.A0B = z;
        c480129kA05.A2A("search_bar");
        if (C35791gc.A04(fbUserSession)) {
            Context context2 = c41681s6.A0C;
            C24750yX.A0C(context2);
            if (!AbstractC480629q.A05(context2)) {
                c29h.A09 = Float.valueOf(6.0f);
            }
        }
        if (!c40501pk.A08()) {
            if (((C56522fu) C272118f.A01(66946)).A02()) {
                c77133i5 = new C77133i5(fbUserSession, c479829g.A00);
            }
            return c480129kA05.A2N();
        }
        AbstractC272018e.A05(68221);
        final C34631eO c34631eO = new C34631eO(2000L);
        c77133i5 = new C76883hb(fbUserSession, Float.valueOf(32.0f), new C4MB(new InterfaceC93384Yy() { // from class: X.3ha
            @Override // p000X.InterfaceC93384Yy
            public void Buc() {
                C22367AkT c22367AkTA0G;
                if (z || c34631eO.A00() || (c22367AkTA0G = C18O.A0G()) == null) {
                    return;
                }
                Context context3 = c41681s6.A0C;
                C24750yX.A0C(context3);
                c22367AkTA0G.A0D(context3, this.A00, null, EnumC25905CJd.A03, null, EnumC28021Bz.A1K.toString(), null, false);
            }
        }, 19));
        c29h.A03 = c77133i5.makeShallowCopy();
        return c480129kA05.A2N();
    }
}
