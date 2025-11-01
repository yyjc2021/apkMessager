package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3z, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C60013U3z extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3481$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60013U3z(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, boolean z) {
        super(2);
        this.f3481$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A00 = obj4;
        this.A07 = z;
        this.A05 = obj5;
        this.A06 = obj6;
        this.A04 = obj7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        UCC uccA00;
        if (this.f3481$t == 0) {
            C45251ym c45251ym = (C45251ym) obj2;
            C24750yX.A0G(c45251ym, 1);
            boolean z = this.A07;
            Function0 function0 = (Function0) this.A01;
            List list = (List) this.A02;
            InterfaceC118555i8 interfaceC118555i8 = (InterfaceC118555i8) this.A06;
            InterfaceC88834Ce interfaceC88834Ce = (InterfaceC88834Ce) this.A00;
            AbstractC36968HgI abstractC36968HgI = (AbstractC36968HgI) this.A05;
            C873844v c873844v = (C873844v) this.A03;
            C2TZ.A03(interfaceC88834Ce, abstractC36968HgI, interfaceC118555i8, c873844v, c45251ym, list, function0, z);
            return new C2K7(new C22368AkU(10, interfaceC88834Ce, c873844v, c45251ym, list));
        }
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            U64 u64 = C58514TKj.A02;
            interfaceC10960Sg.DCf(-1052655958);
            interfaceC10960Sg.DCf(-1052659299);
            UCC uccDEr = ((UCC) this.A02).DEr(TUN.A02);
            SHY shy = (SHY) this.A01;
            UCC uccA002 = TUN.A00(uccDEr, shy.A01);
            Function0 function02 = (Function0) this.A03;
            if (function02 == null) {
                C58641TaE c58641TaE = UCC.A00;
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (objA0G == C10950Sf.A00) {
                    objA0G = C59966U2e.A00;
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                uccA002 = uccA002.DEr(AbstractC58484TIv.A00(c58641TaE, (Function1) objA0G, true));
            }
            C11000Sk c11000Sk2 = (C11000Sk) interfaceC10960Sg;
            C11000Sk.A0p(c11000Sk2, false);
            InterfaceC60065U6a interfaceC60065U6a = (InterfaceC60065U6a) this.A00;
            boolean z2 = this.A07;
            if (function02 != null) {
                if (interfaceC60065U6a instanceof C56548SHf) {
                    interfaceC10960Sg.DCf(-324389215);
                    C58641TaE c58641TaE2 = UCC.A00;
                    C56548SHf c56548SHf = (C56548SHf) interfaceC60065U6a;
                    boolean z3 = c56548SHf.A01;
                    TGG tgg = new TGG(c56548SHf.A00);
                    boolean zAEg = interfaceC10960Sg.AEg(function02);
                    Object objA0G2 = C11000Sk.A0G(c11000Sk2);
                    if (zAEg || objA0G2 == C10950Sf.A00) {
                        objA0G2 = new C22399Akz(function02, 10);
                        C11000Sk.A0n(c11000Sk2, objA0G2);
                    }
                    uccA00 = AbstractC57367Sm7.A00(c58641TaE2, tgg, (Function1) objA0G2, z3, z2);
                    C11000Sk.A0p(c11000Sk2, false);
                } else {
                    interfaceC10960Sg.DCf(1375017685);
                    C11000Sk.A0p(c11000Sk2, false);
                    uccA00 = AbstractC57350Slq.A00(UCC.A00, new TGG(0), function02, z2);
                }
                uccA002 = uccA002.DEr(uccA00);
            }
            C11000Sk.A0p(c11000Sk2, false);
            UCC uccA02 = TNZ.A02(uccA002, shy.A02, 0.0f, shy.A00, 0.0f);
            Function2 function2 = (Function2) this.A05;
            Function2 function22 = (Function2) this.A06;
            Function2 function23 = (Function2) this.A04;
            U92 u92 = TRh.A01;
            InterfaceC60140UAg interfaceC60140UAgA00 = TId.A00(u92, interfaceC10960Sg, u64, 48);
            long j = c11000Sk2.A03;
            int i = (int) (j ^ (j >>> 32));
            UE0 ue0A09 = C11000Sk.A09(c11000Sk2);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA02);
            Function0 function03 = C58513TKi.A00;
            if (c11000Sk2.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk2, function03);
            Function2 function24 = C58513TKi.A02;
            TNb.A02(interfaceC10960Sg, interfaceC60140UAgA00, function24);
            Function2 function25 = C58513TKi.A04;
            TNb.A02(interfaceC10960Sg, ue0A09, function25);
            Function2 function26 = C58513TKi.A01;
            if (c11000Sk2.A0W || !AbstractC56224RyX.A1T(c11000Sk2, i)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk2, function26, i);
            }
            Function2 function27 = C58513TKi.A03;
            TNb.A02(interfaceC10960Sg, uccA01, function27);
            C58528TLd c58528TLd = C58528TLd.A00;
            if (function2 != null) {
                interfaceC10960Sg.DCf(-323837384);
                AbstractC56224RyX.A1L(interfaceC10960Sg, function2, 0);
            } else {
                interfaceC10960Sg.DCf(-323814320);
            }
            C11000Sk.A0p(c11000Sk2, false);
            InterfaceC60161UBr interfaceC60161UBr = TRh.A02;
            C58641TaE c58641TaE3 = UCC.A00;
            UCC uccA022 = TNZ.A02(c58528TLd.A00(c58641TaE3), function2 != null ? shy.A05 : 0.0f, shy.A06, C24750yX.areEqual(interfaceC60065U6a, C58938TfM.A00) ? 0.0f : shy.A05, shy.A04);
            InterfaceC60140UAg interfaceC60140UAgA002 = TIb.A00(interfaceC60161UBr, interfaceC10960Sg, C58514TKj.A01, 6);
            int iA0B = AbstractC56224RyX.A0B(c11000Sk2);
            UE0 ue0A092 = C11000Sk.A09(c11000Sk2);
            UCC uccA012 = TNd.A01(interfaceC10960Sg, uccA022);
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk2, function03);
            TNb.A02(interfaceC10960Sg, interfaceC60140UAgA002, function24);
            TNb.A02(interfaceC10960Sg, ue0A092, function25);
            if (c11000Sk2.A0W || !AbstractC56224RyX.A1T(c11000Sk2, iA0B)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk2, function26, iA0B);
            }
            TNb.A02(interfaceC10960Sg, uccA012, function27);
            if (function22 != null) {
                interfaceC10960Sg.DCf(1616958604);
                InterfaceC60140UAg interfaceC60140UAgA003 = TId.A00(u92, interfaceC10960Sg, C58514TKj.A03, 0);
                int iA0B2 = AbstractC56224RyX.A0B(c11000Sk2);
                UE0 ue0A093 = C11000Sk.A09(c11000Sk2);
                UCC uccA013 = TNd.A01(interfaceC10960Sg, c58641TaE3);
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk2, function03);
                TNb.A02(interfaceC10960Sg, interfaceC60140UAgA003, function24);
                TNb.A02(interfaceC10960Sg, ue0A093, function25);
                if (c11000Sk2.A0W || !AbstractC56224RyX.A1T(c11000Sk2, iA0B2)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk2, function26, iA0B2);
                }
                TNb.A02(interfaceC10960Sg, uccA013, function27);
                AbstractC56224RyX.A1L(interfaceC10960Sg, function22, 0);
                C11000Sk.A0p(c11000Sk2, true);
            } else {
                interfaceC10960Sg.DCf(1616994161);
            }
            C11000Sk.A0p(c11000Sk2, false);
            if (function23 != null) {
                interfaceC10960Sg.DCf(1617032539);
                UCC uccA023 = TNZ.A02(c58641TaE3, 0.0f, function22 != null ? shy.A03 : 0.0f, 0.0f, 0.0f);
                InterfaceC60140UAg interfaceC60140UAgA004 = TId.A00(u92, interfaceC10960Sg, C58514TKj.A03, 0);
                int iA0B3 = AbstractC56224RyX.A0B(c11000Sk2);
                UE0 ue0A094 = C11000Sk.A09(c11000Sk2);
                UCC uccA014 = TNd.A01(interfaceC10960Sg, uccA023);
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk2, function03);
                TNb.A02(interfaceC10960Sg, interfaceC60140UAgA004, function24);
                TNb.A02(interfaceC10960Sg, ue0A094, function25);
                if (c11000Sk2.A0W || !AbstractC56224RyX.A1T(c11000Sk2, iA0B3)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk2, function26, iA0B3);
                }
                TNb.A02(interfaceC10960Sg, uccA014, function27);
                AbstractC56224RyX.A1L(interfaceC10960Sg, function23, 0);
                C11000Sk.A0p(c11000Sk2, true);
            } else {
                interfaceC10960Sg.DCf(1617268945);
            }
            C11000Sk.A0p(c11000Sk2, false);
            C11000Sk.A0p(c11000Sk2, true);
            AbstractC58475THy.A01(interfaceC10960Sg, interfaceC60065U6a, 0, z2);
            C11000Sk.A0p(c11000Sk2, true);
        }
        return C0Es.A00;
    }
}
