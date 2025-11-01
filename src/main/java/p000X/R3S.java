package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.OnPickerItemSelectedListener;
import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;

/* loaded from: classes10.dex */
public final class R3S implements InterfaceC55904Rs6 {
    public OnPickerItemSelectedListener A00;
    public PickerConfiguration A01;
    public InterfaceC55906Rs8 A02;
    public String A03;

    public final void A00(int i) {
        OnPickerItemSelectedListener onPickerItemSelectedListener = this.A00;
        if (onPickerItemSelectedListener != null) {
            onPickerItemSelectedListener.onPickerItemSelected(i);
        }
        PickerConfiguration pickerConfiguration = this.A01;
        if (pickerConfiguration != null) {
            this.A01 = new PickerConfiguration(i, pickerConfiguration.mItems);
        }
    }

    @Override // p000X.InterfaceC55904Rs6
    public void CJx(PickerConfiguration pickerConfiguration, String str) {
        this.A01 = pickerConfiguration;
        this.A03 = str;
        InterfaceC55906Rs8 interfaceC55906Rs8 = this.A02;
        if (interfaceC55906Rs8 != null) {
            interfaceC55906Rs8.CJx(pickerConfiguration, str);
        }
    }

    @Override // p000X.InterfaceC55904Rs6
    public void CJy() {
        this.A00 = null;
        InterfaceC55906Rs8 interfaceC55906Rs8 = this.A02;
        if (interfaceC55906Rs8 != null) {
            interfaceC55906Rs8.CJy();
        }
    }

    @Override // p000X.InterfaceC55904Rs6
    public void CK0(String str, int i) {
        InterfaceC55906Rs8 interfaceC55906Rs8 = this.A02;
        if (interfaceC55906Rs8 != null) {
            interfaceC55906Rs8.CJz(i);
        }
        PickerConfiguration pickerConfiguration = this.A01;
        if (pickerConfiguration != null) {
            this.A01 = new PickerConfiguration(i, pickerConfiguration.mItems);
        }
    }

    @Override // p000X.InterfaceC55904Rs6
    public void CK2(OnPickerItemSelectedListener onPickerItemSelectedListener, String str) {
        this.A00 = onPickerItemSelectedListener;
        InterfaceC55906Rs8 interfaceC55906Rs8 = this.A02;
        if (interfaceC55906Rs8 != null) {
            interfaceC55906Rs8.CK1();
        }
        PickerConfiguration pickerConfiguration = this.A01;
        if (pickerConfiguration != null) {
            A00(pickerConfiguration.mSelectedIndex);
        }
    }
}
