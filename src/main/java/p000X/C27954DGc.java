package p000X;

import android.app.Application;
import android.media.MediaPlayer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27954DGc implements ViewModelProvider.Factory {
    public Application A00;
    public AnonymousClass473 A01;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        MediaPlayer mediaPlayer = new MediaPlayer();
        C24750yX.A0H(application, 1, anonymousClass473);
        C23146Axx c23146Axx = new C23146Axx();
        c23146Axx.A00 = application;
        c23146Axx.A03 = anonymousClass473;
        c23146Axx.A01 = mediaPlayer;
        c23146Axx.A06 = "IMPLEMENTATION";
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23146Axx);
        AtomicReference atomicReference = D2Q.A00;
        InterfaceC17500kW interfaceC17500kWA08 = (InterfaceC17500kW) atomicReference.get();
        if (interfaceC17500kWA08 == null) {
            C26198CYe c26198CYe = (C26198CYe) AbstractC29061Hl.A06(anonymousClass473, 82584);
            c26198CYe.A01(application, viewModelScope);
            interfaceC17500kWA08 = C22372AkY.A08(c26198CYe.A08, c26198CYe.A09, 47);
            atomicReference.set(interfaceC17500kWA08);
        }
        C4D0 viewModelScope2 = ViewModelKt.getViewModelScope(c23146Axx);
        C0KO c0ko = C07320Ag.A00;
        C27631Cyx c27631Cyx = new C27631Cyx();
        c27631Cyx.A00 = null;
        c27631Cyx.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c23146Axx.A0C = AbstractC07350Aj.A02(c27631Cyx, viewModelScope2, interfaceC17500kWA08, c0ko);
        C0VW c0vwA16 = AbstractC22357AkI.A16(true);
        c23146Axx.A08 = c0vwA16;
        c23146Axx.A0A = c0vwA16;
        C0VW c0vwA10 = AbstractC22352AkD.A10(EnumC25908CJg.A04);
        c23146Axx.A09 = c0vwA10;
        c23146Axx.A0B = c0vwA10;
        c23146Axx.A02 = AnonymousClass001.A09();
        c23146Axx.A05 = new RunnableC28685Df8(c23146Axx);
        c23146Axx.A07 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23146Axx;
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
