package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H00 implements HQO {
    public final /* synthetic */ FEg A00;

    public H00(FEg fEg) {
        this.A00 = fEg;
    }

    @Override // p000X.HQO
    public /* bridge */ /* synthetic */ Object ANu(byte[] bArr, int i) {
        return C35839H4d.A00(C5R5.A00(bArr, i));
    }

    @Override // p000X.HQO
    public /* bridge */ /* synthetic */ boolean BXE(Object obj) {
        C35839H4d c35839H4d = (C35839H4d) obj;
        return (c35839H4d.syncToken == null && c35839H4d.errorCode == null) ? false : true;
    }

    @Override // p000X.HQO
    public /* bridge */ /* synthetic */ FYM CjP(Object obj) {
        String str;
        boolean z;
        C35839H4d c35839H4d = (C35839H4d) obj;
        String str2 = c35839H4d.syncToken;
        if (str2 != null) {
            str = null;
            z = true;
        } else {
            str = c35839H4d.errorCode;
            str2 = null;
            z = false;
        }
        FYM fym = new FYM();
        fym.A02 = z;
        fym.A01 = str2;
        fym.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fym;
    }
}
