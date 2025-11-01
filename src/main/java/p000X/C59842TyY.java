package p000X;

import android.net.Uri;
import androidx.compose.p002ui.text.font.FontFamilyResolverImpl;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59842TyY implements C0RO, C08Q {

    /* renamed from: $t */
    public final int f3455$t;
    public final Object A00;

    @NeverInline
    public C59842TyY(Object obj, int i) {
        this.f3455$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object value;
        InterfaceC10960Sg interfaceC10960Sg;
        switch (this.f3455$t) {
            case 0:
                ((Number) obj2).intValue();
                interfaceC10960Sg = (InterfaceC10960Sg) obj3;
                int iA01 = AnonymousClass001.A01(obj4);
                if ((iA01 & 6) == 0) {
                    iA01 |= AbstractC22364AkP.A03(interfaceC10960Sg, obj);
                }
                if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA01, AbstractC93754aD.A1U(iA01 & 131, 130))) {
                    ((Function3) this.A00).invoke(obj, interfaceC10960Sg, Integer.valueOf(iA01 & 14));
                }
                return C0Es.A00;
            case 1:
                C58745Tbw c58745Tbw = (C58745Tbw) this.A00;
                T8Z t8z = (T8Z) obj;
                C59566TsV c59566TsV = (C59566TsV) obj2;
                U6H u6h = c58745Tbw.A04;
                int i = ((C57301Sko) obj3).A00;
                int i2 = ((C57302Skp) obj4).A00;
                FontFamilyResolverImpl fontFamilyResolverImpl = (FontFamilyResolverImpl) u6h;
                int i3 = ((C58748Tc0) fontFamilyResolverImpl.A02).A00;
                if (i3 != 0 && i3 != Integer.MAX_VALUE) {
                    int i4 = c59566TsV.A00 + i3;
                    if (i4 < 1) {
                        i4 = 1;
                    } else if (i4 > 1000) {
                        i4 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    }
                    c59566TsV = new C59566TsV(i4);
                }
                C57320SlJ c57320SlJ = new C57320SlJ();
                c57320SlJ.A02 = t8z;
                c57320SlJ.A03 = c59566TsV;
                c57320SlJ.A00 = i;
                c57320SlJ.A01 = i2;
                c57320SlJ.A04 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC60169UBz interfaceC60169UBzA00 = FontFamilyResolverImpl.A00(fontFamilyResolverImpl, c57320SlJ);
                if (interfaceC60169UBzA00 instanceof C58749Tc1) {
                    value = ((C58749Tc1) interfaceC60169UBzA00).A00;
                } else {
                    C57252Sjh c57252Sjh = c58745Tbw.A00;
                    C57252Sjh c57252Sjh2 = new C57252Sjh();
                    c57252Sjh2.A00 = interfaceC60169UBzA00;
                    c57252Sjh2.A01 = c57252Sjh;
                    value = interfaceC60169UBzA00.getValue();
                    c57252Sjh2.A02 = value;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c58745Tbw.A00 = c57252Sjh2;
                }
                C24750yX.A0K(value, "null cannot be cast to non-null type android.graphics.Typeface");
                return value;
            default:
                int iA012 = AnonymousClass001.A01(obj2);
                interfaceC10960Sg = (InterfaceC10960Sg) obj3;
                int iA013 = AnonymousClass001.A01(obj4);
                int iA03 = (iA013 & 6) == 0 ? iA013 | AbstractC22364AkP.A03(interfaceC10960Sg, obj) : iA013;
                if ((iA013 & 48) == 0) {
                    iA03 |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEe(iA012) ? 1 : 0);
                }
                if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(iA03 & 147, 146))) {
                    BTR btr = (BTR) ((List) this.A00).get(iA012);
                    interfaceC10960Sg.DCf(1928331392);
                    ImmutableList immutableList = (ImmutableList) btr.A00;
                    if (immutableList.size() == 1) {
                        interfaceC10960Sg.DCf(1928358578);
                        E e = immutableList.get(0);
                        C24750yX.A0C(e);
                        String str = btr.A01;
                        TNl.A02(interfaceC10960Sg, null, new C56550SHh(str, (Uri) e), str, null, null, 0, 124);
                    } else {
                        interfaceC10960Sg.DCf(1928568758);
                        C58641TaE c58641TaE = UCC.A00;
                        UCC uccA00 = TNZ.A00(TUN.A02, 16.0f);
                        InterfaceC60140UAg interfaceC60140UAgA00 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A02, 48);
                        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                        int iA0J = AbstractC56225RyY.A0J(c11000Sk);
                        UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                        UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
                        Function0 function0 = C58513TKi.A00;
                        if (c11000Sk.A06 == null) {
                            AbstractC57372SmC.A00();
                            throw C0RU.createAndThrow();
                        }
                        AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                        TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
                        Function2 function2 = C58513TKi.A01;
                        if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                            AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
                        }
                        TNb.A00(interfaceC10960Sg, uccA01);
                        TNk.A01(interfaceC10960Sg, TNZ.A02(c58641TaE, 0.0f, 0.0f, 8.0f, 0.0f), new SHU(immutableList, 0), null, 32.0f, 0.0f, 0.0f, 2, 197040, 216, false);
                        TMU.A02.A01(interfaceC10960Sg, null, btr.A01, 0, 6, false);
                        C11000Sk.A0p(c11000Sk, true);
                    }
                    C11000Sk c11000Sk2 = (C11000Sk) interfaceC10960Sg;
                    C11000Sk.A0p(c11000Sk2, false);
                    C11000Sk.A0p(c11000Sk2, false);
                }
                return C0Es.A00;
        }
        interfaceC10960Sg.DB8();
        return C0Es.A00;
    }
}
