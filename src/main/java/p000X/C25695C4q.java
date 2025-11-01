package p000X;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.C4q, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25695C4q extends AbstractC22421AlL {
    public long A00;
    public Context A01;
    public Bundle A02;
    public FrameLayout A03;
    public Fragment A04;
    public C0X0 A05;
    public FbUserSession A06;
    public AbstractC90674Kz A07;
    public C273418w A08;
    public C41681s6 A09;
    public LithoView A0A;
    public InterfaceC22212Ahp A0B;
    public C6BA A0C;
    public C34377GKq A0D;
    public Capabilities A0E;
    public EBH A0F;
    public HeterogeneousMap A0G;
    public MailboxThreadSourceKey A0H;

    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        C24750yX.A0G(c146856tG, 0);
        C02M.A05("CuckooComposerConfigurationFactory.addPlugins", -636252067);
        try {
            c146856tG.A00(AbstractC22363AkO.A0c(new C146876tI(), C29963E3e.A00(this, 44)));
            super.A7H(c146856tG);
            C273418w c273418wA00 = C273318u.A00(82808);
            C28921Diw c28921Diw = new C28921Diw(this, 0);
            C149526xr c149526xr = new C149526xr(this.A04);
            InterfaceC164527mK interfaceC164527mKA0c = AbstractC22363AkO.A0c(new C149636y2(), new C22732Aqe(38, c273418wA00, this, c28921Diw));
            InterfaceC164527mK interfaceC164527mKA00 = C149866yP.A00(new C29706Dwz(30, c149526xr, this));
            InterfaceC164527mK interfaceC164527mKA0c2 = null;
            InterfaceC164527mK interfaceC164527mKA0c3 = AbstractC22363AkO.A0c(new C147026tX(), C29963E3e.A00(this, 45));
            InterfaceC164527mK interfaceC164527mKA0c4 = AbstractC22363AkO.A0c(new C149776yG(), C29963E3e.A00(this, 46));
            InterfaceC164527mK interfaceC164527mKA0c5 = AbstractC22363AkO.A0c(new C150146ys(), C29963E3e.A00(this, 47));
            InterfaceC164527mK interfaceC164527mKA0c6 = AbstractC22363AkO.A0c(new C150166yu(), C29963E3e.A00(this, 48));
            if (AbstractC31971Xk.A00(this.A01)) {
                interfaceC164527mKA0c2 = AbstractC22363AkO.A0c(new C26950CmE(), C29963E3e.A00(this, 49));
            }
            c146856tG.A00(interfaceC164527mKA0c, interfaceC164527mKA00, interfaceC164527mKA0c3, interfaceC164527mKA0c4, interfaceC164527mKA0c5, interfaceC164527mKA0c6, interfaceC164527mKA0c2, C150186yw.A00(C21783AaK.A00), AbstractC22363AkO.A0c(new C150246z2(), C29963E3e.A00(this, 38)), AbstractC22363AkO.A0c(new C150266z4(), C29963E3e.A00(this, 39)), AbstractC22363AkO.A0c(new C150286z6(), C29963E3e.A00(this, 40)), AbstractC22363AkO.A0c(new C150306z8(), C29963E3e.A00(this, 41)), AbstractC22363AkO.A0c(new C150326zA(), C29963E3e.A00(this, 42)), AbstractC22363AkO.A0c(new C150346zC(), C29963E3e.A00(this, 43)));
            C02M.A00(-872766187);
        } catch (Throwable th) {
            C02M.A00(-1874334341);
            throw th;
        }
    }
}
