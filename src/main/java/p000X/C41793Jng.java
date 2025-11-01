package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Jng */
/* loaded from: classes8.dex */
public final class C41793Jng {
    public int A00;
    public Activity A01;
    public Context A02;
    public FbUserSession A03;
    public InterfaceC55901Rs3 A04;
    public InterfaceC55626Rlo A05;
    public InterfaceC56148Rwn A06;
    public R7L A07;
    public L6I A08;
    public C0M4 A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public EnumC39923Ix6 A0L;
    public R3N A0M;
    public J5A A0N;
    public J5B A0O;
    public J6X A0P;
    public J4N A0Q;
    public JVZ A0R;
    public C40803JTe A0S;
    public C39193IiO A0T;
    public JNE A0U;
    public C40760JRf A0V;
    public JY3 A0W;
    public C40761JRg A0X;
    public C6HV A0Y;
    public JNL A0Z;
    public GLO A0a;
    public C174978Eu A0b;
    public InterfaceC56152Rwr A0c;
    public FbSharedPreferences A0d;
    public InterfaceC165107nL A0e;
    public ImmutableMap A0f;
    public Runnable A0g;
    public Runnable A0h;
    public Runnable A0i;
    public String A0j;
    public String A0k;
    public String A0l;
    public AtomicBoolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public String[] A0q;

    public static final C22891AtO A00(C41793Jng c41793Jng) {
        Float f;
        C39193IiO c39193IiO = c41793Jng.A0T;
        if (c39193IiO != null && (f = c39193IiO.A08.A03) != null) {
            Context context = c41793Jng.A02;
            if (((C40265J7g) AbstractC93744aC.A0c(context, 1, 114881)).A03 != null || ((C40265J7g) C28231Dh.A01(context, 114881)).A04 != null) {
                Context context2 = c41793Jng.A02;
                EnumC39923Ix6 enumC39923Ix6 = ((C40265J7g) AbstractC93744aC.A0c(context2, 1, 114881)).A03;
                if (enumC39923Ix6 == null) {
                    enumC39923Ix6 = ((C40265J7g) C28231Dh.A01(context2, 114881)).A04;
                }
                C24750yX.A0K(enumC39923Ix6, "null cannot be cast to non-null type com.facebook.messaging.common.orientation.Orientation");
                if (enumC39923Ix6 == EnumC39923Ix6.A02 || enumC39923Ix6 == EnumC39923Ix6.A03) {
                    return new C22891AtO(1, 0, f.floatValue());
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C41793Jng c41793Jng) {
        JY3 jy3 = c41793Jng.A0W;
        if (jy3 != null) {
            boolean z = jy3.A01;
            PeY peY = jy3.A00;
            if (z) {
                peY = peY == PeY.A04 ? PeY.A05 : PeY.A03;
            }
            PeY peY2 = new C53568QOk(null, null, peY, null, null, null, null, Float.valueOf(AbstractC36438HSt.A03(jy3.A02 ? 1 : 0)), null, null, null, Collections.emptyMap(), 0.0f, false, false).A03;
            int i = 0;
            if (peY2 != null) {
                int iOrdinal = peY2.ordinal();
                if (iOrdinal == 2) {
                    i = 1;
                } else if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        i = 2;
                    } else if (iOrdinal == 3) {
                        i = 3;
                    } else if (iOrdinal == 4) {
                    }
                }
            }
            R7L r7l = c41793Jng.A07;
            if (R7L.A00(r7l).BXg(i)) {
                R7L.A00(r7l).Cz7(i);
            }
        }
    }

    public void A02() {
        if (this.A0n) {
            return;
        }
        if (!AbstractC21079A2c.A02(this.A0Y, this.A0e, ((J2B) C273418w.A0D(this.A0E)).A00)) {
            C39193IiO c39193IiO = this.A0T;
            c39193IiO.A03 = this.A0p;
            c39193IiO.A0V(3);
            return;
        }
        this.A0n = true;
        if (C24750yX.areEqual(this.A0k, "qr_code")) {
            GLO glo = this.A0a;
            String str = this.A0j;
            String str2 = this.A0l;
            AbstractC93754aD.A1N(str, str2, 1);
            C62112rg c62112rgA0A = C18O.A0A(GLO.A00(glo), C18M.A00(2031));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("qr_unique_id", str2);
                AbstractC93734aB.A1M(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
        }
        C39193IiO c39193IiO2 = this.A0T;
        if (c39193IiO2 != null) {
            View viewA04 = this.A07.A04();
            C24750yX.A0C(viewA04);
            if (viewA04.getParent() == null) {
                c39193IiO2.A01 = viewA04;
                ((ViewGroup) c39193IiO2.A08.A01).addView(viewA04);
            }
        }
        if (c39193IiO2 != null) {
            c39193IiO2.A0V(0);
        }
        R7L r7l = this.A07;
        r7l.A0A(this.A04);
        ((C51678OxX) R7L.A00(r7l)).A0D = new JNB(this);
        ((C51678OxX) R7L.A00(r7l)).A0C = new JNA(this);
        r7l.resume();
        C174808Dy c174808Dy = (C174808Dy) ((InterfaceC56131RwW) r7l.A00.AfJ(InterfaceC56131RwW.A00));
        InterfaceC56149Rwo interfaceC56149Rwo = c174808Dy.A03;
        if (interfaceC56149Rwo != null && !A0G.A00(((P38) c174808Dy).A00.getContext())) {
            C21123A9f c21123A9f = new C21123A9f(c174808Dy);
            c174808Dy.A00 = c21123A9f;
            ((C51665OxI) interfaceC56149Rwo).A09 = c21123A9f;
        }
        this.A0m.set(false);
        R7L.A00(r7l).D3Q(this.A05);
    }

    public void A03() {
        C39193IiO c39193IiO = this.A0T;
        if (c39193IiO == null || !(c39193IiO.A0F.A06() || c39193IiO.A0E.A06())) {
            C273418w.A0E(this.A0K).execute(this.A0h);
        }
    }

    public void A04(boolean z) {
        JND jnd;
        C39193IiO c39193IiO;
        if (z && (c39193IiO = this.A0T) != null && c39193IiO.A00 != 4) {
            C273418w.A0E(this.A0K).execute(this.A0i);
        }
        if (this.A0n) {
            this.A0n = false;
            R7L r7l = this.A07;
            r7l.pause();
            r7l.A0B(this.A04);
            C39193IiO c39193IiO2 = this.A0T;
            if (c39193IiO2 != null) {
                c39193IiO2.A0G.A03();
            }
            JNE jne = this.A0U;
            if (jne == null || (jnd = jne.A00.A01) == null) {
                return;
            }
            IYw iYw = jnd.A00;
            ((AbstractC37789HxV) iYw).A05 = false;
            C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
            if (c41976Jt4 != null) {
                C42349K4c c42349K4c = c41976Jt4.A00;
                c42349K4c.A0T();
                String str = c42349K4c.A1b;
                if (str != null) {
                    C40912JXp c40912JXp = (C40912JXp) c42349K4c.A0N.get();
                    FbUserSession fbUserSession = c42349K4c.A06;
                    C24750yX.A0G(fbUserSession, 0);
                    if (c40912JXp.A01.A00(fbUserSession)) {
                        return;
                    }
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40912JXp.A00), C18M.A00(1828));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC36437HSs.A1O(c62112rgA0A, str);
                    }
                }
            }
        }
    }

    public boolean A05() {
        return ((AbstractC51679OxY) R7L.A00(this.A07)).A00 == 1;
    }
}
