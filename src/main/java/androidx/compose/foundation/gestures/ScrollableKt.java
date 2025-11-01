package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C22460Am0;
import p000X.C23950we;
import p000X.C29048DmA;
import p000X.C58570TUn;
import p000X.C58588TYl;
import p000X.C58642TaF;
import p000X.C58756Tc8;
import p000X.C59820TyC;
import p000X.EnumC39729Ity;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60178UCi;
import p000X.U7M;
import p000X.UE2;

/* loaded from: classes11.dex */
public abstract class ScrollableKt {
    public static final Function1 A03 = new C59820TyC(24);
    public static final U7M A00 = new C58588TYl();
    public static final UE2 A01 = new C58642TaF();
    public static final InterfaceC60178UCi A02 = new C58756Tc8();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C22460Am0 c22460Am0;
        C23950we c23950we;
        ScrollingLogic scrollingLogic2 = scrollingLogic;
        if (C22460Am0.A02(3, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(3, interfaceC09350Kg);
            }
        }
        Object obj = c22460Am0.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c23950we = new C23950we();
            EnumC39729Ity enumC39729Ity = EnumC39729Ity.A02;
            C29048DmA c29048DmA = new C29048DmA(scrollingLogic2, null, c23950we, j);
            c22460Am0.A01 = scrollingLogic2;
            c22460Am0.A02 = c23950we;
            c22460Am0.A00 = 1;
            if (scrollingLogic2.A05(enumC39729Ity, c22460Am0, c29048DmA) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c23950we = (C23950we) c22460Am0.A02;
            scrollingLogic2 = (ScrollingLogic) c22460Am0.A01;
            C0AX.A01(obj);
        }
        return new C58570TUn(scrollingLogic2.A02(c23950we.element));
    }
}
