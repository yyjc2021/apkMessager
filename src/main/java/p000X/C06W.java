package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.06W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C06W {
    public static C06W A02;
    public boolean A00;
    public final List A01 = new ArrayList();

    public final void A00(InterfaceC09490Kz interfaceC09490Kz) {
        C24750yX.A0G(interfaceC09490Kz, 0);
        List list = this.A01;
        synchronized (list) {
            list.add(interfaceC09490Kz);
        }
    }
}
