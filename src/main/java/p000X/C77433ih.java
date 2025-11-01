package p000X;

import android.widget.TextView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C77433ih extends C0L1 implements Function2 {
    public C77433ih(Object obj) {
        super(2, obj, C77423ig.class, "measureTextWidth", "measureTextWidth(Landroid/widget/TextView;Ljava/lang/String;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        TextView textView = (TextView) obj;
        C24750yX.A0G(textView, 0);
        textView.setText((String) obj2);
        textView.measure(-2, -2);
        return Integer.valueOf(textView.getMeasuredWidth());
    }
}
