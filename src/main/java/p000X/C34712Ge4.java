package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.changetheme.ChangeThemeGroupPromptAccessoryImplementation;
import com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.addmember.AddMemberGroupPromptAccessoryImplementation;
import com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.editname.EditNameGroupPromptAccessoryImplementation;
import com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ge4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34712Ge4 implements InterfaceC22223Ai0 {
    public ChangeThemeGroupPromptAccessoryImplementation A01;
    public AddMemberGroupPromptAccessoryImplementation A02;
    public EditNameGroupPromptAccessoryImplementation A03;
    public ViewMembersGroupPromptAccessoryImplementation A04;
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

    public C34712Ge4(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, C0X0 c0x02, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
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

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        if (this.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.communitymessaging.grouppromptaccessory.changetheme.ChangeThemeGroupPromptAccessoryImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.CommunitymessagingGrouppromptaccessoryKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33574Frs.A00 != i || (bool = AbstractC33574Frs.A01) == null) ? AbstractC33574Frs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00 && C7U4.A00(this.A0K)) {
                        FbUserSession fbUserSession = this.A0E;
                        Context context = this.A0A;
                        C0X0 c0x0 = this.A0C;
                        ThreadKey threadKey = this.A0H;
                        InterfaceC187048r6 interfaceC187048r6 = this.A0G;
                        C18Q.A0J(1, fbUserSession, context, c0x0, threadKey);
                        C24750yX.A0G(interfaceC187048r6, 5);
                        ChangeThemeGroupPromptAccessoryImplementation changeThemeGroupPromptAccessoryImplementation = new ChangeThemeGroupPromptAccessoryImplementation();
                        changeThemeGroupPromptAccessoryImplementation.A02 = fbUserSession;
                        changeThemeGroupPromptAccessoryImplementation.A00 = context;
                        changeThemeGroupPromptAccessoryImplementation.A01 = c0x0;
                        changeThemeGroupPromptAccessoryImplementation.A04 = threadKey;
                        changeThemeGroupPromptAccessoryImplementation.A03 = interfaceC187048r6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = changeThemeGroupPromptAccessoryImplementation;
                        this.A05 = C1Y5.A02;
                    } else {
                        this.A05 = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: Exception -> 0x0085, all -> 0x008b, TryCatch #1 {Exception -> 0x0085, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:18:0x004e, B:22:0x0059, B:20:0x0052, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        if (this.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.contextbanner.grouppromptaccessory.addmember.AddMemberGroupPromptAccessoryImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.ContextbannerGrouppromptaccessoryKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33580Fry.A00 != i || (bool = AbstractC33580Fry.A01) == null) ? AbstractC33580Fry.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0E;
                        Context context = this.A0A;
                        Capabilities capabilities = this.A0K;
                        ThreadSummary threadSummary = this.A0I;
                        C24750yX.A0G(capabilities, 2);
                        boolean zA1U = ECJ.A1U(threadSummary);
                        if (!capabilities.A00(27) || ((threadSummary != null && threadSummary.A2L) || zA1U)) {
                            this.A06 = C1Y5.A03;
                        } else {
                            ThreadKey threadKey = this.A0H;
                            AbstractC10740Re abstractC10740Re = this.A0B;
                            C24750yX.A0G(context, 1);
                            C18O.A1N(threadKey, 2, fbUserSession);
                            AddMemberGroupPromptAccessoryImplementation addMemberGroupPromptAccessoryImplementation = new AddMemberGroupPromptAccessoryImplementation();
                            addMemberGroupPromptAccessoryImplementation.A00 = context;
                            addMemberGroupPromptAccessoryImplementation.A04 = threadKey;
                            addMemberGroupPromptAccessoryImplementation.A05 = threadSummary;
                            addMemberGroupPromptAccessoryImplementation.A01 = abstractC10740Re;
                            addMemberGroupPromptAccessoryImplementation.A02 = fbUserSession;
                            addMemberGroupPromptAccessoryImplementation.A03 = C273318u.A00(99868);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A02 = addMemberGroupPromptAccessoryImplementation;
                            this.A06 = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e A[Catch: Exception -> 0x0085, all -> 0x008b, TryCatch #1 {Exception -> 0x0085, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x004a, B:22:0x0057, B:19:0x004e, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        if (this.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.contextbanner.grouppromptaccessory.editname.EditNameGroupPromptAccessoryImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.ContextbannerGrouppromptaccessoryKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33580Fry.A00 != i || (bool = AbstractC33580Fry.A01) == null) ? AbstractC33580Fry.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0E;
                        ThreadSummary threadSummary = this.A0I;
                        Capabilities capabilities = this.A0K;
                        C24750yX.A0G(capabilities, 2);
                        boolean zA002 = capabilities.A00(60);
                        boolean zA1U = ECJ.A1U(threadSummary);
                        if ((threadSummary == null || !threadSummary.A2L) && !zA1U && zA002) {
                            Context context = this.A0A;
                            ThreadKey threadKey = this.A0H;
                            C0X0 c0x0 = this.A0D;
                            C24750yX.A0G(fbUserSession, 1);
                            AbstractC93764aE.A0k(2, context, threadKey, c0x0);
                            EditNameGroupPromptAccessoryImplementation editNameGroupPromptAccessoryImplementation = new EditNameGroupPromptAccessoryImplementation();
                            editNameGroupPromptAccessoryImplementation.A02 = fbUserSession;
                            editNameGroupPromptAccessoryImplementation.A00 = context;
                            editNameGroupPromptAccessoryImplementation.A04 = threadKey;
                            editNameGroupPromptAccessoryImplementation.A01 = c0x0;
                            editNameGroupPromptAccessoryImplementation.A05 = threadSummary;
                            editNameGroupPromptAccessoryImplementation.A03 = C273318u.A01(context, 67083);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A03 = editNameGroupPromptAccessoryImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a A[Catch: Exception -> 0x007f, all -> 0x0085, TryCatch #0 {Exception -> 0x007f, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:18:0x0046, B:21:0x004f, B:23:0x0078, B:20:0x004a, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:35:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.contextbanner.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.ContextbannerGrouppromptaccessoryKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33580Fry.A00 != i || (bool = AbstractC33580Fry.A01) == null) ? AbstractC33580Fry.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A0K;
                        ThreadSummary threadSummary = this.A0I;
                        C24750yX.A0G(capabilities, 0);
                        if (!capabilities.A00(26) || (threadSummary != null && threadSummary.A2L)) {
                            this.A08 = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A0E;
                            Context context = this.A0A;
                            ThreadKey threadKey = this.A0H;
                            AbstractC93764aE.A0j(1, fbUserSession, context, threadKey);
                            ViewMembersGroupPromptAccessoryImplementation viewMembersGroupPromptAccessoryImplementation = new ViewMembersGroupPromptAccessoryImplementation();
                            viewMembersGroupPromptAccessoryImplementation.A01 = fbUserSession;
                            viewMembersGroupPromptAccessoryImplementation.A00 = context;
                            viewMembersGroupPromptAccessoryImplementation.A04 = threadKey;
                            viewMembersGroupPromptAccessoryImplementation.A05 = threadSummary;
                            viewMembersGroupPromptAccessoryImplementation.A03 = C273318u.A00(477);
                            viewMembersGroupPromptAccessoryImplementation.A02 = C273318u.A00(684);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A04 = viewMembersGroupPromptAccessoryImplementation;
                            this.A08 = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    @Override // p000X.InterfaceC22223Ai0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AX1(String str) {
        int i;
        long j;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05("messaging.contextbanner.grouppromptaccessory.GroupPromptContextBannerAccessoryInterfaceSpec", "getAccessibilityResId");
        try {
            if (str.equals("ADD_MEMBER") && A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contextbanner.grouppromptaccessory.addmember.AddMemberGroupPromptAccessoryImplementation", "getAccessibilityResId");
                try {
                    try {
                        AddMemberGroupPromptAccessoryImplementation addMemberGroupPromptAccessoryImplementation = this.A02;
                        ThreadSummary threadSummary = addMemberGroupPromptAccessoryImplementation.A05;
                        if (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || !joinableInfo.A06) {
                            i = 2132020808;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            i = 2132020828;
                            if (!C18N.A1X(C1CO.A05(addMemberGroupPromptAccessoryImplementation.A02), 72343754823968945L)) {
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } else if (str.equals("EDIT_NAME") && A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contextbanner.grouppromptaccessory.editname.EditNameGroupPromptAccessoryImplementation", "getAccessibilityResId");
                i = 2132020820;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("VIEW_MEMBERS") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contextbanner.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation", "getAccessibilityResId");
                i = 2132020844;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("CHANGE_THEME") || !A00()) {
                    c1ye.A00();
                    return 0;
                }
                ECG.A1M(c1ye, "getAccessibilityResId", atomicIntegerA15);
                i = 2132020814;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    @Override // p000X.InterfaceC22223Ai0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AvH(String str) {
        int i;
        long j;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05("messaging.contextbanner.grouppromptaccessory.GroupPromptContextBannerAccessoryInterfaceSpec", "getLabelResId");
        try {
            if (str.equals("ADD_MEMBER") && A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contextbanner.grouppromptaccessory.addmember.AddMemberGroupPromptAccessoryImplementation", "getLabelResId");
                try {
                    try {
                        AddMemberGroupPromptAccessoryImplementation addMemberGroupPromptAccessoryImplementation = this.A02;
                        ThreadSummary threadSummary = addMemberGroupPromptAccessoryImplementation.A05;
                        if (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || !joinableInfo.A06) {
                            i = 2132020809;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            i = 2132020829;
                            if (!C18N.A1X(C1CO.A05(addMemberGroupPromptAccessoryImplementation.A02), 72343754823968945L)) {
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } else if (str.equals("EDIT_NAME") && A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contextbanner.grouppromptaccessory.editname.EditNameGroupPromptAccessoryImplementation", "getLabelResId");
                i = 2132020821;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("VIEW_MEMBERS") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.contextbanner.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation", "getLabelResId");
                i = 2132020845;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("CHANGE_THEME") || !A00()) {
                    c1ye.A00();
                    return 0;
                }
                ECG.A1M(c1ye, "getLabelResId", atomicIntegerA15);
                i = 2132020815;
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
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05("messaging.contextbanner.grouppromptaccessory.GroupPromptContextBannerAccessoryInterfaceSpec", "getMigButtonIconName");
        EnumC34141dR enumC34141dRA00 = null;
        try {
            try {
                try {
                    if (str.equals("ADD_MEMBER") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.contextbanner.grouppromptaccessory.addmember.AddMemberGroupPromptAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dRA00 = EnumC34141dR.A1f;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("EDIT_NAME") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.contextbanner.grouppromptaccessory.editname.EditNameGroupPromptAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dRA00 = EnumC34141dR.A2f;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("VIEW_MEMBERS") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.contextbanner.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dRA00 = AbstractC33248FmO.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("CHANGE_THEME") && A00()) {
                        ECG.A1M(c1ye, "getMigButtonIconName", atomicIntegerA15);
                        enumC34141dRA00 = EnumC34141dR.A2b;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return enumC34141dRA00;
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
            ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
            int i3 = A1N;
            if (A02()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A03()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A00()) {
                i5 = i4 + 1;
            }
            this.A00 = i5;
            i2 = i5;
        }
        String[] strArr2 = new String[i2];
        int i6 = 0;
        if (A01()) {
            strArr2[0] = "ADD_MEMBER";
            i6 = 1;
        }
        if (A02()) {
            strArr2[i6] = "EDIT_NAME";
            i6++;
        }
        if (A03()) {
            strArr2[i6] = "VIEW_MEMBERS";
            i6++;
        }
        if (A00()) {
            strArr2[i6] = "CHANGE_THEME";
        }
        this.A09 = strArr2;
        return strArr2;
    }

    @Override // p000X.InterfaceC22223Ai0
    public View.OnClickListener B3E(String str) {
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05("messaging.contextbanner.grouppromptaccessory.GroupPromptContextBannerAccessoryInterfaceSpec", "getOnClickListener");
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = null;
        try {
            try {
                try {
                    if (str.equals("ADD_MEMBER") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.contextbanner.grouppromptaccessory.addmember.AddMemberGroupPromptAccessoryImplementation", "getOnClickListener");
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A02, 38);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("EDIT_NAME") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.contextbanner.grouppromptaccessory.editname.EditNameGroupPromptAccessoryImplementation", "getOnClickListener");
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A03, 39);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("VIEW_MEMBERS") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.contextbanner.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation", "getOnClickListener");
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A04, 40);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("CHANGE_THEME") && A00()) {
                        ECG.A1M(c1ye, "getOnClickListener", atomicIntegerA15);
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A01, 29);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return viewOnClickListenerC34510GaiA00;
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

    @Override // p000X.InterfaceC22223Ai0
    public String BIP(String str) {
        C18N.A19();
        C1YE c1ye = this.A0J;
        c1ye.A05("messaging.contextbanner.grouppromptaccessory.GroupPromptContextBannerAccessoryInterfaceSpec", "getTestKey");
        c1ye.A00();
        return null;
    }
}
