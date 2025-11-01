package p000X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DGF implements Observer {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ViewGroup A01;
    public final /* synthetic */ MutableLiveData A02;
    public final /* synthetic */ DB8 A03;
    public final /* synthetic */ String A04;

    public DGF(Context context, ViewGroup viewGroup, MutableLiveData mutableLiveData, DB8 db8, String str) {
        this.A04 = str;
        this.A01 = viewGroup;
        this.A03 = db8;
        this.A00 = context;
        this.A02 = mutableLiveData;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        if (AnonymousClass001.A1U(obj) && C24750yX.areEqual(this.A04, AbstractC76793hO.A00(358))) {
            AbstractC272018e.A05(83070);
            ViewGroup viewGroup = this.A01;
            MigColorScheme migColorScheme = this.A03.A0C;
            if (migColorScheme == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            D8d.A01(viewGroup, migColorScheme, AbstractC93744aC.A0k(this.A00.getResources(), 2132018076));
        }
        this.A02.removeObserver(this);
    }
}
