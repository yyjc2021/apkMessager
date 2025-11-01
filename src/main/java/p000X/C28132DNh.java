package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DNh */
/* loaded from: classes6.dex */
public final class C28132DNh implements E9W {

    /* renamed from: $t */
    public final int f1258$t;
    public final Object A00;

    public C28132DNh(Object obj, int i) {
        this.f1258$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E9W
    public void Bul(C28565Dct c28565Dct) {
        if (this.f1258$t != 0) {
            if (c28565Dct != null) {
                B63 b63 = (B63) this.A00;
                User user = c28565Dct.A03;
                C24750yX.A0B(user);
                B63.A01(b63, user);
                return;
            }
            return;
        }
        B6A b6a = (B6A) this.A00;
        if (c28565Dct == null) {
            throw AnonymousClass001.A0O();
        }
        User user2 = c28565Dct.A03;
        C24750yX.A0B(user2);
        B6A.A05(b6a, user2);
    }

    @Override // p000X.E9W
    public void CDV(C28565Dct c28565Dct) {
        if (this.f1258$t == 0) {
            Fragment fragment = (Fragment) this.A00;
            User user = c28565Dct.A03;
            C24750yX.A0B(user);
            ImmutableList immutableList = B6A.A0Z;
            if (AbstractC93764aE.A1G() || user.A05) {
                Context contextRequireContext = fragment.requireContext();
                String str = user.A17;
                C24750yX.A0C(str);
                Cf2.A00(contextRequireContext, str);
            }
        }
    }
}
