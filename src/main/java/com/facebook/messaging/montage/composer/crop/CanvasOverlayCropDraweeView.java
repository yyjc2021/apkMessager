package com.facebook.messaging.montage.composer.crop;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass547;
import p000X.C0DX;
import p000X.C194789Gs;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C37864HzB;
import p000X.C49272Fd;
import p000X.C53F;
import p000X.C53G;
import p000X.C5VN;
import p000X.ECK;
import p000X.HTD;
import p000X.HTF;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC84623wX;
import p000X.JMX;

/* loaded from: classes8.dex */
public final class CanvasOverlayCropDraweeView extends AppCompatImageView {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public C53G A04;
    public JMX A05;
    public int A06;
    public Bitmap A07;
    public boolean A08;
    public final C273418w A09;
    public final C37864HzB A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasOverlayCropDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        this.A04 = c53gA0E;
        this.A09 = C273518x.A00(49287);
        this.A0A = new C37864HzB(this);
        c53gA0E.A01(InterfaceC84623wX.A05);
        this.A04 = c53gA0E;
    }

    public final void A00(Bitmap bitmap, FbUserSession fbUserSession, int i) {
        C24750yX.A0I(fbUserSession, bitmap);
        this.A07 = bitmap;
        this.A06 = i;
        if (this.A08) {
            int width = getWidth();
            int height = getHeight();
            if (width == 0 || height == 0) {
                HTD htd = new HTD(getContext().getApplicationContext());
                int iA07 = htd.A07();
                Resources resources = getResources();
                width = iA07 - (resources.getDimensionPixelSize(2132344837) * 2);
                height = ((htd.A03() - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a)) - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190039)) - i;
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
            float dimensionPixelSize = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
            int i2 = this.A02;
            float f = dimensionPixelSize + ((height - i2) * 0.5f);
            this.A01 = f;
            JMX jmx = this.A05;
            if (jmx != null) {
                float f2 = this.A00;
                int i3 = this.A03;
                CanvasOverlayCropViewFragment canvasOverlayCropViewFragment = jmx.A00;
                CallerContext callerContext = CanvasOverlayCropViewFragment.A0J;
                Rect rect = canvasOverlayCropViewFragment.A0E;
                int i4 = (int) f2;
                int i5 = (int) f;
                rect.set(i4, i5, i3 + i4, i5 + i2);
                canvasOverlayCropViewFragment.A0C.A05(rect, canvasOverlayCropViewFragment.A00);
                Rect rect2 = canvasOverlayCropViewFragment.A03;
                if (rect2 != null) {
                    canvasOverlayCropViewFragment.A0C.A06(rect2, canvasOverlayCropViewFragment.A01);
                }
            }
        }
    }

    public final void A01(Uri uri, CallerContext callerContext, int i) {
        C24750yX.A0G(callerContext, 2);
        if (uri != null) {
            boolean zAreEqual = C24750yX.areEqual(MimeType.A05.toString(), ((C5VN) C273418w.A0D(this.A09)).A0B(uri));
            C53G c53g = new C53G(AbstractC22352AkD.A0G(this.A04));
            if (zAreEqual) {
                ((HTF) c53g).A08 = new C49272Fd(i, false);
            } else {
                ((HTF) c53g).A0A = new C194789Gs(i);
            }
            C53F c53fA0G = AbstractC22352AkD.A0G(c53g);
            InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T(uri);
            C37864HzB c37864HzB = this.A0A;
            AbstractC1286864n.A04(this, c37864HzB != null ? new AnonymousClass547(c37864HzB) : null, c53fA0G, interfaceC162197iLA0T, callerContext);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        int iA06 = C0DX.A06(1221829271);
        super.onSizeChanged(i, i2, i3, i4);
        if (i != 0) {
            z = i2 != 0;
        }
        this.A08 = z;
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        Bitmap bitmap = this.A07;
        if (bitmap != null) {
            A00(bitmap, fbUserSessionA0H, this.A06);
        }
        C0DX.A0C(1264960167, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CanvasOverlayCropDraweeView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CanvasOverlayCropDraweeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CanvasOverlayCropDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
