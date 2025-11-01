package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;

/* renamed from: X.MrG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47965MrG {
    public final LEK A00;
    public final View A01;

    public C47965MrG(View view, Fragment fragment, HYD hyd, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, Integer num, Function0 function0) {
        InterfaceC50439OSs interfaceC50439OSs;
        boolean zA1Z = AbstractC22357AkI.A1Z(hyd);
        this.A01 = view;
        LEK lek = new LEK(fragment.requireActivity(), null, false);
        this.A00 = lek;
        if (num != null) {
            lek.A06(new C48947Ndr(num, zA1Z ? 1 : 0));
            interfaceC50439OSs = null;
        } else {
            interfaceC50439OSs = K3L.A00;
            lek.A06(interfaceC50439OSs);
        }
        lek.A08 = interfaceC50439OSs;
        LEH leh = lek.A0A;
        leh.A03(LEK.A03(lek.A09, interfaceC50439OSs), lek.isShowing());
        lek.setContentView(view);
        lek.setCancelable(zA1Z);
        leh.A0C = AnonymousClass001.A1S(interfaceC44543KyP);
        lek.setCanceledOnTouchOutside(interfaceC44543KyP2 != null);
        lek.A07 = new C48946Ndq(hyd, interfaceC44543KyP, interfaceC44543KyP2, interfaceC44543KyP3, function0);
    }
}
