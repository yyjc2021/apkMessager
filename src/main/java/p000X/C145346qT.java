package p000X;

import java.util.HashSet;

/* renamed from: X.6qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145346qT {
    public final C125235ux A00 = (C125235ux) C272118f.A01(115504);

    /* JADX WARN: Removed duplicated region for block: B:18:0x000f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(InterfaceC164907mx interfaceC164907mx) {
        HashSet hashSet;
        C125235ux c125235ux = this.A00;
        synchronized (c125235ux) {
            if (interfaceC164907mx == null) {
                C24750yX.A0F(interfaceC164907mx);
                C24750yX.A0G(interfaceC164907mx, 0);
                hashSet = c125235ux.A00;
                synchronized (hashSet) {
                    hashSet.add(interfaceC164907mx);
                }
            } else {
                C24750yX.A0G(interfaceC164907mx, 0);
                hashSet = c125235ux.A00;
                synchronized (hashSet) {
                }
            }
        }
    }
}
