package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mth */
/* loaded from: classes9.dex */
public final class C48100Mth {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public InterfaceC44299KuK A03;

    public static final C48100Mth A00(C45U c45u) {
        C48100Mth c48100Mth = new C48100Mth();
        c48100Mth.A00 = FbInjector.A00();
        c48100Mth.A01 = ECG.A0F(132464);
        c48100Mth.A02 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48100Mth;
    }
}
