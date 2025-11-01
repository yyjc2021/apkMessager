package p000X;

import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;

/* renamed from: X.6As, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130196As implements C68G {
    public static final C130196As A00 = new C130196As();
    public static final InterfaceC21907AcR A01 = C5WW.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C7AP c7apAYR;
        C24750yX.A0G(interfaceC165077nI, 1);
        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
        if (interfaceC113135SiB8u == null || (c7apAYR = interfaceC113135SiB8u.AYR()) == null) {
            return null;
        }
        boolean zA0C = c7apAYR.A0C("is_meta_ai_attributed");
        for (int count = interfaceC165077nI.getCount() - 1; -1 < count; count--) {
            InterfaceC113135Si interfaceC113135SiB8u2 = interfaceC165077nI.B8u(count);
            C7AP c7apAYR2 = interfaceC113135SiB8u2 != null ? interfaceC113135SiB8u2.AYR() : null;
            InterfaceC113135Si interfaceC113135SiB8u3 = interfaceC165077nI.B8u(count);
            C6HI c6hiAYS = interfaceC113135SiB8u3 != null ? interfaceC113135SiB8u3.AYS() : null;
            if ((c7apAYR2 != null && c7apAYR2.A0C("is_generated_by_meta_ai")) || (c6hiAYS != null && c6hiAYS.A0C("is_ai_generated"))) {
                if (i == count) {
                    return new AiForwardedMetadata(true, zA0C);
                }
                return new AiForwardedMetadata(false, zA0C);
            }
        }
        return new AiForwardedMetadata(false, zA0C);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
