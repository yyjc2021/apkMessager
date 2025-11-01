package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130276Ba implements InterfaceC163217k5 {
    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        int i;
        C24750yX.A0G(interfaceC164647mX, 0);
        C1296068l c1296068l = C1296068l.A00;
        C6EC c6ec = (C6EC) interfaceC164647mX.B09(c1296068l);
        if (c6ec == null || ((i = c6ec.A00) <= 0 && !c6ec.A04)) {
            return interfaceC164647mX;
        }
        boolean z = c6ec.A04;
        return interfaceC164647mX.A6k(c1296068l, new C6EC(c6ec.A02, c6ec.A03, i, c6ec.A01, z));
    }
}
