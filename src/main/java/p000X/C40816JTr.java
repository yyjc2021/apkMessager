package p000X;

import android.content.Context;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JTr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40816JTr {
    public final Context A00;
    public final ImagineMEmuParams A01;
    public final C42023Ju0 A02;
    public final Function1 A03;
    public final C0WC A04;
    public final C0WF A05;

    public C40816JTr(Context context, ImagineMEmuParams imagineMEmuParams, Function1 function1) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = imagineMEmuParams;
        this.A03 = function1;
        String strA0t = C18N.A0t(context, 2132026503);
        C17700kr c17700kr = C17700kr.A00;
        EnumC39955Ixc enumC39955Ixc = imagineMEmuParams.A0D ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
        boolean z = imagineMEmuParams.A0H;
        boolean z2 = imagineMEmuParams.A0G;
        boolean z3 = false;
        C43986Kod c43986KodA00 = C43986Kod.A00(this, 0);
        C42023Ju0 c42023Ju0 = new C42023Ju0(null, 0 == true ? 1 : 0, enumC39955Ixc, new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, c43986KodA00, 2132026375), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, strA0t, 0 == true ? 1 : 0, c17700kr, 15724334, z2, z3, z3, z3, z);
        this.A02 = c42023Ju0;
        C0VW c0vwA10 = AbstractC22352AkD.A10(c42023Ju0);
        this.A04 = c0vwA10;
        this.A05 = AbstractC22352AkD.A0z(c0vwA10);
    }
}
