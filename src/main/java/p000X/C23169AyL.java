package p000X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23169AyL extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public Context A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public EnumC28021Bz A04;
    public boolean A05;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23109AxG.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A01;
        EnumC28021Bz enumC28021Bz = this.A04;
        ThreadKey threadKey = this.A03;
        boolean z = this.A05;
        C24750yX.A0G(application, 1);
        AbstractC93764aE.A0k(2, fbUserSession, context, enumC28021Bz);
        C23109AxG c23109AxG = new C23109AxG(application);
        c23109AxG.A00 = application;
        c23109AxG.A02 = fbUserSession;
        c23109AxG.A01 = context;
        c23109AxG.A07 = enumC28021Bz;
        c23109AxG.A05 = (C27840D9e) C1C7.A02(null, fbUserSession, 82608);
        c23109AxG.A08 = new SurfaceKey(SurfaceKey.A01.incrementAndGet());
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
        c23109AxG.A0B = c07370AoA00;
        c23109AxG.A0A = c07370AoA00;
        c23109AxG.A06 = threadKey;
        c23109AxG.A04 = (C81093pf) C1C7.A02(null, fbUserSession, 82613);
        c23109AxG.A03 = AbstractC22354AkF.A0G();
        c23109AxG.A0D = AbstractC22352AkD.A10(new C23938BRp(DKE.A00, null, null, null, null, C17700kr.A00, 0, false, false, false, false, z, false));
        c23109AxG.A0C = AbstractC22352AkD.A10(new C23956BSt((EnumC25995CMp) null, (CMG) null, (String) null, (String) null, (String) null, 63, 2));
        c23109AxG.A09 = C0RG.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23109AxG;
    }
}
