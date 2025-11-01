package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.groupinvitelink.ThreadSettingsGroupInviteLinkRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.showgroupmembers.ThreadSettingsSeeGroupMembersGroupRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.showmemberrequests.ThreadSettingsShowMemberRequestsRow;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.events.eventsthreadsettingsrow.PublicChatsEventsThreadSettingsRowImplementation;
import com.facebook.messaging.publicchats.plugins.threaddetails.admininfothreadsettingsrow.AdminInfoThreadSettingsRowImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Get, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34762Get implements HQT {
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
    public ThreadSettingsGroupInviteLinkRow A0I;
    public ThreadSettingsSeeGroupMembersGroupRow A0J;
    public ThreadSettingsShowMemberRequestsRow A0K;
    public PublicChatsEventsThreadSettingsRowImplementation A0L;
    public AdminInfoThreadSettingsRowImplementation A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public String[] A0S;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0043, B:15:0x0041, B:10:0x0021), top: B:28:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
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
                            this.A0I = new ThreadSettingsGroupInviteLinkRow(context, fbUserSession, threadSummary, this.A0B);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: Exception -> 0x0048, all -> 0x004e, TryCatch #0 {Exception -> 0x0048, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:14:0x002f, B:16:0x0039, B:17:0x0045, B:13:0x002c, B:10:0x0025), top: B:29:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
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
                            this.A0J = AbstractC33103Fjz.A00(this.A01, this.A03, threadSummary);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003b, B:17:0x0047, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0P == null) {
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
                            this.A0K = AbstractC33105Fk1.A00(context, fbUserSession, threadSummary, this.A0B, this.A0F);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c A[Catch: Exception -> 0x0076, all -> 0x007c, TRY_ENTER, TryCatch #0 {Exception -> 0x0076, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0048, B:21:0x004e, B:23:0x0054, B:26:0x006f, B:27:0x0073, B:25:0x006c, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:39:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.publicchats.events.eventsthreadsettingsrow.PublicChatsEventsThreadSettingsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.events.PublicchatsEventsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180448e8.A00 != i || (bool = AbstractC180448e8.A01) == null) ? AbstractC180448e8.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 1);
                        List list = (List) c33901cz.A02("event_list", null);
                        if (list == null || !C2TH.A04(threadSummary) || list.isEmpty()) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            InterfaceC30127E9n interfaceC30127E9n = this.A0B;
                            C24750yX.A0H(context, 1, interfaceC30127E9n);
                            PublicChatsEventsThreadSettingsRowImplementation publicChatsEventsThreadSettingsRowImplementation = new PublicChatsEventsThreadSettingsRowImplementation();
                            publicChatsEventsThreadSettingsRowImplementation.A00 = context;
                            publicChatsEventsThreadSettingsRowImplementation.A02 = interfaceC30127E9n;
                            publicChatsEventsThreadSettingsRowImplementation.A01 = threadSummary;
                            publicChatsEventsThreadSettingsRowImplementation.A03 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0L = publicChatsEventsThreadSettingsRowImplementation;
                            obj = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[Catch: Exception -> 0x00b0, all -> 0x00b6, TryCatch #0 {Exception -> 0x00b0, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0037, B:16:0x003d, B:18:0x0049, B:19:0x0052, B:21:0x0058, B:23:0x006f, B:25:0x0073, B:28:0x007e, B:30:0x0084, B:32:0x00ad, B:31:0x00ab, B:10:0x0024), top: B:44:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Object next;
        String str;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.admininfothreadsettingsrow.AdminInfoThreadSettingsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        C271918d c271918dA00 = C271918d.A00(100163);
                        if (threadSummary == null || !C2TH.A07(threadSummary) || ((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                            obj = C1Y5.A03;
                            this.A0R = obj;
                        } else {
                            ImmutableList immutableList = threadSummary.A1B;
                            C24750yX.A0C(immutableList);
                            Iterator<E> it = immutableList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (C24750yX.areEqual(((ThreadParticipant) next).A00().name(), "REGULAR_ADMIN")) {
                                    break;
                                }
                            }
                            ThreadParticipant threadParticipant = (ThreadParticipant) next;
                            if (threadParticipant != null && (str = threadParticipant.A05.A0A.A00) != null && str.length() != 0) {
                                FbUserSession fbUserSession = this.A03;
                                C18O.A1L(context, 1, fbUserSession);
                                AdminInfoThreadSettingsRowImplementation adminInfoThreadSettingsRowImplementation = new AdminInfoThreadSettingsRowImplementation();
                                adminInfoThreadSettingsRowImplementation.A00 = context;
                                adminInfoThreadSettingsRowImplementation.A04 = threadSummary;
                                adminInfoThreadSettingsRowImplementation.A01 = fbUserSession;
                                adminInfoThreadSettingsRowImplementation.A02 = C273318u.A01(context, 65790);
                                adminInfoThreadSettingsRowImplementation.A03 = AbstractC165607oQ.A0M();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0M = adminInfoThreadSettingsRowImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0R = obj;
                        }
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

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0S;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
            int i3 = A1N;
            if (A02()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A00()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A03()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A04()) {
                i6 = i5 + 1;
            }
            this.A00 = i6;
            i2 = i6;
        }
        String[] strArr2 = new String[i2];
        int i7 = 0;
        if (A01()) {
            strArr2[0] = "see_group_members";
            i7 = 1;
        }
        if (A02()) {
            strArr2[i7] = "show_member_requests";
            i7++;
        }
        if (A00()) {
            strArr2[i7] = "group_invite_link";
            i7++;
        }
        if (A03()) {
            strArr2[i7] = "events";
            i7++;
        }
        if (A04()) {
            strArr2[i7] = "admin_info_row";
        }
        this.A0S = strArr2;
        return strArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0 A[Catch: Exception -> 0x019b, all -> 0x019d, TRY_ENTER, TryCatch #1 {Exception -> 0x019b, blocks: (B:8:0x0028, B:17:0x004e, B:23:0x006c, B:32:0x009e, B:34:0x00a6, B:35:0x00af, B:37:0x00b6, B:39:0x00cd, B:41:0x00d1, B:43:0x00e2, B:45:0x00e6, B:47:0x00ea, B:50:0x00f2, B:53:0x0117, B:54:0x014f, B:49:0x00f0, B:64:0x0196, B:65:0x019a, B:63:0x0191), top: B:79:0x0018, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014f A[Catch: Exception -> 0x019b, all -> 0x019d, TRY_LEAVE, TryCatch #1 {Exception -> 0x019b, blocks: (B:8:0x0028, B:17:0x004e, B:23:0x006c, B:32:0x009e, B:34:0x00a6, B:35:0x00af, B:37:0x00b6, B:39:0x00cd, B:41:0x00d1, B:43:0x00e2, B:45:0x00e6, B:47:0x00ea, B:50:0x00f2, B:53:0x0117, B:54:0x014f, B:49:0x00f0, B:64:0x0196, B:65:0x019a, B:63:0x0191), top: B:79:0x0018, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017e  */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        Object next;
        Uri uriA04;
        String str2;
        CharSequence charSequenceA01;
        C35533Gtw c35533GtwA02;
        long j;
        SecretString secretString;
        String str3;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        try {
            try {
                try {
                    if (str.equals("show_member_requests") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.groups.core.threadsettingsrow.showmemberrequests.ThreadSettingsShowMemberRequestsRow", "getRow");
                        c35533GtwA02 = this.A0K.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("group_invite_link") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.groups.core.threadsettingsrow.groupinvitelink.ThreadSettingsGroupInviteLinkRow", "getRow");
                        c35533GtwA02 = this.A0I.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("events") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.events.eventsthreadsettingsrow.PublicChatsEventsThreadSettingsRowImplementation", "getRow");
                        PublicChatsEventsThreadSettingsRowImplementation publicChatsEventsThreadSettingsRowImplementation = this.A0L;
                        c35533GtwA02 = C34344GJb.A00.A00(publicChatsEventsThreadSettingsRowImplementation.A00, ViewOnClickListenerC34510Gai.A00(publicChatsEventsThreadSettingsRowImplementation, 116), publicChatsEventsThreadSettingsRowImplementation.A03);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("admin_info_row") || !A04()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threaddetails.admininfothreadsettingsrow.AdminInfoThreadSettingsRowImplementation", "getRow");
                        AdminInfoThreadSettingsRowImplementation adminInfoThreadSettingsRowImplementation = this.A0M;
                        ThreadSummary threadSummary = adminInfoThreadSettingsRowImplementation.A04;
                        if (threadSummary == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ImmutableList immutableList = threadSummary.A1B;
                        C24750yX.A0C(immutableList);
                        Iterator<E> it = immutableList.iterator();
                        do {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            next = it.next();
                        } while (!C24750yX.areEqual(((ThreadParticipant) next).A00().name(), "REGULAR_ADMIN"));
                        ThreadParticipant threadParticipant = (ThreadParticipant) next;
                        if (threadParticipant == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Drawable drawableA0A = AbstractC165617oR.A0D(adminInfoThreadSettingsRowImplementation.A03).A0A(EnumC34131dQ.A5w, 0);
                        ParticipantInfo participantInfo = threadParticipant.A05;
                        if (participantInfo == null || (secretString = participantInfo.A0C) == null || (str3 = secretString.A00) == null) {
                            uriA04 = Uri.EMPTY;
                            C1CP c1cpA0g = AbstractC22352AkD.A0g();
                            UserKey userKey = participantInfo.A0G;
                            C24750yX.A0B(userKey);
                            c1cpA0g.A04(userKey.f3830id);
                            c1cpA0g.A00(participantInfo.A08);
                            User userA11 = ECF.A11(c1cpA0g);
                            GS9 gs9A00 = GS9.A00();
                            FbUserSession fbUserSession = adminInfoThreadSettingsRowImplementation.A01;
                            str2 = participantInfo.A0A.A00;
                            if (str2 != null) {
                                charSequenceA01 = "";
                            } else {
                                boolean zA00 = participantInfo.A0I.A00(23);
                                Context context = adminInfoThreadSettingsRowImplementation.A00;
                                charSequenceA01 = C22727AqX.A00.A01(context, fbUserSession, AbstractC165627oS.A0o(C273318u.A01(context, 66203)), AbstractC165597oP.A00(46), str2, null, 2132034143, zA00, false);
                            }
                            gs9A00.A05(charSequenceA01);
                            gs9A00.A02 = FND.A05;
                            gs9A00.A00 = 111417122L;
                            gs9A00.A0D = adminInfoThreadSettingsRowImplementation.A00.getString(2132034144);
                            C2N6.A07(drawableA0A, "placeholderDrawable");
                            gs9A00.A07 = new GCN(drawableA0A, uriA04);
                            gs9A00.A05 = new GL2(drawableA0A, uriA04, null, null, null);
                            c35533GtwA02 = C35533Gtw.A02(gs9A00, userA11, adminInfoThreadSettingsRowImplementation, 49);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            try {
                                uriA04 = C0C4.A04(str3);
                                if (uriA04 == null) {
                                }
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            C1CP c1cpA0g2 = AbstractC22352AkD.A0g();
                            UserKey userKey2 = participantInfo.A0G;
                            C24750yX.A0B(userKey2);
                            c1cpA0g2.A04(userKey2.f3830id);
                            c1cpA0g2.A00(participantInfo.A08);
                            User userA112 = ECF.A11(c1cpA0g2);
                            GS9 gs9A002 = GS9.A00();
                            FbUserSession fbUserSession2 = adminInfoThreadSettingsRowImplementation.A01;
                            str2 = participantInfo.A0A.A00;
                            if (str2 != null) {
                            }
                            gs9A002.A05(charSequenceA01);
                            gs9A002.A02 = FND.A05;
                            gs9A002.A00 = 111417122L;
                            gs9A002.A0D = adminInfoThreadSettingsRowImplementation.A00.getString(2132034144);
                            C2N6.A07(drawableA0A, "placeholderDrawable");
                            gs9A002.A07 = new GCN(drawableA0A, uriA04);
                            gs9A002.A05 = new GL2(drawableA0A, uriA04, null, null, null);
                            c35533GtwA02 = C35533Gtw.A02(gs9A002, userA112, adminInfoThreadSettingsRowImplementation, 49);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                    return c35533GtwA02;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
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
            if (!str.equals("see_group_members") || !A01()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04(AbstractC44809L6o.A00(8), "getXappRow");
            try {
                try {
                    return this.A0J.A00();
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
