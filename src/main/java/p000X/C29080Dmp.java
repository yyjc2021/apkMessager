package p000X;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29080Dmp extends C0L1 implements Function2 {
    public static final C29080Dmp A00 = new C29080Dmp();

    public C29080Dmp() {
        super(2, C37313HnJ.class, "setOverScrollMode", "setOverScrollMode(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        view.setOverScrollMode(AbstractC22360AkL.A06(obj2, view));
        return C0Es.A00;
    }
}
