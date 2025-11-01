package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168137tj implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final int A01;
    public final InterfaceC22278Aiy A02;
    public final InterfaceC22290AjA A03;
    public final Function1 A04;

    public C168137tj(InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, Function1 function1, int i) {
        C24750yX.A0G(interfaceC22290AjA, 1);
        C24750yX.A0G(interfaceC22278Aiy, 2);
        this.A03 = interfaceC22290AjA;
        this.A02 = interfaceC22278Aiy;
        this.A04 = function1;
        this.A01 = i;
        this.A00 = EnumC149266xR.A0W;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        InterfaceC22290AjA interfaceC22290AjA = this.A03;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        int iAzL = interfaceC22290AjA.AzL(context, interfaceC164647mX);
        Integer numValueOf = Integer.valueOf(iAzL);
        if (iAzL == 0 || numValueOf == null) {
            iAzL = context.getColor(C01872._name_removed__res_0x7f180336);
        }
        List listAzO = interfaceC22290AjA.AzO(context, interfaceC164647mX);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return new C169377vq(C1BN.A06(interfaceC90234Iy), c1gb, c44101wk, this.A02, (String) this.A04.invoke(interfaceC164647mX), listAzO, iAzL, this.A01);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
