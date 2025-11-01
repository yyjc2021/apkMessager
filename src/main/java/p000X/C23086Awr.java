package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;

/* renamed from: X.Awr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23086Awr extends AndroidViewModel {
    public Application A00;
    public C273418w A01;
    public C0WC A02;
    public C0WC A03;
    public C0WC A04;
    public C0WF A05;

    public final void A00(LifecycleOwner lifecycleOwner, C34781ei c34781ei, String str, boolean z) {
        Object value;
        BTD btd;
        C24750yX.A0G(c34781ei, 2);
        C0WC c0wc = this.A04;
        do {
            value = c0wc.getValue();
            btd = (BTD) value;
        } while (!c0wc.AH4(value, new BTD(btd.A01, btd.A00, btd.A02, 2, true)));
        AbstractC42681u7.A02(null, null, new C29030Dls(this, c34781ei, lifecycleOwner, str, null, 3, z), ViewModelKt.getViewModelScope(this), 3);
    }
}
