package p000X;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* renamed from: X.Qh8 */
/* loaded from: classes10.dex */
public final class C53842Qh8 {
    public static final Set A00;
    public static final Logger A02 = AbstractC50863Ofy.A1A(C53842Qh8.class);
    public static final ConcurrentMap A01 = AbstractC50863Ofy.A15();

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add(InterfaceC55833RqY.class);
        hashSetA0x.add(InterfaceC55834RqZ.class);
        hashSetA0x.add(InterfaceC55573Rkg.class);
        hashSetA0x.add(InterfaceC55570Rkd.class);
        hashSetA0x.add(InterfaceC55569Rkc.class);
        hashSetA0x.add(OVX.class);
        hashSetA0x.add(OVY.class);
        hashSetA0x.add(InterfaceC55571Rke.class);
        hashSetA0x.add(InterfaceC55572Rkf.class);
        A00 = Collections.unmodifiableSet(hashSetA0x);
    }

    public static Object A00(C51967PQc keyData, Class primitiveClass) throws GeneralSecurityException {
        String str = keyData.typeUrl_;
        RKR rkr = keyData.value_;
        QO1 qo1A00 = C53907QiP.A00(C53907QiP.A02, str);
        Class cls = qo1A00.A02;
        if (cls.equals(primitiveClass)) {
            return C53736Qa2.A01.A00(C54042Qmq.A01.A04(C54619REb.A00(qo1A00.A00, PjK.RAW, rkr, null, qo1A00.A03)), cls);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Primitive type ");
        sbA0k.append(primitiveClass.getName());
        AnonymousClass001.A1D(qo1A00, " not supported by key manager of type ", sbA0k);
        throw AbstractC50865Og0.A14(cls, ", which only supports: ", sbA0k);
    }
}
