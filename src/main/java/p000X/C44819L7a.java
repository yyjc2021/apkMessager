package p000X;

import androidx.lifecycle.LiveData;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.L7a, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44819L7a implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2638$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C44819L7a(Object obj, Object obj2, int i) {
        this.f2638$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        InterfaceC50857OfT interfaceC50857OfT;
        L80 l80;
        switch (this.f2638$t) {
            case 0:
                ((LiveData) this.A00).setValue(((Function1) this.A01).invoke(obj));
                return C0Es.A00;
            case 1:
                LiveData liveData = (LiveData) this.A00;
                C0BN c0bn = (C0BN) this.A01;
                Object value = liveData.getValue();
                if (c0bn.element || (value != null ? !value.equals(obj) : obj != null)) {
                    c0bn.element = false;
                    liveData.setValue(obj);
                }
                return C0Es.A00;
            case 2:
                C5KS c5ks = (C5KS) this.A00;
                obj2 = this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = c5ks.A00;
                break;
            case 3:
                C103304sH c103304sH = (C103304sH) this.A00;
                obj2 = this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = c103304sH.A00;
                break;
            case 4:
                C102914rH c102914rH = (C102914rH) this.A00;
                obj2 = this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = c102914rH.A00;
                break;
            case 5:
                C5KL c5kl = (C5KL) this.A00;
                obj2 = this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = c5kl.A00;
                break;
            case 6:
                C102894rF c102894rF = (C102894rF) this.A00;
                Object obj3 = this.A01;
                c102894rF.A00.A02((InterfaceC50857OfT) obj, obj3);
                return null;
            case 7:
                C06A c06a = (C06A) obj;
                C102894rF.A00(c06a, (InterfaceC50857OfT) this.A01, (C102894rF) this.A00);
                return C0Es.A00;
            case 8:
                C06A c06a2 = (C06A) obj;
                C102894rF.A01(c06a2, (InterfaceC50857OfT) this.A01, (C102894rF) this.A00);
                return C0Es.A00;
            case 9:
                C102894rF c102894rF2 = (C102894rF) this.A00;
                obj2 = this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = c102894rF2.A01;
                break;
            case 10:
                C103464se c103464se = (C103464se) this.A00;
                obj2 = this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = c103464se.A00;
                break;
            default:
                C3VO c3vo = (C3VO) this.A00;
                C4BV c4bv = (C4BV) this.A01;
                Throwable th = (Throwable) obj;
                if (th == null) {
                    c3vo.A00.set(c4bv.AfG());
                } else {
                    c3vo.A00(th);
                }
                return C0Es.A00;
        }
        l80.A02(interfaceC50857OfT, obj2);
        return null;
    }
}
