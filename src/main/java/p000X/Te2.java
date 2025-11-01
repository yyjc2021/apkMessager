package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.pageproductsbutton.ThreadSettingsPageProductsButton;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.sharepagebutton.ThreadSettingsSharePageButton;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.messaging.profile.plugins.core.threadsettingsactionbutton.facebookprofile.ThreadSettingsFacebookProfileActionButton;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Te2 implements HQS {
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
    public ThreadSettingsPageProductsButton A0G;
    public ThreadSettingsSharePageButton A0H;
    public MuteUnmuteAction A0I;
    public ThreadSettingsFacebookProfileActionButton A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public String[] A0O;

    /* JADX WARN: Removed duplicated region for block: B:59:0x0043 A[Catch: Exception -> 0x007d, all -> 0x0083, TryCatch #1 {Exception -> 0x007d, blocks: (B:44:0x0015, B:46:0x0019, B:48:0x001f, B:56:0x0039, B:60:0x0046, B:62:0x004e, B:63:0x007a, B:59:0x0043, B:49:0x0024, B:51:0x002a, B:53:0x002e, B:54:0x0033), top: B:75:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC93724aA.A00(2);
            c1ye.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.pageproductsbutton.ThreadSettingsPageProductsButton");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182878j6.A00 != i || (bool = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        User user = this.A0D;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 1);
                        if (user == null || !AbstractC34385GLa.A00(EnumC32496FMo.PRODUCT, c33901cz)) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A04;
                            HRZ hrz = this.A09;
                            C24750yX.A0H(context, 1, fbUserSession);
                            C24750yX.A0G(hrz, 5);
                            ThreadSettingsPageProductsButton threadSettingsPageProductsButton = new ThreadSettingsPageProductsButton();
                            threadSettingsPageProductsButton.A00 = context;
                            threadSettingsPageProductsButton.A01 = fbUserSession;
                            threadSettingsPageProductsButton.A05 = c33901cz;
                            threadSettingsPageProductsButton.A03 = hrz;
                            threadSettingsPageProductsButton.A04 = user;
                            threadSettingsPageProductsButton.A02 = AbstractC29061Hl.A02(fbUserSession, 67361);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = threadSettingsPageProductsButton;
                            obj = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:69:0x0082 A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #0 {Exception -> 0x0087, blocks: (B:48:0x0015, B:50:0x0019, B:52:0x001f, B:60:0x0039, B:62:0x004f, B:65:0x0055, B:68:0x005d, B:70:0x0084, B:69:0x0082, B:53:0x0024, B:55:0x002a, B:57:0x002e, B:58:0x0033), top: B:82:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC93724aA.A00(2);
            c1ye.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.sharepagebutton.ThreadSettingsSharePageButton");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182878j6.A00 != i || (bool = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A04;
                        User user = this.A0D;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 3);
                        C183368jz c183368jz = (C183368jz) c33901cz.A01(C183368jz.class);
                        boolean z = c183368jz != null ? c183368jz.A03 : false;
                        if (user != null && user.A0D() && z) {
                            HRZ hrz = this.A09;
                            AbstractC22361AkM.A0y(1, context, hrz, fbUserSession);
                            ThreadSettingsSharePageButton threadSettingsSharePageButton = new ThreadSettingsSharePageButton();
                            threadSettingsSharePageButton.A00 = context;
                            threadSettingsSharePageButton.A05 = c33901cz;
                            threadSettingsSharePageButton.A03 = hrz;
                            threadSettingsSharePageButton.A01 = fbUserSession;
                            threadSettingsSharePageButton.A04 = user;
                            threadSettingsSharePageButton.A02 = C273318u.A00(98359);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = threadSettingsSharePageButton;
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
        C209469xc c209469xc;
        long j2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        String strA0i = AbstractC56224RyX.A0i(c1ye);
        try {
            try {
                try {
                    if (str.equals("products") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.pageproductsbutton.ThreadSettingsPageProductsButton", strA0i);
                        c209469xc = new C209469xc(null, new ViewOnClickListenerC34510Gai(this.A0G, 12), EnumC34141dR.A3I, 2132034453, 2132034454, true, false, false);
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
                                    c209469xc = threadSettingsFacebookProfileActionButton.A01(context, c0x0, this.A04, threadKey, this.A09, user);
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
                        } else if (AbstractC56224RyX.A1V(str) && A02()) {
                            AbstractC56224RyX.A19(c1ye, strA0i, atomicIntegerA15);
                            c209469xc = this.A0I.A00();
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                            }
                        } else {
                            if (!str.equals("share_contact") || !A01()) {
                                return null;
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.sharepagebutton.ThreadSettingsSharePageButton", strA0i);
                            c209469xc = new C209469xc(null, new ViewOnClickListenerC34510Gai(this.A0H, 13), EnumC34141dR.A3C, 2132034466, 2132034467, true, false, false);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                            }
                        }
                        C0CT.A00(j2, 820237276);
                    }
                    return c209469xc;
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } catch (Exception e2) {
                throw e2;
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
            ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
            int i3 = A1N;
            if (A03()) {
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
        if (A00()) {
            strArr2[0] = "products";
            i6 = 1;
        }
        int iA0G = AbstractC56224RyX.A0G(strArr2, A03() ? 1 : 0, i6);
        if (A02()) {
            strArr2[iA0G] = "mute_unmute";
            iA0G++;
        }
        if (A01()) {
            strArr2[iA0G] = "share_contact";
        }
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
