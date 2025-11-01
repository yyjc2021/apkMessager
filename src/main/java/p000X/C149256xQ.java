package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C149256xQ implements InterfaceC22349AkA, InterfaceC164847mr {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C144716pH A06;
    public final InterfaceC22548AnS A07;
    public final InterfaceC36410HRk A08;
    public final InterfaceC44593KzD A09;
    public final C2YN A0A;
    public final EA0 A0B;
    public final InterfaceC22192AhL A0C;
    public final InterfaceC44803L6i A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;
    public final C0K4 A0J;
    public final C0K4 A0K;
    public final C0K4 A0L;
    public final C0K4 A0M;
    public final Function1 A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final InterfaceC165467o1 A0R;
    public final InterfaceC165467o1 A0S;
    public final C0K4 A0T;
    public final C0K4 A0U;
    public final /* synthetic */ InterfaceC164847mr A0V;
    public final /* synthetic */ InterfaceC22349AkA A0W;

    public C149256xQ(C144716pH c144716pH, InterfaceC164847mr interfaceC164847mr, InterfaceC164637mW interfaceC164637mW, InterfaceC22349AkA interfaceC22349AkA, EA0 ea0, InterfaceC44803L6i interfaceC44803L6i) {
        InterfaceC44593KzD c59271TlF;
        this.A06 = c144716pH;
        this.A0B = ea0;
        this.A0D = interfaceC44803L6i;
        this.A0W = interfaceC22349AkA;
        this.A0V = interfaceC164847mr;
        this.A0U = AnonymousClass016.A01(new C186688qS(28, interfaceC164637mW, this));
        Integer num = C0RG.A01;
        this.A0E = AnonymousClass016.A00(num, new C186688qS(29, interfaceC22349AkA, this));
        this.A0L = AnonymousClass016.A00(num, new C186688qS(34, interfaceC22349AkA, this));
        Integer num2 = C0RG.A0C;
        this.A0J = AnonymousClass016.A00(num2, new C186688qS(32, interfaceC22349AkA, this));
        this.A01 = C273318u.A00(68202);
        this.A0H = AnonymousClass016.A00(num2, new C186688qS(31, interfaceC22349AkA, this));
        C273318u.A00(69014).A00.get();
        this.A08 = new C112155Ng(this.A0W.BIw());
        this.A0F = AnonymousClass016.A00(num2, new C186648qN(this, 35));
        this.A0S = new C149336xY(EnumC149266xR.A0S, new C149316xW(), AnonymousClass016.A01(new C186648qN(this, 36)));
        BJt();
        if (C30341Nf.A0D(this.A0W.BIw())) {
            AbstractC272018e.A05(69002);
            InterfaceC22349AkA interfaceC22349AkA2 = this.A0W;
            c59271TlF = new C147086td(interfaceC22349AkA2.Ao4(), interfaceC22349AkA2.AZ5());
        } else {
            c59271TlF = new C59271TlF(this.A0W.Ao4());
        }
        this.A09 = c59271TlF;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) this.A0W.BIu().A00(ThreadViewAiBotParamsMetadata.A10);
        this.A0O = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0T : false;
        C145176q9 c145176q9 = (C145176q9) AbstractC272018e.A05(82908);
        InterfaceC22349AkA interfaceC22349AkA3 = this.A0W;
        this.A0Q = c145176q9.A01(interfaceC22349AkA3.AZ5(), interfaceC22349AkA3.BIu());
        this.A0T = AnonymousClass016.A00(num, new C186648qN(this, 34));
        this.A0R = new C149336xY(EnumC149266xR.A02, C149366xb.A00, AnonymousClass016.A01(new C186648qN(this, 33)));
        C33331bj c33331bj = C5NW.A01;
        MigColorScheme migColorSchemeAf6 = this.A0V.Af6();
        C24750yX.A0G(migColorSchemeAf6, 0);
        this.A07 = new C5NW(migColorSchemeAf6);
        this.A0N = new C186618qK(this, 11);
        this.A0M = AnonymousClass016.A01(new C186648qN(this, 38));
        this.A05 = C273318u.A00(67730);
        this.A0G = AnonymousClass016.A00(num2, new C186688qS(30, interfaceC22349AkA, this));
        this.A0K = AnonymousClass016.A00(num2, new C186688qS(33, interfaceC22349AkA, this));
        this.A04 = AbstractC29061Hl.A02(this.A0W.Ao4(), 69188);
        this.A02 = C273318u.A00(69187);
        C273418w c273418wA00 = C273518x.A00(67762);
        this.A00 = c273418wA00;
        c273418wA00.A00.get();
        C24750yX.A0G(this.A0W.Ao4(), 0);
        this.A0P = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324380963460626L);
        this.A00.A00.get();
        InterfaceC22349AkA interfaceC22349AkA4 = this.A0W;
        C34781ei.A0g(interfaceC22349AkA4.Ao4(), interfaceC22349AkA4.BIw());
        this.A03 = AbstractC29061Hl.A02(this.A0W.Ao4(), 66197);
        C273318u.A00(66189).A00.get();
        InterfaceC22349AkA interfaceC22349AkA5 = this.A0W;
        ThreadKey threadKeyBIw = interfaceC22349AkA5.BIw();
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA5.Ao4();
        C24750yX.A0G(threadKeyBIw, 0);
        C24750yX.A0G(fbUserSessionAo4, 1);
        this.A0C = new C149496xo(fbUserSessionAo4, threadKeyBIw);
        this.A0I = AnonymousClass016.A00(num2, new C186648qN(this, 37));
        C3Jk c3Jk = new C3Jk(new C2YD(), C2YE.A00);
        c3Jk.A01(new C186618qK(this, 10));
        this.A0A = c3Jk.A00();
    }

    public C0K4 A00() {
        return this.A0T;
    }

    public C0K4 A01() {
        return this.A0U;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 AXA() {
        return this.A0R;
    }

    @Override // p000X.InterfaceC22349AkA
    public Context AZ5() {
        return this.A0W.AZ5();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC21904AcO Ad1() {
        return this.A0W.Ad1();
    }

    @Override // p000X.InterfaceC22349AkA
    public C4H5 Adn() {
        return this.A0W.Adn();
    }

    @Override // p000X.InterfaceC164847mr
    public MigColorScheme Af6() {
        return this.A0V.Af6();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22348Ak9 Af7() {
        return this.A0W.Af7();
    }

    @Override // p000X.InterfaceC22070Af6
    public C148046vF Afb() {
        return this.A0W.Afb();
    }

    @Override // p000X.InterfaceC22349AkA
    public MailboxThreadSourceKey AiY() {
        return this.A0W.AiY();
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 AmX() {
        return this.A0V.AmX();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC875945w Amx() {
        return this.A0W.Amx();
    }

    @Override // p000X.InterfaceC22349AkA
    public C62082rd Ao0() {
        return this.A0W.Ao0();
    }

    @Override // p000X.InterfaceC22349AkA
    public FbUserSession Ao4() {
        return this.A0W.Ao4();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22278Aiy AqS() {
        return this.A0W.AqS();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC90084Ig Ar1() {
        return this.A0W.Ar1();
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 Ax9() {
        return this.A0V.Ax9();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC147926v3 AyX() {
        return this.A0W.AyX();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 Ayb() {
        return this.A0S;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22279Aiz Az8() {
        return this.A0W.Az8();
    }

    @Override // p000X.InterfaceC22349AkA
    public C0K4 AzG() {
        return this.A0H;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22138AgO AzJ() {
        return this.A0W.AzJ();
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 AzV() {
        return this.A0V.AzV();
    }

    @Override // p000X.InterfaceC22349AkA
    public C61Y Azf() {
        return this.A0W.Azf();
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 B8k() {
        return this.A0V.B8k();
    }

    @Override // p000X.InterfaceC22349AkA
    public C143536nK B96() {
        return this.A0W.B96();
    }

    @Override // p000X.InterfaceC164847mr
    public C1514572w BDe() {
        return this.A0V.BDe();
    }

    @Override // p000X.InterfaceC22349AkA
    public boolean BDt() {
        return this.A0W.BDt();
    }

    @Override // p000X.InterfaceC22349AkA
    public C47E BEi() {
        return this.A0W.BEi();
    }

    @Override // p000X.InterfaceC22349AkA
    public HeterogeneousMap BIu() {
        return this.A0W.BIu();
    }

    @Override // p000X.InterfaceC22349AkA
    public ThreadKey BIw() {
        return this.A0W.BIw();
    }

    @Override // p000X.InterfaceC164847mr
    public ThreadViewColorScheme BJF() {
        return this.A0V.BJF();
    }

    @Override // p000X.InterfaceC22349AkA
    public AbstractC90674Kz BJK() {
        return this.A0W.BJK();
    }

    @Override // p000X.InterfaceC164847mr
    public C30341Nf BJt() {
        return this.A0V.BJt();
    }

    @Override // p000X.InterfaceC22349AkA
    public C6BA BMt() {
        return this.A0W.BMt();
    }
}
