package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.Menu;
import android.view.MenuItem;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.avatar.avatardetail.plugins.contextmenu.contactrowmenuitem.AvatarDetailContactRowMenuItem;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Ul */
/* loaded from: classes4.dex */
public final class C134896Ul {
    public C0X0 A00;
    public EnumC28011By A01;
    public ThreadSummary A02;
    public InterfaceC164247lp A03;
    public C134876Uj A04;
    public HO2 A05;
    public final Context A06;
    public final InputMethodManager A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C134906Um A0K;
    public final C134936Up A0L;
    public final C1Ae A0M;
    public final C113355Tl A0N;
    public final C134916Un A0O;
    public final C134926Uo A0P;

    public C134896Ul(C1Ae c1Ae) {
        this.A0M = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A06 = context;
        C24750yX.A0G(context, 1);
        this.A07 = (InputMethodManager) C28231Dh.A01(context, 131209);
        this.A0K = (C134906Um) C273318u.A05(context, 49326);
        this.A0N = (C113355Tl) AbstractC272018e.A09(interfaceC76673fl, 100163);
        this.A0F = C273318u.A01(context, 100157);
        this.A0O = (C134916Un) AbstractC272018e.A09(interfaceC76673fl, 67946);
        this.A0P = (C134926Uo) C272118f.A01(68487);
        this.A0L = new C134936Up(this);
        this.A0G = C273318u.A03(interfaceC76673fl, 82249);
        this.A0A = C273318u.A03(interfaceC76673fl, 100127);
        this.A0E = C273318u.A03(interfaceC76673fl, 65696);
        this.A08 = C273518x.A00(67365);
        this.A0B = C273318u.A03(interfaceC76673fl, 67775);
        this.A09 = C273318u.A03(interfaceC76673fl, 83053);
        this.A0H = C27791Ba.A00(context, 100125);
        this.A0D = C273518x.A00(67605);
        this.A0C = C273518x.A00(68618);
        this.A0J = C273518x.A00(16398);
        this.A0I = C273518x.A00(67656);
    }

