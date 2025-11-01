package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.SearchViewerThreadModel;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fnl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33330Fnl {
    public static final void A00(Context context, ThreadSummary threadSummary, String str, String str2, String str3, String str4) {
        SearchViewerThreadModel searchViewerThreadModel;
        ThreadKey threadKey = null;
        if (threadSummary == null) {
            searchViewerThreadModel = null;
        } else {
            C24750yX.A0C(ImmutableList.m410of());
            threadKey = threadSummary.A0i;
            ImmutableList immutableList = threadSummary.A1B;
            String str5 = threadSummary.A1s;
            Uri uri = threadSummary.A0S;
            C24750yX.A0C(immutableList);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableList);
            searchViewerThreadModel = new SearchViewerThreadModel();
            if (threadKey == null) {
                throw AnonymousClass001.A0P("threadKey cannot be null");
            }
            searchViewerThreadModel.A01 = threadKey;
            if (immutableListCopyOf == null) {
                throw AnonymousClass001.A0P("participants cannot be null");
            }
            searchViewerThreadModel.A02 = immutableListCopyOf;
            searchViewerThreadModel.A03 = str5;
            searchViewerThreadModel.A00 = uri;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        AbstractC33332Fnn.A00(context, threadKey, searchViewerThreadModel, str, str2, str3, str4);
    }
}
