package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4B extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1580$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4B(Object obj, Object obj2, Object obj3, int i, int i2, boolean z) {
        super(2);
        this.f1580$t = i2;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = i;
        this.A04 = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.f1580$t == 0) {
            AbstractC22352AkD.A1P(obj2);
            SpW.A00((InterfaceC10960Sg) obj, (InterfaceC30154EAo) this.A01, (Function0) this.A02, (C0WF) this.A03, AbstractC58458THb.A01(this.A00 | 1), this.A04);
            return C0Es.A00;
        }
        C120955my c120955my = (C120955my) obj;
        C24750yX.A0G(c120955my, 0);
        C24847BmO c24847BmO = (C24847BmO) this.A03;
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        C22641Ap3 c22641Ap3 = (C22641Ap3) this.A01;
        int i = this.A00;
        C4H5 c4h5 = c24847BmO.A09;
        boolean z = this.A04;
        Sticker sticker = c22641Ap3.A06;
        Uri uri = c22641Ap3.A02;
        if (uri == null && (uri = c22641Ap3.A01) == null) {
            uri = c22641Ap3.A03;
        }
        BZS bzsA05 = C25482BxK.A05(c120955my.A00);
        bzsA05.A2Q(fbUserSession);
        bzsA05.A2R(sticker);
        C25482BxK c25482BxK = bzsA05.A01;
        c25482BxK.A03 = uri;
        c25482BxK.A0G = z;
        bzsA05.A27(sticker);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29738DxW(fbUserSession, sticker, c24847BmO, c4h5, c22641Ap3, i, 2));
        C25482BxK c25482BxK2 = bzsA05.A01;
        c25482BxK2.A08 = c49332FjA0b;
        c25482BxK2.A09 = c24847BmO.A07;
        c25482BxK2.A0B = c24847BmO.A08;
        c25482BxK2.A04 = c24847BmO.A00;
        c25482BxK2.A05 = c24847BmO.A01;
        c25482BxK2.A0E = CKJ.A06;
        c25482BxK2.A07 = c24847BmO.A04;
        c25482BxK2.A0C = COR.A02;
        c25482BxK2.A02 = C01882._name_removed__res_0x7f190019;
        c25482BxK2.A01 = C01882._name_removed__res_0x7f190004;
        bzsA05.A2P(0);
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(bzsA05, AbstractC22360AkL.A0V(null, new C22829AsN(i, 11, c22641Ap3, c24847BmO, sticker)), C0RG.A0Y, new C22611AoV(c24847BmO, 34));
        C25482BxK c25482BxKA2N = bzsA05.A2N();
        C24750yX.A0C(c25482BxKA2N);
        return c25482BxKA2N;
    }
}
