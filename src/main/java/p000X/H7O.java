package p000X;

import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.google.common.base.Function;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H7O implements Function {
    public static final H7O A00 = new H7O();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        String str;
        MessageSearchMessageModel messageSearchMessageModel = (MessageSearchMessageModel) obj;
        if (messageSearchMessageModel == null || (str = messageSearchMessageModel.A09) == null || str.length() == 0) {
            return null;
        }
        long j = messageSearchMessageModel.A00;
        C32855FdS c32855FdS = new C32855FdS();
        c32855FdS.A01 = str;
        c32855FdS.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32855FdS;
    }
}
