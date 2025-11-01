package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.Awq */
/* loaded from: classes6.dex */
public final class C23085Awq extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public C273418w A02;
    public CWw A03;
    public C0WC A04;

    public final void A00(LifecycleOwner lifecycleOwner, String str) {
        Object value;
        boolean z;
        boolean z2;
        boolean z3;
        List list;
        C0WC c0wc = this.A04;
        do {
            value = c0wc.getValue();
            BTG btg = (BTG) value;
            z = btg.A01;
            z2 = btg.A03;
            z3 = btg.A04;
            list = (List) btg.A00;
            C24750yX.A0G(list, 4);
        } while (!c0wc.AH4(value, new BTG(list, true, z, z2, z3)));
        AbstractC42681u7.A02(null, null, C29053DmF.A01(this, lifecycleOwner, str, null, 3), ViewModelKt.getViewModelScope(this), 3);
    }
}
