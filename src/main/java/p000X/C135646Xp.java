package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Xp */
/* loaded from: classes4.dex */
public final class C135646Xp extends EDI {
    public ThreadSummary A00;
    public MigColorScheme A01;
    public User A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final Context A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final String A0I;
    public final C273418w A0J;

    public C135646Xp(Context context) {
        C24750yX.A0G(context, 1);
        this.A09 = context;
        this.A01 = LightColorScheme.A00();
        this.A03 = "no_warning";
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        this.A0I = string;
        this.A0C = C273518x.A00(66220);
        this.A0J = C273518x.A00(100584);
        this.A0E = C273518x.A00(65574);
        this.A0D = C273518x.A00(99183);
        this.A0A = C273518x.A00(67365);
        this.A0G = C273518x.A00(67509);
        this.A0B = C273518x.A00(16406);
        this.A0H = C273518x.A00(16424);
        this.A0F = C273518x.A00(67656);
    }

    @NeverInline
    public static final GDD A00(C135646Xp c135646Xp) {
        return (GDD) C273418w.A0D(c135646Xp.A0J);
    }

    public static final void A01(FbUserSession fbUserSession, C135646Xp c135646Xp, String str) {
        AdContextData adContextData;
        String str2;
        ThreadSummary threadSummary = c135646Xp.A00;
        if (threadSummary == null || (adContextData = threadSummary.A0z) == null || (str2 = adContextData.A03) == null) {
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "ad_id");
        C06T.A00(c06tA0Q, C18O.A0g(threadSummary.A0i), "thread_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "warning_status");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "queryParams");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C30929EeI.class, "FBMMessageMutation", null, null, "fbandroid", 1568626398, 0, 2904154739L, 2904154739L, false, true));
        AbstractC93734aB.A1N(c99824lLA00, 529121621636450L);
        C273418w.A0J(c135646Xp.A0B, new H8K(4, threadSummary, c135646Xp, fbUserSession), c1obA02.A05(c99824lLA00, C1081055s.A01));
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C135646Xp c135646Xp) {
        Capabilities capabilities;
        String strA03;
        C273418w c273418w;
        HT1 ht1;
        int i;
        Object[] objArr;
        String string;
        User user;
        String string2;
        C43961wV c43961wV;
        LithoView lithoView;
        C154877Ky c154877KyA00;
        String strA032;
        HT1 ht12;
        int i2;
        Object[] objArr2;
        Capabilities capabilities2;
        if (!c135646Xp.A06()) {
            Object obj = ((EDI) c135646Xp).A00;
            if (obj != null) {
                C135656Xq c135656Xq = (C135656Xq) obj;
                if (c135656Xq.A09.A06()) {
                    c135646Xp.A06 = false;
                    c135656Xq.A09.A03();
                    return;
                }
                return;
            }
            return;
        }
        User user2 = c135646Xp.A02;
        if (user2 != null) {
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c135646Xp.A09);
            if (((EDI) c135646Xp).A00 == null || !((C34331dm) C273418w.A0D(c135646Xp.A0A)).A03(fbUserSessionA0M, 31)) {
                return;
            }
            if (c135646Xp.A07 && c135646Xp.A08) {
                if (!c135646Xp.A06) {
                    GDD gddA00 = A00(c135646Xp);
                    long jA09 = AbstractC93734aB.A09(user2.A17);
                    String str = c135646Xp.A0I;
                    C24750yX.A0G(str, 2);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(gddA00.A00), "in_thread_warning_impression");
                    if (c62112rgA0A.isSampled()) {
                        AbstractC93744aC.A1A(c62112rgA0A, jA09);
                        c62112rgA0A.A0E("was_shown_report");
                        AbstractC93734aB.A1L(c62112rgA0A, str);
                        c62112rgA0A.Beo();
                    }
                    c135646Xp.A06 = true;
                }
                C135656Xq c135656Xq2 = (C135656Xq) c135646Xp.A04();
                MigColorScheme migColorScheme = c135646Xp.A01;
                boolean zA06 = ((C1A9) C273418w.A0D(c135646Xp.A0C)).A06(17, false);
                C273418w c273418w2 = c135646Xp.A0E;
                String strA0k = AbstractC93744aC.A0k((HT1) C273418w.A0D(c273418w2), 2132021226);
                String strA0l = AbstractC93744aC.A0l((HT1) C273418w.A0D(c273418w2), user2.A0a.A03(), 2132021227);
                C24750yX.A0C(strA0l);
                C24750yX.A0G(migColorScheme, 0);
                c43961wV = c135656Xq2.A09;
                lithoView = (LithoView) c43961wV.A01();
                c154877KyA00 = C135656Xq.A00(c135656Xq2, migColorScheme, strA0k, strA0l, 2132019332, 2132019336, true, zA06);
            } else {
                C272118f.A01(67132);
                C273418w.A0G(c135646Xp.A0D);
                boolean z = C182508iO.A00(fbUserSessionA0M) && !c135646Xp.A07;
                boolean zA0C = user2.A0C();
                int i3 = C18N.A1X(C1CO.A0B(fbUserSessionA0M, 0), 36314876201804720L) ? 2132034364 : 2132034363;
                C0M4 c0m4 = c135646Xp.A0G.A00;
                c0m4.get();
                ThreadSummary threadSummary = c135646Xp.A00;
                if (threadSummary == null || (capabilities2 = threadSummary.A13) == null || !capabilities2.A00(17)) {
                    c0m4.get();
                    ThreadSummary threadSummary2 = c135646Xp.A00;
                    boolean z2 = (threadSummary2 == null || (capabilities = threadSummary2.A13) == null || !capabilities.A00(30)) ? false : true;
                    C135656Xq c135656Xq3 = (C135656Xq) c135646Xp.A04();
                    MigColorScheme migColorScheme2 = c135646Xp.A01;
                    User user3 = c135646Xp.A02;
                    if (user3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C0M4 c0m42 = c135646Xp.A0F.A00;
                    if (!((C1YA) c0m42.get()).A00()) {
                        boolean z3 = user3.A05;
                        if (z3) {
                            c273418w = c135646Xp.A0E;
                            ht1 = (HT1) C273418w.A0D(c273418w);
                            i = 2132019339;
                            objArr = new Object[1];
                            strA03 = user3.A0a.A02();
                        } else if (user3.A0C()) {
                            strA03 = user3.A1S;
                            String str2 = user3.A0a.displayName;
                            if (str2 == null || str2.length() == 0 || str2.equals(strA03)) {
                                c273418w = c135646Xp.A0E;
                                ht1 = (HT1) C273418w.A0D(c273418w);
                                i = 2132019330;
                                objArr = new Object[1];
                            } else {
                                c273418w = c135646Xp.A0E;
                                ht1 = (HT1) C273418w.A0D(c273418w);
                                i = 2132019329;
                                objArr = new Object[2];
                                objArr[0] = str2;
                                objArr[1] = strA03;
                                string = ht1.getString(i, objArr);
                                C24750yX.A0C(string);
                                user = c135646Xp.A02;
                                if (user != null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if (((C1YA) c0m42.get()).A00() || user.A05) {
                                    string2 = "";
                                } else {
                                    if (zA0C) {
                                        strA032 = user.A1S;
                                        ht12 = (HT1) C273418w.A0D(c273418w);
                                        i2 = 2132019326;
                                    } else if (z) {
                                        strA032 = user.A0a.A03();
                                        boolean z4 = user.A2E;
                                        ht12 = (HT1) C273418w.A0D(c273418w);
                                        i2 = 2132019325;
                                        if (!z4) {
                                            i2 = 2132019300;
                                            objArr2 = new Object[1];
                                            strA032 = ((HT1) C273418w.A0D(c273418w)).getString(2132022450);
                                        }
                                        objArr2[0] = strA032;
                                        string2 = ht12.getString(i2, objArr2);
                                        C24750yX.A0C(string2);
                                    } else {
                                        string2 = ((HT1) C273418w.A0D(c273418w)).getString(c135646Xp.A07 ? 2132029941 : 2132019300);
                                        C24750yX.A0C(string2);
                                    }
                                    objArr2 = new Object[1];
                                    objArr2[0] = strA032;
                                    string2 = ht12.getString(i2, objArr2);
                                    C24750yX.A0C(string2);
                                }
                                C24750yX.A0G(migColorScheme2, 0);
                                c43961wV = c135656Xq3.A09;
                                lithoView = (LithoView) c43961wV.A01();
                                c154877KyA00 = C135656Xq.A00(c135656Xq3, migColorScheme2, string, string2, 2132034778, i3, false, z2);
                            }
                        } else if (z) {
                            boolean zA1W = C18O.A1W(user3.A02(), C2MA.FULLY_BLOCKED);
                            String strA02 = user3.A0a.A02();
                            boolean z5 = user3.A2E;
                            c273418w = c135646Xp.A0E;
                            if (z5) {
                                string = ((HT1) C273418w.A0D(c273418w)).getString(2132019328);
                                C24750yX.A0C(string);
                                user = c135646Xp.A02;
                                if (user != null) {
                                }
                            } else {
                                ht1 = (HT1) C273418w.A0D(c273418w);
                                i = zA1W ? 2132019334 : 2132019335;
                                objArr = new Object[2];
                                objArr[0] = strA02;
                                strA03 = ((HT1) C273418w.A0D(c273418w)).getString(2132022450);
                                objArr[1] = strA03;
                                string = ht1.getString(i, objArr);
                                C24750yX.A0C(string);
                                user = c135646Xp.A02;
                                if (user != null) {
                                }
                            }
                        } else {
                            strA03 = user3.A0a.A03();
                            c273418w = c135646Xp.A0E;
                            ht1 = (HT1) C273418w.A0D(c273418w);
                            i = 2132019327;
                            objArr = new Object[1];
                        }
                        objArr[0] = strA03;
                        string = ht1.getString(i, objArr);
                        C24750yX.A0C(string);
                        user = c135646Xp.A02;
                        if (user != null) {
                        }
                    }
                }
            }
            lithoView.A11(c154877KyA00);
            c43961wV.A04();
        }
    }

    public boolean A06() {
        ThreadSummary threadSummary;
        AdContextData adContextData;
        int iIntValue;
        User user = this.A02;
        if (user == null) {
            return false;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A09, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!user.A0D()) {
            if (user.A02() == C2MA.NOT_BLOCKED) {
                return false;
            }
            ThreadSummary threadSummary2 = this.A00;
            if (threadSummary2 == null) {
                return true;
            }
            return ThreadKey.A0q(threadSummary2.A0i);
        }
        boolean zA1X = false;
        if (this.A07 && user.A02() != C2MA.BLOCKED_ON_MESSENGER && (threadSummary = this.A00) != null && (adContextData = threadSummary.A0z) != null && ThreadKey.A0q(threadSummary.A0i) && ((iIntValue = adContextData.A00().intValue()) == 3 || iIntValue == 1)) {
            zA1X = C18N.A1X(C1CO.A08(), 36312728717039174L);
            this.A05 = zA1X;
        }
        if (zA1X) {
            this.A08 = true;
            return true;
        }
        this.A08 = false;
        return user.A02() == C2MA.BLOCKED_ON_MESSENGER;
    }
}
