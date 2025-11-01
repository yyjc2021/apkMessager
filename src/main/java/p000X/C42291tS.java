package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.1tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42291tS extends C0RQ implements Function0 {
    public static final C42291tS A00 = new C42291tS();

    public C42291tS() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        C24750yX.A0G(contextA00, 1);
        C60002nv c60002nv = new C60002nv(contextA00, contextA00.getPackageManager());
        C3BQ c3bq = new C3BQ();
        c3bq.A00 = contextA00;
        c3bq.A02 = c60002nv;
        c3bq.A01 = Uri.parse(AbstractC10760Rg.A0Z("content://", C3FQ.A00));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3bq;
    }
}