    /* JADX WARN: Removed duplicated region for block: B:394:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x00a7 A[PHI: r34
      0x00a7: PHI (r34v1 boolean) = (r34v0 boolean), (r34v3 boolean), (r34v3 boolean) binds: [B:494:0x020e, B:407:0x009d, B:409:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x00d1 A[PHI: r30 r31
      0x00d1: PHI (r30v0 boolean) = (r30v3 boolean), (r30v4 boolean) binds: [B:425:0x00cf, B:423:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r31v1 boolean) = (r31v4 boolean), (r31v5 boolean) binds: [B:425:0x00cf, B:423:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x00e9 A[PHI: r30 r31
      0x00e9: PHI (r30v2 boolean) = (r30v0 boolean), (r30v3 boolean) binds: [B:434:0x00e7, B:425:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r31v3 boolean) = (r31v1 boolean), (r31v4 boolean) binds: [B:434:0x00e7, B:425:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x01b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0218 A[Catch: all -> 0x05eb, TRY_LEAVE, TryCatch #2 {all -> 0x05eb, blocks: (B:496:0x0212, B:498:0x0218, B:532:0x02cc, B:742:0x05e7, B:743:0x05ea, B:499:0x0223, B:501:0x022b, B:503:0x022f, B:505:0x0247, B:508:0x0251, B:510:0x025b, B:513:0x0263, B:519:0x0273, B:521:0x027f, B:523:0x028c, B:529:0x02bb, B:526:0x02b5, B:738:0x05e3, B:740:0x05e5), top: B:750:0x0212, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0344 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:572:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x037f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:586:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0399 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:595:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x03c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:605:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x03f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:625:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x046b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:662:0x048c A[PHI: r2 r15
      0x048c: PHI (r2v6 boolean) = (r2v2 boolean), (r2v2 boolean), (r2v8 boolean), (r2v9 boolean) binds: [B:695:0x0522, B:697:0x0528, B:661:0x048b, B:674:0x04f3] A[DONT_GENERATE, DONT_INLINE]
      0x048c: PHI (r15v3 boolean) = (r15v2 boolean), (r15v2 boolean), (r15v1 boolean), (r15v1 boolean) binds: [B:695:0x0522, B:697:0x0528, B:661:0x048b, B:674:0x04f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x052a A[PHI: r2
      0x052a: PHI (r2v4 boolean) = (r2v2 boolean), (r2v6 boolean), (r2v6 boolean) binds: [B:697:0x0528, B:663:0x0492, B:665:0x0498] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:753:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Menu menu, FbUserSession fbUserSession, C134896Ul c134896Ul, User user) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        boolean z6;
        boolean zA1N;
        ThreadSummary threadSummary;
        boolean z7;
        ThreadSummary threadSummary2;
        EnumC28011By enumC28011By;
        boolean z8;
        ThreadSummary threadSummary3;
        boolean z9;
        boolean zA02;
        boolean z10;
        G5B g5b;
        C1YE c1ye;
        boolean z11;
        boolean zA00;
        boolean zA09;
        boolean zA04;
        boolean z12;
        ThreadSummary threadSummary4;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        C2MG c2mg;
        int i;
        GroupThreadData groupThreadDataAqk;
        User user2;
        MarketplaceThreadData marketplaceThreadData2;
        MarketplaceThreadUserData marketplaceThreadUserData2;
        ThreadKey threadKey;
        if (user.A0B()) {
            menu.clear();
            if (AbstractC93754aD.A1Y(c134896Ul.A0I)) {
                return;
            }
            C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
            if (C34781ei.A01().A00().intValue() == 1) {
                menu.add(0, R.id._name_removed__res_0x7f0b0fe0, 0, 2132020753);
            }
            if (c34781ei.A15(fbUserSession)) {
                menu.add(0, R.id._name_removed__res_0x7f0b0c67, 0, 2132024630);
                return;
            }
            return;
        }
        ThreadSummary threadSummary5 = c134896Ul.A02;
        UserKey userKey = user.A0n;
        InterfaceC76673fl interfaceC76673fl = c134896Ul.A0M.A00.A00;
        boolean zAreEqual = C24750yX.areEqual(userKey, AbstractC272018e.A09(interfaceC76673fl, 66272));
        boolean zA002 = C5S5.A00(user);
        C0M4 c0m4 = c134896Ul.A0B.A00;
        if (!((C182648ig) c0m4.get()).A02(c134896Ul.A02, user)) {
            z = zA002;
        }
        ThreadSummary threadSummary6 = c134896Ul.A02;
        try {
            if (threadSummary6 == null || (threadKey = threadSummary6.A0i) == null || !(threadKey.A1L() || threadKey.A11() || threadKey.A18())) {
                z2 = false;
                if (threadSummary6 == null) {
                    z3 = false;
                }
                boolean zA0D = user.A0D();
                if (threadSummary5 == null && AbstractC118605iD.A01(threadSummary5)) {
                    z4 = true;
                    z5 = true;
                    if (C24750yX.areEqual(user.A17, (threadSummary6 == null || (marketplaceThreadData2 = threadSummary6.A0l) == null || (marketplaceThreadUserData2 = marketplaceThreadData2.A00) == null) ? null : marketplaceThreadUserData2.A08)) {
                        String str = user.A17;
                        ThreadSummary threadSummary7 = c134896Ul.A02;
                        z6 = C24750yX.areEqual(str, (threadSummary7 == null || (marketplaceThreadData = threadSummary7.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A01) == null) ? null : marketplaceThreadUserData.A08);
                    }
                    zA1N = AnonymousClass001.A1N(user.A2H ? 1 : 0);
                    C113355Tl c113355Tl = c134896Ul.A0N;
                    C2MG c2mgA02 = c113355Tl.A02(c134896Ul.A02, (UserKey) AbstractC272018e.A05(66272));
                    C2MG c2mgA022 = c113355Tl.A02(c134896Ul.A02, userKey);
                    threadSummary = c134896Ul.A02;
                    boolean zA0a = ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null);
                    if (threadSummary != null) {
                        z7 = threadSummary.A2b;
                    }
                    if (zA1N) {
                        menu.findItem(R.id._name_removed__res_0x7f0b0fe3).setTitle(2132026252);
                    }
                    threadSummary2 = c134896Ul.A02;
                    if (threadSummary2 == null || (enumC28011By = threadSummary2.A0c) == null) {
                        enumC28011By = c134896Ul.A01;
                    }
                    if (enumC28011By != null) {
                        z8 = enumC28011By == EnumC28011By.A0F;
                    }
                    C0M4 c0m42 = c134896Ul.A0A.A00;
                    Fh6 fh6 = (Fh6) c0m42.get();
                    threadSummary3 = c134896Ul.A02;
                    if (threadSummary3 == null || !C2TH.A04(threadSummary3)) {
                        z9 = false;
                    } else {
                        z9 = true;
                        if (!fh6.A01(fbUserSession, user)) {
                        }
                    }
                    Fh6 fh62 = (Fh6) c0m42.get();
                    ThreadSummary threadSummary8 = c134896Ul.A02;
                    Context context = c134896Ul.A06;
                    zA02 = fh62.A02(threadSummary8, user);
                    boolean zA1U = AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98344));
                    if (!C2TH.A04(c134896Ul.A02)) {
                        zA02 = ((Fh6) c0m42.get()).A01(fbUserSession, user);
                    } else if (!zA1U) {
                        zA02 = z9;
                    }
                    if (C2TH.A04(c134896Ul.A02)) {
                        z10 = user.A1h;
                    }
                    C33683Ftl c33683Ftl = (C33683Ftl) C1Y5.A00("com_facebook_messaging_threadsettings_threadactionhelpers_plugins_interfaces_contactrowmenuitem_MessengerContactRowMenuItemInterfaceSpec", "All", new Object[]{fbUserSession, context, c134896Ul.A02, user});
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (!AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 66155)) || zAreEqual || !((C34331dm) C273418w.A0D(c134896Ul.A08)).A03(fbUserSession, 58) || z3 || zA0D || z || zA0a || z4 || c134896Ul.A02 == null || A03(c134896Ul) || !z10) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0fd4);
                    }
                    g5b = c33683Ftl.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    c1ye = g5b.A05;
                    c1ye.A05("messaging.threadsettings.threadactionhelpers.contactrowmenuitem.MessengerContactRowMenuItemInterfaceSpec", "shouldKeep");
                    if (G5B.A00(g5b)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.avatar.avatardetail.contextmenu.contactrowmenuitem.AvatarDetailContactRowMenuItem", "shouldKeep");
                        try {
                            try {
                                AvatarDetailContactRowMenuItem avatarDetailContactRowMenuItem = g5b.A03;
                                ThreadSummary threadSummary9 = avatarDetailContactRowMenuItem.A02;
                                z11 = false;
                                if (threadSummary9 != null && (user2 = avatarDetailContactRowMenuItem.A03) != null) {
                                    C182648ig c182648ig = (C182648ig) AbstractC272018e.A05(67775);
                                    ThreadKey threadKey2 = threadSummary9.A0i;
                                    C24750yX.A0C(threadKey2);
                                    EnumC28011By enumC28011By2 = threadSummary9.A0c;
                                    if (enumC28011By2 != null) {
                                        boolean z17 = enumC28011By2.A03();
                                        boolean zA0D2 = user2.A0D();
                                        if (!c182648ig.A02(threadSummary9, user2)) {
                                            boolean z18 = C5S5.A00(user2);
                                            boolean zA0a2 = ThreadKey.A0a(threadKey2);
                                            if (!z17 && !zA0D2 && !z18 && !zA0a2) {
                                                if (!((C4IH) C272118f.A01(67605)).A03(C5T5.A02(threadSummary9))) {
                                                    Context context2 = avatarDetailContactRowMenuItem.A00;
                                                    C2M9 c2m9 = threadKey2.A06;
                                                    C24750yX.A0B(c2m9);
                                                    if (threadSummary9.A13 != null) {
                                                        C24750yX.A0C(user2.A0r);
                                                        C24750yX.A0G(context2, 0);
                                                        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context2);
                                                        AbstractC272018e.A05(82836);
                                                        boolean zA003 = C5TS.A00(fbUserSessionA08);
                                                        boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSessionA08, 0), 36321039479227459L);
                                                        if (((c2m9 == C2M9.A0M && zA003) || (c2m9 == C2M9.A02 && zA1X)) && C18N.A1X(C1CO.A08(), 36321039479030848L)) {
                                                            z11 = true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } else {
                        c1ye.A00();
                        z11 = false;
                    }
                    if (!z11) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0fd5);
                    }
                    if (!AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 66156)) || zAreEqual || !((C34331dm) C273418w.A0D(c134896Ul.A08)).A03(fbUserSession, 58) || z3 || zA0D || zA1U || z || zA0a || z4 || c134896Ul.A02 == null || A03(c134896Ul) || !z10) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0fe1);
                    }
                    if (menu.findItem(R.id._name_removed__res_0x7f0b0fe2) != null && C2TH.A08(c134896Ul.A02)) {
                        menu.findItem(R.id._name_removed__res_0x7f0b0fe2).setTitle(2132020759);
                    }
                    ThreadSummary threadSummary10 = c134896Ul.A02;
                    Capabilities capabilities = threadSummary10 != null ? threadSummary10.A13 : null;
                    if (C8VP.A00.A00() && capabilities != null && capabilities.A00(8)) {
                        zA00 = A1M.A00.A00(fbUserSession, c134896Ul.A02, user, capabilities);
                    } else if (!user.A2E || user.A05 || AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 69407)) || user.A0E() || z7 || ((C182648ig) c0m4.get()).A00(c134896Ul.A02, user) || !((C34331dm) C273418w.A0D(c134896Ul.A08)).A03(fbUserSession, 48)) {
                        zA00 = false;
                    } else {
                        zA00 = true;
                        if (!user.A0r.A00(5)) {
                        }
                    }
                    if (zAreEqual || !zA00) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0fe2);
                    }
                    if (!zA1N) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0fe3);
                    }
                    if (menu.findItem(R.id._name_removed__res_0x7f0b0fe0) != null && C2TH.A08(c134896Ul.A02)) {
                        menu.findItem(R.id._name_removed__res_0x7f0b0fe0).setTitle(2132020753);
                    }
                    if (zAreEqual || !z2 || z7 || zA0a || zA002 || z || !user.A1m) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0fe0);
                        if (zAreEqual) {
                            if (!z6) {
                                menu.removeItem(R.id._name_removed__res_0x7f0b12f2);
                                if (!zAreEqual) {
                                }
                            } else if (!z5) {
                                menu.removeItem(R.id._name_removed__res_0x7f0b12ee);
                            }
                        }
                    }
                    zA09 = c113355Tl.A09(c134896Ul.A02);
                    if (zA09 || ((!zA0a && !z8) || zA02)) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0d33);
                    }
                    if (!zA02) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0263);
                    }
                    if (C2TH.A08(c134896Ul.A02) && menu.findItem(R.id._name_removed__res_0x7f0b01f2) != null) {
                        menu.findItem(R.id._name_removed__res_0x7f0b01f2).setTitle(2132025698);
                    }
                    if (!z9 || !zA09) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b01f2);
                    }
                    zA04 = c113355Tl.A04(c134896Ul.A02);
                    if (zA04) {
                        z12 = c113355Tl.A05(c134896Ul.A02) ? false : true;
                    }
                    threadSummary4 = c134896Ul.A02;
                    C24750yX.A0C(userKey);
                    if (threadSummary4 != null) {
                        z13 = C2P5.A05(threadSummary4.A0i, threadSummary4).contains(userKey.f3830id);
                    }
                    if (!z2 || zAreEqual || !z13 || ((zA04 && (!zA09 || c2mgA022 == C2MG.A02)) || zA0a || c134896Ul.A02 == null)) {
                        z14 = false;
                    } else {
                        z14 = true;
                        if (A03(c134896Ul)) {
                        }
                    }
                    boolean zA08 = C2TH.A08(c134896Ul.A02);
                    boolean zA092 = c113355Tl.A09(c134896Ul.A02);
                    if (z14) {
                        if (c134896Ul.A02 != null) {
                            MenuItem menuItemFindItem = menu.findItem(R.id._name_removed__res_0x7f0b0fdf);
                            if (C2TH.A08(c134896Ul.A02)) {
                                i = 2132020754;
                            } else {
                                ThreadSummary threadSummary11 = c134896Ul.A02;
                                if (threadSummary11 == null || (groupThreadDataAqk = threadSummary11.Aqk()) == null) {
                                    i = 2132020756;
                                } else {
                                    i = 2132020755;
                                    if (groupThreadDataAqk.A00().ordinal() != 1) {
                                    }
                                }
                            }
                            menuItemFindItem.setTitle(i);
                        }
                        if (c134896Ul.A02 == null || ((C4IH) C273418w.A0D(c134896Ul.A0D)).A03(C5T5.A02(c134896Ul.A02))) {
                        }
                    } else {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0fdf);
                    }
                    if (!zAreEqual || c134896Ul.A02 == null || A03(c134896Ul)) {
                        menu.removeItem(R.id._name_removed__res_0x7f0b0c6b);
                    } else if (zA08 && zA092) {
                        C273418w.A0G(c134896Ul.A0C);
                        if (!(!C18P.A1O())) {
                        }
                    }
                    if (!z2 || !zA04 || !z13 || zA0a) {
                        z15 = false;
                    } else {
                        if (zAreEqual) {
                            z16 = (c2mgA02 == C2MG.A05 || c2mgA02 == C2MG.A03) && !(c113355Tl.A07(c134896Ul.A02) && threadSummary5 != null && c113355Tl.A08(threadSummary5));
                            menu.removeItem(R.id._name_removed__res_0x7f0b0565);
                            if (!z12 || A03(c134896Ul)) {
                                menu.removeItem(R.id._name_removed__res_0x7f0b0566);
                            }
                            if (!z16 || A03(c134896Ul)) {
                                menu.removeItem(R.id._name_removed__res_0x7f0b056b);
                            }
                            menu.removeItem(R.id._name_removed__res_0x7f0b12f3);
                            if (user.A1i) {
                                menu.removeItem(R.id._name_removed__res_0x7f0b0fd4);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0fe1);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0fd5);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0fe2);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0fe3);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0fdf);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0565);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0566);
                                menu.removeItem(R.id._name_removed__res_0x7f0b056b);
                                menu.removeItem(R.id._name_removed__res_0x7f0b0263);
                                menu.removeItem(R.id._name_removed__res_0x7f0b01f2);
                                return;
                            }
                            return;
                        }
                        boolean zA0B = c113355Tl.A0B(c134896Ul.A02, userKey);
                        if (!zA09 || zA0B || user.A0E()) {
                            z15 = false;
                            c2mg = C2MG.A05;
                            if (c2mgA02 != c2mg || c2mgA02 == C2MG.A02) {
                                z16 = true;
                                if (c2mgA022 != c2mg) {
                                }
                                z12 = false;
                                if (z15 || A03(c134896Ul)) {
                                    menu.removeItem(R.id._name_removed__res_0x7f0b0565);
                                    if (!z12) {
                                        menu.removeItem(R.id._name_removed__res_0x7f0b0566);
                                    }
                                }
                            }
                        } else {
                            WorkUserForeignEntityInfo workUserForeignEntityInfo = user.A0p;
                            z15 = true;
                            if ((workUserForeignEntityInfo != null ? workUserForeignEntityInfo.A00 : null) == EnumC28091Ch.LIMITED) {
                            }
                            c2mg = C2MG.A05;
                            if (c2mgA02 != c2mg) {
                                z16 = true;
                                if (c2mgA022 != c2mg) {
                                }
                                z12 = false;
                                if (z15) {
                                    menu.removeItem(R.id._name_removed__res_0x7f0b0565);
                                    if (!z12) {
                                    }
                                }
                            }
                        }
                        if (!z16) {
                            menu.removeItem(R.id._name_removed__res_0x7f0b056b);
                        }
                        menu.removeItem(R.id._name_removed__res_0x7f0b12f3);
                        if (user.A1i) {
                        }
                    }
                    z16 = false;
                    z12 = false;
                    if (z15) {
                    }
                    if (!z16) {
                    }
                    menu.removeItem(R.id._name_removed__res_0x7f0b12f3);
                    if (user.A1i) {
                    }
                } else {
                    z4 = false;
                }
                z5 = false;
                if (!z4) {
                }
                zA1N = AnonymousClass001.A1N(user.A2H ? 1 : 0);
                C113355Tl c113355Tl2 = c134896Ul.A0N;
                C2MG c2mgA023 = c113355Tl2.A02(c134896Ul.A02, (UserKey) AbstractC272018e.A05(66272));
                C2MG c2mgA0222 = c113355Tl2.A02(c134896Ul.A02, userKey);
                threadSummary = c134896Ul.A02;
                boolean zA0a3 = ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null);
                if (threadSummary != null) {
                }
                if (zA1N) {
                }
                threadSummary2 = c134896Ul.A02;
                if (threadSummary2 == null) {
                    enumC28011By = c134896Ul.A01;
                }
                if (enumC28011By != null) {
                }
                C0M4 c0m422 = c134896Ul.A0A.A00;
                Fh6 fh63 = (Fh6) c0m422.get();
                threadSummary3 = c134896Ul.A02;
                if (threadSummary3 == null) {
                    z9 = false;
                }
                Fh6 fh622 = (Fh6) c0m422.get();
                ThreadSummary threadSummary82 = c134896Ul.A02;
                Context context3 = c134896Ul.A06;
                zA02 = fh622.A02(threadSummary82, user);
                boolean zA1U2 = AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98344));
                if (!C2TH.A04(c134896Ul.A02)) {
                }
                if (C2TH.A04(c134896Ul.A02)) {
                }
                C33683Ftl c33683Ftl2 = (C33683Ftl) C1Y5.A00("com_facebook_messaging_threadsettings_threadactionhelpers_plugins_interfaces_contactrowmenuitem_MessengerContactRowMenuItemInterfaceSpec", "All", new Object[]{fbUserSession, context3, c134896Ul.A02, user});
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (!AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 66155))) {
                    menu.removeItem(R.id._name_removed__res_0x7f0b0fd4);
                }
                g5b = c33683Ftl2.A00;
                AtomicInteger atomicIntegerA152 = C18N.A15();
                c1ye = g5b.A05;
                c1ye.A05("messaging.threadsettings.threadactionhelpers.contactrowmenuitem.MessengerContactRowMenuItemInterfaceSpec", "shouldKeep");
                if (G5B.A00(g5b)) {
                }
                if (!z11) {
                }
                if (!AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 66156))) {
                    menu.removeItem(R.id._name_removed__res_0x7f0b0fe1);
                }
                if (menu.findItem(R.id._name_removed__res_0x7f0b0fe2) != null) {
                    menu.findItem(R.id._name_removed__res_0x7f0b0fe2).setTitle(2132020759);
                }
                ThreadSummary threadSummary102 = c134896Ul.A02;
                if (threadSummary102 != null) {
                }
                if (C8VP.A00.A00()) {
                    if (user.A2E) {
                        zA00 = false;
                    }
                }
                if (zAreEqual) {
                    menu.removeItem(R.id._name_removed__res_0x7f0b0fe2);
                }
                if (!zA1N) {
                }
                if (menu.findItem(R.id._name_removed__res_0x7f0b0fe0) != null) {
                    menu.findItem(R.id._name_removed__res_0x7f0b0fe0).setTitle(2132020753);
                }
                if (zAreEqual) {
                    menu.removeItem(R.id._name_removed__res_0x7f0b0fe0);
                    if (zAreEqual) {
                    }
                }
                zA09 = c113355Tl2.A09(c134896Ul.A02);
                if (zA09) {
                    menu.removeItem(R.id._name_removed__res_0x7f0b0d33);
                }
                if (!zA02) {
                }
                if (C2TH.A08(c134896Ul.A02)) {
                    menu.findItem(R.id._name_removed__res_0x7f0b01f2).setTitle(2132025698);
                }
                if (!z9) {
                    menu.removeItem(R.id._name_removed__res_0x7f0b01f2);
                }
                zA04 = c113355Tl2.A04(c134896Ul.A02);
                if (zA04) {
                }
                threadSummary4 = c134896Ul.A02;
                C24750yX.A0C(userKey);
                if (threadSummary4 != null) {
                }
                if (z2) {
                    z14 = false;
                }
                boolean zA082 = C2TH.A08(c134896Ul.A02);
                boolean zA0922 = c113355Tl2.A09(c134896Ul.A02);
                if (z14) {
                }
                if (zAreEqual) {
                    menu.removeItem(R.id._name_removed__res_0x7f0b0c6b);
                }
                if (!z2) {
                    z15 = false;
                    z16 = false;
                    z12 = false;
                    if (z15) {
                    }
                }
                if (!z16) {
                }
                menu.removeItem(R.id._name_removed__res_0x7f0b12f3);
                if (user.A1i) {
                }
            } else {
                z2 = true;
            }
            if (G5B.A00(g5b)) {
            }
            if (!z11) {
            }
            if (!AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 66156))) {
            }
            if (menu.findItem(R.id._name_removed__res_0x7f0b0fe2) != null) {
            }
            ThreadSummary threadSummary1022 = c134896Ul.A02;
            if (threadSummary1022 != null) {
            }
            if (C8VP.A00.A00()) {
            }
            if (zAreEqual) {
            }
            if (!zA1N) {
            }
            if (menu.findItem(R.id._name_removed__res_0x7f0b0fe0) != null) {
            }
            if (zAreEqual) {
            }
            zA09 = c113355Tl2.A09(c134896Ul.A02);
            if (zA09) {
            }
            if (!zA02) {
            }
            if (C2TH.A08(c134896Ul.A02)) {
            }
            if (!z9) {
            }
            zA04 = c113355Tl2.A04(c134896Ul.A02);
            if (zA04) {
            }
            threadSummary4 = c134896Ul.A02;
            C24750yX.A0C(userKey);
            if (threadSummary4 != null) {
            }
            if (z2) {
            }
            boolean zA0822 = C2TH.A08(c134896Ul.A02);
            boolean zA09222 = c113355Tl2.A09(c134896Ul.A02);
            if (z14) {
            }
            if (zAreEqual) {
            }
            if (!z2) {
            }
            if (!z16) {
            }
            menu.removeItem(R.id._name_removed__res_0x7f0b12f3);
            if (user.A1i) {
            }
        } finally {
            c1ye.A00();
        }
        EnumC28011By enumC28011By3 = threadSummary6.A0c;
        if (enumC28011By3 != null) {
            z3 = true;
            if (!enumC28011By3.A03()) {
            }
        }
        boolean zA0D3 = user.A0D();
        if (threadSummary5 == null) {
            z4 = false;
            z5 = false;
            if (!z4) {
            }
        }
        zA1N = AnonymousClass001.A1N(user.A2H ? 1 : 0);
        C113355Tl c113355Tl22 = c134896Ul.A0N;
        C2MG c2mgA0232 = c113355Tl22.A02(c134896Ul.A02, (UserKey) AbstractC272018e.A05(66272));
        C2MG c2mgA02222 = c113355Tl22.A02(c134896Ul.A02, userKey);
        threadSummary = c134896Ul.A02;
        boolean zA0a32 = ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null);
        if (threadSummary != null) {
        }
        if (zA1N) {
        }
        threadSummary2 = c134896Ul.A02;
        if (threadSummary2 == null) {
        }
        if (enumC28011By != null) {
        }
        C0M4 c0m4222 = c134896Ul.A0A.A00;
        Fh6 fh632 = (Fh6) c0m4222.get();
        threadSummary3 = c134896Ul.A02;
        if (threadSummary3 == null) {
        }
        Fh6 fh6222 = (Fh6) c0m4222.get();
        ThreadSummary threadSummary822 = c134896Ul.A02;
        Context context32 = c134896Ul.A06;
        zA02 = fh6222.A02(threadSummary822, user);
        boolean zA1U22 = AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98344));
        if (!C2TH.A04(c134896Ul.A02)) {
        }
        if (C2TH.A04(c134896Ul.A02)) {
        }
        C33683Ftl c33683Ftl22 = (C33683Ftl) C1Y5.A00("com_facebook_messaging_threadsettings_threadactionhelpers_plugins_interfaces_contactrowmenuitem_MessengerContactRowMenuItemInterfaceSpec", "All", new Object[]{fbUserSession, context32, c134896Ul.A02, user});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 66155))) {
        }
        g5b = c33683Ftl22.A00;
        AtomicInteger atomicIntegerA1522 = C18N.A15();
        c1ye = g5b.A05;
        c1ye.A05("messaging.threadsettings.threadactionhelpers.contactrowmenuitem.MessengerContactRowMenuItemInterfaceSpec", "shouldKeep");
    }

    private final void A01(FbUserSession fbUserSession, User user, Integer num) {
        ThreadKey threadKey;
        if (C2TH.A08(this.A02)) {
            C272118f.A01(100340);
            ThreadSummary threadSummary = this.A02;
            long jA0w = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? 0L : threadKey.A0w();
            if (num.intValue() != 0) {
                C30185ECc.A0A(fbUserSession, Long.valueOf(jA0w), null, C24750yX.A07(Long.valueOf(AbstractC93734aB.A09(user.A17))), null, 71, 2, 35, 13, 1);
            } else {
                C30185ECc.A07(fbUserSession, Long.valueOf(jA0w), 13, AbstractC93734aB.A09(user.A17), this.A0N.A09(threadSummary));
            }
        }
    }

    public static final boolean A02(MenuItem menuItem, FbUserSession fbUserSession, C134896Ul c134896Ul, User user) throws Resources.NotFoundException {
        InterfaceC164247lp interfaceC164247lp;
        ThreadKey threadKey;
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        String str;
        MarketplaceThreadData marketplaceThreadData2;
        MarketplaceThreadUserData marketplaceThreadUserData2;
        String str2;
        InterfaceC76673fl interfaceC76673fl;
        C9UY c9uy;
        Context context = c134896Ul.A06;
        C33683Ftl c33683Ftl = (C33683Ftl) C1Y5.A00("com_facebook_messaging_threadsettings_threadactionhelpers_plugins_interfaces_contactrowmenuitem_MessengerContactRowMenuItemInterfaceSpec", "All", new Object[]{fbUserSession, context, c134896Ul.A02, user});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ThreadSummary threadSummary = c134896Ul.A02;
        C0X0 c0x0 = c134896Ul.A00;
        int itemId = menuItem.getItemId();
        if (itemId == R.id._name_removed__res_0x7f0b0fe0) {
            C273418w.A0J(c134896Ul.A0J, new C190818yd(6, user, c134896Ul, fbUserSession), ((Fh9) C273418w.A0D(c134896Ul.A0H)).A00(context, fbUserSession, c134896Ul.A02, user));
        } else {
            if (itemId != R.id._name_removed__res_0x7f0b0fdf) {
                if (itemId == R.id._name_removed__res_0x7f0b0fe2) {
                    InterfaceC164247lp interfaceC164247lp2 = c134896Ul.A03;
                    if (interfaceC164247lp2 != null) {
                        interfaceC164247lp2.CIP(user);
                    }
                    c134896Ul.A0P.A01("profile_icon_tap_popup_menu");
                    return true;
                }
                if (itemId == R.id._name_removed__res_0x7f0b0fe3) {
                    ((C34367GKd) C273418w.A0D(c134896Ul.A0G)).A01(context, fbUserSession, user, C0RG.A01);
                    return true;
                }
                if (itemId == R.id._name_removed__res_0x7f0b0fd4) {
                    long jA09 = AbstractC93734aB.A09(user.A17);
                    interfaceC76673fl = c134896Ul.A0M.A00.A00;
                    c9uy = new C9UY(ThreadKey.A0N(jA09, AbstractC93734aB.A09(((UserKey) AbstractC272018e.A09(interfaceC76673fl, 66272)).f3830id)), null, C18P.A0i(), "thread_group_settings", null, ECE.A00(211), null, jA09, false, true, false, false);
                } else {
                    if (itemId == R.id._name_removed__res_0x7f0b0fd5) {
                        G5B g5b = c33683Ftl.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = g5b.A05;
                        c1ye.A05("messaging.threadsettings.threadactionhelpers.contactrowmenuitem.MessengerContactRowMenuItemInterfaceSpec", "onClick");
                        try {
                            if (G5B.A00(g5b)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.avatar.avatardetail.contextmenu.contactrowmenuitem.AvatarDetailContactRowMenuItem", "onClick");
                                try {
                                    try {
                                        AvatarDetailContactRowMenuItem avatarDetailContactRowMenuItem = g5b.A03;
                                        Context context2 = avatarDetailContactRowMenuItem.A00;
                                        ThreadSummary threadSummary2 = avatarDetailContactRowMenuItem.A02;
                                        if (threadSummary2 != null) {
                                            ThreadKey threadKey2 = threadSummary2.A0i;
                                            User user2 = avatarDetailContactRowMenuItem.A03;
                                            if (user2 != null) {
                                                AbstractC26282Car.A00(context2, threadKey2, user2.A0n, C0RG.A0C);
                                            }
                                        }
                                        C18P.A18(c1ye);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            }
                            return true;
                        } finally {
                            c1ye.A00();
                        }
                    }
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    if (itemId != R.id._name_removed__res_0x7f0b0fe1) {
                        if (itemId == R.id._name_removed__res_0x7f0b0565 || itemId == R.id._name_removed__res_0x7f0b0566) {
                            C34678GdW c34678GdW = (C34678GdW) C273418w.A0D(c134896Ul.A0F);
                            UserKey userKey = user.A0n;
                            C24750yX.A0C(userKey);
                            String str3 = user.A0a.displayName;
                            ThreadSummary threadSummary3 = c134896Ul.A02;
                            if (threadSummary3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C0X0 c0x02 = c134896Ul.A00;
                            if (c0x02 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c34678GdW.A04(c0x02, fbUserSession, null, threadSummary3, userKey, str3);
                            return true;
                        }
                        if (itemId == R.id._name_removed__res_0x7f0b056b) {
                            C34678GdW c34678GdW2 = (C34678GdW) C273418w.A0D(c134896Ul.A0F);
                            UserKey userKey2 = user.A0n;
                            C24750yX.A0C(userKey2);
                            String str4 = user.A0a.displayName;
                            ThreadSummary threadSummary4 = c134896Ul.A02;
                            if (threadSummary4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C0X0 c0x03 = c134896Ul.A00;
                            if (c0x03 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c34678GdW2.A05(c0x03, null, threadSummary4, userKey2, str4);
                        } else if (itemId == R.id._name_removed__res_0x7f0b0c6b) {
                            if (c134896Ul.A02 != null) {
                                C34678GdW c34678GdW3 = (C34678GdW) C273418w.A0D(c134896Ul.A0F);
                                C0X0 c0x04 = c134896Ul.A00;
                                if (c0x04 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ThreadSummary threadSummary5 = c134896Ul.A02;
                                if (threadSummary5 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c34678GdW3.A02(c0x04, fbUserSession, null, threadSummary5, c134896Ul.A05);
                                return false;
                            }
                        } else {
                            if (itemId == R.id._name_removed__res_0x7f0b12f2) {
                                ThreadSummary threadSummary6 = c134896Ul.A02;
                                if (threadSummary6 == null || (marketplaceThreadData2 = threadSummary6.A0l) == null || (marketplaceThreadUserData2 = marketplaceThreadData2.A01) == null || (str2 = marketplaceThreadUserData2.A08) == null || threadSummary == null || c0x0 == null || !C18N.A1X(interfaceC90164IoA08, 36311457406979295L)) {
                                    C134916Un c134916Un = c134896Ul.A0O;
                                    String str5 = user.A17;
                                    C24750yX.A0C(str5);
                                    c134916Un.A02(context, fbUserSession, str5);
                                    return false;
                                }
                                HRJ hrj = (HRJ) C273418w.A0D(c134896Ul.A0E);
                                ThreadKey threadKey3 = threadSummary.A0i;
                                C24750yX.A0C(threadKey3);
                                hrj.D9w(c0x0, fbUserSession, threadKey3, threadSummary, str2);
                                return false;
                            }
                            if (itemId == R.id._name_removed__res_0x7f0b12ee) {
                                ThreadSummary threadSummary7 = c134896Ul.A02;
                                if (threadSummary7 == null || (marketplaceThreadData = threadSummary7.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A00) == null || (str = marketplaceThreadUserData.A08) == null || threadSummary == null || c0x0 == null || !C18N.A1X(interfaceC90164IoA08, 36311457406979295L)) {
                                    C134916Un c134916Un2 = c134896Ul.A0O;
                                    String str6 = user.A17;
                                    C24750yX.A0C(str6);
                                    c134916Un2.A01(context, fbUserSession, str6);
                                    return false;
                                }
                                HRJ hrj2 = (HRJ) C273418w.A0D(c134896Ul.A0E);
                                ThreadKey threadKey4 = threadSummary.A0i;
                                C24750yX.A0C(threadKey4);
                                hrj2.D9u(c0x0, fbUserSession, threadKey4, threadSummary, str);
                                return false;
                            }
                            if (itemId == R.id._name_removed__res_0x7f0b0263) {
                                InterfaceC164247lp interfaceC164247lp3 = c134896Ul.A03;
                                if (interfaceC164247lp3 != null) {
                                    interfaceC164247lp3.Bs1(user);
                                    return false;
                                }
                            } else if (itemId == R.id._name_removed__res_0x7f0b12f3) {
                                if (threadSummary != null && c0x0 != null) {
                                    HRJ hrj3 = (HRJ) C273418w.A0D(c134896Ul.A0E);
                                    String str7 = user.A17;
                                    C24750yX.A0C(str7);
                                    C135276Vx c135276Vx = (C135276Vx) hrj3;
                                    UserKey userKeyA0a = C18N.A0a(str7);
                                    ThreadKey threadKey5 = threadSummary.A0i;
                                    String strA0T = ThreadKey.A0T(threadKey5);
                                    C24750yX.A0C(strA0T);
                                    GD9 gd9 = new GD9();
                                    gd9.A00(C135276Vx.A02(c135276Vx));
                                    EnumC113315Th enumC113315Th = EnumC113315Th.A0M;
                                    gd9.A08 = enumC113315Th;
                                    EnumC113335Tj enumC113335Tj = EnumC113335Tj.A0L;
                                    gd9.A00 = enumC113335Tj;
                                    gd9.A0B = strA0T;
                                    gd9.A07 = userKeyA0a;
                                    gd9.A05 = threadSummary;
                                    gd9.A04 = threadKey5;
                                    FRXParams fRXParams = new FRXParams(gd9);
                                    c135276Vx.A05.A06(fbUserSession, enumC113335Tj, threadKey5, enumC113315Th, str7);
                                    c135276Vx.A06.A03(c0x0, fbUserSession, fRXParams);
                                    return false;
                                }
                            } else if (itemId == R.id._name_removed__res_0x7f0b0d33) {
                                if (threadSummary != null) {
                                    D8z d8z = (D8z) C273418w.A0D(c134896Ul.A09);
                                    String str8 = user.A17;
                                    C24750yX.A0C(str8);
                                    String strValueOf = String.valueOf(threadSummary.A06);
                                    C24750yX.A0G(context, 3);
                                    if (Long.parseLong(strValueOf) > 0) {
                                        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(D8z.A02, AbstractC50862Ofx.A00(24), strValueOf, str8);
                                        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/%s?groupid=%s", str8, strValueOf);
                                        C24750yX.A0F(strLocaleSafe);
                                        C24750yX.A0F(strLocaleSafe2);
                                        D8z.A00(context, fbUserSession, d8z, strLocaleSafe, strLocaleSafe2);
                                        return false;
                                    }
                                }
                            } else {
                                if (itemId == R.id._name_removed__res_0x7f0b01f2) {
                                    ThreadSummary threadSummary8 = c134896Ul.A02;
                                    C0X0 c0x05 = c134896Ul.A00;
                                    if (threadSummary8 != null && (threadKey = threadSummary8.A0i) != null && c0x05 != null) {
                                        CHG chg = MigBottomSheetDialogFragment.A00;
                                        AbstractC33246FmM.A00(user, threadKey.A04).A0x(c0x05, ECE.A00(258));
                                    }
                                    c134896Ul.A01(fbUserSession, user, C0RG.A01);
                                    return false;
                                }
                                if (itemId == R.id._name_removed__res_0x7f0b0c67 && (interfaceC164247lp = c134896Ul.A03) != null) {
                                    interfaceC164247lp.CBT();
                                    return false;
                                }
                            }
                        }
                        return false;
                    }
                    long jA092 = AbstractC93734aB.A09(user.A17);
                    interfaceC76673fl = c134896Ul.A0M.A00.A00;
                    c9uy = new C9UY(ThreadKey.A0N(jA092, AbstractC93734aB.A09(((UserKey) AbstractC272018e.A09(interfaceC76673fl, 66272)).f3830id)), null, C18P.A0i(), "thread_group_settings_video", null, ECE.A00(211), null, jA092, true, true, false, false);
                }
                ((AnonymousClass463) C1C7.A03(interfaceC76673fl, fbUserSession, 66124)).A0F(context, fbUserSession, c9uy);
                return true;
            }
            if (c134896Ul.A04 != null) {
                UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
                long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(57147394);
                C18O.A1I(userFlowLogger, "popup_menu", jGenerateNewFlowId, false);
                C134876Uj c134876Uj = c134896Ul.A04;
                if (c134876Uj != null) {
                    c134876Uj.A01(context, fbUserSession, c134896Ul.A02, user, jGenerateNewFlowId);
                }
                c134896Ul.A01(fbUserSession, user, C0RG.A00);
                return true;
            }
        }
        return true;
    }

    public static boolean A03(C134896Ul c134896Ul) {
        return ((C4IH) c134896Ul.A0D.A00.get()).A03(C5T5.A02(c134896Ul.A02));
    }

    @NeverInline
    public final void A04(ThreadSummary threadSummary) {
        this.A02 = threadSummary;
        if (threadSummary != null && threadSummary.A0i != null && threadSummary.A0c == EnumC28011By.A0Q) {
            throw C18N.A0k();
        }
    }
}
