package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Gjs */
/* loaded from: classes7.dex */
public final class C35061Gjs implements InterfaceC36342HOr {
    public final /* synthetic */ EVc A00;

    public C35061Gjs(EVc eVc) {
        this.A00 = eVc;
    }

    @Override // p000X.InterfaceC36342HOr
    public void CHd(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        EVc eVc = this.A00;
        C273418w.A0G(eVc.A05);
        if (eVc.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        GSY.A03(threadKey);
    }

    @Override // p000X.InterfaceC36342HOr
    public void CHe(ThreadKey threadKey, String str) {
        C24750yX.A0G(threadKey, 0);
        EVc eVc = this.A00;
        C273418w.A0G(eVc.A05);
        if (eVc.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        GSY.A03(threadKey);
    }
}
