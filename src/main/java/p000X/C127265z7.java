package p000X;

import android.widget.TextView;
import com.facebook.widget.text.BetterTextView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.5z7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C127265z7 extends C0L1 implements Function2 {
    public static final C127265z7 A00 = new C127265z7();

    public C127265z7() {
        super(2, BetterTextView.class, "setText", "setText(Ljava/lang/CharSequence;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        TextView textView = (TextView) obj;
        C24750yX.A0G(textView, 0);
        textView.setText((CharSequence) obj2);
        return C0Es.A00;
    }
}
