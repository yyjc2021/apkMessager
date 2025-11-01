package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KfQ */
/* loaded from: classes8.dex */
public final class C43435KfQ extends C0RQ implements Function0 {
    public static final C43435KfQ A00 = new C43435KfQ();

    public C43435KfQ() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int iA04;
        try {
            Context contextA00 = FbInjector.A00();
            C24750yX.A0F(contextA00);
            AbstractC93754aD.A14(contextA00);
            iA04 = (int) AbstractC066207a.A04(C18N.A0B(C1CO.A03(), 72620642790342702L), 0L, 20L);
        } catch (Exception unused) {
            iA04 = 0;
        }
        return new SparseArray(iA04);
    }
}
