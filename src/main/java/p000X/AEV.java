package p000X;

import android.view.View;
import com.facebook.messaging.model.messages.Message;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AEV implements InterfaceC187018r0 {
    public Message A00;
    public Map A01;

    @Override // p000X.InterfaceC187018r0
    public void CfV(View view, AbstractC48312Ay abstractC48312Ay) {
        throw AnonymousClass001.A0q("openDialogFragmentFromXMA not yet supported");
    }

    @Override // p000X.InterfaceC187018r0
    public boolean Ch1(View view, C209359xQ c209359xQ) {
        C24750yX.A0G(c209359xQ, 0);
        InterfaceC22006Ae3 interfaceC22006Ae3 = (InterfaceC22006Ae3) this.A01.get(c209359xQ.A02);
        return interfaceC22006Ae3 != null && interfaceC22006Ae3.Ch0(view, c209359xQ, this.A00);
    }
}
