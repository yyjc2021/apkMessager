package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.MDs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46524MDs extends OG9 {
    public static final String __redex_internal_original_name = "r";
    public final /* synthetic */ AnonymousClass415 A00;
    public final /* synthetic */ MN7 A01;
    public final /* synthetic */ MTC A02;
    public final /* synthetic */ byte[] A03;

    public C46524MDs(AnonymousClass415 anonymousClass415, AnonymousClass415 anonymousClass4152, MN7 mn7, MTC mtc, byte[] bArr) {
        this.A02 = mtc;
        this.A03 = bArr;
        this.A00 = anonymousClass4152;
        this.A01 = mn7;
        super.A00 = anonymousClass415;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.OG9
    public final void A00(Exception exc) {
        if (exc instanceof OKK) {
            super.A00(new M82(-9, exc));
        } else {
            super.A00(exc);
        }
    }
}
