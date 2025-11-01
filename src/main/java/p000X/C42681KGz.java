package p000X;

import android.content.Context;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.KGz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42681KGz implements InterfaceC44466Kx8 {
    public JSu A00 = new JSu();
    public final KH0 A01 = (KH0) AbstractC272018e.A05(115196);

    @Override // p000X.InterfaceC44466Kx8
    public J5I AVl() {
        Integer num = C0RG.A01;
        J5I j5i = new J5I();
        j5i.A00 = C0RG.A00;
        j5i.A02 = num;
        j5i.A01 = num;
        j5i.A03 = num;
        return j5i;
    }

    @Override // p000X.InterfaceC44466Kx8
    public void DAc(Context context, JYO jyo, boolean z) {
        KH0 kh0 = this.A01;
        JSu jSu = this.A00;
        kh0.A00 = jSu;
        if (jSu.A00 == 0) {
            int iOrdinal = kh0.A01.ordinal();
            int i = C01942._name_removed__res_0x7f1f051c;
            if (iOrdinal != 0) {
                i = 0;
            }
            jSu.A00 = i;
        }
        kh0.DAc(context, jyo, z);
    }
}
