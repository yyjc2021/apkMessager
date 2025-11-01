package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.6ZE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ZE {
    public ThreadSummary A00;
    public User A01;
    public Capabilities A02;
    public String A03;
    public boolean A04;
    public final C0X0 A05;
    public final FbUserSession A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C6ZC A0K;
    public final UserKey A0L;
    public final String A0M;
    public final Context A0N;
    public final C0M4 A0O;
    public final C6ZF A0P;

    public C6ZE(Context context, C0X0 c0x0, FbUserSession fbUserSession, C6ZC c6zc, UserKey userKey) {
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(fbUserSession, 5);
        this.A0N = context;
        this.A05 = c0x0;
        this.A0K = c6zc;
        this.A0L = userKey;
        this.A06 = fbUserSession;
        this.A0P = new C6ZF(this);
        this.A02 = C5TE.A06;
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        this.A0M = string;
        this.A0A = C273318u.A01(context, 82766);
        this.A0B = C273318u.A01(context, 100080);
        this.A0C = C273318u.A01(context, 100081);
        this.A07 = C273518x.A00(82826);
        this.A0F = C273318u.A01(context, 67550);
        this.A0D = C273518x.A00(65574);
        this.A0E = C273318u.A01(context, 101073);
        this.A09 = C273518x.A00(99183);
        this.A08 = C273318u.A01(context, 100127);
        this.A0O = C273518x.A00(67424);
        this.A0G = C273518x.A00(65648);
        this.A0J = C273318u.A01(context, 66697);
        this.A0H = AbstractC29061Hl.A02(fbUserSession, 68377);
        this.A0I = C273518x.A00(67656);
    }

    @NeverInline
    public static Resources A00(C0M4 c0m4) {
        return (Resources) c0m4.get();
    }

    public static final boolean A01(ThreadSummary threadSummary, C6ZE c6ze) {
        if (threadSummary == null || !AbstractC118605iD.A01(threadSummary)) {
            return false;
        }
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == null) {
            enumC28011By = EnumC28011By.A0S;
        }
        return enumC28011By == EnumC28011By.A0T && C18N.A1X(C273418w.A09(c6ze.A0H), 36321065248507135L);
    }

    @NeverInline
    public static final boolean A02(C6ZE c6ze) {
        ThreadKey threadKey;
        ThreadSummary threadSummary = c6ze.A00;
        return (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1L() || A01(threadSummary, c6ze)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(boolean z) throws Resources.NotFoundException {
        Resources resourcesA00;
        int i;
        C0M4 c0m4;
        Resources resourcesA002;
        int i2;
        Resources resourcesA003;
        int i3;
        Object[] objArr;
        Object[] objArr2;
        String string;
        Resources resourcesA004;
        int i4;
        String string2;
        Resources resourcesA005;
        int i5;
        ThreadSummary threadSummary;
        Resources resourcesA006;
        int i6;
        ThreadKey threadKey;
        if (!this.A04) {
            FbUserSession fbUserSession = this.A06;
            if (A04()) {
                this.A03 = null;
                C6ZC c6zc = this.A0K;
                User user = this.A01;
                ThreadSummary threadSummary2 = this.A00;
                String string3 = null;
                if ((threadSummary2 == null || (threadKey = threadSummary2.A0i) == null) ? false : threadKey.A1L()) {
                    if (C5T5.A03(threadSummary2) && ((AnonymousClass497) C273418w.A0D(this.A0G)).Aa9() == C0RG.A00 && C18N.A1X(C180958fI.A00((C180958fI) this.A0E.get()), 2342157683551183510L)) {
                        resourcesA00 = A00(this.A0D);
                        i = 2132026294;
                        string3 = resourcesA00.getString(i);
                    }
                } else if (user != null) {
                    String str = user.A1T;
                    if (str != null && !AbstractC18130li.A0Q(str)) {
                        resourcesA00 = A00(this.A0D);
                        i = 2132026281;
                    } else if (user.A0C() && ((AnonymousClass497) C273418w.A0D(this.A0G)).Aa9() == C0RG.A00) {
                        resourcesA00 = A00(this.A0D);
                        i = 2132026290;
                    }
                    string3 = resourcesA00.getString(i);
                }
                if (A02(this)) {
                    if (AbstractC93754aD.A1Y(this.A0I)) {
                        c0m4 = this.A0D;
                        resourcesA006 = A00(c0m4);
                        i6 = 2132026292;
                    } else if (C18N.A1X(C180958fI.A00((C180958fI) this.A0E.get()), 2342157683551183510L) && ((AnonymousClass497) C273418w.A0D(this.A0G)).Aa9() == C0RG.A00) {
                        c0m4 = this.A0D;
                        resourcesA006 = A00(c0m4);
                        i6 = 2132026293;
                    } else {
                        c0m4 = this.A0D;
                        resourcesA006 = A00(c0m4);
                        i6 = 2132026291;
                    }
                    string = resourcesA006.getString(i6);
                } else {
                    if (A01(this.A00, this)) {
                        c0m4 = this.A0D;
                        resourcesA004 = A00(c0m4);
                        i4 = 2132026296;
                    } else {
                        User user2 = this.A01;
                        if (user2 == null) {
                            boolean zA1Y = AbstractC93754aD.A1Y(this.A0I);
                            c0m4 = this.A0D;
                            resourcesA004 = A00(c0m4);
                            i4 = 2132026287;
                            if (zA1Y) {
                                i4 = 2132026286;
                            }
                        } else {
                            String strA00 = user2.A1S;
                            String str2 = user2.A0a.displayName;
                            if (user2.A0C() && ((AnonymousClass497) C273418w.A0D(this.A0G)).Aa9() == C0RG.A00) {
                                boolean zAreEqual = C24750yX.areEqual(strA00, str2);
                                c0m4 = this.A0D;
                                resourcesA003 = A00(c0m4);
                                if (zAreEqual) {
                                    i3 = 2132026289;
                                    objArr = new Object[1];
                                } else {
                                    i3 = 2132026288;
                                    objArr = new Object[]{str2, strA00};
                                    string = resourcesA003.getString(i3, objArr);
                                    C24750yX.A0C(string);
                                    String str3 = this.A03;
                                    String strA0k = AbstractC93744aC.A0k(A00(c0m4), 2132025931);
                                    if (A02(this)) {
                                    }
                                    string2 = resourcesA005.getString(i5);
                                    C6ZF c6zf = this.A0P;
                                    C24750yX.A0G(string, 2);
                                    C24750yX.A0G(c6zf, 6);
                                    C43961wV c43961wV = c6zc.A01;
                                    c43961wV.A01();
                                    View viewA01 = c43961wV.A01();
                                    C24750yX.A0C(viewA01);
                                    LithoView lithoView = (LithoView) viewA01;
                                    C1925796d c1925796d = new C1925796d(lithoView.A0A, new C1925696c());
                                    C1925696c c1925696c = c1925796d.A01;
                                    c1925696c.A00 = fbUserSession;
                                    BitSet bitSet = c1925796d.A02;
                                    bitSet.set(3);
                                    c1925696c.A07 = string3;
                                    c1925696c.A02 = (MigColorScheme) c6zc.A00.get();
                                    bitSet.set(1);
                                    c1925696c.A08 = !z;
                                    bitSet.set(6);
                                    c1925696c.A04 = string;
                                    bitSet.set(2);
                                    c1925696c.A03 = str3;
                                    c1925696c.A05 = strA0k;
                                    bitSet.set(4);
                                    c1925696c.A06 = string2;
                                    bitSet.set(5);
                                    c1925696c.A01 = c6zf;
                                    bitSet.set(0);
                                    AbstractC88894Cm.A05(bitSet, c1925796d.A03, 7);
                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    }
                                    lithoView.A10(c1925696c);
                                    c43961wV.A04();
                                    threadSummary = this.A00;
                                    if (threadSummary == null) {
                                    }
                                }
                            } else {
                                if (str2 != null) {
                                    String str4 = user2.A1T;
                                    if (AbstractC29281Ij.A09(str4)) {
                                        if (AbstractC93754aD.A1Y(this.A0I)) {
                                            c0m4 = this.A0D;
                                            resourcesA002 = A00(c0m4);
                                            i2 = 2132026285;
                                        } else {
                                            this.A09.get();
                                            if (C182508iO.A00(fbUserSession)) {
                                                c0m4 = this.A0D;
                                                resourcesA003 = A00(c0m4);
                                                i3 = 2132026279;
                                                objArr = new Object[1];
                                                strA00 = user2.A0a.A00();
                                            } else {
                                                boolean zA1V = C18N.A1V(C1DO.A0A, C273418w.A09(this.A0H), 36323491905097985L);
                                                boolean zA1O = C18P.A1O();
                                                if ((C18N.A1X(C1CO.A08(), 36326622936718519L) || !zA1O) && zA1V) {
                                                    this.A03 = A00(this.A0D).getString(2132031392);
                                                }
                                                c0m4 = this.A0D;
                                                resourcesA002 = A00(c0m4);
                                                i2 = 2132026282;
                                            }
                                        }
                                        objArr2 = new Object[]{user2.A0a.A00()};
                                    } else {
                                        c0m4 = this.A0D;
                                        resourcesA002 = A00(c0m4);
                                        i2 = 2132026280;
                                        objArr2 = new Object[]{str2, str4};
                                    }
                                    string = resourcesA002.getString(i2, objArr2);
                                }
                                String str32 = this.A03;
                                String strA0k2 = AbstractC93744aC.A0k(A00(c0m4), 2132025931);
                                if (A02(this)) {
                                    resourcesA005 = A00(c0m4);
                                    i5 = 2132026197;
                                } else {
                                    User user3 = this.A01;
                                    if (user3 == null || !((Fh6) this.A08.get()).A01(fbUserSession, user3)) {
                                        string2 = null;
                                        C6ZF c6zf2 = this.A0P;
                                        C24750yX.A0G(string, 2);
                                        C24750yX.A0G(c6zf2, 6);
                                        C43961wV c43961wV2 = c6zc.A01;
                                        c43961wV2.A01();
                                        View viewA012 = c43961wV2.A01();
                                        C24750yX.A0C(viewA012);
                                        LithoView lithoView2 = (LithoView) viewA012;
                                        C1925796d c1925796d2 = new C1925796d(lithoView2.A0A, new C1925696c());
                                        C1925696c c1925696c2 = c1925796d2.A01;
                                        c1925696c2.A00 = fbUserSession;
                                        BitSet bitSet2 = c1925796d2.A02;
                                        bitSet2.set(3);
                                        c1925696c2.A07 = string3;
                                        c1925696c2.A02 = (MigColorScheme) c6zc.A00.get();
                                        bitSet2.set(1);
                                        c1925696c2.A08 = !z;
                                        bitSet2.set(6);
                                        c1925696c2.A04 = string;
                                        bitSet2.set(2);
                                        c1925696c2.A03 = str32;
                                        c1925696c2.A05 = strA0k2;
                                        bitSet2.set(4);
                                        c1925696c2.A06 = string2;
                                        bitSet2.set(5);
                                        c1925696c2.A01 = c6zf2;
                                        bitSet2.set(0);
                                        AbstractC88894Cm.A05(bitSet2, c1925796d2.A03, 7);
                                        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                            c1925796d2.A0D();
                                        }
                                        lithoView2.A10(c1925696c2);
                                        c43961wV2.A04();
                                        threadSummary = this.A00;
                                        if (threadSummary == null) {
                                            EN0 en0 = (EN0) this.A0C.get();
                                            ThreadKey threadKey2 = threadSummary.A0i;
                                            C24750yX.A0C(threadKey2);
                                            EnumC28011By enumC28011By = threadSummary.A0c;
                                            if (enumC28011By == null) {
                                                enumC28011By = EnumC28011By.A0S;
                                            }
                                            en0.A03(enumC28011By, threadKey2, this.A0M);
                                            return;
                                        }
                                        return;
                                    }
                                    resourcesA005 = A00(c0m4);
                                    i5 = 2132025699;
                                }
                                string2 = resourcesA005.getString(i5);
                                C6ZF c6zf22 = this.A0P;
                                C24750yX.A0G(string, 2);
                                C24750yX.A0G(c6zf22, 6);
                                C43961wV c43961wV22 = c6zc.A01;
                                c43961wV22.A01();
                                View viewA0122 = c43961wV22.A01();
                                C24750yX.A0C(viewA0122);
                                LithoView lithoView22 = (LithoView) viewA0122;
                                C1925796d c1925796d22 = new C1925796d(lithoView22.A0A, new C1925696c());
                                C1925696c c1925696c22 = c1925796d22.A01;
                                c1925696c22.A00 = fbUserSession;
                                BitSet bitSet22 = c1925796d22.A02;
                                bitSet22.set(3);
                                c1925696c22.A07 = string3;
                                c1925696c22.A02 = (MigColorScheme) c6zc.A00.get();
                                bitSet22.set(1);
                                c1925696c22.A08 = !z;
                                bitSet22.set(6);
                                c1925696c22.A04 = string;
                                bitSet22.set(2);
                                c1925696c22.A03 = str32;
                                c1925696c22.A05 = strA0k2;
                                bitSet22.set(4);
                                c1925696c22.A06 = string2;
                                bitSet22.set(5);
                                c1925696c22.A01 = c6zf22;
                                bitSet22.set(0);
                                AbstractC88894Cm.A05(bitSet22, c1925796d22.A03, 7);
                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                }
                                lithoView22.A10(c1925696c22);
                                c43961wV22.A04();
                                threadSummary = this.A00;
                                if (threadSummary == null) {
                                }
                            }
                            objArr[0] = strA00;
                            string = resourcesA003.getString(i3, objArr);
                            C24750yX.A0C(string);
                            String str322 = this.A03;
                            String strA0k22 = AbstractC93744aC.A0k(A00(c0m4), 2132025931);
                            if (A02(this)) {
                            }
                            string2 = resourcesA005.getString(i5);
                            C6ZF c6zf222 = this.A0P;
                            C24750yX.A0G(string, 2);
                            C24750yX.A0G(c6zf222, 6);
                            C43961wV c43961wV222 = c6zc.A01;
                            c43961wV222.A01();
                            View viewA01222 = c43961wV222.A01();
                            C24750yX.A0C(viewA01222);
                            LithoView lithoView222 = (LithoView) viewA01222;
                            C1925796d c1925796d222 = new C1925796d(lithoView222.A0A, new C1925696c());
                            C1925696c c1925696c222 = c1925796d222.A01;
                            c1925696c222.A00 = fbUserSession;
                            BitSet bitSet222 = c1925796d222.A02;
                            bitSet222.set(3);
                            c1925696c222.A07 = string3;
                            c1925696c222.A02 = (MigColorScheme) c6zc.A00.get();
                            bitSet222.set(1);
                            c1925696c222.A08 = !z;
                            bitSet222.set(6);
                            c1925696c222.A04 = string;
                            bitSet222.set(2);
                            c1925696c222.A03 = str322;
                            c1925696c222.A05 = strA0k22;
                            bitSet222.set(4);
                            c1925696c222.A06 = string2;
                            bitSet222.set(5);
                            c1925696c222.A01 = c6zf222;
                            bitSet222.set(0);
                            AbstractC88894Cm.A05(bitSet222, c1925796d222.A03, 7);
                            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                            }
                            lithoView222.A10(c1925696c222);
                            c43961wV222.A04();
                            threadSummary = this.A00;
                            if (threadSummary == null) {
                            }
                        }
                    }
                    string = resourcesA004.getString(i4);
                    C24750yX.A0C(string);
                    String str3222 = this.A03;
                    String strA0k222 = AbstractC93744aC.A0k(A00(c0m4), 2132025931);
                    if (A02(this)) {
                    }
                    string2 = resourcesA005.getString(i5);
                    C6ZF c6zf2222 = this.A0P;
                    C24750yX.A0G(string, 2);
                    C24750yX.A0G(c6zf2222, 6);
                    C43961wV c43961wV2222 = c6zc.A01;
                    c43961wV2222.A01();
                    View viewA012222 = c43961wV2222.A01();
                    C24750yX.A0C(viewA012222);
                    LithoView lithoView2222 = (LithoView) viewA012222;
                    C1925796d c1925796d2222 = new C1925796d(lithoView2222.A0A, new C1925696c());
                    C1925696c c1925696c2222 = c1925796d2222.A01;
                    c1925696c2222.A00 = fbUserSession;
                    BitSet bitSet2222 = c1925796d2222.A02;
                    bitSet2222.set(3);
                    c1925696c2222.A07 = string3;
                    c1925696c2222.A02 = (MigColorScheme) c6zc.A00.get();
                    bitSet2222.set(1);
                    c1925696c2222.A08 = !z;
                    bitSet2222.set(6);
                    c1925696c2222.A04 = string;
                    bitSet2222.set(2);
                    c1925696c2222.A03 = str3222;
                    c1925696c2222.A05 = strA0k222;
                    bitSet2222.set(4);
                    c1925696c2222.A06 = string2;
                    bitSet2222.set(5);
                    c1925696c2222.A01 = c6zf2222;
                    bitSet2222.set(0);
                    AbstractC88894Cm.A05(bitSet2222, c1925796d2222.A03, 7);
                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    }
                    lithoView2222.A10(c1925696c2222);
                    c43961wV2222.A04();
                    threadSummary = this.A00;
                    if (threadSummary == null) {
                    }
                }
                C24750yX.A0F(string);
                String str32222 = this.A03;
                String strA0k2222 = AbstractC93744aC.A0k(A00(c0m4), 2132025931);
                if (A02(this)) {
                }
                string2 = resourcesA005.getString(i5);
                C6ZF c6zf22222 = this.A0P;
                C24750yX.A0G(string, 2);
                C24750yX.A0G(c6zf22222, 6);
                C43961wV c43961wV22222 = c6zc.A01;
                c43961wV22222.A01();
                View viewA0122222 = c43961wV22222.A01();
                C24750yX.A0C(viewA0122222);
                LithoView lithoView22222 = (LithoView) viewA0122222;
                C1925796d c1925796d22222 = new C1925796d(lithoView22222.A0A, new C1925696c());
                C1925696c c1925696c22222 = c1925796d22222.A01;
                c1925696c22222.A00 = fbUserSession;
                BitSet bitSet22222 = c1925796d22222.A02;
                bitSet22222.set(3);
                c1925696c22222.A07 = string3;
                c1925696c22222.A02 = (MigColorScheme) c6zc.A00.get();
                bitSet22222.set(1);
                c1925696c22222.A08 = !z;
                bitSet22222.set(6);
                c1925696c22222.A04 = string;
                bitSet22222.set(2);
                c1925696c22222.A03 = str32222;
                c1925696c22222.A05 = strA0k2222;
                bitSet22222.set(4);
                c1925696c22222.A06 = string2;
                bitSet22222.set(5);
                c1925696c22222.A01 = c6zf22222;
                bitSet22222.set(0);
                AbstractC88894Cm.A05(bitSet22222, c1925796d22222.A03, 7);
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                }
                lithoView22222.A10(c1925696c22222);
                c43961wV22222.A04();
                threadSummary = this.A00;
                if (threadSummary == null) {
                }
            }
        }
        this.A0K.A01.A03();
    }

    public boolean A04() {
        ThreadSummary threadSummary = this.A00;
        User user = this.A01;
        if (threadSummary == null || threadSummary.A0c == EnumC28011By.A0E || !this.A02.A00(21)) {
            return false;
        }
        if (user == null) {
            return true;
        }
        this.A0O.get();
        return user.A0r.A00(1);
    }
}
