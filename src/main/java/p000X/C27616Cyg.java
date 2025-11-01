package p000X;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Cyg */
/* loaded from: classes6.dex */
public final class C27616Cyg {
    public List A00;
    public Set A01;
    public Set A02;
    public Observer A03;
    public final MediatorLiveData A04;
    public final FbUserSession A05;
    public final C273418w A07;
    public final ThreadKey A0A;
    public final AtomicBoolean A0B;
    public final C0K4 A0C;
    public final C273418w A06 = C273318u.A00(82443);
    public final C273418w A09 = AbstractC22354AkF.A0J();
    public final C273418w A08 = C18N.A0L();

    public C27616Cyg(FbUserSession fbUserSession) {
        this.A05 = fbUserSession;
        C18170lm c18170lm = C18170lm.A00;
        this.A02 = c18170lm;
        this.A01 = c18170lm;
        this.A00 = C17700kr.A00;
        this.A0C = AnonymousClass016.A00(C0RG.A01, C22592AoB.A00(this, 12));
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.A04 = mediatorLiveData;
        this.A07 = C273318u.A00(82444);
        this.A0B = AbstractC93744aC.A10();
        this.A0A = ThreadKey.A09(-14L);
        DGL.A01(AbstractC22353AkE.A0I(this.A0C), mediatorLiveData, C29968E3j.A00(this, 15), 22);
    }

    public final void A00() {
        MediatorLiveData mediatorLiveData = this.A04;
        Observer observer = this.A03;
        if (observer == null) {
            C24750yX.A0O("hiddenStatusObserver");
            throw C0RU.createAndThrow();
        }
        mediatorLiveData.removeObserver(observer);
    }

    public final void A01(FbUserSession fbUserSession, E7P e7p) {
        C24750yX.A0G(fbUserSession, 0);
        Observer dge = this.A03;
        if (dge == null) {
            dge = new DGE(e7p, this, 3);
            this.A03 = dge;
        }
        this.A04.observeForever(dge);
        ((C52742Wq) C1C7.A02(null, fbUserSession, 65699)).A0J(null, AbstractC22357AkI.A0f(this.A09).A00("951388345621219"), AbstractC22360AkL.A0u(C18O.A06(C273418w.A0B(this.A08), C1DM.A0w)));
    }
}
