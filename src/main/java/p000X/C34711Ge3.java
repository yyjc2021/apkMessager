package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.changeimage.ChangeImageGroupPromptAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.changetheme.ChangeThemeGroupPromptAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.editdescription.EditDescriptionGroupPromptAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.invite.InviteGroupPromptAccessoryImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.systrace.Systrace;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ge3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34711Ge3 implements InterfaceC22223Ai0 {
    public ChangeImageGroupPromptAccessoryImplementation A01;
    public ChangeThemeGroupPromptAccessoryImplementation A02;
    public EditDescriptionGroupPromptAccessoryImplementation A03;
    public InviteGroupPromptAccessoryImplementation A04;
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

    public C34711Ge3(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, C0X0 c0x02, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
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

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092 A[Catch: Exception -> 0x0097, all -> 0x009d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0097, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x0041, B:19:0x0045, B:20:0x0049, B:22:0x0058, B:24:0x0066, B:26:0x0070, B:28:0x0076, B:30:0x0092, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:42:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        if (this.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.communitymessaging.grouppromptaccessory.changeimage.ChangeImageGroupPromptAccessoryImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.CommunitymessagingGrouppromptaccessoryKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33574Frs.A00 != i || (bool = AbstractC33574Frs.A01) == null) ? AbstractC33574Frs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0A;
                        Capabilities capabilities = this.A0K;
                        ThreadSummary threadSummary = this.A0I;
                        FbUserSession fbUserSession = this.A0E;
                        C18O.A1L(capabilities, 1, fbUserSession);
                        if (threadSummary == null) {
                            this.A05 = C1Y5.A03;
                        } else {
                            ThreadKey threadKey = threadSummary.A0g;
                            long jA0w = threadKey != null ? threadKey.A0w() : 0L;
                            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                            if (capabilities.A00(61) && ((C52712Wn) c29931LmA0L.get()).A00(14, jA0w)) {
                                HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                                if (!AbstractC181978hM.A01(heterogeneousMapB06) && !AbstractC181978hM.A00(heterogeneousMapB06)) {
                                    C24750yX.A0G(context, 2);
                                    ChangeImageGroupPromptAccessoryImplementation changeImageGroupPromptAccessoryImplementation = new ChangeImageGroupPromptAccessoryImplementation();
                                    changeImageGroupPromptAccessoryImplementation.A01 = fbUserSession;
                                    changeImageGroupPromptAccessoryImplementation.A00 = context;
                                    changeImageGroupPromptAccessoryImplementation.A02 = threadSummary;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A01 = changeImageGroupPromptAccessoryImplementation;
                                    this.A05 = C1Y5.A02;
                                }
                            }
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

    private boolean A01() {
        boolean zA00;
        Boolean bool;
        if (this.A06 == null) {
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
                        this.A02 = changeThemeGroupPromptAccessoryImplementation;
                        this.A06 = C1Y5.A02;
                    } else {
                        this.A06 = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: Exception -> 0x0082, all -> 0x0088, TRY_LEAVE, TryCatch #1 {Exception -> 0x0082, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:18:0x0047, B:20:0x004d, B:22:0x0053, B:24:0x0059, B:26:0x005f, B:28:0x0076, B:29:0x007d, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:41:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        HeterogeneousMap heterogeneousMapB06;
        if (this.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.communitymessaging.grouppromptaccessory.editdescription.EditDescriptionGroupPromptAccessoryImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.CommunitymessagingGrouppromptaccessoryKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33574Frs.A00 != i || (bool = AbstractC33574Frs.A01) == null) ? AbstractC33574Frs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A0I;
                        Capabilities capabilities = this.A0K;
                        Context context = this.A0A;
                        C24750yX.A0G(capabilities, 1);
                        if (!capabilities.A00(81) || threadSummary == null || (heterogeneousMapB06 = threadSummary.B06()) == null || AbstractC68783Db.A00(heterogeneousMapB06) || AbstractC181978hM.A01(heterogeneousMapB06) || AbstractC181978hM.A00(heterogeneousMapB06)) {
                            this.A07 = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A0E;
                            ThreadKey threadKey = this.A0H;
                            AbstractC93764aE.A0j(1, fbUserSession, context, threadKey);
                            EditDescriptionGroupPromptAccessoryImplementation editDescriptionGroupPromptAccessoryImplementation = new EditDescriptionGroupPromptAccessoryImplementation();
                            editDescriptionGroupPromptAccessoryImplementation.A01 = fbUserSession;
                            editDescriptionGroupPromptAccessoryImplementation.A00 = context;
                            editDescriptionGroupPromptAccessoryImplementation.A02 = threadKey;
                            editDescriptionGroupPromptAccessoryImplementation.A03 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A03 = editDescriptionGroupPromptAccessoryImplementation;
                            this.A07 = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: Exception -> 0x0093, all -> 0x0099, TRY_LEAVE, TryCatch #1 {Exception -> 0x0093, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:18:0x0047, B:20:0x004d, B:22:0x0053, B:24:0x0059, B:26:0x005f, B:27:0x008e, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:39:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        HeterogeneousMap heterogeneousMapB06;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0J;
            c1ye.A02("messaging.communitymessaging.grouppromptaccessory.invite.InviteGroupPromptAccessoryImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.CommunitymessagingGrouppromptaccessoryKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33574Frs.A00 != i || (bool = AbstractC33574Frs.A01) == null) ? AbstractC33574Frs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0A;
                        Capabilities capabilities = this.A0K;
                        ThreadSummary threadSummary = this.A0I;
                        C24750yX.A0G(capabilities, 1);
                        if (!capabilities.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS) || threadSummary == null || (heterogeneousMapB06 = threadSummary.B06()) == null || AbstractC68783Db.A00(heterogeneousMapB06) || AbstractC181978hM.A01(heterogeneousMapB06) || AbstractC181978hM.A00(heterogeneousMapB06)) {
                            this.A08 = C1Y5.A03;
                        } else {
                            ThreadKey threadKey = this.A0H;
                            C0X0 c0x0 = this.A0D;
                            FbUserSession fbUserSession = this.A0E;
                            AbstractC93764aE.A0j(1, context, threadKey, c0x0);
                            C24750yX.A0G(fbUserSession, 5);
                            InviteGroupPromptAccessoryImplementation inviteGroupPromptAccessoryImplementation = new InviteGroupPromptAccessoryImplementation();
                            inviteGroupPromptAccessoryImplementation.A00 = context;
                            inviteGroupPromptAccessoryImplementation.A04 = threadKey;
                            inviteGroupPromptAccessoryImplementation.A01 = c0x0;
                            inviteGroupPromptAccessoryImplementation.A05 = threadSummary;
                            inviteGroupPromptAccessoryImplementation.A02 = fbUserSession;
                            inviteGroupPromptAccessoryImplementation.A03 = C273318u.A00(82871);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A04 = inviteGroupPromptAccessoryImplementation;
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

    @Override // p000X.InterfaceC22223Ai0
    public int AX1(String str) {
        int i;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05("messaging.contextbanner.grouppromptaccessory.GroupPromptContextBannerAccessoryInterfaceSpec", "getAccessibilityResId");
        try {
            if (str.equals("INVITE") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.grouppromptaccessory.invite.InviteGroupPromptAccessoryImplementation", "getAccessibilityResId");
                i = 2132020827;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("CHANGE_IMAGE") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.grouppromptaccessory.changeimage.ChangeImageGroupPromptAccessoryImplementation", "getAccessibilityResId");
                i = 2132020812;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("EDIT_DESCRIPTION") && A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.grouppromptaccessory.editdescription.EditDescriptionGroupPromptAccessoryImplementation", "getAccessibilityResId");
                i = 2132020818;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("CHANGE_THEME") || !A01()) {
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

    @Override // p000X.InterfaceC22223Ai0
    public int AvH(String str) {
        int i;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0J;
        c1ye.A05("messaging.contextbanner.grouppromptaccessory.GroupPromptContextBannerAccessoryInterfaceSpec", "getLabelResId");
        try {
            if (str.equals("INVITE") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.grouppromptaccessory.invite.InviteGroupPromptAccessoryImplementation", "getLabelResId");
                i = 2132020830;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("CHANGE_IMAGE") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.grouppromptaccessory.changeimage.ChangeImageGroupPromptAccessoryImplementation", "getLabelResId");
                i = 2132020813;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("EDIT_DESCRIPTION") && A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.grouppromptaccessory.editdescription.EditDescriptionGroupPromptAccessoryImplementation", "getLabelResId");
                i = 2132020819;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("CHANGE_THEME") || !A01()) {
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
        EnumC34141dR enumC34141dR = null;
        try {
            try {
                try {
                    if (str.equals("INVITE") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.grouppromptaccessory.invite.InviteGroupPromptAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dR = EnumC34141dR.A1f;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("CHANGE_IMAGE") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.grouppromptaccessory.changeimage.ChangeImageGroupPromptAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dR = EnumC34141dR.A1S;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("EDIT_DESCRIPTION") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.grouppromptaccessory.editdescription.EditDescriptionGroupPromptAccessoryImplementation", "getMigButtonIconName");
                        enumC34141dR = EnumC34141dR.A2f;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("CHANGE_THEME") && A01()) {
                        ECG.A1M(c1ye, "getMigButtonIconName", atomicIntegerA15);
                        enumC34141dR = EnumC34141dR.A2b;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return enumC34141dR;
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
            ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
            int i3 = A1N;
            if (A00()) {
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
            this.A00 = i5;
            i2 = i5;
        }
        String[] strArr2 = new String[i2];
        int i6 = 0;
        if (A03()) {
            strArr2[0] = "INVITE";
            i6 = 1;
        }
        if (A00()) {
            strArr2[i6] = "CHANGE_IMAGE";
            i6++;
        }
        if (A02()) {
            strArr2[i6] = "EDIT_DESCRIPTION";
            i6++;
        }
        if (A01()) {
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
                    if (str.equals("INVITE") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.grouppromptaccessory.invite.InviteGroupPromptAccessoryImplementation", "getOnClickListener");
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A04, 31);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("CHANGE_IMAGE") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.grouppromptaccessory.changeimage.ChangeImageGroupPromptAccessoryImplementation", "getOnClickListener");
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A01, 28);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("EDIT_DESCRIPTION") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.grouppromptaccessory.editdescription.EditDescriptionGroupPromptAccessoryImplementation", "getOnClickListener");
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A03, 30);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("CHANGE_THEME") && A01()) {
                        ECG.A1M(c1ye, "getOnClickListener", atomicIntegerA15);
                        viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this.A02, 29);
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
