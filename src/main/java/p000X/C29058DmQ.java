package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmQ */
/* loaded from: classes6.dex */
public final class C29058DmQ extends C0NU implements C08Q {

    /* renamed from: $t */
    public final int f1478$t;
    public Object A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29058DmQ(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(4, interfaceC09350Kg);
        this.f1478$t = i;
        this.A03 = obj;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.f1478$t;
        C29058DmQ c29058DmQ = new C29058DmQ(this.A03, (InterfaceC09350Kg) obj4, AbstractC22358AkJ.A1Z(i) ? 1 : 0);
        c29058DmQ.A00 = obj;
        c29058DmQ.A01 = obj2;
        c29058DmQ.A02 = obj3;
        return c29058DmQ.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0132  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        E6B e6b;
        Object obj2;
        ThreadKey threadKey;
        COB cob;
        int i = this.f1478$t;
        C0AX.A01(obj);
        Object obj3 = this.A00;
        if (i != 0) {
            C41904JrQ c41904JrQ = (C41904JrQ) obj3;
            C41974Jss c41974Jss = (C41974Jss) this.A02;
            LinkedHashMap linkedHashMapA04 = C05A.A04(c41904JrQ.A02);
            if (c41974Jss != null && !c41974Jss.A06.isEmpty()) {
                linkedHashMapA04.put("featured_characters", c41974Jss);
            }
            return C41904JrQ.A00(c41904JrQ.A00, c41904JrQ.A01, TSj.A03(linkedHashMapA04));
        }
        C22606AoP c22606AoP = (C22606AoP) obj3;
        BTP btp = (BTP) this.A01;
        Object obj4 = this.A02;
        C23156Ay8 c23156Ay8 = (C23156Ay8) this.A03;
        if (c23156Ay8.A0L || AbstractC26254CaP.A00(c22606AoP)) {
            z = obj4 == COB.A03;
        }
        c23156Ay8.A0L = z;
        c23156Ay8.A0E.getValue();
        C23924BRb c23924BRb = (C23924BRb) AbstractC12100Xa.A0V((List) btp.A00);
        boolean zA1S = AnonymousClass001.A1S(c23924BRb);
        E6D e6d = (E6D) btp.A01;
        if (e6d instanceof DKE) {
            e6b = COC.A03;
        } else if (!(e6d instanceof DKC)) {
            CQB cqb = c22606AoP.A08;
            if (cqb instanceof C25864CHk) {
                e6b = COB.A02;
            } else if (!zA1S || AbstractC26255CaQ.A00(e6d)) {
                e6b = COC.A02;
            } else {
                e6b = COB.A03;
                if (obj4 != e6b || (c23156Ay8.A0L && (cqb instanceof C25865CHl))) {
                }
            }
        }
        if (obj4 == COB.A03 && e6b == (cob = COB.A02)) {
            while (!AbstractC22355AkG.A1a(cob, c23156Ay8.A0H)) {
            }
        }
        String string = null;
        if (c23156Ay8.A07.A00()) {
            if (c23924BRb != null) {
                obj2 = c23924BRb.A0E;
                if (obj2 != null) {
                    string = obj2.toString();
                }
            }
        } else if (c23924BRb != null) {
            obj2 = c23924BRb.A02;
            if (obj2 != null) {
            }
        }
        C24750yX.A0G(c22606AoP, 0);
        boolean z2 = C24750yX.areEqual(c22606AoP.A08, C25867CHn.A00) || (c23924BRb != null && c23924BRb.A0e && D1J.A01(c22606AoP.A08) && !c22606AoP.A0S);
        if (c23924BRb == null || (threadKey = c23924BRb.A0B) == null) {
            threadKey = C23156Ay8.A01(c23156Ay8).A03;
        } else if (!C24750yX.areEqual(C23156Ay8.A01(c23156Ay8).A03, threadKey)) {
            c23156Ay8.A0A(threadKey);
        }
        boolean zA08 = C23156Ay8.A08(c23156Ay8, c23924BRb);
        boolean z3 = e6b == COB.A02 && !((string == null || string.length() == 0) && (c23924BRb == null || c23924BRb.A0C == null));
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(e6d, 1);
        BQS bqs = new BQS();
        bqs.A03 = threadKey;
        bqs.A02 = e6d;
        bqs.A01 = c23924BRb;
        bqs.A00 = e6b;
        bqs.A07 = zA08;
        bqs.A04 = c22606AoP;
        bqs.A05 = string;
        bqs.A08 = z3;
        bqs.A06 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bqs;
    }
}
