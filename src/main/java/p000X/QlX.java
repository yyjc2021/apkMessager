package p000X;

import android.os.Build;
import com.facebook.common.dextricks.Constants;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class QlX {
    public static final ArrayList A00(int i, int i2, boolean z, boolean z2) {
        try {
            return AnonymousClass001.A0v(QVB.A00.A00(Pfp.A0C, i, i2, z, z2, false));
        } catch (RuntimeException e) {
            C18960nH.A0Q("EncoderCheck", e, "hevc support check error");
            return AnonymousClass001.A0t();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList A01(C53733QZw c53733QZw, C54044Qmv c54044Qmv, Pf9 pf9, QSX qsx, boolean z) {
        ArrayList arrayListA02;
        C24750yX.A0G(qsx, 1);
        if (z && !qsx.A2F()) {
            return A03(qsx, false);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (pf9 != Pf9.A02) {
            if (AbstractC54082QoB.A08(c53733QZw, c54044Qmv, new int[]{7}) && A04(c54044Qmv, qsx)) {
                arrayListA0t.addAll(qsx.A2B() ? A02(qsx, 2, -1, true) : A02(qsx, 2, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, true));
            }
            if (Build.VERSION.SDK_INT >= 29 && AbstractC54082QoB.A08(c53733QZw, c54044Qmv, new int[]{6}) && A04(c54044Qmv, qsx) && qsx.A1n()) {
                boolean zA2B = qsx.A2B();
                boolean zA1o = qsx.A1o();
                arrayListA02 = zA2B ? A02(qsx, 2, -1, zA1o) : A02(qsx, 2, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, zA1o);
            }
            List listA1H = AbstractC16250gj.A1H(1024, 256, 64, 16);
            if (qsx.A2B()) {
                Iterator it = listA1H.iterator();
                while (it.hasNext()) {
                    arrayListA0t.addAll(A02(qsx, 1, C18P.A08(it), false));
                }
            } else {
                arrayListA0t.addAll(A02(qsx, 1, -1, false));
            }
            arrayListA0t.addAll(A03(qsx, false));
            if (qsx.A25()) {
                return arrayListA0t;
            }
            arrayListA0t.addAll(A03(qsx, true));
            return arrayListA0t;
        }
        arrayListA02 = A00(2, -1, true, true);
        arrayListA0t.addAll(arrayListA02);
        List listA1H2 = AbstractC16250gj.A1H(1024, 256, 64, 16);
        if (qsx.A2B()) {
        }
        arrayListA0t.addAll(A03(qsx, false));
        if (qsx.A25()) {
        }
    }

    public static final ArrayList A02(QSX qsx, int i, int i2, boolean z) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        if (!z) {
            arrayListA0t2 = A00(i, i2, !qsx.A20(), false);
        } else if (qsx.A1l()) {
            arrayListA0t2 = A00(i, i2, !qsx.A1q(), true);
        }
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A1a(arrayListA0t, it);
        }
        return arrayListA0t;
    }

    public static final ArrayList A03(QSX qsx, boolean z) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i = qsx.A2B() ? -1 : 256;
        if (qsx.A2B() || z) {
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            AnonymousClass001.A1J(arrayListA0t3, 8);
            AnonymousClass001.A1J(arrayListA0t3, 2);
            AnonymousClass001.A1J(arrayListA0t3, 1);
            Iterator it = arrayListA0t3.iterator();
            while (it.hasNext()) {
                arrayListA0t2.addAll(QVB.A00.A00(Pfp.A0B, C18P.A08(it), i, false, false, z));
            }
        } else {
            for (EnumC52165Pdv enumC52165Pdv : (EnumC52165Pdv[]) EnumC52165Pdv.A00.toArray(new EnumC52165Pdv[0])) {
                arrayListA0t2.add(Q8M.A00(enumC52165Pdv.toString()));
            }
        }
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next != null) {
                arrayListA0t.add(next);
            }
        }
        return arrayListA0t;
    }

    public static final boolean A04(C54044Qmv c54044Qmv, QSX qsx) {
        if (qsx.A0b()) {
            PfR pfR = PfR.A05;
            if (AbstractC54082QoB.A0A(pfR, c54044Qmv)) {
                if (!qsx.A2E()) {
                    return false;
                }
                if (c54044Qmv != null) {
                    Iterator itA10 = AnonymousClass001.A10(c54044Qmv.A0C(pfR));
                    while (itA10.hasNext()) {
                        Iterator itA102 = AbstractC22353AkE.A10(C18P.A0g(itA10));
                        while (itA102.hasNext()) {
                            MediaEffect mediaEffectA00 = C53906QiN.A00(itA102);
                            if (mediaEffectA00 instanceof P6T) {
                                throw AnonymousClass001.A0T("not implemented");
                            }
                            if (mediaEffectA00 instanceof P6M) {
                                throw AnonymousClass001.A0T("not implemented");
                            }
                            if (mediaEffectA00 instanceof P6L) {
                                throw AnonymousClass001.A0T("not implemented");
                            }
                            if (mediaEffectA00 instanceof P6N) {
                                throw AnonymousClass001.A0T("not implemented");
                            }
                            if ((mediaEffectA00 instanceof P6J) || (mediaEffectA00 instanceof P6K) || (mediaEffectA00 instanceof P6X) || (mediaEffectA00 instanceof P6Q) || (mediaEffectA00 instanceof P6R) || (mediaEffectA00 instanceof P6W) || (mediaEffectA00 instanceof P6V)) {
                                return false;
                            }
                            if (mediaEffectA00 instanceof P6P) {
                                InterfaceC22245AiP interfaceC22245AiP = ((P6P) mediaEffectA00).A00;
                                if (interfaceC22245AiP == null) {
                                    C24750yX.A0O("glRenderer");
                                    throw C0RU.createAndThrow();
                                }
                                if (!(interfaceC22245AiP instanceof InterfaceC55715RnG) || !((InterfaceC55715RnG) interfaceC22245AiP).BY5()) {
                                    return false;
                                }
                            } else {
                                if (mediaEffectA00 instanceof P6U) {
                                    throw AnonymousClass001.A0T("not implemented");
                                }
                                if (mediaEffectA00 instanceof P6S) {
                                    throw AnonymousClass001.A0T("not implemented");
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
