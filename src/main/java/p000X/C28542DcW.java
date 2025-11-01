package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.DcW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28542DcW implements InterfaceC22081AfH {
    public String A00;
    public String A01;
    public String A02;

    @Override // p000X.InterfaceC22081AfH
    public InterfaceC55946Rsz Cjg() {
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A00;
        C24750yX.A0G(str, 1);
        BWQ bwq = new BWQ();
        bwq.A01 = str;
        bwq.A02 = str2;
        bwq.A00 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bwq;
    }
}
