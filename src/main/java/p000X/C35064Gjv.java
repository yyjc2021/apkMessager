package p000X;

import android.content.res.Resources;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gjv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35064Gjv implements U9U {

    /* renamed from: $t */
    public final int f1847$t;
    public final Object A00;

    @NeverInline
    public C35064Gjv(Object obj, int i) {
        this.f1847$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
        if (this.f1847$t == 0) {
            ((InterfaceC36286HMm) this.A00).onResult(null);
        }
    }

    @Override // p000X.U9U
    public void onSuccess(Object obj) throws Resources.NotFoundException {
        if (this.f1847$t == 0) {
            C24750yX.A0G(obj, 0);
            ((InterfaceC36286HMm) this.A00).onResult(obj);
            return;
        }
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        C6ZE c6ze = (C6ZE) this.A00;
        if (c6ze.A01 == null) {
            c6ze.A01 = user;
            c6ze.A03(false);
        }
    }
}
