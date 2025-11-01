package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;

/* loaded from: classes9.dex */
public final class LHM extends ContextWrapper {
    public final /* synthetic */ C49852O1e A00;
    public final /* synthetic */ C03G A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHM(C49852O1e c49852O1e, C03G c03g) {
        super((Context) c03g.element);
        this.A01 = c03g;
        this.A00 = c49852O1e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.A00.A01.A00((Context) this.A01.element);
    }
}
