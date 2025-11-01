package com.meta.metaai.imagine.creation.impl.data;

import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0WC;
import p000X.C40957JZm;
import p000X.C43307Kcp;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.J15;
import p000X.J9P;

/* renamed from: com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository$generateImagesForTopic$$inlined$map$1$2 */
/* loaded from: classes8.dex */
public final class C0505x9e95c59e implements InterfaceC17470kT {
    public final /* synthetic */ ImagineGenerationImageRepository A00;
    public final /* synthetic */ InterfaceC17470kT A01;
    public final /* synthetic */ boolean A02;

    public C0505x9e95c59e(ImagineGenerationImageRepository imagineGenerationImageRepository, InterfaceC17470kT interfaceC17470kT, boolean z) {
        this.A01 = interfaceC17470kT;
        this.A00 = imagineGenerationImageRepository;
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        Object value;
        if (C43307Kcp.A01(44, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 44);
            }
        }
        Object obj2 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            InterfaceC17470kT interfaceC17470kT = this.A01;
            C03R c03r = (C03R) obj;
            C40957JZm c40957JZm = (C40957JZm) c03r.first;
            J15 j15 = (J15) c03r.second;
            C0WC c0wc = this.A00.A0C;
            do {
                value = c0wc.getValue();
            } while (!c0wc.AH4(value, ImagineGenerationImageRepository.A02(c40957JZm, (J9P) value, j15, this.A02)));
            C0Es c0Es = C0Es.A00;
            c43307Kcp.A00 = 1;
            if (interfaceC17470kT.emit(c0Es, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }
}
