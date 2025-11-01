package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Avp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23036Avp extends ClickableSpan {
    public final /* synthetic */ long A00;
    public final /* synthetic */ LifecycleOwner A01;
    public final /* synthetic */ C23154Ay6 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Function1 A04;
    public final /* synthetic */ boolean A05;

    public C23036Avp(LifecycleOwner lifecycleOwner, C23154Ay6 c23154Ay6, String str, Function1 function1, long j, boolean z) {
        this.A02 = c23154Ay6;
        this.A00 = j;
        this.A01 = lifecycleOwner;
        this.A04 = function1;
        this.A05 = z;
        this.A03 = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        C23154Ay6 c23154Ay6 = this.A02;
        BRT brt = c23154Ay6.A03;
        long j = this.A00;
        LifecycleOwner lifecycleOwner = this.A01;
        Function1 function1 = this.A04;
        boolean z = this.A05;
        C23154Ay6.A02(lifecycleOwner, null, brt, c23154Ay6, null, null, null, C18O.A0e(), null, this.A03, function1, j, z, true, false);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        long j = C23154Ay6.A0k;
    }
}
