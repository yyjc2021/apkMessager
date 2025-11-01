package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Re1 */
/* loaded from: classes10.dex */
public final class C55251Re1 extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f3242$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C55251Re1(Object obj, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        this.f3242$t = i;
        switch (i) {
            case 0:
            case 2:
                str = "onPrepareKeyboardChange(Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPrepareKeyboardChange";
                break;
            case 1:
            default:
                str = "onKeyboardHeightChanged(I)V";
                i2 = 0;
                i3 = 1;
                str2 = "onKeyboardHeightChanged";
                break;
        }
        super(i3, obj, C6HL.class, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (1 - this.f3242$t != 0) {
            boolean zA1U = AnonymousClass001.A1U(obj);
            Iterator it = C6HL.A01.iterator();
            while (it.hasNext()) {
                ((InterfaceC55863RrH) it.next()).CLr(zA1U);
            }
        } else {
            int iA01 = AnonymousClass001.A01(obj);
            Iterator it2 = C6HL.A01.iterator();
            while (it2.hasNext()) {
                ((InterfaceC55863RrH) it2.next()).CB0(iA01);
            }
        }
        return C0Es.A00;
    }
}
