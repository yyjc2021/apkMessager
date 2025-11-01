package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KfR */
/* loaded from: classes8.dex */
public final class C43436KfR extends C0RQ implements Function0 {
    public static final C43436KfR A00 = new C43436KfR();

    public C43436KfR() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int iA04;
        try {
            Context contextA00 = FbInjector.A00();
            C24750yX.A0F(contextA00);
            AbstractC93754aD.A14(contextA00);
            iA04 = (int) AbstractC066207a.A04(C18N.A0B(C1CO.A03(), 72620642790408239L), 1L, 10L);
        } catch (Exception unused) {
            iA04 = 2;
        }
        return new AnonymousClass065(iA04);
    }
}
