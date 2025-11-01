package p000X;

import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableMultimap;

/* renamed from: X.6EN, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6EN {
    public static final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        ImmutableMultimap immutableMultimap;
        C24750yX.A0G(interfaceC164647mX, 0);
        MessageReactionsCount messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00);
        Long lValueOf = messageReactionsCount != null ? Long.valueOf(messageReactionsCount.A00) : null;
        if (lValueOf != null && lValueOf.longValue() > 0) {
            return true;
        }
        C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
        return (c6ep == null || (immutableMultimap = c6ep.A00) == null || immutableMultimap.isEmpty()) ? false : true;
    }
}
