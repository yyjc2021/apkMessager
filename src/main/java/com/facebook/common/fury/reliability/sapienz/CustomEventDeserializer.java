package com.facebook.common.fury.reliability.sapienz;

import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC38141kx;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C23670vf;
import p000X.C23760vs;
import p000X.C47P;
import p000X.C4MV;
import p000X.C79393mV;
import p000X.C83703uc;
import p000X.EnumC38931mE;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class CustomEventDeserializer extends JsonDeserializer {
    public static final C47P A00;

    static {
        C47P c47p = new C47P();
        c47p.A0V(EnumC38931mE.A0G);
        A00 = c47p;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79393mV {
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) abstractC78133k5.A1B();
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("time");
        AnonymousClass066.A00(abstractC38141kxA0G);
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("type");
        AnonymousClass066.A00(abstractC38141kxA0G2);
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("reqContext");
        AnonymousClass066.A00(abstractC38141kxA0G3);
        if (abstractC38141kxA0G3 == null) {
            throw new C79393mV(C83703uc.A01, "reqContext is null");
        }
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0G3.A0G(FalcoACSProvider.TAG);
        AnonymousClass066.A00(abstractC38141kxA0G4);
        String strA0L = abstractC38141kxA0G4.A0L();
        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0G3.A0G("currentTid");
        AnonymousClass066.A00(abstractC38141kxA0G5);
        long jA0A = abstractC38141kxA0G5.A0A();
        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA0G3.A0G("currentSeqId");
        AnonymousClass066.A00(abstractC38141kxA0G6);
        int iA06 = abstractC38141kxA0G6.A06();
        AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kxA0G3.A0G("parentTid");
        AnonymousClass066.A00(abstractC38141kxA0G7);
        long jA0A2 = abstractC38141kxA0G7.A0A();
        AbstractC38141kx abstractC38141kxA0G8 = abstractC38141kxA0G3.A0G("parentSeqId");
        AnonymousClass066.A00(abstractC38141kxA0G8);
        int iA062 = abstractC38141kxA0G8.A06();
        AbstractC38141kx abstractC38141kxA0G9 = abstractC38141kxA0G3.A0G("type");
        AnonymousClass066.A00(abstractC38141kxA0G9);
        int iA063 = abstractC38141kxA0G9.A06();
        Map mapA0w = AnonymousClass001.A0w();
        Map mapA0w2 = AnonymousClass001.A0w();
        if (abstractC38141kxA0G3.A0G("reqChainPropsMap") != null) {
            C47P c47p = A00;
            if (c47p.A0M(abstractC38141kxA0G3.A0G("reqChainPropsMap"), Map.class) != null) {
                mapA0w = (Map) c47p.A0M(abstractC38141kxA0G3.A0G("reqChainPropsMap"), Map.class);
            }
        }
        if (abstractC38141kxA0G3.A0G("reqContextPropsMap") != null) {
            C47P c47p2 = A00;
            if (c47p2.A0M(abstractC38141kxA0G3.A0G("reqContextPropsMap"), Map.class) != null) {
                mapA0w2 = (Map) c47p2.A0M(abstractC38141kxA0G3.A0G("reqContextPropsMap"), Map.class);
            }
        }
        C23760vs c23760vs = new C23760vs();
        c23760vs.A03 = jA0A;
        c23760vs.A00 = iA06;
        c23760vs.A04 = jA0A2;
        c23760vs.A01 = iA062;
        c23760vs.A05 = strA0L;
        c23760vs.A02 = iA063;
        c23760vs.A06 = mapA0w;
        c23760vs.A07 = mapA0w2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC38141kx abstractC38141kxA0G10 = abstractC38141kx.A0G("reason");
        AnonymousClass066.A00(abstractC38141kxA0G10);
        AbstractC38141kx abstractC38141kxA0G11 = abstractC38141kx.A0G("threadName");
        String strA0L2 = abstractC38141kxA0G11 == null ? "DefaultThreadName" : abstractC38141kxA0G11.A0L();
        AbstractC38141kx abstractC38141kxA0G12 = abstractC38141kx.A0G("threadId");
        long jA0A3 = abstractC38141kxA0G12 == null ? -1L : abstractC38141kxA0G12.A0A();
        AbstractC38141kx abstractC38141kxA0G13 = abstractC38141kx.A0G("throwable");
        AnonymousClass066.A00(abstractC38141kxA0G13);
        AbstractC38141kx abstractC38141kxA0G14 = abstractC38141kxA0G13.A0G("stackTrace");
        Throwable th = new Throwable();
        if (abstractC38141kxA0G14 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = abstractC38141kxA0G14.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(A00.A0M((AbstractC38141kx) it.next(), StackTraceElement.class));
            }
            th.setStackTrace((StackTraceElement[]) arrayListA0t.toArray(new StackTraceElement[arrayListA0t.size()]));
        }
        long jA0A4 = abstractC38141kxA0G.A0A();
        int iA064 = abstractC38141kxA0G2.A06();
        int iA065 = abstractC38141kxA0G10.A06();
        C23670vf c23670vf = new C23670vf();
        c23670vf.A03 = jA0A4;
        c23670vf.A01 = iA064;
        c23670vf.A04 = c23760vs;
        c23670vf.A00 = iA065;
        c23670vf.A06 = th;
        c23670vf.A05 = strA0L2;
        c23670vf.A02 = jA0A3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23670vf;
    }
}
