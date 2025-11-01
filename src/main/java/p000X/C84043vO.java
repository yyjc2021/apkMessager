package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.nativepagereply.plugins.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation;
import com.facebook.messaging.navigation.home.tabs.plugins.core.internalprofileshortcut.InternalProfileShortcutHandlerImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3vO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84043vO {
    public final C48I A00;

    public C84043vO(final Context context, final C0X0 c0x0, final FbUserSession fbUserSession, String str) {
        C48I c48i;
        if (str.equals("ProfileShortcut")) {
            c48i = new C48I(context, c0x0, fbUserSession) { // from class: X.3vP
                public BusinessInboxProfileShortcutHandlerImplementation A00;
                public Object A01;
                public Object A02;
                public Object A03;
                public Object A04;
                public final Context A05;
                public final C0X0 A06;
                public final FbUserSession A07;
                public final C4H2 A08 = C1Y9.A02;
                public final C1YE A09 = C1YE.A01;

                {
                    this.A05 = context;
                    this.A07 = fbUserSession;
                    this.A06 = c0x0;
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[Catch: Exception -> 0x0094, all -> 0x009a, TryCatch #2 {Exception -> 0x0094, blocks: (B:5:0x0012, B:7:0x001a, B:23:0x006d, B:25:0x0082, B:27:0x0088, B:28:0x008a, B:22:0x006a, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e, B:19:0x0061, B:16:0x0034, B:18:0x005e, B:32:0x0090, B:33:0x0093), top: B:47:0x0012, outer: #1 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A00() {
                    boolean zBooleanValue;
                    Boolean bool;
                    if (this.A01 == null) {
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = this.A09;
                        c1ye.A02("messaging.accountswitch.halfsheet.accountswitchchathead.AccountSwitchChatHeadProfileShortcutHandlerImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A08.BZU("com.facebook.messaging.accountswitch.plugins.halfsheet.AccountSwitchHalfSheetKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    int i2 = C4SV.A00;
                                    if (i2 != i || (bool = C4SV.A01) == null) {
                                        if (C4SV.A01 == null || i2 != i) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A03("messaging.accountswitch.halfsheet.AccountSwitchHalfSheetKillSwitch");
                                            try {
                                                try {
                                                    C4SV.A01 = Boolean.valueOf(!C18N.A1X(C18N.A0N(((C2AO) C272118f.A01(66068)).A00), 18298927208537103L));
                                                    C4SV.A00 = i;
                                                } finally {
                                                    c1ye.A01();
                                                }
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        }
                                        zBooleanValue = C4SV.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    Context context2 = this.A05;
                                    C24750yX.A0G(context2, 0);
                                    Object obj = (((C2AO) C272118f.A01(66068)).A09() && AbstractC31971Xk.A00(context2)) ? C1Y5.A02 : C1Y5.A03;
                                    this.A01 = obj;
                                }
                            } catch (Exception e2) {
                                this.A01 = C1Y5.A03;
                                throw e2;
                            }
                        } finally {
                            C18P.A17(c1ye);
                        }
                    }
                    return this.A01 != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0051, all -> 0x0057, TryCatch #1 {Exception -> 0x0051, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x004e, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A01() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A02 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A09;
                        c1ye.A02("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A08.BZU("com.facebook.messaging.nativepagereply.plugins.accountswitchhalfsheet.BusinessInboxAccountSwitchHalfSheetKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC84063vQ.A00 != i || (bool = AbstractC84063vQ.A01) == null) ? AbstractC84063vQ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A07;
                                    Context context2 = this.A05;
                                    if (AbstractC84073vR.A00(context2, fbUserSession2)) {
                                        this.A00 = new BusinessInboxProfileShortcutHandlerImplementation(context2, this.A06, fbUserSession2);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A02 = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A02 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A02 != C1Y5.A03;
                }

                private boolean A02() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A03 == null) {
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = this.A09;
                        c1ye.A02("messaging.nativepagereply.accountswitchhalfsheet.companyidentityswitcherprofileshortcut.CompanyIdentitySwitcherProfileShortcutImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A08.BZU("com.facebook.messaging.nativepagereply.plugins.accountswitchhalfsheet.BusinessInboxAccountSwitchHalfSheetKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC84063vQ.A00 != i || (bool = AbstractC84063vQ.A01) == null) ? AbstractC84063vQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    AbstractC272018e.A05(147798);
                                }
                                this.A03 = C1Y5.A03;
                            } catch (Exception e) {
                                this.A03 = C1Y5.A03;
                                throw e;
                            }
                        } finally {
                            C18P.A17(c1ye);
                        }
                    }
                    return this.A03 != C1Y5.A03;
                }

                private boolean A03() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A04 == null) {
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = this.A09;
                        String strA00 = AbstractC165597oP.A00(174);
                        c1ye.A02("messaging.navigation.home.tabs.core.internalprofileshortcut.InternalProfileShortcutHandlerImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A08.BZU(strA00);
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC47581Mkl.A00 != i || (bool = AbstractC47581Mkl.A01) == null) ? AbstractC47581Mkl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                }
                                this.A04 = (zA00 && AnonymousClass001.A1U(C272118f.A01(98454))) ? C1Y5.A02 : C1Y5.A03;
                            } catch (Exception e) {
                                this.A04 = C1Y5.A03;
                                throw e;
                            }
                        } finally {
                            C18P.A17(c1ye);
                        }
                    }
                    return this.A04 != C1Y5.A03;
                }

                @Override // p000X.C48I
                public void AOt() {
                    Fragment fragmentA0a;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A09;
                    c1ye.A05("messaging.navigation.home.tabs.profileshortcut.ProfileShortcutHandlerInterfaceSpec", "dismissWhenHandleExternalIntent");
                    try {
                        if (A01()) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation", "dismissWhenHandleExternalIntent");
                            try {
                                try {
                                    C0X0 c0x02 = this.A00.A00;
                                    if (C0A8.A01(c0x02) && (fragmentA0a = c0x02.A0a("BusinessInboxProfileShortcutHandlerImplementation")) != null) {
                                        C0A7 c0a7 = new C0A7(c0x02);
                                        c0a7.A0L(fragmentA0a);
                                        c0a7.A06();
                                    }
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
                
                    if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L34;
                 */
                @Override // p000X.C48I
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean BQD() {
                    long j;
                    boolean zA00;
                    long j2;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A09;
                    c1ye.A05("messaging.navigation.home.tabs.profileshortcut.ProfileShortcutHandlerInterfaceSpec", "handleDrawerIconShortcut");
                    try {
                        try {
                            try {
                                if (A02()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.companyidentityswitcherprofileshortcut.CompanyIdentitySwitcherProfileShortcutImplementation", "handleDrawerIconShortcut");
                                    throw AnonymousClass001.A0R("handleDrawerIconShortcut");
                                }
                                if (!A01()) {
                                    try {
                                        try {
                                            if (A00()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.accountswitch.halfsheet.accountswitchchathead.AccountSwitchChatHeadProfileShortcutHandlerImplementation", "handleDrawerIconShortcut");
                                                Context context2 = this.A05;
                                                C24750yX.A0I(context2, this.A07);
                                                EEG eeg = EEG.A03;
                                                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                                                Intent intentA0E = C18N.A0E(context2, SwitchAccountActivity.class);
                                                intentA0E.putExtra("extra_account_switch_redirect_source", eeg.sourceName);
                                                AbstractC10200Or.A09(context2, intentA0E);
                                                zA00 = true;
                                            } else {
                                                if (!A03()) {
                                                    c1ye.A00();
                                                    return false;
                                                }
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.navigation.home.tabs.core.internalprofileshortcut.InternalProfileShortcutHandlerImplementation", "handleDrawerIconShortcut");
                                                Context context3 = this.A05;
                                                FbUserSession fbUserSession2 = this.A07;
                                                C24750yX.A0I(context3, fbUserSession2);
                                                ((NEV) C272118f.A01(131288)).A00(context3, fbUserSession2, InternalProfileShortcutHandlerImplementation.A00);
                                                zA00 = true;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            }
                                            return zA00;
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
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation", "handleDrawerIconShortcut");
                                BusinessInboxProfileShortcutHandlerImplementation businessInboxProfileShortcutHandlerImplementation = this.A00;
                                zA00 = BusinessInboxProfileShortcutHandlerImplementation.A00(businessInboxProfileShortcutHandlerImplementation.A00, businessInboxProfileShortcutHandlerImplementation);
                                j2 = c1ye.A00;
                                C0CT.A00(j2, 820237276);
                                return zA00;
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
                    } finally {
                        c1ye.A00();
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:33:0x00b1, code lost:
                
                    if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L34;
                 */
                @Override // p000X.C48I
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean BQh() {
                    long j;
                    boolean zA00;
                    long j2;
                    boolean zA0F;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A09;
                    c1ye.A05("messaging.navigation.home.tabs.profileshortcut.ProfileShortcutHandlerInterfaceSpec", "handleProfileIconShortcut");
                    try {
                        try {
                            try {
                                if (A02()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.companyidentityswitcherprofileshortcut.CompanyIdentitySwitcherProfileShortcutImplementation", "handleProfileIconShortcut");
                                    C272118f.A01(67444);
                                    throw AnonymousClass001.A0R("fbUserSession");
                                }
                                if (!A01()) {
                                    try {
                                        try {
                                            if (A00()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.accountswitch.halfsheet.accountswitchchathead.AccountSwitchChatHeadProfileShortcutHandlerImplementation", "handleProfileIconShortcut");
                                                Context context2 = this.A05;
                                                C24750yX.A0I(context2, this.A07);
                                                EEG eeg = EEG.A04;
                                                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                                                Intent intentA0E = C18N.A0E(context2, SwitchAccountActivity.class);
                                                intentA0E.putExtra("extra_account_switch_redirect_source", eeg.sourceName);
                                                AbstractC10200Or.A09(context2, intentA0E);
                                                zA00 = true;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            } else {
                                                if (!A03()) {
                                                    c1ye.A00();
                                                    return false;
                                                }
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.navigation.home.tabs.core.internalprofileshortcut.InternalProfileShortcutHandlerImplementation", "handleProfileIconShortcut");
                                                Context context3 = this.A05;
                                                FbUserSession fbUserSession2 = this.A07;
                                                C24750yX.A0I(context3, fbUserSession2);
                                                ((NEV) C272118f.A01(131288)).A00(context3, fbUserSession2, InternalProfileShortcutHandlerImplementation.A00);
                                                zA00 = true;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            }
                                            return zA00;
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation", "handleProfileIconShortcut");
                                BusinessInboxProfileShortcutHandlerImplementation businessInboxProfileShortcutHandlerImplementation = this.A00;
                                zA00 = BusinessInboxProfileShortcutHandlerImplementation.A00(businessInboxProfileShortcutHandlerImplementation.A00, businessInboxProfileShortcutHandlerImplementation);
                                j2 = c1ye.A00;
                                C0CT.A00(j2, 820237276);
                                return zA00;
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
                    } finally {
                        c1ye.A00();
                    }
                }
            };
        } else {
            if (!str.equals(C18M.A00(672))) {
                throw C18P.A0h(str);
            }
            c48i = new C48I(context, c0x0, fbUserSession) { // from class: X.4W4
                public BusinessInboxProfileShortcutHandlerImplementation A00;
                public Object A01;
                public Object A02;
                public final Context A03;
                public final C0X0 A04;
                public final FbUserSession A05;
                public final C4H2 A06 = C1Y9.A02;
                public final C1YE A07 = C1YE.A01;

                {
                    this.A03 = context;
                    this.A05 = fbUserSession;
                    this.A04 = c0x0;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0050, all -> 0x0056, TryCatch #0 {Exception -> 0x0050, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0042, B:20:0x004d, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A00() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A01 == null) {
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = this.A07;
                        c1ye.A02("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A06.BZU("com.facebook.messaging.nativepagereply.plugins.accountswitchhalfsheet.BusinessInboxAccountSwitchHalfSheetKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC84063vQ.A00 != i || (bool = AbstractC84063vQ.A01) == null) ? AbstractC84063vQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A05;
                                    Context context2 = this.A03;
                                    if (AbstractC84073vR.A00(context2, fbUserSession2)) {
                                        this.A00 = new BusinessInboxProfileShortcutHandlerImplementation(context2, this.A04, fbUserSession2);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A01 = obj;
                                }
                            } catch (Exception e) {
                                this.A01 = C1Y5.A03;
                                throw e;
                            }
                        } finally {
                            C18P.A17(c1ye);
                        }
                    }
                    return this.A01 != C1Y5.A03;
                }

                private boolean A01() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A02 == null) {
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = this.A07;
                        c1ye.A02("messaging.nativepagereply.accountswitchhalfsheet.companyidentityswitcherprofileshortcut.CompanyIdentitySwitcherProfileShortcutImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A06.BZU("com.facebook.messaging.nativepagereply.plugins.accountswitchhalfsheet.BusinessInboxAccountSwitchHalfSheetKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC84063vQ.A00 != i || (bool = AbstractC84063vQ.A01) == null) ? AbstractC84063vQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    AbstractC272018e.A05(147798);
                                }
                                this.A02 = C1Y5.A03;
                            } catch (Exception e) {
                                this.A02 = C1Y5.A03;
                                throw e;
                            }
                        } finally {
                            C18P.A17(c1ye);
                        }
                    }
                    return this.A02 != C1Y5.A03;
                }

                @Override // p000X.C48I
                public void AOt() {
                    Fragment fragmentA0a;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A07;
                    c1ye.A05("messaging.navigation.home.tabs.profileshortcut.ProfileShortcutHandlerInterfaceSpec", "dismissWhenHandleExternalIntent");
                    try {
                        if (A00()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation", "dismissWhenHandleExternalIntent");
                            try {
                                try {
                                    C0X0 c0x02 = this.A00.A00;
                                    if (C0A8.A01(c0x02) && (fragmentA0a = c0x02.A0a("BusinessInboxProfileShortcutHandlerImplementation")) != null) {
                                        C0A7 c0a7 = new C0A7(c0x02);
                                        c0a7.A0L(fragmentA0a);
                                        c0a7.A06();
                                    }
                                    C18P.A18(c1ye);
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }

                @Override // p000X.C48I
                public boolean BQD() {
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A07;
                    c1ye.A05("messaging.navigation.home.tabs.profileshortcut.ProfileShortcutHandlerInterfaceSpec", "handleDrawerIconShortcut");
                    try {
                        try {
                            try {
                                if (A01()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.companyidentityswitcherprofileshortcut.CompanyIdentitySwitcherProfileShortcutImplementation", "handleDrawerIconShortcut");
                                    throw AnonymousClass001.A0R("handleDrawerIconShortcut");
                                }
                                if (!A00()) {
                                    c1ye.A00();
                                    return false;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation", "handleDrawerIconShortcut");
                                BusinessInboxProfileShortcutHandlerImplementation businessInboxProfileShortcutHandlerImplementation = this.A00;
                                return BusinessInboxProfileShortcutHandlerImplementation.A00(businessInboxProfileShortcutHandlerImplementation.A00, businessInboxProfileShortcutHandlerImplementation);
                            } finally {
                                C18P.A18(c1ye);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        c1ye.A00();
                    }
                }

                @Override // p000X.C48I
                public boolean BQh() {
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A07;
                    c1ye.A05("messaging.navigation.home.tabs.profileshortcut.ProfileShortcutHandlerInterfaceSpec", "handleProfileIconShortcut");
                    try {
                        try {
                            try {
                                if (A01()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.companyidentityswitcherprofileshortcut.CompanyIdentitySwitcherProfileShortcutImplementation", "handleProfileIconShortcut");
                                    C272118f.A01(67444);
                                    throw AnonymousClass001.A0R("fbUserSession");
                                }
                                if (!A00()) {
                                    c1ye.A00();
                                    return false;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.accountswitchhalfsheet.businessinboxprofileshortcut.BusinessInboxProfileShortcutHandlerImplementation", "handleProfileIconShortcut");
                                BusinessInboxProfileShortcutHandlerImplementation businessInboxProfileShortcutHandlerImplementation = this.A00;
                                return BusinessInboxProfileShortcutHandlerImplementation.A00(businessInboxProfileShortcutHandlerImplementation.A00, businessInboxProfileShortcutHandlerImplementation);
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
            };
        }
        this.A00 = c48i;
    }
}
