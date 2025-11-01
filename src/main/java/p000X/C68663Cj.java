package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: X.3Cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C68663Cj {
    public Context A00;
    public AbstractC26202CYj A01;
    public InterfaceC30141EAb A02;
    public EAN A03;
    public C60002nv A04;
    public InterfaceC12750aj A05;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A00() throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        Integer num;
        Context context = this.A00;
        AbstractC26202CYj abstractC26202CYj = this.A01;
        C60002nv c60002nv = this.A04;
        String strA00 = abstractC26202CYj.A00();
        if (AbstractC138836eq.A00(context, strA00)) {
            num = C0RG.A0N;
        } else if (c60002nv == null) {
            num = C0RG.A00;
        } else {
            C60152oA c60152oAA00 = c60002nv.A00();
            if (!c60152oAA00.A06) {
                num = C0RG.A15;
            } else if (c60152oAA00.A05) {
                C60052o0 c60052o0 = c60002nv.A03;
                C60142o9 c60142o9 = c60002nv.A00().A01;
                if (c60142o9 == null || !c60142o9.A05 || !c60142o9.A04.contains(EnumC60132o8.INSTALL)) {
                    try {
                        packageInfo = c60052o0.A00.getPackageInfo(strA00, 0);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    boolean z = packageInfo != null && packageInfo.versionCode == 1;
                    if (z) {
                        num = C0RG.A01;
                    }
                }
            } else {
                C60142o9 c60142o92 = c60152oAA00.A01;
                if (c60142o92 == null || !c60142o92.A05) {
                    num = C0RG.A0u;
                } else {
                    C60112o6 c60112o6 = c60152oAA00.A00;
                    num = (c60112o6 == null || !c60112o6.A07) ? C0RG.A0j : C0RG.A0C;
                }
            }
        }
        Integer num2 = C0RG.A01;
        return num != num2 ? num : c60002nv == null ? C0RG.A00 : (!c60002nv.A01(19) || ((C50d) this.A05.get()).A02) ? C0RG.A0Y : num2;
    }
}
