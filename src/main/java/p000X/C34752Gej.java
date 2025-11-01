package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.groups.plugins.core.addmembersmenuitem.AddMembersMenuItemImplementation;
import com.facebook.messaging.groups.plugins.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.integrity.frx.plugins.platformreport.platformreportmenuitem.PlatformReportMenuItemImplementation;
import com.facebook.messaging.marketplace.plugins.folder.hidemenuitem.HideMarketplaceFolderMenuItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.plugins.platypustoggle.platypustoggleinboxmenuitem.PlatypusToggleInboxMenuItem;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.menuitem.SpamMoveThreadMenuItem;
import com.facebook.messaging.notify.plugins.mute.mutemenuitem.MuteMenuItemImplementation;
import com.facebook.messaging.notify.plugins.mute.unmutemenuitem.UnmuteMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.archivemenuitem.ArchiveMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.deletemenuitem.DeleteMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.markreadmenuitem.MarkReadMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.markunreadmenuitem.MarkUnreadMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.pinmenuitem.PinMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.reddeletemenuitem.RedDeleteMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.unpinmenuitem.UnpinMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.messenger.leavemenuitem.LeaveMenuItemImplementation;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.messenger.redleavemenuitem.RedLeaveMenuItemImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockmessagesmenuitem.BlockMessagesMenuItemImplementation;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.ignoregroupmenuitem.IgnoreGroupMenuItemImplementation;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.ignoremenuitem.IgnoreMessagesMenuItemImplementation;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadmenuitem.RestrictThreadMenuItem;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.hidemenuitem.HideMessageRequestFolderMenuItem;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gej */
/* loaded from: classes7.dex */
public final class C34752Gej implements C4ZL {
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
    public AddMembersMenuItemImplementation A0D;
    public CreateGroupWithMenuItemImplementation A0E;
    public PlatypusToggleInboxMenuItem A0F;
    public DeleteMenuItemImplementation A0G;
    public PinMenuItemImplementation A0H;
    public UnpinMenuItemImplementation A0I;
    public LeaveMenuItemImplementation A0J;
    public BlockMessagesMenuItemImplementation A0K;
    public IgnoreGroupMenuItemImplementation A0L;
    public IgnoreMessagesMenuItemImplementation A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public Object A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public Object A0i;
    public Object A0j;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A0D() ? 1 : 0);
            int i3 = A1N;
            if (A0F()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A09()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0G()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A03()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A0A()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0K()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A01()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A0H()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A07()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A08()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A02()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0B()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A0C()) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (A06()) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (A0M()) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (A0L()) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (A0J()) {
                i19 = i18 + 1;
            }
            int i20 = i19;
            if (A05()) {
                i20 = i19 + 1;
            }
            int i21 = i20;
            if (A0N()) {
                i21 = i20 + 1;
            }
            int i22 = i21;
            if (A04()) {
                i22 = i21 + 1;
            }
            int i23 = i22;
            if (A0I()) {
                i23 = i22 + 1;
            }
            int i24 = i23;
            if (A0E()) {
                i24 = i23 + 1;
            }
            this.A00 = i24;
            i2 = i24;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:45:0x0033, B:47:0x003f, B:46:0x003d, B:41:0x0021), top: B:59:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.groups.core.addmembersmenuitem.AddMembersMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC33100Fjw.A00(this.A08, this.A0C)) {
                            this.A0D = new AddMembersMenuItemImplementation(fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0N = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:48:0x0027, B:50:0x0034, B:52:0x003c, B:55:0x0055, B:57:0x0061, B:53:0x004d, B:56:0x005f, B:46:0x0021), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.groups.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        User user = this.A0B;
                        Capabilities capabilities = this.A0C;
                        ThreadSummary threadSummary = this.A08;
                        C18Q.A0W(capabilities, threadSummary, this.A04);
                        if (user == null) {
                            obj = C1Y5.A03;
                            this.A0O = obj;
                        } else {
                            if (threadSummary.A0i.A12() ? C18N.A1X(ECF.A0w(148148), 72341027519863151L) : capabilities.A00(35)) {
                                this.A0E = new CreateGroupWithMenuItemImplementation();
                                obj = C1Y5.A02;
                            }
                            this.A0O = obj;
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x0037 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:57:0x003a, B:59:0x0044, B:60:0x0046, B:56:0x0037, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.integrity.frx.platformreport.platformreportmenuitem.PlatformReportMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.integrity.frx.plugins.platformreport.IntegrityFrxPlatformreportKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33586Fs4.A00 != i || (bool = AbstractC33586Fs4.A01) == null) ? AbstractC33586Fs4.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = PlatformReportMenuItemImplementation.A01(this.A04, this.A08) ? C1Y5.A02 : C1Y5.A03;
                        this.A0P = obj;
                    }
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.marketplace.folder.hidemenuitem.HideMarketplaceFolderMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.marketplace.plugins.folder.MarketplaceFolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC78503kn.A00 != i || (bool = AbstractC78503kn.A01) == null) ? AbstractC78503kn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A0Q = (zA00 && HideMarketplaceFolderMenuItem.A01(this.A08, this.A0A)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0073 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #0 {Exception -> 0x0078, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:54:0x003a, B:56:0x0053, B:58:0x0075, B:57:0x0073, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:70:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC93724aA.A00(71);
            c1ye.A02("messaging.msys.thread.platypustoggle.platypustoggleinboxmenuitem.PlatypusToggleInboxMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1282662e.A00 != i || (bool = AbstractC1282662e.A01) == null) ? AbstractC1282662e.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        C24750yX.A0G(threadSummary, 0);
                        if (((GCC) C272118f.A01(100596)).A01(AbstractC22352AkD.A0b(threadSummary))) {
                            FbUserSession fbUserSession = this.A04;
                            Context context = this.A01;
                            C24750yX.A0H(fbUserSession, 1, context);
                            PlatypusToggleInboxMenuItem platypusToggleInboxMenuItem = new PlatypusToggleInboxMenuItem();
                            platypusToggleInboxMenuItem.A01 = fbUserSession;
                            platypusToggleInboxMenuItem.A00 = context;
                            platypusToggleInboxMenuItem.A03 = threadSummary;
                            platypusToggleInboxMenuItem.A02 = C273518x.A00(100596);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0F = platypusToggleInboxMenuItem;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0R = obj;
                    }
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x003b A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:43:0x0016, B:45:0x001a, B:47:0x0020, B:57:0x003e, B:59:0x004a, B:60:0x004c, B:56:0x003b, B:48:0x0025, B:50:0x002b, B:52:0x002f, B:53:0x0034), top: B:72:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC93724aA.A00(72);
            c1ye.A02("messaging.nativepagereply.spam.spamfolder.menuitem.SpamMoveThreadMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140116h4.A00 != i || (bool = AbstractC140116h4.A01) == null) ? AbstractC140116h4.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        C24750yX.A0G(threadSummary, 0);
                        Object obj = threadSummary.A0c == EnumC28011By.A0T ? C1Y5.A02 : C1Y5.A03;
                        this.A0S = obj;
                    }
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x003c, all -> 0x0042, TryCatch #1 {Exception -> 0x003c, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0037, B:49:0x0039, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.notify.mute.mutemenuitem.MuteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mute.NotifyMuteKillSwitch")) == null) ? ECJ.A1Y(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = MuteMenuItemImplementation.A01(this.A04, this.A08, this.A0C) ? C1Y5.A02 : C1Y5.A03;
                        this.A0T = obj;
                    }
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x003a, all -> 0x0040, TryCatch #1 {Exception -> 0x003a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0035, B:49:0x0037, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.notify.mute.unmutemenuitem.UnmuteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mute.NotifyMuteKillSwitch")) == null) ? ECJ.A1Y(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = UnmuteMenuItemImplementation.A01(this.A04, this.A08) ? C1Y5.A02 : C1Y5.A03;
                        this.A0U = obj;
                    }
                } catch (Exception e) {
                    this.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0U != C1Y5.A03;
    }

    private boolean A09() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0V == null) {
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
                    this.A0V = (zA00 && ArchiveMenuItemImplementation.A02(this.A04, this.A08)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0V != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0044, B:59:0x005a, B:61:0x0061, B:60:0x005f, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.core.deletemenuitem.DeleteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.core.ThreadlistThreaditemmenuCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsX.A00 != i || (bool = FsX.A01) == null) ? FsX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        Capabilities capabilities = this.A0C;
                        EnumC35341fo enumC35341fo = this.A0A;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC33394Fon.A00(fbUserSession, threadSummary, enumC35341fo, capabilities)) {
                            C24750yX.A0G(fbUserSession, 1);
                            DeleteMenuItemImplementation deleteMenuItemImplementation = new DeleteMenuItemImplementation();
                            deleteMenuItemImplementation.A00 = fbUserSession;
                            deleteMenuItemImplementation.A01 = C273318u.A00(148030);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = deleteMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0W = obj;
                    }
                } catch (Exception e) {
                    this.A0W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0W != C1Y5.A03;
    }

    private boolean A0B() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.core.markreadmenuitem.MarkReadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.core.ThreadlistThreaditemmenuCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsX.A00 != i || (bool = FsX.A01) == null) ? FsX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A0X = (zA00 && MarkReadMenuItemImplementation.A01(this.A01, this.A04, this.A08)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0X != C1Y5.A03;
    }

    private boolean A0C() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.core.markunreadmenuitem.MarkUnreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.core.ThreadlistThreaditemmenuCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsX.A00 != i || (bool = FsX.A01) == null) ? FsX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A0Y = (zA00 && MarkUnreadMenuItemImplementation.A00(this.A04, this.A08)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0042, B:59:0x0053, B:61:0x005a, B:60:0x0058, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.core.pinmenuitem.PinMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.core.ThreadlistThreaditemmenuCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsX.A00 != i || (bool = FsX.A01) == null) ? FsX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A04;
                        ThreadSummary threadSummary = this.A08;
                        EnumC35341fo enumC35341fo = this.A0A;
                        if (AbstractC33395Fop.A00(fbUserSession, threadSummary, enumC35341fo)) {
                            Context context = this.A01;
                            C24750yX.A0H(context, 1, enumC35341fo);
                            PinMenuItemImplementation pinMenuItemImplementation = new PinMenuItemImplementation();
                            pinMenuItemImplementation.A00 = context;
                            pinMenuItemImplementation.A01 = enumC35341fo;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = pinMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0Z = obj;
                    }
                } catch (Exception e) {
                    this.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Z != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0037 A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:56:0x003a, B:58:0x0048, B:59:0x004a, B:55:0x0037, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0E() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.core.reddeletemenuitem.RedDeleteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.core.ThreadlistThreaditemmenuCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsX.A00 != i || (bool = FsX.A01) == null) ? FsX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = RedDeleteMenuItemImplementation.A03(this.A04, this.A08, this.A0A, this.A0C) ? C1Y5.A02 : C1Y5.A03;
                        this.A0a = obj;
                    }
                } catch (Exception e) {
                    this.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0a != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0042, B:59:0x0053, B:61:0x005a, B:60:0x0058, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.core.unpinmenuitem.UnpinMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.core.ThreadlistThreaditemmenuCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsX.A00 != i || (bool = FsX.A01) == null) ? FsX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A04;
                        ThreadSummary threadSummary = this.A08;
                        EnumC35341fo enumC35341fo = this.A0A;
                        if (AbstractC33396Foq.A00(fbUserSession, threadSummary, enumC35341fo)) {
                            Context context = this.A01;
                            C24750yX.A0H(context, 1, enumC35341fo);
                            UnpinMenuItemImplementation unpinMenuItemImplementation = new UnpinMenuItemImplementation();
                            unpinMenuItemImplementation.A00 = context;
                            unpinMenuItemImplementation.A01 = enumC35341fo;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = unpinMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0b = obj;
                    }
                } catch (Exception e) {
                    this.A0b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0b != C1Y5.A03;
    }

    private boolean A0G() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0c == null) {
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
                    this.A0c = (zA00 && UnarchiveMenuItemImplementation.A02(this.A04, this.A08, this.A0A)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0c = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0c != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0044, B:59:0x005a, B:61:0x0061, B:60:0x005f, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0H() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.messenger.leavemenuitem.LeaveMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.messenger.ThreadlistThreaditemmenuMessengerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33614FsZ.A00 != i || (bool = AbstractC33614FsZ.A01) == null) ? AbstractC33614FsZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        Capabilities capabilities = this.A0C;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC33397For.A00(fbUserSession, threadSummary, capabilities)) {
                            C18P.A1I(fbUserSession, context);
                            LeaveMenuItemImplementation leaveMenuItemImplementation = new LeaveMenuItemImplementation();
                            leaveMenuItemImplementation.A00 = fbUserSession;
                            leaveMenuItemImplementation.A01 = C273318u.A01(context, 100157);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = leaveMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0d = obj;
                    }
                } catch (Exception e) {
                    this.A0d = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0d != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0037 A[Catch: Exception -> 0x004b, all -> 0x0051, TryCatch #1 {Exception -> 0x004b, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:56:0x003a, B:58:0x0046, B:59:0x0048, B:55:0x0037, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0I() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.threadlist.threaditemmenu.messenger.redleavemenuitem.RedLeaveMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadlist.threaditemmenu.plugins.messenger.ThreadlistThreaditemmenuMessengerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33614FsZ.A00 != i || (bool = AbstractC33614FsZ.A01) == null) ? AbstractC33614FsZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = RedLeaveMenuItemImplementation.A02(this.A04, this.A08, this.A0C) ? C1Y5.A02 : C1Y5.A03;
                        this.A0e = obj;
                    }
                } catch (Exception e) {
                    this.A0e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0e != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0055 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:38:0x0015, B:40:0x0019, B:42:0x001f, B:45:0x002a, B:47:0x0038, B:49:0x0050, B:51:0x0057, B:50:0x0055, B:43:0x0024), top: B:63:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0J() {
        Object obj;
        Boolean boolBZU;
        if (this.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.blockmessagesmenuitem.BlockMessagesMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A08;
                        Capabilities capabilities = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC33423FpO.A00(context, fbUserSession, threadSummary, capabilities)) {
                            C18P.A1I(context, fbUserSession);
                            BlockMessagesMenuItemImplementation blockMessagesMenuItemImplementation = new BlockMessagesMenuItemImplementation();
                            blockMessagesMenuItemImplementation.A00 = context;
                            blockMessagesMenuItemImplementation.A01 = fbUserSession;
                            blockMessagesMenuItemImplementation.A02 = C273318u.A01(context, 99573);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = blockMessagesMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0f = obj;
                    }
                } catch (Exception e) {
                    this.A0f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0f != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:39:0x0015, B:41:0x0019, B:43:0x001f, B:46:0x002a, B:48:0x0036, B:50:0x004c, B:52:0x0053, B:51:0x0051, B:44:0x0024), top: B:64:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0K() {
        Object obj;
        Boolean boolBZU;
        if (this.A0g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(5);
            c1ye.A02("messaging.wellbeing.selfremediation.ignore.core.ignoregroupmenuitem.IgnoreGroupMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1X(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0C;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC33441Fpg.A00(fbUserSession, threadSummary, capabilities)) {
                            C24750yX.A0G(fbUserSession, 1);
                            IgnoreGroupMenuItemImplementation ignoreGroupMenuItemImplementation = new IgnoreGroupMenuItemImplementation();
                            ignoreGroupMenuItemImplementation.A00 = fbUserSession;
                            ignoreGroupMenuItemImplementation.A01 = C273318u.A00(100147);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0L = ignoreGroupMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0g = obj;
                    }
                } catch (Exception e) {
                    this.A0g = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0g != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:39:0x0015, B:41:0x0019, B:43:0x001f, B:46:0x002a, B:48:0x0036, B:50:0x004c, B:52:0x0053, B:51:0x0051, B:44:0x0024), top: B:64:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0L() {
        Object obj;
        Boolean boolBZU;
        if (this.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(5);
            c1ye.A02("messaging.wellbeing.selfremediation.ignore.core.ignoremenuitem.IgnoreMessagesMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1X(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0C;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC33442Fph.A00(fbUserSession, threadSummary, capabilities)) {
                            C24750yX.A0G(fbUserSession, 1);
                            IgnoreMessagesMenuItemImplementation ignoreMessagesMenuItemImplementation = new IgnoreMessagesMenuItemImplementation();
                            ignoreMessagesMenuItemImplementation.A00 = fbUserSession;
                            ignoreMessagesMenuItemImplementation.A01 = C273318u.A00(100147);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = ignoreMessagesMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0h = obj;
                    }
                } catch (Exception e) {
                    this.A0h = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0h != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0038 A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:41:0x0015, B:43:0x0019, B:45:0x001f, B:53:0x003b, B:55:0x0049, B:56:0x004b, B:52:0x0038, B:46:0x0024, B:48:0x002c, B:49:0x0031), top: B:68:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0M() {
        boolean zBooleanValue;
        Boolean boolBZU;
        if (this.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(7);
            c1ye.A02("messaging.wellbeing.selfremediation.restrict.threadmenuitem.RestrictThreadMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC182678il.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182678il.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Object obj = RestrictThreadMenuItem.A02(this.A01, this.A04, this.A0B, this.A0C) ? C1Y5.A02 : C1Y5.A03;
                        this.A0i = obj;
                    }
                } catch (Exception e) {
                    this.A0i = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0i != C1Y5.A03;
    }

    private boolean A0N() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.hidemenuitem.HideMessageRequestFolderMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.WellbeingUnknowncontactMessagerequestsInboxfolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC77753jL.A00 != i || (bool = AbstractC77753jL.A01) == null) ? AbstractC77753jL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A0j = (zA00 && HideMessageRequestFolderMenuItem.A01(this.A08, this.A0A)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0j = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0j != C1Y5.A03;
    }

    @Override // p000X.C4ZL
    public void AOk() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "dismissDialogs");
        try {
            if (A07()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.notify.mute.mutemenuitem.MuteMenuItemImplementation", "dismissDialogs");
                try {
                    try {
                        Context context = this.A01;
                        C24750yX.A0G(context, 1);
                        MuteNotificationsDialogFragment muteNotificationsDialogFragment = ((GBQ) AbstractC272018e.A07(context, 100642)).A08;
                        if (muteNotificationsDialogFragment != null) {
                            muteNotificationsDialogFragment.A0z();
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

    /* JADX WARN: Removed duplicated region for block: B:234:0x0139 A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0172 A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01ab A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x01cd A[Catch: all -> 0x03af, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01d3 A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0208 A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x023d A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0257 A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0273 A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0299 A[Catch: all -> 0x03af, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x029f A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x02cb A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x02e5 A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x031a A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x034f A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x036b A[Catch: all -> 0x03af, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x03a7 A[Catch: all -> 0x03af, LOOP:0: B:328:0x039d->B:330:0x03a7, LOOP_END, TRY_LEAVE, TryCatch #10 {all -> 0x03af, blocks: (B:181:0x000e, B:183:0x001c, B:185:0x002d, B:320:0x0382, B:325:0x0393, B:326:0x0399, B:186:0x0030, B:188:0x0036, B:190:0x0047, B:191:0x004a, B:193:0x0050, B:195:0x0063, B:196:0x0066, B:198:0x006c, B:200:0x007d, B:201:0x0080, B:203:0x0086, B:205:0x00b2, B:206:0x00b5, B:208:0x00bb, B:210:0x00ce, B:211:0x00d1, B:213:0x00d7, B:215:0x00ea, B:216:0x00ed, B:218:0x00f3, B:220:0x0106, B:221:0x0109, B:223:0x010f, B:231:0x0130, B:228:0x0126, B:232:0x0133, B:234:0x0139, B:236:0x0169, B:237:0x016c, B:239:0x0172, B:241:0x01a2, B:242:0x01a5, B:244:0x01ab, B:250:0x01ca, B:323:0x038b, B:251:0x01cd, B:253:0x01d3, B:255:0x01ff, B:256:0x0202, B:258:0x0208, B:260:0x0234, B:261:0x0237, B:263:0x023d, B:265:0x024e, B:266:0x0251, B:268:0x0257, B:270:0x026a, B:271:0x026d, B:273:0x0273, B:281:0x0296, B:278:0x028c, B:282:0x0299, B:284:0x029f, B:292:0x02c2, B:289:0x02b8, B:293:0x02c5, B:295:0x02cb, B:297:0x02dc, B:298:0x02df, B:300:0x02e5, B:302:0x0311, B:303:0x0314, B:305:0x031a, B:307:0x0346, B:308:0x0349, B:310:0x034f, B:312:0x0362, B:313:0x0365, B:315:0x036b, B:327:0x039a, B:328:0x039d, B:330:0x03a7, B:184:0x0024, B:318:0x0380, B:189:0x003e, B:194:0x0058, B:199:0x0074, B:204:0x008e, B:209:0x00c3, B:214:0x00df, B:219:0x00fb, B:235:0x0141, B:240:0x017a, B:254:0x01db, B:259:0x0210, B:264:0x0245, B:269:0x025f, B:296:0x02d3, B:301:0x02ed, B:306:0x0322, B:311:0x0357, B:316:0x0373, B:224:0x0117, B:226:0x0124, B:285:0x02a7, B:287:0x02b6, B:245:0x01b3, B:247:0x01c6, B:274:0x027b, B:276:0x028a), top: B:348:0x000e, inners: #0, #2, #3, #5, #7 }] */
    @Override // p000X.C4ZL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList Ayz() {
        long j;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "getMenuItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            try {
                if (A0D()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.pinmenuitem.PinMenuItemImplementation", "getMenuItem");
                    try {
                        arrayListA0u.add(this.A0H.A00());
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A0F()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.unpinmenuitem.UnpinMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0I.A00());
                    C18P.A18(c1ye);
                }
                if (A09()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.archivemenuitem.ArchiveMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(ArchiveMenuItemImplementation.A00(this.A01, this.A04));
                    C18P.A18(c1ye);
                }
                if (A0G()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(UnarchiveMenuItemImplementation.A00(this.A01));
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.integrity.frx.platformreport.platformreportmenuitem.PlatformReportMenuItemImplementation", "getMenuItem");
                    Context context = this.A01;
                    GSZ gszA00 = GSZ.A00(context);
                    gszA00.A00 = 15;
                    gszA00.A05(EnumC34131dQ.A1h);
                    GSZ.A02(context, gszA00, 2132034120);
                    GSZ.A01(context, gszA00, 2132034119);
                    arrayListA0u.add(C34420GQm.A00(gszA00, "platform report"));
                    C18P.A18(c1ye);
                }
                if (A0A()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.deletemenuitem.DeleteMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0G.A01(this.A01));
                    C18P.A18(c1ye);
                }
                if (A0K()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoregroupmenuitem.IgnoreGroupMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0L.A00(this.A01));
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.groups.core.addmembersmenuitem.AddMembersMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0D.A00(this.A01));
                    C18P.A18(c1ye);
                }
                if (A0H()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.messenger.leavemenuitem.LeaveMenuItemImplementation", "getMenuItem");
                    try {
                        try {
                            arrayListA0u.add(LeaveMenuItemImplementation.A00(this.A01, this.A08));
                            C18P.A18(c1ye);
                            if (A07()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.notify.mute.mutemenuitem.MuteMenuItemImplementation", "getMenuItem");
                                Context context2 = this.A01;
                                C24750yX.A0G(context2, 0);
                                C273318u.A05(context2, 100642);
                                GSZ gsz = new GSZ();
                                gsz.A00 = 3;
                                gsz.A05(EnumC34131dQ.A15);
                                GSZ.A03(context2, gsz, 2132025685);
                                arrayListA0u.add(C34420GQm.A00(gsz, "mute"));
                                C18P.A18(c1ye);
                            }
                            if (A08()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.notify.mute.unmutemenuitem.UnmuteMenuItemImplementation", "getMenuItem");
                                Context context3 = this.A01;
                                C24750yX.A0G(context3, 1);
                                C273318u.A05(context3, 100643);
                                GSZ gsz2 = new GSZ();
                                gsz2.A00 = 7;
                                gsz2.A05(EnumC34131dQ.A14);
                                GSZ.A03(context3, gsz2, 2132025691);
                                arrayListA0u.add(C34420GQm.A00(gsz2, "unmute"));
                                C18P.A18(c1ye);
                            }
                            if (A02()) {
                                if (A0B()) {
                                }
                                if (A0C()) {
                                }
                                if (A06()) {
                                }
                                if (A0M()) {
                                }
                                if (A0L()) {
                                }
                            } else {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation", "getMenuItem");
                                try {
                                    try {
                                        CreateGroupWithMenuItemImplementation createGroupWithMenuItemImplementation = this.A0E;
                                        Context context4 = this.A01;
                                        User user = this.A0B;
                                        arrayListA0u.add(createGroupWithMenuItemImplementation.A00(context4, this.A04, this.A08, user));
                                        C18P.A18(c1ye);
                                        if (A0B()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.threaditemmenu.core.markreadmenuitem.MarkReadMenuItemImplementation", "getMenuItem");
                                            Context context5 = this.A01;
                                            GSZ gszA002 = GSZ.A00(context5);
                                            gszA002.A00 = 8;
                                            gszA002.A05(EnumC34131dQ.A2v);
                                            GSZ.A02(context5, gszA002, 2132034114);
                                            GSZ.A01(context5, gszA002, 2132034116);
                                            arrayListA0u.add(C34420GQm.A00(gszA002, "mark read"));
                                            C18P.A18(c1ye);
                                        }
                                        if (A0C()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.threaditemmenu.core.markunreadmenuitem.MarkUnreadMenuItemImplementation", "getMenuItem");
                                            Context context6 = this.A01;
                                            GSZ gszA003 = GSZ.A00(context6);
                                            gszA003.A00 = 9;
                                            gszA003.A05(EnumC34131dQ.A2u);
                                            GSZ.A02(context6, gszA003, 2132034117);
                                            GSZ.A01(context6, gszA003, 2132034118);
                                            arrayListA0u.add(C34420GQm.A00(gszA003, "mark unread"));
                                            C18P.A18(c1ye);
                                        }
                                        if (A06()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.spam.spamfolder.menuitem.SpamMoveThreadMenuItem", "getMenuItem");
                                            arrayListA0u.add(SpamMoveThreadMenuItem.A00(this.A01));
                                            C18P.A18(c1ye);
                                        }
                                        if (A0M()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.restrict.threadmenuitem.RestrictThreadMenuItem", "getMenuItem");
                                            arrayListA0u.add(RestrictThreadMenuItem.A00(this.A01, this.A0B));
                                            C18P.A18(c1ye);
                                        }
                                        if (A0L()) {
                                            if (A0J()) {
                                            }
                                            if (A05()) {
                                            }
                                            if (A0N()) {
                                            }
                                            if (A04()) {
                                            }
                                            if (A0I()) {
                                            }
                                            if (A0E()) {
                                            }
                                            while (arrayListA0u.size() < A00()) {
                                            }
                                            return arrayListA0u;
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoremenuitem.IgnoreMessagesMenuItemImplementation", "getMenuItem");
                                        try {
                                            try {
                                                ThreadSummary threadSummary = this.A08;
                                                arrayListA0u.add(IgnoreMessagesMenuItemImplementation.A00(this.A01, this.A04, threadSummary));
                                                C18P.A18(c1ye);
                                                if (A0J()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockmessagesmenuitem.BlockMessagesMenuItemImplementation", "getMenuItem");
                                                    try {
                                                        try {
                                                            arrayListA0u.add(this.A0K.A00(this.A08, this.A0B));
                                                            C18P.A18(c1ye);
                                                        } catch (Exception e2) {
                                                            throw e2;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                if (A05()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.msys.thread.platypustoggle.platypustoggleinboxmenuitem.PlatypusToggleInboxMenuItem", "getMenuItem");
                                                    arrayListA0u.add(this.A0F.A00());
                                                    C18P.A18(c1ye);
                                                }
                                                if (A0N()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.hidemenuitem.HideMessageRequestFolderMenuItem", "getMenuItem");
                                                    Context context7 = this.A01;
                                                    GSZ gszA004 = GSZ.A00(context7);
                                                    gszA004.A00 = 63;
                                                    gszA004.A05(EnumC34131dQ.A31);
                                                    GSZ.A02(context7, gszA004, 2132034088);
                                                    GSZ.A01(context7, gszA004, 2132034089);
                                                    arrayListA0u.add(C34420GQm.A00(gszA004, "hide_message_request"));
                                                    C18P.A18(c1ye);
                                                }
                                                if (A04()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.marketplace.folder.hidemenuitem.HideMarketplaceFolderMenuItem", "getMenuItem");
                                                    Context context8 = this.A01;
                                                    GSZ gszA005 = GSZ.A00(context8);
                                                    gszA005.A00 = 79;
                                                    gszA005.A05(EnumC34131dQ.A31);
                                                    GSZ.A02(context8, gszA005, 2132034091);
                                                    GSZ.A01(context8, gszA005, 2132034090);
                                                    arrayListA0u.add(C34420GQm.A00(gszA005, "hide_marketplace_folder"));
                                                    C18P.A18(c1ye);
                                                }
                                                if (A0I()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.threadlist.threaditemmenu.messenger.redleavemenuitem.RedLeaveMenuItemImplementation", "getMenuItem");
                                                    arrayListA0u.add(RedLeaveMenuItemImplementation.A00(this.A01, this.A08));
                                                    C18P.A18(c1ye);
                                                }
                                                if (A0E()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.threadlist.threaditemmenu.core.reddeletemenuitem.RedDeleteMenuItemImplementation", "getMenuItem");
                                                    arrayListA0u.add(RedDeleteMenuItemImplementation.A00(this.A01, this.A04));
                                                    C18P.A18(c1ye);
                                                }
                                                while (arrayListA0u.size() < A00()) {
                                                    arrayListA0u.add(null);
                                                }
                                                return arrayListA0u;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e3) {
                                            throw e3;
                                        }
                                    } catch (Exception e4) {
                                        throw e4;
                                    }
                                } finally {
                                    th = th;
                                    if (!zA0F) {
                                    }
                                }
                            }
                        } catch (Exception e5) {
                            throw e5;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                } else {
                    if (A07()) {
                    }
                    if (A08()) {
                    }
                    if (A02()) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
            C0CT.A00(j, 820237276);
            throw th;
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
            try {
                try {
                    if (i == 40) {
                        if (A0D()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadlist.threaditemmenu.core.pinmenuitem.PinMenuItemImplementation", "onMenuItemSelected");
                            this.A0H.A01(this.A04, this.A07, this.A08);
                        }
                    }
                    if (i == 41) {
                        if (A0F()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadlist.threaditemmenu.core.unpinmenuitem.UnpinMenuItemImplementation", "onMenuItemSelected");
                            this.A0I.A01(this.A04, this.A07, this.A08);
                        }
                    }
                    try {
                        try {
                            if (i == 1) {
                                if (A09()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadlist.threaditemmenu.core.archivemenuitem.ArchiveMenuItemImplementation", "onMenuItemSelected");
                                    ThreadSummary threadSummary = this.A08;
                                    ArchiveMenuItemImplementation.A01(this.A01, this.A03, this.A04, this.A07, threadSummary);
                                }
                            }
                            if (i == 35) {
                                if (A0G()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadlist.threaditemmenu.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation", "onMenuItemSelected");
                                    ThreadSummary threadSummary2 = this.A08;
                                    UnarchiveMenuItemImplementation.A01(this.A01, this.A03, this.A04, threadSummary2);
                                }
                            }
                            if (i == 15) {
                                if (A03()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.integrity.frx.platformreport.platformreportmenuitem.PlatformReportMenuItemImplementation", "onMenuItemSelected");
                                    ThreadSummary threadSummary3 = this.A08;
                                    User user = this.A0B;
                                    PlatformReportMenuItemImplementation.A00(this.A01, this.A03, this.A04, threadSummary3, user);
                                }
                            }
                            if (i == 33) {
                                if (A0A()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadlist.threaditemmenu.core.deletemenuitem.DeleteMenuItemImplementation", "onMenuItemSelected");
                                    DeleteMenuItemImplementation deleteMenuItemImplementation = this.A0G;
                                    Context context = this.A01;
                                    ThreadSummary threadSummary4 = this.A08;
                                    deleteMenuItemImplementation.A02(context, this.A03, this.A04, this.A05, threadSummary4, this.A0A);
                                }
                            }
                            try {
                                try {
                                    if (i == 22) {
                                        if (A0K()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoregroupmenuitem.IgnoreGroupMenuItemImplementation", "onMenuItemSelected");
                                            this.A0L.A01(this.A03, this.A08);
                                        }
                                    }
                                    if (i == 36) {
                                        if (A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.groups.core.addmembersmenuitem.AddMembersMenuItemImplementation", "onMenuItemSelected");
                                            AddMembersMenuItemImplementation addMembersMenuItemImplementation = this.A0D;
                                            ThreadSummary threadSummary5 = this.A08;
                                            addMembersMenuItemImplementation.A01(this.A01, this.A02, threadSummary5);
                                        }
                                    }
                                    if (i == 4) {
                                        if (A0H()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.threaditemmenu.messenger.leavemenuitem.LeaveMenuItemImplementation", "onMenuItemSelected");
                                            this.A0J.A01(this.A01, this.A03, this.A04, this.A08);
                                        }
                                    }
                                    if (i == 3) {
                                        if (A07()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.notify.mute.mutemenuitem.MuteMenuItemImplementation", "onMenuItemSelected");
                                            C0X0 c0x0 = this.A03;
                                            ThreadSummary threadSummary6 = this.A08;
                                            MuteMenuItemImplementation.A00(this.A01, c0x0, this.A04, this.A07, threadSummary6);
                                        }
                                    }
                                    if (i == 7) {
                                        if (A08()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.notify.mute.unmutemenuitem.UnmuteMenuItemImplementation", "onMenuItemSelected");
                                            ThreadSummary threadSummary7 = this.A08;
                                            UnmuteMenuItemImplementation.A00(this.A01, this.A03, this.A04, this.A07, threadSummary7);
                                        }
                                    }
                                    if (i == 38) {
                                        if (A02()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.groups.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation", "onMenuItemSelected");
                                            CreateGroupWithMenuItemImplementation createGroupWithMenuItemImplementation = this.A0E;
                                            Context context2 = this.A01;
                                            User user2 = this.A0B;
                                            createGroupWithMenuItemImplementation.A01(context2, this.A04, this.A08, user2);
                                        }
                                    }
                                    if (i == 8) {
                                        if (A0B()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.threaditemmenu.core.markreadmenuitem.MarkReadMenuItemImplementation", "onMenuItemSelected");
                                            MarkReadMenuItemImplementation.A00(this.A01, this.A03, this.A04, this.A08);
                                        }
                                    }
                                    if (i == 9) {
                                        if (A0C()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.threaditemmenu.core.markunreadmenuitem.MarkUnreadMenuItemImplementation", "onMenuItemSelected");
                                            ThreadSummary threadSummary8 = this.A08;
                                            FbUserSession fbUserSession = this.A04;
                                            boolean zA0Q = C24750yX.A0Q(0, threadSummary8, fbUserSession);
                                            C117575fp c117575fp = (C117575fp) C1C7.A05(fbUserSession, 49297);
                                            c117575fp.A03.get();
                                            C117575fp.A01(threadSummary8, c117575fp, false, zA0Q);
                                        }
                                    }
                                    if (i == 75) {
                                        if (A06()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.spam.spamfolder.menuitem.SpamMoveThreadMenuItem", "onMenuItemSelected");
                                            SpamMoveThreadMenuItem.A01(this.A01, this.A03, this.A04, this.A08);
                                        }
                                    }
                                    if (i == 39) {
                                        if (A0M()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.restrict.threadmenuitem.RestrictThreadMenuItem", "onMenuItemSelected");
                                            RestrictThreadMenuItem.A01(this.A01, this.A03, this.A04, this.A08, this.A0B);
                                        }
                                    }
                                    if (i == 20) {
                                        if (A0L()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoremenuitem.IgnoreMessagesMenuItemImplementation", "onMenuItemSelected");
                                            this.A0M.A01(this.A03, this.A08);
                                        }
                                    } else if (i != 10) {
                                        try {
                                            try {
                                                if (i == 47) {
                                                    if (A05()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.thread.platypustoggle.platypustoggleinboxmenuitem.PlatypusToggleInboxMenuItem", "onMenuItemSelected");
                                                        PlatypusToggleInboxMenuItem platypusToggleInboxMenuItem = this.A0F;
                                                        ((GCC) C273418w.A0D(platypusToggleInboxMenuItem.A02)).A00(platypusToggleInboxMenuItem.A00, AbstractC22352AkD.A0b(platypusToggleInboxMenuItem.A03), false);
                                                    }
                                                } else if (i == 63) {
                                                    if (A0N()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.hidemenuitem.HideMessageRequestFolderMenuItem", "onMenuItemSelected");
                                                        HideMessageRequestFolderMenuItem.A00(this.A01, this.A04, this.A08);
                                                    }
                                                } else if (i == 79) {
                                                    if (A04()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.marketplace.folder.hidemenuitem.HideMarketplaceFolderMenuItem", "onMenuItemSelected");
                                                        HideMarketplaceFolderMenuItem.A00(this.A04);
                                                    }
                                                } else if (i == 80) {
                                                    if (A0I()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.threadlist.threaditemmenu.messenger.redleavemenuitem.RedLeaveMenuItemImplementation", "onMenuItemSelected");
                                                        RedLeaveMenuItemImplementation.A01(this.A01, this.A03, this.A04, this.A08);
                                                    }
                                                } else if (i == 81 && A0E()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.threadlist.threaditemmenu.core.reddeletemenuitem.RedDeleteMenuItemImplementation", "onMenuItemSelected");
                                                    Context context3 = this.A01;
                                                    ThreadSummary threadSummary9 = this.A08;
                                                    RedDeleteMenuItemImplementation.A01(context3, this.A03, this.A04, this.A05, threadSummary9, this.A0A);
                                                }
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    } else if (A0J()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockmessagesmenuitem.BlockMessagesMenuItemImplementation", "onMenuItemSelected");
                                        this.A0K.A01(this.A03, this.A08, this.A0B);
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                    C18P.A18(c1ye);
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Throwable th3) {
            th = th3;
            j = c1ye.A00;
            if (!Systrace.A0F(j)) {
                throw th;
            }
        }
    }
}
