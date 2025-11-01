package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyV */
/* loaded from: classes11.dex */
public final class C59839TyV implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3452$t;

    public C59839TyV(int i) {
        this.f3452$t = i;
    }

    public static ArrayList A00(U9A u9a, U62 u62, Object obj, Object obj2) {
        return AbstractC16250gj.A1D(obj2, AbstractC58515TKk.A00(u9a, u62, obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x043c A[PHI: r6
      0x043c: PHI (r6v10 java.lang.Object) = (r6v2 ??), (r6v7 ??), (r6v11 ??) binds: [B:274:0x043c, B:273:0x043c, B:163:0x0072] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        SUQ suq;
        U9A u9a;
        Object objA00;
        Object objA0r;
        boolean z;
        switch (this.f3452$t) {
            case 0:
                return Integer.valueOf(((C58593TYq) obj2).A03.Atu());
            case 1:
                return Integer.valueOf(C58514TKj.A01.A87((EnumC56738STv) obj2, 0, AnonymousClass001.A01(obj)));
            case 2:
                U9A u9a2 = LazyListState.A0O;
                TRp tRp = ((LazyListState) obj2).A09;
                return AbstractC16250gj.A1H(Integer.valueOf(tRp.A03.Atu()), Integer.valueOf(tRp.A04.Atu()));
            case 3:
                objA0r = ((C58630Ta3) obj2).ChA();
                if (objA0r.isEmpty()) {
                    return objA0r;
                }
                return null;
            case 4:
                C58626TZz c58626TZz = (C58626TZz) obj2;
                objA0r = c58626TZz.A02;
                C42121sv c42121sv = c58626TZz.A01;
                Object[] objArr = c42121sv.A03;
                Object[] objArr2 = c42121sv.A04;
                long[] jArr = c42121sv.A02;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                            for (int i2 = 0; i2 < iA06; i2++) {
                                if ((255 & j) < 128) {
                                    int i3 = (i << 3) + i2;
                                    Object obj3 = objArr[i3];
                                    Map mapChA = ((UAR) objArr2[i3]).ChA();
                                    if (mapChA.isEmpty()) {
                                        objA0r.remove(obj3);
                                    } else {
                                        objA0r.put(obj3, mapChA);
                                    }
                                }
                                j >>= 8;
                            }
                            if (iA06 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        }
                        return objA0r;
                    }
                }
                if (objA0r.isEmpty()) {
                }
                break;
            case 5:
                return obj2;
            case 6:
                C59557TsM c59557TsM = (C59557TsM) obj2;
                String str = c59557TsM.A00;
                return A00(AbstractC58515TKk.A01, (U62) obj, c59557TsM.A01, str);
            case 7:
                return Integer.valueOf(((TGU) obj2).A00);
            case 8:
                TMz tMz = (TMz) obj2;
                return AbstractC16250gj.A1D(Float.valueOf(tMz.A00), Float.valueOf(tMz.A01));
            case 9:
                U62 u62 = (U62) obj;
                C58446TGf c58446TGf = (C58446TGf) obj2;
                long j2 = c58446TGf.A00;
                C58567TSv c58567TSv = new C58567TSv();
                c58567TSv.A00 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                UC2 uc2 = AbstractC58515TKk.A0M;
                Object objA002 = AbstractC58515TKk.A00(uc2, u62, c58567TSv);
                long j3 = c58446TGf.A01;
                C58567TSv c58567TSv2 = new C58567TSv();
                c58567TSv2.A00 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return A00(uc2, u62, c58567TSv2, objA002);
            case 10:
                return Integer.valueOf(((C59566TsV) obj2).A00);
            case 11:
                S8B s8b = (S8B) obj2;
                String str2 = s8b.A01;
                return A00(AbstractC58515TKk.A0G, (U62) obj, s8b.A00, str2);
            case 12:
                return Float.valueOf(((C57304Skr) obj2).A00);
            case 13:
                U62 u622 = (U62) obj;
                List list = (List) obj2;
                objA0r = C18O.A0r(list);
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    objA0r.add(AbstractC58515TKk.A00(AbstractC58515TKk.A02, u622, list.get(i4)));
                }
                return objA0r;
            case 14:
                long j4 = ((TGT) obj2).A00;
                return AbstractC16250gj.A1D(Integer.valueOf(AbstractC56224RyX.A0A(j4)), Integer.valueOf(AbstractC36437HSs.A07(j4)));
            case 15:
                U62 u623 = (U62) obj;
                C58449TGk c58449TGk = (C58449TGk) obj2;
                return AbstractC16250gj.A1D(AbstractC58515TKk.A00(AbstractC58515TKk.A0K, u623, new TVs(c58449TGk.A01)), AbstractC58515TKk.A00(AbstractC58515TKk.A0L, u623, new C58570TUn(c58449TGk.A02)), Float.valueOf(c58449TGk.A00));
            case 16:
                C58567TSv c58567TSv3 = (C58567TSv) obj2;
                long j5 = C58567TSv.A01;
                z = false;
                if (c58567TSv3 == null || c58567TSv3.A00 != j5) {
                    long j6 = c58567TSv3.A00;
                    Float fValueOf = Float.valueOf(AbstractC56224RyX.A03(j6));
                    long jA01 = C58567TSv.A01(j6);
                    C57306Skt c57306Skt = new C57306Skt();
                    c57306Skt.A00 = jA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return AbstractC16250gj.A1D(fValueOf, c57306Skt);
                }
                return Boolean.valueOf(z);
            case 17:
                C58570TUn c58570TUn = (C58570TUn) obj2;
                z = false;
                if (c58570TUn == null || c58570TUn.A00 != 9205357640488583168L) {
                    long j7 = c58570TUn.A00;
                    return AbstractC16250gj.A1D(Float.valueOf(AbstractC36440HSv.A00(j7)), Float.valueOf(AbstractC56224RyX.A03(j7)));
                }
                return Boolean.valueOf(z);
            case 18:
                U62 u624 = (U62) obj;
                List list2 = ((C59749Twk) obj2).A01;
                objA0r = C18O.A0r(list2);
                int size2 = list2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    objA0r.add(AbstractC58515TKk.A00(AbstractC58515TKk.A09, u624, list2.get(i5)));
                }
                return objA0r;
            case 19:
                return ((C57303Skq) obj2).A00.toLanguageTag();
            case 20:
                U62 u625 = (U62) obj;
                TSL tsl = (TSL) obj2;
                Object obj4 = tsl.A02;
                if (obj4 instanceof C58740Tbr) {
                    suq = SUQ.A04;
                } else if (obj4 instanceof C58741Tbs) {
                    suq = SUQ.A05;
                } else if (obj4 instanceof S8C) {
                    suq = SUQ.A08;
                } else if (obj4 instanceof C58739Tbq) {
                    suq = SUQ.A07;
                } else if (obj4 instanceof S8B) {
                    suq = SUQ.A03;
                } else if (obj4 instanceof S8A) {
                    suq = SUQ.A02;
                } else {
                    if (!(obj4 instanceof C58738Tbp)) {
                        throw AnonymousClass001.A0p();
                    }
                    suq = SUQ.A06;
                }
                switch (suq.ordinal()) {
                    case 0:
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        u9a = AbstractC58515TKk.A0A;
                        objA00 = AbstractC58515TKk.A00(u9a, u625, obj4);
                        break;
                    case 1:
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        u9a = AbstractC58515TKk.A0C;
                        objA00 = AbstractC58515TKk.A00(u9a, u625, obj4);
                        break;
                    case 2:
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        u9a = AbstractC58515TKk.A0J;
                        objA00 = AbstractC58515TKk.A00(u9a, u625, obj4);
                        break;
                    case 3:
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        u9a = AbstractC58515TKk.A0I;
                        objA00 = AbstractC58515TKk.A00(u9a, u625, obj4);
                        break;
                    case 4:
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        u9a = AbstractC58515TKk.A07;
                        objA00 = AbstractC58515TKk.A00(u9a, u625, obj4);
                        break;
                    case 5:
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        u9a = AbstractC58515TKk.A04;
                        objA00 = AbstractC58515TKk.A00(u9a, u625, obj4);
                        break;
                    default:
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                        objA00 = ((C58738Tbp) obj4).A00;
                        break;
                }
                return AbstractC16250gj.A1D(suq, objA00, Integer.valueOf(tsl.A01), Integer.valueOf(tsl.A00), tsl.A03);
            case 21:
                S8A s8a = (S8A) obj2;
                String str3 = s8a.A01;
                return A00(AbstractC58515TKk.A0G, (U62) obj, s8a.A00, str3);
            case 22:
                return ((S8C) obj2).A00;
            case 23:
                return ((C58739Tbq) obj2).A00;
            case 24:
                U62 u626 = (U62) obj;
                C58740Tbr c58740Tbr = (C58740Tbr) obj2;
                int i6 = c58740Tbr.A02;
                TGJ tgj = new TGJ();
                tgj.A00 = i6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i7 = c58740Tbr.A03;
                TGK tgk = new TGK();
                tgk.A00 = i7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                long j8 = c58740Tbr.A04;
                C58567TSv c58567TSv4 = new C58567TSv();
                c58567TSv4.A00 = j8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objA003 = AbstractC58515TKk.A00(AbstractC58515TKk.A0M, u626, c58567TSv4);
                C58446TGf c58446TGf2 = c58740Tbr.A07;
                C58446TGf c58446TGf3 = C58446TGf.A02;
                Object objA004 = AbstractC58515TKk.A00(AbstractC58515TKk.A0F, u626, c58446TGf2);
                Object objA005 = AbstractC58515TKk.A00(T9D.A01, u626, c58740Tbr.A05);
                Object objA006 = AbstractC58515TKk.A00(AbstractC58515TKk.A06, u626, c58740Tbr.A06);
                int i8 = c58740Tbr.A01;
                TGI tgi = new TGI();
                tgi.A00 = i8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objA007 = AbstractC58515TKk.A00(T9D.A00, u626, tgi);
                int i9 = c58740Tbr.A00;
                TGH tgh = new TGH();
                tgh.A00 = i9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC16250gj.A1D(tgj, tgk, objA003, objA004, objA005, objA006, objA007, tgh, AbstractC58515TKk.A00(T9D.A02, u626, c58740Tbr.A08));
            case 25:
                U62 u627 = (U62) obj;
                C58741Tbs c58741Tbs = (C58741Tbs) obj2;
                TVs tVs = new TVs(c58741Tbs.A0C.Af4());
                UC2 uc22 = AbstractC58515TKk.A0K;
                Object objA008 = AbstractC58515TKk.A00(uc22, u627, tVs);
                long j9 = c58741Tbs.A01;
                C58567TSv c58567TSv5 = new C58567TSv();
                c58567TSv5.A00 = j9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                UC2 uc23 = AbstractC58515TKk.A0M;
                Object objA009 = AbstractC58515TKk.A00(uc23, u627, c58567TSv5);
                Object objA0010 = AbstractC58515TKk.A00(AbstractC58515TKk.A05, u627, c58741Tbs.A08);
                C57301Sko c57301Sko = c58741Tbs.A06;
                C57302Skp c57302Skp = c58741Tbs.A07;
                String str4 = c58741Tbs.A0E;
                long j10 = c58741Tbs.A02;
                C58567TSv c58567TSv6 = new C58567TSv();
                c58567TSv6.A00 = j10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objA0011 = AbstractC58515TKk.A00(uc23, u627, c58567TSv6);
                Object objA0012 = AbstractC58515TKk.A00(AbstractC58515TKk.A03, u627, c58741Tbs.A0A);
                Object objA0013 = AbstractC58515TKk.A00(AbstractC58515TKk.A0E, u627, c58741Tbs.A0D);
                C59749Twk c59749Twk = c58741Tbs.A09;
                C59749Twk c59749Twk2 = C59749Twk.A02;
                Object objA0014 = AbstractC58515TKk.A00(AbstractC58515TKk.A08, u627, c59749Twk);
                Object objA0015 = AbstractC58515TKk.A00(uc22, u627, new TVs(c58741Tbs.A00));
                Object objA0016 = AbstractC58515TKk.A00(AbstractC58515TKk.A0D, u627, c58741Tbs.A0B);
                C58449TGk c58449TGk2 = c58741Tbs.A03;
                C58449TGk c58449TGk3 = C58449TGk.A03;
                return AbstractC16250gj.A1D(objA008, objA009, objA0010, c57301Sko, c57302Skp, -1, str4, objA0011, objA0012, objA0013, objA0014, objA0015, objA0016, AbstractC58515TKk.A00(AbstractC58515TKk.A0B, u627, c58449TGk2));
            case 26:
                U62 u628 = (U62) obj;
                TFq tFq = (TFq) obj2;
                C58741Tbs c58741Tbs2 = tFq.A03;
                U9A u9a3 = AbstractC58515TKk.A0C;
                return AbstractC16250gj.A1D(AbstractC58515TKk.A00(u9a3, u628, c58741Tbs2), AbstractC58515TKk.A00(u9a3, u628, tFq.A00), AbstractC58515TKk.A00(u9a3, u628, tFq.A01), AbstractC58515TKk.A00(u9a3, u628, tFq.A02));
            case 27:
                return Integer.valueOf(((TGI) obj2).A00);
            case 28:
                C58447TGg c58447TGg = (C58447TGg) obj2;
                int i10 = c58447TGg.A00;
                C57305Sks c57305Sks = new C57305Sks();
                c57305Sks.A00 = i10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC16250gj.A1D(c57305Sks, Boolean.valueOf(c58447TGg.A01));
            case 29:
                U62 u629 = (U62) obj;
                C58445TGe c58445TGe = (C58445TGe) obj2;
                Object objA0017 = AbstractC58515TKk.A00(AbstractC58515TKk.A00, u629, c58445TGe.A01);
                long j11 = c58445TGe.A00;
                TGT tgt = new TGT();
                tgt.A00 = j11;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return A00(AbstractC58515TKk.A0H, u629, tgt, objA0017);
            default:
                return null;
        }
    }
}
