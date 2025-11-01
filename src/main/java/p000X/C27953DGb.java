package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27953DGb implements ViewModelProvider.Factory {
    public Context A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23123AxZ.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        AbstractC272018e.A05(83220);
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C18P.A1I(fbUserSession, context);
        C23123AxZ c23123AxZ = new C23123AxZ();
        c23123AxZ.A00 = fbUserSession;
        c23123AxZ.A02 = ((HTL) C273418w.A0D(C273318u.A00(766))).A1K(context, fbUserSession);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C17700kr.A00);
        c23123AxZ.A05 = c0vwA00;
        C0VW c0vwA10 = AbstractC22352AkD.A10("");
        c23123AxZ.A07 = c0vwA10;
        C0VW c0vwA16 = AbstractC22357AkI.A16(false);
        c23123AxZ.A06 = c0vwA16;
        C0BC c0bcA08 = C22372AkY.A08(c0vwA00, c0vwA10, 39);
        c23123AxZ.A03 = c0bcA08;
        c23123AxZ.A04 = C0BB.A01(new C29055DmI(5, null), c0bcA08, c0vwA16);
        c23123AxZ.A01 = C273318u.A00(83219);
        C22689App.A01(c23123AxZ, ViewModelKt.getViewModelScope(c23123AxZ), 45);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23123AxZ;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
