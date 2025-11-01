package p000X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.MiJ */
/* loaded from: classes9.dex */
public abstract class AbstractC47449MiJ {
    public static final void A00(Context context, MU6 mu6, InterfaceC30062E6z interfaceC30062E6z, AnonymousClass473 anonymousClass473, Function0 function0) {
        Class<?> cls;
        Class<?> cls2;
        Pair[] pairArr;
        boolean zA0U = C24750yX.A0U(context, anonymousClass473);
        C24750yX.A0G(interfaceC30062E6z, 3);
        C07260Aa.A04(function0, zA0U ? 1 : 0);
        NH1 nh1 = mu6.A00;
        Integer num = nh1.A0K;
        MZX mzx = new MZX();
        mzx.A01 = anonymousClass473;
        mzx.A02 = num;
        mzx.A00 = interfaceC30062E6z;
        mzx.A03 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (mu6.A02 != null && !(nh1.A0G instanceof LE0)) {
            throw AnonymousClass001.A0P("Container transition is only supported for full screen");
        }
        if (!(nh1.A0G instanceof LE0)) {
            MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = new MsgCdsBottomSheetFragment();
            Bundle bundleA0G = msgCdsBottomSheetFragment.mArguments;
            if (bundleA0G == null) {
                bundleA0G = C18N.A0G();
            }
            AbstractC48465N6f.A01(bundleA0G, mzx, mu6);
            msgCdsBottomSheetFragment.setArguments(bundleA0G);
            if (AbstractC31971Xk.A00(context)) {
                InterfaceC44163Ks7 interfaceC44163Ks7 = mu6.A01;
                throw C18O.A0S("Unsupported navigation object set: ", (interfaceC44163Ks7 == null || (cls = interfaceC44163Ks7.getClass()) == null) ? null : cls.getSimpleName(), ". Please use MsgContentViewManagerNavigationObjectSet or MsgFragmentManagerNavigationObjectSet.");
            }
            Activity activityA00 = LBN.A00(context);
            if (!(activityA00 instanceof FragmentActivity)) {
                throw AnonymousClass001.A0P("Unable to launch CDS bottomsheet dialog fragment without FragmentActivity!");
            }
            NKK.A00(msgCdsBottomSheetFragment, (FragmentActivity) activityA00, new OMP(NKK.A00, 2), zA0U);
            return;
        }
        if (AbstractC31971Xk.A00(context)) {
            InterfaceC44163Ks7 interfaceC44163Ks72 = mu6.A01;
            if (!(interfaceC44163Ks72 instanceof C28543DcX)) {
                throw C18O.A0S("Unsupported navigation object set: ", (interfaceC44163Ks72 == null || (cls2 = interfaceC44163Ks72.getClass()) == null) ? null : cls2.getSimpleName(), ". Please use MsgFullScreenNavigationObjectSet.");
            }
            Intent intentA00 = AbstractC47447MiH.A00(context, mu6.A00);
            AbstractC48465N6f.A00(intentA00, mzx, mu6);
            C28543DcX c28543DcX = (C28543DcX) interfaceC44163Ks72;
            FiV.A00(context, intentA00, c28543DcX.A00, c28543DcX.A02, c28543DcX.A01);
            AbstractC10200Or.A09(context, intentA00);
            return;
        }
        NH1 nh12 = mu6.A00;
        C48627NDb c48627NDb = mu6.A02;
        Intent intentA002 = AbstractC47447MiH.A00(context, nh12);
        AbstractC48465N6f.A00(intentA002, mzx, mu6);
        if (c48627NDb == null) {
            C09a c09aA00 = C09a.A00();
            C24750yX.A0C(c09aA00);
            c09aA00.A05().A0B(context, intentA002);
            return;
        }
        Activity activityA002 = LBN.A00(context);
        if (!(activityA002 instanceof FragmentActivity)) {
            throw AnonymousClass001.A0P("Unable to launch activity with multiple shared element transition without FragmentActivity!");
        }
        C82663sU[] c82663sUArr = c48627NDb.A04;
        AbstractC165627oS.A1R(activityA002, c82663sUArr, 3);
        C09a c09aA002 = C09a.A00();
        C24750yX.A0C(c09aA002);
        C070909i c070909iA05 = c09aA002.A05();
        C82663sU[] c82663sUArr2 = (C82663sU[]) Arrays.copyOf(c82663sUArr, c82663sUArr.length);
        C15U c15uA03 = C10C.A03(context, intentA002, c070909iA05);
        Intent intentA003 = C10C.A00(context, intentA002, c070909iA05);
        if (intentA003 != null) {
            C10C.A05(context, intentA002, intentA003, c070909iA05, c15uA03);
            if (c82663sUArr2 != null) {
                int length = c82663sUArr2.length;
                pairArr = new Pair[length];
                for (int i = 0; i < length; i++) {
                    C82663sU c82663sU = c82663sUArr2[i];
                    pairArr[i] = Pair.create(c82663sU.A00, c82663sU.A01);
                }
            } else {
                pairArr = null;
            }
            ActivityOptions activityOptionsMakeSceneTransitionAnimation = ActivityOptions.makeSceneTransitionAnimation(activityA002, pairArr);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            context.startActivity(intentA003, C10C.A02(activityOptionsMakeSceneTransitionAnimation.toBundle(), c070909iA05.A00));
        }
    }
}
