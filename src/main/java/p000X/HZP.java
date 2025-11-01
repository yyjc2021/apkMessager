package p000X;

import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HZP implements InterfaceC44206Kso {
    public final /* synthetic */ UserKey A00;
    public final /* synthetic */ C36552HYf A01;
    public final /* synthetic */ Function0 A02;
    public final /* synthetic */ Function1 A03;

    public HZP(UserKey userKey, C36552HYf c36552HYf, Function0 function0, Function1 function1) {
        this.A01 = c36552HYf;
        this.A00 = userKey;
        this.A03 = function1;
        this.A02 = function0;
    }

    @Override // p000X.InterfaceC44206Kso
    public final void C7a(HZS hzs) {
        if (hzs != null) {
            this.A01.A00.put(this.A00, hzs);
            this.A03.invoke(hzs);
        } else {
            C78343kV.A03.A05(C36552HYf.__redex_internal_original_name, "Error getting profile palette: palette is null", C18N.A1Z());
            this.A02.invoke();
        }
    }
}
