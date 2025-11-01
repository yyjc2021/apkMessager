package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21439AMt implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final FbUserSession A01;
    public final InterfaceC22152Agc A02;
    public final C21372AJx A03;

    @NeverInline
    public C21439AMt(FbUserSession fbUserSession, InterfaceC22152Agc interfaceC22152Agc) {
        this.A01 = fbUserSession;
        this.A02 = interfaceC22152Agc;
        C21372AJx c21372AJx = new C21372AJx();
        c21372AJx.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c21372AJx;
        this.A00 = AnonymousClass709.A0X;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        float fA02;
        EnumC45451zD enumC45451zD;
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        if (this.A03.BZY(interfaceC21908AcS, i)) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
            String str = c113955Wf.A0E;
            InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
            C139876gd c139876gd = (C139876gd) c113955Wf.B09(AnonymousClass690.A00);
            if (c139876gd != null || str.length() != 0 || interfaceC22064Af0 != null) {
                Integer num = c113955Wf.A09;
                if (num == null || num.intValue() != 22) {
                    if ((c139876gd != null ? c139876gd.A02 : null) != C0RG.A01) {
                        fA02 = 0.0f;
                        C2GO c2goA00 = C2GL.A00(c44101wk);
                        c2goA00.A2P(this.A02.Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i));
                        TypedValue typedValue = new TypedValue();
                        Context context = c44101wk.A0C;
                        AbstractC165647oU.A0n(context, typedValue, c2goA00);
                        c2goA00.A0x(fA02);
                        c2goA00.A1J(AbstractC187088rA.A00(context, (AbstractC187088rA) interfaceC164647mX));
                        return c2goA00.A2N();
                    }
                    enumC45451zD = EnumC45451zD.A03;
                } else {
                    enumC45451zD = EnumC45451zD.A08;
                }
                fA02 = AbstractC165607oQ.A02(enumC45451zD);
                C2GO c2goA002 = C2GL.A00(c44101wk);
                c2goA002.A2P(this.A02.Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i));
                TypedValue typedValue2 = new TypedValue();
                Context context2 = c44101wk.A0C;
                AbstractC165647oU.A0n(context2, typedValue2, c2goA002);
                c2goA002.A0x(fA02);
                c2goA002.A1J(AbstractC187088rA.A00(context2, (AbstractC187088rA) interfaceC164647mX));
                return c2goA002.A2N();
            }
        }
        return null;
    }
}
