package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.widget.CustomRelativeLayout;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ik3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39233Ik3 extends CustomRelativeLayout implements CallerContextable {
    public static final CallerContext A0I = CallerContext.A06(C39233Ik3.class);
    public static final String __redex_internal_original_name = "ShippingNotificationView";
    public ViewStub A00;
    public FbDraweeView A01;
    public C0M4 A02;
    public FbMapViewDelegate A03;
    public InterfaceC55672RmZ A04;
    public InterfaceC55673Rma A05;
    public InterfaceC55675Rmc A06;
    public C41674JlY A07;
    public C40890JWt A08;
    public C7Pp A09;
    public BetterTextView A0A;
    public BetterTextView A0B;
    public BetterTextView A0C;
    public BetterTextView A0D;
    public BetterTextView A0E;
    public BetterTextView A0F;
    public BetterTextView A0G;
    public ImmutableList A0H;

    @Override // com.facebook.widget.CustomRelativeLayout, com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ViewStub viewStub = this.A00;
        ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
        layoutParams.width = size;
        layoutParams.height = (int) (size / 1.9d);
        viewStub.setLayoutParams(layoutParams);
        super.onMeasure(i, i2);
    }
}
