package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23158AyA extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23086Awr.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        int iA04 = AbstractC93754aD.A04(application, fbUserSession, 1);
        C23086Awr c23086Awr = new C23086Awr(application);
        c23086Awr.A00 = application;
        c23086Awr.A01 = AbstractC29061Hl.A02(fbUserSession, 82611);
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C23957BSu());
        c23086Awr.A03 = c0vwA10;
        C0VW c0vwA102 = AbstractC22352AkD.A10(new BTD((String) null, (List) null, (List) null, 15, iA04));
        c23086Awr.A04 = c0vwA102;
        C0VW c0vwA103 = AbstractC22352AkD.A10(CJH.A04);
        c23086Awr.A02 = c0vwA103;
        c23086Awr.A05 = AbstractC07350Aj.A02(null, ViewModelKt.getViewModelScope(c23086Awr), C0BB.A00(new C29059DmR(iA04, null), c0vwA10, c0vwA102, c0vwA103), new C07410As(0L));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23086Awr;
    }
}
