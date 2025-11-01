package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function3;

/* renamed from: X.E4q, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C30001E4q extends C0RQ implements Function3 {
    public final /* synthetic */ boolean $isForegroundAllowed;
    public final /* synthetic */ C25249Bt2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C30001E4q(C25249Bt2 c25249Bt2, boolean z) {
        super(3);
        this.$isForegroundAllowed = z;
        this.this$0 = c25249Bt2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C27429Cuw c27429Cuw = (C27429Cuw) obj;
        View view = (View) obj2;
        float fA00 = C18N.A00(obj3);
        C24750yX.A0I(c27429Cuw, view);
        Drawable foreground = this.$isForegroundAllowed ? view.getForeground() : view.getBackground();
        C24750yX.A0K(foreground, "null cannot be cast to non-null type com.facebook.messaging.quicksnap.consumption.ui.timer.MsgrQuicksnapTimerDrawable");
        C23013AvS c23013AvS = (C23013AvS) foreground;
        if (c23013AvS.A00 != fA00) {
            c23013AvS.A00 = fA00;
            c23013AvS.invalidateSelf();
        }
        return c27429Cuw.A00(C29672DwR.A00(this.this$0, 35));
    }
}
