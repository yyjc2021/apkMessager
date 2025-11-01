package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.google.common.base.Function;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H7P implements Function {
    public static final H7P A00 = new H7P();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        MessageSearchThreadModel messageSearchThreadModel = (MessageSearchThreadModel) obj;
        if (messageSearchThreadModel == null || (threadSummary = messageSearchThreadModel.A02) == null || (threadKey = threadSummary.A0i) == null) {
            return null;
        }
        String strA0y = threadKey.A0y();
        C24750yX.A0C(strA0y);
        int i = messageSearchThreadModel.A00;
        Integer num = messageSearchThreadModel.A05;
        C32897FeH c32897FeH = new C32897FeH();
        c32897FeH.A03 = strA0y;
        c32897FeH.A00 = i;
        c32897FeH.A02 = num;
        c32897FeH.A01 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32897FeH;
    }
}
