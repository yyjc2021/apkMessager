package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AMs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21438AMs implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final InterfaceC21913AcX A01;
    public final MigColorScheme A02;
    public final InterfaceC22152Agc A03;

    @NeverInline
    public C21438AMs(MigColorScheme migColorScheme, InterfaceC22152Agc interfaceC22152Agc, InterfaceC21913AcX interfaceC21913AcX) {
        C24750yX.A0G(interfaceC21913AcX, 3);
        this.A03 = interfaceC22152Agc;
        this.A02 = migColorScheme;
        this.A01 = interfaceC21913AcX;
        this.A00 = AnonymousClass709.A0W;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        C113955Wf c113955Wf = (C113955Wf) ((C131016Ek) interfaceC21908AcS).A00;
        Integer num = c113955Wf.A09;
        if (num != null && num.intValue() == 22) {
            C2GO c2goA00 = C2GL.A00(c44101wk);
            c2goA00.A2P(this.A03.Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i));
            TypedValue typedValue = new TypedValue();
            Context context = c44101wk.A0C;
            AbstractC165647oU.A0n(context, typedValue, c2goA00);
            AbstractC165617oR.A1B(c2goA00, EnumC45451zD.A08);
            c2goA00.A1J(AbstractC187088rA.A00(context, c113955Wf));
            return c2goA00.A2N();
        }
        InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
        if (interfaceC22064Af0 == null) {
            return null;
        }
        Context context2 = c44101wk.A0C;
        AbstractC165637oT.A12(context2);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c44101wk);
        anonymousClass837A05.A2R(this.A02);
        AbstractC165647oU.A0n(context2, new TypedValue(), anonymousClass837A05);
        anonymousClass837A05.A2Q(C2YR.A00(c44101wk, (C2YN) ((C166177pb) this.A01).A04.getValue(), interfaceC22064Af0, c113955Wf));
        anonymousClass837A05.A1J(AbstractC187088rA.A00(context2, c113955Wf));
        return anonymousClass837A05.A2N();
    }
}
