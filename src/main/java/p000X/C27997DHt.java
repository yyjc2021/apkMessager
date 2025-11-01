package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.cancelchatcaptaininvite.CancelChatCaptainInviteImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.invitechatcaptain.InviteChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.removechatcaptain.RemoveChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.addmoderatormenuitem.AddModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.banmemberfromchat.BanMemberFromChatImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.blockmember.BlockMemberCommunityActionsMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.blockmemberfromgroupmenuitem.BlockMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.canceladmininvitemenuitem.CancelAdminInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.cancelmoderatorinvitemenuitem.CancelModeratorInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.leavechat.LeaveChatImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.mutememberfromgroupmenuitem.MuteMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.promotemembertoadminmenuitem.PromoteMemberToAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromgroupmenuitem.RemoveMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.resetcommunitynicknamemenuitem.ResetCommunityNicknameMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.unmutememberfromgroupmenuitem.UnmuteMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHt */
/* loaded from: classes6.dex */
public final class C27997DHt implements InterfaceC36327HOc {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public LifecycleOwner A03;
    public FbUserSession A04;
    public C4H2 A05;
    public InterfaceC875145m A06;
    public C41681s6 A07;
    public C26140CTq A08;
    public C1YE A09;
    public EBN A0A;
    public MigColorScheme A0B;
    public User A0C;
    public CancelChatCaptainInviteImplementation A0D;
    public InviteChatCaptainImplementation A0E;
    public RemoveChatCaptainImplementation A0F;
    public AddModeratorMenuItemImplementation A0G;
    public BanMemberFromChatImplementation A0H;
    public BlockMemberCommunityActionsMenuItemImplementation A0I;
    public BlockMemberFromGroupMenuItemImplementation A0J;
    public CancelAdminInviteMenuItemImplementation A0K;
    public CancelModeratorInviteMenuItemImplementation A0L;
    public LeaveChatImplementation A0M;
    public MuteMemberFromGroupMenuItemImplementation A0N;
    public PromoteMemberToAdminMenuItemImplementation A0O;
    public RemoveAdminMenuItemImplementation A0P;
    public RemoveMemberFromChatMenuItemImplementation A0Q;
    public RemoveMemberFromGroupMenuItemImplementation A0R;
    public RemoveModeratorMenuItemImplementation A0S;
    public ResetCommunityNicknameMenuItemImplementation A0T;
    public UnmuteMemberFromGroupMenuItemImplementation A0U;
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

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A0C()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A08()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0D()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A04()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A0G()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A09()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A02()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A03()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A01()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A0H()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A0B()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0I()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A0E()) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (A05()) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (A0F()) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (A07()) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (A0A()) {
                i19 = i18 + 1;
            }
            this.A00 = i19;
            i2 = i19;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00ac A[Catch: Exception -> 0x00b1, all -> 0x00b7, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b1, blocks: (B:51:0x0012, B:53:0x0016, B:55:0x001c, B:63:0x0036, B:65:0x004d, B:67:0x0053, B:69:0x0059, B:71:0x005d, B:73:0x0061, B:74:0x0065, B:76:0x006d, B:78:0x00ac, B:56:0x0021, B:58:0x0027, B:60:0x002b, B:61:0x0030), top: B:90:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Long l;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.chatcaptain.cancelchatcaptaininvite.CancelChatCaptainInviteImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.chatcaptain.CommunitymessagingChatcaptainKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180978fL.A00 != i || (bool = AbstractC180978fL.A01) == null) ? AbstractC180978fL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        if (c26140CTq.A02 == null || !DA9.A01(fbUserSession, c26140CTq) || DA9.A03(fbUserSession, user)) {
                            this.A0V = C1Y5.A03;
                        } else {
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 15)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                LifecycleOwner lifecycleOwner = this.A03;
                                EBN ebn = this.A0A;
                                C0X0 c0x0 = this.A02;
                                AbstractC165627oS.A1R(c41681s6, migColorScheme, 3);
                                AbstractC93754aD.A1M(lifecycleOwner, ebn);
                                C24750yX.A0G(c0x0, 8);
                                CancelChatCaptainInviteImplementation cancelChatCaptainInviteImplementation = new CancelChatCaptainInviteImplementation();
                                cancelChatCaptainInviteImplementation.A00 = context;
                                cancelChatCaptainInviteImplementation.A05 = c41681s6;
                                cancelChatCaptainInviteImplementation.A08 = migColorScheme;
                                cancelChatCaptainInviteImplementation.A09 = user;
                                cancelChatCaptainInviteImplementation.A02 = lifecycleOwner;
                                cancelChatCaptainInviteImplementation.A07 = ebn;
                                cancelChatCaptainInviteImplementation.A06 = c26140CTq;
                                cancelChatCaptainInviteImplementation.A01 = c0x0;
                                cancelChatCaptainInviteImplementation.A03 = fbUserSession;
                                cancelChatCaptainInviteImplementation.A04 = AbstractC22354AkF.A0S();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0D = cancelChatCaptainInviteImplementation;
                                this.A0V = C1Y5.A02;
                            }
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

    /* JADX WARN: Removed duplicated region for block: B:78:0x00ac A[Catch: Exception -> 0x00b1, all -> 0x00b7, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b1, blocks: (B:51:0x0012, B:53:0x0016, B:55:0x001c, B:63:0x0036, B:65:0x004d, B:67:0x0053, B:69:0x0059, B:71:0x005d, B:73:0x0061, B:74:0x0065, B:76:0x006d, B:78:0x00ac, B:56:0x0021, B:58:0x0027, B:60:0x002b, B:61:0x0030), top: B:90:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Long l;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.chatcaptain.invitechatcaptain.InviteChatCaptainImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.chatcaptain.CommunitymessagingChatcaptainKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180978fL.A00 != i || (bool = AbstractC180978fL.A01) == null) ? AbstractC180978fL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        if (c26140CTq.A02 == null || !DA9.A01(fbUserSession, c26140CTq) || DA9.A03(fbUserSession, user)) {
                            this.A0W = C1Y5.A03;
                        } else {
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 13)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                LifecycleOwner lifecycleOwner = this.A03;
                                EBN ebn = this.A0A;
                                C0X0 c0x0 = this.A02;
                                AbstractC165627oS.A1R(c41681s6, migColorScheme, 3);
                                AbstractC93754aD.A1M(lifecycleOwner, ebn);
                                C24750yX.A0G(c0x0, 8);
                                InviteChatCaptainImplementation inviteChatCaptainImplementation = new InviteChatCaptainImplementation();
                                inviteChatCaptainImplementation.A00 = context;
                                inviteChatCaptainImplementation.A05 = c41681s6;
                                inviteChatCaptainImplementation.A08 = migColorScheme;
                                inviteChatCaptainImplementation.A09 = user;
                                inviteChatCaptainImplementation.A02 = lifecycleOwner;
                                inviteChatCaptainImplementation.A07 = ebn;
                                inviteChatCaptainImplementation.A06 = c26140CTq;
                                inviteChatCaptainImplementation.A01 = c0x0;
                                inviteChatCaptainImplementation.A03 = fbUserSession;
                                inviteChatCaptainImplementation.A04 = AbstractC22354AkF.A0S();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0E = inviteChatCaptainImplementation;
                                this.A0W = C1Y5.A02;
                            }
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:78:0x00ac A[Catch: Exception -> 0x00b1, all -> 0x00b7, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b1, blocks: (B:51:0x0012, B:53:0x0016, B:55:0x001c, B:63:0x0036, B:65:0x004d, B:67:0x0053, B:69:0x0059, B:71:0x005d, B:73:0x0061, B:74:0x0065, B:76:0x006d, B:78:0x00ac, B:56:0x0021, B:58:0x0027, B:60:0x002b, B:61:0x0030), top: B:90:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Long l;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.chatcaptain.removechatcaptain.RemoveChatCaptainImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.chatcaptain.CommunitymessagingChatcaptainKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180978fL.A00 != i || (bool = AbstractC180978fL.A01) == null) ? AbstractC180978fL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        if (c26140CTq.A02 == null || !DA9.A01(fbUserSession, c26140CTq) || DA9.A03(fbUserSession, user)) {
                            this.A0X = C1Y5.A03;
                        } else {
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 14)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                LifecycleOwner lifecycleOwner = this.A03;
                                EBN ebn = this.A0A;
                                C0X0 c0x0 = this.A02;
                                AbstractC165627oS.A1R(c41681s6, migColorScheme, 3);
                                AbstractC93754aD.A1M(lifecycleOwner, ebn);
                                C24750yX.A0G(c0x0, 8);
                                RemoveChatCaptainImplementation removeChatCaptainImplementation = new RemoveChatCaptainImplementation();
                                removeChatCaptainImplementation.A00 = context;
                                removeChatCaptainImplementation.A05 = c41681s6;
                                removeChatCaptainImplementation.A08 = migColorScheme;
                                removeChatCaptainImplementation.A09 = user;
                                removeChatCaptainImplementation.A02 = lifecycleOwner;
                                removeChatCaptainImplementation.A07 = ebn;
                                removeChatCaptainImplementation.A06 = c26140CTq;
                                removeChatCaptainImplementation.A01 = c0x0;
                                removeChatCaptainImplementation.A03 = fbUserSession;
                                removeChatCaptainImplementation.A04 = AbstractC22354AkF.A0S();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0F = removeChatCaptainImplementation;
                                this.A0X = C1Y5.A02;
                            }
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

    /* JADX WARN: Removed duplicated region for block: B:64:0x009d A[Catch: Exception -> 0x00a2, all -> 0x00a8, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a2, blocks: (B:44:0x0012, B:46:0x0016, B:48:0x001c, B:51:0x0027, B:53:0x0048, B:55:0x004e, B:57:0x0052, B:59:0x0056, B:60:0x005a, B:62:0x0062, B:64:0x009d, B:49:0x0021), top: B:76:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Long l;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.addmoderatormenuitem.AddModeratorMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        AbstractC272018e.A05(83069);
                        if (!DA9.A02(fbUserSession, c26140CTq, 12) || DA9.A03(fbUserSession, user)) {
                            this.A0Y = C1Y5.A03;
                        } else {
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? -1L : l.longValue(), 8)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                EBN ebn = this.A0A;
                                C0X0 c0x0 = this.A02;
                                C24750yX.A0G(c41681s6, 2);
                                C18O.A1M(migColorScheme, 3, ebn);
                                C24750yX.A0G(c0x0, 7);
                                AddModeratorMenuItemImplementation addModeratorMenuItemImplementation = new AddModeratorMenuItemImplementation();
                                addModeratorMenuItemImplementation.A02 = context;
                                addModeratorMenuItemImplementation.A06 = c41681s6;
                                addModeratorMenuItemImplementation.A09 = migColorScheme;
                                addModeratorMenuItemImplementation.A08 = ebn;
                                addModeratorMenuItemImplementation.A0A = user;
                                addModeratorMenuItemImplementation.A07 = c26140CTq;
                                addModeratorMenuItemImplementation.A03 = c0x0;
                                addModeratorMenuItemImplementation.A04 = fbUserSession;
                                addModeratorMenuItemImplementation.A05 = AbstractC22354AkF.A0S();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0G = addModeratorMenuItemImplementation;
                                this.A0Y = C1Y5.A02;
                            }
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

    /* JADX WARN: Removed duplicated region for block: B:72:0x009c A[Catch: Exception -> 0x00a1, all -> 0x00a7, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a1, blocks: (B:48:0x0012, B:50:0x0016, B:52:0x001c, B:55:0x0027, B:57:0x0038, B:59:0x0043, B:61:0x0049, B:63:0x0052, B:65:0x0059, B:67:0x005d, B:68:0x0061, B:70:0x0069, B:72:0x009c, B:53:0x0021), top: B:84:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Long l;
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.banmemberfromchat.BanMemberFromChatImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        ThreadSummary threadSummary = c26140CTq.A02;
                        if (threadSummary != null) {
                            C271918d c271918dA00 = C271918d.A00(83069);
                            ThreadKey threadKey = threadSummary.A0i;
                            if (threadKey == null || !threadKey.A17()) {
                                this.A0Z = C1Y5.A03;
                            } else {
                                c271918dA00.get();
                                if (!DA9.A03(fbUserSession, user)) {
                                    c271918dA00.get();
                                    MemberActionsState memberActionsState = c26140CTq.A00;
                                    if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 16)) {
                                        C41681s6 c41681s6 = this.A07;
                                        MigColorScheme migColorScheme = this.A0B;
                                        C0X0 c0x0 = this.A02;
                                        EBN ebn = this.A0A;
                                        C24750yX.A0G(c41681s6, 2);
                                        C18O.A1M(migColorScheme, 3, c0x0);
                                        C24750yX.A0G(ebn, 7);
                                        BanMemberFromChatImplementation banMemberFromChatImplementation = new BanMemberFromChatImplementation();
                                        banMemberFromChatImplementation.A01 = fbUserSession;
                                        banMemberFromChatImplementation.A02 = c41681s6;
                                        banMemberFromChatImplementation.A05 = migColorScheme;
                                        banMemberFromChatImplementation.A00 = c0x0;
                                        banMemberFromChatImplementation.A06 = user;
                                        banMemberFromChatImplementation.A03 = c26140CTq;
                                        banMemberFromChatImplementation.A04 = ebn;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0H = banMemberFromChatImplementation;
                                        this.A0Z = C1Y5.A02;
                                    }
                                }
                            }
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:95:0x00de A[Catch: Exception -> 0x00e3, all -> 0x00e9, TRY_LEAVE, TryCatch #2 {Exception -> 0x00e3, blocks: (B:62:0x0012, B:64:0x0016, B:66:0x001c, B:69:0x0027, B:71:0x004c, B:73:0x0050, B:75:0x005a, B:77:0x0062, B:80:0x007b, B:81:0x009f, B:83:0x00a5, B:85:0x00b3, B:86:0x00b7, B:88:0x00bd, B:90:0x00cb, B:92:0x00d5, B:94:0x00dd, B:95:0x00de, B:67:0x0021), top: B:107:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.blockmember.BlockMemberCommunityActionsMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        AbstractC93764aE.A0j(1, c26140CTq, user, fbUserSession);
                        String str = ((FbUserSessionImpl) fbUserSession).A00;
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        C271918d c271918dA00 = C271918d.A00(83067);
                        EnumC28011By enumC28011By = c26140CTq.A01;
                        if ((enumC28011By == EnumC28011By.A0F || enumC28011By == EnumC28011By.A0E) && !user.A0r.A00(77)) {
                            String str2 = user.A17;
                            if (!C24750yX.areEqual(str, str2)) {
                                C52712Wn c52712Wn = (C52712Wn) c29931LmA0L.get();
                                c271918dA00.get();
                                if (c52712Wn.A00(11, C27815D5q.A00(c26140CTq))) {
                                    List listA0N = AbstractC18130li.A0N(C18O.A0k(AbstractC93744aC.A0L(((C22937Au9) C272118f.A01(82551)).A02), 36877735972569917L), new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA0N);
                                    Iterator it = listA0N.iterator();
                                    while (it.hasNext()) {
                                        Long lA0g = AbstractC18180ln.A0g(AbstractC93744aC.A0r(AnonymousClass001.A0h(it)));
                                        arrayListA1R.add(lA0g != null ? lA0g.toString() : null);
                                    }
                                    if (AbstractC12100Xa.A0x(AbstractC12100Xa.A0j(arrayListA1R)).contains(str2)) {
                                        this.A0a = C1Y5.A03;
                                    } else {
                                        BlockMemberCommunityActionsMenuItemImplementation blockMemberCommunityActionsMenuItemImplementation = new BlockMemberCommunityActionsMenuItemImplementation();
                                        blockMemberCommunityActionsMenuItemImplementation.A00 = fbUserSession;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0I = blockMemberCommunityActionsMenuItemImplementation;
                                        this.A0a = C1Y5.A02;
                                    }
                                }
                            }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x006c, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Boolean boolBZU;
        if (this.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.blockmemberfromgroupmenuitem.BlockMemberFromGroupMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC26338Cbq.A00(context, fbUserSession, c26140CTq, user)) {
                            C41681s6 c41681s6 = this.A07;
                            MigColorScheme migColorScheme = this.A0B;
                            C0X0 c0x0 = this.A02;
                            EBN ebn = this.A0A;
                            C24750yX.A0G(context, 1);
                            AbstractC22363AkO.A1V(c41681s6, migColorScheme, c0x0, user, c26140CTq);
                            AbstractC22360AkL.A1Q(ebn, fbUserSession);
                            BlockMemberFromGroupMenuItemImplementation blockMemberFromGroupMenuItemImplementation = new BlockMemberFromGroupMenuItemImplementation();
                            blockMemberFromGroupMenuItemImplementation.A01 = context;
                            blockMemberFromGroupMenuItemImplementation.A04 = c41681s6;
                            blockMemberFromGroupMenuItemImplementation.A07 = migColorScheme;
                            blockMemberFromGroupMenuItemImplementation.A02 = c0x0;
                            blockMemberFromGroupMenuItemImplementation.A08 = user;
                            blockMemberFromGroupMenuItemImplementation.A05 = c26140CTq;
                            blockMemberFromGroupMenuItemImplementation.A06 = ebn;
                            blockMemberFromGroupMenuItemImplementation.A03 = fbUserSession;
                            blockMemberFromGroupMenuItemImplementation.A0A = new C23370uy();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = blockMemberFromGroupMenuItemImplementation;
                            this.A0b = C1Y5.A02;
                        } else {
                            this.A0b = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:65:0x00a2 A[Catch: Exception -> 0x00a7, all -> 0x00ad, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a7, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:52:0x0027, B:54:0x0040, B:56:0x0046, B:58:0x004a, B:60:0x004e, B:61:0x0052, B:63:0x0059, B:65:0x00a2, B:50:0x0021), top: B:77:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Long l;
        Boolean boolBZU;
        if (this.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.canceladmininvitemenuitem.CancelAdminInviteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        if (!DA9.A01(fbUserSession, c26140CTq) || DA9.A03(fbUserSession, user)) {
                            this.A0c = C1Y5.A03;
                        } else {
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 6)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                EBN ebn = this.A0A;
                                C0X0 c0x0 = this.A02;
                                C24750yX.A0G(c41681s6, 2);
                                C18O.A1N(migColorScheme, 3, ebn);
                                C24750yX.A0G(c0x0, 7);
                                CancelAdminInviteMenuItemImplementation cancelAdminInviteMenuItemImplementation = new CancelAdminInviteMenuItemImplementation();
                                cancelAdminInviteMenuItemImplementation.A00 = context;
                                cancelAdminInviteMenuItemImplementation.A04 = c41681s6;
                                cancelAdminInviteMenuItemImplementation.A07 = migColorScheme;
                                cancelAdminInviteMenuItemImplementation.A08 = user;
                                cancelAdminInviteMenuItemImplementation.A06 = ebn;
                                cancelAdminInviteMenuItemImplementation.A05 = c26140CTq;
                                cancelAdminInviteMenuItemImplementation.A01 = c0x0;
                                cancelAdminInviteMenuItemImplementation.A02 = fbUserSession;
                                cancelAdminInviteMenuItemImplementation.A03 = AbstractC22354AkF.A0S();
                                cancelAdminInviteMenuItemImplementation.A0A = new C23370uy();
                                cancelAdminInviteMenuItemImplementation.A0B = new C23370uy();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0K = cancelAdminInviteMenuItemImplementation;
                                this.A0c = C1Y5.A02;
                            }
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab A[Catch: Exception -> 0x00b0, all -> 0x00b6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00b0, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:52:0x0027, B:54:0x0048, B:56:0x004e, B:58:0x0052, B:60:0x0056, B:61:0x005a, B:63:0x0062, B:65:0x00ab, B:50:0x0021), top: B:77:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Long l;
        Boolean boolBZU;
        if (this.A0d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.cancelmoderatorinvitemenuitem.CancelModeratorInviteMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        AbstractC272018e.A05(83069);
                        if (!DA9.A02(fbUserSession, c26140CTq, 12) || DA9.A03(fbUserSession, user)) {
                            this.A0d = C1Y5.A03;
                        } else {
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? -1L : l.longValue(), 10)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                EBN ebn = this.A0A;
                                C0X0 c0x0 = this.A02;
                                C24750yX.A0G(c41681s6, 2);
                                C18O.A1M(migColorScheme, 3, ebn);
                                C24750yX.A0G(c0x0, 7);
                                CancelModeratorInviteMenuItemImplementation cancelModeratorInviteMenuItemImplementation = new CancelModeratorInviteMenuItemImplementation();
                                cancelModeratorInviteMenuItemImplementation.A00 = context;
                                cancelModeratorInviteMenuItemImplementation.A04 = c41681s6;
                                cancelModeratorInviteMenuItemImplementation.A07 = migColorScheme;
                                cancelModeratorInviteMenuItemImplementation.A06 = ebn;
                                cancelModeratorInviteMenuItemImplementation.A08 = user;
                                cancelModeratorInviteMenuItemImplementation.A05 = c26140CTq;
                                cancelModeratorInviteMenuItemImplementation.A01 = c0x0;
                                cancelModeratorInviteMenuItemImplementation.A02 = fbUserSession;
                                cancelModeratorInviteMenuItemImplementation.A03 = AbstractC22354AkF.A0S();
                                cancelModeratorInviteMenuItemImplementation.A0A = new C23370uy();
                                cancelModeratorInviteMenuItemImplementation.A0B = new C23370uy();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0L = cancelModeratorInviteMenuItemImplementation;
                                this.A0d = C1Y5.A02;
                            }
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:55:0x0093 A[Catch: Exception -> 0x0098, all -> 0x009e, TRY_LEAVE, TryCatch #0 {Exception -> 0x0098, blocks: (B:40:0x0012, B:42:0x0016, B:44:0x001c, B:47:0x0027, B:50:0x0043, B:52:0x004d, B:54:0x0056, B:55:0x0093, B:45:0x0021), top: B:67:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        Boolean boolBZU;
        if (this.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.leavechat.LeaveChatImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        User user = this.A0C;
                        C26140CTq c26140CTq = this.A08;
                        FbUserSession fbUserSession = this.A04;
                        AbstractC93764aE.A0j(1, user, c26140CTq, fbUserSession);
                        C271918d c271918dA00 = C271918d.A00(83069);
                        ThreadSummary threadSummary = c26140CTq.A02;
                        if (c26140CTq.A01 != EnumC28011By.A0E || threadSummary == null || threadSummary.A1K.contains(EnumC22728AqY.A05)) {
                            this.A0e = C1Y5.A03;
                        } else {
                            c271918dA00.get();
                            if (DA9.A03(fbUserSession, user)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                C0X0 c0x0 = this.A02;
                                EBN ebn = this.A0A;
                                C24750yX.A0G(context, 1);
                                AbstractC22363AkO.A0u(2, c41681s6, migColorScheme, c0x0, ebn);
                                LeaveChatImplementation leaveChatImplementation = new LeaveChatImplementation();
                                leaveChatImplementation.A00 = context;
                                leaveChatImplementation.A05 = c41681s6;
                                leaveChatImplementation.A06 = c26140CTq;
                                leaveChatImplementation.A08 = migColorScheme;
                                leaveChatImplementation.A01 = c0x0;
                                leaveChatImplementation.A07 = ebn;
                                leaveChatImplementation.A02 = fbUserSession;
                                leaveChatImplementation.A03 = C273318u.A01(context, 100568);
                                leaveChatImplementation.A04 = C273318u.A01(context, 16689);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0M = leaveChatImplementation;
                                this.A0e = C1Y5.A02;
                            }
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x006c, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        Boolean boolBZU;
        if (this.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.mutememberfromgroupmenuitem.MuteMemberFromGroupMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC26339Cbr.A00(context, fbUserSession, c26140CTq, user)) {
                            C41681s6 c41681s6 = this.A07;
                            MigColorScheme migColorScheme = this.A0B;
                            C0X0 c0x0 = this.A02;
                            EBN ebn = this.A0A;
                            C24750yX.A0G(context, 1);
                            AbstractC22363AkO.A1V(c41681s6, migColorScheme, c0x0, user, c26140CTq);
                            AbstractC22360AkL.A1Q(ebn, fbUserSession);
                            MuteMemberFromGroupMenuItemImplementation muteMemberFromGroupMenuItemImplementation = new MuteMemberFromGroupMenuItemImplementation();
                            muteMemberFromGroupMenuItemImplementation.A01 = context;
                            muteMemberFromGroupMenuItemImplementation.A04 = c41681s6;
                            muteMemberFromGroupMenuItemImplementation.A07 = migColorScheme;
                            muteMemberFromGroupMenuItemImplementation.A02 = c0x0;
                            muteMemberFromGroupMenuItemImplementation.A08 = user;
                            muteMemberFromGroupMenuItemImplementation.A05 = c26140CTq;
                            muteMemberFromGroupMenuItemImplementation.A06 = ebn;
                            muteMemberFromGroupMenuItemImplementation.A03 = fbUserSession;
                            muteMemberFromGroupMenuItemImplementation.A0A = new C23370uy();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0N = muteMemberFromGroupMenuItemImplementation;
                            this.A0f = C1Y5.A02;
                        } else {
                            this.A0f = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:65:0x00a2 A[Catch: Exception -> 0x00a7, all -> 0x00ad, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a7, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:52:0x0027, B:54:0x0040, B:56:0x0046, B:58:0x004a, B:60:0x004e, B:61:0x0052, B:63:0x0059, B:65:0x00a2, B:50:0x0021), top: B:77:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        Long l;
        Boolean boolBZU;
        if (this.A0g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.promotemembertoadminmenuitem.PromoteMemberToAdminMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        if (!DA9.A01(fbUserSession, c26140CTq) || DA9.A03(fbUserSession, user)) {
                            this.A0g = C1Y5.A03;
                        } else {
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            if (DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 5)) {
                                C41681s6 c41681s6 = this.A07;
                                MigColorScheme migColorScheme = this.A0B;
                                EBN ebn = this.A0A;
                                C0X0 c0x0 = this.A02;
                                C24750yX.A0G(c41681s6, 2);
                                C18O.A1M(migColorScheme, 3, ebn);
                                C24750yX.A0G(c0x0, 7);
                                PromoteMemberToAdminMenuItemImplementation promoteMemberToAdminMenuItemImplementation = new PromoteMemberToAdminMenuItemImplementation();
                                promoteMemberToAdminMenuItemImplementation.A00 = context;
                                promoteMemberToAdminMenuItemImplementation.A04 = c41681s6;
                                promoteMemberToAdminMenuItemImplementation.A07 = migColorScheme;
                                promoteMemberToAdminMenuItemImplementation.A06 = ebn;
                                promoteMemberToAdminMenuItemImplementation.A08 = user;
                                promoteMemberToAdminMenuItemImplementation.A05 = c26140CTq;
                                promoteMemberToAdminMenuItemImplementation.A01 = c0x0;
                                promoteMemberToAdminMenuItemImplementation.A02 = fbUserSession;
                                promoteMemberToAdminMenuItemImplementation.A03 = AbstractC22354AkF.A0S();
                                promoteMemberToAdminMenuItemImplementation.A0A = new C23370uy();
                                promoteMemberToAdminMenuItemImplementation.A0B = new C23370uy();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0O = promoteMemberToAdminMenuItemImplementation;
                                this.A0g = C1Y5.A02;
                            }
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0048 A[Catch: Exception -> 0x004d, all -> 0x0053, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0048, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        Boolean boolBZU;
        if (this.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC26340Cbs.A00(context, fbUserSession, c26140CTq, user)) {
                            this.A0P = AbstractC26341Cbt.A00(context, this.A02, fbUserSession, this.A07, c26140CTq, this.A0A, this.A0B, user);
                            this.A0h = C1Y5.A02;
                        } else {
                            this.A0h = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0065 A[Catch: Exception -> 0x006a, all -> 0x0070, TRY_LEAVE, TryCatch #1 {Exception -> 0x006a, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0065, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0E() {
        Boolean boolBZU;
        if (this.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC26342Cbu.A00(fbUserSession, c26140CTq, user)) {
                            C41681s6 c41681s6 = this.A07;
                            MigColorScheme migColorScheme = this.A0B;
                            EBN ebn = this.A0A;
                            C0X0 c0x0 = this.A02;
                            C24750yX.A0G(context, 1);
                            AbstractC22363AkO.A1V(c41681s6, migColorScheme, user, c26140CTq, ebn);
                            AbstractC22360AkL.A1Q(c0x0, fbUserSession);
                            RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation = new RemoveMemberFromChatMenuItemImplementation();
                            removeMemberFromChatMenuItemImplementation.A02 = context;
                            removeMemberFromChatMenuItemImplementation.A05 = c41681s6;
                            removeMemberFromChatMenuItemImplementation.A08 = migColorScheme;
                            removeMemberFromChatMenuItemImplementation.A09 = user;
                            removeMemberFromChatMenuItemImplementation.A06 = c26140CTq;
                            removeMemberFromChatMenuItemImplementation.A07 = ebn;
                            removeMemberFromChatMenuItemImplementation.A03 = c0x0;
                            removeMemberFromChatMenuItemImplementation.A04 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0Q = removeMemberFromChatMenuItemImplementation;
                            this.A0i = C1Y5.A02;
                        } else {
                            this.A0i = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x006c, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F() {
        Boolean boolBZU;
        if (this.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.removememberfromgroupmenuitem.RemoveMemberFromGroupMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC26343Cbv.A00(context, fbUserSession, c26140CTq, user)) {
                            C41681s6 c41681s6 = this.A07;
                            MigColorScheme migColorScheme = this.A0B;
                            C0X0 c0x0 = this.A02;
                            EBN ebn = this.A0A;
                            C24750yX.A0G(fbUserSession, 1);
                            AbstractC22363AkO.A1V(context, c41681s6, migColorScheme, c0x0, user);
                            AbstractC22360AkL.A1Q(c26140CTq, ebn);
                            RemoveMemberFromGroupMenuItemImplementation removeMemberFromGroupMenuItemImplementation = new RemoveMemberFromGroupMenuItemImplementation();
                            removeMemberFromGroupMenuItemImplementation.A03 = fbUserSession;
                            removeMemberFromGroupMenuItemImplementation.A01 = context;
                            removeMemberFromGroupMenuItemImplementation.A04 = c41681s6;
                            removeMemberFromGroupMenuItemImplementation.A07 = migColorScheme;
                            removeMemberFromGroupMenuItemImplementation.A02 = c0x0;
                            removeMemberFromGroupMenuItemImplementation.A08 = user;
                            removeMemberFromGroupMenuItemImplementation.A05 = c26140CTq;
                            removeMemberFromGroupMenuItemImplementation.A06 = ebn;
                            removeMemberFromGroupMenuItemImplementation.A0A = new C23370uy();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0R = removeMemberFromGroupMenuItemImplementation;
                            this.A0j = C1Y5.A02;
                        } else {
                            this.A0j = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0048 A[Catch: Exception -> 0x004d, all -> 0x0053, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0048, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0G() {
        Boolean boolBZU;
        if (this.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC26344Cbw.A00(context, fbUserSession, c26140CTq, user)) {
                            this.A0S = AbstractC26345Cbx.A00(context, this.A02, fbUserSession, this.A07, c26140CTq, this.A0A, this.A0B, user);
                            this.A0k = C1Y5.A02;
                        } else {
                            this.A0k = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:68:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00c2 A[Catch: Exception -> 0x00c7, all -> 0x00cd, TRY_LEAVE, TryCatch #0 {Exception -> 0x00c7, blocks: (B:57:0x0012, B:59:0x0016, B:61:0x001c, B:64:0x0027, B:66:0x0042, B:69:0x0048, B:71:0x004c, B:73:0x0050, B:74:0x0054, B:76:0x005c, B:78:0x0060, B:86:0x0072, B:88:0x0078, B:89:0x00c2, B:62:0x0021), top: B:101:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0H() {
        boolean z;
        String str;
        Long l;
        Boolean boolBZU;
        if (this.A0l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.resetcommunitynicknamemenuitem.ResetCommunityNicknameMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0H(c26140CTq, 1, user);
                        C24750yX.A0G(fbUserSession, 3);
                        AbstractC272018e.A05(83069);
                        EnumC28011By enumC28011By = c26140CTq.A01;
                        if (enumC28011By != EnumC28011By.A0E) {
                            boolean z2 = enumC28011By == EnumC28011By.A0F;
                            MemberActionsState memberActionsState = c26140CTq.A00;
                            boolean zA00 = DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? -1L : l.longValue(), 12);
                            if (memberActionsState == null || (str = memberActionsState.A01) == null) {
                                if (z2 || !zA00 || z || DA9.A03(fbUserSession, user)) {
                                    this.A0l = C1Y5.A03;
                                } else {
                                    C41681s6 c41681s6 = this.A07;
                                    MigColorScheme migColorScheme = this.A0B;
                                    EBN ebn = this.A0A;
                                    C0X0 c0x0 = this.A02;
                                    C24750yX.A0H(context, 1, c41681s6);
                                    C18O.A1N(migColorScheme, 3, ebn);
                                    C24750yX.A0G(c0x0, 7);
                                    ResetCommunityNicknameMenuItemImplementation resetCommunityNicknameMenuItemImplementation = new ResetCommunityNicknameMenuItemImplementation();
                                    resetCommunityNicknameMenuItemImplementation.A00 = context;
                                    resetCommunityNicknameMenuItemImplementation.A05 = c41681s6;
                                    resetCommunityNicknameMenuItemImplementation.A08 = migColorScheme;
                                    resetCommunityNicknameMenuItemImplementation.A06 = c26140CTq;
                                    resetCommunityNicknameMenuItemImplementation.A07 = ebn;
                                    resetCommunityNicknameMenuItemImplementation.A09 = user;
                                    resetCommunityNicknameMenuItemImplementation.A01 = c0x0;
                                    resetCommunityNicknameMenuItemImplementation.A02 = fbUserSession;
                                    resetCommunityNicknameMenuItemImplementation.A04 = C273318u.A00(83076);
                                    resetCommunityNicknameMenuItemImplementation.A0A = new C23370uy();
                                    resetCommunityNicknameMenuItemImplementation.A03 = C27791Ba.A00(context, 82750);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0T = resetCommunityNicknameMenuItemImplementation;
                                    this.A0l = C1Y5.A02;
                                }
                            } else {
                                z = str.length() == 0;
                                if (z2) {
                                    this.A0l = C1Y5.A03;
                                }
                            }
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0065 A[Catch: Exception -> 0x006a, all -> 0x0070, TRY_LEAVE, TryCatch #1 {Exception -> 0x006a, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0065, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0I() {
        Boolean boolBZU;
        if (this.A0m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.communitymessaging.memberactions.unmutememberfromgroupmenuitem.UnmuteMemberFromGroupMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberactions.CommunitymessagingMemberactionsKillSwitch")) == null) ? AbstractC26682Chq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C26140CTq c26140CTq = this.A08;
                        User user = this.A0C;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC26346Cby.A00(context, fbUserSession, c26140CTq, user)) {
                            C41681s6 c41681s6 = this.A07;
                            MigColorScheme migColorScheme = this.A0B;
                            EBN ebn = this.A0A;
                            C0X0 c0x0 = this.A02;
                            C24750yX.A0G(context, 1);
                            AbstractC22363AkO.A1V(c41681s6, migColorScheme, user, ebn, c26140CTq);
                            AbstractC22360AkL.A1Q(c0x0, fbUserSession);
                            UnmuteMemberFromGroupMenuItemImplementation unmuteMemberFromGroupMenuItemImplementation = new UnmuteMemberFromGroupMenuItemImplementation();
                            unmuteMemberFromGroupMenuItemImplementation.A02 = context;
                            unmuteMemberFromGroupMenuItemImplementation.A05 = c41681s6;
                            unmuteMemberFromGroupMenuItemImplementation.A08 = migColorScheme;
                            unmuteMemberFromGroupMenuItemImplementation.A09 = user;
                            unmuteMemberFromGroupMenuItemImplementation.A07 = ebn;
                            unmuteMemberFromGroupMenuItemImplementation.A06 = c26140CTq;
                            unmuteMemberFromGroupMenuItemImplementation.A03 = c0x0;
                            unmuteMemberFromGroupMenuItemImplementation.A04 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0U = unmuteMemberFromGroupMenuItemImplementation;
                            this.A0m = C1Y5.A02;
                        } else {
                            this.A0m = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:155:0x006d A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x009c A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00cb A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00fa A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0129 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0158 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0187 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01b6 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01e5 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0214 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0258 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0272 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x028c A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02a6 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d5 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ef A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0309 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x035b A[Catch: all -> 0x0363, LOOP:0: B:254:0x0351->B:256:0x035b, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0363, blocks: (B:139:0x000e, B:141:0x001c, B:152:0x0064, B:149:0x005a, B:251:0x0347, B:252:0x034d, B:153:0x0067, B:155:0x006d, B:157:0x0093, B:249:0x033f, B:158:0x0096, B:160:0x009c, B:162:0x00c2, B:163:0x00c5, B:165:0x00cb, B:167:0x00f1, B:168:0x00f4, B:170:0x00fa, B:172:0x0120, B:173:0x0123, B:175:0x0129, B:177:0x014f, B:178:0x0152, B:180:0x0158, B:182:0x017e, B:183:0x0181, B:185:0x0187, B:187:0x01ad, B:188:0x01b0, B:190:0x01b6, B:192:0x01dc, B:193:0x01df, B:195:0x01e5, B:197:0x020b, B:198:0x020e, B:200:0x0214, B:207:0x024f, B:208:0x0252, B:210:0x0258, B:212:0x0269, B:213:0x026c, B:215:0x0272, B:217:0x0283, B:218:0x0286, B:220:0x028c, B:222:0x029d, B:223:0x02a0, B:225:0x02a6, B:227:0x02cc, B:228:0x02cf, B:230:0x02d5, B:232:0x02e6, B:233:0x02e9, B:235:0x02ef, B:237:0x0300, B:238:0x0303, B:240:0x0309, B:253:0x034e, B:254:0x0351, B:256:0x035b, B:142:0x0024, B:145:0x0041, B:147:0x0058, B:156:0x0075, B:247:0x033d, B:161:0x00a4, B:166:0x00d3, B:171:0x0102, B:176:0x0131, B:181:0x0160, B:186:0x018f, B:191:0x01be, B:196:0x01ed, B:201:0x021c, B:203:0x0224, B:205:0x0228, B:206:0x0249, B:245:0x033b, B:211:0x0260, B:216:0x027a, B:221:0x0294, B:226:0x02ae, B:231:0x02dd, B:236:0x02f7, B:241:0x0311, B:243:0x0319, B:244:0x0337), top: B:262:0x000e, inners: #2, #4 }] */
    @Override // p000X.InterfaceC36327HOc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList AfF() {
        long j;
        boolean zA0F;
        String str;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.communitymessaging.memberactions.CommunityActionsMenuItemInterfaceSpec", "getCommunityActionsMenuListItemComponent");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (!A06()) {
                if (A0C()) {
                }
                if (A08()) {
                }
                if (A0D()) {
                }
                if (A04()) {
                }
                if (A0G()) {
                }
                if (A09()) {
                }
                if (A02()) {
                }
                if (A03()) {
                }
                if (A01()) {
                }
                if (A0H()) {
                }
                if (A0B()) {
                }
                if (A0I()) {
                }
                if (A0E()) {
                }
                if (A05()) {
                }
                if (A0F()) {
                }
                if (A07()) {
                }
                if (A0A()) {
                }
                while (arrayListA0u.size() < A00()) {
                }
                return arrayListA0u;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.communitymessaging.memberactions.blockmember.BlockMemberCommunityActionsMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
            try {
                try {
                    MigColorScheme migColorScheme = this.A0B;
                    C41681s6 c41681s6 = this.A07;
                    EBN ebn = this.A0A;
                    User user = this.A0C;
                    C24750yX.A0G(migColorScheme, 0);
                    C18Q.A0W(c41681s6, ebn, user);
                    arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A58, c41681s6, migColorScheme, C18N.A0t(c41681s6.A0C, user.A02() == C2MA.NOT_BLOCKED ? 2132020918 : 2132020928), C29964E3f.A00(ebn, 36)));
                    C18P.A18(c1ye);
                    try {
                        if (A0C()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.promotemembertoadminmenuitem.PromoteMemberToAdminMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            try {
                                PromoteMemberToAdminMenuItemImplementation promoteMemberToAdminMenuItemImplementation = this.A0O;
                                C41681s6 c41681s62 = promoteMemberToAdminMenuItemImplementation.A04;
                                arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6q, c41681s62, promoteMemberToAdminMenuItemImplementation.A07, c41681s62.A0C.getString(2132031104), C29964E3f.A00(promoteMemberToAdminMenuItemImplementation, 41)));
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.canceladmininvitemenuitem.CancelAdminInviteMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            CancelAdminInviteMenuItemImplementation cancelAdminInviteMenuItemImplementation = this.A0K;
                            C41681s6 c41681s63 = cancelAdminInviteMenuItemImplementation.A04;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6q, c41681s63, cancelAdminInviteMenuItemImplementation.A07, c41681s63.A0C.getString(2132019727), C29964E3f.A00(cancelAdminInviteMenuItemImplementation, 38)));
                            C18P.A18(c1ye);
                        }
                        if (A0D()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            RemoveAdminMenuItemImplementation removeAdminMenuItemImplementation = this.A0P;
                            C41681s6 c41681s64 = removeAdminMenuItemImplementation.A04;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6q, c41681s64, removeAdminMenuItemImplementation.A07, c41681s64.A0C.getString(2132031541), C29964E3f.A00(removeAdminMenuItemImplementation, 42)));
                            C18P.A18(c1ye);
                        }
                        if (A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.addmoderatormenuitem.AddModeratorMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            AddModeratorMenuItemImplementation addModeratorMenuItemImplementation = this.A0G;
                            C41681s6 c41681s65 = addModeratorMenuItemImplementation.A06;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6o, c41681s65, addModeratorMenuItemImplementation.A09, c41681s65.A0C.getString(2132017985), C29964E3f.A00(addModeratorMenuItemImplementation, 34)));
                            C18P.A18(c1ye);
                        }
                        if (A0G()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            RemoveModeratorMenuItemImplementation removeModeratorMenuItemImplementation = this.A0S;
                            C41681s6 c41681s66 = removeModeratorMenuItemImplementation.A04;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6o, c41681s66, removeModeratorMenuItemImplementation.A07, c41681s66.A0C.getString(2132031588), C29964E3f.A00(removeModeratorMenuItemImplementation, 45)));
                            C18P.A18(c1ye);
                        }
                        if (A09()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.cancelmoderatorinvitemenuitem.CancelModeratorInviteMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            CancelModeratorInviteMenuItemImplementation cancelModeratorInviteMenuItemImplementation = this.A0L;
                            C41681s6 c41681s67 = cancelModeratorInviteMenuItemImplementation.A04;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6o, c41681s67, cancelModeratorInviteMenuItemImplementation.A07, c41681s67.A0C.getString(2132019761), C29964E3f.A00(cancelModeratorInviteMenuItemImplementation, 39)));
                            C18P.A18(c1ye);
                        }
                        if (A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.chatcaptain.invitechatcaptain.InviteChatCaptainImplementation", "getCommunityActionsMenuListItemComponent");
                            InviteChatCaptainImplementation inviteChatCaptainImplementation = this.A0E;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A1k, inviteChatCaptainImplementation.A05, inviteChatCaptainImplementation.A08, inviteChatCaptainImplementation.A00.getString(2132024407), C29964E3f.A00(inviteChatCaptainImplementation, 19)));
                            C18P.A18(c1ye);
                        }
                        if (A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.chatcaptain.removechatcaptain.RemoveChatCaptainImplementation", "getCommunityActionsMenuListItemComponent");
                            RemoveChatCaptainImplementation removeChatCaptainImplementation = this.A0F;
                            C41681s6 c41681s68 = removeChatCaptainImplementation.A05;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A1k, c41681s68, removeChatCaptainImplementation.A08, c41681s68.A0C.getString(2132031551), C29964E3f.A00(removeChatCaptainImplementation, 21)));
                            C18P.A18(c1ye);
                        }
                        if (A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.chatcaptain.cancelchatcaptaininvite.CancelChatCaptainInviteImplementation", "getCommunityActionsMenuListItemComponent");
                            CancelChatCaptainInviteImplementation cancelChatCaptainInviteImplementation = this.A0D;
                            C41681s6 c41681s69 = cancelChatCaptainInviteImplementation.A05;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A1k, c41681s69, cancelChatCaptainInviteImplementation.A08, c41681s69.A0C.getString(2132019739), C29964E3f.A00(cancelChatCaptainInviteImplementation, 17)));
                            C18P.A18(c1ye);
                        }
                        if (A0H()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.resetcommunitynicknamemenuitem.ResetCommunityNicknameMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            ResetCommunityNicknameMenuItemImplementation resetCommunityNicknameMenuItemImplementation = this.A0T;
                            MemberActionsState memberActionsState = resetCommunityNicknameMenuItemImplementation.A06.A00;
                            if (memberActionsState == null || (str = memberActionsState.A01) == null) {
                                throw C18N.A0j();
                            }
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A7S, resetCommunityNicknameMenuItemImplementation.A05, resetCommunityNicknameMenuItemImplementation.A08, resetCommunityNicknameMenuItemImplementation.A00.getResources().getString(2132031698), new C22481AmL(str, resetCommunityNicknameMenuItemImplementation, 5)));
                            C18P.A18(c1ye);
                        }
                        if (A0B()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.mutememberfromgroupmenuitem.MuteMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            arrayListA0u.add(this.A0N.A00());
                            C18P.A18(c1ye);
                        }
                        if (A0I()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.unmutememberfromgroupmenuitem.UnmuteMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            arrayListA0u.add(this.A0U.A00());
                            C18P.A18(c1ye);
                        }
                        if (A0E()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            arrayListA0u.add(this.A0Q.A00());
                            C18P.A18(c1ye);
                        }
                        if (A05()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.banmemberfromchat.BanMemberFromChatImplementation", "getCommunityActionsMenuListItemComponent");
                            BanMemberFromChatImplementation banMemberFromChatImplementation = this.A0H;
                            C41681s6 c41681s610 = banMemberFromChatImplementation.A02;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A16, c41681s610, banMemberFromChatImplementation.A05, c41681s610.A0C.getString(2132019069), C29964E3f.A00(banMemberFromChatImplementation, 35)));
                            C18P.A18(c1ye);
                        }
                        if (A0F()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.removememberfromgroupmenuitem.RemoveMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            arrayListA0u.add(this.A0R.A00());
                            C18P.A18(c1ye);
                        }
                        if (A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.blockmemberfromgroupmenuitem.BlockMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                            arrayListA0u.add(this.A0J.A00());
                            C18P.A18(c1ye);
                        }
                        if (A0A()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.memberactions.leavechat.LeaveChatImplementation", "getCommunityActionsMenuListItemComponent");
                            LeaveChatImplementation leaveChatImplementation = this.A0M;
                            ThreadSummary threadSummary = leaveChatImplementation.A06.A02;
                            if (threadSummary == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C41681s6 c41681s611 = leaveChatImplementation.A05;
                            arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A4e, c41681s611, leaveChatImplementation.A08, c41681s611.A0C.getString(2132024638), new C29969E3k(34, threadSummary, leaveChatImplementation)));
                            C18P.A18(c1ye);
                        }
                        while (arrayListA0u.size() < A00()) {
                            arrayListA0u.add(null);
                        }
                        return arrayListA0u;
                    } finally {
                        th = th;
                        if (!zA0F) {
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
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
            C0CT.A00(j, 820237276);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36327HOc
    public String Bjo() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.communitymessaging.memberactions.CommunityActionsMenuItemInterfaceSpec", "maybeUpdateActionsTitle");
        try {
            if (!A06()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.communitymessaging.memberactions.blockmember.BlockMemberCommunityActionsMenuItemImplementation", "maybeUpdateActionsTitle");
            try {
                try {
                    C41681s6 c41681s6 = this.A07;
                    C24750yX.A0G(c41681s6, 0);
                    return c41681s6.A0P(2132020892);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
