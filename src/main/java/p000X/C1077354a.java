package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.Closeable;
import java.util.Map;

/* renamed from: X.54a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1077354a extends C113445Tu implements Closeable, InterfaceC90284Je, InterfaceC161397h3 {
    public InterfaceC163527kb A00;
    public final InterfaceC163527kb A01;
    public final C54Z A02;
    public final AbstractC1519879f A03;
    public final InterfaceC165027nD A04;
    public final InterfaceC164657mY A05;
    public final boolean A06;

    public C1077354a(InterfaceC163527kb interfaceC163527kb, C54Z c54z, AbstractC1519879f abstractC1519879f) {
        C24750yX.A0G(abstractC1519879f, 1);
        C24750yX.A0G(interfaceC163527kb, 3);
        this.A02 = c54z;
        this.A01 = interfaceC163527kb;
        this.A06 = true;
        this.A03 = abstractC1519879f;
        this.A04 = abstractC1519879f;
        this.A05 = abstractC1519879f;
    }

    public static final void A00(C54Z c54z, C1077354a c1077354a, Integer num) {
        C24750yX.A0G(num, 0);
        c1077354a.A01.Bmk(c54z, num);
        InterfaceC163527kb interfaceC163527kb = c1077354a.A00;
        if (interfaceC163527kb != null) {
            interfaceC163527kb.Bmk(c54z, num);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C1077354a c1077354a) {
        ContextChain contextChain;
        String str;
        String strValueOf;
        Object obj;
        Map map;
        CallerContext callerContext;
        ContextChain contextChainA00;
        C54Z c54z = c1077354a.A02;
        Object obj2 = c54z.A0D;
        CallerContext callerContext2 = obj2 instanceof CallerContext ? (CallerContext) obj2 : null;
        if (callerContext2 != null) {
            contextChain = callerContext2.A01;
            if (contextChain != null && (contextChainA00 = contextChain.A00()) != null) {
                str = contextChainA00.A04;
            }
            AbstractC1519879f abstractC1519879f = c1077354a.A03;
            Long lValueOf = Long.valueOf(C19510oB.A04 != null ? 0L : C19510oB.A04.A01);
            Object obj3 = c54z.A0D;
            c54z.A0G = ((obj3 instanceof CallerContext) || (callerContext = (CallerContext) obj3) == null) ? null : callerContext.A0G();
            c54z.A0N = str;
            c54z.A0T = contextChain == null ? contextChain.toString().split(String.valueOf('/')) : null;
            c54z.A0I = (contextChain != null || (map = contextChain.A01) == null) ? null : map.toString();
            if (contextChain == null) {
                Map map2 = contextChain.A01;
                strValueOf = null;
                if (map2 != null && (obj = map2.get("feed_unit_id")) != null) {
                    strValueOf = String.valueOf(obj);
                }
            } else {
                strValueOf = null;
            }
            c54z.A0H = strValueOf;
            c54z.A0Q = C19510oB.A01();
            c54z.A0P = abstractC1519879f.A03(contextChain, str);
            c54z.A0B = lValueOf != null ? Long.valueOf(((C0Js) C272118f.A01(65750)).now() - lValueOf.longValue()) : null;
            c54z.A0O = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        contextChain = null;
        str = null;
        AbstractC1519879f abstractC1519879f2 = c1077354a.A03;
        Long lValueOf2 = Long.valueOf(C19510oB.A04 != null ? 0L : C19510oB.A04.A01);
        Object obj32 = c54z.A0D;
        c54z.A0G = ((obj32 instanceof CallerContext) || (callerContext = (CallerContext) obj32) == null) ? null : callerContext.A0G();
        c54z.A0N = str;
        c54z.A0T = contextChain == null ? contextChain.toString().split(String.valueOf('/')) : null;
        c54z.A0I = (contextChain != null || (map = contextChain.A01) == null) ? null : map.toString();
        if (contextChain == null) {
        }
        c54z.A0H = strValueOf;
        c54z.A0Q = C19510oB.A01();
        c54z.A0P = abstractC1519879f2.A03(contextChain, str);
        c54z.A0B = lValueOf2 != null ? Long.valueOf(((C0Js) C272118f.A01(65750)).now() - lValueOf2.longValue()) : null;
        c54z.A0O = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A02.A01();
    }
}
