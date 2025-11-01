package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.groupbutton.ThreadSettingsAiBotAssocFbGroupButton;
import com.facebook.messaging.aibot.plugins.core.threadsettings.sharecontactbutton.ThreadSettingsShareAiBotButton;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.messaging.profile.plugins.core.threadsettingsactionbutton.facebookprofile.ThreadSettingsFacebookProfileActionButton;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Te1 */
/* loaded from: classes11.dex */
public final class C58868Te1 implements HQS {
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
    public ThreadSettingsAiBotAssocFbGroupButton A0G;
    public ThreadSettingsShareAiBotButton A0H;
    public MuteUnmuteAction A0I;
    public ThreadSettingsFacebookProfileActionButton A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public String[] A0O;

    /* JADX WARN: Removed duplicated region for block: B:48:0x0028 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:40:0x0012, B:42:0x0016, B:44:0x001c, B:49:0x002b, B:51:0x003d, B:53:0x004c, B:54:0x0066, B:48:0x0028, B:45:0x0021), top: B:66:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.aibot.core.threadsettings.groupbutton.ThreadSettingsAiBotAssocFbGroupButton");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        Capabilities capabilities = this.A0E;
                        FbUserSession fbUserSession = this.A04;
                        int iA04 = AbstractC93754aD.A04(capabilities, fbUserSession, 1);
                        if (capabilities.A00(244) && C18N.A1X(C1CO.A03(), 72339824933669955L)) {
                            C33901cz c33901cz = this.A0F;
                            C24750yX.A0G(context, 1);
                            C24750yX.A0G(c33901cz, iA04);
                            ThreadSettingsAiBotAssocFbGroupButton threadSettingsAiBotAssocFbGroupButton = new ThreadSettingsAiBotAssocFbGroupButton();
                            threadSettingsAiBotAssocFbGroupButton.A00 = context;
                            threadSettingsAiBotAssocFbGroupButton.A02 = c33901cz;
                            threadSettingsAiBotAssocFbGroupButton.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = threadSettingsAiBotAssocFbGroupButton;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0K = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x006c, all -> 0x0072, TryCatch #1 {Exception -> 0x006c, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0039, B:49:0x0069, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.aibot.core.threadsettings.sharecontactbutton.ThreadSettingsShareAiBotButton");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        C24750yX.A0G(capabilities, 0);
                        if (capabilities.A00(84)) {
                            Context context = this.A01;
                            User user = this.A0D;
                            ThreadKey threadKey = this.A06;
                            C33901cz c33901cz = this.A0F;
                            FbUserSession fbUserSession = this.A04;
                            AbstractC93764aE.A0k(1, context, threadKey, c33901cz);
                            C24750yX.A0G(fbUserSession, 5);
                            ThreadSettingsShareAiBotButton threadSettingsShareAiBotButton = new ThreadSettingsShareAiBotButton();
                            threadSettingsShareAiBotButton.A00 = context;
                            threadSettingsShareAiBotButton.A04 = user;
                            threadSettingsShareAiBotButton.A03 = threadKey;
                            threadSettingsShareAiBotButton.A05 = c33901cz;
                            threadSettingsShareAiBotButton.A01 = fbUserSession;
                            threadSettingsShareAiBotButton.A02 = C273318u.A00(101328);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = threadSettingsShareAiBotButton;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0L = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:38:0x000f, B:40:0x0013, B:42:0x0019, B:47:0x0028, B:49:0x0036, B:50:0x0046, B:46:0x0025, B:43:0x001e), top: B:62:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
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
                            this.A0I = AbstractC33228Fm4.A00(this.A01, this.A03, fbUserSession, threadKey, threadSummary, this.A09, this.A0F);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0M = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x0050 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x0044, B:57:0x0052, B:56:0x0050, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.profile.core.threadsettingsactionbutton.facebookprofile.ThreadSettingsFacebookProfileActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.profile.plugins.core.ProfileCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58309T8w.A00 != i || (bool = AbstractC58309T8w.A01) == null) ? AbstractC58309T8w.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A0E;
                        User user = this.A0D;
                        FbUserSession fbUserSession = this.A04;
                        if (ThreadSettingsFacebookProfileActionButton.A00(fbUserSession, this.A07, user, capabilities)) {
                            this.A0J = new ThreadSettingsFacebookProfileActionButton(fbUserSession, this.A01);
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

    @Override // p000X.HQS
    public C209469xc AX8(String str) {
        long j;
        C209469xc c209469xcA00;
        long j2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        String strA0i = AbstractC56224RyX.A0i(c1ye);
        try {
            try {
                try {
                    if (str.equals("share_contact") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.sharecontactbutton.ThreadSettingsShareAiBotButton", strA0i);
                        ThreadSettingsShareAiBotButton threadSettingsShareAiBotButton = this.A0H;
                        c209469xcA00 = new C209469xc(null, new ViewOnClickListenerC34508Gag((C5TO) threadSettingsShareAiBotButton.A05.A02(null, C5TO.class), threadSettingsShareAiBotButton, 5), EnumC34141dR.A3C, 2132018228, 2132018229, true, false, false);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        if (str.equals("facebook_profile") && A03()) {
                            AbstractC56224RyX.A14(c1ye, strA0i, atomicIntegerA15);
                            try {
                                try {
                                    ThreadSettingsFacebookProfileActionButton threadSettingsFacebookProfileActionButton = this.A0J;
                                    Context context = this.A01;
                                    C0X0 c0x0 = this.A03;
                                    ThreadKey threadKey = this.A06;
                                    User user = this.A0D;
                                    c209469xcA00 = threadSettingsFacebookProfileActionButton.A01(context, c0x0, this.A04, threadKey, this.A09, user);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } else if (str.equals("facebook_group") && A00()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.groupbutton.ThreadSettingsAiBotAssocFbGroupButton", strA0i);
                            ThreadSettingsAiBotAssocFbGroupButton threadSettingsAiBotAssocFbGroupButton = this.A0G;
                            c209469xcA00 = new C209469xc(null, new DFI((C5TO) threadSettingsAiBotAssocFbGroupButton.A02.A02(null, C5TO.class), threadSettingsAiBotAssocFbGroupButton, 10), EnumC34141dR.A1n, 2132034369, 2132034370, true, false, false);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                            }
                        } else {
                            if (!AbstractC56224RyX.A1V(str) || !A02()) {
                                return null;
                            }
                            AbstractC56224RyX.A19(c1ye, strA0i, atomicIntegerA15);
                            c209469xcA00 = this.A0I.A00();
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                            }
                        }
                        C0CT.A00(j2, 820237276);
                    }
                    return c209469xcA00;
                } catch (Exception e2) {
                    throw e2;
                }
            } finally {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    @Override // p000X.HQS
    public String[] B1f() {
        String[] strArr = this.A0O;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
            int i3 = A1N;
            if (A03()) {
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
        if (A01()) {
            strArr2[0] = "share_contact";
            i6 = 1;
        }
        int iA0G = AbstractC56224RyX.A0G(strArr2, A03() ? 1 : 0, i6);
        if (A00()) {
            strArr2[iA0G] = "facebook_group";
            iA0G++;
        }
        AbstractC56224RyX.A1P(strArr2, A02() ? 1 : 0, iA0G);
        this.A0O = strArr2;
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
