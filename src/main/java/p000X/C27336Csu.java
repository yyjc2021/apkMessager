package p000X;

import android.content.Context;
import android.view.GestureDetector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Csu */
/* loaded from: classes6.dex */
public final class C27336Csu {
    public float A00;
    public final int A01;
    public final GestureDetector A02;
    public final C27768D3d A03;
    public final Function0 A04;
    public final Function0 A05;
    public final Function1 A06;

    public C27336Csu(Context context, C27768D3d c27768D3d, Function0 function0, Function0 function02, Function1 function1, int i) {
        C24750yX.A0G(c27768D3d, 3);
        this.A01 = i;
        this.A03 = c27768D3d;
        this.A04 = function0;
        this.A06 = function1;
        this.A05 = function02;
        this.A02 = new GestureDetector(context, new DEd(this, 2));
    }
}
