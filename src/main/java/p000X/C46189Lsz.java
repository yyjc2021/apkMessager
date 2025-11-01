package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.Lsz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46189Lsz extends AbstractC46195Lt5 implements CallerContextable {
    public static final String __redex_internal_original_name = "AccountLoginRegSoftmatchFragment";
    public FbUserSession A00;
    public InterfaceC50460OTs A01;
    public final MMk A04 = new C46211LtP(this, 8);
    public final C47732MnH A03 = new C47732MnH(this);
    public final C0M4 A02 = AbstractC44814L6t.A0K(this);

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof InterfaceC50460OTs) {
            this.A01 = (InterfaceC50460OTs) context;
        }
    }
}
