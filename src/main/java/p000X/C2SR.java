package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.notify.opener.C0208xc4977e8f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.2SR */
/* loaded from: classes2.dex */
public final class C2SR {
    public long A00;
    public EnumC56827SXp A01;
    public C68583Bn A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C19p A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final AtomicBoolean A0B;
    public final Context A0C;

    public C2SR(Context context) {
        C24750yX.A0G(context, 1);
        this.A0C = context;
        C19p c19p = (C19p) C272118f.A01(66011);
        this.A05 = c19p;
        FbUserSession fbUserSessionA02 = c19p.A02();
        this.A04 = fbUserSessionA02;
        this.A08 = AbstractC29061Hl.A02(fbUserSessionA02, 65623);
        this.A0A = AbstractC29061Hl.A02(fbUserSessionA02, 83312);
        this.A09 = C273318u.A00(82985);
        this.A07 = C273318u.A00(147846);
        this.A06 = C273318u.A00(16425);
        this.A0B = new AtomicBoolean(false);
    }

    public static final void A00(Context context, ViewGroup viewGroup, C2SR c2sr) {
        ((C94424bR) C273418w.A0D(c2sr.A09)).A05("Note could not be displayed, no RichStatus available");
        C273418w c273418wA01 = C273318u.A01(context, 67082);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
        if (viewGroup == null || viewGroup.getParent() == null) {
            return;
        }
        ((C93834aM) C273418w.A0D(c273418wA01)).A03(viewGroup, migColorScheme, C18N.A0t(context, 2132029299));
    }

    public final void A01(final Context context, final ViewGroup viewGroup, EnumC56827SXp enumC56827SXp, String str) {
        C18O.A1M(context, 3, viewGroup);
        C94424bR c94424bR = (C94424bR) C273418w.A0D(this.A09);
        FbUserSession fbUserSession = this.A04;
        c94424bR.A05("Started RichStatus fetch");
        this.A03 = true;
        this.A0B.set(false);
        if (str == null) {
            C18960nH.A0E("NoteNotificationOpener", "Received null noteId from notification");
            A00(context, viewGroup, this);
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.3ZK
            public static final String __redex_internal_original_name = "NoteNotificationOpener$enqueue$timeoutRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C2SR c2sr = this;
                c2sr.A0B.set(true);
                C273418w.A0G(c2sr.A07);
                ((MobileConfigUnsafeContext) C1CO.A0A(c2sr.A04)).AkJ(37167337014690523L);
                C2SR.A00(context, viewGroup, c2sr);
            }
        };
        C4C8 c4c8 = (C4C8) C273418w.A0D(this.A06);
        C273418w.A0G(this.A07);
        c4c8.Cht(runnable, ((long) ((MobileConfigUnsafeContext) C1CO.A0B(fbUserSession, 0)).AkJ(37167337014690523L)) * 1000);
        AbstractC42681u7.A02(null, new C0208xc4977e8f(CoroutineExceptionHandler.Key, this, runnable, context, viewGroup), new C29052DmE(context, viewGroup, enumC56827SXp, this, runnable, str, (InterfaceC09350Kg) null), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 2);
    }

    public final void A02(C2QR c2qr, InterfaceC881948z interfaceC881948z, C35801gd c35801gd, List list, List list2) {
        C68583Bn c68583Bn;
        NoteWithUserInfo noteWithUserInfo;
        Note note;
        C24750yX.A0G(list, 0);
        C24750yX.A0G(list2, 1);
        C24750yX.A0G(interfaceC881948z, 3);
        C24750yX.A0G(c2qr, 4);
        long j = this.A00;
        if (j != 0) {
            if (c35801gd != null && (noteWithUserInfo = c35801gd.A02) != null && (note = noteWithUserInfo.A00) != null && note.A05 == j) {
                this.A00 = 0L;
                EnumC56827SXp enumC56827SXp = this.A01;
                this.A01 = null;
                interfaceC881948z.CWQ(enumC56827SXp, c35801gd);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C78453ki c78453ki = (C78453ki) it.next();
                Note noteA03 = c78453ki.A03();
                if (this.A00 == (noteA03 != null ? noteA03.A05 : 0L)) {
                    this.A00 = 0L;
                    EnumC56827SXp enumC56827SXp2 = this.A01;
                    this.A01 = null;
                    interfaceC881948z.C75(enumC56827SXp2, c78453ki);
                    return;
                }
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C56512ft c56512ft = (C56512ft) it2.next();
                Note note2 = c56512ft.A02;
                if (this.A00 == (note2 != null ? note2.A05 : 0L)) {
                    this.A00 = 0L;
                    EnumC56827SXp enumC56827SXp3 = this.A01;
                    this.A01 = null;
                    C2QR.A05(enumC56827SXp3, EnumC81683qh.NOTE_UPDATE_NOTIFICATION, c2qr, c56512ft);
                    return;
                }
            }
            this.A03 = false;
            c68583Bn = null;
        } else {
            if (!this.A03) {
                return;
            }
            c68583Bn = new C68583Bn();
            c68583Bn.A03 = list;
            c68583Bn.A04 = list2;
            c68583Bn.A02 = c35801gd;
            c68583Bn.A01 = interfaceC881948z;
            c68583Bn.A00 = c2qr;
        }
        this.A02 = c68583Bn;
    }
}
