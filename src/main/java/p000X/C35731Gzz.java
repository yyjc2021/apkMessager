package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Gzz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35731Gzz implements HQO {
    public final /* synthetic */ C5RD A00;

    public C35731Gzz(C5RD c5rd) {
        this.A00 = c5rd;
    }

    @Override // p000X.HQO
    public /* bridge */ /* synthetic */ Object ANu(byte[] bArr, int i) {
        return C35846H4k.A00(C5R5.A00(bArr, i));
    }

    @Override // p000X.HQO
    public /* bridge */ /* synthetic */ boolean BXE(Object obj) {
        C35846H4k c35846H4k = (C35846H4k) obj;
        return (c35846H4k.syncToken == null && c35846H4k.errorCode == null) ? false : true;
    }

    @Override // p000X.HQO
    public /* bridge */ /* synthetic */ FYM CjP(Object obj) {
        String str;
        boolean z;
        C35846H4k c35846H4k = (C35846H4k) obj;
        String str2 = c35846H4k.syncToken;
        if (str2 != null) {
            str = null;
            z = true;
        } else {
            str = c35846H4k.errorCode;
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
