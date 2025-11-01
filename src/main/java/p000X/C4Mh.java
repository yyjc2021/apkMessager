package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4Mh, reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4Mh extends C0L1 implements Function1 {
    public C4Mh(Object obj) {
        super(1, obj, C77423ig.class, "createTextViewForWidthMeasurement", "createTextViewForWidthMeasurement(Landroid/content/Context;)Landroid/widget/TextView;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context context = (Context) obj;
        C24750yX.A0G(context, 0);
        TextView textView = new TextView(context, null);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return textView;
    }
}
