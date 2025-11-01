package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26709CiI {
    public final DAG A00;

    @NeverInline
    public C26709CiI(Context context, String str, boolean z) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        DAG dag = new DAG();
        dag.A01 = C1Y9.A02;
        dag.A07 = C1YE.A01;
        dag.A00 = context;
        dag.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = dag;
    }
}
