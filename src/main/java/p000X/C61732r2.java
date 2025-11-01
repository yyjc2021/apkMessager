package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2r2 */
/* loaded from: classes2.dex */
public final class C61732r2 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f104$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61732r2(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f104$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A01 = obj3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        if (this.f104$t != 0) {
            obj4 = this.A02;
            obj2 = this.A03;
            obj3 = this.A01;
            i = 1;
        } else {
            obj2 = this.A03;
            obj3 = this.A01;
            obj4 = this.A02;
            i = 0;
        }
        return new C61732r2(obj4, obj2, obj3, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C61732r2) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f104$t;
        C0AY c0ay = C0AY.A02;
        if (i != 0) {
            int i2 = this.A00;
            if (i2 == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                EB7 eb7 = (EB7) AbstractC29061Hl.A06((AnonymousClass473) this.A02, 65623);
                this.A00 = 1;
                obj = eb7.ATl(this);
                if (obj == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
            }
            C36221hO c36221hO = (C36221hO) this.A03;
            C36221hO.A01((FbUserSession) this.A02, (C3HV) this.A01, c36221hO, (List) obj);
        } else {
            int i3 = this.A00;
            boolean z = obj instanceof C0AK;
            if (i3 == 0) {
                if (z) {
                    C0AX.A01(obj);
                }
                C2Ng c2Ng = (C2Ng) this.A03;
                if (c2Ng.A08) {
                    long j = c2Ng.A00;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, j) == c0ay) {
                        return c0ay;
                    }
                }
            } else if (i3 != 1) {
                if (z) {
                    C0AX.A01(obj);
                }
                ((C2JG) this.A02).A03(true);
            } else if (z) {
                C0AX.A01(obj);
            }
            ((C2JG) this.A01).A03(true);
            long j2 = ((C2Ng) this.A03).A01;
            this.A00 = 2;
            if (AbstractC43451vZ.A01(this, j2) == c0ay) {
                return c0ay;
            }
            ((C2JG) this.A02).A03(true);
        }
        return C0Es.A00;
    }
}
