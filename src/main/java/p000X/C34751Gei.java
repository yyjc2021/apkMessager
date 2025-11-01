package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.markcommunityreadmenuitem.MarkCommunityReadMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.markcommunityunreadmenuitem.MarkCommunityUnreadMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.mutecommunitymenuitem.MuteCommunityMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.unbumpcommunitycontainermenuitem.UnbumpCommunityContainerMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.unmutecommunitymenuitem.UnmuteCommunityMenuItemImplementation;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.archivemenuitem.ArchiveMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gei */
/* loaded from: classes7.dex */
public final class C34751Gei implements C4ZL {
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
    public EnumC35341fo A0A;
    public User A0B;
    public Capabilities A0C;
    public MarkCommunityReadMenuItemImplementation A0D;
    public MarkCommunityUnreadMenuItemImplementation A0E;
    public MuteCommunityMenuItemImplementation A0F;
    public UnbumpCommunityContainerMenuItemImplementation A0G;
    public UnmuteCommunityMenuItemImplementation A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A07()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A04()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A03()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A05()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A01()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A02()) {
                i8 = i7 + 1;
            }
            this.A00 = i8;
            i2 = i8;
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
        if (this.A0I == null) {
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
                            this.A0D = markCommunityReadMenuItemImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x0037 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:57:0x003a, B:59:0x0044, B:60:0x005b, B:56:0x0037, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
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
                            this.A0E = markCommunityUnreadMenuItemImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x003e, B:59:0x0057, B:61:0x005e, B:60:0x005c, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0K == null) {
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
                            this.A0F = muteCommunityMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0K = obj;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0050 A[Catch: Exception -> 0x006f, all -> 0x0075, TryCatch #0 {Exception -> 0x006f, blocks: (B:47:0x0012, B:49:0x0016, B:51:0x001c, B:59:0x0036, B:61:0x0040, B:62:0x0044, B:67:0x0053, B:68:0x006c, B:66:0x0050, B:52:0x0021, B:54:0x0027, B:56:0x002b, B:57:0x0030), top: B:80:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.communitycontainers.menuitems.unbumpcommunitycontainermenuitem.UnbumpCommunityContainerMenuItemImplementation");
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
                        C24750yX.A0G(threadSummary, 0);
                        ThreadKey threadKey = threadSummary.A0h;
                        if (C24750yX.areEqual(threadKey != null ? AbstractC165607oQ.A12(threadKey) : null, ThreadKey.A0A)) {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A04;
                            C24750yX.A0H(context, 1, fbUserSession);
                            UnbumpCommunityContainerMenuItemImplementation unbumpCommunityContainerMenuItemImplementation = new UnbumpCommunityContainerMenuItemImplementation();
                            unbumpCommunityContainerMenuItemImplementation.A00 = context;
                            unbumpCommunityContainerMenuItemImplementation.A01 = fbUserSession;
                            unbumpCommunityContainerMenuItemImplementation.A02 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = unbumpCommunityContainerMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0L = obj;
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0037 A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:57:0x003a, B:59:0x0042, B:60:0x0064, B:56:0x0037, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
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
                            this.A0H = unmuteCommunityMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0M = obj;
                    }
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.core.archivemenuitem.ArchiveMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.core.ThreadlistThreaditemmenuCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsX.A00 != i || (bool = FsX.A01) == null) ? FsX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A0N = (zA00 && ArchiveMenuItemImplementation.A02(this.A04, this.A08)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.folders.unarchivemenuitem.ThreadlistThreaditemmenuFoldersUnarchivemenuitemKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33613FsY.A00 != i || (bool = AbstractC33613FsY.A01) == null) ? AbstractC33613FsY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A0O = (zA00 && UnarchiveMenuItemImplementation.A02(this.A04, this.A08, this.A0A)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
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
            try {
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.archivemenuitem.ArchiveMenuItemImplementation", "getMenuItem");
                    try {
                        arrayListA0u.add(ArchiveMenuItemImplementation.A00(this.A01, this.A04));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(UnarchiveMenuItemImplementation.A00(this.A01));
                    C18P.A18(c1ye);
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.unbumpcommunitycontainermenuitem.UnbumpCommunityContainerMenuItemImplementation", "getMenuItem");
                    UnbumpCommunityContainerMenuItemImplementation unbumpCommunityContainerMenuItemImplementation = this.A0G;
                    GSZ gsz = new GSZ();
                    gsz.A00 = 70;
                    gsz.A05(EnumC34131dQ.A31);
                    GSZ.A03(unbumpCommunityContainerMenuItemImplementation.A00, gsz, 2132020348);
                    C34420GQm.A01(gsz, "cc_long_press_unbump", arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.mutecommunitymenuitem.MuteCommunityMenuItemImplementation", "getMenuItem");
                    MuteCommunityMenuItemImplementation muteCommunityMenuItemImplementation = this.A0F;
                    GSZ gsz2 = new GSZ();
                    gsz2.A00 = 64;
                    gsz2.A05(EnumC34131dQ.A15);
                    GSZ.A03(muteCommunityMenuItemImplementation.A00, gsz2, 2132020390);
                    arrayListA0u.add(C34420GQm.A00(gsz2, "cc_long_press_mute"));
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.unmutecommunitymenuitem.UnmuteCommunityMenuItemImplementation", "getMenuItem");
                    UnmuteCommunityMenuItemImplementation unmuteCommunityMenuItemImplementation = this.A0H;
                    GSZ gsz3 = new GSZ();
                    gsz3.A00 = 65;
                    gsz3.A05(EnumC34131dQ.A14);
                    GSZ.A03(unmuteCommunityMenuItemImplementation.A00, gsz3, 2132020391);
                    arrayListA0u.add(C34420GQm.A00(gsz3, "cc_long_press_unmute"));
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityreadmenuitem.MarkCommunityReadMenuItemImplementation", "getMenuItem");
                    String strA0t = C18N.A0t(this.A0D.A00, 2132034114);
                    GSZ gsz4 = new GSZ();
                    gsz4.A00 = 82;
                    gsz4.A05(EnumC34131dQ.A2v);
                    gsz4.A06(strA0t);
                    gsz4.A07(strA0t);
                    arrayListA0u.add(C34420GQm.A00(gsz4, "cc_long_press_mark_read"));
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityunreadmenuitem.MarkCommunityUnreadMenuItemImplementation", "getMenuItem");
                    String strA0t2 = C18N.A0t(this.A0E.A00, 2132034117);
                    GSZ gsz5 = new GSZ();
                    gsz5.A00 = 83;
                    gsz5.A05(EnumC34131dQ.A2t);
                    gsz5.A06(strA0t2);
                    gsz5.A07(strA0t2);
                    arrayListA0u.add(C34420GQm.A00(gsz5, "cc_long_press_mark_unread"));
                }
                while (arrayListA0u.size() < A00()) {
                    arrayListA0u.add(null);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.C4ZL
    public void CEk(int i) {
        long j;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "onMenuItemSelected");
        try {
            if (i == 1) {
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.archivemenuitem.ArchiveMenuItemImplementation", "onMenuItemSelected");
                    try {
                        try {
                            ThreadSummary threadSummary = this.A08;
                            ArchiveMenuItemImplementation.A01(this.A01, this.A03, this.A04, this.A07, threadSummary);
                            C18P.A18(c1ye);
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
            } else if (i != 35) {
                try {
                    try {
                        if (i == 70) {
                            if (A04()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.unbumpcommunitycontainermenuitem.UnbumpCommunityContainerMenuItemImplementation", "onMenuItemSelected");
                                UnbumpCommunityContainerMenuItemImplementation unbumpCommunityContainerMenuItemImplementation = this.A0G;
                                C272118f.A01(83024);
                                FbUserSession fbUserSession = unbumpCommunityContainerMenuItemImplementation.A01;
                                C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(fbUserSession, 65699);
                                long jA08 = ECF.A08(unbumpCommunityContainerMenuItemImplementation.A02);
                                c52742Wq.A07(jA08);
                                C30394ELd.A00(EnumC81693qi.A0z, fbUserSession, jA08);
                            }
                        } else if (i == 64) {
                            if (A03()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.mutecommunitymenuitem.MuteCommunityMenuItemImplementation", "onMenuItemSelected");
                                this.A0F.A00();
                            }
                        } else if (i == 65) {
                            if (A05()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.unmutecommunitymenuitem.UnmuteCommunityMenuItemImplementation", "onMenuItemSelected");
                                UnmuteCommunityMenuItemImplementation unmuteCommunityMenuItemImplementation = this.A0H;
                                long jA082 = ECF.A08(unmuteCommunityMenuItemImplementation.A03);
                                ((GDW) C273418w.A0D(unmuteCommunityMenuItemImplementation.A02)).A01(unmuteCommunityMenuItemImplementation.A00, unmuteCommunityMenuItemImplementation.A01, jA082);
                            }
                        } else if (i == 82) {
                            if (A01()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityreadmenuitem.MarkCommunityReadMenuItemImplementation", "onMenuItemSelected");
                                this.A0D.A00();
                            }
                        } else if (i == 83 && A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communitycontainers.menuitems.markcommunityunreadmenuitem.MarkCommunityUnreadMenuItemImplementation", "onMenuItemSelected");
                            MarkCommunityUnreadMenuItemImplementation markCommunityUnreadMenuItemImplementation = this.A0E;
                            ((C52742Wq) AbstractC29061Hl.A04(markCommunityUnreadMenuItemImplementation.A00, markCommunityUnreadMenuItemImplementation.A01, 65699)).A06(ECF.A08(markCommunityUnreadMenuItemImplementation.A02));
                        }
                        C18P.A18(c1ye);
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            } else if (A07()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.threadlist.threaditemmenu.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation", "onMenuItemSelected");
                try {
                    try {
                        ThreadSummary threadSummary2 = this.A08;
                        UnarchiveMenuItemImplementation.A01(this.A01, this.A03, this.A04, threadSummary2);
                        C18P.A18(c1ye);
                    } catch (Exception e3) {
                        throw e3;
                    }
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
