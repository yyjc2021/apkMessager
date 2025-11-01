package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;

/* renamed from: X.Gjt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35062Gjt implements InterfaceC36342HOr {
    public final /* synthetic */ EVt A00;

    public C35062Gjt(EVt eVt) {
        this.A00 = eVt;
    }

    @Override // p000X.InterfaceC36342HOr
    public void CHd(ThreadKey threadKey) {
        EVt eVt = this.A00;
        C34225GDi c34225GDiA01 = GPY.A01(eVt);
        c34225GDiA01.A02 = "edit_nickname";
        c34225GDiA01.A02("new_nickname", "");
        C34225GDi.A00(eVt, c34225GDiA01);
        eVt.A0G.get();
        Preconditions.checkNotNull(eVt.A04);
        GSY.A03(threadKey);
    }

    @Override // p000X.InterfaceC36342HOr
    public void CHe(ThreadKey threadKey, String str) {
        EVt eVt = this.A00;
        C34225GDi c34225GDiA01 = GPY.A01(eVt);
        c34225GDiA01.A02 = "edit_nickname";
        c34225GDiA01.A02("new_nickname", str);
        C34225GDi.A00(eVt, c34225GDiA01);
        eVt.A0G.get();
        Preconditions.checkNotNull(eVt.A04);
        GSY.A03(threadKey);
    }
}
