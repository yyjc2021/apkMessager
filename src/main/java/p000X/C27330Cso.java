package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.inject.FbInjector;

/* renamed from: X.Cso */
/* loaded from: classes6.dex */
public final class C27330Cso {
    public final Resources A00;
    public final BlueServiceOperationFactory A01;
    public final C0M4 A02;
    public final C27290Cs4 A03;
    public final C06I A04;
    public final C125865w9 A05;

    public C27330Cso() {
        Context contextA00 = FbInjector.A00();
        BlueServiceOperationFactory blueServiceOperationFactoryA0J = AbstractC22359AkK.A0J();
        C27290Cs4 c27290Cs4 = (C27290Cs4) AbstractC272018e.A05(82482);
        C06I c06iA0q = AbstractC22359AkK.A0q();
        this.A02 = AbstractC22354AkF.A0O();
        this.A00 = contextA00.getResources();
        this.A01 = blueServiceOperationFactoryA0J;
        this.A03 = c27290Cs4;
        this.A05 = (C125865w9) C28231Dh.A01(contextA00, 49309);
        this.A04 = c06iA0q;
    }
}
