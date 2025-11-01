package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.bloks.messenger.bottomsheet.MSGBloksBottomSheetFragment;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.L7j */
/* loaded from: classes9.dex */
public final class C44827L7j {
    public static final Bundle A00(Context context, C46106LqV c46106LqV) {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        BR6 br6 = new BR6(awakeTimeSinceBootClock.now(), awakeTimeSinceBootClock.now(), C18O.A1W(HXU.A00(context), C0RG.A00), 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = c46106LqV.A03;
        HashMap map = new HashMap(c46106LqV.A06);
        Map map2 = c46106LqV.A05;
        HashMap map3 = new HashMap(map2);
        HashMap map4 = new HashMap(map2);
        int i = c46106LqV.A00;
        arrayListA0t.add(new C47898Mq8(br6, str));
        LGO lgo = new LGO(null, null, null, null, null, str, null, null, map, arrayListA0t, null, map4, map3, -1, i, -1L, -1L, false, false);
        C49946O5f c49946O5fA01 = A01(null, c46106LqV);
        AbstractC48679NHa.A00(context, str, null, lgo.A0C);
        Bundle bundleA0G = C18N.A0G();
        N4M.A01(bundleA0G, c49946O5fA01);
        LGO.A04(bundleA0G, lgo);
        return bundleA0G;
    }

    public static final C49946O5f A01(OZE oze, C46106LqV c46106LqV) {
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A00 = c46106LqV.A00;
        if (oze != null) {
            C49033NfO c49033NfO = (C49033NfO) oze;
            synchronized (c49033NfO) {
                if (!c49033NfO.A00) {
                    C48625NCy.A00(EnumC46650MKc.FETCHING_START, (C48625NCy) C273418w.A0D(c49033NfO.A01));
                }
            }
            c48198Mvn.A01 = oze;
        }
        HTZ htz = c46106LqV.A02;
        if (htz != null) {
            c48198Mvn.A05 = htz;
        }
        String str = c46106LqV.A04;
        if (str != null) {
            HTZ htz2 = new HTZ(13784);
            htz2.A06.put(45, str);
            htz2.A0K();
            c48198Mvn.A06 = htz2;
        }
        c48198Mvn.A0B = c46106LqV.A07;
        c48198Mvn.A03 = c46106LqV.A01;
        return new C49946O5f(c48198Mvn);
    }

    @NeverInline
    public static /* synthetic */ void A02(Context context, C0X0 c0x0, OT8 ot8, C44827L7j c44827L7j, C46106LqV c46106LqV, int i, int i2) {
        OT8 ot82 = ot8;
        if ((i2 & 16) != 0) {
            ot82 = null;
        }
        c44827L7j.A09(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), ot82, c46106LqV, i);
    }

    public static final void A05(Context context, OZE oze, C46106LqV c46106LqV) {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        BR6 br6 = new BR6(awakeTimeSinceBootClock.now(), awakeTimeSinceBootClock.now(), C18O.A1W(HXU.A00(context), C0RG.A00), 0);
        C49946O5f c49946O5fA01 = A01(oze, c46106LqV);
        String str = c46106LqV.A03;
        Map map = c46106LqV.A06;
        Map map2 = c46106LqV.A05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = c46106LqV.A00;
        arrayListA0t.add(new C47898Mq8(br6, str));
        L7Y.A01(context, c49946O5fA01, null, str, null, arrayListA0t, mapA0w, map2, map, i);
    }

    private final void A06(Context context, MSGBloksBottomSheetBehavior mSGBloksBottomSheetBehavior, OT8 ot8, InterfaceC50506OVx interfaceC50506OVx, C46106LqV c46106LqV, int i) {
        C49032NfN c49032NfN = new C49032NfN(ot8, interfaceC50506OVx);
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        Bundle bundleA00 = A00(context, c46106LqV);
        boolean z = mSGBloksBottomSheetBehavior.A00;
        boolean z2 = mSGBloksBottomSheetBehavior.A01;
        boolean z3 = mSGBloksBottomSheetBehavior.A02;
        MigColorScheme migColorScheme = c46106LqV.A01;
        Bundle bundleA0C = AbstractC22356AkH.A0C(bundleA00, 0);
        bundleA0C.putBundle("MSG_BLOKS_BOTTOM_SHEET_BUNDLE_KEY", bundleA00);
        bundleA0C.putBoolean("MSG_BLOKS_BOTTOM_SHEET_SHOULD_FIT_TO_CONTENT_KEY", false);
        bundleA0C.putInt("MSG_BLOKS_BOTTOM_SHEET_FIXED_HEIGHT_KEY", i);
        bundleA0C.putBoolean("MSG_BLOKS_IS_CANCELLABLE_KEY", z);
        bundleA0C.putBoolean("MSG_BLOKS_IS_DRAGGABLE_KEY", z2);
        bundleA0C.putBoolean("MSG_BLOKS_IS_HIDEABLE_KEY", z3);
        MSGBloksBottomSheetFragment mSGBloksBottomSheetFragment = new MSGBloksBottomSheetFragment();
        mSGBloksBottomSheetFragment.setArguments(bundleA0C);
        mSGBloksBottomSheetFragment.overrideColorScheme = migColorScheme;
        mSGBloksBottomSheetFragment.A00 = c49032NfN;
        interfaceC50506OVx.D9T(mSGBloksBottomSheetFragment);
    }

