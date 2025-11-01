package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7s0, reason: invalid class name */
/* loaded from: classes5.dex */
public class C7s0 implements InterfaceC22349AkA, InterfaceC22255Aib {
    public final InterfaceC165467o1 A00;
    public final InterfaceC165467o1 A01;
    public final InterfaceC165467o1 A02;
    public final List A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;
    public final List A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final /* synthetic */ InterfaceC22349AkA A0G;

    public C7s0(InterfaceC22349AkA interfaceC22349AkA, List list, Function1 function1) {
        this.A0G = interfaceC22349AkA;
        Integer num = C0RG.A0C;
        this.A09 = AnonymousClass016.A00(num, new C186698qT(40, list, this));
        this.A0D = AnonymousClass016.A00(num, new C186528qB(this, 14));
        this.A0A = AnonymousClass016.A00(num, new C186528qB(this, 10));
        this.A0C = AnonymousClass016.A00(num, C7s1.A00);
        this.A0E = AnonymousClass016.A00(num, new C186528qB(this, 15));
        EnumC149266xR enumC149266xR = EnumC149266xR.A0K;
        C186528qB c186528qB = new C186528qB(this, 11);
        C149366xb c149366xb = C149366xb.A00;
        C24750yX.A0G(c149366xb, 1);
        this.A00 = new C149336xY(enumC149266xR, c149366xb, AnonymousClass016.A01(c186528qB));
        this.A02 = new C149336xY(EnumC149266xR.A14, new C7s2(), AnonymousClass016.A01(new C186528qB(this, 16)));
        this.A0F = AnonymousClass016.A00(num, C7s3.A00);
        this.A08 = (List) function1.invoke(AbstractC16250gj.A1H((InterfaceC165467o1) this.A09.getValue(), Az4(), BJo(), C1508970i.A02));
        this.A0B = AnonymousClass016.A00(num, new C186528qB(this, 12));
        this.A01 = new C149336xY(EnumC149266xR.A0W, c149366xb, AnonymousClass016.A01(new C186528qB(this, 13)));
        List listSingletonList = Collections.singletonList(AcV());
        C24750yX.A0C(listSingletonList);
        this.A03 = AbstractC12100Xa.A0e(this.A08, listSingletonList);
        List listSingletonList2 = Collections.singletonList(AzA());
        C24750yX.A0C(listSingletonList2);
        this.A06 = AbstractC12100Xa.A0e(this.A08, listSingletonList2);
        this.A04 = AbstractC12100Xa.A0e(this.A08, AbstractC061004r.A0C(new InterfaceC165467o1[]{this.A0G.Ayb(), AcV(), AzA()}));
        this.A05 = AbstractC12100Xa.A0e(this.A08, AbstractC061004r.A0C(new InterfaceC165467o1[]{this.A0G.Ayb(), AcV(), AkR()}));
        this.A07 = AbstractC12100Xa.A0e(this.A08, AbstractC061004r.A0C(new InterfaceC165467o1[]{this.A0G.Ayb(), AcV()}));
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 AXA() {
        return this.A0G.AXA();
    }

    @Override // p000X.InterfaceC22349AkA
    public Context AZ5() {
        return this.A0G.AZ5();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 AcV() {
        return (InterfaceC165467o1) this.A0A.getValue();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC21904AcO Ad1() {
        return this.A0G.Ad1();
    }

    @Override // p000X.InterfaceC22349AkA
    public C4H5 Adn() {
        return this.A0G.Adn();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22348Ak9 Af7() {
        return this.A0G.Af7();
    }

    @Override // p000X.InterfaceC22070Af6
    public C148046vF Afb() {
        return this.A0G.Afb();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 Agl() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22349AkA
    public MailboxThreadSourceKey AiY() {
        return this.A0G.AiY();
    }

    @Override // p000X.InterfaceC22255Aib
    public List Aj6() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22255Aib
    public List Aj7() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22255Aib
    public List Aj8() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22255Aib
    public List AjF() {
        return this.A06;
    }

    @Override // p000X.InterfaceC22255Aib
    public List AjL() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 AkR() {
        return (InterfaceC165467o1) this.A0B.getValue();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC875945w Amx() {
        return this.A0G.Amx();
    }

    @Override // p000X.InterfaceC22349AkA
    public C62082rd Ao0() {
        return this.A0G.Ao0();
    }

    @Override // p000X.InterfaceC22349AkA
    public FbUserSession Ao4() {
        return this.A0G.Ao4();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22278Aiy AqS() {
        return this.A0G.AqS();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC90084Ig Ar1() {
        return this.A0G.Ar1();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC147926v3 AyX() {
        return this.A0G.AyX();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 Ayb() {
        return this.A0G.Ayb();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 Az4() {
        return (InterfaceC165467o1) (this instanceof C167287s5 ? AZN.A00.invoke() : this.A0C.getValue());
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 Az5() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22279Aiz Az8() {
        return this.A0G.Az8();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 AzA() {
        return this instanceof C167287s5 ? C21447ANb.A01 : (InterfaceC165467o1) this.A0D.getValue();
    }

    @Override // p000X.InterfaceC22349AkA
    public C0K4 AzG() {
        return this.A0G.AzG();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22138AgO AzJ() {
        return this.A0G.AzJ();
    }

    @Override // p000X.InterfaceC22349AkA
    public C61Y Azf() {
        return this.A0G.Azf();
    }

    @Override // p000X.InterfaceC22255Aib
    public List B24() {
        return this.A08;
    }

    @Override // p000X.InterfaceC22349AkA
    public C143536nK B96() {
        return this.A0G.B96();
    }

    @Override // p000X.InterfaceC22349AkA
    public boolean BDt() {
        return this.A0G.BDt();
    }

    @Override // p000X.InterfaceC22349AkA
    public C47E BEi() {
        return this.A0G.BEi();
    }

    @Override // p000X.InterfaceC22349AkA
    public HeterogeneousMap BIu() {
        return this.A0G.BIu();
    }

    @Override // p000X.InterfaceC22349AkA
    public ThreadKey BIw() {
        return this.A0G.BIw();
    }

    @Override // p000X.InterfaceC22349AkA
    public AbstractC90674Kz BJK() {
        return this.A0G.BJK();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 BJo() {
        return this instanceof C167287s5 ? C21447ANb.A01 : (InterfaceC165467o1) this.A0E.getValue();
    }

    @Override // p000X.InterfaceC22349AkA
    public C6BA BMt() {
        return this.A0G.BMt();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 BN3() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 BO1() {
        return (InterfaceC165467o1) this.A0F.getValue();
    }
}
