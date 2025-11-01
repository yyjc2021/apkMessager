package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* renamed from: X.2uC */
/* loaded from: classes2.dex */
public final class C63532uC implements InterfaceC76143eZ {

    /* renamed from: $t */
    public final int f233$t;
    public final Object A00;

    public C63532uC(Object obj, int i) {
        this.f233$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        Runnable runnable;
        if (this.f233$t != 0) {
            C33881cw c33881cw = ((C40681qD) this.A00).A00;
            if (c33881cw != null) {
                c33881cw.A00();
                return;
            }
            return;
        }
        final C1tZ c1tZ = (C1tZ) this.A00;
        if (((C40691qE) C273418w.A0D(c1tZ.A03)).A05("auto_messenger_block_tabs")) {
            c1tZ.A01 = false;
            runnable = new Runnable() { // from class: X.3Wi
                public static final String __redex_internal_original_name = "ZeroRatingTabGatingController$dialtoneStateChangedListener$1$onAfterDialtoneStateChanged$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C33951d4 c33951d4 = c1tZ.A00;
                    if (c33951d4 != null) {
                        c33951d4.A00.A1g();
                    }
                }
            };
        } else {
            c1tZ.A01 = true;
            runnable = new Runnable() { // from class: X.3Wj
                public static final String __redex_internal_original_name = "ZeroRatingTabGatingController$dialtoneStateChangedListener$1$onAfterDialtoneStateChanged$2";

                @Override // java.lang.Runnable
                public final void run() {
                    C33951d4 c33951d4 = c1tZ.A00;
                    if (c33951d4 != null) {
                        C33891cx c33891cx = c33951d4.A00;
                        if (C33891cx.A0N(c33891cx, c33891cx.A1X())) {
                            c33891cx.A1g();
                            return;
                        }
                        C02M.A05("M4TabNavigationFragment.updateTabFragmentAllowingStateLoss", -1446911007);
                        try {
                            if (c33891cx.A0B == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C34701ea c34701ea = c33891cx.A06;
                            if (c34701ea == null) {
                                C24750yX.A0O("fragmentPresenter");
                            } else {
                                C0X0 childFragmentManager = c33891cx.getChildFragmentManager();
                                C24750yX.A0C(childFragmentManager);
                                C34851ep c34851ep = c33891cx.A07;
                                if (c34851ep != null) {
                                    int i = c33891cx.A00;
                                    InterfaceC76553fX interfaceC76553fXA04 = C33891cx.A04(c33891cx);
                                    EnumC34711eb enumC34711eb = (EnumC34711eb) c34851ep.A00.get(i);
                                    C0A7 c0a7 = new C0A7(childFragmentManager);
                                    C34701ea.A01(c0a7, childFragmentManager, c34851ep, enumC34711eb);
                                    C34701ea.A00(null, c0a7, childFragmentManager, c34701ea, interfaceC76553fXA04, enumC34711eb);
                                    c0a7.A07();
                                    childFragmentManager.A0s();
                                    C24750yX.A0G(enumC34711eb, 1);
                                    Fragment fragmentA0a = childFragmentManager.A0a(enumC34711eb.name());
                                    if (fragmentA0a != null) {
                                        fragmentA0a.setUserVisibleHint(true);
                                    }
                                    C02M.A00(-1303034120);
                                    return;
                                }
                                C24750yX.A0O("tabConfiguration");
                            }
                        } catch (Throwable th) {
                            C02M.A00(1082935530);
                            throw th;
                        }
                    }
                }
            };
        }
        AbstractC70243Kc.A00(runnable);
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }
}
