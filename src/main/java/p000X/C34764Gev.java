package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.threadsettingsrow.events.LegacyCommunityThreadSettingsEventsRow;
import com.facebook.messaging.communitymessaging.plugins.threadsettingsrow.hostactivitylogrow.HostActivityLogRowImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.threadsettingsrow.CommunityViewChatThreadedRepliesDetailsSettingsRowImpl;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.createcommunity.ThreadSettingsCreateCommunityRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.groupinvitelink.ThreadSettingsGroupInviteLinkRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.showgroupmembers.ThreadSettingsSeeGroupMembersGroupRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.showmemberrequests.ThreadSettingsShowMemberRequestsRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.creategroup.ThreadSettingsCreateGroupAdvancedCryptoRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gev, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34764Gev implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public LegacyCommunityThreadSettingsEventsRow A0I;
    public HostActivityLogRowImplementation A0J;
    public CommunityViewChatThreadedRepliesDetailsSettingsRowImpl A0K;
    public ThreadSettingsGroupInviteLinkRow A0L;
    public ThreadSettingsSeeGroupMembersGroupRow A0M;
    public ThreadSettingsShowMemberRequestsRow A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public String[] A0X;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004a, B:22:0x006b, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(13);
            c1ye.A02("messaging.communitymessaging.threadsettingsrow.events.LegacyCommunityThreadSettingsEventsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33576Fru.A00 != i || (bool = AbstractC33576Fru.A01) == null) ? AbstractC33576Fru.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        if (LegacyCommunityThreadSettingsEventsRow.A00(threadSummary, c33901cz)) {
                            FbUserSession fbUserSession = this.A03;
                            InterfaceC30127E9n interfaceC30127E9n = this.A0B;
                            AbstractC93764aE.A0j(1, fbUserSession, context, interfaceC30127E9n);
                            C24750yX.A0G(c33901cz, 5);
                            LegacyCommunityThreadSettingsEventsRow legacyCommunityThreadSettingsEventsRow = new LegacyCommunityThreadSettingsEventsRow();
                            legacyCommunityThreadSettingsEventsRow.A01 = fbUserSession;
                            legacyCommunityThreadSettingsEventsRow.A00 = context;
                            legacyCommunityThreadSettingsEventsRow.A03 = interfaceC30127E9n;
                            legacyCommunityThreadSettingsEventsRow.A02 = threadSummary;
                            legacyCommunityThreadSettingsEventsRow.A04 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = legacyCommunityThreadSettingsEventsRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0O = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x0048, B:22:0x004a, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(13);
            c1ye.A02("messaging.communitymessaging.threadsettingsrow.groupchatunpause.ThreadSettingsGroupChatUnpauseRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33576Fru.A00 != i || (bool = AbstractC33576Fru.A01) == null) ? AbstractC33576Fru.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = GEe.A01(this.A05, this.A06) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0048, B:21:0x0064, B:23:0x006b, B:22:0x0069, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(13);
            c1ye.A02("messaging.communitymessaging.threadsettingsrow.hostactivitylogrow.HostActivityLogRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33576Fru.A00 != i || (bool = AbstractC33576Fru.A01) == null) ? AbstractC33576Fru.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC26347Cbz.A00(context, fbUserSession, threadSummary, c33901cz)) {
                            AbstractC165637oT.A1P(fbUserSession, context, c33901cz);
                            HostActivityLogRowImplementation hostActivityLogRowImplementation = new HostActivityLogRowImplementation();
                            hostActivityLogRowImplementation.A01 = fbUserSession;
                            hostActivityLogRowImplementation.A00 = context;
                            hostActivityLogRowImplementation.A03 = threadSummary;
                            hostActivityLogRowImplementation.A04 = c33901cz;
                            hostActivityLogRowImplementation.A02 = C273318u.A00(100288);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = hostActivityLogRowImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0Q = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[Catch: Exception -> 0x0077, all -> 0x007d, TryCatch #0 {Exception -> 0x0077, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0040, B:21:0x0044, B:23:0x004a, B:25:0x004e, B:27:0x0056, B:29:0x006d, B:31:0x0074, B:30:0x0072, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:43:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        Capabilities capabilities;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(49);
            c1ye.A02("messaging.communitymessaging.threadedreplies.threadsettings.threadsettingsrow.CommunityViewChatThreadedRepliesDetailsSettingsRowImpl");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33578Frw.A00 != i || (bool = AbstractC33578Frw.A01) == null) ? AbstractC33578Frw.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A17() || (capabilities = threadSummary.A13) == null || !capabilities.A00(195)) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A03;
                            InterfaceC30127E9n interfaceC30127E9n = this.A0B;
                            AbstractC165637oT.A11(1, context, fbUserSession, interfaceC30127E9n);
                            CommunityViewChatThreadedRepliesDetailsSettingsRowImpl communityViewChatThreadedRepliesDetailsSettingsRowImpl = new CommunityViewChatThreadedRepliesDetailsSettingsRowImpl();
                            communityViewChatThreadedRepliesDetailsSettingsRowImpl.A00 = context;
                            communityViewChatThreadedRepliesDetailsSettingsRowImpl.A01 = fbUserSession;
                            communityViewChatThreadedRepliesDetailsSettingsRowImpl.A02 = threadSummary;
                            communityViewChatThreadedRepliesDetailsSettingsRowImpl.A03 = interfaceC30127E9n;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = communityViewChatThreadedRepliesDetailsSettingsRowImpl;
                            obj = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x003a, all -> 0x0040, TryCatch #1 {Exception -> 0x003a, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0035, B:17:0x0037, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.groups.core.threadsettingsrow.createcommunity.ThreadSettingsCreateCommunityRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsCreateCommunityRow.A01(this.A03, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0043, B:15:0x0041, B:10:0x0021), top: B:28:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.groups.core.threadsettingsrow.groupinvitelink.ThreadSettingsGroupInviteLinkRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        Capabilities capabilities = this.A0E;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33102Fjy.A00(fbUserSession, threadSummary, capabilities)) {
                            this.A0L = new ThreadSettingsGroupInviteLinkRow(context, fbUserSession, threadSummary, this.A0B);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: Exception -> 0x0048, all -> 0x004e, TryCatch #0 {Exception -> 0x0048, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:14:0x002f, B:16:0x0039, B:17:0x0045, B:13:0x002c, B:10:0x0025), top: B:29:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02(AbstractC44809L6o.A00(8));
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        if (AbstractC47196Me5.A00(threadSummary, capabilities)) {
                            this.A0M = AbstractC33103Fjz.A00(this.A01, this.A03, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003b, B:17:0x0047, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Object obj;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.groups.core.threadsettingsrow.showmemberrequests.ThreadSettingsShowMemberRequestsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        Capabilities capabilities = this.A0E;
                        FbUserSession fbUserSession = this.A03;
                        long j = ThreadSettingsShowMemberRequestsRow.A08;
                        if (AbstractC33104Fk0.A00(context, fbUserSession, threadSummary, capabilities)) {
                            this.A0N = AbstractC33105Fk1.A00(context, fbUserSession, threadSummary, this.A0B, this.A0F);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0V = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[Catch: Exception -> 0x0093, all -> 0x0099, TryCatch #2 {Exception -> 0x0093, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:15:0x0037, B:17:0x0049, B:20:0x0053, B:21:0x005b, B:23:0x005e, B:30:0x0068, B:32:0x007a, B:34:0x0080, B:36:0x008e, B:37:0x0090, B:28:0x0064, B:29:0x0065, B:10:0x0024, B:12:0x002c, B:13:0x0031), top: B:51:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zBooleanValue;
        Object obj;
        int i;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC93724aA.A00(6);
            c1ye.A02("messaging.msys.advancedcrypto.threadsettingsrow.creategroup.ThreadSettingsCreateGroupAdvancedCryptoRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i2 = C1Y5.A00;
                        Boolean boolA00 = C5TK.A00(i2);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TK.A01(c1ye, atomicIntegerA15, i2);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        ImmutableList immutableList = this.A0H;
                        AbstractC22360AkL.A0x(0, 1, fbUserSession, capabilities, immutableList);
                        if (ECJ.A1J() || !capabilities.A00(92) || threadSummary == null) {
                            obj = C1Y5.A03;
                            this.A0W = obj;
                        } else {
                            int size = threadSummary.A1B.size();
                            synchronized (C5QC.A01) {
                                i = C5QC.A00;
                            }
                            if (size <= i) {
                                C03R c03rA01 = C6SN.A01(immutableList);
                                List list = (List) c03rA01.first;
                                List list2 = (List) c03rA01.second;
                                if (list.isEmpty() && list2.isEmpty() && !ECI.A0X(fbUserSession).A06(AbstractC22352AkD.A0b(threadSummary))) {
                                    obj = C1Y5.A02;
                                }
                                this.A0W = obj;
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

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0X;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A07()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A03()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A05()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A04()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A08()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A00()) {
                i10 = i9 + 1;
            }
            this.A00 = i10;
            i2 = i10;
        }
        String[] strArr2 = new String[i2];
        int i11 = 0;
        if (A06()) {
            strArr2[0] = "see_group_members";
            i11 = 1;
        }
        if (A07()) {
            strArr2[i11] = "show_member_requests";
            i11++;
        }
        if (A02()) {
            strArr2[i11] = "host_activity_log";
            i11++;
        }
        if (A01()) {
            strArr2[i11] = "group_chat_unpause";
            i11++;
        }
        if (A03()) {
            strArr2[i11] = "community_chat_view_reply_threads";
            i11++;
        }
        if (A05()) {
            strArr2[i11] = "group_invite_link";
            i11++;
        }
        if (A04()) {
            strArr2[i11] = "create_community_row";
            i11++;
        }
        if (A08()) {
            strArr2[i11] = "create_advanced_crypto_group_row";
            i11++;
        }
        if (A00()) {
            strArr2[i11] = "events";
        }
        this.A0X = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        long j;
        long j2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        C35533Gtw c35533GtwA00 = null;
        try {
            try {
                try {
                    if (str.equals("show_member_requests") && A07()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.groups.core.threadsettingsrow.showmemberrequests.ThreadSettingsShowMemberRequestsRow", "getRow");
                        c35533GtwA00 = this.A0N.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("host_activity_log") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.threadsettingsrow.hostactivitylogrow.HostActivityLogRowImplementation", "getRow");
                        c35533GtwA00 = this.A0J.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        try {
                            try {
                                if (str.equals("group_chat_unpause") && A01()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.threadsettingsrow.groupchatunpause.ThreadSettingsGroupChatUnpauseRow", "getRow");
                                    c35533GtwA00 = GEe.A00(this.A01, this.A03, this.A05);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (str.equals("community_chat_view_reply_threads") && A03()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.threadedreplies.threadsettings.threadsettingsrow.CommunityViewChatThreadedRepliesDetailsSettingsRowImpl", "getRow");
                                    c35533GtwA00 = this.A0K.A00();
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (str.equals("group_invite_link") && A05()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.groups.core.threadsettingsrow.groupinvitelink.ThreadSettingsGroupInviteLinkRow", "getRow");
                                    c35533GtwA00 = this.A0L.A00();
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else {
                                    if (str.equals("create_community_row") && A04()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.groups.core.threadsettingsrow.createcommunity.ThreadSettingsCreateCommunityRow", "getRow");
                                        c35533GtwA00 = ThreadSettingsCreateCommunityRow.A00(this.A01, this.A03, this.A05);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    } else if (str.equals("create_advanced_crypto_group_row") && A08()) {
                                        try {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.advancedcrypto.threadsettingsrow.creategroup.ThreadSettingsCreateGroupAdvancedCryptoRow", "getRow");
                                            try {
                                                Context context = this.A01;
                                                HPU hpu = this.A0A;
                                                ThreadKey threadKey = this.A05;
                                                ThreadSummary threadSummary = this.A06;
                                                boolean zA1a = AbstractC22361AkM.A1a(context, hpu, threadKey);
                                                if (threadSummary == null) {
                                                    throw C18N.A0j();
                                                }
                                                GS9 gs9A00 = GS9.A00();
                                                GS9.A01(context, gs9A00, 2132034441);
                                                gs9A00.A02 = FND.A0r;
                                                gs9A00.A0G = zA1a;
                                                GS9.A03(gs9A00, ThreadSettingsCreateGroupAdvancedCryptoRow.class);
                                                gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A4n, null, null);
                                                c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC27922DEv(4, context, hpu, threadSummary, threadKey), gs9A00);
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    } else if (str.equals("events") && A00()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.threadsettingsrow.events.LegacyCommunityThreadSettingsEventsRow", "getRow");
                                        LegacyCommunityThreadSettingsEventsRow legacyCommunityThreadSettingsEventsRow = this.A0I;
                                        c35533GtwA00 = C34344GJb.A00.A00(legacyCommunityThreadSettingsEventsRow.A00, ViewOnClickListenerC34510Gai.A00(legacyCommunityThreadSettingsEventsRow, 35), legacyCommunityThreadSettingsEventsRow.A04);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    }
                                    C0CT.A00(j2, 820237276);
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
                    }
                    return c35533GtwA00;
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
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getXappRow");
        try {
            if (!str.equals("see_group_members") || !A06()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04(AbstractC44809L6o.A00(8), "getXappRow");
            try {
                try {
                    return this.A0M.A00();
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
