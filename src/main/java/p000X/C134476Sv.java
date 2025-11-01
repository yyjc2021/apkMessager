package p000X;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.threadview.ThreadViewMessagesRecyclerView;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayDeque;

/* renamed from: X.6Sv */
/* loaded from: classes4.dex */
public final class C134476Sv extends C79Z implements InterfaceC165367nq {
    public int A00;
    public int A01;
    public int A02;
    public Handler A03;
    public Handler A04;
    public C0X0 A05;
    public C0X0 A06;
    public LinearLayoutManager A07;
    public C4FK A08;
    public InterfaceC78153k7 A09;
    public C44101wk A0A;
    public C44481xR A0B;
    public C44471xQ A0C;
    public C44291x3 A0D;
    public ThreadKey A0E;
    public ThreadSummary A0F;
    public C135936Yy A0G;
    public InterfaceC141096ir A0H;
    public InterfaceC22119Ag1 A0I;
    public C6Z9 A0J;
    public C6ZT A0K;
    public C181438gI A0L;
    public C6ZA A0M;
    public ThreadViewMessagesRecyclerView A0N;
    public User A0O;
    public Capabilities A0P;
    public ImmutableList A0Q;
    public ImmutableList A0R;
    public Runnable A0S;
    public Runnable A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public final Context A0Z;
    public final InterfaceC161857hn A0a;
    public final AbstractC89334Eq A0b;
    public final FbUserSession A0c;
    public final C0M4 A0e;
    public final C0M4 A0f;
    public final C0M4 A0g;
    public final C0M4 A0h;
    public final C0M4 A0i;
    public final InterfaceC162357ib A0k;
    public final C6T5 A0l;
    public final C6TO A0m;
    public final C6TP A0n;
    public final C6T9 A0o;
    public final C6TK A0p;
    public final C134436Sr A0q;
    public final Runnable A0r;
    public final Runnable A0s;
    public final Runnable A0t;
    public final Runnable A0u;
    public final ArrayDeque A0v;
    public final AbstractC10740Re A0w;
    public final C0M4 A0x;
    public final InterfaceC30148EAi A0y;
    public final C6T2 A0z;
    public final InterfaceC165037nE A10;
    public final HPX A11;
    public final InterfaceC21998Adv A12;
    public final C134506Sy A13;
    public final C134516Sz A14;
    public final C0M4 A0j = new C271818c(68498);
    public final C0M4 A0d = new C271818c(65729);

