package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3m */
/* loaded from: classes11.dex */
public final class C60000U3m extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3476$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60000U3m(Object obj, Object obj2, String str, int i, int i2, int i3, boolean z) {
        super(2);
        this.f3476$t = i3;
        this.A03 = obj;
        this.A04 = str;
        this.A05 = z;
        this.A02 = obj2;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f3476$t) {
            case 0:
                InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
                ((C58529TLe) this.A03).A00(interfaceC10960SgA0R, (UCC) this.A02, this.A04, AbstractC58458THb.A00(this.A00), this.A01, this.A05);
                break;
            case 1:
                InterfaceC10960Sg interfaceC10960SgA0R2 = AbstractC56224RyX.A0R(obj, obj2);
                TMU tmu = (TMU) this.A03;
                String str = this.A04;
                tmu.A00(interfaceC10960SgA0R2, (UCC) this.A02, str, AbstractC58458THb.A00(this.A00), this.A01, this.A05);
                break;
            case 2:
                InterfaceC10960Sg interfaceC10960SgA0R3 = AbstractC56224RyX.A0R(obj, obj2);
                TMU tmu2 = (TMU) this.A03;
                String str2 = this.A04;
                tmu2.A01(interfaceC10960SgA0R3, (UCC) this.A02, str2, AbstractC58458THb.A00(this.A00), this.A01, this.A05);
                break;
            case 3:
                InterfaceC10960Sg interfaceC10960SgA0R4 = AbstractC56224RyX.A0R(obj, obj2);
                String str3 = this.A04;
                AbstractC57483SoG.A00(interfaceC10960SgA0R4, (UCC) this.A02, str3, (Function0) this.A03, AbstractC58458THb.A00(this.A00), this.A01, this.A05);
                break;
            default:
                TNp.A01(AbstractC56224RyX.A0R(obj, obj2), (FbUserSession) this.A03, this.A04, (Function2) this.A02, AbstractC58458THb.A00(this.A00), this.A01, this.A05);
                break;
        }
        return C0Es.A00;
    }
}
