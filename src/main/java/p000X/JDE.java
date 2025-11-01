package p000X;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphservice.interfaces.PaginableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public abstract class JDE {
    public static final void A00(Context context, ViewerContext viewerContext, PaginableList paginableList, Function0 function0, Function1 function1, int i) {
        C24750yX.A0I(paginableList, context);
        if (!paginableList.hasNextPage || paginableList.isLoadingNext) {
            return;
        }
        HTL htlA0H = AbstractC22355AkG.A0H(429);
        if (viewerContext == null) {
            viewerContext = (ViewerContext) AbstractC272018e.A07(context, 66264);
        }
        C49363Nmn c49363NmnA0E = htlA0H.A0E(context, AbstractC93764aE.A08(context), viewerContext, paginableList);
        int size = c49363NmnA0E.A03.list.size();
        String str = c49363NmnA0E.A03.nextPageUUID;
        if (str == null) {
            str = "";
        }
        c49363NmnA0E.A00(new KAB(function0, function1), str, i, size);
    }
}