    public C134476Sv(Context context, AbstractC10740Re abstractC10740Re, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC30148EAi interfaceC30148EAi, C134316Sf c134316Sf, InterfaceC165037nE interfaceC165037nE, HPX hpx, InterfaceC21998Adv interfaceC21998Adv, C134436Sr c134436Sr) {
        C187688sL c187688sL = new C187688sL(this, 3);
        this.A0k = c187688sL;
        this.A0s = new Runnable() { // from class: X.6Sw
            public static final String __redex_internal_original_name = "MessageListSectionsHelper$2";

            public RunnableC134486Sw() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C134476Sv.A03(this.A00);
            }
        };
        this.A0u = new Runnable() { // from class: X.6Sx
            public static final String __redex_internal_original_name = "MessageListSectionsHelper$3";

            public RunnableC134496Sx() {
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.A0N.A0w(r2.A07.A0W() - 1);
            }
        };
        this.A13 = new C134506Sy(this);
        this.A14 = new C134516Sz(this);
        this.A0a = new InterfaceC161857hn() { // from class: X.6T0
            public C6T0() {
            }

            @Override // p000X.InterfaceC161857hn
            public void BpG() {
                C6ZA c6za = this.A00.A0M;
                if (c6za != null) {
                    C6SR c6sr = c6za.A00;
                    ImmutableSet immutableSet = C6SR.A4C;
                    c6sr.A3S.CF7();
                }
            }
        };
        this.A0r = new Runnable() { // from class: X.6T1
            public static final String __redex_internal_original_name = "MessageListSectionsHelper$7";

            public C6T1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C134476Sv c134476Sv = this.A00;
                C4FK c4fk = c134476Sv.A08;
                InterfaceC161857hn interfaceC161857hn = c134476Sv.A0a;
                boolean zA0B = c4fk.A0B();
                if (interfaceC161857hn != null) {
                    if (zA0B) {
                        c4fk.A05.add(interfaceC161857hn);
                    } else {
                        interfaceC161857hn.BpG();
                    }
                }
            }
        };
        this.A0Q = ImmutableList.m410of();
        this.A0R = ImmutableList.m410of();
        this.A0v = new ArrayDeque();
        this.A0V = false;
        this.A0E = null;
        this.A0H = null;
        this.A0P = C5TE.A06;
        this.A0T = null;
        this.A0z = (C6T2) AbstractC272018e.A05(68162);
        this.A0g = new C271918d(68160);
        this.A0i = new C271918d(65849);
        this.A0h = new C271818c(66918);
        this.A0x = new C271918d(66216);
        this.A0t = new Runnable() { // from class: X.6T3
            public static final String __redex_internal_original_name = "MessageListSectionsHelper$8";

            public C6T3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C134476Sv c134476Sv = this.A00;
                ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c134476Sv.A0N;
                if (threadViewMessagesRecyclerView == null || !c134476Sv.A0Y) {
                    return;
                }
                threadViewMessagesRecyclerView.A1F(c134476Sv.A0q);
                c134476Sv.A0Y = false;
            }
        };
        this.A0b = new C190748yV(this, 3);
        this.A0f = new C271918d(68234);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(168);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(65546);
        C6T4 c6t4 = (C6T4) AbstractC272018e.A07(context, 67072);
        Integer num = C1C7.A00;
        this.A0e = new C29931Lm(fbUserSession, 49498);
        this.A0c = fbUserSession;
        this.A0Z = context;
        C6T5 c6t5A07 = ((C186188pa) AbstractC272018e.A05(163)).A07(context, fbUserSession);
        this.A0l = c6t5A07;
        this.A0o = c186188pa.A09(context, fbUserSession, abstractC90674Kz, interfaceC165037nE, c6t5A07, c6t4, C6T8.A02);
        AbstractC272018e.A0F(c4mp);
        try {
            C6TK c6tk = new C6TK(context, fbUserSession, c6t5A07, interfaceC21998Adv);
            AbstractC272018e.A0D();
            this.A0p = c6tk;
            c6tk.A01 = interfaceC187048r6;
            C6T5 c6t5 = c6tk.A07;
            if (interfaceC187048r6 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            c6t5.A05.A02(interfaceC187048r6);
            this.A0q = c134436Sr;
            interfaceC187048r6.A6K(c187688sL);
            c134316Sf.A00.A03(this);
            this.A11 = hpx;
            this.A12 = interfaceC21998Adv;
            this.A10 = interfaceC165037nE;
            this.A0m = (C6TO) abstractC90674Kz.A00(67529);
            this.A0n = (C6TP) abstractC90674Kz.A00(67530);
            this.A0y = interfaceC30148EAi;
            this.A0w = abstractC10740Re;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @NeverInline
    public static int A00(C134476Sv c134476Sv) {
        return c134476Sv.A0Q.size();
    }

    @NeverInline
    public static InterfaceC22329Ajq A01(C134476Sv c134476Sv, int i) {
        return (InterfaceC22329Ajq) c134476Sv.A0Q.get(i);
    }

    public static ImmutableList A02(ImmutableList immutableList, int i, int i2) {
        return (i < 0 || i2 < i || i2 >= immutableList.size()) ? ImmutableList.m410of() : immutableList.subList(i, i2 + 1);
    }

    public static void A03(C134476Sv c134476Sv) {
        ImmutableList immutableList;
        Runnable runnable = c134476Sv.A0S;
        if (runnable != null) {
            c134476Sv.A03.removeCallbacks(runnable);
            c134476Sv.A0S = null;
        }
        if (c134476Sv.A0V) {
            return;
        }
        Runnable runnable2 = c134476Sv.A0T;
        if (runnable2 != null) {
            runnable2.run();
            c134476Sv.A0T = null;
        }
        ArrayDeque arrayDeque = c134476Sv.A0v;
        if (arrayDeque.isEmpty()) {
            A05(c134476Sv, 0);
            return;
        }
        Object objRemove = arrayDeque.remove();
        c134476Sv.hashCode();
        objRemove.hashCode();
        arrayDeque.size();
        if (objRemove instanceof C10230Ou) {
            C10230Ou c10230Ou = (C10230Ou) objRemove;
            immutableList = (ImmutableList) c10230Ou.A00;
            c134476Sv.A0T = (Runnable) c10230Ou.A01;
        } else {
            immutableList = (ImmutableList) objRemove;
        }
        c134476Sv.A06(immutableList, true);
        Runnable runnable3 = c134476Sv.A0s;
        c134476Sv.A0S = runnable3;
        c134476Sv.A03.postDelayed(runnable3, 250L);
    }

    public static void A04(C134476Sv c134476Sv) {
        ComponentsSystrace.A01("MessageListSectionsHelper.updateAdapterForThemeUpdate");
        if (c134476Sv.A0N != null) {
            InterfaceC187048r6 interfaceC187048r6 = c134476Sv.A0p.A01;
            C06D.A02(interfaceC187048r6);
            boolean zBRR = interfaceC187048r6.BRR();
            if (c134476Sv.A0X) {
                if (!zBRR) {
                    c134476Sv.A0Y = true;
                }
            } else if (zBRR) {
                c134476Sv.A0N.A1E(c134476Sv.A0q);
            }
            c134476Sv.A0X = zBRR;
        }
        if (c134476Sv.A0B != null && c134476Sv.A0v.isEmpty()) {
            c134476Sv.A06(c134476Sv.A0R, true);
        }
        ComponentsSystrace.A00();
        InterfaceC187048r6 interfaceC187048r62 = c134476Sv.A0p.A01;
        C135936Yy c135936Yy = c134476Sv.A0G;
        if (c135936Yy != null) {
            C06D.A02(interfaceC187048r62);
            ThreadViewColorScheme threadViewColorSchemeAf5 = interfaceC187048r62.Af5();
            if (threadViewColorSchemeAf5 == null) {
                threadViewColorSchemeAf5 = ((C84443wC) c135936Yy.A03.A00.get()).A01();
            }
            c135936Yy.A07.A00(threadViewColorSchemeAf5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C134476Sv c134476Sv, int i) {
        InterfaceC164967n3 interfaceC164967n3;
        ViewGroup viewGroupAzX;
        if (c134476Sv.A0M != null) {
            int iA1r = c134476Sv.A07.A1r();
            int iA0V = c134476Sv.A07.A0V() - Math.max(0, iA1r - RecyclerView.A05(c134476Sv.A07.A0g(0)));
            C6ZA c6za = c134476Sv.A0M;
            int size = c134476Sv.A0Q.size();
            C6SR c6sr = c6za.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C135996Ze c135996Ze = c6sr.A0t;
            if (c135996Ze != null && c135996Ze.A01 != null) {
                C136016Zg c136016Zg = c135996Ze.A0C;
                if (c136016Zg.A08 && ((C134476Sv) c136016Zg.A0C).A07.A1r() < C136016Zg.A00(c136016Zg)) {
                    A5z a5z = (A5z) C273418w.A0D(c136016Zg.A0B);
                    ThreadSummary threadSummary = c136016Zg.A05;
                    a5z.A05(threadSummary != null ? threadSummary.A0i : null, c136016Zg.A06, c136016Zg.A0F, c136016Zg.A01);
                    C136016Zg.A01(c136016Zg);
                }
                C136036Zi c136036Zi = c135996Ze.A0B;
                c136036Zi.A00 += i;
                if (((C134476Sv) c136036Zi.A0E).A07.A1t() == r2.A0Q.size() - 1) {
                    c136036Zi.A00 = 0;
                }
                C136036Zi.A02(c136036Zi);
                C136046Zj c136046Zj = c135996Ze.A0F;
                c136046Zj.A00 += i;
                if (((C134476Sv) c136046Zj.A08).A07.A1t() == r2.A0Q.size() - 1) {
                    c136046Zj.A00 = 0;
                }
                C136046Zj.A01(c136046Zj);
                UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
                if (unopenedContentPillController != null && unopenedContentPillController.isVisible) {
                    unopenedContentPillController.onScroll(i);
                }
            }
            C6SR.A0i(c6sr);
            C6TQ c6tq = c6sr.A0q;
            ImmutableList immutableList = c6sr.A0y.A0Q;
            C24750yX.A0G(immutableList, 2);
            C6VJ c6vj = c6tq.A0J;
            c6vj.A00.CRq(immutableList, C6VJ.A00(c6vj), iA1r, iA0V);
            C6TQ c6tq2 = c6sr.A0q;
            InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) c6sr.A3E.get();
            C24750yX.A0G(interfaceC187048r6, 1);
            C6V9 c6v9 = c6tq2.A02;
            if (C6V9.A06(c6v9)) {
                c6v9.A04 = interfaceC187048r6;
                if (i < 0) {
                    C6V9.A01(c6v9);
                }
                Context context = c6v9.A0J.getContext();
                if ((AbstractC31971Xk.A00(context) || c6v9.A0A > 0.0f) && (viewGroupAzX = (interfaceC164967n3 = c6v9.A0M).AzX()) != null) {
                    int height = viewGroupAzX.getHeight();
                    c6v9.A01 = c6v9.A01 + i;
                    c6v9.A00 = height <= 0 ? 0.0d : Math.abs(r0) / height;
                    if (interfaceC164967n3.Avf() == interfaceC164967n3.AXi() - 1) {
                        c6v9.A01 = 0;
                        c6v9.A00 = 0.0d;
                    }
                    if (c6v9.A01 >= 0) {
                        boolean zA00 = AbstractC31971Xk.A00(context);
                        double d = c6v9.A00;
                        if ((!zA00 || d > 0.0d) && d >= c6v9.A0A) {
                            C6V9.A02(c6v9);
                        } else {
                            C6V9.A01(c6v9);
                        }
                    }
                }
            }
            if (!c6sr.A1W) {
                C6SR.A0n(c6sr, iA1r, iA0V, size);
                C6SR.A0d(c6sr);
            }
            if (c6sr.A1i && Math.abs(i) > 12) {
                C6SR.A0g(c6sr);
            } else if (c6sr.A1O != null) {
                c6sr.A0l.A01();
                int iA07 = C6SR.A02(c6sr).A07(c6sr.A1O);
                if (c6sr.A0y.A09(iA07)) {
                    C6SR.A0O(c6sr.A11, c6sr, iA07);
                    c6sr.A1O = null;
                }
            }
            C6XM c6xm = c6sr.A18;
            if (c6xm != null) {
                C6XM.A04(c6xm, c6sr.A0y, iA1r, iA0V);
            }
            C135506Ww c135506Ww = c6sr.A1E;
            if (c135506Ww == null || Math.abs(i) <= 0) {
                return;
            }
            c135506Ww.A00.A0Y.CZs();
        }
    }

    private void A06(ImmutableList immutableList, boolean z) {
        if (this.A0B == null || this.A0E == null) {
            return;
        }
        C6TK c6tk = this.A0p;
        InterfaceC187048r6 interfaceC187048r6 = c6tk.A01;
        C134436Sr c134436Sr = this.A0q;
        if (interfaceC187048r6 != null) {
            int iAcU = interfaceC187048r6.AcU(EnumC84603wV.A02, C0RG.A00);
            C139036fE c139036fE = (C139036fE) c134436Sr.A02.get();
            ImmutableList immutableListAqQ = interfaceC187048r6.AqQ();
            int iA05 = c134436Sr.A00;
            C24750yX.A0G(immutableListAqQ, 1);
            if (iA05 <= 0) {
                iA05 = ((HTD) C273418w.A0D(c139036fE.A01)).A05();
            }
            c134436Sr.A01.setShader(immutableListAqQ.size() >= 2 ? new LinearGradient(0.0f, 0.0f, 0.0f, iA05, C1TD.A04(immutableListAqQ), (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, 0.0f, iA05, iAcU, iAcU, Shader.TileMode.CLAMP));
            C135936Yy c135936Yy = this.A0G;
            if (c135936Yy != null) {
                Capabilities capabilities = this.A0P;
                C24750yX.A0G(capabilities, 0);
                c135936Yy.A01 = capabilities;
            }
            Context context = this.A0Z;
            ThreadKey threadKey = this.A0E;
            FbUserSession fbUserSession = this.A0c;
            ThreadSummary threadSummary = this.A0F;
            User user = this.A0O;
            C0X0 c0x0 = this.A06;
            C0X0 c0x02 = this.A05;
            HPX hpx = this.A11;
            C6T5 c6t5 = this.A0l;
            InterfaceC21998Adv interfaceC21998Adv = this.A12;
            InterfaceC165037nE interfaceC165037nE = this.A10;
            InterfaceC22325Ajm interfaceC22325Ajm = c6tk.A02;
            if (interfaceC22325Ajm != null) {
                C181628gl c181628glA03 = C181628gl.A03(context, this.A0w, c0x0, c0x02, fbUserSession, threadKey, threadSummary, this.A0y, interfaceC165037nE, c6t5, interfaceC22325Ajm, hpx, interfaceC21998Adv, c6tk.A03, user, this.A0P);
                C181658go c181658go = new C181658go();
                c181658go.A00 = fbUserSession;
                c181658go.A0C = immutableList;
                int i = this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                int iHashCode = interfaceC187048r6.hashCode();
                boolean zBc3 = ComponentsSystrace.A00.Bc3();
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) it.next();
                    builder.add((Object) new C181668gp(interfaceC22329Ajq, zBc3 ? ((C6TM) this.A0f.get()).A00(interfaceC22329Ajq).name() : null, iHashCode, i));
                }
                c181658go.A0B = builder.build();
                c181658go.A04 = this.A0o;
                c181658go.A08 = c181628glA03;
                c181658go.A05 = c6tk;
                c181658go.A01 = interfaceC187048r6;
                c181658go.A0A = this.A0P;
                c181658go.A03 = c6tk.A02;
                c181658go.A09 = c6tk.A03;
                c181658go.A06 = this.A13;
                c181658go.A07 = this.A14;
                c181658go.A0D = !z;
                c181658go.A02 = this.A0H;
                C44481xR c44481xR = this.A0B;
                if (z) {
                    c44481xR.A0S(c181658go);
                    return;
                } else {
                    c44481xR.A0R(c181658go);
                    return;
                }
            }
            C06D.A02(interfaceC22325Ajm);
        } else {
            C06D.A02(interfaceC187048r6);
        }
        throw C0RU.createAndThrow();
    }

    public ImmutableList A07() {
        int iA1r = this.A07.A1r();
        int iA1t = this.A07.A1t();
        return A02(this.A0Q, Math.min(iA1r, iA1t), Math.max(iA1r, iA1t));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(ThreadKey threadKey, Capabilities capabilities, ImmutableList immutableList, Runnable runnable, boolean z, boolean z2) {
        boolean z3;
        this.A0R = immutableList;
        this.A0P = capabilities;
        if (this.A0W) {
            z3 = threadKey != this.A0E;
        }
        ComponentsSystrace.A01(AbstractC10760Rg.A0k("MessageListSectionsHelper.updateAdapter(", z3 ? "sync" : "async", ")"));
        if (z3) {
            if (z2 && threadKey == null && !immutableList.isEmpty()) {
                C18960nH.A0F("MessageListSectionsHelper", "thread key null in updateAdapter for first render for thread key");
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A0x.get()).ACl("initial_update_adapter", 817899672);
                interfaceC09250JqACl.A8d("mIsInitialRenderComplete", this.A0W);
                interfaceC09250JqACl.report();
            }
            this.A0E = threadKey;
            this.A0V = false;
            this.A0v.clear();
            hashCode();
            this.A0N.A1D(null);
            A06(immutableList, false);
            if (z) {
                this.A0N.A0w(immutableList.size() - 1);
            }
            if (runnable != null) {
                runnable.run();
            }
        } else {
            ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A0N;
            if (((RecyclerView) threadViewMessagesRecyclerView).A0J == null) {
                threadViewMessagesRecyclerView.A1D(this.A08);
            }
            Object c10230Ou = runnable != null ? new C10230Ou(immutableList, runnable) : immutableList;
            ArrayDeque arrayDeque = this.A0v;
            arrayDeque.add(c10230Ou);
            hashCode();
            c10230Ou.hashCode();
            immutableList.size();
            arrayDeque.size();
            A03(this);
        }
        ComponentsSystrace.A00();
    }

    public boolean A09(int i) {
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView;
        View viewA17 = this.A07.A17(i);
        if (viewA17 == null) {
            return false;
        }
        int height = this.A0N.getHeight() / 2;
        int top = viewA17.getTop() - this.A0N.getTop();
        return top == height || (top > height && BYj()) || !(top >= height || (threadViewMessagesRecyclerView = this.A0N) == null || threadViewMessagesRecyclerView.canScrollVertically(-1));
    }

    @Override // p000X.InterfaceC165367nq
    public boolean BYj() {
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A0N;
        return (threadViewMessagesRecyclerView == null || threadViewMessagesRecyclerView.canScrollVertically(1)) ? false : true;
    }
}
