package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function3;

/* loaded from: classes8.dex */
public final class K3P implements InterfaceC44628Kzm {
    public final Boolean A00;
    public final String A01;
    public final boolean A02;
    public final Function3 A03;

    @NeverInline
    public K3P(Boolean bool, String str, Function3 function3, boolean z) {
        this.A02 = z;
        this.A01 = str;
        this.A00 = bool;
        this.A03 = function3;
    }

    @Override // p000X.InterfaceC44628Kzm
    public void ASV(Context context, C118825ig c118825ig, Integer num) {
        J8M j8m;
        String str;
        C24750yX.A0G(context, 0);
        boolean z = false;
        if (this.A02 && (str = this.A01) != null && C18O.A1Y(this.A00, false)) {
            InterfaceC44569Kyp interfaceC44569Kyp = C36687Hba.A01;
            if (C24750yX.areEqual(interfaceC44569Kyp != null ? interfaceC44569Kyp.BC8() : null, str)) {
                z = true;
            }
        }
        this.A03.invoke(context, c118825ig, num);
        if (!z || (j8m = C36687Hba.A00) == null) {
            return;
        }
        j8m.A01();
    }
}
