package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8ZG, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8ZG {
    public static C58462jc A00(Message message) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        if (message == null || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null) {
            return null;
        }
        return (C58462jc) c118265hNBG0.A0L(2144758284, C58462jc.class, 2047713190);
    }

    public static String A01(Message message) {
        String strA0v;
        C58462jc c58462jcA00 = A00(message);
        return (c58462jcA00 == null || (strA0v = c58462jcA00.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(251), -2114235146)) == null) ? "UNSET_OR_UNRECOGNIZED_ENUM_VALUE" : strA0v;
    }
}
