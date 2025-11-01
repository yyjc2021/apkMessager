package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Objects;

/* renamed from: X.6Hx */
/* loaded from: classes4.dex */
public final class C6Hx implements CallerContextable {
    public static final CallerContext A0A = CallerContext.A06(C6Hx.class);
    public static final String __redex_internal_original_name = "MediaPreviewDialogManager";
    public Dialog A04;
    public ImageView A05;
    public C2CD A07;
    public boolean A08;
    public final int A09;
    public C53F A06 = C53F.A0P;
    public int A02 = -1;
    public int A01 = 0;
    public float A00 = -1.0f;
    public int A03 = 0;

    public C6Hx(int i) {
        this.A09 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, InterfaceC163537kc interfaceC163537kc, C2CD c2cd, C6Hx c6Hx) {
        int i;
        int i2;
        float f;
        int i3;
        if (c6Hx.A04 == null) {
            c6Hx.A05 = (ImageView) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e03df, (ViewGroup) null);
            C53G c53gA00 = C53T.A00(C53F.A0P);
            c53gA00.A01(InterfaceC84623wX.A05);
            Matrix matrix = C111655Li.A03;
            c53gA00.A07(new Hz7(context.getDrawable(C01903.blue_spinner_clockwise), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
            c53gA00.A0J = true;
            c6Hx.A06 = new C53F(c53gA00);
            Dialog dialog = new Dialog(context);
            c6Hx.A04 = dialog;
            dialog.requestWindowFeature(1);
            c6Hx.A04.setCanceledOnTouchOutside(false);
            c6Hx.A04.setOnDismissListener(new DialogInterfaceOnDismissListenerC42102JvV(c6Hx, 3));
            c6Hx.A04.setOnCancelListener(new DialogInterfaceOnCancelListenerC42076Jv4(c6Hx, 3));
            Window window = c6Hx.A04.getWindow();
            window.setContentView(c6Hx.A05);
            window.addFlags(32);
            Drawable drawable = context.getDrawable(C01903.media_preview_dialog_background);
            int iA00 = c6Hx.A01;
            if (iA00 != 0) {
                drawable.setColorFilter(iA00, PorterDuff.Mode.SRC_IN);
                window.setBackgroundDrawable(drawable);
                f = c6Hx.A00;
                if (f != -1.0f) {
                    window.setDimAmount(f);
                }
                i3 = c6Hx.A02;
                if (i3 != -1) {
                    window.setGravity(i3);
                }
                if (c6Hx.A03 != 0) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.y = c6Hx.A03;
                    window.setAttributes(attributes);
                }
                c6Hx.A08 = false;
                AbstractC156037Tp.A00(c6Hx.A04);
            } else {
                if (AbstractC41929Jru.A03(context)) {
                    iA00 = C41601rw.A02.A00(context);
                    drawable.setColorFilter(iA00, PorterDuff.Mode.SRC_IN);
                }
                window.setBackgroundDrawable(drawable);
                f = c6Hx.A00;
                if (f != -1.0f) {
                }
                i3 = c6Hx.A02;
                if (i3 != -1) {
                }
                if (c6Hx.A03 != 0) {
                }
                c6Hx.A08 = false;
                AbstractC156037Tp.A00(c6Hx.A04);
            }
        }
        Dialog dialog2 = c6Hx.A04;
        if (dialog2 == null || !dialog2.isShowing()) {
            c6Hx.A04.show();
        }
        if (Objects.equal(c6Hx.A07, c2cd)) {
            return;
        }
        c6Hx.A07 = c2cd;
        A01(c6Hx);
        InterfaceC162197iL interfaceC162197iLA01 = C53Y.A01(c2cd);
        C53F c53f = c6Hx.A06;
        if (interfaceC163537kc != null) {
            C53G c53g = new C53G(c53f);
            c53g.A0G = C54K.A00(interfaceC163537kc);
            c53f = new C53F(c53g);
        }
        CallerContext callerContext = A0A;
        AbstractC1286864n.A03(c6Hx.A05, new AnonymousClass547(new C37867HzF(c2cd, c6Hx)), c53f, interfaceC162197iLA01, callerContext);
        C78303kQ c78303kQ = c2cd.A09;
        if (c78303kQ != null) {
            i = c78303kQ.A03;
            i2 = c78303kQ.A02;
        } else {
            i = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            i2 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        A02(c6Hx, i, i2);
    }

    public static void A01(C6Hx c6Hx) {
        ImageView imageView = c6Hx.A05;
        if (imageView == null || imageView.getDrawable() == null) {
            return;
        }
        Object drawable = c6Hx.A05.getDrawable();
        if (drawable instanceof C7n7) {
            Object objAXc = ((C7n7) drawable).AXc();
            if (objAXc instanceof Animatable) {
                ((Animatable) objAXc).stop();
            }
        }
    }

    public static void A02(C6Hx c6Hx, int i, int i2) {
        if (c6Hx.A08 || i <= 0 || i2 <= 0) {
            return;
        }
        c6Hx.A08 = true;
        float f = (i * 1.0f) / i2;
        int i3 = (int) (Resources.getSystem().getDisplayMetrics().heightPixels * 0.75f);
        int i4 = c6Hx.A09;
        Window window = c6Hx.A04.getWindow();
        if (window != null) {
            float f2 = i3 * f;
            float f3 = i4;
            if (f2 > f3) {
                window.setLayout(i4, (int) (f3 / f));
            } else {
                window.setLayout((int) f2, i3);
            }
        }
    }

    public void A03() {
        Dialog dialog = this.A04;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.A04.dismiss();
    }
}
