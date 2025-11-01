package p000X;

import java.util.ArrayList;

/* renamed from: X.Tfj */
/* loaded from: classes11.dex */
public final class C58960Tfj implements InterfaceC30074E7l {
    public final /* synthetic */ SIZ A00;

    public C58960Tfj(SIZ siz) {
        this.A00 = siz;
    }

    @Override // p000X.InterfaceC30074E7l
    public final void CQU(SJQ sjq, String str) {
        C24750yX.A0G(str, 0);
        sjq.mResultSet.getCount();
        SIZ siz = this.A00;
        C6FL c6fl = new C6FL(siz.A01, sjq, null);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = c6fl.A00.size();
        for (int i = 0; i < size; i++) {
            String strBA8 = c6fl.BA8(i);
            if (strBA8 != null) {
                arrayListA0t.add(strBA8);
            }
        }
        if (!arrayListA0t.isEmpty()) {
            C58396TCx c58396TCx = siz.A03;
            C58396TCx.A00(c58396TCx, new C22496Ama(43, arrayListA0t, c58396TCx, new C58961Tfk(siz, sjq)));
        } else {
            TL5 tl5 = new TL5(new C112415Ol(c6fl, 0, 4, 0L, 0L), null, null);
            siz.A00 = tl5;
            siz.A09(tl5.A00);
        }
    }
}
