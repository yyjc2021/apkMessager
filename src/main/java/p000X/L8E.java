package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L8E implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2652$t;
    public final Object A00;
    public final Object A01;

    public L8E(Object obj, Object obj2, int i) {
        this.f2652$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        C46889MUv c46889MUv;
        switch (this.f2652$t) {
            case 0:
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                MQO mqo = new MQO();
                mqo.A01 = fbUserSession;
                mqo.A00 = context;
                c46889MUv = mqo;
                break;
            case 1:
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                Context context2 = (Context) this.A00;
                C46466M2y c46466M2y = new C46466M2y();
                c46466M2y.A01 = fbUserSession2;
                c46466M2y.A00 = context2;
                C273318u.A01(context2, 132821);
                c46466M2y.A02 = C50366OOc.A00(c46466M2y, 13);
                C273318u.A01(context2, 132489);
                c46889MUv = c46466M2y;
                break;
            case 2:
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                Context context3 = (Context) this.A00;
                C46889MUv c46889MUv2 = new C46889MUv();
                c46889MUv2.A01 = fbUserSession3;
                c46889MUv2.A00 = context3;
                c46889MUv2.A02 = C273518x.A00(66262);
                c46889MUv2.A03 = C273518x.A00(65648);
                c46889MUv2.A04 = C273318u.A00(32928);
                c46889MUv2.A05 = C273518x.A00(16426);
                c46889MUv = c46889MUv2;
                break;
            default:
                return this.A01;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46889MUv;
    }
}
