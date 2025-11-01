package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1yE */
/* loaded from: classes2.dex */
public final class C44941yE {
    public final C44971yH A00;

    public C44941yE(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, CallerContext callerContext, AbstractC90674Kz abstractC90674Kz, InterfaceC875145m interfaceC875145m, C44791xx c44791xx, C44751xt c44751xt, InterfaceC88804Cb interfaceC88804Cb, EnumC35341fo enumC35341fo, InterfaceC875945w interfaceC875945w, String str) {
        C24750yX.A0G(abstractC90674Kz, 5);
        C24750yX.A0G(c0x0, 9);
        C24750yX.A0G(lifecycleOwner, 10);
        C24750yX.A0G(interfaceC875145m, 11);
        C24750yX.A0G(fbUserSession, 13);
        this.A00 = new C44971yH((C44951yF) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_itemviewbinder_ItemViewBinderInterfaceSpec", "All", new Object[]{context, new C41681s6(context), callerContext, str, enumC35341fo, abstractC90674Kz, fbUserSession, c44751xt, c44791xx, c0x0, lifecycleOwner, interfaceC875145m, interfaceC875945w, abstractC10740Re, interfaceC88804Cb, null}));
    }

    public final void A00() {
        C44961yG c44961yG = this.A00.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c44961yG.A1O;
        c1ye.A05("messaging.inbox.itemviewbinder.ItemViewBinderInterfaceSpec", "onFragmentPause");
        try {
            try {
                if (C44961yG.A0X(c44961yG)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadlist.messengerui.itemviewbinder.threaditem.ThreadItemComponentPlugin", "onFragmentPause");
                    try {
                        C51562Qb c51562Qb = c44961yG.A0U.A00;
                        if (c51562Qb != null) {
                            ((C77773jO) c51562Qb.A09.A00.get()).A00();
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C44961yG.A02(c44961yG)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.business.inboxads.inboxads.itemviewbinder.InboxAdsItemViewBinderImplementation", "onFragmentPause");
                    C120385ls c120385ls = (C120385ls) c44961yG.A00.A00.A03.A00.get();
                    D5Q d5q = c120385ls.A02;
                    if (d5q != null) {
                        d5q.A01();
                        c120385ls.A02 = null;
                    }
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (C44961yG.A0O(c44961yG)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.marketplace.folder.itemviewbinder.MarketplaceFolderItemViewBinderImplementation", "onFragmentPause");
                    ((C77773jO) c44961yG.A0M.A02.get()).A00();
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                if (C44961yG.A0Y(c44961yG)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.itemviewbinder.MessageRequestInboxFolderItemViewBinderImpl", "onFragmentPause");
                    ((C77773jO) c44961yG.A0V.A02.A00.get()).A00();
                    long j4 = c1ye.A00;
                    if (Systrace.A0F(j4)) {
                        C0CT.A00(j4, 820237276);
                    }
                }
                if (C44961yG.A0R(c44961yG)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation", "onFragmentPause");
                    ((C4EB) C18N.A0q(c44961yG.A0P.A07)).DGl();
                }
                if (C44961yG.A0W(c44961yG)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.support.inboxfolder.itemviewbinder.SupportInboxFolderItemViewBinderImpl", "onFragmentPause");
                    ((C77773jO) c44961yG.A0T.A02.A00.get()).A00();
                    long j5 = c1ye.A00;
                    if (Systrace.A0F(j5)) {
                        C0CT.A00(j5, 820237276);
                    }
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public final void A01() {
        C44961yG c44961yG = this.A00.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c44961yG.A1O;
        c1ye.A05("messaging.inbox.itemviewbinder.ItemViewBinderInterfaceSpec", "onFragmentResume");
        try {
            if (C44961yG.A0R(c44961yG)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation", "onFragmentResume");
                try {
                    try {
                        FilterSegmentedControlViewBinderImplementation filterSegmentedControlViewBinderImplementation = c44961yG.A0P;
                        ((C4EB) C18N.A0q(filterSegmentedControlViewBinderImplementation.A07)).Cm1();
                        C41681s6 c41681s6 = filterSegmentedControlViewBinderImplementation.A05;
                        C24750yX.A0C(c41681s6.A0C);
                        if (FilterSegmentedControlViewBinderImplementation.A00(filterSegmentedControlViewBinderImplementation).contains(((C35331fn) C273418w.A0D(filterSegmentedControlViewBinderImplementation.A03)).A00)) {
                            C25498Bxa.A06(c41681s6, filterSegmentedControlViewBinderImplementation.A06, FilterSegmentedControlViewBinderImplementation.A00(filterSegmentedControlViewBinderImplementation).indexOf(((C35331fn) C273418w.A0D(filterSegmentedControlViewBinderImplementation.A03)).A00));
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
        } finally {
            c1ye.A00();
        }
    }
}
