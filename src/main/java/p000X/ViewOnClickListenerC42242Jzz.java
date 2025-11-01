package p000X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.ViewAnimator;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fig.listitem.FigListItem;
import com.facebook.video.subtitles.request.SubtitleDialog;
import com.google.common.base.Preconditions;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jzz */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42242Jzz implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2314$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public ViewOnClickListenerC42242Jzz(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f2314$t = i;
        this.A00 = obj5;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A04 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        C0X0 c0x0BH4;
        switch (this.f2314$t) {
            case 0:
                iA05 = C0DX.A05(-69161758);
                C41629Jkk.A00((JU5) this.A01, (C41629Jkk) this.A04, (C40207J4v) this.A00, (Function0) this.A03);
                i = 182345237;
                break;
            case 1:
                iA05 = C0DX.A05(1910104655);
                JRV jrv = (JRV) C37736Hvn.A07.get(view.getId());
                if (jrv != null) {
                    C37736Hvn c37736Hvn = (C37736Hvn) this.A00;
                    c37736Hvn.A02 = jrv.A02;
                    c37736Hvn.A04 = "category";
                    ((FigListItem) this.A03).A0K(jrv.A01);
                    TextView textView = (TextView) this.A02;
                    Preconditions.checkNotNull(textView);
                    textView.setHint(jrv.A00);
                    ViewAnimator viewAnimator = (ViewAnimator) this.A04;
                    viewAnimator.setDisplayedChild(viewAnimator.indexOfChild((View) this.A01));
                    textView.requestFocus();
                    Object objA0q = AbstractC36438HSt.A0q(view);
                    Preconditions.checkNotNull(objA0q);
                    ((InputMethodManager) objA0q).showSoftInput(textView, 1);
                    i = -187009416;
                    break;
                } else {
                    i = 1205805539;
                    break;
                }
            default:
                iA05 = C0DX.A05(-1364912586);
                CallerContext callerContext = K4W.A0B;
                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(C41681s6.A00((C41681s6) this.A00), FragmentActivity.class);
                if (fragmentActivity != null && (c0x0BH4 = fragmentActivity.BH4()) != null) {
                    K4W k4w = (K4W) this.A04;
                    C56522SCd c56522SCd = (C56522SCd) this.A02;
                    DialogInterfaceOnDismissListenerC42103JvW dialogInterfaceOnDismissListenerC42103JvW = new DialogInterfaceOnDismissListenerC42103JvW(k4w, 4);
                    KHM khm = new KHM((C41723JmT) this.A03);
                    JQI jqi = new JQI((FbUserSession) this.A01, k4w);
                    SubtitleDialog subtitleDialog = new SubtitleDialog();
                    subtitleDialog.A04 = c56522SCd;
                    subtitleDialog.A07 = khm;
                    subtitleDialog.A01 = dialogInterfaceOnDismissListenerC42103JvW;
                    subtitleDialog.A05 = jqi;
                    k4w.A0A = subtitleDialog;
                    subtitleDialog.A00 = 4;
                    subtitleDialog.A0x(c0x0BH4, null);
                    i = -2041486791;
                    break;
                } else {
                    i = 1314969291;
                    break;
                }
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
