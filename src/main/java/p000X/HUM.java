package p000X;

import android.animation.Animator;
import android.view.View;
import com.facebook.browser.lite.chrome.widgets.progressbar.BondiProgressBar;
import com.facebook.browser.lite.chrome.widgets.progressbar.BrowserLiteLEProgressBar;
import com.facebook.messaging.media.ephemeralmedia.viewer.gesture.EphemeralMediaViewerGestureContainer;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.orca.R;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.view.IdCaptureActivity;
import com.facebook.spherical.p110ui.SphericalGyroAnimationView;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes8.dex */
public final class HUM implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2122$t;
    public final Object A00;

    public HUM(Object obj, int i) {
        this.f2122$t = i;
        this.A00 = obj;
    }

    public static void A00(Animator animator, Object obj, int i) {
        animator.addListener(new HUM(obj, i));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2122$t) {
            case 2:
                InterfaceC44243KtP interfaceC44243KtP = ((C37305Hmx) this.A00).A05;
                if (interfaceC44243KtP != null) {
                    interfaceC44243KtP.C18();
                    break;
                }
                break;
            case 3:
                InterfaceC44244KtQ interfaceC44244KtQ = ((C37305Hmx) this.A00).A06;
                if (interfaceC44244KtQ != null) {
                    interfaceC44244KtQ.CUL();
                    break;
                }
                break;
            case 12:
                ((View) this.A00).setTag(R.id._name_removed__res_0x7f0b011c, null);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        BondiProgressBar bondiProgressBar;
        View view;
        C5MC c5mc;
        InterfaceC44339Kv0 interfaceC44339Kv0;
        Animator animator2;
        switch (this.f2122$t) {
            case 0:
                BondiProgressBar bondiProgressBar2 = (BondiProgressBar) this.A00;
                bondiProgressBar2.A03 = false;
                bondiProgressBar = bondiProgressBar2;
                AbstractC165627oS.A0I(bondiProgressBar).setDuration(100L).start();
                return;
            case 1:
                BrowserLiteLEProgressBar browserLiteLEProgressBar = (BrowserLiteLEProgressBar) this.A00;
                browserLiteLEProgressBar.A02 = false;
                bondiProgressBar = browserLiteLEProgressBar;
                AbstractC165627oS.A0I(bondiProgressBar).setDuration(100L).start();
                return;
            case 2:
                InterfaceC44243KtP interfaceC44243KtP = ((C37305Hmx) this.A00).A05;
                if (interfaceC44243KtP != null) {
                    interfaceC44243KtP.C18();
                    return;
                }
                return;
            case 3:
                InterfaceC44244KtQ interfaceC44244KtQ = ((C37305Hmx) this.A00).A06;
                if (interfaceC44244KtQ != null) {
                    interfaceC44244KtQ.CUL();
                    return;
                }
                return;
            case 4:
            case 5:
            case 14:
            case 18:
            case 21:
            default:
                return;
            case 6:
                view = ((KAX) this.A00).A05;
                view.setVisibility(4);
                return;
            case 7:
                view = ((KAX) this.A00).A09;
                view.setVisibility(4);
                return;
            case 8:
                C40628JLw c40628JLw = ((EphemeralMediaViewerGestureContainer) this.A00).A02;
                if (c40628JLw != null) {
                    C41958JsT c41958JsT = c40628JLw.A00;
                    C40629JLx c40629JLx = c41958JsT.A0I;
                    if (c40629JLx != null) {
                        c40629JLx.A00.A0z();
                    }
                    C0M4 c0m4 = c41958JsT.A0E;
                    if (c0m4.get() != null) {
                        ((JZT) c0m4.get()).A00();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                animator2 = (Animator) this.A00;
                C0ID.A00(animator2);
                return;
            case 10:
                C39201Ij5 c39201Ij5 = (C39201Ij5) this.A00;
                c39201Ij5.A02 = false;
                MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = c39201Ij5.A00;
                if (montageViewerReactionsComposerEmojiView != null && (c5mc = montageViewerReactionsComposerEmojiView.A00) != null) {
                    c5mc.stop();
                }
                G9c g9c = c39201Ij5.A01;
                if (g9c != null) {
                    g9c.A00();
                    return;
                }
                return;
            case 11:
            case 13:
                ((InterfaceC76573fZ) this.A00).Cue(1.0f).pause();
                return;
            case 12:
                ((View) this.A00).setTag(R.id._name_removed__res_0x7f0b011c, null);
                return;
            case 15:
                WeakReference weakReference = ((P4d) this.A00).A00;
                if (weakReference == null || (interfaceC44339Kv0 = (InterfaceC44339Kv0) weakReference.get()) == null) {
                    return;
                }
                R8C r8c = ((IdCaptureActivity) interfaceC44339Kv0).A03;
                if (r8c == null) {
                    C24750yX.A0O("presenter");
                    throw C0RU.createAndThrow();
                }
                r8c.A04 = CaptureState.CAPTURING_AUTOMATIC;
                R8C.A02(null, r8c, true);
                return;
            case 16:
                SphericalGyroAnimationView sphericalGyroAnimationView = (SphericalGyroAnimationView) this.A00;
                int i = SphericalGyroAnimationView.A0F;
                animator2 = sphericalGyroAnimationView.A00;
                if (animator2 == null) {
                    return;
                }
                C0ID.A00(animator2);
                return;
            case 17:
                if (this.A00 != null) {
                    int i2 = SphericalGyroAnimationView.A0F;
                    return;
                }
                return;
            case 19:
                ((AbstractC39259Ike) ((C39200Ij3) this.A00).A07).A00.A0z();
                return;
            case 20:
                ((C39200Ij3) this.A00).A00 = 0.0f;
                return;
            case 22:
                C37326Hnd c37326Hnd = (C37326Hnd) this.A00;
                c37326Hnd.A04 = c37326Hnd.A04 == 1.0f ? -1.0f : 1.0f;
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f2122$t) {
            case 14:
                ((C37232Hkw) this.A00).A08++;
                break;
            case 18:
            case 21:
                ((Animator) this.A00).setStartDelay(367L);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        View view;
        switch (this.f2122$t) {
            case 4:
                view = ((KAX) this.A00).A05;
                break;
            case 5:
                view = ((KAX) this.A00).A09;
                break;
            case 11:
            case 13:
                ((InterfaceC76573fZ) this.A00).Cue(0.0f);
                return;
            default:
                return;
        }
        view.setVisibility(0);
    }
}
