package p000X;

import android.graphics.drawable.ColorDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes5.dex */
public final class AE1 implements InterfaceC22170Agy {
    public static final CallerContext A04 = CallerContext.A0B("BlurredVideoRequestAuthorizationBuilder");
    public FbUserSession A00;
    public C1GB A01;
    public C41681s6 A02;
    public C9HB A03;

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACX() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACi() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACn(C8W2 c8w2, C8W1 c8w1, C8W3[] c8w3Arr, boolean[] zArr, boolean z, boolean z2) {
        int iOrdinal;
        if (c8w1 == null || (iOrdinal = c8w1.ordinal()) == -1) {
            return null;
        }
        if (iOrdinal != 4) {
            return this.A01;
        }
        C9HB c9hb = this.A03;
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(c9hb.A04, null);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A0A = new BPD(16, 1.0f, 16777215);
        c53gA0E.A07(new ColorDrawable(-16777216));
        C53F c53f = new C53F(c53gA0E);
        C53E c53eA06 = C53C.A06(this.A02);
        c53eA06.A2S(interfaceC162197iLA02);
        c53eA06.A2R(c53f);
        c53eA06.A2T(A04);
        c53eA06.A2O(c9hb.A00);
        return AbstractC165617oR.A0E(c53eA06);
    }
}
