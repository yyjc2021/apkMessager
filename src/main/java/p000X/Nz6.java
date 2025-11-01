package p000X;

import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.views.loading.QuicksilverCardlessLoadingView;
import com.facebook.quicksilver.views.loading.progress.CircularProgressView;
import com.facebook.resources.p103ui.FbCheckBox;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class Nz6 implements OZ1 {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public NH0 A03;
    public InterfaceC50477OUo A04;

    @Override // p000X.OZ1
    public View BNo() {
        return (View) this.A04;
    }

    @Override // p000X.OZ1
    public void BSW(boolean z) {
        QuicksilverCardlessLoadingView quicksilverCardlessLoadingView = (QuicksilverCardlessLoadingView) this.A04;
        if (!z) {
            quicksilverCardlessLoadingView.A00.setVisibility(8);
            return;
        }
        C41880Jr0 c41880Jr0 = (C41880Jr0) ECG.A0t(quicksilverCardlessLoadingView.A07);
        View view = quicksilverCardlessLoadingView.A00;
        C49781Nyk c49781Nyk = new C49781Nyk(quicksilverCardlessLoadingView, 3);
        C24750yX.A0G(view, 0);
        view.animate().translationY(c41880Jr0.A00).setInterpolator(c41880Jr0.A01).setListener(new C39075Ifm(view, c49781Nyk, 3));
    }

    @Override // p000X.OZ1
    public void By5() {
    }

    @Override // p000X.OZ1
    public void C7J() {
        reset();
    }

    @Override // p000X.OZ1
    public void C7N() {
        ((QuicksilverCardlessLoadingView) this.A04).A0B.A01();
    }

    @Override // p000X.OZ1
    public void Cwt(InterfaceC50540OXo interfaceC50540OXo) {
        ((QuicksilverCardlessLoadingView) this.A04).A09 = interfaceC50540OXo;
    }

    @Override // p000X.OZ1
    public void CzW(boolean z) {
        ((QuicksilverCardlessLoadingView) this.A04).A0C.setChecked(z);
    }

    @Override // p000X.OZ1
    public void D0x(int i) {
        this.A04.setProgress(i);
    }

    @Override // p000X.OZ1
    public void D18(int i) {
        ((QuicksilverCardlessLoadingView) this.A04).A0B.A05.A04 = i;
    }

    @Override // p000X.OZ1
    public void D3e(boolean z, boolean z2) {
        QuicksilverCardlessLoadingView quicksilverCardlessLoadingView = (QuicksilverCardlessLoadingView) this.A04;
        if (!z2) {
            quicksilverCardlessLoadingView.A0B.A05.setVisibility(z ? 0 : 4);
            quicksilverCardlessLoadingView.A0B.A06.setVisibility(z ? 0 : 4);
            return;
        }
        C0M4 c0m4 = quicksilverCardlessLoadingView.A07;
        Preconditions.checkNotNull(c0m4);
        c0m4.get();
        C27804D5e c27804D5e = quicksilverCardlessLoadingView.A0B;
        CircularProgressView circularProgressView = c27804D5e.A05;
        if (z) {
            C41880Jr0.A00(circularProgressView, null);
            C0M4 c0m42 = quicksilverCardlessLoadingView.A07;
            Preconditions.checkNotNull(c0m42);
            c0m42.get();
            C41880Jr0.A00(c27804D5e.A06, null);
            return;
        }
        C41880Jr0.A01(circularProgressView, null);
        C0M4 c0m43 = quicksilverCardlessLoadingView.A07;
        Preconditions.checkNotNull(c0m43);
        c0m43.get();
        C41880Jr0.A01(c27804D5e.A06, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    @Override // p000X.OZ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void reset() {
        String str;
        String str2;
        FbCheckBox fbCheckBox;
        int i;
        String str3;
        C48215Mw4 c48215Mw4 = this.A03.A09;
        if (c48215Mw4 != null) {
            String str4 = c48215Mw4.A0i;
            if (!Platform.stringIsNullOrEmpty(str4)) {
                ((QuicksilverCardlessLoadingView) this.A04).A0B.A03(C0C4.A04(str4));
            }
        }
        InterfaceC50477OUo interfaceC50477OUo = this.A04;
        if (c48215Mw4 == null || (str = c48215Mw4.A0m) == null) {
            str = "";
        }
        ((QuicksilverCardlessLoadingView) interfaceC50477OUo).A0B.A03.setText(str);
        if (c48215Mw4 == null || (str2 = c48215Mw4.A0l) == null) {
            str2 = "";
        }
        QuicksilverCardlessLoadingView quicksilverCardlessLoadingView = (QuicksilverCardlessLoadingView) interfaceC50477OUo;
        quicksilverCardlessLoadingView.A06.setText(str2);
        if (c48215Mw4 != null) {
            String str5 = c48215Mw4.A0c;
            String str6 = c48215Mw4.A0d;
            if (!Platform.stringIsNullOrEmpty(str6)) {
                TextView textView = quicksilverCardlessLoadingView.A04;
                textView.setText(str5);
                textView.setTextSize(18.0f);
                View view = quicksilverCardlessLoadingView.A01;
                view.setOnClickListener(new ViewOnClickListenerC48798NbB(str6, quicksilverCardlessLoadingView, 4));
                view.setContentDescription(str5);
                textView.setVisibility(0);
                view.setVisibility(0);
            }
            quicksilverCardlessLoadingView.A05.setText(quicksilverCardlessLoadingView.getContext().getString(c48215Mw4.A07));
            if (c48215Mw4.A0l == null || (str3 = c48215Mw4.A0j) == null) {
                fbCheckBox = quicksilverCardlessLoadingView.A0C;
                i = 8;
            } else {
                fbCheckBox = quicksilverCardlessLoadingView.A0C;
                fbCheckBox.setText(str3);
                i = 0;
            }
        }
        fbCheckBox.setVisibility(i);
        quicksilverCardlessLoadingView.A0A = ((MRJ) this.A02.get()).A01.A0G;
        View view2 = quicksilverCardlessLoadingView.A00;
        quicksilverCardlessLoadingView.A00 = quicksilverCardlessLoadingView.A02;
        quicksilverCardlessLoadingView.A0B.A00();
        if (view2 != quicksilverCardlessLoadingView.A00) {
            view2.setVisibility(8);
        }
        quicksilverCardlessLoadingView.A00.setVisibility(0);
        if (C48290Myh.A00(this.A01)) {
            return;
        }
        quicksilverCardlessLoadingView.A00.setVisibility(8);
    }
}
