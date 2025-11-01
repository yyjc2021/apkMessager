package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23162AyE extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public ThreadKey A02;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23103AxA.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        ThreadKey threadKey = this.A02;
        FbUserSession fbUserSession = this.A01;
        C18Q.A0W(application, threadKey, fbUserSession);
        C23103AxA c23103AxA = new C23103AxA(application);
        c23103AxA.A00 = application;
        c23103AxA.A04 = threadKey;
        c23103AxA.A01 = fbUserSession;
        c23103AxA.A02 = AbstractC22354AkF.A0G();
        c23103AxA.A03 = new ParodyRepository();
        C0VW c0vwA10 = AbstractC22352AkD.A10(EnumC25884CIe.A02);
        c23103AxA.A06 = c0vwA10;
        c23103AxA.A07 = AbstractC22356AkH.A12(c0vwA10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23103AxA;
    }
}
