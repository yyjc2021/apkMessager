package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Nez, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49012Nez implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$AlohaSsoAuthOperation";
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final /* synthetic */ NjO A06;

    public C49012Nez(NjO njO, String str, String str2, String str3, String str4, String str5, String str6) {
        this.A06 = njO;
        this.A00 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A03 = str4;
        this.A01 = str5;
        this.A02 = str6;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NjO njO = this.A06;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String str = this.A00;
        boolean zA1Q = C18P.A1Q(101239);
        String str2 = this.A04;
        String str3 = this.A05;
        String str4 = this.A03;
        String str5 = this.A01;
        String str6 = this.A02;
        MVY mvy = new MVY();
        mvy.A04 = str;
        mvy.A03 = strA0a;
        mvy.A07 = zA1Q;
        mvy.A06 = str2;
        mvy.A05 = str3;
        mvy.A02 = str4;
        mvy.A00 = str5;
        mvy.A01 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44813L6s.A0Y(njO.A0A, AbstractC44812L6r.A0W(), this, mvy);
    }
}
