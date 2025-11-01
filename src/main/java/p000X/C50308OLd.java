package p000X;

import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyCommonApiKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.OLd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50308OLd extends C0V6 implements Function2 {

    /* renamed from: $t */
    public final int f3042$t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50308OLd(C26063CQg c26063CQg, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.A06 = c26063CQg;
        this.A05 = list;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f3042$t != 0) {
            C50308OLd c50308OLd = new C50308OLd((C26063CQg) this.A06, (List) this.A05, interfaceC09350Kg);
            c50308OLd.A01 = obj;
            return c50308OLd;
        }
        C4D0 c4d0 = (C4D0) this.A05;
        Function3 function3 = (Function3) this.A06;
        C50308OLd c50308OLd2 = new C50308OLd((PressGestureScopeImpl) this.A02, interfaceC09350Kg, (Function1) this.A01, function3, c4d0);
        c50308OLd2.A03 = obj;
        return c50308OLd2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C50308OLd) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0074 -> B:8:0x0021). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC60174UCe interfaceC60174UCe;
        InterfaceC880948m interfaceC880948mA02;
        C57329SlT c57329SlT;
        C0PY c0py;
        Iterator it;
        Object objA02 = obj;
        if (this.f3042$t != 0) {
            C0AY c0ay = C0AY.A02;
            int i = this.A00;
            if (i == 0) {
                C0AX.A01(obj);
                c0py = (C0PY) this.A01;
                it = EbPasskeyCommonApiKt.A01((C26063CQg) this.A06).iterator();
                if (it.hasNext()) {
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                Iterator itA10 = (Iterator) this.A04;
                C46076Lpd c46076Lpd = (C46076Lpd) this.A03;
                it = (Iterator) this.A02;
                c0py = (C0PY) this.A01;
                C0AX.A01(obj);
                while (itA10.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(itA10);
                    C46084Lpl c46084Lpl = (C46084Lpl) c03rA12.first;
                    Object obj2 = c03rA12.second;
                    if (C24750yX.areEqual(c46084Lpl.A02, c46076Lpd.A04) && C24750yX.areEqual(c46084Lpl.A01, c46076Lpd.A02)) {
                        C0MK c0mk = new C0MK(c46076Lpd, c46084Lpl, obj2);
                        this.A01 = c0py;
                        this.A02 = it;
                        this.A03 = c46076Lpd;
                        this.A04 = itA10;
                        this.A00 = 1;
                        if (c0py.A00(c0mk, this) == c0ay) {
                            return c0ay;
                        }
                    }
                }
                if (it.hasNext()) {
                    c46076Lpd = (C46076Lpd) it.next();
                    itA10 = AbstractC22353AkE.A10(this.A05);
                    while (itA10.hasNext()) {
                    }
                    if (it.hasNext()) {
                    }
                }
            }
        } else {
            C0AY c0ay2 = C0AY.A02;
            int i2 = this.A00;
            if (i2 == 0) {
                C0AX.A01(obj);
                interfaceC60174UCe = (InterfaceC60174UCe) this.A03;
                C4D0 c4d0 = (C4D0) this.A05;
                Function3 function3 = TapGestureDetectorKt.A00;
                interfaceC880948mA02 = AbstractC42681u7.A02(C0RG.A0N, null, new C44832L7p(this.A02, null, 11), c4d0, 1);
                this.A03 = interfaceC60174UCe;
                this.A04 = interfaceC880948mA02;
                this.A00 = 1;
                objA02 = TapGestureDetectorKt.A02(interfaceC60174UCe, SUB.A04, this, true);
                if (objA02 == c0ay2) {
                    return c0ay2;
                }
            } else if (i2 != 1) {
                interfaceC880948mA02 = (InterfaceC880948m) this.A03;
                C0AX.A01(obj);
                c57329SlT = (C57329SlT) objA02;
                if (c57329SlT != null) {
                    C4D0 c4d02 = (C4D0) this.A05;
                    TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.A02, null, 9), c4d02, interfaceC880948mA02);
                } else {
                    c57329SlT.A00();
                    C4D0 c4d03 = (C4D0) this.A05;
                    TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.A02, null, 10), c4d03, interfaceC880948mA02);
                    Function1 function1 = (Function1) this.A01;
                    if (function1 != null) {
                        function1.invoke(new C58570TUn(c57329SlT.A04));
                    }
                }
            } else {
                interfaceC880948mA02 = (InterfaceC880948m) this.A04;
                interfaceC60174UCe = (InterfaceC60174UCe) this.A03;
                C0AX.A01(obj);
            }
            C57329SlT c57329SlT2 = (C57329SlT) objA02;
            c57329SlT2.A00();
            Function3 function32 = (Function3) this.A06;
            if (function32 != TapGestureDetectorKt.A00) {
                C4D0 c4d04 = (C4D0) this.A05;
                TapGestureDetectorKt.A04(C0RG.A0N, new C22389Akp((PressGestureScopeImpl) this.A02, c57329SlT2, (InterfaceC09350Kg) null, function32, 7), c4d04, interfaceC880948mA02);
            }
            this.A03 = interfaceC880948mA02;
            this.A04 = null;
            this.A00 = 2;
            objA02 = TapGestureDetectorKt.A01(interfaceC60174UCe, SUB.A04, this);
            if (objA02 == c0ay2) {
                return c0ay2;
            }
            c57329SlT = (C57329SlT) objA02;
            if (c57329SlT != null) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C50308OLd(PressGestureScopeImpl pressGestureScopeImpl, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, Function3 function3, C4D0 c4d0) {
        super(2, interfaceC09350Kg);
        this.A05 = c4d0;
        this.A06 = function3;
        this.A01 = function1;
        this.A02 = pressGestureScopeImpl;
    }
}
