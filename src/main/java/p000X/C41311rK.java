package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchEnd;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadReopenedEvent;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnReopen;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1rK */
/* loaded from: classes2.dex */
public final class C41311rK {
    public Fragment A00;
    public Fragment A01;
    public Fragment A02;
    public Fragment A03;
    public Fragment A04;
    public Fragment A05;
    public final C0A7 A06;
    public final Fragment A07;
    public final Fragment A08;
    public final Fragment A09;
    public final FbUserSession A0A;
    public final C34241dd A0B;
    public final C41291rI A0C;
    public final List A0D;
    public final C0X0 A0E;
    public final C34281dh A0F;
    public final C34471e0 A0G;
    public final C34301dj A0H;
    public final C41301rJ A0I;
    public final C34211da A0J;
    public final C34261df A0K;
    public final C34221db A0L;

    public C41311rK(C0X0 c0x0, FbUserSession fbUserSession, C34281dh c34281dh, C34471e0 c34471e0, C34241dd c34241dd, C34301dj c34301dj, C41301rJ c41301rJ, C34211da c34211da, C34261df c34261df, C41291rI c41291rI, C34221db c34221db) {
        this.A0E = c0x0;
        this.A0J = c34211da;
        this.A0L = c34221db;
        this.A0C = c41291rI;
        this.A0K = c34261df;
        this.A0F = c34281dh;
        this.A0G = c34471e0;
        this.A0I = c41301rJ;
        this.A0B = c34241dd;
        this.A0H = c34301dj;
        this.A0A = fbUserSession;
        this.A06 = new C0A7(c0x0);
        this.A03 = c0x0.A0a("main_content_fragment_tag");
        this.A05 = c0x0.A0X(R.id._name_removed__res_0x7f0b16cc);
        this.A02 = c0x0.A0X(R.id._name_removed__res_0x7f0b0a42);
        List listA0B = c0x0.A0U.A0B();
        C24750yX.A0C(listA0B);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0B) {
            if (((Fragment) obj).mFragmentId == R.id._name_removed__res_0x7f0b0f06) {
                arrayList.add(obj);
            }
        }
        this.A0D = AbstractC12100Xa.A0g(arrayList);
        this.A09 = c0x0.A0X(R.id._name_removed__res_0x7f0b16db);
        this.A08 = c0x0.A0X(R.id._name_removed__res_0x7f0b13d4);
        this.A07 = c0x0.A0a("search_contacts_fragment");
        this.A01 = c0x0.A0X(R.id._name_removed__res_0x7f0b08c8);
        this.A00 = c0x0.A0X(R.id._name_removed__res_0x7f0b16eb);
        this.A04 = c0x0.A0X(R.id._name_removed__res_0x7f0b13f1);
    }

    public static final int A00(C41311rK c41311rK) {
        Fragment fragment = c41311rK.A05;
        return (fragment == null || fragment.isHidden()) ? R.anim._name_removed__res_0x7f01000a : R.anim._name_removed__res_0x7f010008;
    }

    private final Fragment A01(ThreadKey threadKey, List list) {
        AnonymousClass472 anonymousClass472;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            LifecycleOwner lifecycleOwner = (Fragment) obj;
            ThreadKey threadKeyBIw = null;
            if ((lifecycleOwner instanceof AnonymousClass472) && (anonymousClass472 = (AnonymousClass472) lifecycleOwner) != null) {
                threadKeyBIw = anonymousClass472.BIw();
            }
            if (C24750yX.areEqual(threadKeyBIw, threadKey)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            C18960nH.A0E("NavigationTransaction", AnonymousClass001.A0Z(threadKey, "Multiple fragments for thread: ", AnonymousClass001.A0k()));
        }
        return (Fragment) AbstractC12100Xa.A0V(arrayList);
    }

    @NeverInline
    public static void A02(Fragment fragment, C41311rK c41311rK) {
        C0A7 c0a7 = c41311rK.A06;
        c0a7.A0E(0, R.anim._name_removed__res_0x7f010009);
        c0a7.A0L(fragment);
    }

    public static void A03(C41311rK c41311rK) {
        c41311rK.A0E();
        c41311rK.A0D();
        c41311rK.A0L(true);
    }

    public static final void A04(C41311rK c41311rK) {
        List<Fragment> list = c41311rK.A0D;
        if (list.isEmpty()) {
            return;
        }
        for (Fragment fragment : list) {
            C0A7 c0a7 = c41311rK.A06;
            c0a7.A0K(fragment);
            c0a7.A0E(0, R.anim._name_removed__res_0x7f010009);
        }
    }

    public static final void A05(C41311rK c41311rK) {
        Fragment fragment = c41311rK.A05;
        if (fragment == null && c41311rK.A02 == null) {
            return;
        }
        if (fragment != null && !fragment.isHidden()) {
            ((C34231dc) fragment).A1Y();
            C0A7 c0a7 = c41311rK.A06;
            c0a7.A0E(0, R.anim._name_removed__res_0x7f010009);
            c0a7.A0K(fragment);
        }
        Fragment fragment2 = c41311rK.A02;
        if (fragment2 == null || fragment2.isHidden()) {
            return;
        }
        C0A7 c0a72 = c41311rK.A06;
        c0a72.A0E(0, R.anim._name_removed__res_0x7f010009);
        c0a72.A0K(fragment2);
    }

    public static final void A06(C41311rK c41311rK) {
        List list = c41311rK.A0D;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A02((Fragment) it.next(), c41311rK);
        }
        list.clear();
    }

    public static final void A07(C41311rK c41311rK) {
        Fragment fragment = c41311rK.A05;
        if (fragment != null) {
            c41311rK.A06.A0L(fragment);
        }
        c41311rK.A05 = null;
        Fragment fragment2 = c41311rK.A02;
        if (fragment2 != null) {
            c41311rK.A06.A0L(fragment2);
        }
        c41311rK.A02 = null;
    }

    public final void A08() {
        if (this.A03 == null) {
            C33891cx c33891cx = new C33891cx();
            Bundle bundle = new Bundle();
            bundle.putBoolean("defer_init", true);
            c33891cx.setArguments(bundle);
            this.A06.A0S(c33891cx, "main_content_fragment_tag", R.id._name_removed__res_0x7f0b1632);
            this.A03 = c33891cx;
        }
    }

    public final void A09() {
        Fragment fragment = this.A01;
        if (fragment == null || fragment.isHidden()) {
            return;
        }
        C0A7 c0a7 = this.A06;
        c0a7.A0E(0, R.anim._name_removed__res_0x7f010009);
        c0a7.A0K(fragment);
    }

    public final void A0A() {
        Fragment fragment = this.A03;
        if (fragment != null) {
            C0A7 c0a7 = this.A06;
            c0a7.A0E(0, R.anim._name_removed__res_0x7f01000b);
            c0a7.A0K(fragment);
        }
    }

    public final void A0B() {
        Fragment fragment = this.A08;
        if (fragment != null) {
            C0A7 c0a7 = this.A06;
            c0a7.A0E(0, R.anim._name_removed__res_0x7f01000b);
            c0a7.A0K(fragment);
        }
    }

    @NeverInline
    public final void A0C() {
        Fragment fragment = this.A00;
        if (fragment != null) {
            C0A7 c0a7 = this.A06;
            c0a7.A0E(0, 0);
            c0a7.A0L(fragment);
            this.A00 = null;
        }
    }

    public final void A0D() {
        Fragment fragment = this.A01;
        if (fragment != null) {
            A02(fragment, this);
            this.A01 = null;
        }
    }

    public final void A0E() {
        Fragment fragment = this.A08;
        if (fragment != null) {
            C34261df.A00(fragment);
            A02(fragment, this);
        }
    }

    public final void A0F() {
        C34471e0 c34471e0 = this.A0G;
        if (c34471e0 != null) {
            C0A7 c0a7 = this.A06;
            c0a7.A0E(R.anim._name_removed__res_0x7f01000a, 0);
            Fragment fragment = this.A01;
            if (fragment != null) {
                c0a7.A0N(fragment);
                return;
            }
            C34491e2 c34491e2A00 = c34471e0.A00();
            c0a7.A0O(c34491e2A00, R.id._name_removed__res_0x7f0b08c8);
            this.A01 = c34491e2A00;
        }
    }

    public final void A0G() {
        Fragment fragment = this.A03;
        if (fragment == null) {
            C33891cx c33891cx = new C33891cx();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("defer_init", false);
            c33891cx.setArguments(bundleA0G);
            this.A06.A0S(c33891cx, "main_content_fragment_tag", R.id._name_removed__res_0x7f0b1632);
            this.A03 = c33891cx;
            return;
        }
        C0A7 c0a7 = this.A06;
        c0a7.A0E(R.anim._name_removed__res_0x7f010008, 0);
        c0a7.A0N(fragment);
        Fragment fragment2 = this.A03;
        if (fragment2 == null) {
            C24750yX.A0K(fragment2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            throw C0RU.createAndThrow();
        }
        ((C33891cx) fragment2).A1f(true);
    }

    public final void A0H() {
        Fragment fragment = this.A08;
        if (fragment == null) {
            A0G();
            return;
        }
        C0A7 c0a7 = this.A06;
        c0a7.A0E(A00(this), 0);
        c0a7.A0N(fragment);
    }

    public final void A0I(BRJ brj) {
        if (this.A03 == null || this.A0I.A02.getValue() == null) {
            return;
        }
        Fragment fragmentA00 = C141206j6.A00(this.A0A, brj);
        C0A7 c0a7 = this.A06;
        c0a7.A0E(0, 0);
        if (this.A00 != null) {
            c0a7.A0P(fragmentA00, R.id._name_removed__res_0x7f0b16eb);
        } else {
            c0a7.A0O(fragmentA00, R.id._name_removed__res_0x7f0b16eb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x011e A[Catch: all -> 0x021a, TryCatch #0 {all -> 0x021a, blocks: (B:104:0x0010, B:106:0x002e, B:108:0x0042, B:110:0x004a, B:112:0x004f, B:116:0x0059, B:118:0x0064, B:119:0x006b, B:121:0x0071, B:123:0x007d, B:124:0x0081, B:126:0x0086, B:128:0x008a, B:130:0x0092, B:132:0x0096, B:133:0x00a5, B:135:0x00ab, B:136:0x00af, B:137:0x00b5, B:142:0x00e1, B:143:0x00e5, B:146:0x00ea, B:148:0x00ee, B:150:0x0104, B:185:0x01f7, B:151:0x0109, B:153:0x0117, B:152:0x0114, B:114:0x0055, B:154:0x011e, B:156:0x016e, B:158:0x017d, B:165:0x019c, B:177:0x01d9, B:167:0x01ad, B:169:0x01b9, B:170:0x01bf, B:172:0x01c8, B:174:0x01ce, B:176:0x01d4, B:184:0x01f3, B:166:0x01a6, B:178:0x01dd, B:180:0x01e4, B:182:0x01eb, B:186:0x01f8, B:187:0x0201), top: B:194:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01a6 A[Catch: all -> 0x021a, TryCatch #0 {all -> 0x021a, blocks: (B:104:0x0010, B:106:0x002e, B:108:0x0042, B:110:0x004a, B:112:0x004f, B:116:0x0059, B:118:0x0064, B:119:0x006b, B:121:0x0071, B:123:0x007d, B:124:0x0081, B:126:0x0086, B:128:0x008a, B:130:0x0092, B:132:0x0096, B:133:0x00a5, B:135:0x00ab, B:136:0x00af, B:137:0x00b5, B:142:0x00e1, B:143:0x00e5, B:146:0x00ea, B:148:0x00ee, B:150:0x0104, B:185:0x01f7, B:151:0x0109, B:153:0x0117, B:152:0x0114, B:114:0x0055, B:154:0x011e, B:156:0x016e, B:158:0x017d, B:165:0x019c, B:177:0x01d9, B:167:0x01ad, B:169:0x01b9, B:170:0x01bf, B:172:0x01c8, B:174:0x01ce, B:176:0x01d4, B:184:0x01f3, B:166:0x01a6, B:178:0x01dd, B:180:0x01e4, B:182:0x01eb, B:186:0x01f8, B:187:0x0201), top: B:194:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0J(ThreadViewParams threadViewParams, ThreadViewSurfaceOptions threadViewSurfaceOptions) {
        int i;
        Object objRemove;
        C34251de c34251de;
        String str;
        AnonymousClass472 anonymousClass472;
        String str2 = null;
        ArrayList arrayListA0v = null;
        C24750yX.A0G(threadViewSurfaceOptions, 0);
        C02M.A05("NavigationTransaction.showThread", 1039271366);
        try {
            C0A7 c0a7 = this.A06;
            c0a7.A0E(R.anim._name_removed__res_0x7f01000a, 0);
            C34241dd c34241dd = this.A0B;
            FbUserSession fbUserSession = this.A0A;
            if (C126565xc.A00(threadViewParams.A08, (C126565xc) c34241dd.A01.A00.get())) {
                A05(this);
                c0a7.A0E(R.anim._name_removed__res_0x7f01000a, 0);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                List<Fragment> list = this.A0D;
                final ThreadKey threadKey = threadViewParams.A08;
                Fragment fragmentA01 = A01(threadKey, list);
                if (fragmentA01 != 0) {
                    InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                    if ((!((fragmentA01 instanceof AnonymousClass472) && (anonymousClass472 = (AnonymousClass472) fragmentA01) != null && anonymousClass472.BVE()) && threadViewParams.A0A == null) || C18N.A1X(interfaceC90164IoA082, 36323156898697187L)) {
                        c0a7.A0N(fragmentA01);
                        for (Fragment fragment : list) {
                            if (!C24750yX.areEqual(fragment, fragmentA01)) {
                                c0a7.A0K(fragment);
                            }
                        }
                        boolean z = false;
                        if ((fragmentA01 instanceof C34251de) && (c34251de = (C34251de) fragmentA01) != null) {
                            HeterogeneousMap heterogeneousMapA00 = AbstractC1733587l.A00(fbUserSession, threadViewParams);
                            MessageDeepLinkInfo messageDeepLinkInfo = threadViewParams.A0A;
                            if (messageDeepLinkInfo != null && (str = messageDeepLinkInfo.A04) != null) {
                                ImmutableList immutableListA00 = messageDeepLinkInfo.A00();
                                C24750yX.A0C(immutableListA00);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA00);
                                Iterator<E> it = immutableListA00.iterator();
                                while (it.hasNext()) {
                                    C18Q.A0Z(arrayListA1R, it);
                                }
                                arrayListA0v = AnonymousClass001.A0v(arrayListA1R);
                                str2 = str;
                                z = true;
                            }
                            c34251de.A1Y(new OnThreadReopened(heterogeneousMapA00));
                            c34251de.ARf(new OnThreadReopenedEvent(heterogeneousMapA00));
                            C25W.A01(null, new ThreadViewOnReopen(C34251de.A01(c34251de).A0z().hashCode()));
                            Either eitherA00 = (!z || str2 == null) ? null : Either.A00(str2);
                            c34251de.anchoredMessageIdOrPk = eitherA00;
                            c34251de.matchedRanges = z ? arrayListA0v : null;
                            if (eitherA00 == null) {
                                C8AW c8aw = (C8AW) c34251de.jumpToSearchedMessageHandler$delegate.A00.get();
                                MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) c34251de.dataKey$delegate.getValue();
                                FbUserSession fbUserSession2 = c34251de.fbUserSession;
                                if (fbUserSession2 == null) {
                                    C18N.A1A();
                                    throw C0RU.createAndThrow();
                                }
                                c8aw.A01(fbUserSession2, mailboxThreadSourceKey);
                                c34251de.recyclerLayoutFreezer.A05.A05(0, false);
                            } else {
                                C34251de.A02(c34251de);
                            }
                            c34251de.ARf(ActivateText.A03);
                        }
                    } else {
                        C24750yX.A0G(threadKey, 0);
                        final int iHashCode = threadKey.A0z().hashCode();
                        final C112185Nj c112185Nj = (C112185Nj) AbstractC272018e.A05(66060);
                        final C4H1 c4h1 = (C4H1) C272118f.A01(32951);
                        c4h1.A01(threadKey, "MsysThreadContentBinder start parallel fetch");
                        C25W.A01(null, new ThreadViewParallelFetchStart(iHashCode));
                        c112185Nj.A02(threadKey, "msys_thread_view_parallel_fetch_start", iHashCode);
                        C143516nI c143516nI = C34251de.A03;
                        Context context = c34241dd.A00;
                        C24750yX.A0B(context);
                        c143516nI.A04(context, fbUserSession, threadKey, new InterfaceC162417ih() { // from class: X.89Z
                            @Override // p000X.InterfaceC162417ih
                            public final void C5C() {
                                int i2 = iHashCode;
                                C25W.A01(null, new ThreadViewParallelFetchEnd(i2));
                                C112185Nj c112185Nj2 = c112185Nj;
                                ThreadKey threadKey2 = threadKey;
                                c112185Nj2.A02(threadKey2, "msys_thread_view_parallel_fetch_end", i2);
                                c4h1.A01(threadKey2, "MsysThreadContentBinder parallel fetch message list completed");
                            }
                        });
                        c143516nI.A05(context, fbUserSession, threadKey, new C64042vE(c4h1, threadKey, 0));
                        C34251de c34251deA00 = c34241dd.A00(fbUserSession, threadViewParams);
                        if (!list.isEmpty()) {
                            long jA0B = C18N.A0B(interfaceC90164IoA08, 36604631874739464L);
                            if (jA0B > 1) {
                                c0a7.A0O(c34251deA00, R.id._name_removed__res_0x7f0b0f06);
                                Fragment fragmentA012 = A01(threadKey, list);
                                if (fragmentA012 != null) {
                                    c0a7.A0L(fragmentA012);
                                    list.remove(fragmentA012);
                                }
                                if (list.size() >= jA0B) {
                                    if (list.isEmpty() || (objRemove = list.remove(0)) == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    c0a7.A0L((Fragment) objRemove);
                                }
                            } else if (C18N.A0B(C1CO.A08(), 36604631875591433L) == (C0RG.A00.intValue() != 0 ? 2L : 0L)) {
                                c0a7.A0P(c34251deA00, R.id._name_removed__res_0x7f0b0f06);
                                list.clear();
                            } else {
                                c0a7.A0O(c34251deA00, R.id._name_removed__res_0x7f0b0f06);
                            }
                            list.add(c34251deA00);
                        }
                    }
                    i = 548997002;
                }
            } else {
                A04(this);
                Fragment fragment2 = this.A05;
                if (fragment2 != null) {
                    c0a7.A0N(fragment2);
                    Fragment fragment3 = this.A05;
                    if (fragment3 == null) {
                        C24750yX.A0K(fragment3, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                        throw C0RU.createAndThrow();
                    }
                    ((C34231dc) fragment3).A1b(threadViewParams);
                    i = -512415749;
                } else {
                    C34231dc c34231dcA05 = C34231dc.A05(null, threadViewSurfaceOptions);
                    c0a7.A0O(c34231dcA05, R.id._name_removed__res_0x7f0b16cc);
                    C24750yX.A0G(c34231dcA05, 0);
                    c34231dcA05.A1b(threadViewParams);
                    this.A05 = c34231dcA05;
                    i = 548997002;
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-2072873037);
            throw th;
        }
    }

    public final void A0K(Integer num) {
        C0A7 c0a7 = this.A06;
        c0a7.A0E(A00(this), 0);
        C34261df c34261df = this.A0K;
        C34271dg c34271dg = new C34271dg();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("entry_point", C3E7.A00(num));
        c34271dg.setArguments(bundleA0G);
        c0a7.A0O(c34271dg, R.id._name_removed__res_0x7f0b13d4);
        FbUserSession fbUserSession = this.A0A;
        C273418w.A0G(c34261df.A00);
        if (C18N.A1X(C1CO.A03(), 72341976707965001L)) {
            ((GAI) C273418w.A0D(c34261df.A01)).A00(fbUserSession);
        }
    }

    public final void A0L(boolean z) {
        C0X0 c0x0 = this.A0E;
        if (C0A8.A01(c0x0)) {
            this.A06.A06();
            if (!z || C0A8.A00(c0x0)) {
                return;
            }
            c0x0.A0s();
        }
    }
}
