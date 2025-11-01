package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.RawEditableTextListener;
import com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a.RawTextInputView;

/* loaded from: classes8.dex */
public final class K4H implements InterfaceC55793Rpm, InterfaceC44216Ksy {
    public RawEditableTextListener A00;
    public InterfaceC44215Ksx A01;
    public R3N A02;

    @Override // p000X.InterfaceC55793Rpm
    public void C35(String str, RawEditableTextListener rawEditableTextListener) {
        boolean zA0Q = C24750yX.A0Q(0, str, rawEditableTextListener);
        this.A00 = rawEditableTextListener;
        R3N r3n = this.A02;
        C43961wV c43961wV = r3n.A0H;
        ((RawTextInputView) c43961wV.A01()).A01 = r3n.A0C;
        RawTextInputView rawTextInputView = (RawTextInputView) c43961wV.A01();
        rawTextInputView.setText(str);
        rawTextInputView.setVisibility(0);
        rawTextInputView.setEnabled(zA0Q);
        rawTextInputView.setFocusable(zA0Q);
        rawTextInputView.setFocusableInTouchMode(zA0Q);
        AbstractC36438HSt.A1E(rawTextInputView);
        rawTextInputView.bringToFront();
        rawTextInputView.requestFocus();
        rawTextInputView.A02 = zA0Q;
        rawTextInputView.post(new RunnableC42907KQl(rawTextInputView));
    }

    @Override // p000X.InterfaceC44216Ksy
    public void C37(C40149J2n c40149J2n, InterfaceC44215Ksx interfaceC44215Ksx) {
        this.A01 = interfaceC44215Ksx;
        R3N r3n = this.A02;
        String str = c40149J2n.A00;
        if (str != null) {
            C41793Jng c41793Jng = r3n.A0D.A00;
            C273418w.A0E(c41793Jng.A0K).execute(new RunnableC43016KUq(c41793Jng, str));
        }
    }

    @Override // p000X.InterfaceC55793Rpm
    public void C41() {
        ((RawTextInputView) this.A02.A0H.A01()).A07();
    }
}
