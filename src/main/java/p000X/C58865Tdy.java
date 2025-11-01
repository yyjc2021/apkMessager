package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.messaging.publicchats.plugins.threaddetails.directinvitebutton.DirectInviteButtonImplementation;
import com.facebook.messaging.publicchats.plugins.threaddetails.invitemembersbutton.PublicChatInviteMembersButtonImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdy */
/* loaded from: classes11.dex */
public final class C58865Tdy implements HQS {
    public int A00;
    public Context A01;
    public AbstractC10740Re A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C4H2 A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public C1YE A08;
    public HRZ A09;
    public InterfaceC30126E9m A0A;
    public HPU A0B;
    public InterfaceC30127E9n A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public MuteUnmuteAction A0G;
    public DirectInviteButtonImplementation A0H;
    public PublicChatInviteMembersButtonImplementation A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public String[] A0M;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:38:0x000f, B:40:0x0013, B:42:0x0019, B:47:0x0028, B:49:0x0036, B:50:0x0046, B:46:0x0025, B:43:0x001e), top: B:62:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA0j = AbstractC56224RyX.A0j(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0j)) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A04;
                        Capabilities capabilities = this.A0E;
                        ThreadKey threadKey = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        if (AbstractC33227Fm3.A00(fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0G = AbstractC33228Fm4.A00(this.A01, this.A03, fbUserSession, threadKey, threadSummary, this.A09, this.A0F);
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

    /* JADX WARN: Removed duplicated region for block: B:71:0x007b A[Catch: Exception -> 0x0085, all -> 0x008b, TRY_ENTER, TryCatch #1 {Exception -> 0x0085, blocks: (B:49:0x0015, B:51:0x0019, B:53:0x001f, B:56:0x002a, B:58:0x003a, B:61:0x0049, B:63:0x004f, B:65:0x0053, B:67:0x0057, B:69:0x0063, B:72:0x007e, B:73:0x0082, B:71:0x007b, B:54:0x0024), top: B:85:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.directinvitebutton.DirectInviteButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A07;
                        AbstractC272018e.A05(67868);
                        if (!C52952Xu.A00(threadSummary)) {
                            C271918d c271918dA00 = C271918d.A00(100163);
                            if (!C2TH.A04(threadSummary) || threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || joinableInfo.A00 == null || !((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                                obj = C1Y5.A03;
                            } else {
                                ThreadKey threadKey = this.A06;
                                FbUserSession fbUserSession = this.A04;
                                AbstractC93764aE.A0k(1, context, threadKey, fbUserSession);
                                DirectInviteButtonImplementation directInviteButtonImplementation = new DirectInviteButtonImplementation();
                                directInviteButtonImplementation.A00 = context;
                                directInviteButtonImplementation.A02 = threadKey;
                                directInviteButtonImplementation.A01 = fbUserSession;
                                directInviteButtonImplementation.A03 = threadSummary;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0H = directInviteButtonImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0K = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:61:0x004a A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #1 {Exception -> 0x0081, blocks: (B:48:0x0015, B:50:0x0019, B:52:0x001f, B:55:0x002a, B:57:0x003a, B:62:0x004d, B:64:0x0053, B:66:0x0057, B:68:0x005b, B:70:0x0067, B:71:0x007e, B:61:0x004a, B:53:0x0024), top: B:83:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.invitemembersbutton.PublicChatInviteMembersButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A07;
                        AbstractC272018e.A05(67868);
                        if (!C52952Xu.A00(threadSummary)) {
                            C271918d c271918dA00 = C271918d.A00(100163);
                            if (!C2TH.A04(threadSummary) || threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || joinableInfo.A00 == null || ((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                                obj = C1Y5.A03;
                            } else {
                                FbUserSession fbUserSession = this.A04;
                                C18O.A1L(context, 1, fbUserSession);
                                PublicChatInviteMembersButtonImplementation publicChatInviteMembersButtonImplementation = new PublicChatInviteMembersButtonImplementation();
                                publicChatInviteMembersButtonImplementation.A00 = context;
                                publicChatInviteMembersButtonImplementation.A01 = fbUserSession;
                                publicChatInviteMembersButtonImplementation.A02 = threadSummary;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = publicChatInviteMembersButtonImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0L = obj;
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

    @Override // p000X.HQS
    public C209469xc AX8(String str) {
        C209469xc c209469xcA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        String strA0i = AbstractC56224RyX.A0i(c1ye);
        try {
            try {
                try {
                    if (str.equals("public_chat_invite") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threaddetails.invitemembersbutton.PublicChatInviteMembersButtonImplementation", strA0i);
                        c209469xcA00 = new C209469xc(null, new ViewOnClickListenerC34510Gai(this.A0I, 118), EnumC34141dR.A3B, 2132031193, 2132031194, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("public_channel_direct_invite") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threaddetails.directinvitebutton.DirectInviteButtonImplementation", strA0i);
                        c209469xcA00 = new C209469xc(null, new ViewOnClickListenerC34510Gai(this.A0H, 117), EnumC34141dR.A3B, 2132021667, 2132021668, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!AbstractC56224RyX.A1V(str) || !A00()) {
                            return null;
                        }
                        AbstractC56224RyX.A19(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0G.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c209469xcA00;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQS
    public String[] B1f() {
        String[] strArr = this.A0M;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
            int i3 = A1N;
            if (A01()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A00()) {
                i4 = i3 + 1;
            }
            this.A00 = i4;
            i2 = i4;
        }
        String[] strArr2 = new String[i2];
        int i5 = 0;
        if (A02()) {
            strArr2[0] = "public_chat_invite";
            i5 = 1;
        }
        if (A01()) {
            strArr2[i5] = "public_channel_direct_invite";
            i5++;
        }
        AbstractC56224RyX.A1P(strArr2, A00() ? 1 : 0, i5);
        this.A0M = strArr2;
        return strArr2;
    }

    @Override // p000X.HQS
    public C31732ErX BPC(String str) {
        C18N.A19();
        return AbstractC56224RyX.A0d(this.A08);
    }

    @Override // p000X.HQS
    public HOZ Bub(String str) {
        C18N.A19();
        return AbstractC56226RyZ.A0d(this.A08);
    }
}
