package p000X;

import android.content.Context;

/* renamed from: X.0oj */
/* loaded from: classes.dex */
public abstract class AbstractC19810oj {
    public Context A00;
    public InterfaceC09310Ka A01;
    public final AnonymousClass027 A02;
    public final C02A A03 = C02A.A03.A00();

    public final void A00(Context context) {
        C24750yX.A0G(context, 0);
        if (C24750yX.areEqual(this.A00.getApplicationInfo().sourceDir, context.getApplicationInfo().sourceDir)) {
            return;
        }
        this.A00 = context;
    }

    public AbstractC19810oj(Context context, AnonymousClass027 anonymousClass027) {
        this.A00 = context;
        this.A02 = anonymousClass027;
    }
}
