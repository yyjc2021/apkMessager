package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29126DnZ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1497$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29126DnZ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, int i2) {
        super(0);
        this.f1497$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A06 = obj3;
        this.A03 = obj4;
        this.A05 = obj5;
        this.A00 = i;
        this.A04 = obj6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (2 - this.f1497$t != 0) {
            C137236bs c137236bs = (C137236bs) this.A01;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            ThreadKey threadKey = (ThreadKey) this.A06;
            Object obj = this.A03;
            C21482AOk c21482AOk = new C21482AOk(fbUserSession, AbstractC22354AkF.A0G(), c137236bs, (AnonymousClass715) this.A04, (EBO) this.A05);
            if (obj != null) {
                Context context = c137236bs.A00;
                C18P.A1I(fbUserSession, threadKey);
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    c22367AkTA0G.A0N(context, fbUserSession, threadKey, c21482AOk);
                }
            }
            return C0Es.A00;
        }
        IO8 io8 = (IO8) this.A06;
        InterfaceC60216UDy interfaceC60216UDy = io8.A0I;
        int i = io8.A04;
        C39458IpM c39458IpM = (C39458IpM) AbstractC12100Xa.A0a(interfaceC60216UDy, i);
        Iterator<E> it = io8.A0H.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (C24750yX.areEqual(((JSK) it.next()).A00, c39458IpM != null ? c39458IpM.A03 : null)) {
                break;
            }
            i2++;
        }
        if (AbstractC165627oS.A1Y((C2JG) this.A03) && i2 > -1) {
            C2JG c2jg = (C2JG) this.A01;
            if (AbstractC165627oS.A08(c2jg) != i) {
                C2JG c2jg2 = (C2JG) this.A02;
                boolean zA1Y = AbstractC165627oS.A1Y(c2jg2);
                C120855mo c120855mo = (C120855mo) this.A05;
                int i3 = this.A00;
                if (zA1Y) {
                    c120855mo.A02(C0RG.A0C, i2, i3);
                } else {
                    c120855mo.A01(i2, i3);
                    c2jg2.A01();
                }
                c2jg.A05(new C43983Koa(io8, 15));
                ((C2JG) this.A04).A05(E3C.A00);
            }
        }
        return AbstractC165627oS.A0S(44);
    }
}
