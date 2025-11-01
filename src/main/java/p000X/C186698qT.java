package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qT */
/* loaded from: classes5.dex */
public final class C186698qT extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f453$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186698qT(int i, Object obj, Object obj2) {
        super(0);
        this.f453$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x044f  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        List listA1E;
        boolean z;
        ThreadPRETltvLogger threadPRETltvLogger;
        String str;
        long j;
        int dimensionPixelSize;
        switch (this.f453$t) {
            case 0:
                HashMap mapA0w = AnonymousClass001.A0w();
                C167327sI c167327sI = (C167327sI) this.A01;
                mapA0w.put(AbstractC56223RyW.A00(13), c167327sI.B6L().name());
                mapA0w.put("can_skip_bind", String.valueOf(C167327sI.A0t(c167327sI, (C6J9) this.A00)));
                return mapA0w;
            case 1:
                C0X0 c0x0 = ((C71I) this.A01).A07;
                if (c0x0 != null) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    AbstractC26587CgC.A00(c0x0, new DYS(this.A00, 3));
                }
                return C0Es.A00;
            case 2:
                if (!(this.A00 instanceof ActivateText)) {
                    ((InputMethodManager) AbstractC165627oS.A12(((C137236bs) this.A01).A00, 131209)).toggleSoftInput(0, 0);
                }
                return C0Es.A00;
            case 3:
                C140626hx c140626hx = (C140626hx) this.A01;
                FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
                C24750yX.A0G(fbUserSessionAo4, 0);
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
                C24750yX.A0G(interfaceC22348Ak9Af7, 0);
                InterfaceC22073Af9 interfaceC22073Af9 = (InterfaceC22073Af9) this.A00;
                C1509370m c1509370m = new C1509370m(C01882._name_removed__res_0x7f19009a);
                C1509370m c1509370m2 = new C1509370m(C01882._name_removed__res_0x7f19009a);
                C1509370m c1509370m3 = new C1509370m(C01882._name_removed__res_0x7f190019);
                ANF anf = new ANF();
                anf.A05 = interfaceC22348Ak9Af7;
                anf.A00 = 2132031831;
                anf.A07 = interfaceC22073Af9;
                anf.A02 = c1509370m;
                anf.A03 = c1509370m2;
                anf.A01 = fbUserSessionAo4;
                anf.A04 = c1509370m3;
                anf.A06 = new C166907rG();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return anf;
            case 4:
                return new C21392AKs(C186848qi.A00((C186848qi) this.A01), (C0K4) this.A00);
            case 5:
            case 6:
            default:
                return new ANS((C206649r4) AbstractC165607oQ.A14(this.A01), (C1514472u) this.A00);
            case 7:
                AbstractC272018e.A05(68493);
                C140626hx c140626hx2 = (C140626hx) this.A01;
                return new C167487sb(c140626hx2.AZ5(), c140626hx2.Ao4(), new C148706wT(c140626hx2.BIw()), (InterfaceC36410HRk) this.A00, c140626hx2.Amx(), ((C149256xQ) c140626hx2.A07).A0W.BIu());
            case 8:
                C135486Wt c135486Wt = (C135486Wt) AbstractC272018e.A05(65802);
                C140626hx c140626hx3 = (C140626hx) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                final C169977wq c169977wq = new C169977wq(fbUserSession, c135486Wt, c140626hx3);
                C125125um c125125um = (C125125um) AbstractC272018e.A05(66084);
                final C169987wr c169987wr = new C169987wr(fbUserSession, c125125um, c140626hx3);
                boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(66156)).booleanValue();
                final C169997ws c169997ws = new C169997ws(fbUserSession, c125125um, c140626hx3);
                final C170007wt c170007wt = new C170007wt(c140626hx3);
                C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                Integer numA00 = ((C1YA) C272118f.A01(67656)).A00() ? C0RG.A00 : C34781ei.A01().A00();
                final ThreadKey threadKeyBIw = c140626hx3.BIw();
                if (threadKeyBIw.A1D()) {
                    listA1E = C17700kr.A00;
                } else {
                    final boolean zA1W = C18O.A1W(numA00, C0RG.A01);
                    InterfaceC22188AhH interfaceC22188AhH = new InterfaceC22188AhH(threadKeyBIw, c169977wq, zA1W) { // from class: X.7wu
                        public final ThreadKey A00;
                        public final C169977wq A01;
                        public final boolean A02;

                        {
                            this.A00 = threadKeyBIw;
                            this.A02 = zA1W;
                            this.A01 = c169977wq;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public String Az1(Context context, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0G(context, 0);
                            return C18N.A0t(context, 2132020757);
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean Bux(Context context, View view, InterfaceC164647mX interfaceC164647mX) {
                            boolean zA0Q = C24750yX.A0Q(0, context, interfaceC164647mX);
                            UserKey userKey = ((AbstractC187088rA) interfaceC164647mX).A05.A03;
                            if (userKey == null) {
                                return false;
                            }
                            C169977wq c169977wq2 = this.A01;
                            C140626hx c140626hx4 = c169977wq2.A02;
                            Context contextAZ5 = c140626hx4.AZ5();
                            C51S c51s = (C51S) AbstractC93744aC.A0c(contextAZ5, zA0Q ? 1 : 0, 65901);
                            C2BR c2br = (C2BR) C273318u.A05(contextAZ5, 66826);
                            FbUserSession fbUserSession2 = c169977wq2.A00;
                            c2br.A00(contextAZ5, fbUserSession2, userKey).A02(new AC6(context, fbUserSession2, c51s, c169977wq2.A01, userKey, c140626hx4));
                            return zA0Q;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean D8Z(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0G(interfaceC164647mX, 0);
                            if (((AbstractC187088rA) interfaceC164647mX).A0F) {
                                return false;
                            }
                            if (C6EI.A09(interfaceC164647mX)) {
                                return this.A02;
                            }
                            ThreadKey threadKey = this.A00;
                            return !threadKey.A1P() && threadKey.A1C();
                        }
                    };
                    FbUserSession fbUserSessionA00 = C186848qi.A00(c140626hx3);
                    InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx3.Ar1();
                    listA1E = AbstractC93734aB.A1E(new InterfaceC22188AhH[]{interfaceC22188AhH, new C165917ov(fbUserSessionA00, threadKeyBIw, interfaceC90084IgAr1), new InterfaceC22188AhH(threadKeyBIw, c169987wr) { // from class: X.7wv
                        public final ThreadKey A00;
                        public final C169987wr A01;

                        {
                            this.A00 = threadKeyBIw;
                            this.A01 = c169987wr;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public String Az1(Context context, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0G(context, 0);
                            return C18N.A0t(context, 2132020762);
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean Bux(Context context, View view, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0H(interfaceC164647mX, 1, view);
                            String str2 = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
                            C24750yX.A0C(str2);
                            Long lA0g = AbstractC18180ln.A0g(str2);
                            if (lA0g == null) {
                                return false;
                            }
                            long jLongValue = lA0g.longValue();
                            C169987wr c169987wr2 = this.A01;
                            Context contextA0B = AbstractC93734aB.A0B(view);
                            C140626hx c140626hx4 = c169987wr2.A02;
                            ThreadKey threadKeyBIw2 = c140626hx4.BIw();
                            if (threadKeyBIw2.A1F()) {
                                c169987wr2.A01.A05(contextA0B, c169987wr2.A00, threadKeyBIw2, "sender_tile", jLongValue, false);
                                return true;
                            }
                            AbstractC165877or.A00(contextA0B, c169987wr2.A00, c169987wr2.A01, c140626hx4, jLongValue, false);
                            return true;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean D8Z(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                            boolean zA0Q = C24750yX.A0Q(0, interfaceC164647mX, capabilities);
                            if (capabilities.A00(25)) {
                                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                                if (!abstractC187088rA.A0F && abstractC187088rA.A05.A00() == C2MA.NOT_BLOCKED && !C6EI.A09(interfaceC164647mX) && !this.A00.A1P()) {
                                    return zA0Q;
                                }
                            }
                            return false;
                        }
                    }, zBooleanValue ? new InterfaceC22188AhH(threadKeyBIw, c169997ws) { // from class: X.7ww
                        public final ThreadKey A00;
                        public final C169997ws A01;

                        {
                            this.A00 = threadKeyBIw;
                            this.A01 = c169997ws;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public String Az1(Context context, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0G(context, 0);
                            return C18N.A0t(context, 2132020749);
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean Bux(Context context, View view, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0H(interfaceC164647mX, 1, view);
                            String str2 = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
                            C24750yX.A0C(str2);
                            Long lA0g = AbstractC18180ln.A0g(str2);
                            if (lA0g == null) {
                                return false;
                            }
                            long jLongValue = lA0g.longValue();
                            C169997ws c169997ws2 = this.A01;
                            Context contextA0B = AbstractC93734aB.A0B(view);
                            C140626hx c140626hx4 = c169997ws2.A02;
                            ThreadKey threadKeyBIw2 = c140626hx4.BIw();
                            if (threadKeyBIw2.A1F()) {
                                c169997ws2.A01.A05(contextA0B, c169997ws2.A00, threadKeyBIw2, "sender_tile", jLongValue, true);
                                return true;
                            }
                            AbstractC165877or.A00(contextA0B, c169997ws2.A00, c169997ws2.A01, c140626hx4, jLongValue, true);
                            return true;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean D8Z(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                            boolean zA0Q = C24750yX.A0Q(0, interfaceC164647mX, capabilities);
                            if (capabilities.A00(24)) {
                                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                                if (!abstractC187088rA.A0F && abstractC187088rA.A05.A00() == C2MA.NOT_BLOCKED && !C6EI.A09(interfaceC164647mX) && !this.A00.A1P()) {
                                    return zA0Q;
                                }
                            }
                            return false;
                        }
                    } : null, !threadKeyBIw.A17() ? new C165927ow(fbUserSessionA00, threadKeyBIw, interfaceC90084IgAr1) : null, c34781ei.A15(fbUserSessionA00) ? new InterfaceC22188AhH(c170007wt) { // from class: X.7wx
                        public final C170007wt A00;

                        {
                            this.A00 = c170007wt;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public String Az1(Context context, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0G(context, 0);
                            return C18N.A0t(context, 2132020752);
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean Bux(Context context, View view, InterfaceC164647mX interfaceC164647mX) {
                            C22367AkT c22367AkTA0G;
                            C140626hx c140626hx4 = this.A00.A00;
                            Context contextAZ5 = c140626hx4.AZ5();
                            C62082rd c62082rdAo0 = c140626hx4.Ao0();
                            C2ON c2on = C2ON.A0R;
                            View view2 = c62082rdAo0.mView;
                            if (view2 == null || (c22367AkTA0G = C18O.A0G()) == null) {
                                return true;
                            }
                            c22367AkTA0G.A08(contextAZ5, c140626hx4.Ar1().BjJ(), c2on, AbstractC44921yC.A00(view2), false, false);
                            return true;
                        }

                        @Override // p000X.InterfaceC22188AhH
                        public boolean D8Z(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                            C24750yX.A0G(interfaceC164647mX, 0);
                            return C6EI.A09(interfaceC164647mX);
                        }
                    } : null});
                }
                C149256xQ c149256xQ = (C149256xQ) c140626hx3.A07;
                MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
                C170057wy c170057wy = C170057wy.A00;
                InterfaceC22050Aem interfaceC22050Aem = (InterfaceC22050Aem) c149256xQ.B8k().getValue();
                if (threadKeyBIw.A1F()) {
                    z = C18N.A1X(((C79553mp) AbstractC29061Hl.A06(fbUserSession, 68591)).A00, 72343239428024072L) ? false : true;
                }
                return new C165957oz(migColorSchemeAf6, C165847oo.A00, C148056vG.A00, interfaceC22050Aem, c170057wy, listA1E, false, false, z);
            case 9:
                return C32391Zs.A00((FbUserSession) this.A00, (C32391Zs) C273418w.A0D(((C182778iv) this.A01).A00), 1052862948);
            case 10:
                Context contextA00 = AbstractC480329m.A00((C479229a) this.A00);
                C169427vv c169427vv = (C169427vv) this.A01;
                return new C7t9(contextA00, c169427vv.A00, c169427vv.A01, c169427vv.A02, c169427vv.A05, c169427vv.A04);
            case 11:
                return new C131016Ek(((C86K) this.A01).A03, (C131006Ej) this.A00);
            case 12:
                C170777yA c170777yA = (C170777yA) this.A01;
                InterfaceC22060Aew interfaceC22060Aew = c170777yA.A04;
                Resources resources = ((C479229a) this.A00).A06.A0C.getResources();
                C24750yX.A0C(resources);
                return interfaceC22060Aew.AWP(resources, c170777yA.A06);
            case 13:
                C170777yA c170777yA2 = (C170777yA) this.A01;
                InterfaceC22058Aeu interfaceC22058Aeu = c170777yA2.A01;
                Context context = ((C479229a) this.A00).A06.A0C;
                C24750yX.A0C(context);
                return interfaceC22058Aeu.AWd(context, c170777yA2.A03, c170777yA2.A0A);
            case 14:
                C49312Fh c49312FhA05 = C49302Fg.A05(((C479229a) this.A00).A06, 0);
                C170667xy c170667xy = (C170667xy) this.A01;
                c49312FhA05.A2S(c170667xy.A02);
                c49312FhA05.A1K(c170667xy.A01);
                c49312FhA05.A1A(c170667xy.A00);
                return c49312FhA05.A2N();
            case 15:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "message_list_adapt";
                InterfaceC22294AjH interfaceC22294AjH = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH, str);
            case 16:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "message_list_combine";
                InterfaceC22294AjH interfaceC22294AjH2 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH2, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH2, str);
            case 17:
                return new C142386lM((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "message_list_data_fetch");
            case 18:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "message_list_recycler_view_layout";
                InterfaceC22294AjH interfaceC22294AjH22 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH22, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH22, str);
            case 19:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "message_list_recycler_view_measure";
                InterfaceC22294AjH interfaceC22294AjH222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH222, str);
            case 20:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "message_row_generation";
                InterfaceC22294AjH interfaceC22294AjH2222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH2222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH2222, str);
            case 21:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "messages_container_layout_create";
                InterfaceC22294AjH interfaceC22294AjH22222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH22222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH22222, str);
            case 22:
                return new C142386lM((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "messages_render_complete");
            case 23:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "message_list_on_data_render";
                InterfaceC22294AjH interfaceC22294AjH222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH222222, str);
            case 24:
                return new C142386lM((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "threadview_parallel_fetch");
            case 25:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "primary_data_load_on_data_loaded";
                InterfaceC22294AjH interfaceC22294AjH2222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH2222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH2222222, str);
            case 26:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "primary_data_load_subscribe";
                InterfaceC22294AjH interfaceC22294AjH22222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH22222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH22222222, str);
            case 27:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "primary_data_load_translation";
                InterfaceC22294AjH interfaceC22294AjH222222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH222222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH222222222, str);
            case 28:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "secondary_data_load_on_data_loaded";
                InterfaceC22294AjH interfaceC22294AjH2222222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH2222222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH2222222222, str);
            case 29:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "secondary_data_load_on_recent_data_loaded";
                InterfaceC22294AjH interfaceC22294AjH22222222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH22222222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH22222222222, str);
            case 30:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "secondary_data_load_subscribe";
                InterfaceC22294AjH interfaceC22294AjH222222222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH222222222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH222222222222, str);
            case 31:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "thread_source_data_processing";
                InterfaceC22294AjH interfaceC22294AjH2222222222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH2222222222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH2222222222222, str);
            case 32:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "mailbox_data_request";
                InterfaceC22294AjH interfaceC22294AjH22222222222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH22222222222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH22222222222222, str);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C142386lM((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "threadview_on_setup");
            case 34:
                return new C142376lL((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "threadview_on_create_view");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C142376lL((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "threadview_on_fragment_create");
            case 36:
                return new C142376lL((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "threadview_on_resume");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new C142376lL((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "threadview_lifecycle_listener_on_create_view");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C142376lL((ThreadPRETltvLogger) this.A00, (InterfaceC22294AjH) this.A01, "threadview_lifecycle_listener_on_fragment_visible");
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                threadPRETltvLogger = (ThreadPRETltvLogger) this.A00;
                str = "title_bar_on_create_layout";
                InterfaceC22294AjH interfaceC22294AjH222222222222222 = (InterfaceC22294AjH) this.A01;
                C24750yX.A0G(threadPRETltvLogger, 1);
                C24750yX.A0G(interfaceC22294AjH222222222222222, 3);
                return new C142356lH(threadPRETltvLogger, interfaceC22294AjH222222222222222, str);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                List list = (List) this.A00;
                return !list.isEmpty() ? new C167277s4(((C7s0) this.A01).A0G.Ao4(), C0RG.A01, list) : C21447ANb.A01;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                final InterfaceC22279Aiz interfaceC22279Aiz = (InterfaceC22279Aiz) ((C86Z) this.A01).A04.getValue();
                final InterfaceC22348Ak9 interfaceC22348Ak9 = ((C86F) this.A00).A0B;
                return new InterfaceC165467o1(interfaceC22348Ak9, interfaceC22279Aiz) { // from class: X.86f
                    public final InterfaceC21901AcL A00;
                    public final InterfaceC22290AjA A01;
                    public final InterfaceC22279Aiz A02;

                    {
                        C24750yX.A0G(interfaceC22279Aiz, 1);
                        this.A02 = interfaceC22279Aiz;
                        this.A01 = interfaceC22348Ak9;
                        this.A00 = EnumC149266xR.A0K;
                    }

                    @Override // p000X.InterfaceC165467o1
                    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list2, int i) {
                        C24750yX.A0G(c44101wk, 0);
                        C24750yX.A0G(c1gb, 2);
                        C24750yX.A0G(interfaceC21908AcS, 3);
                        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                        C6ER c6er = c131016Ek.A01.A02;
                        InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(C1297669b.A00);
                        if (interfaceC118405heB09 == null) {
                            throw C18N.A0j();
                        }
                        boolean z2 = ((C130816Dl) interfaceC118405heB09).A02;
                        InterfaceC22290AjA interfaceC22290AjA = this.A01;
                        Context context2 = c44101wk.A0C;
                        C24750yX.A0C(context2);
                        C169397vs c169397vsAz6 = interfaceC22290AjA.Az6(context2, interfaceC164647mX);
                        if (c169397vsAz6 == null) {
                            c169397vsAz6 = C169397vs.A02;
                        }
                        return new C169407vt(c1gb, this.A02.Agk(c6er, z2), c169397vsAz6.A00, Double.doubleToRawLongBits(c169397vsAz6.A01));
                    }

                    @Override // p000X.InterfaceC163077jr
                    public /* bridge */ /* synthetic */ Object AoT() {
                        return this.A00;
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C81O c81o = (C81O) this.A01;
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) ((C273418w) this.A00).A00.get();
                if (c81o.A01 == C2ZY.A07) {
                    long jNow = interfaceC17960lN.now() - c81o.A00;
                    j = 3000;
                    if (jNow > 0) {
                        j = 3000 - jNow;
                        if (j < 0) {
                            j = 0;
                        }
                    }
                }
                return Long.valueOf(j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C1728385h c1728385h = (C1728385h) this.A01;
                Long l = c1728385h.A0M;
                boolean z2 = c1728385h.A0c;
                C1282862g c1282862g = (C1282862g) this.A00;
                InterfaceC22180Ah9 interfaceC22180Ah9 = c1728385h.A09;
                if (l != null && ((!z2 || c1282862g == null || c1282862g.A06 == null || c1282862g.A00 == null) && interfaceC22180Ah9 != null)) {
                    interfaceC22180Ah9.DIV(EnumC1728985n.A02, l.longValue(), false);
                }
                return new C2JO(new C8sD(37));
            case 44:
                C43081up c43081upA01 = AbstractC42831uN.A01();
                C1728385h c1728385h2 = (C1728385h) this.A01;
                InterfaceC22180Ah9 interfaceC22180Ah92 = c1728385h2.A09;
                Long l2 = c1728385h2.A0M;
                Object obj = this.A00;
                if (l2 != null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525008885134L)) {
                    AbstractC42681u7.A02(null, null, new C186498q8(interfaceC22180Ah92, obj, l2, (InterfaceC09350Kg) null, 11), c43081upA01, 3);
                }
                return new C2JO(new C187728sQ(c43081upA01, 26));
            case 45:
                C1728385h c1728385h3 = (C1728385h) this.A01;
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                InterfaceC22189AhI interfaceC22189AhI = c1728385h3.A0F;
                Photo photo = c1728385h3.A0E;
                Integer num = photo.A0K ? C0RG.A01 : photo.A0C != null ? C0RG.A0N : C0RG.A00;
                if (interfaceC22189AhI == null) {
                    return null;
                }
                Context context2 = c41681s6.A0C;
                C24750yX.A0C(context2);
                return interfaceC22189AhI.B3z(context2, num);
            case 46:
                C1728385h c1728385h4 = (C1728385h) this.A01;
                InterfaceC22189AhI interfaceC22189AhI2 = c1728385h4.A0F;
                if (interfaceC22189AhI2 == null) {
                    return null;
                }
                Context context3 = ((C479229a) this.A00).A06.A0C;
                C24750yX.A0C(context3);
                return interfaceC22189AhI2.B59(context3, c1728385h4.A0E);
            case 47:
                InterfaceC22073Af9 interfaceC22073Af92 = ((C1728185f) this.A01).A09;
                if (interfaceC22073Af92 != null) {
                    interfaceC22073Af92.CQm((InterfaceC21908AcS) this.A00);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C169367vp c169367vp = (C169367vp) this.A01;
                if (c169367vp.A0Q) {
                    Resources resourcesA09 = AbstractC165607oQ.A09(((C479229a) this.A00).A06);
                    dimensionPixelSize = resourcesA09.getDisplayMetrics().widthPixels - resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190061);
                } else {
                    Integer num2 = c169367vp.A0I;
                    dimensionPixelSize = num2 != null ? ((C479229a) this.A00).A06.A0C.getResources().getDimensionPixelSize(num2.intValue()) : (int) (r1.getDisplayMetrics().widthPixels * 0.7f);
                }
                return Integer.valueOf(dimensionPixelSize);
        }
    }
}
