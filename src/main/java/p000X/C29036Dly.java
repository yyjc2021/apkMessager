package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dly, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29036Dly extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1456$t = 0;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29036Dly(Lifecycle lifecycle, Lifecycle.State state, C4D0 c4d0, Function2 function2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.A0A = lifecycle;
        this.A09 = state;
        this.A07 = c4d0;
        this.A08 = function2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f1456$t != 0) {
            return new C29036Dly((Lifecycle) this.A0A, (Lifecycle.State) this.A09, (C4D0) this.A07, (Function2) this.A08, interfaceC09350Kg);
        }
        InterfaceC90084Ig interfaceC90084Ig = (InterfaceC90084Ig) this.A09;
        CRZ crz = (CRZ) this.A06;
        return new C29036Dly((Context) this.A07, (FbUserSession) this.A08, (ThreadKey) this.A0A, crz, (UserKey) this.A01, interfaceC90084Ig, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29036Dly) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0097: IGET (r0 I:java.lang.Object) = (r11 I:X.03G) X.03G.element java.lang.Object, block:B:32:0x0097 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00a0: IGET (r1 I:java.lang.Object) = (r2 I:X.03G) X.03G.element java.lang.Object, block:B:35:0x00a0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [X.03G] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.03G] */
    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        C4BV c4bvA01;
        C0X0 c0x0BjJ;
        C34424GQq c34424GQq;
        FbUserSession fbUserSession;
        User user;
        C03G c03gA0x;
        C03G c03gA0x2;
        Object objAAi = obj;
        if (this.f1456$t != 0) {
            C0AY c0ay = C0AY.A02;
            int i = this.A00;
            try {
                if (i == 0) {
                    C0AX.A01(objAAi);
                    Lifecycle lifecycle = (Lifecycle) this.A0A;
                    if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                        c03gA0x = AbstractC22352AkD.A0x();
                        c03gA0x2 = AbstractC22352AkD.A0x();
                        Lifecycle.State state = (Lifecycle.State) this.A09;
                        C4D0 c4d0 = (C4D0) this.A07;
                        Function2 function2 = (Function2) this.A08;
                        this.A01 = c03gA0x;
                        this.A02 = c03gA0x2;
                        this.A03 = state;
                        this.A04 = lifecycle;
                        this.A05 = c4d0;
                        this.A06 = function2;
                        this.A00 = 1;
                        C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                        Lifecycle.Event.Companion companion = Lifecycle.Event.Companion;
                        int iA03 = AbstractC22359AkK.A03(state);
                        DGB dgb = new DGB(iA03 != 2 ? iA03 != 3 ? iA03 != 4 ? null : Lifecycle.Event.ON_RESUME : Lifecycle.Event.ON_START : Lifecycle.Event.ON_CREATE, companion.downFrom(state), function2, c03gA0x, c42811uKA0w, c4d0);
                        c03gA0x2.element = dgb;
                        lifecycle.addObserver(dgb);
                        if (c42811uKA0w.A0F() == c0ay) {
                            return c0ay;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c03gA0x2 = (C03G) this.A02;
                    c03gA0x = (C03G) this.A01;
                    C0AX.A01(objAAi);
                }
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c03gA0x.element;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                LifecycleObserver lifecycleObserver = (LifecycleObserver) c03gA0x2.element;
                if (lifecycleObserver != null) {
                    ((Lifecycle) this.A0A).removeObserver(lifecycleObserver);
                }
            } finally {
            }
        } else {
            C0AY c0ay2 = C0AY.A02;
            int i2 = this.A00;
            if (i2 == 0) {
                C0AX.A01(objAAi);
                Integer num = C0RG.A00;
                C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, AbstractC43031uk.A02(num), new C29049DmB(this.A07, this.A06, this.A08, this.A01, null, 19), AbstractC43031uk.A06(num));
                c4bvA01 = AbstractC42681u7.A01(num, AbstractC43031uk.A02(num), new C22556Anb(this.A0A, this.A06, (InterfaceC09350Kg) null, 43), AbstractC43031uk.A06(num));
                this.A02 = c4bvA01;
                this.A00 = 1;
                objAAi = c122715q4A01.AAi(this);
                if (objAAi == c0ay2) {
                    return c0ay2;
                }
            } else if (i2 != 1) {
                user = (User) this.A05;
                fbUserSession = (FbUserSession) this.A04;
                c34424GQq = (C34424GQq) this.A03;
                c0x0BjJ = (C0X0) this.A02;
                C0AX.A01(objAAi);
                c34424GQq.A07(c0x0BjJ, fbUserSession, (ThreadSummary) objAAi, FNA.A0G, user);
            } else {
                c4bvA01 = (C4BV) this.A02;
                C0AX.A01(objAAi);
            }
            User user2 = (User) objAAi;
            c0x0BjJ = ((InterfaceC90084Ig) this.A09).BjJ();
            if (user2 != null && c0x0BjJ != null) {
                c34424GQq = (C34424GQq) AbstractC93744aC.A0f(((CRZ) this.A06).A00, 99573);
                fbUserSession = (FbUserSession) this.A08;
                this.A02 = c0x0BjJ;
                this.A03 = c34424GQq;
                this.A04 = fbUserSession;
                this.A05 = user2;
                this.A00 = 2;
                Object objAAi2 = c4bvA01.AAi(this);
                if (objAAi2 == c0ay2) {
                    return c0ay2;
                }
                user = user2;
                objAAi = objAAi2;
                c34424GQq.A07(c0x0BjJ, fbUserSession, (ThreadSummary) objAAi, FNA.A0G, user);
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29036Dly(Context context, FbUserSession fbUserSession, ThreadKey threadKey, CRZ crz, UserKey userKey, InterfaceC90084Ig interfaceC90084Ig, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.A09 = interfaceC90084Ig;
        this.A06 = crz;
        this.A08 = fbUserSession;
        this.A01 = userKey;
        this.A07 = context;
        this.A0A = threadKey;
    }
}
