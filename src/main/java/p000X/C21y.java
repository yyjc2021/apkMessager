package p000X;

import androidx.lifecycle.MutableLiveData;
import com.encryptedbackups.statemanager.model.UserNotAllowedException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.21y */
/* loaded from: classes2.dex */
public final class C21y {
    public boolean A00;
    public final MutableLiveData A01;
    public final MutableLiveData A02;
    public final MutableLiveData A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final Set A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0WC A0F;
    public final C0WC A0G;
    public final C0WC A0H;
    public final C273418w A0I;
    public final AtomicBoolean A0J;

    public C21y(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A0I = C273518x.A00(67682);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66213);
        this.A0B = C273318u.A00(67401);
        this.A09 = C273318u.A00(67914);
        this.A07 = C273518x.A00(67219);
        this.A05 = C273518x.A00(67915);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 131126);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68189);
        this.A02 = new MutableLiveData(EnumC463221z.A04);
        this.A03 = new MutableLiveData(AnonymousClass220.A04);
        this.A0H = new C0VW(AnonymousClass221.A04);
        this.A01 = new MutableLiveData(false);
        this.A0F = AbstractC07270Ab.A00(null);
        Integer num = C0RG.A00;
        this.A0E = AnonymousClass016.A00(num, new C2r6(this, 39));
        this.A0D = AnonymousClass016.A00(num, new C2r6(this, 38));
        this.A0G = AbstractC07270Ab.A00(AnonymousClass222.A00);
        Set setSingleton = Collections.singleton("NuxLoadingViewData");
        C24750yX.A0C(setSingleton);
        this.A0C = setSingleton;
        this.A0J = new AtomicBoolean(false);
        C21n c21nA01 = ((C462121l) this.A05.A00.get()).A01();
        if (c21nA01 != null) {
            A03(c21nA01, this, false);
        }
    }

    public static final C22G A00(C21y c21y) {
        return (C22G) c21y.A0I.A00.get();
    }

    private final void A01() {
        this.A0F.D60(C21n.A05);
        A00(this).A00(this.A02, EnumC463221z.A04);
        A00(this).A00(this.A03, AnonymousClass220.A04);
        this.A0H.D60(AnonymousClass221.A02);
        A00(this).A00(this.A01, C18N.A0g());
    }

    public static final void A02(CP8 cp8, C21y c21y) {
        if (cp8 instanceof C93844aN) {
            A03((C21n) ((C93844aN) cp8).A00, c21y, true);
        } else {
            c21y.A01();
        }
        c21y.A0G.D60(C28107DMd.A00);
        ((C22A) C273418w.A0D(c21y.A06)).A0A().A04(new C22391Akr(c21y, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C21n c21n, C21y c21y, boolean z) {
        C22K c22k;
        Integer num;
        int iIntValue;
        Integer num2;
        int iIntValue2;
        c21y.A00 = z;
        c21y.A0F.D60(c21n);
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c21y.A07.A00.get()).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 2342158735828002849L)) {
            C0M4 c0m4 = c21y.A06.A00;
            C22E c22e = ((C22A) c0m4.get()).A01;
            if (c22e.A04.A00()) {
                AnonymousClass224 anonymousClass224 = c22e.A00;
                if (anonymousClass224.A08 && (num2 = anonymousClass224.A04) != null && (iIntValue2 = num2.intValue()) != 0) {
                    C22F c22f = (C22F) C273418w.A0D(c21y.A09);
                    FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22f);
                    C28061Ce c28061Ce = C1DM.A6B;
                    if (!fbSharedPreferencesA03.BRj(AbstractC462821t.A00(c22f, c28061Ce))) {
                        C48c c48cA02 = C22F.A02(c22f);
                        c48cA02.CkB(AbstractC462821t.A00(c22f, c28061Ce), iIntValue2 * 1000);
                        c48cA02.commitImmediately();
                    }
                }
            }
            C22E c22e2 = ((C22A) c0m4.get()).A01;
            if (c22e2.A04.A00()) {
                AnonymousClass224 anonymousClass2242 = c22e2.A00;
                if (anonymousClass2242.A08 && (num = anonymousClass2242.A03) != null && (iIntValue = num.intValue()) != 0) {
                    C22F c22f2 = (C22F) C273418w.A0D(c21y.A09);
                    FbSharedPreferences fbSharedPreferencesA032 = C22F.A03(c22f2);
                    C28061Ce c28061Ce2 = C1DM.A5x;
                    if (!fbSharedPreferencesA032.BRj(AbstractC462821t.A00(c22f2, c28061Ce2))) {
                        C48c c48cA022 = C22F.A02(c22f2);
                        c48cA022.CkB(AbstractC462821t.A00(c22f2, c28061Ce2), iIntValue * 1000);
                        c48cA022.commitImmediately();
                    }
                }
            }
        }
        C22F c22f3 = (C22F) c21y.A09.A00.get();
        C22E c22e3 = ((C22A) c21y.A06.A00.get()).A01;
        Boolean bool = null;
        if (c22e3.A04.A00()) {
            AnonymousClass224 anonymousClass2243 = c22e3.A00;
            if (anonymousClass2243.A08) {
                bool = anonymousClass2243.A02;
            }
        }
        C22F.A03(c22f3).edit().putBoolean(AbstractC462821t.A01(C22F.A01(c22f3), C1DM.A6T), C24750yX.areEqual(bool, true)).commitImmediately();
        ((C462121l) c21y.A05.A00.get()).A04(c21n);
        int iOrdinal = c21n.ordinal();
        if (iOrdinal == 0) {
            A00(c21y).A00(c21y.A02, EnumC463221z.A03);
            A00(c21y).A00(c21y.A03, AnonymousClass220.A02);
            c21y.A0H.D60(AnonymousClass221.A03);
            A00(c21y).A00(c21y.A01, false);
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 1) {
                    A00(c21y).A00(c21y.A02, EnumC463221z.A02);
                    A00(c21y).A00(c21y.A03, AnonymousClass220.A03);
                    c21y.A0H.D60(AnonymousClass221.A03);
                    A00(c21y).A00(c21y.A01, false);
                    ((C22H) c21y.A0B.A00.get()).A00(c21y.A04, true);
                } else {
                    if (iOrdinal != 3) {
                        throw C18N.A16();
                    }
                    c21y.A01();
                }
                c22k = (C22K) c21y.A08.A00.get();
                if (((C22L) c22k.A02.A00.get()).A01() && iOrdinal == 1) {
                    C0M4 c0m42 = c22k.A04.A00;
                    CZS czs = (CZS) c0m42.get();
                    C273418w.A0A(czs.A01).putBoolean(AbstractC462821t.A01((C462721s) C273418w.A0D(czs.A04), C1DM.A6y), false).commitImmediately();
                    ((CZS) c0m42.get()).A02();
                    c22k.A03(C0RG.A07);
                }
                C22M c22m = (C22M) c21y.A0A.A00.get();
                if (c21n != C21n.A04) {
                    c22m.A03(false);
                    return;
                }
                return;
            }
            A00(c21y).A00(c21y.A02, EnumC463221z.A02);
            A00(c21y).A00(c21y.A03, AnonymousClass220.A02);
            c21y.A0H.D60(AnonymousClass221.A03);
            A00(c21y).A00(c21y.A01, true);
        }
        ((C22H) c21y.A0B.A00.get()).A00(c21y.A04, false);
        c22k = (C22K) c21y.A08.A00.get();
        if (((C22L) c22k.A02.A00.get()).A01()) {
            C0M4 c0m422 = c22k.A04.A00;
            CZS czs2 = (CZS) c0m422.get();
            C273418w.A0A(czs2.A01).putBoolean(AbstractC462821t.A01((C462721s) C273418w.A0D(czs2.A04), C1DM.A6y), false).commitImmediately();
            ((CZS) c0m422.get()).A02();
            c22k.A03(C0RG.A07);
        }
        C22M c22m2 = (C22M) c21y.A0A.A00.get();
        if (c21n != C21n.A04) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C21y c21y) {
        C22I c22iA00;
        C22C c22c;
        MailboxCallback c62522sM;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImpl;
        if (c21y.A0J.compareAndSet(false, true)) {
            C22A c22a = (C22A) c21y.A06.A00.get();
            if (c22a.A06) {
                C22E c22e = c22a.A01;
                c22iA00 = new C22I();
                if (c22e.A04.A00()) {
                    c22e.A06 = new C62622sW(new C61862rG(0, c22iA00, c22e), 0);
                    c22c = c22e.A05;
                    c62522sM = new C22366AkS(c22e, 12);
                    interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
                    mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    mailboxFutureImpl.D4A(c62522sM);
                    if (!interfaceExecutorC879147rARm.CtE(new C56234Ryi(c22c, mailboxFutureImpl, 10))) {
                        mailboxFutureImpl.A08();
                    }
                } else {
                    C22I.A01(c22iA00, new UserNotAllowedException());
                }
            } else {
                C22B c22b = c22a.A00;
                c22iA00 = C22I.A00();
                if (c22b.A03.A00()) {
                    c22b.A01 = new C100574ms("fetch_encrypted_backups_status_trigger", new L73(23, c22b, c22iA00));
                    c22c = c22b.A04;
                    c62522sM = new C62522sM(c22b, 1);
                    interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
                    mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    mailboxFutureImpl.D4A(c62522sM);
                    if (!interfaceExecutorC879147rARm.CtE(new C56234Ryi(c22c, mailboxFutureImpl, 10))) {
                    }
                } else {
                    C22B.A04(c22iA00);
                }
            }
            c22iA00.A04(new C48Y() { // from class: X.22S
                public C22S() {
                }

                @Override // p000X.C48Y
                public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                    C21y.A02((CP8) obj, this.A00);
                }
            });
        }
    }

    @NeverInline
    public final InterfaceC880948m A05(String str) {
        return AbstractC42681u7.A02(null, null, new C22550AnU(this, str, null, 29), AbstractC43031uk.A06(C0RG.A00), 3);
    }

    public final C0WF A06() {
        A04(this);
        return (C0WF) this.A0E.getValue();
    }
}
