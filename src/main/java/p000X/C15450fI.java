package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C15450fI extends AbstractC15710fm {
    @NeverInline
    public C15450fI(InterfaceC16100gU interfaceC16100gU, Integer num) {
        this(interfaceC16100gU, AbstractC15710fm.A00(), num, false);
    }

    public C15450fI(InterfaceC16100gU interfaceC16100gU) {
        this(interfaceC16100gU, AbstractC15710fm.A00(), C0RG.A00, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0mL] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0mL] */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.0dW, java.lang.Object] */
    public C15450fI(InterfaceC16100gU interfaceC16100gU, AbstractC18500mL abstractC18500mL, Integer num, boolean z) {
        C10C c10cA05;
        C09a c09aA00;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            c10cA05 = C09a.A00().A05();
        } else if (iIntValue == 1) {
            c10cA05 = C09a.A00().A0D();
        } else {
            if (iIntValue == 2) {
                c09aA00 = C09a.A00();
                synchronized (c09aA00) {
                    C0FM c0fm = c09aA00.A03;
                    c10cA05 = c0fm;
                    if (c0fm == null) {
                        C0FH c0fh = c09aA00.A0B;
                        if (c0fh == null) {
                            c0fh = new C0FH(C23940wd.A0A, C23940wd.A09, C0RG.A0C);
                            c09aA00.A0B = c0fh;
                        }
                        C0FM c0fm2 = new C0FM(c0fh, null, ((C23940wd) c09aA00).A05, ((C23940wd) c09aA00).A06);
                        c09aA00.A03 = c0fm2;
                        c10cA05 = c0fm2;
                    }
                }
            } else if (iIntValue != 3) {
                c09aA00 = C09a.A00();
                synchronized (c09aA00) {
                    C0FN c0fn = c09aA00.A02;
                    c10cA05 = c0fn;
                    if (c0fn == null) {
                        C0FI c0fi = c09aA00.A0A;
                        if (c0fi == null) {
                            WeakReference weakReference = C0FI.A00;
                            c0fi = new C0FI(C23940wd.A0A, C23940wd.A09, true);
                            c09aA00.A0A = c0fi;
                        }
                        C0FN c0fn2 = new C0FN(c0fi, null, ((C23940wd) c09aA00).A05, ((C23940wd) c09aA00).A06);
                        c09aA00.A02 = c0fn2;
                        c10cA05 = c0fn2;
                    }
                }
            } else {
                c10cA05 = C09a.A00().A0B();
            }
        }
        if (!z) {
            AbstractC18500mL[] abstractC18500mLArr = {AbstractC15710fm.A00(), abstractC18500mL};
            abstractC18500mL = new C14390dW();
            abstractC18500mL.A00 = abstractC18500mLArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        super(c10cA05, new C15470fK().A00(), interfaceC16100gU, abstractC18500mL);
    }
}
