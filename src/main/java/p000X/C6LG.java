package p000X;

import android.net.Uri;

/* renamed from: X.6LG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6LG implements InterfaceC55794Rpn {
    public final C116265dO A00;

    public C6LG(C116265dO c116265dO) {
        this.A00 = c116265dO;
    }

    @Override // p000X.InterfaceC55794Rpn
    public boolean BVl(Uri uri, String str, String str2, long j, long j2) {
        C116325dU c116325dUA03 = this.A00.A03();
        if (c116325dUA03 != null) {
            return c116325dUA03.BVm(str, j, j2);
        }
        return false;
    }

    @Override // p000X.InterfaceC55794Rpn
    public void D3J(String str, String str2) {
    }
}
