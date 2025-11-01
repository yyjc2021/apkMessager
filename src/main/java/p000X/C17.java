package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C17 extends C4T {
    public FbUserSession A00;
    public C273418w A01;
    public C41681s6 A02;
    public C136706ay A03;

    @Override // p000X.AbstractC42536KBi
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(viewGroup.getContext());
        this.A02 = c41681s6A0L;
        return new LithoView(c41681s6A0L);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean D7b() {
        return C18N.A1X(C1CO.A08(), 36316765986762260L);
    }
}
