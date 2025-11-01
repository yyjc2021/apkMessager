package p000X;

import android.content.Context;
import android.view.View;
import java.util.List;

/* renamed from: X.KPh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42885KPh implements InterfaceC44565Kyl, InterfaceC11400Ue {
    public boolean A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HYP A02;
    public final /* synthetic */ String A03;

    public C42885KPh(C118825ig c118825ig, HYP hyp, String str) {
        this.A02 = hyp;
        this.A03 = str;
        this.A01 = c118825ig;
    }

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0G(c0a1, 1);
        if (!this.A00) {
            HYP hyp = this.A02;
            String str = this.A03;
            C41867Jqn c41867Jqn = C36603HaE.A01;
            Context context = this.A01.A00;
            C24750yX.A0C(context);
            hyp.A0H(str, c41867Jqn.A02(context, c0a1));
        }
        return c0a1;
    }

    @Override // p000X.InterfaceC44565Kyl
    public void C2r(C0VV c0vv) {
        C24750yX.A0G(c0vv, 1);
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CLg(C0VV c0vv) {
        this.A00 = true;
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CMu(C0A1 c0a1, List list) {
        C24750yX.A0G(c0a1, 0);
        HYP hyp = this.A02;
        String str = this.A03;
        C41867Jqn c41867Jqn = C36603HaE.A01;
        Context context = this.A01.A00;
        C24750yX.A0C(context);
        hyp.A0H(str, c41867Jqn.A02(context, c0a1));
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CVm(C0VM c0vm, C0VV c0vv) {
        C18P.A1I(c0vv, c0vm);
    }
}
