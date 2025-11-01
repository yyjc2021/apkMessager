package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.markcommunityreadmenuitem.MarkCommunityReadMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.markcommunityunreadmenuitem.MarkCommunityUnreadMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.mutecommunitymenuitem.MuteCommunityMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.unmutecommunitymenuitem.UnmuteCommunityMenuItemImplementation;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Geh */
/* loaded from: classes7.dex */
public final class C34750Geh implements C4ZL {
    public int A00;
    public Context A01;
    public AbstractC10740Re A02;
    public C0X0 A03;
    public FbUserSession A04;
    public CallerContext A05;
    public C4H2 A06;
    public InboxTrackableItem A07;
    public ThreadSummary A08;
    public C1YE A09;
    public User A0A;
    public Capabilities A0B;
    public MarkCommunityReadMenuItemImplementation A0C;
    public MarkCommunityUnreadMenuItemImplementation A0D;
    public MuteCommunityMenuItemImplementation A0E;
    public UnmuteCommunityMenuItemImplementation A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
            int i3 = A1N;
            if (A04()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A01()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            this.A00 = i5;
            i2 = i5;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0037 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:57:0x003a, B:59:0x0044, B:60:0x005b, B:56:0x0037, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.communitycontainers.menuitems.markcommunityreadmenuitem.MarkCommunityReadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.CommunitymessagingCommunitycontainersMenuitemsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33571Frp.A00 != i || (bool = AbstractC33571Frp.A01) == null) ? AbstractC33571Frp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        if (Fis.A00(fbUserSession, threadSummary)) {
                            Context context = this.A01;
                            AbstractC93764aE.A0j(1, context, fbUserSession, threadSummary);
                            MarkCommunityReadMenuItemImplementation markCommunityReadMenuItemImplementation = new MarkCommunityReadMenuItemImplementation();
                            markCommunityReadMenuItemImplementation.A00 = context;
                            markCommunityReadMenuItemImplementation.A01 = fbUserSession;
                            markCommunityReadMenuItemImplementation.A02 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0C = markCommunityReadMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0G = obj;
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0037 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:57:0x003a, B:59:0x0044, B:60:0x005b, B:56:0x0037, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.communitycontainers.menuitems.markcommunityunreadmenuitem.MarkCommunityUnreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.CommunitymessagingCommunitycontainersMenuitemsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33571Frp.A00 != i || (bool = AbstractC33571Frp.A01) == null) ? AbstractC33571Frp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        if (Fit.A00(fbUserSession, threadSummary)) {
                            Context context = this.A01;
                            AbstractC93764aE.A0j(1, context, fbUserSession, threadSummary);
                            MarkCommunityUnreadMenuItemImplementation markCommunityUnreadMenuItemImplementation = new MarkCommunityUnreadMenuItemImplementation();
                            markCommunityUnreadMenuItemImplementation.A00 = context;
                            markCommunityUnreadMenuItemImplementation.A01 = fbUserSession;
                            markCommunityUnreadMenuItemImplementation.A02 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0D = markCommunityUnreadMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x003e, B:59:0x0057, B:61:0x005e, B:60:0x005c, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.communitycontainers.menuitems.mutecommunitymenuitem.MuteCommunityMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.CommunitymessagingCommunitycontainersMenuitemsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33571Frp.A00 != i || (bool = AbstractC33571Frp.A01) == null) ? AbstractC33571Frp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC57505Sox.A00(threadSummary)) {
                            Context context = this.A01;
                            C0X0 c0x0 = this.A03;
                            FbUserSession fbUserSession = this.A04;
                            AbstractC22363AkO.A1U(context, threadSummary, c0x0, fbUserSession);
                            MuteCommunityMenuItemImplementation muteCommunityMenuItemImplementation = new MuteCommunityMenuItemImplementation();
                            muteCommunityMenuItemImplementation.A00 = context;
                            muteCommunityMenuItemImplementation.A03 = threadSummary;
                            muteCommunityMenuItemImplementation.A01 = c0x0;
                            muteCommunityMenuItemImplementation.A02 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0E = muteCommunityMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0I = obj;
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0037 A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:57:0x003a, B:59:0x0042, B:60:0x0064, B:56:0x0037, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.communitycontainers.menuitems.unmutecommunitymenuitem.UnmuteCommunityMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.CommunitymessagingCommunitycontainersMenuitemsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33571Frp.A00 != i || (bool = AbstractC33571Frp.A01) == null) ? AbstractC33571Frp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC57506Soy.A00(threadSummary)) {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A04;
                            C18Q.A0W(context, threadSummary, fbUserSession);
                            UnmuteCommunityMenuItemImplementation unmuteCommunityMenuItemImplementation = new UnmuteCommunityMenuItemImplementation();
                            unmuteCommunityMenuItemImplementation.A00 = context;
                            unmuteCommunityMenuItemImplementation.A03 = threadSummary;
                            unmuteCommunityMenuItemImplementation.A01 = fbUserSession;
                            unmuteCommunityMenuItemImplementation.A02 = C273318u.A00(101066);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0F = unmuteCommunityMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    @Override // p000X.C4ZL
    public void AOk() {
        C18N.A19();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "dismissDialogs");
        c1ye.A00();
    }

    @Override // p000X.C4ZL
    public ArrayList Ayz() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "getMenuItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.mutecommunitymenuitem.MuteCommunityMenuItemImplementation", "getMenuItem");
                try {
                    try {
                        MuteCommunityMenuItemImplementation muteCommunityMenuItemImplementation = this.A0E;
                        GSZ gsz = new GSZ();
                        gsz.A00 = 64;
                        gsz.A05(EnumC34131dQ.A15);
                        GSZ.A03(muteCommunityMenuItemImplementation.A00, gsz, 2132020390);
                        arrayListA0u.add(C34420GQm.A00(gsz, "cc_long_press_mute"));
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.unmutecommunitymenuitem.UnmuteCommunityMenuItemImplementation", "getMenuItem");
                UnmuteCommunityMenuItemImplementation unmuteCommunityMenuItemImplementation = this.A0F;
                GSZ gsz2 = new GSZ();
                gsz2.A00 = 65;
                gsz2.A05(EnumC34131dQ.A14);
                GSZ.A03(unmuteCommunityMenuItemImplementation.A00, gsz2, 2132020391);
                arrayListA0u.add(C34420GQm.A00(gsz2, "cc_long_press_unmute"));
                C18P.A18(c1ye);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityreadmenuitem.MarkCommunityReadMenuItemImplementation", "getMenuItem");
                String strA0t = C18N.A0t(this.A0C.A00, 2132034114);
                GSZ gsz3 = new GSZ();
                gsz3.A00 = 82;
                gsz3.A05(EnumC34131dQ.A2v);
                gsz3.A06(strA0t);
                gsz3.A07(strA0t);
                arrayListA0u.add(C34420GQm.A00(gsz3, "cc_long_press_mark_read"));
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityunreadmenuitem.MarkCommunityUnreadMenuItemImplementation", "getMenuItem");
                String strA0t2 = C18N.A0t(this.A0D.A00, 2132034117);
                GSZ gsz4 = new GSZ();
                gsz4.A00 = 83;
                gsz4.A05(EnumC34131dQ.A2t);
                gsz4.A06(strA0t2);
                gsz4.A07(strA0t2);
                arrayListA0u.add(C34420GQm.A00(gsz4, "cc_long_press_mark_unread"));
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.C4ZL
    public void CEk(int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "onMenuItemSelected");
        try {
            try {
                try {
                    if (i == 64) {
                        if (A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.mutecommunitymenuitem.MuteCommunityMenuItemImplementation", "onMenuItemSelected");
                            this.A0E.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 65) {
                        if (A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.unmutecommunitymenuitem.UnmuteCommunityMenuItemImplementation", "onMenuItemSelected");
                            UnmuteCommunityMenuItemImplementation unmuteCommunityMenuItemImplementation = this.A0F;
                            long jA08 = ECF.A08(unmuteCommunityMenuItemImplementation.A03);
                            ((GDW) C273418w.A0D(unmuteCommunityMenuItemImplementation.A02)).A01(unmuteCommunityMenuItemImplementation.A00, unmuteCommunityMenuItemImplementation.A01, jA08);
                            C18P.A18(c1ye);
                        }
                    } else if (i == 82) {
                        if (A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityreadmenuitem.MarkCommunityReadMenuItemImplementation", "onMenuItemSelected");
                            this.A0C.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (i == 83 && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityunreadmenuitem.MarkCommunityUnreadMenuItemImplementation", "onMenuItemSelected");
                        MarkCommunityUnreadMenuItemImplementation markCommunityUnreadMenuItemImplementation = this.A0D;
                        ((C52742Wq) AbstractC29061Hl.A04(markCommunityUnreadMenuItemImplementation.A00, markCommunityUnreadMenuItemImplementation.A01, 65699)).A06(ECF.A08(markCommunityUnreadMenuItemImplementation.A02));
                        C18P.A18(c1ye);
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            C18P.A18(c1ye);
            throw th;
        }
    }
}
