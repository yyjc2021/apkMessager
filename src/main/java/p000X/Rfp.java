package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class Rfp extends C0RQ implements Function1 {
    public static final Rfp A00 = new Rfp();

    public Rfp() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context context = (Context) obj;
        C24750yX.A0G(context, 0);
        C52381PmJ c52381PmJ = new C52381PmJ();
        c52381PmJ.A00 = new C51281OpF(context.getAssets());
        return c52381PmJ;
    }
}
