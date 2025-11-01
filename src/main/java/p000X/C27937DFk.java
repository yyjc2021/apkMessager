package p000X;

import androidx.activity.result.ActivityResult;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DFk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27937DFk implements C0NP {

    /* renamed from: $t */
    public final int f1199$t;
    public final Object A00;

    public C27937DFk(Object obj, int i) {
        this.f1199$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0NP
    public /* bridge */ /* synthetic */ void Bnz(Object obj) {
        switch (this.f1199$t) {
            case 0:
                C24750yX.A0G(obj, 0);
                DGA dga = (DGA) this.A00;
                C29046Dm8.A00(obj, dga, dga.A05, 44);
                return;
            case 1:
                C24750yX.A0G(obj, 0);
                DGA dga2 = (DGA) this.A00;
                C29046Dm8.A00(obj, dga2, dga2.A05, 45);
                return;
            default:
                ActivityResult activityResult = (ActivityResult) obj;
                B6A b6a = (B6A) this.A00;
                ImmutableList immutableList = B6A.A0Z;
                G7v g7v = (G7v) C273418w.A0D(b6a.A0N);
                FbUserSession fbUserSession = b6a.A02;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                g7v.A00(b6a.requireContext(), activityResult.A01, fbUserSession);
                return;
        }
    }
}
