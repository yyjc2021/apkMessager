package p000X;

import java.util.HashMap;

/* renamed from: X.KJr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42744KJr implements InterfaceC44375Kvd {
    public final /* synthetic */ C36709Hbx A00;
    public final /* synthetic */ InterfaceC44379Kvh A01;
    public final /* synthetic */ HashMap A02;
    public final /* synthetic */ HTZ[] A03;

    public C42744KJr(C36709Hbx c36709Hbx, InterfaceC44379Kvh interfaceC44379Kvh, HashMap map, HTZ[] htzArr) {
        this.A00 = c36709Hbx;
        this.A01 = interfaceC44379Kvh;
        this.A03 = htzArr;
        this.A02 = map;
    }

    @Override // p000X.InterfaceC44375Kvd
    public boolean DL2(HTZ htz) {
        if (this.A01.DEn(htz)) {
            this.A03[0] = htz;
        }
        if (htz.getId() != null) {
            this.A02.put(htz.getId(), AbstractC93734aB.A1C(htz));
        }
        return false;
    }
}
