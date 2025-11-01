package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.22M */
/* loaded from: classes2.dex */
public final class C22M {
    public static final List A09;
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;

    static {
        C22N[] c22nArrValues = C22N.values();
        ArrayList arrayList = new ArrayList();
        for (C22N c22n : c22nArrValues) {
            if (c22n != C22N.A08) {
                arrayList.add(c22n);
            }
        }
        A09 = arrayList;
    }

    public C22M(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A07 = C273518x.A00(65663);
        this.A04 = C273518x.A00(16436);
        this.A08 = C273318u.A00(67220);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 82313);
        this.A06 = C273518x.A00(66081);
        this.A01 = C273518x.A00(67915);
        this.A03 = C273318u.A00(82130);
        this.A02 = C273518x.A00(131160);
    }

    public static final C462721s A00(C22M c22m) {
        return (C462721s) c22m.A08.A00.get();
    }

    public static final FbSharedPreferences A01(C22M c22m) {
        return (FbSharedPreferences) c22m.A07.A00.get();
    }

    public final void A02(long j) {
        C48c c48cEdit = A01(this).edit();
        c48cEdit.CkB(AbstractC462821t.A01(A00(this), C1DM.A7g), j);
        c48cEdit.commitImmediately();
    }

    public final void A03(boolean z) {
        A01(this).edit().putBoolean(AbstractC462821t.A01(A00(this), C1DM.A7f), z).commitImmediately();
        C22O c22o = (C22O) AbstractC29061Hl.A06(this.A00, 98355);
        C22P c22p = new MailboxCallback() { // from class: X.22P
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22o.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c22p);
        if (interfaceExecutorC879147rARm.CtE(new C22R(c22o, mailboxFutureImpl, z))) {
            return;
        }
        mailboxFutureImpl.A08();
    }

    public final boolean A04() {
        long jAxM = A01(this).AxM(AbstractC462821t.A01(A00(this), C1DM.A7e), 0L);
        if (jAxM != 0) {
            return C273418w.A00(this.A02) > jAxM + (C18N.A0B(C273418w.A09(this.A06), 36605327659769429L) * 1000);
        }
        return false;
    }
}
