package p000X;

import android.os.Vibrator;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.animation.AnimationUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.payments.p2p.p092ui.P2pPaymentMemoView;

/* renamed from: X.JyT */
/* loaded from: classes8.dex */
public final class C42148JyT implements TextWatcher {
    public int A00 = 36;
    public JOL A01;
    public String A02;
    public boolean A03;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        if (this.A03) {
            return;
        }
        int length = editable.length();
        int i = this.A00;
        JOL jol = this.A01;
        C24750yX.A0F(jol);
        if (length <= i) {
            P2pPaymentMemoView p2pPaymentMemoView = jol.A00;
            CallerContext callerContext = P2pPaymentMemoView.A0A;
            InterfaceC44530KyC interfaceC44530KyC = p2pPaymentMemoView.A04;
            if (interfaceC44530KyC != null) {
                p2pPaymentMemoView.A08.getText().toString();
                interfaceC44530KyC.CEZ();
                return;
            }
            return;
        }
        P2pPaymentMemoView p2pPaymentMemoView2 = jol.A00;
        CallerContext callerContext2 = P2pPaymentMemoView.A0A;
        p2pPaymentMemoView2.A08.startAnimation(AnimationUtils.loadAnimation(((J2J) p2pPaymentMemoView2.A02.get()).A00, R.anim._name_removed__res_0x7f010058));
        ((Vibrator) p2pPaymentMemoView2.A03.get()).vibrate(50L);
        this.A03 = true;
        editable.replace(0, editable.length(), this.A02);
        this.A03 = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        if (this.A03) {
            return;
        }
        this.A02 = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
