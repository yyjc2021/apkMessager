package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3r */
/* loaded from: classes11.dex */
public final class C60005U3r extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3478$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60005U3r(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, int i2, int i3) {
        super(2);
        this.f3478$t = i3;
        this.A02 = obj;
        this.A05 = obj2;
        this.A06 = str;
        this.A04 = obj3;
        this.A03 = obj4;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f3478$t;
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        if (i != 0) {
            CWC cwc = (CWC) this.A02;
            TNp.A00(interfaceC10960SgA0R, (FbUserSession) this.A04, (C46929MWs) this.A05, cwc, this.A06, (Function2) this.A03, AbstractC58458THb.A00(this.A00), this.A01);
        } else {
            C53512a1 c53512a1 = (C53512a1) this.A05;
            String str = this.A06;
            AbstractC58551TNn.A02(interfaceC10960SgA0R, (UCC) this.A03, (SHT) this.A02, (C53292Zf) this.A04, c53512a1, str, AbstractC58458THb.A00(this.A00), this.A01);
        }
        return C0Es.A00;
    }
}
