package p000X;

import android.content.Context;
import android.content.res.Configuration;

/* renamed from: X.2HH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HH implements C49D {
    public final C49632Go A00;
    public final Object A01;
    public final Object A02;

    public C2HH(C49632Go c49632Go, Object obj, Object obj2) {
        this.A00 = c49632Go;
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C49D
    public C41731sB BAl() {
        Context context = this.A00.A04;
        C41701s8 c41701s8 = AbstractC41691s7.A01;
        Configuration configuration = context.getResources().getConfiguration();
        C24750yX.A0C(configuration);
        return new C41731sB(context, c41701s8.A00(configuration));
    }
}
