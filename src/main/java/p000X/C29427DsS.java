package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DsS */
/* loaded from: classes6.dex */
public final class C29427DsS extends C0RQ implements Function0 {
    public static final C29427DsS A00 = new C29427DsS();

    public C29427DsS() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
        int i = C25108Bqb.A0A;
        return new C62O(orientation, new int[]{Color.argb(i, 0, 153, 255), Color.argb(i, 160, 51, 255), Color.argb(i, 255, 82, 128), Color.argb(i, 255, 112, 97)});
    }
}
