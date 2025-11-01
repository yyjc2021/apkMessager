package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.RawEditableTextListener;
import com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a.RawTextInputView;

/* renamed from: X.KHd */
/* loaded from: classes8.dex */
public final class C42685KHd implements InterfaceC44351KvE {
    public final /* synthetic */ RawTextInputView A00;

    public C42685KHd(RawTextInputView rawTextInputView) {
        this.A00 = rawTextInputView;
    }

    @Override // p000X.InterfaceC44351KvE
    public void CHW(CharSequence charSequence) {
        K4H k4h = this.A00.A01;
        if (k4h != null) {
            String string = charSequence.toString();
            C24750yX.A0G(string, 0);
            RawEditableTextListener rawEditableTextListener = k4h.A00;
            if (rawEditableTextListener != null) {
                rawEditableTextListener.onTextChanged(string);
            }
        }
    }
}
