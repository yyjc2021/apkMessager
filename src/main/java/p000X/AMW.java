package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class AMW implements InterfaceC22349AkA, InterfaceC22255Aib {
    public static final AMX A06 = new AMX();
    public List A00;
    public List A01;
    public C0K4 A02;
    public boolean A03;
    public /* synthetic */ C7s0 A04;
    public /* synthetic */ InterfaceC22349AkA A05;

    public final float A00() {
        float f = AbstractC165617oR.A0A(this.A05.AZ5()).smallestScreenWidthDp;
        if (f < 320.0f) {
            return -1.0f;
        }
        float f2 = f * 0.32f;
        if (200.0f > f2) {
            return f2;
        }
        return 200.0f;
    }

    public final boolean A01() {
        return ((C34781ei) C272118f.A01(67762)).A0o() && A00() > 0.0f;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 AXA() {
        return this.A05.AXA();
    }

    @Override // p000X.InterfaceC22349AkA
    public Context AZ5() {
        return this.A05.AZ5();
    }

    @Override // p000X.InterfaceC22255Aib
    @NeverInline
    public InterfaceC165467o1 AcV() {
        return this.A04.AcV();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC21904AcO Ad1() {
        return this.A05.Ad1();
    }

    @Override // p000X.InterfaceC22349AkA
    public C4H5 Adn() {
        return this.A05.Adn();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22348Ak9 Af7() {
        return this.A05.Af7();
    }

    @Override // p000X.InterfaceC22070Af6
    public C148046vF Afb() {
        return this.A05.Afb();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 Agl() {
        return this.A04.A00;
    }

    @Override // p000X.InterfaceC22349AkA
    public MailboxThreadSourceKey AiY() {
        return this.A05.AiY();
    }

    @Override // p000X.InterfaceC22255Aib
    public List Aj6() {
        return this.A04.A03;
    }

    @Override // p000X.InterfaceC22255Aib
    public List Aj7() {
        return this.A04.A04;
    }

    @Override // p000X.InterfaceC22255Aib
    public List Aj8() {
        return this.A04.A05;
    }

    @Override // p000X.InterfaceC22255Aib
    public List AjF() {
        return this.A04.A06;
    }

    @Override // p000X.InterfaceC22255Aib
    public List AjL() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 AkR() {
        return this.A04.AkR();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC875945w Amx() {
        return this.A05.Amx();
    }

    @Override // p000X.InterfaceC22349AkA
    public C62082rd Ao0() {
        return this.A05.Ao0();
    }

    @Override // p000X.InterfaceC22349AkA
    public FbUserSession Ao4() {
        return this.A05.Ao4();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22278Aiy AqS() {
        return this.A05.AqS();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC90084Ig Ar1() {
        return this.A05.Ar1();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC147926v3 AyX() {
        return this.A05.AyX();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 Ayb() {
        return this.A05.Ayb();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 Az4() {
        return this.A04.Az4();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 Az5() {
        return this.A04.A01;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22279Aiz Az8() {
        return this.A05.Az8();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 AzA() {
        return this.A04.AzA();
    }

    @Override // p000X.InterfaceC22349AkA
    public C0K4 AzG() {
        return this.A05.AzG();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22138AgO AzJ() {
        return this.A05.AzJ();
    }

    @Override // p000X.InterfaceC22349AkA
    public C61Y Azf() {
        return this.A05.Azf();
    }

    @Override // p000X.InterfaceC22255Aib
    public List B24() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22349AkA
    public C143536nK B96() {
        return this.A05.B96();
    }

    @Override // p000X.InterfaceC22349AkA
    public boolean BDt() {
        return this.A05.BDt();
    }

    @Override // p000X.InterfaceC22349AkA
    public C47E BEi() {
        return this.A05.BEi();
    }

    @Override // p000X.InterfaceC22349AkA
    public HeterogeneousMap BIu() {
        return this.A05.BIu();
    }

    @Override // p000X.InterfaceC22349AkA
    public ThreadKey BIw() {
        return this.A05.BIw();
    }

    @Override // p000X.InterfaceC22349AkA
    public AbstractC90674Kz BJK() {
        return this.A05.BJK();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 BJo() {
        return this.A04.BJo();
    }

    @Override // p000X.InterfaceC22349AkA
    public C6BA BMt() {
        return this.A05.BMt();
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 BN3() {
        return this.A04.A02;
    }

    @Override // p000X.InterfaceC22255Aib
    public InterfaceC165467o1 BO1() {
        return this.A04.BO1();
    }
}
