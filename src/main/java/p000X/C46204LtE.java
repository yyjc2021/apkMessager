package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* renamed from: X.LtE */
/* loaded from: classes9.dex */
public final class C46204LtE extends AbstractC46186Lsw {
    public static final String __redex_internal_original_name = "AccountLoginRecPasswordFragment";
    public FbUserSession A00;
    public InterfaceC50408ORj A01;
    public final C0M4 A02 = AbstractC44811L6q.A0G();
    public final C0M4 A03 = new C27801Bb(this, 131319);
    public final C0M4 A05 = AbstractC36436HSr.A0X();
    public final My0 A04 = new My0(this);

    @Override // p000X.AbstractC883449r
    public void A16() {
        C18N.A0V(this.A05).markerEnd(725091390, (short) 2);
    }

    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        EnumC46611MHt enumC46611MHt = EnumC46611MHt.A2i;
        HashMap mapA0w = AnonymousClass001.A0w();
        NHM.A01(C0RG.A05, AbstractC44967LEr.A02(this), mapA0w);
        NPK npkA0J = AbstractC44810L6p.A0J(this.A02);
        AnonymousClass066.A00(this.A00);
        npkA0J.A0O(enumC46611MHt, mapA0w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof InterfaceC50408ORj) {
            this.A01 = (InterfaceC50408ORj) context;
        }
    }
}
