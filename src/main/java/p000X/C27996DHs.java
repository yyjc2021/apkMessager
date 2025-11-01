package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.memberactions.blockmemberfromgroupmenuitem.BlockMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.mutememberfromgroupmenuitem.MuteMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromgroupmenuitem.RemoveMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.unmutememberfromgroupmenuitem.UnmuteMemberFromGroupMenuItemImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHs */
/* loaded from: classes6.dex */
public final class C27996DHs implements InterfaceC36327HOc {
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
    public BlockMemberFromGroupMenuItemImplementation A0D;
    public MuteMemberFromGroupMenuItemImplementation A0E;
    public RemoveAdminMenuItemImplementation A0F;
    public RemoveMemberFromChatMenuItemImplementation A0G;
    public RemoveMemberFromGroupMenuItemImplementation A0H;
    public RemoveModeratorMenuItemImplementation A0I;
    public UnmuteMemberFromGroupMenuItemImplementation A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
            int i3 = A1N;
            if (A07()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A04()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A05()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A01()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A06()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A03()) {
                i8 = i7 + 1;
            }
            this.A00 = i8;
            i2 = i8;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x006c, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0K == null) {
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
                            this.A0D = blockMemberFromGroupMenuItemImplementation;
                            this.A0K = C1Y5.A02;
                        } else {
                            this.A0K = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x006c, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0L == null) {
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
                            this.A0E = muteMemberFromGroupMenuItemImplementation;
                            this.A0L = C1Y5.A02;
                        } else {
                            this.A0L = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0048 A[Catch: Exception -> 0x004d, all -> 0x0053, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0048, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0M == null) {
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
                            this.A0F = AbstractC26341Cbt.A00(context, this.A02, fbUserSession, this.A07, c26140CTq, this.A0A, this.A0B, user);
                            this.A0M = C1Y5.A02;
                        } else {
                            this.A0M = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0065 A[Catch: Exception -> 0x006a, all -> 0x0070, TRY_LEAVE, TryCatch #1 {Exception -> 0x006a, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0065, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0N == null) {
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
                            this.A0G = removeMemberFromChatMenuItemImplementation;
                            this.A0N = C1Y5.A02;
                        } else {
                            this.A0N = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x006c, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Boolean boolBZU;
        if (this.A0O == null) {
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
                            this.A0H = removeMemberFromGroupMenuItemImplementation;
                            this.A0O = C1Y5.A02;
                        } else {
                            this.A0O = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0048 A[Catch: Exception -> 0x004d, all -> 0x0053, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0048, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0P == null) {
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
                            this.A0I = AbstractC26345Cbx.A00(context, this.A02, fbUserSession, this.A07, c26140CTq, this.A0A, this.A0B, user);
                            this.A0P = C1Y5.A02;
                        } else {
                            this.A0P = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0065 A[Catch: Exception -> 0x006a, all -> 0x0070, TRY_LEAVE, TryCatch #1 {Exception -> 0x006a, blocks: (B:34:0x0012, B:36:0x0016, B:38:0x001c, B:41:0x0027, B:43:0x0035, B:44:0x0065, B:39:0x0021), top: B:56:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Boolean boolBZU;
        if (this.A0Q == null) {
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
                            this.A0J = unmuteMemberFromGroupMenuItemImplementation;
                            this.A0Q = C1Y5.A02;
                        } else {
                            this.A0Q = C1Y5.A03;
                        }
                    }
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

    @Override // p000X.InterfaceC36327HOc
    public ArrayList AfF() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.communitymessaging.memberactions.CommunityActionsMenuItemInterfaceSpec", "getCommunityActionsMenuListItemComponent");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.memberactions.mutememberfromgroupmenuitem.MuteMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                    try {
                        arrayListA0u.add(this.A0E.A00());
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.memberactions.unmutememberfromgroupmenuitem.UnmuteMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                    arrayListA0u.add(this.A0J.A00());
                    C18P.A18(c1ye);
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                    arrayListA0u.add(this.A0G.A00());
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.memberactions.removememberfromgroupmenuitem.RemoveMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                    arrayListA0u.add(this.A0H.A00());
                    C18P.A18(c1ye);
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.memberactions.blockmemberfromgroupmenuitem.BlockMemberFromGroupMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                    arrayListA0u.add(this.A0D.A00());
                    C18P.A18(c1ye);
                }
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                    RemoveModeratorMenuItemImplementation removeModeratorMenuItemImplementation = this.A0I;
                    C41681s6 c41681s6 = removeModeratorMenuItemImplementation.A04;
                    arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6o, c41681s6, removeModeratorMenuItemImplementation.A07, c41681s6.A0C.getString(2132031588), C29964E3f.A00(removeModeratorMenuItemImplementation, 45)));
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation", "getCommunityActionsMenuListItemComponent");
                    RemoveAdminMenuItemImplementation removeAdminMenuItemImplementation = this.A0F;
                    C41681s6 c41681s62 = removeAdminMenuItemImplementation.A04;
                    arrayListA0u.add(AbstractC22364AkP.A0O(EnumC34131dQ.A6q, c41681s62, removeAdminMenuItemImplementation.A07, c41681s62.A0C.getString(2132031541), C29964E3f.A00(removeAdminMenuItemImplementation, 42)));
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

    @Override // p000X.InterfaceC36327HOc
    public String Bjo() {
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.communitymessaging.memberactions.CommunityActionsMenuItemInterfaceSpec", "maybeUpdateActionsTitle");
        c1ye.A00();
        return null;
    }
}
