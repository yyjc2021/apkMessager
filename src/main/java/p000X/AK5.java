package p000X;

import android.content.Context;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class AK5 implements HOW {

    /* renamed from: $t */
    public final int f814$t;
    public final Object A00;

    public AK5(Object obj, int i) {
        this.f814$t = i;
        this.A00 = obj;
    }

    public static final List A00(Context context, String str, long j) {
        String strA0t = C18N.A0t(context, 2132033670);
        String string = (str == null || AbstractC18130li.A0Q(str)) ? context.getString(2132033668) : C18O.A0f(context, str, 2132033669);
        C24750yX.A0F(string);
        String string2 = (str == null || AbstractC18130li.A0Q(str)) ? context.getString(2132033666) : C18O.A0f(context, str, 2132033667);
        C24750yX.A0F(string2);
        C9YZ c9yz = C9YZ.A02;
        return AbstractC16250gj.A1H(new C194929Hh(null, null, c9yz, null, strA0t, null, null, null, null, 1016, j), new C194929Hh(null, null, c9yz, null, string, null, null, null, null, 1016, j + 1), new C194929Hh(null, null, c9yz, null, string2, null, null, null, null, 1016, j + 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x0412, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A03(), 72343651744753770L) != false) goto L141;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x036f  */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.5O5] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.6CQ, java.lang.Object] */
    @Override // p000X.HOW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CHP(Object obj) {
        C112265Nr c112265Nr;
        C5O7 c5o7;
        C112415Ol c112415Ol;
        InterfaceC165077nI interfaceC165077nI;
        InterfaceC165077nI interfaceC165077nI2;
        Long lValueOf;
        Context context;
        C194929Hh[] c194929HhArr;
        C194929Hh c194929Hh;
        char c;
        ArrayList arrayListA1H;
        int i;
        Integer num;
        Object[] objArr;
        int i2;
        BTR btr;
        SN1 sn1;
        C112415Ol c112415Ol2;
        InterfaceC165077nI interfaceC165077nI3;
        String strAzS;
        C112255Nq c112255Nq = (C112255Nq) obj;
        switch (this.f814$t) {
            case 0:
                if (c112255Nq == null || (c112265Nr = c112255Nq.A00) == null || (c5o7 = (C5O7) c112265Nr.A04) == null || (c112415Ol = c5o7.A06) == null || (interfaceC165077nI = c112415Ol.A04) == null) {
                    return;
                }
                C9WT c9wt = (C9WT) this.A00;
                c9wt.A00 = c112255Nq;
                c9wt.A01.A03(interfaceC165077nI);
                c9wt.A09(c112255Nq);
                return;
            case 1:
                C24750yX.A0G(c112255Nq, 0);
                SN1 sn12 = (SN1) this.A00;
                C5O7 c5o72 = (C5O7) c112255Nq.A00.A04;
                if (c5o72 != null) {
                    ECS ecs = (ECS) c5o72.A02;
                    int iA04 = C18N.A04(ecs);
                    for (int i3 = 0; i3 < iA04; i3++) {
                        if (!ecs.mResultSet.getBoolean(i3, 27)) {
                            Integer numValueOf = Integer.valueOf(i3);
                            if (numValueOf != null) {
                                int iIntValue = numValueOf.intValue();
                                String string = ecs.mResultSet.getString(iIntValue, 5);
                                if (string == null || string.length() == 0) {
                                    string = ecs.mResultSet.getString(iIntValue, 3);
                                }
                                C112415Ol c112415Ol3 = c5o72.A06;
                                if (c112415Ol3 == null || (interfaceC165077nI2 = c112415Ol3.A04) == null) {
                                    return;
                                }
                                OTMSContextualEntrypoint oTMSContextualEntrypoint = sn12.A01;
                                if (oTMSContextualEntrypoint != null && SN1.A06.contains(oTMSContextualEntrypoint.A00)) {
                                    int count = interfaceC165077nI2.getCount();
                                    while (true) {
                                        count--;
                                        if (-1 >= count) {
                                            lValueOf = null;
                                        } else if (!interfaceC165077nI2.BV5(count)) {
                                            lValueOf = Long.valueOf(interfaceC165077nI2.BJp(count));
                                        }
                                    }
                                    Integer num2 = lValueOf == null ? C0RG.A00 : System.currentTimeMillis() - lValueOf.longValue() >= 2592000000L ? C0RG.A0C : C0RG.A01;
                                    C24750yX.A0G(num2, 1);
                                    EnumC56751SUl enumC56751SUl = oTMSContextualEntrypoint.A00;
                                    if (enumC56751SUl != null) {
                                        switch (enumC56751SUl.ordinal()) {
                                            case 0:
                                            case 1:
                                            case 2:
                                                int iIntValue2 = num2.intValue();
                                                if (iIntValue2 == 0) {
                                                    context = sn12.A00;
                                                    arrayListA1H = A00(context, string, 30L);
                                                    if (!arrayListA1H.isEmpty()) {
                                                    }
                                                } else if (iIntValue2 == 2 && C18N.A1X(C1CO.A03(), 72343651745212528L)) {
                                                    context = sn12.A00;
                                                    c194929HhArr = new C194929Hh[5];
                                                    String strA0t = C18N.A0t(context, 2132029897);
                                                    C9YZ c9yz = C9YZ.A02;
                                                    c194929HhArr[0] = new C194929Hh(null, null, c9yz, null, strA0t, null, null, null, null, 1016, 20L);
                                                    c194929HhArr[1] = new C194929Hh(null, null, c9yz, null, C18N.A0t(context, 2132029904), null, null, null, null, 1016, 21L);
                                                    c194929HhArr[2] = new C194929Hh(null, null, c9yz, null, C18N.A0t(context, 2132029898), null, null, null, null, 1016, 22L);
                                                    c194929HhArr[3] = new C194929Hh(null, null, c9yz, null, C18N.A0t(context, 2132029896), null, null, null, null, 1016, 23L);
                                                    c194929Hh = new C194929Hh(null, null, c9yz, null, C18N.A0t(context, 2132029895), null, null, null, null, 1016, 24L);
                                                    c = 4;
                                                    c194929HhArr[c] = c194929Hh;
                                                    arrayListA1H = AbstractC16250gj.A1H(c194929HhArr);
                                                    if (!arrayListA1H.isEmpty()) {
                                                        String string2 = null;
                                                        EnumC56751SUl enumC56751SUl2 = oTMSContextualEntrypoint.A00;
                                                        if (enumC56751SUl2 != null) {
                                                            switch (enumC56751SUl2.ordinal()) {
                                                                case 0:
                                                                case 1:
                                                                case 2:
                                                                    int iIntValue3 = num2.intValue();
                                                                    if (iIntValue3 == 0) {
                                                                        i2 = 2132029903;
                                                                    } else if (iIntValue3 == 2 && C18N.A1X(C1CO.A03(), 72343651745212528L)) {
                                                                        i2 = 2132029899;
                                                                    }
                                                                    string2 = C18N.A0t(context, i2);
                                                                    break;
                                                                case 3:
                                                                case 5:
                                                                case 6:
                                                                case 8:
                                                                case 9:
                                                                case 10:
                                                                    i2 = 2132033671;
                                                                    string2 = C18N.A0t(context, i2);
                                                                    break;
                                                                case 4:
                                                                    if (string != null) {
                                                                        i = 2132029901;
                                                                        objArr = new Object[]{string};
                                                                        string2 = context.getString(i, objArr);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 7:
                                                                    if (string != null) {
                                                                        i = 2132029900;
                                                                        objArr = new Object[]{string};
                                                                        string2 = context.getString(i, objArr);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 11:
                                                                case 12:
                                                                    num = enumC56751SUl2.range;
                                                                    if (string != null && num != null) {
                                                                        i = 2132029925;
                                                                        objArr = new Object[]{string, num};
                                                                        string2 = context.getString(i, objArr);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 13:
                                                                    if (string != null) {
                                                                        i = 2132029927;
                                                                        objArr = new Object[]{string};
                                                                        string2 = context.getString(i, objArr);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 14:
                                                                    if (string != null) {
                                                                        i = 2132029909;
                                                                        objArr = new Object[]{string};
                                                                        string2 = context.getString(i, objArr);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 15:
                                                                    if (string != null) {
                                                                        i = 2132029926;
                                                                        objArr = new Object[]{string};
                                                                        string2 = context.getString(i, objArr);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 16:
                                                                case 17:
                                                                case 18:
                                                                case 19:
                                                                case 20:
                                                                case 21:
                                                                    num = enumC56751SUl2.range;
                                                                    if (string != null && num != null) {
                                                                        i = 2132029917;
                                                                        objArr = new Object[]{string, num};
                                                                        string2 = context.getString(i, objArr);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 22:
                                                                    i2 = 2132029902;
                                                                    string2 = C18N.A0t(context, i2);
                                                                    break;
                                                            }
                                                        }
                                                        sn1 = sn12;
                                                        btr = new BTR(arrayListA1H, string2, 27);
                                                        break;
                                                    }
                                                }
                                                break;
                                            case 3:
                                            case 4:
                                            case 5:
                                            case 6:
                                            case 7:
                                            case 8:
                                            case 9:
                                            case 10:
                                                context = sn12.A00;
                                                c194929HhArr = new C194929Hh[4];
                                                String strA0t2 = C18N.A0t(context, 2132029919);
                                                C9YZ c9yz2 = C9YZ.A02;
                                                c194929HhArr[0] = new C194929Hh(null, null, c9yz2, null, strA0t2, null, null, null, null, 1016, 40L);
                                                c194929HhArr[1] = new C194929Hh(null, null, c9yz2, null, C18N.A0t(context, 2132029921), null, null, null, null, 1016, 41L);
                                                c194929HhArr[2] = new C194929Hh(null, null, c9yz2, null, C18N.A0t(context, 2132029920), null, null, null, null, 1016, 42L);
                                                c194929Hh = new C194929Hh(null, null, c9yz2, null, C18N.A0t(context, 2132029918), null, null, null, null, 1016, 43L);
                                                c = 3;
                                                c194929HhArr[c] = c194929Hh;
                                                arrayListA1H = AbstractC16250gj.A1H(c194929HhArr);
                                                if (!arrayListA1H.isEmpty()) {
                                                }
                                                break;
                                            case 11:
                                            case 12:
                                            case 13:
                                                context = sn12.A00;
                                                c194929HhArr = new C194929Hh[3];
                                                String strA0t3 = C18N.A0t(context, 2132029922);
                                                C9YZ c9yz3 = C9YZ.A02;
                                                c194929HhArr[0] = new C194929Hh(null, null, c9yz3, null, strA0t3, null, null, null, null, 1016, 50L);
                                                c194929HhArr[1] = new C194929Hh(null, null, c9yz3, null, C18N.A0t(context, 2132029924), null, null, null, null, 1016, 51L);
                                                c194929Hh = new C194929Hh(null, null, c9yz3, null, C18N.A0t(context, 2132029923), null, null, null, null, 1016, 52L);
                                                c = 2;
                                                c194929HhArr[c] = c194929Hh;
                                                arrayListA1H = AbstractC16250gj.A1H(c194929HhArr);
                                                if (!arrayListA1H.isEmpty()) {
                                                }
                                                break;
                                            case 14:
                                                context = sn12.A00;
                                                String strA0t4 = C18N.A0t(context, 2132029906);
                                                C9YZ c9yz4 = C9YZ.A02;
                                                ArrayList arrayListA1E = AbstractC16250gj.A1E(new C194929Hh(null, null, c9yz4, null, strA0t4, null, null, null, null, 1016, 10L), new C194929Hh(null, null, c9yz4, null, C18N.A0t(context, 2132029908), null, null, null, null, 1016, 11L), new C194929Hh(null, null, c9yz4, null, C18N.A0t(context, 2132029907), null, null, null, null, 1016, 12L));
                                                arrayListA1H = arrayListA1E;
                                                if (string != null) {
                                                    arrayListA1H = arrayListA1E;
                                                    if (string.length() != 0) {
                                                        arrayListA1E.add(new C194929Hh(null, null, c9yz4, null, AbstractC165627oS.A14(context, string, 2132029905), null, null, null, null, 1016, 13L));
                                                        arrayListA1H = arrayListA1E;
                                                    }
                                                }
                                                if (!arrayListA1H.isEmpty()) {
                                                }
                                                break;
                                            case 15:
                                            case 16:
                                            case 17:
                                            case 18:
                                            case 19:
                                            case 20:
                                            case 21:
                                                context = sn12.A00;
                                                c194929HhArr = new C194929Hh[3];
                                                String strA0t5 = C18N.A0t(context, 2132029914);
                                                C9YZ c9yz5 = C9YZ.A02;
                                                c194929HhArr[0] = new C194929Hh(null, null, c9yz5, null, strA0t5, null, null, null, null, 1016, 60L);
                                                c194929HhArr[1] = new C194929Hh(null, null, c9yz5, null, C18N.A0t(context, 2132029916), null, null, null, null, 1016, 61L);
                                                c194929Hh = new C194929Hh(null, null, c9yz5, null, C18N.A0t(context, 2132029915), null, null, null, null, 1016, 62L);
                                                c = 2;
                                                c194929HhArr[c] = c194929Hh;
                                                arrayListA1H = AbstractC16250gj.A1H(c194929HhArr);
                                                if (!arrayListA1H.isEmpty()) {
                                                }
                                                break;
                                            case 22:
                                                context = sn12.A00;
                                                c194929HhArr = new C194929Hh[4];
                                                String strA0t6 = C18N.A0t(context, 2132029911);
                                                C9YZ c9yz6 = C9YZ.A02;
                                                c194929HhArr[0] = new C194929Hh(null, null, c9yz6, null, strA0t6, null, null, null, null, 1016, 70L);
                                                c194929HhArr[1] = new C194929Hh(null, null, c9yz6, null, C18N.A0t(context, 2132029913), null, null, null, null, 1016, 71L);
                                                c194929HhArr[2] = new C194929Hh(null, null, c9yz6, null, C18N.A0t(context, 2132029912), null, null, null, null, 1016, 72L);
                                                c194929Hh = new C194929Hh(null, null, c9yz6, null, C18N.A0t(context, 2132029910), null, null, null, null, 1016, 73L);
                                                c = 3;
                                                c194929HhArr[c] = c194929Hh;
                                                arrayListA1H = AbstractC16250gj.A1H(c194929HhArr);
                                                if (!arrayListA1H.isEmpty()) {
                                                }
                                                break;
                                        }
                                    }
                                    return;
                                }
                                int count2 = interfaceC165077nI2.getCount();
                                while (true) {
                                    count2--;
                                    if (-1 >= count2) {
                                        break;
                                    } else if (!interfaceC165077nI2.BV5(count2)) {
                                        if (Long.valueOf(interfaceC165077nI2.BJp(count2)) == null) {
                                        }
                                    }
                                }
                                if (!C18N.A1X(C1CO.A03(), 72343651744819307L)) {
                                    return;
                                }
                                BTR btr2 = new BTR(A00(sn12.A00, string, 0L), 2);
                                sn1 = sn12;
                                btr = btr2;
                                break;
                            } else {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                C24750yX.A0G(c112255Nq, 0);
                ?? r2 = (C5O5) this.A00;
                C5O7 c5o73 = (C5O7) c112255Nq.A00.A04;
                if (c5o73 == null || (c112415Ol2 = c5o73.A06) == null || (interfaceC165077nI3 = c112415Ol2.A04) == null || interfaceC165077nI3.getCount() == 0 || c112415Ol2.A00 != 4) {
                    return;
                }
                ECS ecs2 = (ECS) c5o73.A04;
                if (C18N.A04(ecs2) == 0 || !C18O.A1Y(ecs2.mResultSet.getNullableBoolean(0, 79), true)) {
                    return;
                }
                int count3 = interfaceC165077nI3.getCount();
                do {
                    count3--;
                    if (-1 >= count3) {
                        return;
                    }
                } while (interfaceC165077nI3.BV5(count3));
                if (C6DK.A01(Integer.valueOf(interfaceC165077nI3.BCy(count3))) != C2ZY.A08 || (strAzS = interfaceC165077nI3.AzS(count3)) == null) {
                    return;
                }
                ?? A01 = ((LBZ) C273418w.A0D(r2.A00)).A01(r2.A01, strAzS, r2.A05.A00.A0w());
                if (!C24750yX.areEqual(r2.A02, A01)) {
                    r2.A02 = A01;
                    sn1 = r2;
                    btr = A01;
                    break;
                } else {
                    return;
                }
                break;
        }
        sn1.A09(btr);
    }
}
