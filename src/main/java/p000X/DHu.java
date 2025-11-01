package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DHu implements InterfaceC22223Ai0 {
    public CopyLinkContextBannerAccessoryImplementation A01;
    public DirectInviteContextBannerAccessoryImplementation A02;
    public EditContextBannerAccessoryImplementation A03;
    public InviteContextBannerAccessoryImplementation A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public String[] A09;
    public final Context A0A;
    public final AbstractC10740Re A0B;
    public final C0X0 A0C;
    public final C0X0 A0D;
    public final FbUserSession A0E;
    public final InterfaceC187048r6 A0G;
    public final ThreadKey A0H;
    public final ThreadSummary A0I;
    public final Capabilities A0K;
    public final C4H2 A0F = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0J = C1YE.A01;

    public DHu(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, C0X0 c0x02, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        this.A0E = fbUserSession;
        this.A0A = context;
        this.A0K = capabilities;
        this.A0H = threadKey;
        this.A0D = c0x0;
        this.A0C = c0x02;
        this.A0G = interfaceC187048r6;
        this.A0I = threadSummary;
        this.A0B = abstractC10740Re;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050 A[Catch: Exception -> 0x0055, all -> 0x005b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0055, blocks: (B:5:0x0010, B:7:0x0018, B:10:0x0022, B:12:0x0028, B:14:0x002c, B:16:0x0030, B:18:0x0034, B:19:0x0050), top: B:31:0x0010, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        if (this.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.publicchats.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation");
            try {
                try {
                    if (AbstractC165647oU.A1O(this.A0F, c1ye, atomicIntegerA15)) {
                        ThreadSummary threadSummary = this.A0I;
                        if (!C2TH.A04(threadSummary) || threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || joinableInfo.A00 == null || !threadSummary.A2W) {
                            this.A05 = C1Y5.A03;
                        } else {
                            Context context = this.A0A;
                            FbUserSession fbUserSession = this.A0E;
                            C18O.A1L(context, 1, fbUserSession);
                            CopyLinkContextBannerAccessoryImplementation copyLinkContextBannerAccessoryImplementation = new CopyLinkContextBannerAccessoryImplementation();
                            copyLinkContextBannerAccessoryImplementation.A00 = context;
                            copyLinkContextBannerAccessoryImplementation.A02 = threadSummary;
                            copyLinkContextBannerAccessoryImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A01 = copyLinkContextBannerAccessoryImplementation;
                            this.A05 = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A05 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A05 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f A[Catch: Exception -> 0x0074, all -> 0x007a, TRY_LEAVE, TryCatch #1 {Exception -> 0x0074, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0028, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0045, B:20:0x0051, B:22:0x0068, B:23:0x006f), top: B:35:0x0010, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        if (this.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.publicchats.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation");
            try {
                try {
                    if (AbstractC165647oU.A1O(this.A0F, c1ye, atomicIntegerA15)) {
                        Context context = this.A0A;
                        ThreadSummary threadSummary = this.A0I;
                        AbstractC272018e.A05(67868);
                        if (!C52952Xu.A00(threadSummary)) {
                            C271918d c271918dA00 = C271918d.A00(100163);
                            if (!C2TH.A04(threadSummary) || threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || joinableInfo.A00 == null || !((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                                this.A06 = C1Y5.A03;
                            } else {
                                ThreadKey threadKey = this.A0H;
                                FbUserSession fbUserSession = this.A0E;
                                AbstractC93764aE.A0k(1, context, threadKey, fbUserSession);
                                DirectInviteContextBannerAccessoryImplementation directInviteContextBannerAccessoryImplementation = new DirectInviteContextBannerAccessoryImplementation();
                                directInviteContextBannerAccessoryImplementation.A00 = context;
                                directInviteContextBannerAccessoryImplementation.A03 = threadSummary;
                                directInviteContextBannerAccessoryImplementation.A02 = threadKey;
                                directInviteContextBannerAccessoryImplementation.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A02 = directInviteContextBannerAccessoryImplementation;
                                this.A06 = C1Y5.A02;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0025, B:11:0x002b, B:13:0x0037, B:14:0x0051), top: B:26:0x0010, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        if (this.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.publicchats.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation");
            try {
                try {
                    if (AbstractC165647oU.A1O(this.A0F, c1ye, atomicIntegerA15)) {
                        Context context = this.A0A;
                        ThreadSummary threadSummary = this.A0I;
                        C271918d c271918dA00 = C271918d.A00(100163);
                        if (threadSummary != null && C2TH.A04(threadSummary) && ((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                            FbUserSession fbUserSession = this.A0E;
                            C18O.A1L(context, 1, fbUserSession);
                            EditContextBannerAccessoryImplementation editContextBannerAccessoryImplementation = new EditContextBannerAccessoryImplementation();
                            editContextBannerAccessoryImplementation.A00 = context;
                            editContextBannerAccessoryImplementation.A01 = fbUserSession;
                            editContextBannerAccessoryImplementation.A02 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A03 = editContextBannerAccessoryImplementation;
                            this.A07 = C1Y5.A02;
                        } else {
                            this.A07 = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A07 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008a A[Catch: Exception -> 0x00a0, all -> 0x00a6, TryCatch #0 {Exception -> 0x00a0, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x002e, B:26:0x006a, B:28:0x007b, B:30:0x008a, B:31:0x0096, B:32:0x009a, B:15:0x0047, B:17:0x004d, B:19:0x0055, B:21:0x0059, B:23:0x005d, B:33:0x009b), top: B:45:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096 A[Catch: Exception -> 0x00a0, all -> 0x00a6, TryCatch #0 {Exception -> 0x00a0, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x002e, B:26:0x006a, B:28:0x007b, B:30:0x008a, B:31:0x0096, B:32:0x009a, B:15:0x0047, B:17:0x004d, B:19:0x0055, B:21:0x0059, B:23:0x005d, B:33:0x009b), top: B:45:0x0010, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b A[Catch: Exception -> 0x00a0, all -> 0x00a6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a0, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x002e, B:26:0x006a, B:28:0x007b, B:30:0x008a, B:31:0x0096, B:32:0x009a, B:15:0x0047, B:17:0x004d, B:19:0x0055, B:21:0x0059, B:23:0x005d, B:33:0x009b), top: B:45:0x0010, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        JoinableInfo joinableInfo;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.publicchats.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation");
            try {
                try {
                    if (AbstractC165647oU.A1O(this.A0F, c1ye, atomicIntegerA15)) {
                        Context context = this.A0A;
                        ThreadSummary threadSummary = this.A0I;
                        FbUserSession fbUserSession = this.A0E;
                        C24750yX.A0G(fbUserSession, 2);
                        AbstractC272018e.A05(67868);
                        if (!C52952Xu.A00(threadSummary)) {
                            C271918d c271918dA00 = C271918d.A00(100163);
                            if (C2TH.A0A(threadSummary)) {
                                try {
                                    if (C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990787623765L)) {
                                        C24750yX.A0G(context, 3);
                                        InviteContextBannerAccessoryImplementation inviteContextBannerAccessoryImplementation = new InviteContextBannerAccessoryImplementation();
                                        inviteContextBannerAccessoryImplementation.A01 = fbUserSession;
                                        inviteContextBannerAccessoryImplementation.A00 = context;
                                        if (threadSummary != null) {
                                            throw C18N.A0j();
                                        }
                                        inviteContextBannerAccessoryImplementation.A02 = threadSummary;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A04 = inviteContextBannerAccessoryImplementation;
                                        this.A08 = C1Y5.A02;
                                    } else {
                                        this.A08 = C1Y5.A03;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            } else {
                                if (threadSummary != null && C2TH.A04(threadSummary) && (joinableInfo = threadSummary.Aqk().A06) != null && joinableInfo.A00 != null && threadSummary.A2W && !((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                                    C24750yX.A0G(context, 3);
                                    InviteContextBannerAccessoryImplementation inviteContextBannerAccessoryImplementation2 = new InviteContextBannerAccessoryImplementation();
                                    inviteContextBannerAccessoryImplementation2.A01 = fbUserSession;
                                    inviteContextBannerAccessoryImplementation2.A00 = context;
                                    if (threadSummary != null) {
                                    }
                                }
                                this.A08 = C1Y5.A03;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A08 != C1Y5.A03;
    }

    @Override // p000X.InterfaceC22223Ai0
    public int AX1(String str) {
        int i;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05(ECE.A00(15), "getAccessibilityResId");
        try {
            if (str.equals("INVITE_PUBLIC_CHAT") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation", "getAccessibilityResId");
                i = 2132024417;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("DIRECT_INVITE_PUBLIC_CHANNEL") && A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation", "getAccessibilityResId");
                i = 2132021661;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("COPY_LINK_PUBLIC_CHAT") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation", "getAccessibilityResId");
                i = 2132021060;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("EDIT_PUBLIC_CHAT") || !A02()) {
                    c1ye.A00();
                    return 0;
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation", "getAccessibilityResId");
                i = 2132021919;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            return i;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC22223Ai0
    public int AvH(String str) {
        int i;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05(ECE.A00(15), "getLabelResId");
        try {
            if (str.equals("INVITE_PUBLIC_CHAT") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation", "getLabelResId");
                i = 2132024418;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("DIRECT_INVITE_PUBLIC_CHANNEL") && A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation", "getLabelResId");
                i = 2132021662;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("COPY_LINK_PUBLIC_CHAT") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation", "getLabelResId");
                i = 2132021061;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("EDIT_PUBLIC_CHAT") || !A02()) {
                    c1ye.A00();
                    return 0;
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation", "getLabelResId");
                i = 2132021920;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            return i;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC22223Ai0
    public EnumC34141dR B0O(String str) {
        EnumC34141dR enumC34141dR;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05(ECE.A00(15), "getMigButtonIconName");
        try {
            try {
                try {
                    if (str.equals("INVITE_PUBLIC_CHAT") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dR = EnumC34141dR.A3B;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("DIRECT_INVITE_PUBLIC_CHANNEL") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dR = EnumC34141dR.A3B;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COPY_LINK_PUBLIC_CHAT") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dR = EnumC34141dR.A22;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("EDIT_PUBLIC_CHAT") || !A02()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dR = EnumC34141dR.A2f;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return enumC34141dR;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // p000X.InterfaceC22223Ai0
    public String[] B1f() {
        String[] strArr = this.A09;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
            int i3 = A1N;
            if (A01()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A00()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            this.A00 = i5;
            i2 = i5;
        }
        String[] strArr2 = new String[i2];
        int i6 = 0;
        if (A03()) {
            strArr2[0] = "INVITE_PUBLIC_CHAT";
            i6 = 1;
        }
        if (A01()) {
            strArr2[i6] = "DIRECT_INVITE_PUBLIC_CHANNEL";
            i6++;
        }
        if (A00()) {
            strArr2[i6] = "COPY_LINK_PUBLIC_CHAT";
            i6++;
        }
        if (A02()) {
            strArr2[i6] = "EDIT_PUBLIC_CHAT";
        }
        this.A09 = strArr2;
        return strArr2;
    }

    @Override // p000X.InterfaceC22223Ai0
    public View.OnClickListener B3E(String str) {
        DFH dfhA01;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05(ECE.A00(15), "getOnClickListener");
        try {
            try {
                try {
                    if (str.equals("INVITE_PUBLIC_CHAT") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation", "getOnClickListener");
                        dfhA01 = DFH.A01(this.A04, 96);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("DIRECT_INVITE_PUBLIC_CHANNEL") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation", "getOnClickListener");
                        dfhA01 = DFH.A01(this.A02, 94);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COPY_LINK_PUBLIC_CHAT") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation", "getOnClickListener");
                        dfhA01 = DFH.A01(this.A01, 93);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("EDIT_PUBLIC_CHAT") || !A02()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation", "getOnClickListener");
                        dfhA01 = DFH.A01(this.A03, 95);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return dfhA01;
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

    @Override // p000X.InterfaceC22223Ai0
    public String BIP(String str) {
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05(ECE.A00(15), "getTestKey");
        try {
            String str2 = "INVITE_PUBLIC_CHAT";
            if (str.equals("INVITE_PUBLIC_CHAT") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation", "getTestKey");
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                str2 = "DIRECT_INVITE_PUBLIC_CHANNEL";
                if (str.equals("DIRECT_INVITE_PUBLIC_CHANNEL") && A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.publicchats.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation", "getTestKey");
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else {
                    str2 = "COPY_LINK_PUBLIC_CHAT";
                    if (str.equals("COPY_LINK_PUBLIC_CHAT") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation", "getTestKey");
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        str2 = "EDIT_PUBLIC_CHAT";
                        if (!str.equals("EDIT_PUBLIC_CHAT") || !A02()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation", "getTestKey");
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                }
            }
            return str2;
        } finally {
            c1ye.A00();
        }
    }
}
