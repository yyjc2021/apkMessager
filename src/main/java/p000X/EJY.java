package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EJY implements InterfaceC88814Cc {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EH2 A01;
    public final /* synthetic */ boolean A02;

    public EJY(FbUserSession fbUserSession, EH2 eh2, boolean z) {
        this.A01 = eh2;
        this.A00 = fbUserSession;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC88814Cc
    public /* bridge */ /* synthetic */ void CBv(Object obj) {
        ImmutableList immutableList = (ImmutableList) obj;
        C24750yX.A0G(immutableList, 0);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            MontageCard montageCard = (MontageCard) c4ggA0e.next();
            EH3 eh3 = this.A01.A0F;
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0F(montageCard);
            eh3.A00(fbUserSession, montageCard);
        }
        EH2 eh2 = this.A01;
        C30291EGv c30291EGv = eh2.A0G;
        C868442g c868442g = (C868442g) C273418w.A0D(eh2.A0A);
        FbUserSession fbUserSession2 = this.A00;
        long j = c868442g.A00(fbUserSession2).A04;
        c30291EGv.A0C(EnumC30319EIa.A03, EH2.A00(fbUserSession2, eh2, immutableList), j, this.A02);
    }
}
