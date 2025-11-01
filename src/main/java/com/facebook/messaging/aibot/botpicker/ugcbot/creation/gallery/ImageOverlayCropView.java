package com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass547;
import p000X.B5Z;
import p000X.B6N;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C26746Cit;
import p000X.C53F;
import p000X.C53G;
import p000X.C5LL;
import p000X.HTD;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC84623wX;

/* loaded from: classes6.dex */
public final class ImageOverlayCropView extends AppCompatImageView {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public C26746Cit A04;
    public Integer A05;
    public int A06;
    public Bitmap A07;
    public C53G A08;
    public boolean A09;
    public final B6N A0A;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageOverlayCropView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public final void A00(int i, Bitmap bitmap) {
        this.A07 = bitmap;
        this.A06 = i;
        if (this.A09) {
            int width = getWidth();
            int height = getHeight();
            if (width == 0 || height == 0) {
                HTD htd = new HTD(getContext().getApplicationContext());
                int iA07 = htd.A07();
                Resources resources = getResources();
                width = iA07 - (resources.getDimensionPixelSize(2132344837) * 2);
                height = ((htd.A03() - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009c)) - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a)) - i;
            }
            float width2 = width / bitmap.getWidth();
            float height2 = height / bitmap.getHeight();
            if (width2 > height2) {
                width2 = height2;
            }
            this.A03 = (int) (bitmap.getWidth() * width2);
            this.A02 = (int) (bitmap.getHeight() * width2);
            Resources resources2 = getResources();
            this.A00 = resources2.getDimensionPixelSize(2132344837) + ((width - this.A03) * 0.5f);
            float dimensionPixelSize = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
            int i2 = this.A02;
            float f = dimensionPixelSize + ((height - i2) * 0.5f);
            this.A01 = f;
            C26746Cit c26746Cit = this.A04;
            if (c26746Cit != null) {
                float f2 = this.A00;
                int i3 = this.A03;
                Integer num = this.A05;
                C24750yX.A0G(num, 4);
                B5Z b5z = c26746Cit.A00;
                Rect rect = b5z.A0J;
                int i4 = (int) f2;
                int i5 = (int) f;
                rect.set(i4, i5, i3 + i4, i5 + i2);
                if (num != b5z.A0D) {
                    b5z.A0D = num;
                    if (!b5z.A0F || num == C0RG.A00) {
                        CanvasOverlayCropOverlayView canvasOverlayCropOverlayView = b5z.A09;
                        if (canvasOverlayCropOverlayView != null) {
                            canvasOverlayCropOverlayView.A05(rect, 0);
                        }
                    } else {
                        CircularCanvasCropOverlayView circularCanvasCropOverlayView = b5z.A05;
                        if (circularCanvasCropOverlayView != null) {
                            circularCanvasCropOverlayView.A0E.set(rect);
                            CircularCanvasCropOverlayView.A00(circularCanvasCropOverlayView);
                            circularCanvasCropOverlayView.A07 = rect.left;
                            circularCanvasCropOverlayView.A09 = rect.top;
                            circularCanvasCropOverlayView.A08 = rect.right;
                            circularCanvasCropOverlayView.A06 = rect.bottom;
                            circularCanvasCropOverlayView.invalidate();
                        }
                    }
                    B5Z.A04(b5z, num);
                }
            }
        }
    }

    public final void A01(Uri uri, CallerContext callerContext, Integer num) {
        C18P.A1I(callerContext, num);
        if (uri != null) {
            this.A05 = num;
            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri, null);
            C53F c53fA0G = AbstractC22352AkD.A0G(this.A08);
            B6N b6n = this.A0A;
            AbstractC1286864n.A04(this, b6n != null ? new AnonymousClass547(b6n) : null, c53fA0G, interfaceC162197iLA01, callerContext);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        int iA06 = C0DX.A06(-394588258);
        super.onSizeChanged(i, i2, i3, i4);
        if (i != 0) {
            z = i2 != 0;
        }
        this.A09 = z;
        Bitmap bitmap = this.A07;
        if (bitmap != null) {
            A00(this.A06, bitmap);
        }
        C0DX.A0C(2063380391, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageOverlayCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageOverlayCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        this.A08 = c53gA0E;
        this.A05 = C0RG.A00;
        this.A0A = new B6N(this);
        c53gA0E.A01(InterfaceC84623wX.A05);
        this.A08 = c53gA0E;
    }

    public /* synthetic */ ImageOverlayCropView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
