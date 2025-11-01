package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Aww, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23090Aww extends AndroidViewModel {
    public final C0WC A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23090Aww(Application application) {
        super(application);
        C24750yX.A0G(application, 1);
        C27494Cw4 c27494Cw4 = (C27494Cw4) C271918d.A00(82347).get();
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(this);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c27494Cw4.A00);
        C28061Ce c28061CeA0a = AbstractC93754aD.A0a(c27494Cw4.A01, C1DM.A7C);
        Object objBMb = fbSharedPreferencesA0B.BMb(c28061CeA0a);
        C0VW c0vwA10 = AbstractC22352AkD.A10((!(objBMb instanceof Boolean) || objBMb == null) ? false : objBMb);
        Ny8 ny8 = new Ny8(0, false, c28061CeA0a, c0vwA10, fbSharedPreferencesA0B);
        AbstractC42681u7.A02(null, null, new C22938AuA(fbSharedPreferencesA0B, c28061CeA0a, c0vwA10, (InterfaceC09350Kg) null, 49), viewModelScope, 3);
        AbstractC42681u7.A02(null, null, new C22561Ang(fbSharedPreferencesA0B, ny8, c28061CeA0a, null, 35), viewModelScope, 3);
        this.A00 = c0vwA10;
    }
}
