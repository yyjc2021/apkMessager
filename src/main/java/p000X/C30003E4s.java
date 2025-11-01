package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.E4s */
/* loaded from: classes6.dex */
public final class C30003E4s extends C0RQ implements Function3 {

    /* renamed from: $t */
    public final int f1590$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C30003E4s(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        super(3);
        this.f1590$t = i2;
        this.A00 = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A01 = obj3;
        this.A02 = obj4;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        if (2 - this.f1590$t != 0) {
            AbstractC22352AkD.A1P(obj2);
            View view = (View) obj3;
            C24750yX.A0G(view, 2);
            C25220BsX c25220BsX = (C25220BsX) this.A04;
            c25220BsX.A08.invoke();
            Number number = (Number) AbstractC12100Xa.A0a((List) this.A02, this.A00);
            if (number != null) {
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A03;
                C2JG c2jg = (C2JG) this.A01;
                int iIntValue = number.intValue();
                C21D c21d = c25220BsX.A04;
                C26151CUg c26151CUg = c25220BsX.A05;
                FbUserSession fbUserSession = c25220BsX.A03;
                String str = c25220BsX.A07;
                C24750yX.A0I(interfaceC881248q, c21d);
                C18O.A1L(c26151CUg, 2, fbUserSession);
                C24750yX.A0G(c2jg, 6);
                C22614AoY c22614AoY = ((C65012wz) AbstractC22352AkD.A0o(c2jg.A00(), iIntValue)).A00;
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82499);
                C273418w c273418wA00 = C273518x.A00(101115);
                DNJ dnj = new DNJ(view, c273418wA02, c273418wA00, interfaceC881248q, c2jg, c21d, c26151CUg, str, iIntValue);
                D98 d98 = D98.A00;
                AbstractC165607oQ.A1O(interfaceC881248q.AgU());
                C22614AoY c22614AoYA01 = d98.A01(c22614AoY, dnj);
                if (!C24750yX.areEqual(c22614AoYA01, c22614AoY)) {
                    c21d.A06(c22614AoY, c22614AoYA01);
                    c2jg.A05(new C22563Ani(iIntValue, 8, c22614AoYA01, c273418wA00));
                }
            }
        } else {
            int iA01 = AnonymousClass001.A01(obj2);
            AbstractC22352AkD.A1P(obj3);
            AbstractC41456Jhw.A00((C2JG) this.A03, Integer.valueOf(iA01));
            float fA05 = IRM.A05((C2JG) this.A01) + IRM.A07(r1);
            float fA06 = IRM.A06((C2JG) this.A02) + IRM.A07(r1);
            float f = this.A00;
            float fA01 = AbstractC066207a.A01(fA05 / f, 0.0f, 1.0f);
            float fA012 = AbstractC066207a.A01(fA06 / f, 0.0f, 1.0f);
            IRM irm = (IRM) this.A04;
            Function2 function2 = irm.A0A;
            Float fValueOf = Float.valueOf(fA01);
            function2.invoke(fValueOf, AnonymousClass001.A0K());
            AbstractC22354AkF.A1Y(Float.valueOf(fA012), irm.A09, false);
            irm.A08.invoke(fValueOf);
        }
        return C0Es.A00;
    }
}
