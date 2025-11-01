package p000X;

import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118385hc implements InterfaceC162967jg {
    public static final C118385hc A00 = new C118385hc();

    @Override // p000X.InterfaceC162967jg
    public List AoV(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        ImagineMetadata imagineMetadata = (ImagineMetadata) interfaceC164647mX.B09(C118415hf.A00);
        if (imagineMetadata == null || !(interfaceC164647mX instanceof C5WZ)) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (imagineMetadata.A00.ordinal() == 2) {
            arrayListA0t.add(FNB.A0R);
        }
        return arrayListA0t;
    }
}
