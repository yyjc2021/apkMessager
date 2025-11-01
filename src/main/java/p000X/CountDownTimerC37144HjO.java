package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.smartcapture.logging.SelfieCaptureLoggingEvents;
import com.facebook.smartcapture.logging.SelfieCaptureStep;
import com.facebook.smartcapture.view.BaseSelfieCaptureActivity;
import com.facebook.smartcapture.view.SelfieTimeoutActivity;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.HjO */
/* loaded from: classes8.dex */
public final class CountDownTimerC37144HjO extends CountDownTimer {

    /* renamed from: $t */
    public final int f2199$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC37144HjO(Object obj, long j, int i) {
        super(j, 1000L);
        this.f2199$t = i;
        this.A00 = obj;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        switch (this.f2199$t) {
            case 0:
                IZ7 iz7 = (IZ7) this.A00;
                iz7.A05 = true;
                iz7.A00.cancel();
                View viewA04 = iz7.A04();
                if (viewA04 != null) {
                    viewA04.setVisibility(8);
                    FbTextView fbTextView = iz7.A04;
                    if (fbTextView != null) {
                        fbTextView.setVisibility(8);
                    }
                }
                JQB jqb = iz7.A01;
                IZN izn = jqb.A00;
                IZN.A00(((AbstractC41979JtA) izn).A04, jqb.A01.A01, izn);
                CaptureButton captureButton = izn.A0B;
                if (captureButton != null) {
                    captureButton.A04();
                    break;
                }
                break;
            case 1:
                C40766JRl c40766JRl = ((FXq) this.A00).A02;
                GPr gPr = c40766JRl.A02;
                InterfaceC36419HRz interfaceC36419HRz = c40766JRl.A01;
                FbUserSession fbUserSession = c40766JRl.A00;
                GPr.A01(fbUserSession, interfaceC36419HRz, gPr);
                Context context = gPr.A00;
                if (((C40531pn) ((C49W) AbstractC29061Hl.A04(context, fbUserSession, 65713))).A00 != 0) {
                    InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) AbstractC29061Hl.A04(context, fbUserSession, 65971);
                    String strA00 = ECE.A00(719);
                    C273418w.A0G(gPr.A04);
                    String strA0Z = AbstractC10760Rg.A0Z(strA00, interfaceC36419HRz instanceof EYC ? "suggestion" : "unset");
                    C24750yX.A0G(strA0Z, 0);
                    ((C8p4) AbstractC93754aD.A0l(67089)).A01(((C191188zH) interfaceC22288Aj8).A01, new AGJ(ImmutableMap.m424of((Object) "trigger", (Object) strA0Z), "PARTICIPANT_ADDED"), "PARTICIPANT_ADDED");
                    C273418w.A0G(gPr.A04);
                    ThreadKey threadKeyA00 = GFZ.A00(fbUserSession, interfaceC36419HRz);
                    if (ThreadKey.A0q(threadKeyA00)) {
                        String strValueOf = String.valueOf(threadKeyA00.A02);
                        C35281GpO c35281GpO = (C35281GpO) ((HRY) AbstractC29061Hl.A04(context, fbUserSession, 98474));
                        Number number = (Number) c35281GpO.A09.put(strValueOf, 3);
                        if (number == null || number.intValue() != 3) {
                            C35281GpO.A00(c35281GpO);
                        }
                        ((C8BY) AbstractC29061Hl.A04(context, fbUserSession, 66419)).A0l(strValueOf);
                        break;
                    }
                } else {
                    C78343kV.A03.A06(ECE.A00(377), ECE.A00(402), new Object[0]);
                    break;
                }
                break;
            case 2:
                R2L r2l = ((C52597Pq4) this.A00).A02;
                r2l.A0F.logEvent(SelfieCaptureLoggingEvents.SELFIE_TIMER_ELAPSED);
                R7L r7l = (R7L) r2l.A0O.get();
                if (r7l != null) {
                    r7l.A05();
                }
                C52801Ptc c52801Ptc = (C52801Ptc) r2l.A0R.get();
                if (c52801Ptc != null) {
                    c52801Ptc.A00();
                }
                Object obj = (InterfaceC55915RsI) r2l.A0P.get();
                if (obj != null) {
                    BaseSelfieCaptureActivity baseSelfieCaptureActivity = (BaseSelfieCaptureActivity) obj;
                    Intent intentA0E = C18N.A0E(baseSelfieCaptureActivity, SelfieTimeoutActivity.class);
                    intentA0E.putExtra(AbstractC50862Ofx.A00(286), baseSelfieCaptureActivity.A2e());
                    intentA0E.putExtra(AbstractC50862Ofx.A00(277), SelfieCaptureStep.CAPTURE);
                    baseSelfieCaptureActivity.A2h(intentA0E, SelfieCaptureStep.TIMEOUT);
                    break;
                }
                break;
            default:
                C23058AwG c23058AwG = (C23058AwG) this.A00;
                c23058AwG.A05.setText(C18N.A0x(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{0, 0}, 2)));
                c23058AwG.A0E = false;
                TextView textView = c23058AwG.A05;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "scaleX", 1.0f, 1.5f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "scaleY", 1.0f, 1.5f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.3f, 1.0f);
                ImageView imageView = c23058AwG.A01;
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 1.5f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 1.5f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.3f, 1.0f);
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                animatorSetA0Q.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                animatorSetA0Q.setDuration(1000L);
                animatorSetA0Q.setInterpolator(new BounceInterpolator());
                C0ID.A00(animatorSetA0Q);
                C26749Ciw c26749Ciw = c23058AwG.A07;
                if (c26749Ciw != null) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("game_mode", "LOSE");
                    c26749Ciw.A00.getParentFragmentManager().A1P("game_result", bundleA0G);
                    break;
                }
                break;
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) throws Resources.NotFoundException {
        TextView textView;
        String strValueOf;
        InterfaceC56044Rus interfaceC56044Rus;
        Object obj;
        switch (this.f2199$t) {
            case 0:
                int iA07 = (int) (AbstractC93734aB.A07(j) + 1);
                textView = ((IZ7) this.A00).A04;
                if (textView != null) {
                    strValueOf = String.valueOf(iA07);
                    break;
                } else {
                    return;
                }
            case 1:
                C40766JRl c40766JRl = ((FXq) this.A00).A02;
                GPr gPr = c40766JRl.A02;
                InterfaceC36419HRz interfaceC36419HRz = c40766JRl.A01;
                FbUserSession fbUserSession = c40766JRl.A00;
                HRY hry = (HRY) AbstractC29061Hl.A04(gPr.A00, fbUserSession, 98474);
                C273418w.A0G(gPr.A04);
                C35281GpO c35281GpO = (C35281GpO) hry;
                c35281GpO.A08.put(C18O.A0g(GFZ.A00(fbUserSession, interfaceC36419HRz)), Long.valueOf(j));
                C35281GpO.A00(c35281GpO);
                return;
            case 2:
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C52597Pq4 c52597Pq4 = (C52597Pq4) this.A00;
                long jA07 = AbstractC93734aB.A07(jElapsedRealtime - c52597Pq4.A00);
                long j2 = 25 - jA07;
                if (j2 < 0) {
                    j2 = 0;
                }
                int i = (int) j2;
                if (jA07 <= 5) {
                    interfaceC56044Rus = c52597Pq4.A03;
                    obj = C39027Iez.A00;
                } else {
                    long j3 = i;
                    interfaceC56044Rus = c52597Pq4.A03;
                    if (j3 <= 5) {
                        C39025Iex c39025Iex = new C39025Iex();
                        c39025Iex.A00 = i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj = c39025Iex;
                    } else {
                        obj = C39026Iey.A00;
                    }
                }
                C39024Iew c39024Iew = ((C42669KGn) interfaceC56044Rus).A00.A00;
                Interpolator interpolator = C39024Iew.A0N;
                textView = c39024Iew.A05;
                if (textView == null) {
                    C24750yX.A0O("subtitleView");
                    throw C0RU.createAndThrow();
                }
                if (obj.equals(C39027Iez.A00)) {
                    strValueOf = AbstractC36437HSs.A0S(textView).getString(2132032604);
                    break;
                } else if (obj.equals(C39026Iey.A00)) {
                    strValueOf = "";
                    break;
                } else {
                    if (!(obj instanceof C39025Iex)) {
                        throw C18N.A16();
                    }
                    strValueOf = AbstractC22360AkL.A0r(AbstractC36437HSs.A0S(textView), ((C39025Iex) obj).A00, R.plurals._name_removed__res_0x7f1200fb);
                    break;
                }
            default:
                long jA072 = AbstractC93734aB.A07(j);
                String strA0x = C18N.A0x(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jA072 / 60), Long.valueOf(jA072 % 60)}, 2));
                C23058AwG c23058AwG = (C23058AwG) this.A00;
                c23058AwG.A05.setText(strA0x);
                c23058AwG.A03.setVisibility(0);
                if (jA072 > 0) {
                    TextView textView2 = c23058AwG.A05;
                    List listA0w = C18O.A0w(textView2.getText().toString(), ":", 0);
                    if ((listA0w.size() == 2 ? (C18P.A03(AbstractC18180ln.A0e(C18N.A0w(listA0w, 0))) * 60) + C18P.A03(AbstractC18180ln.A0e(C18N.A0w(listA0w, 1))) : 0) % 5 == 0) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.5f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "scaleX", 1.0f, 1.15f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView2, "scaleY", 1.0f, 1.15f, 1.0f);
                        ImageView imageView = c23058AwG.A01;
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.5f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 1.15f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 1.15f, 1.0f);
                        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                        animatorSetA0Q.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                        animatorSetA0Q.setDuration(400L);
                        AbstractC36437HSs.A19(animatorSetA0Q);
                        C0ID.A00(animatorSetA0Q);
                        return;
                    }
                    return;
                }
                return;
        }
        textView.setText(strValueOf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC37144HjO(C23058AwG c23058AwG) {
        super(180000L, 1000L);
        this.f2199$t = 3;
        this.A00 = c23058AwG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC37144HjO(C52597Pq4 c52597Pq4) {
        super(25000L, 250L);
        this.f2199$t = 2;
        this.A00 = c52597Pq4;
    }
}
