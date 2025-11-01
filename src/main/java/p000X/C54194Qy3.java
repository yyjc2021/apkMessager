package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qy3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54194Qy3 implements ViewModelProvider.Factory {
    public Context A00;

    @NeverInline
    public C54194Qy3(Context context) {
        this.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C51413Osp.class)) {
            throw AnonymousClass001.A0L("Unknown ViewModel class");
        }
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        C51413Osp c51413Osp = new C51413Osp();
        c51413Osp.A05 = C273318u.A01(context, 65552);
        c51413Osp.A04 = C273518x.A00(67682);
        c51413Osp.A08 = C55302Rf1.A00;
        c51413Osp.A01 = new MutableLiveData(C51413Osp.A0B);
        c51413Osp.A02 = new MutableLiveData(0);
        c51413Osp.A03 = new MutableLiveData(false);
        c51413Osp.A00 = new MutableLiveData(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51413Osp;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        C24750yX.A0G(cls, 1);
        return create(cls);
    }
}
