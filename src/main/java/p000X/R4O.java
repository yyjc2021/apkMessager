package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class R4O implements InterfaceC55906Rs8 {
    public final /* synthetic */ C200579f6 A00;

    public R4O(C200579f6 c200579f6) {
        this.A00 = c200579f6;
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CJx(PickerConfiguration pickerConfiguration, String str) {
        Iterator it = this.A00.A05.iterator();
        while (it.hasNext()) {
            ((InterfaceC55906Rs8) it.next()).CJx(pickerConfiguration, str);
        }
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CJy() {
        Iterator it = this.A00.A05.iterator();
        while (it.hasNext()) {
            ((InterfaceC55906Rs8) it.next()).CJy();
        }
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CJz(int i) {
        Iterator it = this.A00.A05.iterator();
        while (it.hasNext()) {
            ((InterfaceC55906Rs8) it.next()).CJz(i);
        }
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CK1() {
        Iterator it = this.A00.A05.iterator();
        while (it.hasNext()) {
            ((InterfaceC55906Rs8) it.next()).CK1();
        }
    }
}
