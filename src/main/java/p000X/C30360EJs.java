package p000X;

import android.view.MotionEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONException;

/* renamed from: X.EJs */
/* loaded from: classes7.dex */
public final class C30360EJs implements InterfaceC30146EAg {

    /* renamed from: $t */
    public final int f1672$t;
    public final Object A00;

    @NeverInline
    public C30360EJs(Object obj, int i) {
        this.f1672$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC30146EAg
    public void Buc() {
        FhG fhG;
        switch (this.f1672$t) {
            case 0:
                ViewModel viewModel = (ViewModel) ((B3Z) this.A00).A05.getValue();
                AbstractC42681u7.A02(null, null, new C22436Ala(viewModel, null, 17), ViewModelKt.getViewModelScope(viewModel), 3);
                return;
            case 1:
                ((C35022GjF) this.A00).A01.A02(C0RG.A01);
                return;
            case 2:
                fhG = ((EW9) this.A00).A0A;
                break;
            case 3:
                fhG = ((EGJ) this.A00).A0c;
                break;
            case 4:
            default:
                fhG = ((EW8) this.A00).A03;
                break;
            case 5:
                fhG = ((EW7) this.A00).A04;
                break;
        }
        if (fhG != null) {
            MontageViewerFragment.A0h((MontageViewerFragment) ((EHS) fhG).A00, false);
        }
    }

    @Override // p000X.InterfaceC30146EAg
    public void CMJ() {
        FhG fhG;
        switch (this.f1672$t) {
            case 0:
                ViewModel viewModel = (ViewModel) ((B3Z) this.A00).A05.getValue();
                AbstractC42681u7.A02(null, null, new C22436Ala(viewModel, null, 19), ViewModelKt.getViewModelScope(viewModel), 3);
                return;
            case 1:
                ((C35022GjF) this.A00).A01.A00();
                return;
            case 2:
                fhG = ((EW9) this.A00).A0A;
                break;
            case 3:
                fhG = ((EGJ) this.A00).A0c;
                break;
            case 4:
            default:
                fhG = ((EW8) this.A00).A03;
                break;
            case 5:
                fhG = ((EW7) this.A00).A04;
                break;
        }
        if (fhG != null) {
            MontageViewerFragment.A0h((MontageViewerFragment) ((EHS) fhG).A00, true);
        }
    }

    @Override // p000X.InterfaceC30146EAg
    public void CaW() {
        switch (this.f1672$t) {
            case 0:
                ((C23127Axe) ((B3Z) this.A00).A05.getValue()).A00();
                break;
            case 1:
                C34107G5o c34107G5o = ((C35022GjF) this.A00).A02;
                c34107G5o.A02 = false;
                C34107G5o.A00(c34107G5o);
                break;
            case 2:
                EW9 ew9 = (EW9) this.A00;
                MontageViewerFragment montageViewerFragment = ew9.A08;
                if (montageViewerFragment != null && !montageViewerFragment.A1T()) {
                    ew9.A1Y(EW9.A02(ew9));
                }
                EW9.A05(ew9);
                break;
            case 3:
                EGJ egj = (EGJ) this.A00;
                ECG.A0V(egj).A00("long_press_end");
                egj.A0W.A06(false);
                EGJ.A0n(egj);
                EGJ.A0m(egj);
                break;
            case 4:
                F1Z f1z = (F1Z) this.A00;
                AbstractC22359AkK.A1O(f1z);
                F1Z.A04(f1z);
                break;
            case 5:
                EW7 ew7 = (EW7) this.A00;
                MontageViewerFragment montageViewerFragment2 = ew7.A01;
                if (montageViewerFragment2 != null && !montageViewerFragment2.A1T()) {
                    ew7.A1Z(EW7.A01(ew7));
                }
                EW7.A04(ew7);
                break;
            default:
                EW8 ew8 = (EW8) this.A00;
                MontageViewerFragment montageViewerFragment3 = ew8.A02;
                if (montageViewerFragment3 == null || !montageViewerFragment3.A1T()) {
                    AbstractC22359AkK.A1O(ew8);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC30146EAg
    public void CaY(MotionEvent motionEvent) throws JSONException {
        switch (this.f1672$t) {
            case 1:
                C35022GjF c35022GjF = (C35022GjF) this.A00;
                if (c35022GjF.A03.A00.onTouchEvent(motionEvent)) {
                    GDI gdi = c35022GjF.A01;
                    Integer num = C0RG.A00;
                    gdi.A01(null, num, num, "swipe_up");
                    break;
                }
                break;
            case 3:
                EGJ egj = (EGJ) this.A00;
                boolean zA1X = C18N.A1X(egj.A23, 72340842836662219L);
                if (zA1X) {
                    egj.A0h.A02(motionEvent);
                }
                MontageViewerFragment montageViewerFragment = egj.A0V;
                if (montageViewerFragment == null || !montageViewerFragment.A0V.A06()) {
                    if (egj.A0T != null) {
                        AbstractC34186GBk abstractC34186GBkA0A = EGJ.A0A(egj);
                        if (abstractC34186GBkA0A instanceof EI4) {
                            C43961wV c43961wV = ((EI4) abstractC34186GBkA0A).A03;
                            if (c43961wV.A06()) {
                                c43961wV.A01().dispatchTouchEvent(motionEvent);
                            }
                        }
                    }
                    if (!zA1X) {
                        egj.A0h.A02(motionEvent);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.InterfaceC30146EAg
    public void Cai() {
        switch (this.f1672$t) {
            case 0:
                ((C23127Axe) ((B3Z) this.A00).A05.getValue()).A01();
                break;
            case 1:
                C34107G5o c34107G5o = ((C35022GjF) this.A00).A02;
                c34107G5o.A02 = true;
                C34107G5o.A00(c34107G5o);
                break;
            case 2:
                EW9 ew9 = (EW9) this.A00;
                ew9.A0I = "long_press";
                ew9.A1X();
                EW9.A05(ew9);
                break;
            case 3:
                EGJ egj = (EGJ) this.A00;
                egj.A0W.A06(true);
                ECG.A0V(egj).A00("long_press_start");
                EGJ.A0n(egj);
                EGJ.A0m(egj);
                break;
            case 4:
                F1Z f1z = (F1Z) this.A00;
                f1z.A1e();
                F1Z.A04(f1z);
                break;
            case 5:
                EW7 ew7 = (EW7) this.A00;
                ew7.A1Y();
                EW7.A04(ew7);
                break;
            default:
                ((EW8) this.A00).A1e();
                break;
        }
    }
}
