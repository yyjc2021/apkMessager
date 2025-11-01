package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NOp {
    public static final ImmutableList A02;
    public static final ImmutableList A03;
    public static final ImmutableList A04;
    public static final ImmutableList A05;
    public static final ImmutableList A06;
    public static final ImmutableList A07;
    public static final ImmutableList A08;
    public static final ImmutableList A09;
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = AbstractC93734aB.A0b();

    static {
        Integer numA0s = AbstractC22354AkF.A0s();
        Integer numA10 = AbstractC93734aB.A10();
        Integer numA0m = AbstractC36436HSr.A0m();
        Integer numA11 = AbstractC165607oQ.A11();
        A03 = ImmutableList.m417of((Object) 101, (Object) 100, (Object) 102, (Object) numA10, (Object) numA0m, (Object) numA0s, (Object) numA11);
        ImmutableList immutableListM418of = ImmutableList.m418of((Object) 198, (Object) 101, (Object) 100, (Object) 102, (Object) numA10, (Object) numA0m, (Object) numA0s, (Object) numA11);
        C24750yX.A0C(immutableListM418of);
        A04 = immutableListM418of;
        A07 = ImmutableList.m417of((Object) 101, (Object) 100, (Object) 102, (Object) numA11, (Object) numA10, (Object) numA0m, (Object) numA0s);
        A08 = ImmutableList.m418of((Object) 198, (Object) 101, (Object) 100, (Object) 102, (Object) numA11, (Object) numA10, (Object) numA0m, (Object) numA0s);
        A02 = ImmutableList.m414of((Object) numA10, (Object) numA0m, (Object) numA0s, (Object) numA11);
        A05 = ImmutableList.m415of((Object) 198, (Object) numA10, (Object) numA0m, (Object) numA0s, (Object) numA11);
        A06 = ImmutableList.m414of((Object) numA11, (Object) numA10, (Object) numA0m, (Object) numA0s);
        A09 = ImmutableList.m415of((Object) 198, (Object) numA11, (Object) numA10, (Object) numA0m, (Object) numA0s);
    }

    public static final int A00(MJ8 mj8, NOp nOp, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        if (z8) {
            return 198;
        }
        if (mj8 != null) {
            if (mj8 == MJ8.PET_DAY) {
                return 52;
            }
            if (mj8 == MJ8.GRADUATION) {
                return 53;
            }
            if (mj8 == MJ8.MOTHERS_DAY) {
                return 54;
            }
        }
        C48266MyJ c48266MyJ = (C48266MyJ) AbstractC272018e.A05(131422);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C24750yX.A0G(fbUserSessionA02, 0);
        int i = C32391Zs.A00(fbUserSessionA02, (C32391Zs) C273418w.A0D(c48266MyJ.A00), 444910677).getInt("LAST_USED_MUSIC_STICKER_STYLE", -1);
        ImmutableList immutableListA04 = nOp.A04(z, z2, z3, z4, z5, z6);
        if (z3 && C18O.A1Z(immutableListA04, i)) {
            C0M4 c0m4 = nOp.A00.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            C28061Ce c28061Ce = AbstractC33643Ft4.A0i;
            if (fbSharedPreferencesA0R.Ac7(c28061Ce, false)) {
                C18P.A14(c0m4, c28061Ce, false);
                return i;
            }
        }
        return AnonymousClass001.A01(AbstractC93744aC.A0g(immutableListA04, A01(fbUserSessionA02, nOp, immutableListA04, z3, z2, z4, z5, z6, z, z7)));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0026 A[PHI: r5
      0x0026: PHI (r5v2 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:51:0x0024, B:49:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A01(FbUserSession fbUserSession, NOp nOp, ImmutableList immutableList, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        boolean z9;
        C18O.A1P(fbUserSession, 0, immutableList);
        if (!z) {
            z8 = nOp.A03(z3, z4) ? false : true;
        }
        C4A5 c4a5A03 = C1CO.A03();
        if (!z || z2) {
            z9 = false;
            if (z) {
                if (z5 && C18N.A1X(C1CO.A03(), 72340881490843703L) && z2) {
                    return immutableList.indexOf(201);
                }
            }
        } else {
            z9 = true;
            if (!C18N.A1X(c4a5A03, 72340881491302461L)) {
            }
        }
        if (z8 || z7 || z9) {
            return 0;
        }
        return (z && z5 && C18N.A1X(C1CO.A03(), 72340881490843703L) && !z6 && C18N.A1X(c4a5A03, 72340881491236924L)) ? 2 : 1;
    }

    private final ImmutableList A02(ImmutableList immutableList, int i) {
        int size;
        ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
        int iIndexOf = immutableList.indexOf(101);
        int iIndexOf2 = immutableList.indexOf(100);
        int iIndexOf3 = immutableList.indexOf(102);
        if (iIndexOf2 < iIndexOf3) {
            iIndexOf2 = iIndexOf3;
        }
        if (iIndexOf < iIndexOf2) {
            iIndexOf = iIndexOf2;
        }
        if (iIndexOf == arrayListA0v.size() - 1) {
            size = arrayListA0v.size() - 1;
        } else {
            Number number = (Number) arrayListA0v.get(0);
            if (number != null && number.intValue() == 198) {
                iIndexOf = Math.max(iIndexOf, 0);
            }
            size = iIndexOf + 1;
        }
        arrayListA0v.add(size, Integer.valueOf(i));
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(arrayListA0v);
        return C1C4.A01(builder);
    }

    private final boolean A03(boolean z, boolean z2) {
        if (z2 && C18N.A1X(AbstractC93744aC.A0L(this.A01), 36316091680434720L)) {
            return true;
        }
        return z && C18N.A1X(AbstractC93744aC.A0L(this.A01), 36316091680893476L);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A04(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        ImmutableList immutableListA02;
        boolean zA03 = A03(z4, z5);
        if (!z3 && !zA03) {
            immutableListA02 = z ? z2 ? A07 : A03 : z2 ? A06 : A02;
        } else if (!z) {
            immutableListA02 = z2 ? A09 : A05;
        } else {
            if (!z2) {
                immutableListA02 = A04;
                C24750yX.A0G(C1BN.A02(), 0);
                if (z3) {
                    if (z6 && C18N.A1X(C1CO.A03(), 72340881490843703L)) {
                        immutableListA02 = A02(immutableListA02, 201);
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (C18N.A1X(C1CO.A03(), 72342011067244684L)) {
                        AnonymousClass001.A1J(arrayListA0t, 51);
                    }
                    if (C18N.A1X(C1CO.A03(), 72342011067310221L)) {
                        AnonymousClass001.A1J(arrayListA0t, 52);
                    }
                    if (C18N.A1X(C1CO.A03(), 72342011067441295L)) {
                        AnonymousClass001.A1J(arrayListA0t, 53);
                    }
                    if (C18N.A1X(C1CO.A03(), 72342011067572369L)) {
                        AnonymousClass001.A1J(arrayListA0t, 54);
                    }
                    if (!arrayListA0t.isEmpty()) {
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            immutableListA02 = A02(immutableListA02, C18P.A08(it));
                        }
                    }
                }
                return immutableListA02;
            }
            immutableListA02 = A08;
        }
        C24750yX.A0F(immutableListA02);
        C24750yX.A0G(C1BN.A02(), 0);
        if (z3) {
        }
        return immutableListA02;
    }
}
