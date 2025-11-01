package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2r1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61722r1 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f103$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61722r1(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f103$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        switch (this.f103$t) {
            case 0:
                C61722r1 c61722r1 = new C61722r1(interfaceC09350Kg, (C0WF) this.A02);
                c61722r1.A01 = obj;
                return c61722r1;
            case 1:
                return new C61722r1(this.A02, this.A01, interfaceC09350Kg, 1);
            default:
                return new C61722r1(this.A02, this.A01, interfaceC09350Kg, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C61722r1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f103$t;
        C0AY c0ay = C0AY.A02;
        int i2 = this.A00;
        switch (i) {
            case 0:
                if (i2 != 0) {
                    C0AX.A01(obj);
                } else {
                    if (obj instanceof C0AK) {
                        C0AX.A01(obj);
                    }
                    Object obj2 = this.A01;
                    InterfaceC12090Wz interfaceC12090Wz = (InterfaceC12090Wz) this.A02;
                    HT9 ht9 = new HT9(obj2, 1);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(ht9, this) == c0ay) {
                        return c0ay;
                    }
                }
                throw new C20440pp();
            case 1:
                boolean z = obj instanceof C0AK;
                if (i2 == 0) {
                    if (z) {
                        C0AX.A01(obj);
                    }
                    C34871er c34871er = (C34871er) this.A01;
                    CallerContext callerContext = C34871er.A1R;
                    if (c34871er.A09 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602527359047976L);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, jAxI) == c0ay) {
                        return c0ay;
                    }
                } else if (z) {
                    C0AX.A01(obj);
                }
                C34871er.A0D((C34871er) this.A01, false);
                break;
            default:
                if (i2 != 0) {
                    C0AX.A01(obj);
                    break;
                } else {
                    if (obj instanceof C0AK) {
                        C0AX.A01(obj);
                    }
                    Fragment fragment = (Fragment) this.A01;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C22378Ake c22378Ake = new C22378Ake(this.A02, fragment, (InterfaceC09350Kg) null, 41, 42);
                    this.A00 = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22378Ake, this) == c0ay) {
                        return c0ay;
                    }
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61722r1(InterfaceC09350Kg interfaceC09350Kg, C0WF c0wf) {
        super(2, interfaceC09350Kg);
        this.f103$t = 0;
        this.A02 = c0wf;
    }
}
