package p000X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KpO */
/* loaded from: classes8.dex */
public final class C44026KpO extends C0RQ implements Function2 {
    public static final C44026KpO A00 = new C44026KpO();

    public C44026KpO() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        int iA06 = AbstractC22360AkL.A06(obj2, view);
        if (iA06 != 0) {
            throw AbstractC10760Rg.A03(ECE.A00(400), iA06);
        }
        Context contextA0B = AbstractC93734aB.A0B(view);
        C40717JPk c40717JPk = new C40717JPk();
        c40717JPk.A00 = new C65182xJ(contextA0B, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40717JPk;
    }
}
