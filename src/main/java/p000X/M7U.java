package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M7U extends M7E {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MZJ A01;
    public final /* synthetic */ Function1 A02;
    public final /* synthetic */ Function1 A03;

    public M7U(Context context, NOo nOo, MZJ mzj, N0O n0o, NCU ncu, C46905MVr c46905MVr, Function1 function1, Function1 function12, Function1 function13) {
        this.A03 = function12;
        this.A01 = mzj;
        this.A02 = function13;
        this.A00 = context;
        C48866NcN c48866NcN = new C48866NcN(function1, 1);
        C24750yX.A0F(nOo);
        C24750yX.A0G(nOo, 5);
        super(ncu);
        ((M7E) this).A03 = ncu;
        this.A04 = c46905MVr;
        ((M7E) this).A02 = n0o;
        ((M7E) this).A00 = c48866NcN;
        ((M7E) this).A01 = nOo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
