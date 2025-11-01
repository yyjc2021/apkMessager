package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.299 */
/* loaded from: classes2.dex */
public final class AnonymousClass299 implements CallerContextable {
    public static final String __redex_internal_original_name = "ArchiveThreadManager";
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public AnonymousClass299(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 16671);
        this.A04 = C273518x.A00(16587);
        this.A01 = C273318u.A00(65947);
        this.A05 = C273318u.A00(147864);
        this.A03 = C273518x.A00(99909);
    }

    public static final void A00(final GAZ gaz, final AnonymousClass299 anonymousClass299, List list, boolean z) {
        C24750yX.A0G(list, 0);
        C0M4 c0m4 = anonymousClass299.A03.A00;
        GBu gBu = (GBu) c0m4.get();
        Integer num = C0RG.A01;
        FbUserSession fbUserSession = anonymousClass299.A00;
        final Integer numA00 = gBu.A00(fbUserSession, num);
        if (!C18N.A1X(C1CO.A08(), 36326232094563332L)) {
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ThreadSummary threadSummaryA0M = C18N.A0M(it);
                EnumC28011By enumC28011By = threadSummaryA0M.A0c;
                if (enumC28011By == null) {
                    throw AnonymousClass001.A0O();
                }
                builder.add((Object) new MarkThreadFields(enumC28011By, threadSummaryA0M.A0i, -1L, threadSummaryA0M.A0L, -1L, -1L, z));
            }
            final MarkThreadsParams markThreadsParams = new MarkThreadsParams(builder, num, true);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("markThreadsParams", markThreadsParams);
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(anonymousClass299.getClass()), (BlueServiceOperationFactory) C273418w.A0D(anonymousClass299.A01), "mark_threads", 1943243581), true);
            C24750yX.A0C(c1ezA00);
            C1E6.A0D(new AbstractC45222La6() { // from class: X.31J
                @Override // p000X.C45I
                public /* bridge */ /* synthetic */ void A02(Object obj) {
                    AnonymousClass299 anonymousClass2992 = anonymousClass299;
                    ((GBu) C273418w.A0D(anonymousClass2992.A03)).A01(anonymousClass2992.A00, numA00, true);
                    GAZ gaz2 = gaz;
                    if (gaz2 != null) {
                        gaz2.A00();
                    }
                }

                @Override // p000X.AbstractC30612EWe
                public void A05(ServiceException serviceException) {
                    AnonymousClass299 anonymousClass2992 = anonymousClass299;
                    ((GBu) C273418w.A0D(anonymousClass2992.A03)).A01(anonymousClass2992.A00, numA00, false);
                    ImmutableList immutableList = markThreadsParams.A01;
                    C24750yX.A0B(immutableList);
                    AnonymousClass299.A01(anonymousClass2992, immutableList);
                }

                @Override // p000X.AbstractC30612EWe
                public void A06(Throwable th) {
                    AnonymousClass299 anonymousClass2992 = anonymousClass299;
                    ((GBu) C273418w.A0D(anonymousClass2992.A03)).A01(anonymousClass2992.A00, numA00, false);
                    ImmutableList immutableList = markThreadsParams.A01;
                    C24750yX.A0B(immutableList);
                    AnonymousClass299.A01(anonymousClass2992, immutableList);
                }
            }, c1ezA00);
            return;
        }
        C463822g c463822g = (C463822g) AbstractC29061Hl.A06(fbUserSession, 65769);
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ThreadKey threadKey = C18N.A0M(it2).A0i;
                C24750yX.A0C(threadKey);
                if (!z) {
                    c463822g.A06(threadKey);
                } else if (threadKey.A15() || threadKey.A1T() || threadKey.A13()) {
                    c463822g.A05(threadKey);
                } else {
                    c463822g.A09(ImmutableList.m411of((Object) threadKey));
                }
            }
            if (numA00 != null) {
                ((GBu) c0m4.get()).A01(fbUserSession, numA00, true);
            }
            if (gaz != null) {
                gaz.A00();
            }
        } catch (Exception unused) {
            if (numA00 != null) {
                ((GBu) c0m4.get()).A01(fbUserSession, numA00, false);
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                ThreadKey threadKey2 = C18N.A0M(it3).A0i;
                C24750yX.A0C(threadKey2);
                arrayListA1R.add(threadKey2);
            }
            A01(anonymousClass299, arrayListA1R);
        }
    }

    public static final void A01(AnonymousClass299 anonymousClass299, List list) {
        ((C1OF) C273418w.A0D(anonymousClass299.A04)).A0A(anonymousClass299.A00, ImmutableList.copyOf((Collection) list), __redex_internal_original_name);
    }

    public final void A02(GAZ gaz, ThreadSummary threadSummary, boolean z) {
        C24750yX.A0G(threadSummary, 0);
        C273418w.A0G(this.A05);
        C24750yX.A0C(threadSummary.A0i);
        C273418w.A0G(this.A02);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadSummary);
        C24750yX.A0F(immutableListM411of);
        A00(gaz, this, immutableListM411of, z);
    }
}
