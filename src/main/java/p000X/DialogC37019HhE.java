package p000X;

import android.app.Dialog;
import android.content.Context;
import com.facebook.orca.R$style.C01942;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HhE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37019HhE extends Dialog {
    public final /* synthetic */ HYD A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ Function0 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC37019HhE(Context context, HYD hyd, InterfaceC44543KyP interfaceC44543KyP, Function0 function0) {
        super(context, C01942._name_removed__res_0x7f1f06ed);
        this.A01 = interfaceC44543KyP;
        this.A00 = hyd;
        this.A02 = function0;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        if (interfaceC44543KyP != null) {
            HYD hyd = this.A00;
            Function0 function0 = this.A02;
            try {
                AbstractC36766Hcw.A01(hyd.A02, (C118825ig) function0.invoke(), C44871L9k.A01, interfaceC44543KyP);
            } catch (Exception unused) {
            }
        }
    }
}
