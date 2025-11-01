package p000X;

import android.content.res.Resources;
import java.util.Set;

/* renamed from: X.6AE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AE implements C68G {
    public static final C6AE A01 = new C6AE();
    public static final C273418w A00 = C273518x.A00(65574);
    public static final InterfaceC21907AcR A03 = C6AF.A00;
    public static final Set A02 = AbstractC061004r.A0G(new Integer[]{5, 7});

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws Resources.NotFoundException {
        String string;
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() == 0) {
            return null;
        }
        int i2 = 0;
        if (c6dj.AZp(0) != 7) {
            return null;
        }
        if (!AbstractC12100Xa.A15(A02, ecs.mResultSet.getNullableInteger(0, 178)) || (string = ecs.mResultSet.getString(0, 179)) == null) {
            return null;
        }
        C9YY c9yy = C9YY.A06;
        C9YY[] c9yyArrValues = C9YY.values();
        int length = c9yyArrValues.length;
        while (true) {
            if (i2 < length) {
                C9YY c9yy2 = c9yyArrValues[i2];
                String strName = c9yy2.name();
                if (strName != null && strName.equalsIgnoreCase(string)) {
                    c9yy = c9yy2;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        EnumC179168bY enumC179168bY = c9yy.category;
        C0M4 c0m4 = A00.A00;
        Resources resources = (Resources) c0m4.get();
        EnumC179168bY enumC179168bY2 = EnumC179168bY.A02;
        String strA0k = AbstractC93744aC.A0k(resources, enumC179168bY.A00(null));
        Integer numA02 = enumC179168bY.A02();
        return new C1725984g(enumC179168bY.A01(), strA0k, numA02 != null ? ((Resources) c0m4.get()).getString(numA02.intValue()) : null);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
