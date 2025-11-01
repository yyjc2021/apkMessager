package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.stickers.model.Sticker;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.6sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146246sF implements InterfaceC164747mh {
    public int A00;
    public int A01;
    public Dialog A02;
    public LottieAnimationView A03;
    public Integer A04;
    public String A05;
    public final int A06;
    public final C139276fd A07;

    public C146246sF(C139276fd c139276fd, int i) {
        C24750yX.A0G(c139276fd, 2);
        this.A06 = i;
        this.A07 = c139276fd;
    }

    @Override // p000X.InterfaceC164747mh
    public void ARn() {
        Dialog dialog = this.A02;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.A03;
        if (lottieAnimationView != null) {
            lottieAnimationView.A04();
        }
        Dialog dialog2 = this.A02;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
    }

    @Override // p000X.InterfaceC164747mh
    public void ARo(Context context, FbUserSession fbUserSession, Sticker sticker) {
        Dialog dialog;
        Window window;
        Window window2;
        Dialog dialog2;
        Window window3;
        Uri uriA06 = this.A07.A06(sticker);
        if (uriA06 != null) {
            String strA03 = C24750yX.A03(uriA06);
            if (this.A02 == null) {
                WindowManager.LayoutParams attributes = null;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) AbstractC07540Bh.A02(LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e03a8, (ViewGroup) null), R.id._name_removed__res_0x7f0b0d0b);
                this.A03 = lottieAnimationView;
                if (lottieAnimationView != null) {
                    lottieAnimationView.A01 = new K3D(sticker);
                }
                Dialog dialog3 = new Dialog(context);
                this.A02 = dialog3;
                dialog3.requestWindowFeature(1);
                dialog3.setCanceledOnTouchOutside(false);
                dialog3.setOnDismissListener(new DialogInterfaceOnDismissListenerC42102JvV(this, 2));
                dialog3.setOnCancelListener(new DialogInterfaceOnCancelListenerC42076Jv4(this, 2));
                Integer num = this.A04;
                if (num != null && (dialog2 = this.A02) != null && (window3 = dialog2.getWindow()) != null) {
                    window3.setGravity(num.intValue());
                }
                Dialog dialog4 = this.A02;
                if (dialog4 != null && (window2 = dialog4.getWindow()) != null) {
                    attributes = window2.getAttributes();
                }
                int i = this.A01;
                if (i != 0 && attributes != null) {
                    attributes.y = i;
                    Dialog dialog5 = this.A02;
                    if (dialog5 != null && (window = dialog5.getWindow()) != null) {
                        window.setAttributes(attributes);
                    }
                }
                Window window4 = dialog3.getWindow();
                if (window4 != null) {
                    window4.setContentView(this.A03);
                    window4.addFlags(32);
                    Drawable drawable = context.getDrawable(C01903.media_preview_dialog_background);
                    int i2 = this.A00;
                    if (i2 != 0 && drawable != null) {
                        drawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
                    }
                    window4.setBackgroundDrawable(drawable);
                    int i3 = this.A06;
                    window4.setLayout(i3, i3);
                }
                C5ET.A00(dialog3);
            }
            Dialog dialog6 = this.A02;
            if ((dialog6 == null || !dialog6.isShowing()) && (dialog = this.A02) != null) {
                dialog.show();
            }
            if (!C24750yX.areEqual(this.A05, strA03)) {
                this.A05 = strA03;
                LottieAnimationView lottieAnimationView2 = this.A03;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.A09(strA03);
                }
            }
            LottieAnimationView lottieAnimationView3 = this.A03;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.A05();
            }
        }
    }

    @Override // p000X.InterfaceC164747mh
    public void Cwa(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC164747mh
    public void CyT() {
        this.A04 = 48;
    }

    @Override // p000X.InterfaceC164747mh
    public void D6q() {
    }

    @Override // p000X.InterfaceC164747mh
    public void D6s() {
        this.A01 = MapboxConstants.ANIMATION_DURATION_SHORT;
    }
}
