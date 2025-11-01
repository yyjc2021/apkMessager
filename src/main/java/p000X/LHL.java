package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;

/* loaded from: classes9.dex */
public final class LHL extends ContextWrapper {
    public final Context A00;
    public final JA4 A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHL(Context context, JA4 ja4) {
        super(context);
        C24750yX.A0G(ja4, 2);
        this.A00 = context;
        this.A01 = ja4;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.A01.A00(this.A00);
    }
}
