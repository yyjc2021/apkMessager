package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.chatheads.plugins.core.threadmenuitem.OpenChatHeadsMenuItemImplementation;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.bumpmenuitem.BumpMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.unbumpmenuitem.UnbumpMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadmenuitem.PauseChatThreadMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadmenuitem.UnpauseChatThreadMenuItemImplementation;
import com.facebook.messaging.groups.plugins.core.addmembersmenuitem.AddMembersMenuItemImplementation;
import com.facebook.messaging.groups.plugins.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.integrity.frx.plugins.platformreport.platformreportmenuitem.PlatformReportMenuItemImplementation;
import com.facebook.messaging.marketplace.plugins.folder.hidemenuitem.HideMarketplaceFolderMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.plugins.platypustoggle.platypustoggleinboxmenuitem.PlatypusToggleInboxMenuItem;
import com.facebook.messaging.nativepagereply.plugins.core.integrity.pagebanmenuitem.PageBanMenuItemImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.menuitem.SpamMoveThreadMenuItem;
import com.facebook.messaging.notify.plugins.mute.mutemenuitem.MuteMenuItemImplementation;
import com.facebook.messaging.notify.plugins.mute.unmutemenuitem.UnmuteMenuItemImplementation;
import com.facebook.messaging.publicchats.plugins.threadlist.invites.declineinvitethreadmenuitem.DeclineInviteThreadMenuItemImplementation;
import com.facebook.messaging.publicchats.plugins.threadlist.removefrominboxthreadmenuitem.RemoveFromInboxThreadMenuItemImplementation;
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
import com.facebook.messaging.wellbeing.selfremediation.groupignore.nux.GroupIgnoreNuxFragment;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.ignoregroupmenuitem.IgnoreGroupMenuItemImplementation;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.ignoremenuitem.IgnoreMessagesMenuItemImplementation;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadmenuitem.RestrictThreadMenuItem;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.hidemenuitem.HideMessageRequestFolderMenuItem;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gek */
/* loaded from: classes7.dex */
public final class C34753Gek implements C4ZL {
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
    public BumpMenuItemImplementation A0D;
    public UnbumpMenuItemImplementation A0E;
    public PauseChatThreadMenuItemImplementation A0F;
    public UnpauseChatThreadMenuItemImplementation A0G;
    public AddMembersMenuItemImplementation A0H;
    public CreateGroupWithMenuItemImplementation A0I;
    public PlatypusToggleInboxMenuItem A0J;
    public PageBanMenuItemImplementation A0K;
    public DeclineInviteThreadMenuItemImplementation A0L;
    public RemoveFromInboxThreadMenuItemImplementation A0M;
    public DeleteMenuItemImplementation A0N;
    public PinMenuItemImplementation A0O;
    public UnpinMenuItemImplementation A0P;
    public LeaveMenuItemImplementation A0Q;
    public BlockMessagesMenuItemImplementation A0R;
    public IgnoreGroupMenuItemImplementation A0S;
    public IgnoreMessagesMenuItemImplementation A0T;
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
    public Object A0k;
    public Object A0l;
    public Object A0m;
    public Object A0n;
    public Object A0o;
    public Object A0p;
    public Object A0q;
    public Object A0r;
    public Object A0s;
    public Object A0t;
    public Object A0u;
    public Object A0v;
    public Object A0w;
    public Object A0x;
    public Object A0y;
    public Object A0z;
    public Object A10;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A0M() ? 1 : 0);
            int i3 = A1N;
            if (A0O()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A03()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A0I()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A0P()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0T()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A08()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A04()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A05()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A0G()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A0J()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0U()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A06()) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (A0Q()) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (A0E()) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (A0F()) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (A07()) {
                i19 = i18 + 1;
            }
            int i20 = i19;
            if (A01()) {
                i20 = i19 + 1;
            }
            int i21 = i20;
            if (A0K()) {
                i21 = i20 + 1;
            }
            int i22 = i21;
            if (A0L()) {
                i22 = i21 + 1;
            }
            int i23 = i22;
            if (A0D()) {
                i23 = i22 + 1;
            }
            int i24 = i23;
            if (A0W()) {
                i24 = i23 + 1;
            }
            int i25 = i24;
            if (A0V()) {
                i25 = i24 + 1;
            }
            int i26 = i25;
            if (A0S()) {
                i26 = i25 + 1;
            }
            int i27 = i26;
            if (A0C()) {
                i27 = i26 + 1;
            }
            int i28 = i27;
            if (A0A()) {
                i28 = i27 + 1;
            }
            int i29 = i28;
            if (A0B()) {
                i29 = i28 + 1;
            }
            int i30 = i29;
            if (A0X()) {
                i30 = i29 + 1;
            }
            int i31 = i30;
            if (A0H()) {
                i31 = i30 + 1;
            }
            int i32 = i31;
            if (A09()) {
                i32 = i31 + 1;
            }
            int i33 = i32;
            if (A0R()) {
                i33 = i32 + 1;
            }
            int i34 = i33;
            if (A0N()) {
                i34 = i33 + 1;
            }
            this.A00 = i34;
            i2 = i34;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0039 A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:40:0x0016, B:42:0x001a, B:44:0x0020, B:52:0x003c, B:54:0x0048, B:55:0x004a, B:51:0x0039, B:45:0x0025, B:47:0x002d, B:48:0x0032), top: B:67:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zBooleanValue;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = C18M.A00(165);
            c1ye.A02("messaging.chatheads.core.threadmenuitem.OpenChatHeadsMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC48172Ag.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC48172Ag.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Object obj = OpenChatHeadsMenuItemImplementation.A01(this.A01, this.A04, this.A08) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:89:0x00b2 A[Catch: Exception -> 0x00bc, all -> 0x00c2, TRY_ENTER, TryCatch #1 {Exception -> 0x00bc, blocks: (B:58:0x0016, B:60:0x001a, B:62:0x0020, B:70:0x003a, B:72:0x004f, B:74:0x0055, B:76:0x0064, B:78:0x0069, B:79:0x006d, B:81:0x0075, B:83:0x0079, B:85:0x007f, B:87:0x0087, B:90:0x00b5, B:91:0x00b9, B:89:0x00b2, B:63:0x0025, B:65:0x002b, B:67:0x002f, B:68:0x0034), top: B:103:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = C18M.A00(25);
            c1ye.A02("messaging.communitymessaging.bumpedthreads.bumpmenuitem.BumpMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2UY.A00 != i || (bool = C2UY.A01) == null) ? C2UY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A08;
                        Capabilities capabilities = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        AbstractC93764aE.A0j(1, threadSummary, capabilities, fbUserSession);
                        if (!ECF.A1b(threadSummary) && C2TH.A06(threadSummary) && ((C35701gQ) C272118f.A01(163937)).A02(fbUserSession)) {
                            ThreadKey threadKey2 = threadSummary.A0g;
                            if (C24750yX.areEqual(threadKey2 != null ? AbstractC165607oQ.A12(threadKey2) : null, ThreadKey.A09) && (((threadKey = threadSummary.A0h) == null || AbstractC165607oQ.A12(threadKey) == null) && capabilities.A00(131))) {
                                InboxTrackableItem inboxTrackableItem = this.A07;
                                BumpMenuItemImplementation bumpMenuItemImplementation = new BumpMenuItemImplementation();
                                bumpMenuItemImplementation.A00 = context;
                                bumpMenuItemImplementation.A07 = threadSummary;
                                bumpMenuItemImplementation.A06 = inboxTrackableItem;
                                bumpMenuItemImplementation.A01 = fbUserSession;
                                bumpMenuItemImplementation.A03 = AbstractC165607oQ.A0J();
                                bumpMenuItemImplementation.A04 = AbstractC22354AkF.A0S();
                                bumpMenuItemImplementation.A05 = C273518x.A00(163937);
                                bumpMenuItemImplementation.A02 = AbstractC22354AkF.A0I();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0D = bumpMenuItemImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0V = obj;
                        } else {
                            obj = C1Y5.A03;
                            this.A0V = obj;
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:76:0x00be A[Catch: Exception -> 0x00c3, all -> 0x00c9, TryCatch #1 {Exception -> 0x00c3, blocks: (B:51:0x0016, B:53:0x001a, B:55:0x0020, B:63:0x003a, B:65:0x004f, B:67:0x0055, B:69:0x0064, B:71:0x006a, B:73:0x0072, B:75:0x0081, B:77:0x00c0, B:76:0x00be, B:56:0x0025, B:58:0x002b, B:60:0x002f, B:61:0x0034), top: B:89:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = C18M.A00(25);
            c1ye.A02("messaging.communitymessaging.bumpedthreads.unbumpmenuitem.UnbumpMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2UY.A00 != i || (bool = C2UY.A01) == null) ? C2UY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A08;
                        Capabilities capabilities = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        AbstractC93764aE.A0j(1, threadSummary, capabilities, fbUserSession);
                        if (!ECF.A1b(threadSummary) && C2TH.A06(threadSummary) && ((C35701gQ) C272118f.A01(163937)).A02(fbUserSession) && AbstractC33250FmQ.A00(threadSummary) && capabilities.A00(131) && !C18N.A1X(C1CO.A08(), 36323118243401615L)) {
                            InboxTrackableItem inboxTrackableItem = this.A07;
                            EnumC35341fo enumC35341fo = this.A0A;
                            C24750yX.A0G(enumC35341fo, 4);
                            UnbumpMenuItemImplementation unbumpMenuItemImplementation = new UnbumpMenuItemImplementation();
                            unbumpMenuItemImplementation.A00 = context;
                            unbumpMenuItemImplementation.A08 = threadSummary;
                            unbumpMenuItemImplementation.A07 = inboxTrackableItem;
                            unbumpMenuItemImplementation.A09 = enumC35341fo;
                            unbumpMenuItemImplementation.A01 = fbUserSession;
                            unbumpMenuItemImplementation.A03 = AbstractC165607oQ.A0J();
                            unbumpMenuItemImplementation.A04 = AbstractC22354AkF.A0S();
                            unbumpMenuItemImplementation.A06 = AbstractC22354AkF.A0J();
                            unbumpMenuItemImplementation.A05 = C273518x.A00(163937);
                            unbumpMenuItemImplementation.A02 = AbstractC22354AkF.A0I();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0E = unbumpMenuItemImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:76:0x0080 A[Catch: Exception -> 0x00a2, all -> 0x00a8, TryCatch #2 {Exception -> 0x00a2, blocks: (B:53:0x0015, B:55:0x0019, B:57:0x001f, B:63:0x0037, B:65:0x0057, B:70:0x006e, B:72:0x0076, B:74:0x007a, B:78:0x0085, B:80:0x009d, B:77:0x0082, B:69:0x006d, B:76:0x0080, B:58:0x0024, B:60:0x002c, B:61:0x0031), top: B:92:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zBooleanValue;
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.pausechatthreadmenuitem.PauseChatThreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC182148hd.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182148hd.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        int iA04 = AbstractC93754aD.A04(threadSummary, fbUserSession, 1);
                        AbstractC272018e.A05(67868);
                        C271918d c271918dA00 = C271918d.A00(67867);
                        if (C52952Xu.A00(threadSummary) || !C18O.A1Y(((G6M) c271918dA00.get()).A00(threadSummary), true)) {
                            obj = C1Y5.A03;
                            this.A0X = obj;
                        } else {
                            if (((C34189GBq) C272118f.A01(69492)).A00(threadSummary) && ((threadKey = threadSummary.A0i) == null || !threadKey.A1L())) {
                                C0X0 c0x0 = this.A03;
                                C24750yX.A0G(context, 1);
                                C24750yX.A0G(c0x0, iA04);
                                PauseChatThreadMenuItemImplementation pauseChatThreadMenuItemImplementation = new PauseChatThreadMenuItemImplementation();
                                pauseChatThreadMenuItemImplementation.A00 = context;
                                pauseChatThreadMenuItemImplementation.A01 = c0x0;
                                pauseChatThreadMenuItemImplementation.A03 = threadSummary;
                                pauseChatThreadMenuItemImplementation.A02 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0F = pauseChatThreadMenuItemImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0X = obj;
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:75:0x007b A[Catch: Exception -> 0x0096, all -> 0x009c, TryCatch #1 {Exception -> 0x0096, blocks: (B:52:0x0015, B:54:0x0019, B:56:0x001f, B:62:0x0037, B:64:0x005c, B:69:0x0069, B:71:0x0071, B:73:0x0075, B:77:0x0080, B:76:0x007d, B:68:0x0068, B:75:0x007b, B:57:0x0024, B:59:0x002c, B:60:0x0031), top: B:91:0x0015, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zBooleanValue;
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.unpausechatthreadmenuitem.UnpauseChatThreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC182148hd.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182148hd.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0H(threadSummary, 1, fbUserSession);
                        AbstractC272018e.A05(67868);
                        boolean zA00 = C52952Xu.A00(threadSummary);
                        Boolean boolA002 = ((G6M) AbstractC272018e.A05(67867)).A00(threadSummary);
                        if (zA00 && C18O.A1Y(boolA002, true)) {
                            if (((C34189GBq) C272118f.A01(69492)).A01(threadSummary) && ((threadKey = threadSummary.A0i) == null || !threadKey.A1L())) {
                                C24750yX.A0G(context, 1);
                                UnpauseChatThreadMenuItemImplementation unpauseChatThreadMenuItemImplementation = new UnpauseChatThreadMenuItemImplementation();
                                unpauseChatThreadMenuItemImplementation.A00 = context;
                                unpauseChatThreadMenuItemImplementation.A02 = threadSummary;
                                unpauseChatThreadMenuItemImplementation.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0G = unpauseChatThreadMenuItemImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0Y = obj;
                        } else {
                            obj = C1Y5.A03;
                            this.A0Y = obj;
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:45:0x0033, B:47:0x003f, B:46:0x003d, B:41:0x0021), top: B:59:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.groups.core.addmembersmenuitem.AddMembersMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC33100Fjw.A00(this.A08, this.A0C)) {
                            this.A0H = new AddMembersMenuItemImplementation(fbUserSession);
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:48:0x0027, B:50:0x0034, B:52:0x003c, B:55:0x0055, B:57:0x0061, B:53:0x004d, B:56:0x005f, B:46:0x0021), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Object obj;
        Boolean boolBZU;
        if (this.A0a == null) {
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
                            this.A0a = obj;
                        } else {
                            if (threadSummary.A0i.A12() ? C18N.A1X(ECF.A0w(148148), 72341027519863151L) : capabilities.A00(35)) {
                                this.A0I = new CreateGroupWithMenuItemImplementation();
                                obj = C1Y5.A02;
                            }
                            this.A0a = obj;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x0037 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:57:0x003a, B:59:0x0044, B:60:0x0046, B:56:0x0037, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0b == null) {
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

    private boolean A09() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0c == null) {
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
                    this.A0c = (zA00 && HideMarketplaceFolderMenuItem.A01(this.A08, this.A0A)) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:57:0x0073 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #0 {Exception -> 0x0078, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:54:0x003a, B:56:0x0053, B:58:0x0075, B:57:0x0073, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:70:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0d == null) {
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
                            this.A0J = platypusToggleInboxMenuItem;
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

    /* JADX WARN: Removed duplicated region for block: B:58:0x0037 A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:59:0x003a, B:61:0x005a, B:63:0x0069, B:64:0x006b, B:58:0x0037, B:50:0x0021, B:52:0x0027, B:54:0x002b, B:55:0x0030), top: B:76:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.nativepagereply.biimthreadactionsystem.inboxmenuentrypoint.TASInboxMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.ThreadActionSystemKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AnonymousClass283.A00 != i || (bool = AnonymousClass283.A01) == null) ? AnonymousClass283.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(threadSummary, 1, fbUserSession);
                        Object obj = (((C41H) AbstractC272018e.A05(68085)).A01(fbUserSession, AbstractC22352AkD.A0b(threadSummary)) && C18N.A1X(C1CO.A08(), 36318088837084528L)) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:61:0x007b A[Catch: Exception -> 0x0080, all -> 0x0086, TryCatch #0 {Exception -> 0x0080, blocks: (B:44:0x0016, B:46:0x001a, B:48:0x0020, B:54:0x0038, B:56:0x0059, B:58:0x0061, B:60:0x0076, B:62:0x007d, B:61:0x007b, B:49:0x0025, B:51:0x002d, B:52:0x0032), top: B:74:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (this.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = C18M.A00(26);
            c1ye.A02("messaging.nativepagereply.core.integrity.pagebanmenuitem.PageBanMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0H(threadSummary, 1, fbUserSession);
                        AbstractC272018e.A05(49370);
                        C1072752b c1072752b = (C1072752b) C1C7.A04(fbUserSession, 49244);
                        if (!C18P.A1Q(98344) || c1072752b.A02(threadSummary.A0i) == null) {
                            obj = C1Y5.A03;
                        } else {
                            C0X0 c0x0 = this.A03;
                            C18O.A1L(context, 1, c0x0);
                            PageBanMenuItemImplementation pageBanMenuItemImplementation = new PageBanMenuItemImplementation();
                            pageBanMenuItemImplementation.A00 = context;
                            pageBanMenuItemImplementation.A03 = threadSummary;
                            pageBanMenuItemImplementation.A01 = c0x0;
                            pageBanMenuItemImplementation.A02 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = pageBanMenuItemImplementation;
                            obj = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x003b A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:43:0x0016, B:45:0x001a, B:47:0x0020, B:57:0x003e, B:59:0x004a, B:60:0x004c, B:56:0x003b, B:48:0x0025, B:50:0x002b, B:52:0x002f, B:53:0x0034), top: B:72:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0g == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x003c, all -> 0x0042, TryCatch #1 {Exception -> 0x003c, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0037, B:49:0x0039, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0E() {
        Boolean boolBZU;
        if (this.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.notify.mute.mutemenuitem.MuteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mute.NotifyMuteKillSwitch")) == null) ? ECJ.A1Y(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = MuteMenuItemImplementation.A01(this.A04, this.A08, this.A0C) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x003a, all -> 0x0040, TryCatch #1 {Exception -> 0x003a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0035, B:49:0x0037, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F() {
        Boolean boolBZU;
        if (this.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.notify.mute.unmutemenuitem.UnmuteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mute.NotifyMuteKillSwitch")) == null) ? ECJ.A1Y(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = UnmuteMenuItemImplementation.A01(this.A04, this.A08) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:57:0x003b A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:44:0x0016, B:46:0x001a, B:48:0x0020, B:58:0x003e, B:60:0x004a, B:62:0x004e, B:63:0x0067, B:57:0x003b, B:49:0x0025, B:51:0x002b, B:53:0x002f, B:54:0x0034), top: B:75:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0G() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = C18M.A00(363);
            c1ye.A02("messaging.publicchats.threadlist.invites.declineinvitethreadmenuitem.DeclineInviteThreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2VE.A00 != i || (bool = C2VE.A01) == null) ? C2VE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        C24750yX.A0G(threadSummary, 0);
                        if (C2TH.A09(threadSummary) && threadSummary.A2F) {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A04;
                            C18O.A1L(context, 1, fbUserSession);
                            DeclineInviteThreadMenuItemImplementation declineInviteThreadMenuItemImplementation = new DeclineInviteThreadMenuItemImplementation();
                            declineInviteThreadMenuItemImplementation.A00 = context;
                            declineInviteThreadMenuItemImplementation.A02 = threadSummary;
                            declineInviteThreadMenuItemImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0L = declineInviteThreadMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0j = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:69:0x007a A[Catch: Exception -> 0x007f, all -> 0x0085, TryCatch #0 {Exception -> 0x007f, blocks: (B:48:0x0016, B:50:0x001a, B:52:0x0020, B:60:0x003a, B:62:0x0047, B:64:0x004b, B:66:0x0053, B:68:0x0062, B:70:0x007c, B:69:0x007a, B:53:0x0025, B:55:0x002b, B:57:0x002f, B:58:0x0034), top: B:82:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0H() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Capabilities capabilities;
        Boolean boolBZU;
        if (this.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = C18M.A00(363);
            c1ye.A02("messaging.publicchats.threadlist.removefrominboxthreadmenuitem.RemoveFromInboxThreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2VE.A00 != i || (bool = C2VE.A01) == null) ? C2VE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        AbstractC93754aD.A1N(threadSummary, fbUserSession, 1);
                        if (C2TH.A07(threadSummary) && (capabilities = threadSummary.A13) != null && capabilities.A00(223) && C18N.A1X(C1CO.A08(), 36318990785657663L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            RemoveFromInboxThreadMenuItemImplementation removeFromInboxThreadMenuItemImplementation = new RemoveFromInboxThreadMenuItemImplementation();
                            removeFromInboxThreadMenuItemImplementation.A00 = context;
                            removeFromInboxThreadMenuItemImplementation.A01 = fbUserSession;
                            removeFromInboxThreadMenuItemImplementation.A02 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = removeFromInboxThreadMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0k = obj;
                    }
                } catch (Exception e) {
                    this.A0k = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0k != C1Y5.A03;
    }

    private boolean A0I() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0l == null) {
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
                    this.A0l = (zA00 && ArchiveMenuItemImplementation.A02(this.A04, this.A08)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0l = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0l != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0044, B:59:0x005a, B:61:0x0061, B:60:0x005f, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0J() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0m == null) {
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
                            this.A0N = deleteMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0m = obj;
                    }
                } catch (Exception e) {
                    this.A0m = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0m != C1Y5.A03;
    }

    private boolean A0K() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0n == null) {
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
                    this.A0n = (zA00 && MarkReadMenuItemImplementation.A01(this.A01, this.A04, this.A08)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0n = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0n != C1Y5.A03;
    }

    private boolean A0L() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0o == null) {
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
                    this.A0o = (zA00 && MarkUnreadMenuItemImplementation.A00(this.A04, this.A08)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0o = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0o != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0042, B:59:0x0053, B:61:0x005a, B:60:0x0058, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0M() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0p == null) {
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
                            this.A0O = pinMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0p = obj;
                    }
                } catch (Exception e) {
                    this.A0p = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0p != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0037 A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:56:0x003a, B:58:0x0048, B:59:0x004a, B:55:0x0037, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0N() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0q == null) {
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
                        this.A0q = obj;
                    }
                } catch (Exception e) {
                    this.A0q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0042, B:59:0x0053, B:61:0x005a, B:60:0x0058, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0O() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0r == null) {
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
                            this.A0P = unpinMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0r = obj;
                    }
                } catch (Exception e) {
                    this.A0r = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0r != C1Y5.A03;
    }

    private boolean A0P() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0s == null) {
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
                    this.A0s = (zA00 && UnarchiveMenuItemImplementation.A02(this.A04, this.A08, this.A0A)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0s = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0s != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x0044, B:59:0x005a, B:61:0x0061, B:60:0x005f, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:73:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0Q() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0t == null) {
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
                            this.A0Q = leaveMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0t = obj;
                    }
                } catch (Exception e) {
                    this.A0t = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0t != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0037 A[Catch: Exception -> 0x004b, all -> 0x0051, TryCatch #1 {Exception -> 0x004b, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:56:0x003a, B:58:0x0046, B:59:0x0048, B:55:0x0037, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0R() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0u == null) {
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
                        this.A0u = obj;
                    }
                } catch (Exception e) {
                    this.A0u = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0u != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0055 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:38:0x0015, B:40:0x0019, B:42:0x001f, B:45:0x002a, B:47:0x0038, B:49:0x0050, B:51:0x0057, B:50:0x0055, B:43:0x0024), top: B:63:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0S() {
        Object obj;
        Boolean boolBZU;
        if (this.A0v == null) {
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
                            this.A0R = blockMessagesMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0v = obj;
                    }
                } catch (Exception e) {
                    this.A0v = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0v != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0052 A[Catch: Exception -> 0x00aa, all -> 0x00b0, TryCatch #2 {Exception -> 0x00aa, blocks: (B:62:0x0012, B:64:0x0016, B:66:0x001c, B:82:0x0055, B:84:0x0069, B:86:0x0071, B:88:0x0077, B:90:0x0089, B:92:0x009e, B:93:0x00a0, B:81:0x0052, B:67:0x0021, B:69:0x0027, B:71:0x002b, B:72:0x0030, B:78:0x0049, B:75:0x0036, B:77:0x0046, B:97:0x00a6, B:98:0x00a9), top: B:110:0x0012, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0089 A[Catch: Exception -> 0x00aa, all -> 0x00b0, TryCatch #2 {Exception -> 0x00aa, blocks: (B:62:0x0012, B:64:0x0016, B:66:0x001c, B:82:0x0055, B:84:0x0069, B:86:0x0071, B:88:0x0077, B:90:0x0089, B:92:0x009e, B:93:0x00a0, B:81:0x0052, B:67:0x0021, B:69:0x0027, B:71:0x002b, B:72:0x0030, B:78:0x0049, B:75:0x0036, B:77:0x0046, B:97:0x00a6, B:98:0x00a9), top: B:110:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0T() {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0w == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.wellbeing.selfremediation.groupignore.menuitem.GroupIgnoreMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.selfremediation.groupignore.plugins.WellbeingSelfremediationGroupignoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FS3.A00;
                        if (i2 != i || (bool = FS3.A01) == null) {
                            if (FS3.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.selfremediation.groupignore.WellbeingSelfremediationGroupignoreKillSwitch");
                                try {
                                    try {
                                        FS3.A01 = true;
                                        FS3.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = FS3.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = this.A08;
                        EnumC35341fo enumC35341fo = this.A0A;
                        AbstractC93764aE.A0j(1, threadSummary, enumC35341fo, this.A04);
                        C271918d c271918dA00 = C271918d.A00(101073);
                        if (enumC35341fo == EnumC35341fo.A0A) {
                            ThreadKey threadKey = threadSummary.A0i;
                            if (threadKey.A1L()) {
                                Object obj = C18N.A1X(C180958fI.A00((C180958fI) c271918dA00.get()), 36320704471515883L) ? C1Y5.A02 : C1Y5.A03;
                                this.A0w = obj;
                            } else {
                                if (threadKey.A11()) {
                                    c271918dA00.get();
                                    if (!C18N.A1X(C1CO.A03(), 72341744779271777L)) {
                                    }
                                }
                                this.A0w = obj;
                            }
                        }
                    }
                } catch (Exception e2) {
                    this.A0w = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0w != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:39:0x0015, B:41:0x0019, B:43:0x001f, B:46:0x002a, B:48:0x0036, B:50:0x004c, B:52:0x0053, B:51:0x0051, B:44:0x0024), top: B:64:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0U() {
        Object obj;
        Boolean boolBZU;
        if (this.A0x == null) {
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
                            this.A0S = ignoreGroupMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0x = obj;
                    }
                } catch (Exception e) {
                    this.A0x = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0x != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:39:0x0015, B:41:0x0019, B:43:0x001f, B:46:0x002a, B:48:0x0036, B:50:0x004c, B:52:0x0053, B:51:0x0051, B:44:0x0024), top: B:64:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0V() {
        Object obj;
        Boolean boolBZU;
        if (this.A0y == null) {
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
                            this.A0T = ignoreMessagesMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0y = obj;
                    }
                } catch (Exception e) {
                    this.A0y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0038 A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:41:0x0015, B:43:0x0019, B:45:0x001f, B:53:0x003b, B:55:0x0049, B:56:0x004b, B:52:0x0038, B:46:0x0024, B:48:0x002c, B:49:0x0031), top: B:68:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0W() {
        boolean zBooleanValue;
        Boolean boolBZU;
        if (this.A0z == null) {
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
                        this.A0z = obj;
                    }
                } catch (Exception e) {
                    this.A0z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0z != C1Y5.A03;
    }

    private boolean A0X() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A10 == null) {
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
                    this.A10 = (zA00 && HideMessageRequestFolderMenuItem.A01(this.A08, this.A0A)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A10 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A10 != C1Y5.A03;
    }

    @Override // p000X.C4ZL
    public void AOk() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "dismissDialogs");
        try {
            if (A0E()) {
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

    /* JADX WARN: Removed duplicated region for block: B:410:0x02f9 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0332 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x036b A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x038d A[Catch: all -> 0x06c7, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0393 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x03d3 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0408 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x043d A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0457 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0473 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0499 A[Catch: all -> 0x06c7, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x049f A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:474:0x04c5 A[Catch: all -> 0x06c7, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:476:0x04cb A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0551 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x056b A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:513:0x05cf A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0604 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0632 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0667 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0683 A[Catch: all -> 0x06c7, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x06bf A[Catch: all -> 0x06c7, LOOP:0: B:546:0x06b5->B:548:0x06bf, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x06c7, blocks: (B:292:0x000e, B:294:0x001c, B:296:0x002d, B:538:0x069a, B:543:0x06ab, B:544:0x06b1, B:297:0x0030, B:299:0x0036, B:301:0x0047, B:302:0x004a, B:304:0x0050, B:322:0x00c0, B:323:0x00c3, B:325:0x00c9, B:343:0x0139, B:344:0x013c, B:346:0x0142, B:348:0x0155, B:349:0x0158, B:351:0x015e, B:353:0x016f, B:354:0x0172, B:356:0x0178, B:358:0x01a0, B:359:0x01a3, B:361:0x01a9, B:363:0x01d5, B:364:0x01d8, B:366:0x01de, B:368:0x0209, B:369:0x020c, B:371:0x0212, B:376:0x0244, B:377:0x0247, B:379:0x024d, B:381:0x0272, B:382:0x0275, B:384:0x027b, B:386:0x028e, B:387:0x0291, B:389:0x0297, B:391:0x02aa, B:392:0x02ad, B:394:0x02b3, B:396:0x02c6, B:397:0x02c9, B:399:0x02cf, B:407:0x02f0, B:404:0x02e6, B:408:0x02f3, B:410:0x02f9, B:412:0x0329, B:413:0x032c, B:415:0x0332, B:417:0x0362, B:418:0x0365, B:420:0x036b, B:426:0x038a, B:541:0x06a3, B:427:0x038d, B:429:0x0393, B:431:0x03ca, B:432:0x03cd, B:434:0x03d3, B:436:0x03ff, B:437:0x0402, B:439:0x0408, B:441:0x0434, B:442:0x0437, B:444:0x043d, B:446:0x044e, B:447:0x0451, B:449:0x0457, B:451:0x046a, B:452:0x046d, B:454:0x0473, B:462:0x0496, B:459:0x048c, B:463:0x0499, B:465:0x049f, B:473:0x04c2, B:470:0x04b8, B:474:0x04c5, B:476:0x04cb, B:494:0x0548, B:495:0x054b, B:497:0x0551, B:499:0x0562, B:500:0x0565, B:502:0x056b, B:510:0x05c6, B:507:0x05bc, B:511:0x05c9, B:513:0x05cf, B:515:0x05fb, B:516:0x05fe, B:518:0x0604, B:520:0x0629, B:521:0x062c, B:523:0x0632, B:525:0x065e, B:526:0x0661, B:528:0x0667, B:530:0x067a, B:531:0x067d, B:533:0x0683, B:545:0x06b2, B:546:0x06b5, B:548:0x06bf, B:400:0x02d7, B:402:0x02e4, B:421:0x0373, B:423:0x0386, B:455:0x047b, B:457:0x048a, B:466:0x04a7, B:468:0x04b6, B:295:0x0024, B:536:0x0698, B:300:0x003e, B:305:0x0058, B:307:0x0070, B:311:0x0080, B:313:0x008d, B:317:0x009d, B:319:0x00b2, B:320:0x00b4, B:321:0x00bd, B:326:0x00d1, B:328:0x00e9, B:332:0x00f9, B:334:0x0106, B:338:0x0116, B:340:0x012b, B:341:0x012d, B:342:0x0136, B:347:0x014a, B:352:0x0166, B:357:0x0180, B:362:0x01b1, B:367:0x01e6, B:372:0x021a, B:375:0x023c, B:380:0x0255, B:385:0x0283, B:390:0x029f, B:395:0x02bb, B:411:0x0301, B:416:0x033a, B:430:0x039b, B:435:0x03db, B:440:0x0410, B:445:0x0445, B:450:0x045f, B:477:0x04d3, B:479:0x04e4, B:481:0x04ec, B:483:0x050b, B:488:0x0519, B:491:0x052e, B:492:0x0543, B:493:0x0547, B:498:0x0559, B:514:0x05d7, B:519:0x060c, B:524:0x063a, B:529:0x066f, B:534:0x068b, B:503:0x0573, B:505:0x05ba), top: B:558:0x000e, inners: #0, #2, #6, #8, #9, #10 }] */
    @Override // p000X.C4ZL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList Ayz() {
        long j;
        User userA02;
        boolean zA0F;
        int i;
        int i2;
        int i3;
        int i4;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "getMenuItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            try {
                if (A0M()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.pinmenuitem.PinMenuItemImplementation", "getMenuItem");
                    try {
                        arrayListA0u.add(this.A0O.A00());
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A0O()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.unpinmenuitem.UnpinMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0P.A00());
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.bumpedthreads.unbumpmenuitem.UnbumpMenuItemImplementation", "getMenuItem");
                    UnbumpMenuItemImplementation unbumpMenuItemImplementation = this.A0E;
                    GSZ gsz = new GSZ();
                    gsz.A00 = 42;
                    FbUserSession fbUserSession = unbumpMenuItemImplementation.A01;
                    Context context = unbumpMenuItemImplementation.A00;
                    C24750yX.A0I(fbUserSession, context);
                    if (ECG.A1U(fbUserSession)) {
                        i3 = 2132034820;
                        if (ECG.A1V(fbUserSession)) {
                            i3 = 2132034822;
                        }
                    } else {
                        i3 = 2132034821;
                    }
                    gsz.A06(C18N.A0t(context, i3));
                    if (ECG.A1U(fbUserSession)) {
                        i4 = 2132034820;
                        if (ECG.A1V(fbUserSession)) {
                            i4 = 2132034822;
                        }
                    } else {
                        i4 = 2132034819;
                    }
                    gsz.A07(C18N.A0t(context, i4));
                    gsz.A05(((C35701gQ) C273418w.A0D(unbumpMenuItemImplementation.A05)).A03(fbUserSession) ? EnumC34131dQ.A1m : EnumC34131dQ.A58);
                    C34420GQm.A01(gsz, "unbump", arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.bumpedthreads.bumpmenuitem.BumpMenuItemImplementation", "getMenuItem");
                    BumpMenuItemImplementation bumpMenuItemImplementation = this.A0D;
                    GSZ gsz2 = new GSZ();
                    gsz2.A00 = 43;
                    FbUserSession fbUserSession2 = bumpMenuItemImplementation.A01;
                    Context context2 = bumpMenuItemImplementation.A00;
                    C24750yX.A0I(fbUserSession2, context2);
                    if (ECG.A1U(fbUserSession2)) {
                        i = 2132019514;
                        if (ECG.A1V(fbUserSession2)) {
                            i = 2132019515;
                        }
                    } else {
                        i = 2132019513;
                    }
                    gsz2.A06(C18N.A0t(context2, i));
                    if (ECG.A1U(fbUserSession2)) {
                        i2 = 2132019511;
                        if (ECG.A1V(fbUserSession2)) {
                            i2 = 2132019512;
                        }
                    } else {
                        i2 = 2132019510;
                    }
                    gsz2.A07(C18N.A0t(context2, i2));
                    gsz2.A05(((C35701gQ) C273418w.A0D(bumpMenuItemImplementation.A05)).A03(fbUserSession2) ? EnumC34131dQ.A50 : EnumC34131dQ.A5n);
                    C34420GQm.A01(gsz2, "bump", arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A0I()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.archivemenuitem.ArchiveMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(ArchiveMenuItemImplementation.A00(this.A01, this.A04));
                    C18P.A18(c1ye);
                }
                if (A0P()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(UnarchiveMenuItemImplementation.A00(this.A01));
                    C18P.A18(c1ye);
                }
                if (A0T()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.groupignore.menuitem.GroupIgnoreMenuItemImplementation", "getMenuItem");
                    Context context3 = this.A01;
                    GSZ gszA00 = GSZ.A00(context3);
                    gszA00.A00 = 71;
                    gszA00.A05(EnumC34131dQ.A51);
                    GSZ.A02(context3, gszA00, 2132023301);
                    GSZ.A01(context3, gszA00, 2132023300);
                    C34420GQm.A01(gszA00, "group_ignore", arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A08()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.integrity.frx.platformreport.platformreportmenuitem.PlatformReportMenuItemImplementation", "getMenuItem");
                    Context context4 = this.A01;
                    GSZ gszA002 = GSZ.A00(context4);
                    gszA002.A00 = 15;
                    gszA002.A05(EnumC34131dQ.A1h);
                    GSZ.A02(context4, gszA002, 2132034120);
                    GSZ.A01(context4, gszA002, 2132034119);
                    arrayListA0u.add(C34420GQm.A00(gszA002, "platform report"));
                    C18P.A18(c1ye);
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.pausechat.pausechatthreadmenuitem.PauseChatThreadMenuItemImplementation", "getMenuItem");
                    PauseChatThreadMenuItemImplementation pauseChatThreadMenuItemImplementation = this.A0F;
                    GSZ gsz3 = new GSZ();
                    gsz3.A00 = 45;
                    gsz3.A05(EnumC34131dQ.A1l);
                    Context context5 = pauseChatThreadMenuItemImplementation.A00;
                    GSZ.A02(context5, gsz3, 2132030108);
                    GSZ.A01(context5, gsz3, 2132030109);
                    C34420GQm.A01(gsz3, "PauseChat", arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.pausechat.unpausechatthreadmenuitem.UnpauseChatThreadMenuItemImplementation", "getMenuItem");
                    UnpauseChatThreadMenuItemImplementation unpauseChatThreadMenuItemImplementation = this.A0G;
                    GSZ gsz4 = new GSZ();
                    gsz4.A00 = 46;
                    gsz4.A05(EnumC34131dQ.A1n);
                    GSZ.A03(unpauseChatThreadMenuItemImplementation.A00, gsz4, unpauseChatThreadMenuItemImplementation.A02.A0i.A17() ? 2132031814 : 2132034899);
                    C34420GQm.A01(gsz4, "UnpauseChat", arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A0G()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.publicchats.threadlist.invites.declineinvitethreadmenuitem.DeclineInviteThreadMenuItemImplementation", "getMenuItem");
                    DeclineInviteThreadMenuItemImplementation declineInviteThreadMenuItemImplementation = this.A0L;
                    GSZ gsz5 = new GSZ();
                    gsz5.A00 = 52;
                    gsz5.A05(EnumC34131dQ.A7h);
                    GSZ.A03(declineInviteThreadMenuItemImplementation.A00, gsz5, 2132021474);
                    C34420GQm.A01(gsz5, "DeclineInvite", arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A0J()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.core.deletemenuitem.DeleteMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0N.A01(this.A01));
                    C18P.A18(c1ye);
                }
                if (A0U()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoregroupmenuitem.IgnoreGroupMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0S.A00(this.A01));
                    C18P.A18(c1ye);
                }
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.groups.core.addmembersmenuitem.AddMembersMenuItemImplementation", "getMenuItem");
                    arrayListA0u.add(this.A0H.A00(this.A01));
                    C18P.A18(c1ye);
                }
                if (A0Q()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadlist.threaditemmenu.messenger.leavemenuitem.LeaveMenuItemImplementation", "getMenuItem");
                    try {
                        try {
                            arrayListA0u.add(LeaveMenuItemImplementation.A00(this.A01, this.A08));
                            C18P.A18(c1ye);
                            if (A0E()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.notify.mute.mutemenuitem.MuteMenuItemImplementation", "getMenuItem");
                                Context context6 = this.A01;
                                C24750yX.A0G(context6, 0);
                                C273318u.A05(context6, 100642);
                                GSZ gsz6 = new GSZ();
                                gsz6.A00 = 3;
                                gsz6.A05(EnumC34131dQ.A15);
                                GSZ.A03(context6, gsz6, 2132025685);
                                arrayListA0u.add(C34420GQm.A00(gsz6, "mute"));
                                C18P.A18(c1ye);
                            }
                            if (A0F()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.notify.mute.unmutemenuitem.UnmuteMenuItemImplementation", "getMenuItem");
                                Context context7 = this.A01;
                                C24750yX.A0G(context7, 1);
                                C273318u.A05(context7, 100643);
                                GSZ gsz7 = new GSZ();
                                gsz7.A00 = 7;
                                gsz7.A05(EnumC34131dQ.A14);
                                GSZ.A03(context7, gsz7, 2132025691);
                                arrayListA0u.add(C34420GQm.A00(gsz7, "unmute"));
                                C18P.A18(c1ye);
                            }
                            if (A07()) {
                                if (A01()) {
                                }
                                if (A0K()) {
                                }
                                if (A0L()) {
                                }
                                if (A0D()) {
                                }
                                if (A0W()) {
                                }
                                if (!A0V()) {
                                }
                            } else {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation", "getMenuItem");
                                try {
                                    try {
                                        arrayListA0u.add(this.A0I.A00(this.A01, this.A04, this.A08, this.A0B));
                                        C18P.A18(c1ye);
                                        if (A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.chatheads.core.threadmenuitem.OpenChatHeadsMenuItemImplementation", "getMenuItem");
                                            Context context8 = this.A01;
                                            C24750yX.A0G(context8, 0);
                                            C32857FdU c32857FdU = (C32857FdU) AbstractC272018e.A07(context8, 66325);
                                            GSZ gsz8 = new GSZ();
                                            gsz8.A00 = 2;
                                            gsz8.A05(EnumC34131dQ.A1j);
                                            GSZ.A02(context8, gsz8, c32857FdU.A00());
                                            GSZ.A01(context8, gsz8, c32857FdU.A00());
                                            C34420GQm.A01(gsz8, "popout chathead", arrayListA0u);
                                            C18P.A18(c1ye);
                                        }
                                        if (A0K()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.threaditemmenu.core.markreadmenuitem.MarkReadMenuItemImplementation", "getMenuItem");
                                            Context context9 = this.A01;
                                            GSZ gszA003 = GSZ.A00(context9);
                                            gszA003.A00 = 8;
                                            gszA003.A05(EnumC34131dQ.A2v);
                                            GSZ.A02(context9, gszA003, 2132034114);
                                            GSZ.A01(context9, gszA003, 2132034116);
                                            arrayListA0u.add(C34420GQm.A00(gszA003, "mark read"));
                                            C18P.A18(c1ye);
                                        }
                                        if (A0L()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.threaditemmenu.core.markunreadmenuitem.MarkUnreadMenuItemImplementation", "getMenuItem");
                                            Context context10 = this.A01;
                                            GSZ gszA004 = GSZ.A00(context10);
                                            gszA004.A00 = 9;
                                            gszA004.A05(EnumC34131dQ.A2u);
                                            GSZ.A02(context10, gszA004, 2132034117);
                                            GSZ.A01(context10, gszA004, 2132034118);
                                            arrayListA0u.add(C34420GQm.A00(gszA004, "mark unread"));
                                            C18P.A18(c1ye);
                                        }
                                        if (A0D()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.spam.spamfolder.menuitem.SpamMoveThreadMenuItem", "getMenuItem");
                                            arrayListA0u.add(SpamMoveThreadMenuItem.A00(this.A01));
                                            C18P.A18(c1ye);
                                        }
                                        if (A0W()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.restrict.threadmenuitem.RestrictThreadMenuItem", "getMenuItem");
                                            arrayListA0u.add(RestrictThreadMenuItem.A00(this.A01, this.A0B));
                                            C18P.A18(c1ye);
                                        }
                                        if (!A0V()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoremenuitem.IgnoreMessagesMenuItemImplementation", "getMenuItem");
                                            try {
                                                try {
                                                    arrayListA0u.add(IgnoreMessagesMenuItemImplementation.A00(this.A01, this.A04, this.A08));
                                                    C18P.A18(c1ye);
                                                    if (A0S()) {
                                                        if (A0C()) {
                                                        }
                                                        if (A0A()) {
                                                        }
                                                        if (A0B()) {
                                                        }
                                                        if (A0X()) {
                                                        }
                                                        if (A0H()) {
                                                        }
                                                        if (A09()) {
                                                        }
                                                        if (A0R()) {
                                                        }
                                                        if (A0N()) {
                                                        }
                                                        while (arrayListA0u.size() < A00()) {
                                                        }
                                                        return arrayListA0u;
                                                    }
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockmessagesmenuitem.BlockMessagesMenuItemImplementation", "getMenuItem");
                                                    try {
                                                        try {
                                                            arrayListA0u.add(this.A0R.A00(this.A08, this.A0B));
                                                            C18P.A18(c1ye);
                                                            if (A0C()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.nativepagereply.core.integrity.pagebanmenuitem.PageBanMenuItemImplementation", "getMenuItem");
                                                                PageBanMenuItemImplementation pageBanMenuItemImplementation = this.A0K;
                                                                C1072752b c1072752b = (C1072752b) AbstractC29061Hl.A06(pageBanMenuItemImplementation.A02, 49244);
                                                                ThreadSummary threadSummary = pageBanMenuItemImplementation.A03;
                                                                if (threadSummary == null || (userA02 = c1072752b.A02(threadSummary.A0i)) == null) {
                                                                    throw AnonymousClass001.A0O();
                                                                }
                                                                GSZ gsz9 = new GSZ();
                                                                gsz9.A00 = 34;
                                                                gsz9.A05(EnumC34131dQ.A16);
                                                                Context context11 = pageBanMenuItemImplementation.A00;
                                                                ThreadSummary threadSummary2 = pageBanMenuItemImplementation.A03;
                                                                C2MA c2maA02 = userA02.A02();
                                                                C24750yX.A0C(c2maA02);
                                                                boolean zA1X = AbstractC93744aC.A1X(c2maA02, C2MA.NOT_BLOCKED);
                                                                if (!AbstractC33212Flo.A00(threadSummary2, userA02)) {
                                                                    int i5 = zA1X ? 2132034485 : 2132034317;
                                                                    gsz9.A06(C18N.A0t(context11, i5));
                                                                    gsz9.A07(context11.getString(AbstractC33212Flo.A00(threadSummary2, userA02) ^ true ? 2132034314 : 2132034483, AbstractC22353AkE.A0z(userA02)));
                                                                    C34420GQm.A01(gsz9, "page ban", arrayListA0u);
                                                                    C18P.A18(c1ye);
                                                                }
                                                            }
                                                            if (A0A()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.msys.thread.platypustoggle.platypustoggleinboxmenuitem.PlatypusToggleInboxMenuItem", "getMenuItem");
                                                                arrayListA0u.add(this.A0J.A00());
                                                                C18P.A18(c1ye);
                                                            }
                                                            if (A0B()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.inboxmenuentrypoint.TASInboxMenuItem", "getMenuItem");
                                                                try {
                                                                    try {
                                                                        FbUserSession fbUserSession3 = this.A04;
                                                                        Context context12 = this.A01;
                                                                        ThreadSummary threadSummary3 = this.A08;
                                                                        AbstractC93764aE.A13(fbUserSession3, context12, threadSummary3);
                                                                        String strA0t = C18N.A0t(context12, 2132017970);
                                                                        C182928jD c182928jD = (C182928jD) AbstractC272018e.A05(68084);
                                                                        ThreadKey threadKey = threadSummary3.A0i;
                                                                        C182928jD.A00(EnumC182938jE.IMPRESSION, EnumC182948jF.THREADCELL_MENU_ENTRYPOINT, c182928jD, String.valueOf(threadKey.A05), AbstractC93734aB.A15(threadKey));
                                                                        GSZ gsz10 = new GSZ();
                                                                        gsz10.A00 = 55;
                                                                        gsz10.A06(strA0t);
                                                                        gsz10.A07(strA0t);
                                                                        gsz10.A05(EnumC34131dQ.A7O);
                                                                        C34420GQm.A01(gsz10, "tas inbox menu entrypoint", arrayListA0u);
                                                                        C18P.A18(c1ye);
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Exception e2) {
                                                                    throw e2;
                                                                }
                                                            }
                                                            if (A0X()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.hidemenuitem.HideMessageRequestFolderMenuItem", "getMenuItem");
                                                                Context context13 = this.A01;
                                                                GSZ gszA005 = GSZ.A00(context13);
                                                                gszA005.A00 = 63;
                                                                gszA005.A05(EnumC34131dQ.A31);
                                                                GSZ.A02(context13, gszA005, 2132034088);
                                                                GSZ.A01(context13, gszA005, 2132034089);
                                                                arrayListA0u.add(C34420GQm.A00(gszA005, "hide_message_request"));
                                                                C18P.A18(c1ye);
                                                            }
                                                            if (A0H()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.publicchats.threadlist.removefrominboxthreadmenuitem.RemoveFromInboxThreadMenuItemImplementation", "getMenuItem");
                                                                RemoveFromInboxThreadMenuItemImplementation removeFromInboxThreadMenuItemImplementation = this.A0M;
                                                                GSZ gsz11 = new GSZ();
                                                                gsz11.A00 = 67;
                                                                gsz11.A05(EnumC34131dQ.A1m);
                                                                GSZ.A03(removeFromInboxThreadMenuItemImplementation.A00, gsz11, 2132031569);
                                                                C34420GQm.A01(gsz11, "RemoveFromInbox", arrayListA0u);
                                                                C18P.A18(c1ye);
                                                            }
                                                            if (A09()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.marketplace.folder.hidemenuitem.HideMarketplaceFolderMenuItem", "getMenuItem");
                                                                Context context14 = this.A01;
                                                                GSZ gszA006 = GSZ.A00(context14);
                                                                gszA006.A00 = 79;
                                                                gszA006.A05(EnumC34131dQ.A31);
                                                                GSZ.A02(context14, gszA006, 2132034091);
                                                                GSZ.A01(context14, gszA006, 2132034090);
                                                                arrayListA0u.add(C34420GQm.A00(gszA006, "hide_marketplace_folder"));
                                                                C18P.A18(c1ye);
                                                            }
                                                            if (A0R()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.threadlist.threaditemmenu.messenger.redleavemenuitem.RedLeaveMenuItemImplementation", "getMenuItem");
                                                                arrayListA0u.add(RedLeaveMenuItemImplementation.A00(this.A01, this.A08));
                                                                C18P.A18(c1ye);
                                                            }
                                                            if (A0N()) {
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
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                throw e4;
                                            }
                                        } else if (A0S()) {
                                        }
                                    } catch (Exception e5) {
                                        throw e5;
                                    }
                                } finally {
                                    th = th;
                                    if (!zA0F) {
                                    }
                                }
                            }
                        } catch (Exception e6) {
                            throw e6;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                } else {
                    if (A0E()) {
                    }
                    if (A0F()) {
                    }
                    if (A07()) {
                    }
                }
            } catch (Throwable th5) {
                th = th5;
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

    /* JADX WARN: Removed duplicated region for block: B:463:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0306 A[Catch: Exception -> 0x08ad, all -> 0x08af, TryCatch #3 {Exception -> 0x08ad, blocks: (B:364:0x0024, B:370:0x0043, B:434:0x023b, B:440:0x025a, B:442:0x0288, B:444:0x028c, B:446:0x02ac, B:448:0x02b8, B:450:0x02bc, B:452:0x02c0, B:453:0x02c9, B:455:0x02cd, B:457:0x02e1, B:459:0x02ea, B:464:0x02f7, B:465:0x0306, B:531:0x04fc, B:577:0x0649, B:589:0x0696, B:611:0x06f8, B:635:0x0787, B:641:0x07d3, B:672:0x08a1), top: B:703:0x0014, outer: #9 }] */
    @Override // p000X.C4ZL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEk(int i) {
        long j;
        boolean zA0F;
        User userA02;
        Bundle bundle;
        ThreadKey threadKey;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadlist.threadmenuitem.ThreadMenuItemInterfaceSpec", "onMenuItemSelected");
        try {
            try {
                try {
                    if (i == 40) {
                        if (A0M()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadlist.threaditemmenu.core.pinmenuitem.PinMenuItemImplementation", "onMenuItemSelected");
                            this.A0O.A01(this.A04, this.A07, this.A08);
                            C18P.A18(c1ye);
                        }
                    } else if (i != 41) {
                        try {
                            try {
                                if (i == 42) {
                                    if (A03()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.bumpedthreads.unbumpmenuitem.UnbumpMenuItemImplementation", "onMenuItemSelected");
                                        UnbumpMenuItemImplementation unbumpMenuItemImplementation = this.A0E;
                                        ThreadSummary threadSummary = unbumpMenuItemImplementation.A08;
                                        boolean zA0a = ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null);
                                        InboxTrackableItem inboxTrackableItem = unbumpMenuItemImplementation.A07;
                                        if (inboxTrackableItem != null && zA0a) {
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put("at", AbstractC33111FkA.A00(C0RG.A0Y));
                                            AbstractC68873Dk.A00(unbumpMenuItemImplementation.A01).A04(inboxTrackableItem, "longpressinbox:unbump", mapA0w);
                                        }
                                        C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(unbumpMenuItemImplementation.A01, 65699);
                                        long jA08 = ECF.A08(threadSummary);
                                        PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(unbumpMenuItemImplementation.A06);
                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35646Gwv(7, jA08, privacyContextA0c, c52742Wq, mailboxFutureImplA04), false);
                                        mailboxFutureImplA04.Cwv(C273418w.A0E(unbumpMenuItemImplementation.A03)).D4A(ECr.A00(unbumpMenuItemImplementation, 23));
                                        if (zA0a) {
                                            EnumC35341fo enumC35341fo = unbumpMenuItemImplementation.A09;
                                            C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(unbumpMenuItemImplementation.A04);
                                            ThreadKey threadKey2 = threadSummary.A0g;
                                            C22724AqU.A01(c22724AqUA0S, new CommunityMessagingLoggerModel(null, null, threadKey2 != null ? C18O.A0g(threadKey2) : null, AbstractC22353AkE.A0y(threadSummary), String.valueOf(jA08), null, "channel_item", enumC35341fo == EnumC35341fo.A0A ? "messenger_inbox" : "channel_list", "hide_shortcut", null, null, null), "long_press");
                                        } else if (C2TH.A06(threadSummary)) {
                                            C273418w.A0G(unbumpMenuItemImplementation.A02);
                                            FbUserSession fbUserSession = unbumpMenuItemImplementation.A01;
                                            long j2 = unbumpMenuItemImplementation.A08.A0i.A04;
                                            C24750yX.A0G(fbUserSession, 0);
                                            C22369AkV.A03(CO7.A0M, Long.valueOf(j2), 218, 2, 97, 2);
                                        }
                                        C18P.A18(c1ye);
                                    }
                                } else if (i != 43) {
                                    try {
                                        try {
                                            if (i == 1) {
                                                if (A0I()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.threadlist.threaditemmenu.core.archivemenuitem.ArchiveMenuItemImplementation", "onMenuItemSelected");
                                                    ArchiveMenuItemImplementation.A01(this.A01, this.A03, this.A04, this.A07, this.A08);
                                                    C18P.A18(c1ye);
                                                }
                                            } else if (i == 35) {
                                                if (A0P()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.threadlist.threaditemmenu.folders.unarchivemenuitem.unarchivemenuitemimplementation.UnarchiveMenuItemImplementation", "onMenuItemSelected");
                                                    UnarchiveMenuItemImplementation.A01(this.A01, this.A03, this.A04, this.A08);
                                                    C18P.A18(c1ye);
                                                }
                                            } else if (i == 71) {
                                                if (A0T()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.wellbeing.selfremediation.groupignore.menuitem.GroupIgnoreMenuItemImplementation", "onMenuItemSelected");
                                                    Context context = this.A01;
                                                    ThreadSummary threadSummary2 = this.A08;
                                                    C0X0 c0x0 = this.A03;
                                                    FbUserSession fbUserSession2 = this.A04;
                                                    C24750yX.A0G(context, 0);
                                                    C18Q.A0W(threadSummary2, c0x0, fbUserSession2);
                                                    CHG chg = MigBottomSheetDialogFragment.A00;
                                                    Bundle bundleA0G = C18N.A0G();
                                                    bundleA0G.putParcelable("param", new OpaqueParcelable(threadSummary2));
                                                    GroupIgnoreNuxFragment groupIgnoreNuxFragment = new GroupIgnoreNuxFragment();
                                                    groupIgnoreNuxFragment.setArguments(bundleA0G);
                                                    if (!C0A8.A01(c0x0) || (bundle = groupIgnoreNuxFragment.mArguments) == null) {
                                                        ((GQY) C1C7.A02(context, fbUserSession2, 100115)).A03(AbstractC22352AkD.A0b(threadSummary2));
                                                        C18P.A18(c1ye);
                                                    } else {
                                                        GroupIgnoreNuxFragment.A06(bundle, groupIgnoreNuxFragment);
                                                        C33971Fz7 c33971Fz7 = (C33971Fz7) AbstractC272018e.A05(100644);
                                                        FbUserSession fbUserSessionA0L = C18P.A0L(groupIgnoreNuxFragment);
                                                        C0M4 c0m4 = c33971Fz7.A00.A00;
                                                        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                                                        C28051Cd c28051Cd = C1DM.A1b;
                                                        if (fbSharedPreferencesA0R.Ac7(c28051Cd, true)) {
                                                            groupIgnoreNuxFragment.A0x(c0x0, "GROUP_IGNORE_NUX_FRAGMENT");
                                                            C18P.A14(c0m4, c28051Cd, false);
                                                            ThreadSummary threadSummary3 = groupIgnoreNuxFragment.A01;
                                                            if (threadSummary3 != null && (threadKey = threadSummary3.A0i) != null) {
                                                                Fi1 fi1 = groupIgnoreNuxFragment.A00;
                                                                if (fi1 == null) {
                                                                    fi1 = (Fi1) AbstractC93744aC.A0a(99645);
                                                                }
                                                                groupIgnoreNuxFragment.A00 = fi1;
                                                                if (fi1 != null) {
                                                                    InterfaceC12540aG interfaceC12540aGA04 = AbstractC22354AkF.A04(fbUserSessionA0L, 0);
                                                                    String strA00 = C18M.A00(1401);
                                                                    C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA04, strA00);
                                                                    if (c62112rgA0A.isSampled()) {
                                                                        c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA00);
                                                                        C2M9 c2m9 = threadKey.A06;
                                                                        if (c2m9 != null) {
                                                                            int iOrdinal = c2m9.ordinal();
                                                                            int i2 = 1;
                                                                            if (iOrdinal != 1) {
                                                                                i2 = 4;
                                                                                if (iOrdinal != 13) {
                                                                                    i2 = 0;
                                                                                }
                                                                            }
                                                                            C62112rg.A07(c62112rgA0A, "thread_type", i2);
                                                                            AbstractC93734aB.A1M(c62112rgA0A, "long_press");
                                                                            c62112rgA0A.Beo();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        C18P.A18(c1ye);
                                                    }
                                                }
                                            } else if (i == 15) {
                                                if (A08()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.integrity.frx.platformreport.platformreportmenuitem.PlatformReportMenuItemImplementation", "onMenuItemSelected");
                                                    PlatformReportMenuItemImplementation.A00(this.A01, this.A03, this.A04, this.A08, this.A0B);
                                                    C18P.A18(c1ye);
                                                }
                                            } else if (i == 45) {
                                                if (A04()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.communitymessaging.pausechat.pausechatthreadmenuitem.PauseChatThreadMenuItemImplementation", "onMenuItemSelected");
                                                    PauseChatThreadMenuItemImplementation pauseChatThreadMenuItemImplementation = this.A0F;
                                                    if (pauseChatThreadMenuItemImplementation.A03.A0i.A17()) {
                                                        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                                                        ThreadSummary threadSummary4 = pauseChatThreadMenuItemImplementation.A03;
                                                        ThreadKey threadKey3 = threadSummary4.A0g;
                                                        String strA0g = threadKey3 != null ? C18O.A0g(threadKey3) : null;
                                                        long j3 = threadSummary4.A06;
                                                        String strValueOf = String.valueOf(j3);
                                                        ThreadKey threadKey4 = threadSummary4.A0i;
                                                        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, C18O.A0g(threadKey4), null, "pause_chat_button", "channel_list_menu", "pause_chat_initiated", null, null, null));
                                                        C26331Cbi c26331Cbi = PauseChatBottomSheet.A05;
                                                        C0X0 c0x02 = pauseChatThreadMenuItemImplementation.A01;
                                                        String str = threadSummary4.A1s;
                                                        if (str == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        PauseChatBottomSheetParams pauseChatBottomSheetParams = new PauseChatBottomSheetParams(threadKey4, str, String.valueOf(threadKey3 != null ? C18O.A0g(threadKey3) : null), "channel_list_menu", j3);
                                                        C24750yX.A0G(c0x02, 0);
                                                        PauseChatBottomSheet pauseChatBottomSheet = new PauseChatBottomSheet();
                                                        AbstractC22362AkN.A19(pauseChatBottomSheet, "bottom_sheet_params", pauseChatBottomSheetParams);
                                                        pauseChatBottomSheet.A0x(c0x02, "PauseChatBottomSheet");
                                                    } else {
                                                        AbstractC272018e.A05(100438);
                                                        Context context2 = pauseChatThreadMenuItemImplementation.A00;
                                                        FbUserSession fbUserSession3 = pauseChatThreadMenuItemImplementation.A02;
                                                        Ff1 ff1A00 = GFT.A00(context2, fbUserSession3, "thread_menu");
                                                        ThreadSummary threadSummary5 = pauseChatThreadMenuItemImplementation.A03;
                                                        ff1A00.A00(context2, threadSummary5);
                                                        if (C2TH.A08(threadSummary5)) {
                                                            ECI.A0S().A0J(fbUserSession3, "messenger_inbox", "long_press_options", threadSummary5.A0i.A04);
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                            } else if (i == 46) {
                                                if (A05()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.communitymessaging.pausechat.unpausechatthreadmenuitem.UnpauseChatThreadMenuItemImplementation", "onMenuItemSelected");
                                                    UnpauseChatThreadMenuItemImplementation unpauseChatThreadMenuItemImplementation = this.A0G;
                                                    ThreadSummary threadSummary6 = unpauseChatThreadMenuItemImplementation.A02;
                                                    ThreadKey threadKey5 = threadSummary6.A0i;
                                                    if (threadKey5.A17()) {
                                                        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(threadSummary6.A0g), AbstractC22353AkE.A0y(threadSummary6), threadKey5.toString(), null, "resume_chat_button", "channel_list_menu", AbstractC165597oP.A00(222), null, null, null));
                                                    }
                                                    AbstractC272018e.A05(100439);
                                                    Context context3 = unpauseChatThreadMenuItemImplementation.A00;
                                                    C34384GKz c34384GKz = new C34384GKz(context3, "thread_menu");
                                                    FbUserSession fbUserSession4 = unpauseChatThreadMenuItemImplementation.A01;
                                                    c34384GKz.A02(context3, fbUserSession4, threadSummary6);
                                                    if (C2TH.A08(threadSummary6)) {
                                                        ECI.A0S().A0K(fbUserSession4, "messenger_inbox", "long_press_options", threadKey5.A04);
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                            } else if (i == 52) {
                                                if (A0G()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.publicchats.threadlist.invites.declineinvitethreadmenuitem.DeclineInviteThreadMenuItemImplementation", "onMenuItemSelected");
                                                    DeclineInviteThreadMenuItemImplementation declineInviteThreadMenuItemImplementation = this.A0L;
                                                    C22369AkV c22369AkV = C22369AkV.A00;
                                                    ThreadSummary threadSummary7 = declineInviteThreadMenuItemImplementation.A02;
                                                    long j4 = threadSummary7.A0i.A04;
                                                    String strA002 = C18M.A00(213);
                                                    c22369AkV.A09(j4, strA002);
                                                    SJ0 sj0 = (SJ0) AbstractC29061Hl.A06(declineInviteThreadMenuItemImplementation.A01, 68617);
                                                    Long lValueOf = Long.valueOf(j4);
                                                    Uri uri = threadSummary7.A0R;
                                                    sj0.A02(null, lValueOf, uri != null ? uri.toString() : null, strA002, 3);
                                                    C18P.A18(c1ye);
                                                }
                                            } else if (i != 33) {
                                                try {
                                                    try {
                                                        if (i == 22) {
                                                            if (A0U()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoregroupmenuitem.IgnoreGroupMenuItemImplementation", "onMenuItemSelected");
                                                                this.A0S.A01(this.A03, this.A08);
                                                            }
                                                        } else if (i == 36) {
                                                            if (A06()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.groups.core.addmembersmenuitem.AddMembersMenuItemImplementation", "onMenuItemSelected");
                                                                this.A0H.A01(this.A01, this.A02, this.A08);
                                                            }
                                                        } else if (i == 4) {
                                                            if (A0Q()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.threadlist.threaditemmenu.messenger.leavemenuitem.LeaveMenuItemImplementation", "onMenuItemSelected");
                                                                this.A0Q.A01(this.A01, this.A03, this.A04, this.A08);
                                                            }
                                                        } else if (i == 3) {
                                                            if (A0E()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.notify.mute.mutemenuitem.MuteMenuItemImplementation", "onMenuItemSelected");
                                                                MuteMenuItemImplementation.A00(this.A01, this.A03, this.A04, this.A07, this.A08);
                                                            }
                                                        } else if (i == 7) {
                                                            if (A0F()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.notify.mute.unmutemenuitem.UnmuteMenuItemImplementation", "onMenuItemSelected");
                                                                UnmuteMenuItemImplementation.A00(this.A01, this.A03, this.A04, this.A07, this.A08);
                                                            }
                                                        } else if (i == 38) {
                                                            if (A07()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.groups.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation", "onMenuItemSelected");
                                                                this.A0I.A01(this.A01, this.A04, this.A08, this.A0B);
                                                            }
                                                        } else if (i == 2) {
                                                            if (A01()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.chatheads.core.threadmenuitem.OpenChatHeadsMenuItemImplementation", "onMenuItemSelected");
                                                                Context context4 = this.A01;
                                                                ThreadSummary threadSummary8 = this.A08;
                                                                C0X0 c0x03 = this.A03;
                                                                FbUserSession fbUserSession5 = this.A04;
                                                                C24750yX.A0G(context4, 0);
                                                                AbstractC93764aE.A0k(1, threadSummary8, c0x03, fbUserSession5);
                                                                AbstractC272018e.A05(101073);
                                                                GIQ giq = (GIQ) C272118f.A01(100092);
                                                                C24750yX.A0G(C0RG.A00, 2);
                                                                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary8);
                                                                int iA03 = C18O.A03(threadKeyA0b);
                                                                C0M4 c0m42 = giq.A01.A00;
                                                                if (C18N.A0W(c0m42).isMarkerOn(5512986, iA03)) {
                                                                    GIQ.A00(giq, iA03);
                                                                    C18N.A0W(c0m42).markerEnd(5512986, iA03, (short) 10086);
                                                                }
                                                                C18N.A0W(c0m42).markerStart(5512986, iA03);
                                                                C18N.A0W(c0m42).markerAnnotate(5512986, iA03, "thread_type", threadKeyA0b.A06.name());
                                                                C18N.A0W(c0m42).markerAnnotate(5512986, iA03, "entrypoint", "CHAT_HEADS_MENU");
                                                                synchronized (giq) {
                                                                    RunnableC36013HBh runnableC36013HBh = new RunnableC36013HBh(giq, iA03);
                                                                    giq.A02.put(Integer.valueOf(iA03), runnableC36013HBh);
                                                                    C273418w.A07(giq.A00).A08(runnableC36013HBh, LocationComponentOptions.STALE_STATE_DELAY_MS);
                                                                }
                                                                ((C30299EHe) AbstractC272018e.A07(context4, 66697)).A02(new Gk0(0, fbUserSession5, giq, threadSummary8, c0x03, context4), threadSummary8);
                                                            }
                                                        } else if (i == 8) {
                                                            if (A0K()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.threadlist.threaditemmenu.core.markreadmenuitem.MarkReadMenuItemImplementation", "onMenuItemSelected");
                                                                MarkReadMenuItemImplementation.A00(this.A01, this.A03, this.A04, this.A08);
                                                            }
                                                        } else if (i == 9) {
                                                            if (A0L()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.threadlist.threaditemmenu.core.markunreadmenuitem.MarkUnreadMenuItemImplementation", "onMenuItemSelected");
                                                                ThreadSummary threadSummary9 = this.A08;
                                                                FbUserSession fbUserSession6 = this.A04;
                                                                boolean zA0Q = C24750yX.A0Q(0, threadSummary9, fbUserSession6);
                                                                C117575fp c117575fp = (C117575fp) C1C7.A05(fbUserSession6, 49297);
                                                                c117575fp.A03.get();
                                                                C117575fp.A01(threadSummary9, c117575fp, false, zA0Q);
                                                            }
                                                        } else if (i == 75) {
                                                            if (A0D()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.nativepagereply.spam.spamfolder.menuitem.SpamMoveThreadMenuItem", "onMenuItemSelected");
                                                                SpamMoveThreadMenuItem.A01(this.A01, this.A03, this.A04, this.A08);
                                                            }
                                                        } else if (i == 39) {
                                                            if (A0W()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.wellbeing.selfremediation.restrict.threadmenuitem.RestrictThreadMenuItem", "onMenuItemSelected");
                                                                RestrictThreadMenuItem.A01(this.A01, this.A03, this.A04, this.A08, this.A0B);
                                                            }
                                                        } else if (i == 20) {
                                                            if (A0V()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.ignoremenuitem.IgnoreMessagesMenuItemImplementation", "onMenuItemSelected");
                                                                this.A0T.A01(this.A03, this.A08);
                                                            }
                                                        } else if (i == 10) {
                                                            if (A0S()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockmessagesmenuitem.BlockMessagesMenuItemImplementation", "onMenuItemSelected");
                                                                this.A0R.A01(this.A03, this.A08, this.A0B);
                                                            }
                                                        } else if (i == 34) {
                                                            if (A0C()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.nativepagereply.core.integrity.pagebanmenuitem.PageBanMenuItemImplementation", "onMenuItemSelected");
                                                                PageBanMenuItemImplementation pageBanMenuItemImplementation = this.A0K;
                                                                FbUserSession fbUserSession7 = pageBanMenuItemImplementation.A02;
                                                                C1072752b c1072752b = (C1072752b) AbstractC29061Hl.A06(fbUserSession7, 49244);
                                                                ThreadSummary threadSummary10 = pageBanMenuItemImplementation.A03;
                                                                if (threadSummary10 == null || (userA02 = c1072752b.A02(threadSummary10.A0i)) == null) {
                                                                    throw AnonymousClass001.A0O();
                                                                }
                                                                ((C34424GQq) C273318u.A05(pageBanMenuItemImplementation.A00, 99573)).A07(pageBanMenuItemImplementation.A01, fbUserSession7, pageBanMenuItemImplementation.A03, FNA.A0I, userA02);
                                                            }
                                                        } else if (i == 47) {
                                                            if (A0A()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.msys.thread.platypustoggle.platypustoggleinboxmenuitem.PlatypusToggleInboxMenuItem", "onMenuItemSelected");
                                                                PlatypusToggleInboxMenuItem platypusToggleInboxMenuItem = this.A0J;
                                                                ((GCC) C273418w.A0D(platypusToggleInboxMenuItem.A02)).A00(platypusToggleInboxMenuItem.A00, AbstractC22352AkD.A0b(platypusToggleInboxMenuItem.A03), false);
                                                            }
                                                        } else if (i == 55) {
                                                            if (A0B()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.inboxmenuentrypoint.TASInboxMenuItem", "onMenuItemSelected");
                                                                Context context5 = this.A01;
                                                                ThreadSummary threadSummary11 = this.A08;
                                                                C0X0 c0x04 = this.A03;
                                                                FbUserSession fbUserSession8 = this.A04;
                                                                C24750yX.A0I(context5, threadSummary11);
                                                                C18O.A1L(c0x04, 2, fbUserSession8);
                                                                C182928jD c182928jD = (C182928jD) AbstractC272018e.A05(68084);
                                                                ThreadKey threadKey6 = threadSummary11.A0i;
                                                                C182928jD.A00(EnumC182938jE.CLICK, EnumC182948jF.THREADCELL_MENU_ENTRYPOINT, c182928jD, String.valueOf(threadKey6.A05), AbstractC93734aB.A15(threadKey6));
                                                                ((C41H) AbstractC272018e.A05(68085)).A00(context5, c0x04, threadKey6, "thread_cell");
                                                            }
                                                        } else if (i == 63) {
                                                            if (A0X()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.hidemenuitem.HideMessageRequestFolderMenuItem", "onMenuItemSelected");
                                                                HideMessageRequestFolderMenuItem.A00(this.A01, this.A04, this.A08);
                                                            }
                                                        } else if (i == 67) {
                                                            if (A0H()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.publicchats.threadlist.removefrominboxthreadmenuitem.RemoveFromInboxThreadMenuItemImplementation", "onMenuItemSelected");
                                                                RemoveFromInboxThreadMenuItemImplementation removeFromInboxThreadMenuItemImplementation = this.A0M;
                                                                AbstractC272018e.A05(68401);
                                                                Context context6 = removeFromInboxThreadMenuItemImplementation.A00;
                                                                C273418w c273418wA01 = C273318u.A01(context6, 66203);
                                                                String str2 = removeFromInboxThreadMenuItemImplementation.A02.A1s;
                                                                C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context6, c273418wA01);
                                                                AbstractC22355AkG.A14(context6.getResources(), c23061AwOA0U, 2132031568);
                                                                c23061AwOA0U.A0J((str2 == null || str2.length() != 0) ? context6.getResources().getString(2132031565) : context6.getResources().getString(2132031564, str2));
                                                                GUS.A01(c23061AwOA0U, context6.getResources().getString(2132031567), removeFromInboxThreadMenuItemImplementation, 77);
                                                                c23061AwOA0U.A0F(GUE.A00, context6.getResources().getString(2132031566));
                                                                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0U.A0L();
                                                                dialogInterfaceC37358HogA0L.setOnShowListener(new GUW(dialogInterfaceC37358HogA0L, c273418wA01, 1));
                                                                dialogInterfaceC37358HogA0L.show();
                                                            }
                                                        } else if (i == 79) {
                                                            if (A09()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.marketplace.folder.hidemenuitem.HideMarketplaceFolderMenuItem", "onMenuItemSelected");
                                                                HideMarketplaceFolderMenuItem.A00(this.A04);
                                                            }
                                                        } else if (i == 80) {
                                                            if (A0R()) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.threadlist.threaditemmenu.messenger.redleavemenuitem.RedLeaveMenuItemImplementation", "onMenuItemSelected");
                                                                RedLeaveMenuItemImplementation.A01(this.A01, this.A03, this.A04, this.A08);
                                                            }
                                                        } else if (i == 81 && A0N()) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.threadlist.threaditemmenu.core.reddeletemenuitem.RedDeleteMenuItemImplementation", "onMenuItemSelected");
                                                            RedDeleteMenuItemImplementation.A01(this.A01, this.A03, this.A04, this.A05, this.A08, this.A0A);
                                                        }
                                                        C18P.A18(c1ye);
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
                                                c1ye.A04("messaging.threadlist.threaditemmenu.core.deletemenuitem.DeleteMenuItemImplementation", "onMenuItemSelected");
                                                this.A0N.A02(this.A01, this.A03, this.A04, this.A05, this.A08, this.A0A);
                                                C18P.A18(c1ye);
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
                                } else if (A02()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.bumpedthreads.bumpmenuitem.BumpMenuItemImplementation", "onMenuItemSelected");
                                    BumpMenuItemImplementation bumpMenuItemImplementation = this.A0D;
                                    ThreadSummary threadSummary12 = bumpMenuItemImplementation.A07;
                                    boolean zA0a2 = ThreadKey.A0a(threadSummary12 != null ? threadSummary12.A0i : null);
                                    InboxTrackableItem inboxTrackableItem2 = bumpMenuItemImplementation.A06;
                                    if (inboxTrackableItem2 != null && zA0a2) {
                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                        mapA0w2.put("at", AbstractC33111FkA.A00(C0RG.A0j));
                                        AbstractC68873Dk.A00(bumpMenuItemImplementation.A01).A04(inboxTrackableItem2, "longpressinbox:bump", mapA0w2);
                                    }
                                    C52742Wq c52742Wq2 = (C52742Wq) AbstractC29061Hl.A06(bumpMenuItemImplementation.A01, 65699);
                                    long jA082 = ECF.A08(threadSummary12);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, C35681Gye.A00(c52742Wq2, mailboxFutureImplA042, 12, jA082), false);
                                    mailboxFutureImplA042.Cwv(C273418w.A0E(bumpMenuItemImplementation.A03)).D4A(ECr.A00(bumpMenuItemImplementation, 20));
                                    if (zA0a2) {
                                        C22724AqU c22724AqUA0S2 = AbstractC22357AkI.A0S(bumpMenuItemImplementation.A04);
                                        ThreadKey threadKey7 = threadSummary12.A0g;
                                        C22724AqU.A01(c22724AqUA0S2, new CommunityMessagingLoggerModel(null, null, threadKey7 != null ? C18O.A0g(threadKey7) : null, AbstractC22353AkE.A0y(threadSummary12), String.valueOf(jA082), null, "channel_item", "channel_list", "add_to_shortcut", null, null, null), "long_press");
                                    } else if (C2TH.A06(threadSummary12)) {
                                        C273418w.A0G(bumpMenuItemImplementation.A02);
                                        FbUserSession fbUserSession9 = bumpMenuItemImplementation.A01;
                                        long j5 = bumpMenuItemImplementation.A07.A0i.A04;
                                        C24750yX.A0G(fbUserSession9, 0);
                                        C22369AkV.A03(CO7.A0M, Long.valueOf(j5), 218, 2, 97, 2);
                                    }
                                    C18P.A18(c1ye);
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
                    } else if (A0O()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.threadlist.threaditemmenu.core.unpinmenuitem.UnpinMenuItemImplementation", "onMenuItemSelected");
                        this.A0P.A01(this.A04, this.A07, this.A08);
                        C18P.A18(c1ye);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        } catch (Exception e4) {
            throw e4;
        }
    }
}
