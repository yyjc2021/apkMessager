package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.6vE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148036vE implements InterfaceC22349AkA {
    public final Context A00;
    public final FbUserSession A01;
    public final C62082rd A02;
    public final AbstractC90674Kz A03;
    public final ThreadKey A04;
    public final C6BA A05;
    public final C4H5 A06;
    public final C47E A07;
    public final InterfaceC875945w A08;
    public final HeterogeneousMap A09;
    public final InterfaceC21904AcO A0A;
    public final InterfaceC22138AgO A0B;
    public final C143536nK A0C;
    public final MailboxThreadSourceKey A0D;
    public final InterfaceC22348Ak9 A0E;
    public final InterfaceC90084Ig A0F;
    public final C148046vF A0G;
    public final C144736pJ A0H;
    public final InterfaceC147926v3 A0I;
    public final C61Y A0J;
    public final C0K4 A0K;
    public final C0K4 A0L;
    public final boolean A0M;

    public C148036vE(Context context, FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C6BA c6ba, C4H5 c4h5, C47E c47e, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap, InterfaceC21904AcO interfaceC21904AcO, InterfaceC22138AgO interfaceC22138AgO, C143536nK c143536nK, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC22348Ak9 interfaceC22348Ak9, InterfaceC90084Ig interfaceC90084Ig, C144736pJ c144736pJ, InterfaceC147926v3 interfaceC147926v3, C61Y c61y, C0K4 c0k4, boolean z) {
        C24750yX.A0G(c61y, 12);
        this.A04 = threadKey;
        this.A0D = mailboxThreadSourceKey;
        this.A09 = heterogeneousMap;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A0E = interfaceC22348Ak9;
        this.A03 = abstractC90674Kz;
        this.A08 = interfaceC875945w;
        this.A06 = c4h5;
        this.A0H = c144736pJ;
        this.A0J = c61y;
        this.A0F = interfaceC90084Ig;
        this.A0I = interfaceC147926v3;
        this.A0M = z;
        this.A05 = c6ba;
        this.A02 = c62082rd;
        this.A0C = c143536nK;
        this.A07 = c47e;
        this.A0A = interfaceC21904AcO;
        this.A0B = interfaceC22138AgO;
        this.A0K = c0k4;
        this.A0L = AnonymousClass016.A00(C0RG.A0C, new C186528qB(this, 22));
        this.A0G = new C148046vF(C17700kr.A00);
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 AXA() {
        return null;
    }

    @Override // p000X.InterfaceC22349AkA
    public Context AZ5() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC21904AcO Ad1() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC22349AkA
    public C4H5 Adn() {
        return this.A06;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22348Ak9 Af7() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC22070Af6
    public C148046vF Afb() {
        return this.A0G;
    }

    @Override // p000X.InterfaceC22349AkA
    public MailboxThreadSourceKey AiY() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC875945w Amx() {
        return this.A08;
    }

    @Override // p000X.InterfaceC22349AkA
    public C62082rd Ao0() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22349AkA
    public FbUserSession Ao4() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22278Aiy AqS() {
        return (InterfaceC22278Aiy) this.A0K.getValue();
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC90084Ig Ar1() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC147926v3 AyX() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC165467o1 Ayb() {
        return null;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22279Aiz Az8() {
        return (InterfaceC22279Aiz) this.A0L.getValue();
    }

    @Override // p000X.InterfaceC22349AkA
    public C0K4 AzG() {
        return null;
    }

    @Override // p000X.InterfaceC22349AkA
    public InterfaceC22138AgO AzJ() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC22349AkA
    public C61Y Azf() {
        return this.A0J;
    }

    @Override // p000X.InterfaceC22349AkA
    public C143536nK B96() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC22349AkA
    public boolean BDt() {
        return this.A0M;
    }

    @Override // p000X.InterfaceC22349AkA
    public C47E BEi() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22349AkA
    public HeterogeneousMap BIu() {
        return this.A09;
    }

    @Override // p000X.InterfaceC22349AkA
    public ThreadKey BIw() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22349AkA
    public AbstractC90674Kz BJK() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22349AkA
    public C6BA BMt() {
        return this.A05;
    }
}
