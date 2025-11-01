package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.lists.model.SearchViewerThreadModel;

/* renamed from: X.Fnn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33332Fnn {
    public static final void A00(Context context, ThreadKey threadKey, SearchViewerThreadModel searchViewerThreadModel, String str, String str2, String str3, String str4) {
        C14000cq c14000cq = new C14000cq();
        c14000cq.A05("fb-messenger-secure");
        c14000cq.A03("messagesearch");
        AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
        C24750yX.A0C(abstractC18500mLA00);
        new C15450fI(new C35710Gzd(threadKey, searchViewerThreadModel, str, str2, str3, str4), abstractC18500mLA00, C0RG.A01, true).Bd4(context, AbstractC93734aB.A0H(AbstractC76793hO.A00(468)));
    }
}
