package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.plugins.contactmenu.viewprofileimplementation.ViewProfileImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134846Ug implements InterfaceC162627j2 {
    public C134856Uh A00;
    public final Context A01;
    public final FbUserSession A02;

    public C134846Ug(Context context, FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        this.A02 = fbUserSession;
        this.A01 = context;
        AbstractC272018e.A0F((C4MP) new C271918d(175).get());
        try {
            C134856Uh c134856Uh = new C134856Uh(context, fbUserSession, interfaceC164467mE, interfaceC165037nE, interfaceC163717ku, interfaceC1519378y);
            AbstractC272018e.A0D();
            this.A00 = c134856Uh;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.InterfaceC162627j2
    public void CrZ(View view, UserKey userKey) {
        ThreadSummary threadSummaryA00;
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        C24750yX.A0G(userKey, 1);
        C134856Uh c134856Uh = this.A00;
        if (c134856Uh == null) {
            C24750yX.A0O("contactMenuLauncher");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.A02;
        InterfaceC1519378y interfaceC1519378y = c134856Uh.A0F;
        if (interfaceC1519378y.BIw() == null || (threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y)) == null) {
            return;
        }
        C0M4 c0m4 = c134856Uh.A07.A00;
        if (c0m4.get() == C02P.A0X || c0m4.get() == C02P.A08) {
            C273418w.A0G(((C53378QEo) C273418w.A0D(c134856Uh.A09)).A00);
            return;
        }
        User userA00 = ((C48332Ba) AbstractC29061Hl.A06(c134856Uh.A01, 65744)).A00(userKey);
        if (userA00 != null) {
            C0X0 childFragmentManager = c134856Uh.A0D.getChildFragmentManager();
            if (C0A8.A01(childFragmentManager)) {
                EOX eoxA01 = ((GQ3) C273418w.A0D(c134856Uh.A06)).A01(view, (MigColorScheme) AbstractC272018e.A07(AbstractC93734aB.A0B(view), 66203));
                if (ThreadKey.A0a(threadSummaryA00.A0i)) {
                    C57210Sis c57210Sis = ((TAD) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_contactmenu_MenuItemInterfaceSpec", "CommunityChannelMenuItems", new Object[]{fbUserSession, c134856Uh.A0B.getContext(), interfaceC1519378y.AiQ(), userA00, childFragmentManager, AbstractC44921yC.A00(view)})).A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c57210Sis.A05;
                    c1ye.A05("messaging.threadview.contactmenu.MenuItemInterfaceSpec", "getMenuItem");
                    try {
                        if (c57210Sis.A09 == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye2 = c57210Sis.A05;
                            c1ye2.A02("messaging.profile.contactmenu.viewprofileimplementation.ViewProfileImplementation");
                            try {
                                try {
                                    C4H2 c4h2 = c57210Sis.A03;
                                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.profile.plugins.contactmenu.ContactMenuKillSwitch")) == null) {
                                        int i2 = C1Y5.A00;
                                        int i3 = C7OX.A00;
                                        if (i3 != i2 || (bool = C7OX.A01) == null) {
                                            if (C7OX.A01 == null || i3 != i2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye2.A03("messaging.profile.contactmenu.ContactMenuKillSwitch");
                                                try {
                                                    try {
                                                        FbUserSession fbUserSessionA02 = C1BN.A02();
                                                        AbstractC272018e.A05(148036);
                                                        C7OX.A01 = C18P.A0b(C1CO.A0B(fbUserSessionA02, 0), 36315709424281574L);
                                                        C7OX.A00 = i2;
                                                    } finally {
                                                        c1ye2.A01();
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            zBooleanValue = C7OX.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        FbUserSession fbUserSession2 = c57210Sis.A02;
                                        C24750yX.A0G(fbUserSession2, 1);
                                        ViewProfileImplementation viewProfileImplementation = new ViewProfileImplementation();
                                        viewProfileImplementation.A00 = fbUserSession2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c57210Sis.A06 = viewProfileImplementation;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    c57210Sis.A09 = obj;
                                    C18P.A17(c1ye2);
                                } catch (Exception e2) {
                                    c57210Sis.A09 = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c57210Sis.A09 != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.profile.contactmenu.viewprofileimplementation.ViewProfileImplementation", "getMenuItem");
                            try {
                                try {
                                    ViewProfileImplementation viewProfileImplementation2 = c57210Sis.A06;
                                    Context context = c57210Sis.A00;
                                    C60U c60u = c57210Sis.A07;
                                    C0X0 c0x0 = c57210Sis.A01;
                                    User user = c57210Sis.A08;
                                    C24750yX.A0G(context, 0);
                                    AbstractC93764aE.A0j(1, c60u, c0x0, user);
                                    BTR btr = new BTR(new ViewOnClickListenerC21093A7z(2, context, c0x0, viewProfileImplementation2, c60u, user), AbstractC93744aC.A0k(context.getResources(), 2132020760));
                                    C18P.A18(c1ye);
                                    c1ye.A00();
                                    eoxA01.A04.add(btr.A01).setOnMenuItemClickListener(new DEe(view, btr));
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                GJC gjc = new GJC();
                gjc.A03 = userA00;
                EYC eyc = new EYC(gjc);
                C0M4 c0m42 = c134856Uh.A05.A00;
                ((C134896Ul) c0m42.get()).A04(threadSummaryA00);
                C7YI c7yi = new C7YI(fbUserSession, (C134896Ul) c0m42.get());
                K2O k2o = eoxA01.A04;
                C37365Hoo c37365HooA02 = eoxA01.A02();
                C24750yX.A0G(k2o, 1);
                c37365HooA02.inflate(R.menu._name_removed__res_0x7f0f0008, k2o);
                C134896Ul c134896Ul = c7yi.A01;
                FbUserSession fbUserSession3 = c7yi.A00;
                User user2 = eyc.A06;
                C24750yX.A0C(user2);
                C134896Ul.A00(k2o, fbUserSession3, c134896Ul, user2);
                AbstractC156147Ua.A00(k2o, user2);
                eoxA01.A01 = new C34533Gb5(fbUserSession, eyc, c7yi);
                c134896Ul.A07.hideSoftInputFromWindow(view.getWindowToken(), 0);
                eoxA01.A01();
            }
        }
    }
}
