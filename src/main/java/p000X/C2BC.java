package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2BC */
/* loaded from: classes2.dex */
public final class C2BC implements C44S {
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final Set A0G;
    public final Function0 A0H;
    public final C0M4 A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final Set A0Q;
    public final Set A0R;
    public final C0K4 A0S = AnonymousClass016.A01(C2BD.A00);
    public final C0K4 A0T;

    public C2BC() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273518x.A00(131091);
        this.A0A = C273518x.A00(131089);
        this.A02 = C273518x.A00(131090);
        this.A0C = C273318u.A00(32829);
        this.A07 = C273518x.A00(32784);
        this.A0K = C273518x.A00(32824);
        this.A0L = C273518x.A00(32823);
        this.A0M = C273518x.A00(32825);
        this.A09 = C273518x.A00(32818);
        this.A0N = C273518x.A00(65878);
        this.A0D = C273518x.A00(32828);
        this.A0O = C273518x.A00(32797);
        this.A0E = C273518x.A00(32819);
        this.A08 = C273518x.A00(32969);
        this.A0P = C273518x.A00(32826);
        Set setA02 = C272118f.A02(40);
        C24750yX.A0C(setA02);
        this.A0R = setA02;
        Set setA022 = C272118f.A02(41);
        C24750yX.A0C(setA022);
        this.A0Q = setA022;
        Set setA023 = C272118f.A02(110);
        C24750yX.A0C(setA023);
        this.A0G = setA023;
        this.A0H = C2BE.A00;
        this.A0B = C273518x.A00(32782);
        this.A03 = C273518x.A00(32963);
        this.A04 = C273518x.A00(131140);
        this.A05 = C273518x.A00(32827);
        this.A06 = C273518x.A00(32820);
        this.A0J = C273518x.A00(32804);
        this.A0F = C273518x.A00(66011);
        this.A0T = AnonymousClass016.A01(new C2r6(this, 8));
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0I = C273318u.A01(contextA002, 32808);
    }

    @Override // p000X.C44S
    public InterfaceC88644Bd AbY() {
        return (C2DM) this.A05.A00.get();
    }

    @Override // p000X.C44S
    public C4Fo AbZ() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A01.get());
        int iAxI = (int) mobileConfigUnsafeContext.AxI(36592163586966085L);
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310688615236849L);
        C2D2.A04 = iAxI;
        C2D5.A05 = zAc4;
        if (iAxI != 3) {
            return mobileConfigUnsafeContext.Ac4(36310688612549854L) ? new C54403R4e() : new C2DC();
        }
        if (!mobileConfigUnsafeContext.Ac4(36310688615433458L)) {
            return new R4f(null, 0.0d, 0.0d, 0, 0, 31, false);
        }
        double dAkJ = mobileConfigUnsafeContext.AkJ(37155113545433173L);
        double dAkJ2 = mobileConfigUnsafeContext.AkJ(37155113545498710L);
        DisplayMetrics displayMetricsA08 = C18O.A08(this.A00);
        return new R4f(dAkJ, dAkJ2, displayMetricsA08.widthPixels, displayMetricsA08.heightPixels);
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Aba() {
        Object obj;
        if (((C02S) this.A04.A00.get()).A02 == C02P.A0Q) {
            obj = (C2DK) this.A0B.A00.get();
        } else {
            obj = this.A0I.get();
            C24750yX.A0C(obj);
        }
        return (InterfaceC90384Js) obj;
    }

    @Override // p000X.C44S
    public C4C6 Abb() {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A01.get())).Ac4(36313939898933205L) ? (C114535Zw) C273418w.A0D(this.A03) : new C2DL();
    }

    @Override // p000X.C44S
    public C4KP Ad5() {
        return (C4KP) this.A0S.getValue();
    }

    @Override // p000X.C44S
    public C2FC AdT() {
        return C2FC.A00;
    }

    @Override // p000X.C44S
    public C48622Ce Aez() {
        return (C48622Ce) this.A0J.A00.get();
    }

    @Override // p000X.C44S
    public Set AiI() {
        C2F5 c2f5 = (C2F5) C272118f.A01(65572);
        return new SingletonImmutableSet(new C2F7(this.A00, (C4GP) this.A0D.A00.get(), c2f5));
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Ak9() {
        return new C63492u8(this, 7);
    }

    @Override // p000X.C44S
    public EnumC48592Cb AkX() {
        return EnumC48592Cb.A03;
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Aln() {
        return new InterfaceC90384Js() { // from class: X.2E2
            public final /* synthetic */ boolean A00;

            public C2E2(boolean z) {
                z = z;
            }

            @Override // p000X.InterfaceC90384Js
            public /* bridge */ /* synthetic */ Object get() {
                return Boolean.valueOf(z);
            }
        };
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Am2() {
        return (InterfaceC90384Js) this.A06.A00.get();
    }

    @Override // p000X.C44S
    public C4C6 Am3() {
        return new C2EP();
    }

    @Override // p000X.C44S
    public C4HZ AnH() {
        return (C4HZ) this.A0K.A00.get();
    }

    @Override // p000X.C44S
    public C48672Cl AnL() {
        return (C48672Cl) this.A0T.getValue();
    }

    @Override // p000X.C44S
    public InterfaceC89734Gm AsL() {
        return (InterfaceC89734Gm) this.A0L.A00.get();
    }

    @Override // p000X.C44S
    public InterfaceC75693dT AsN() {
        return (InterfaceC75693dT) this.A0M.A00.get();
    }

    @Override // p000X.C44S
    public void Ayp() {
        AnL();
    }

    @Override // p000X.C44S
    public AnonymousClass456 Ayq() {
        return (AnonymousClass456) this.A0N.A00.get();
    }

    @Override // p000X.C44S
    public /* bridge */ /* synthetic */ C4GP B1i() {
        return (C4GP) this.A0D.A00.get();
    }

    @Override // p000X.C44S
    public C4E1 B6Z() {
        return (C4E1) this.A0O.A00.get();
    }

    @Override // p000X.C44S
    public InterfaceC878947p B7r() {
        return (InterfaceC878947p) this.A0P.A00.get();
    }

    @Override // p000X.C44S
    public Set BAM() {
        this.A0C.A00.get();
        Set setA0A = AbstractC272018e.A0A(130);
        C24750yX.A0C(setA0A);
        return C28961Hb.A00(this.A0Q, setA0A);
    }

    @Override // p000X.C44S
    public Set BAN() {
        this.A0C.A00.get();
        Set setA0A = AbstractC272018e.A0A(42);
        C24750yX.A0C(setA0A);
        return C28961Hb.A00(this.A0R, setA0A);
    }

    @Override // p000X.C44S
    public boolean BWU() {
        return true;
    }

    @Override // p000X.C44S
    public InterfaceC90384Js BaD() {
        return new InterfaceC90384Js() { // from class: X.2FB
            public final /* synthetic */ C0M4 A01;

            public C2FB(C0M4 c0m4) {
                c0m4 = c0m4;
            }

            @Override // p000X.InterfaceC90384Js
            public /* bridge */ /* synthetic */ Object get() {
                return Boolean.valueOf(((Boolean) (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.A01.get())).Ac4(36310632784987129L) ? C273318u.A00(114732).A00 : c0m4).get()).booleanValue() ? false : true);
            }
        };
    }

    @Override // p000X.C44S
    public boolean Bad() {
        return true;
    }

    @Override // p000X.C44S
    public Context getContext() {
        return this.A00;
    }
}