    public static /* synthetic */ void A07(Context context, OT8 ot8, C44827L7j c44827L7j, C46106LqV c46106LqV, InterfaceC875145m interfaceC875145m, int i, int i2) {
        OT8 ot82 = ot8;
        if ((i2 & 16) != 0) {
            ot82 = null;
        }
        MSGBloksBottomSheetBehavior mSGBloksBottomSheetBehavior = new MSGBloksBottomSheetBehavior(true, true, true);
        C24750yX.A0G(interfaceC875145m, 1);
        AbstractC93754aD.A13(context);
        NfP nfP = new NfP();
        nfP.A00 = interfaceC875145m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c44827L7j.A06(context, mSGBloksBottomSheetBehavior, ot82, nfP, c46106LqV, i);
    }

    public static void A08(Context context, N3I n3i) {
        ((C44827L7j) AbstractC272018e.A05(131714)).A0B(context, n3i.A00());
    }

    public final void A09(Context context, C0X0 c0x0, MSGBloksBottomSheetBehavior mSGBloksBottomSheetBehavior, OT8 ot8, C46106LqV c46106LqV, int i) {
        C24750yX.A0I(context, c0x0);
        AbstractC93754aD.A13(context);
        C49034NfQ c49034NfQ = new C49034NfQ();
        c49034NfQ.A00 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06(context, mSGBloksBottomSheetBehavior, ot8, c49034NfQ, c46106LqV, i);
    }

    public final void A0A(Context context, C0X0 c0x0, MSGBloksBottomSheetBehavior mSGBloksBottomSheetBehavior, OT8 ot8, C46106LqV c46106LqV, int i, int i2) {
        C24750yX.A0I(context, c0x0);
        AbstractC93754aD.A13(context);
        C49034NfQ c49034NfQ = new C49034NfQ();
        c49034NfQ.A00 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C49031NfM c49031NfM = new C49031NfM(ot8, c49034NfQ);
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        Bundle bundleA00 = A00(context, c46106LqV);
        boolean z = mSGBloksBottomSheetBehavior.A01;
        MigColorScheme migColorScheme = c46106LqV.A01;
        Bundle bundleA0C = AbstractC22356AkH.A0C(bundleA00, 0);
        bundleA0C.putBundle("MSG_BLOKS_BOTTOM_SHEET_BUNDLE_KEY", bundleA00);
        bundleA0C.putBoolean("MSG_BLOKS_BOTTOM_SHEET_SHOULD_FIT_TO_CONTENT_KEY", true);
        bundleA0C.putInt("MSG_BLOKS_BOTTOM_SHEET_DEFAULT_HEIGHT_KEY", i);
        bundleA0C.putInt("MSG_BLOKS_BOTTOM_SHEET_FIT_TO_PEEK_HEIGHT_KEY", i2);
        bundleA0C.putBoolean("MSG_BLOKS_IS_CANCELLABLE_KEY", true);
        bundleA0C.putBoolean("MSG_BLOKS_IS_DRAGGABLE_KEY", z);
        bundleA0C.putBoolean("MSG_BLOKS_IS_HIDEABLE_KEY", true);
        MSGBloksBottomSheetFragment mSGBloksBottomSheetFragment = new MSGBloksBottomSheetFragment();
        mSGBloksBottomSheetFragment.setArguments(bundleA0C);
        mSGBloksBottomSheetFragment.overrideColorScheme = migColorScheme;
        mSGBloksBottomSheetFragment.A00 = c49031NfM;
        c49034NfQ.D9T(mSGBloksBottomSheetFragment);
    }

    public final void A0B(Context context, C46106LqV c46106LqV) {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        A05(context, null, c46106LqV);
    }
}
