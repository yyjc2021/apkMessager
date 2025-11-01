package p000X;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* renamed from: X.2Rq */
/* loaded from: classes2.dex */
public abstract class AbstractC51872Rq {
    public static final Interpolator A00;
    public static final InterfaceC89594Fw A01;
    public static final InterfaceC89594Fw A02;
    public static final InterfaceC89594Fw A03;
    public static final EnumC51922Rv A04;

    static {
        C51912Ru c51912Ru = new C51912Ru(C51902Rt.A02);
        A03 = c51912Ru;
        A02 = new C51912Ru(C51902Rt.A03);
        A04 = EnumC51922Rv.LOCAL;
        A01 = c51912Ru;
        A00 = new AccelerateDecelerateInterpolator();
    }

    public static C51932Rw A00(EnumC51922Rv enumC51922Rv, String str) {
        Integer num;
        if (enumC51922Rv == EnumC51922Rv.GLOBAL) {
            num = C0RG.A0N;
        } else {
            if (enumC51922Rv != EnumC51922Rv.LOCAL) {
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(enumC51922Rv, "Unhandled TransitionKeyType ", AnonymousClass001.A0k()));
            }
            num = C0RG.A01;
        }
        C51932Rw c51932Rw = new C51932Rw();
        c51932Rw.A00 = new C51942Rx(num, str);
        return c51932Rw;
    }

    public static C51932Rw A01(EnumC51922Rv enumC51922Rv, String... strArr) {
        Integer num;
        if (enumC51922Rv == EnumC51922Rv.GLOBAL) {
            num = C0RG.A0Y;
        } else {
            if (enumC51922Rv != EnumC51922Rv.LOCAL) {
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(enumC51922Rv, "Unhandled TransitionKeyType ", AnonymousClass001.A0k()));
            }
            num = C0RG.A0C;
        }
        C51932Rw c51932Rw = new C51932Rw();
        c51932Rw.A00 = new C51942Rx(num, strArr);
        return c51932Rw;
    }

    public static C51932Rw A02(String str) {
        return A00(EnumC51922Rv.GLOBAL, str);
    }
}
