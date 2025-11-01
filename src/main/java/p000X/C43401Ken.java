package p000X;

import android.text.SpannableString;
import android.view.View;
import android.widget.PopupWindow;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ken, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43401Ken extends C0RQ implements Function0 {
    public final /* synthetic */ SpannableString $content;
    public final /* synthetic */ Function0 $dismissToast;
    public final /* synthetic */ View $parentView;
    public final /* synthetic */ C2JG $popupWindow;
    public final /* synthetic */ boolean $showPopup;
    public final /* synthetic */ C479229a $this_usePopupWindow;
    public final /* synthetic */ int $gravity = 48;
    public final /* synthetic */ int $positionX = 0;
    public final /* synthetic */ int $positionY = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43401Ken(SpannableString spannableString, View view, C479229a c479229a, C2JG c2jg, Function0 function0, boolean z) {
        super(0);
        this.$showPopup = z;
        this.$this_usePopupWindow = c479229a;
        this.$content = spannableString;
        this.$popupWindow = c2jg;
        this.$parentView = view;
        this.$dismissToast = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$showPopup) {
            LithoView lithoView = new LithoView(this.$this_usePopupWindow.A06);
            SpannableString spannableString = this.$content;
            C43743KkR c43743KkRA00 = C43743KkR.A00(this.$dismissToast, 15);
            C24750yX.A0G(spannableString, 1);
            IL9 il9 = new IL9();
            il9.A00 = spannableString;
            il9.A01 = c43743KkRA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(il9);
            ((PopupWindow) this.$popupWindow.A00()).setContentView(lithoView);
            PopupWindow popupWindow = (PopupWindow) this.$popupWindow.A00();
            View view = this.$parentView;
            popupWindow.setWidth(view != null ? view.getWidth() : 0);
            View view2 = this.$parentView;
            if (view2 != null) {
                ((PopupWindow) this.$popupWindow.A00()).showAtLocation(view2, this.$gravity, this.$positionX, this.$positionY);
            }
        }
        return AbstractC22352AkD.A0K(C43743KkR.A00(this.$popupWindow, 16));
    }
}
