package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21442AMw implements InterfaceC22152Agc {
    public final TypedValue A00;
    public final AnonymousClass709 A01;
    public final InterfaceC22278Aiy A02;
    public final InterfaceC22290AjA A03;
    public final Function1 A04;

    @NeverInline
    public C21442AMw(InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, Function1 function1) {
        C24750yX.A0G(function1, 3);
        this.A03 = interfaceC22290AjA;
        this.A02 = interfaceC22278Aiy;
        this.A04 = function1;
        this.A01 = AnonymousClass709.A0b;
        this.A00 = new TypedValue();
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list);
        C113935Wc c113935Wc = (C113935Wc) ((C131016Ek) interfaceC21908AcS).A00;
        String str = c113935Wc.A03;
        Context context = c44101wk.A0C;
        Resources resourcesA0F = C18N.A0F(context);
        TypedValue typedValue = this.A00;
        if (typedValue.data == 0) {
            resourcesA0F.getValue(C01882._name_removed__res_0x7f19010e, typedValue, true);
        }
        int i2 = (int) (typedValue.getFloat() * 255.0f);
        String strA0P = c44101wk.A0P(2132023217);
        C24750yX.A0F(strA0P);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0j, 0, AbstractC165617oR.A08(c44101wk, 2132344848)), C0RG.A15, 0, AbstractC165617oR.A08(c44101wk, 2132344848)), C0RG.A03, 0, AbstractC480029j.A03(new C479229a(c44101wk)));
        boolean zA03 = C5x9.A03(str);
        int iBMQ = zA03 ? this.A03.BMQ(context, c113935Wc) : 0;
        List listAqR = this.A03.AqR(context);
        C24750yX.A0G(listAqR, 1);
        if (zA03 && !listAqR.isEmpty()) {
            InterfaceC22278Aiy interfaceC22278Aiy = this.A02;
            if (interfaceC22278Aiy instanceof C168127ti) {
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
                C168127ti c168127ti = (C168127ti) interfaceC22278Aiy;
                int iIntValue = c168127ti.A00.intValue();
                String str2 = (String) this.A04.invoke(c113935Wc);
                if (iIntValue == 0) {
                    return new AnonymousClass855(fbUserSessionA08, null, c29xA00, c168127ti, null, str2, str, null, strA0P, null, listAqR, null, iBMQ, i2, false);
                }
                C24750yX.A0H(str2, 1, str);
                C196489Nr c196489Nr = new C196489Nr();
                c196489Nr.A07 = str2;
                c196489Nr.A08 = str;
                c196489Nr.A09 = null;
                c196489Nr.A03 = c29xA00;
                c196489Nr.A06 = strA0P;
                c196489Nr.A05 = null;
                c196489Nr.A02 = null;
                c196489Nr.A0B = false;
                c196489Nr.A01 = iBMQ;
                c196489Nr.A00 = i2;
                c196489Nr.A0A = listAqR;
                c196489Nr.A04 = c168127ti;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c196489Nr;
            }
        }
        CallerContext callerContext = C85I.A0I;
        return new C85I(null, c29xA00, null, null, new AnonymousClass853(), null, str, null, strA0P, null, null, null, null, null, iBMQ, i2, false, false);
    }
}
