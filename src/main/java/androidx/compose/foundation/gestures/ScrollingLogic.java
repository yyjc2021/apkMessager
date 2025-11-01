package androidx.compose.foundation.gestures;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.privacy.e2ee.KeyPairVersion;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56225RyY;
import p000X.AbstractC58722TbZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C10700Qz;
import p000X.C22389Akp;
import p000X.C22460Am0;
import p000X.C58566TSu;
import p000X.C58570TUn;
import p000X.C58586TYi;
import p000X.EnumC39729Ity;
import p000X.EnumC56735STs;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60046U5g;
import p000X.InterfaceC60047U5h;
import p000X.InterfaceC60048U5i;
import p000X.InterfaceC60138UAd;
import p000X.TVU;
import p000X.U7J;
import p000X.U7L;
import p000X.U7M;

/* loaded from: classes11.dex */
public final class ScrollingLogic implements U7L {
    public int A00;
    public U7J A01;
    public InterfaceC60047U5h A02;
    public InterfaceC60048U5i A03;
    public EnumC56735STs A04;
    public U7M A05;
    public InterfaceC60138UAd A06;
    public C58586TYi A07;
    public NestedScrollDispatcher A08;
    public Function0 A09;
    public Function1 A0A;
    public boolean A0B;
    public boolean A0C;

    public static final long A00(U7M u7m, ScrollingLogic scrollingLogic, int i, long j) {
        NestedScrollNode nestedScrollNodeA00 = NestedScrollDispatcher.A00(scrollingLogic.A08);
        long jCLX = nestedScrollNodeA00 != null ? nestedScrollNodeA00.CLX(j, i) : 0L;
        long jA01 = C58570TUn.A01(j, jCLX);
        long jA03 = scrollingLogic.A03(scrollingLogic.A02(u7m.Cu9(scrollingLogic.A01(scrollingLogic.A03(scrollingLogic.A04(jA01))))));
        AbstractC58722TbZ abstractC58722TbZ = (AbstractC58722TbZ) scrollingLogic.A03;
        if (abstractC58722TbZ.A09) {
            ViewTreeObserver viewTreeObserver = ((View) TVU.A05(abstractC58722TbZ)).getViewTreeObserver();
            try {
                Method declaredMethod = AndroidComposeView.A1R;
                if (declaredMethod == null) {
                    declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    AndroidComposeView.A1R = declaredMethod;
                }
                declaredMethod.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long jA012 = C58570TUn.A01(jA01, jA03);
        NestedScrollNode nestedScrollNodeA002 = NestedScrollDispatcher.A00(scrollingLogic.A08);
        return C58570TUn.A02(C58570TUn.A02(jCLX, jA03), nestedScrollNodeA002 != null ? nestedScrollNodeA002.CLT(jA03, jA012, i) : 0L);
    }

    public final float A01(long j) {
        return Float.intBitsToFloat((int) (this.A04 == EnumC56735STs.A02 ? j >> 32 : j & KeyPairVersion.UINT32MAX));
    }

    public final long A02(float f) {
        long jA0H;
        int iFloatToRawIntBits;
        if (f == 0.0f) {
            return 0L;
        }
        if (this.A04 == EnumC56735STs.A02) {
            jA0H = AbstractC56224RyX.A0H(f);
            iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
        } else {
            jA0H = AbstractC56224RyX.A0H(0.0f);
            iFloatToRawIntBits = Float.floatToRawIntBits(f);
        }
        return (jA0H << 32) | (KeyPairVersion.UINT32MAX & iFloatToRawIntBits);
    }

    public final long A03(long j) {
        return this.A0C ? C58570TUn.A00(-1.0f, j) : j;
    }

    public final long A04(long j) {
        char c = this.A04 == EnumC56735STs.A02 ? (char) 1 : (char) 2;
        return AbstractC56225RyY.A0O((c & 1) != 0 ? AbstractC36440HSv.A00(j) : 0.0f, (c & 2) != 0 ? AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, j) : 0.0f);
    }

    @NeverInline
    public final Object A05(EnumC39729Ity enumC39729Ity, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        Object objCu8 = this.A06.Cu8(enumC39729Ity, interfaceC09350Kg, new C22389Akp(this, function2, (InterfaceC09350Kg) null, 6, 42));
        return objCu8 != C0AY.A02 ? C0Es.A00 : objCu8;
    }

    public final Object A06(InterfaceC09350Kg interfaceC09350Kg, long j, boolean z) {
        if (!z || (!(this.A02 instanceof InterfaceC60046U5g))) {
            char c = this.A04 == EnumC56735STs.A02 ? (char) 1 : (char) 2;
            long jA0O = AbstractC56225RyY.A0O((c & 1) != 0 ? AbstractC36440HSv.A00(j) : 0.0f, (c & 2) != 0 ? AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, j) : 0.0f);
            ScrollingLogic$onScrollStopped$performFling$1 scrollingLogic$onScrollStopped$performFling$1 = new ScrollingLogic$onScrollStopped$performFling$1(this, null);
            U7J u7j = this.A01;
            Object objInvoke = (u7j == null || !(this.A06.Adq() || this.A06.Adp())) ? scrollingLogic$onScrollStopped$performFling$1.invoke(new C58566TSu(jA0O), interfaceC09350Kg) : u7j.A9I(interfaceC09350Kg, scrollingLogic$onScrollStopped$performFling$1, jA0O);
            if (objInvoke == C0AY.A02) {
                return objInvoke;
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0027  */
    @Override // p000X.U7L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object AP8(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C22460Am0 c22460Am0;
        C10700Qz c10700Qz;
        if (C22460Am0.A02(4, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 4);
            }
        }
        Object obj = c22460Am0.A02;
        Object obj2 = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                c10700Qz = new C10700Qz();
                c10700Qz.element = j;
                this.A0B = true;
                EnumC39729Ity enumC39729Ity = EnumC39729Ity.A02;
                Function2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this, null, c10700Qz, j);
                c22460Am0.A01 = c10700Qz;
                c22460Am0.A00 = 1;
                if (A05(enumC39729Ity, c22460Am0, scrollingLogic$doFlingAnimation$2) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c10700Qz = (C10700Qz) c22460Am0.A01;
                C0AX.A01(obj);
            }
            this.A0B = false;
            return new C58566TSu(c10700Qz.element);
        } catch (Throwable th) {
            this.A0B = false;
            throw th;
        }
    }
}
