package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.MarkerEditor;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class D8U {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    /* JADX WARN: Removed duplicated region for block: B:63:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, Pj8 pj8, FbUserSession fbUserSession, D8U d8u, CL6 cl6, ThreadSummary threadSummary, Integer num, String str, Function1 function1, Function2 function2, boolean z) {
        String strA0g;
        C24750yX.A0G(fbUserSession, 0);
        C273418w c273418wA01 = AbstractC29061Hl.A01(d8u.A01.A00.A00, fbUserSession, 82748);
        C273418w c273418wA012 = C273318u.A01(context, 82473);
        C273418w.A0G(d8u.A05);
        if (!C0A8.A01(c0x0) || lifecycleOwner == null) {
            return;
        }
        C22724AqU c22724AqU = (C22724AqU) AbstractC93744aC.A0f(d8u.A01, 83048);
        ThreadKey threadKey = threadSummary.A0g;
        String strA0g2 = threadKey != null ? C18O.A0g(threadKey) : null;
        String strA0y = AbstractC22353AkE.A0y(threadSummary);
        String strA0x = AbstractC22353AkE.A0x(threadSummary.A0i);
        String strA0Z = null;
        c22724AqU.A03(new CommunityMessagingLoggerModel(null, pj8, strA0g2, strA0y, strA0x, null, num != null ? C24750yX.A04(AbstractC26312CbL.A00(num)) : "channel_join", "messenger", "thread_join", str, null, null));
        if (z) {
            C272118f.A01(83061);
            if (!C18N.A1X(C1CO.A08(), 36320489723347382L)) {
                Integer num2 = num;
                D4S d4s = (D4S) C273418w.A0D(d8u.A02);
                String string = cl6.toString();
                if (num == null) {
                    num2 = C0RG.A06;
                }
                String strA00 = AbstractC26312CbL.A00(num2);
                C24750yX.A0G(string, 3);
                C0M4 c0m4 = d4s.A01.A00;
                C18N.A0W(c0m4).markerStart(231282673);
                MarkerEditor markerEditorWithMarker = C18N.A0W(c0m4).withMarker(231282673);
                markerEditorWithMarker.annotate("thread_id", strA0x);
                markerEditorWithMarker.annotate("group_id", strA0y);
                markerEditorWithMarker.annotate("join_behavior", string);
                markerEditorWithMarker.annotate(Property.SYMBOL_Z_ORDER_SOURCE, strA00);
                markerEditorWithMarker.markerEditingCompleted();
            }
        }
        ((C49Y) C273418w.A0D(d8u.A04)).Cur(AnonymousClass001.A08("com.facebook.orca.ACTION_COMMUNITY_CHANNEL_JOIN_ACTION_START"));
        C34820Gfu c34820GfuA01 = ((GDQ) C273418w.A0D(c273418wA012)).A01(context, 2132024534);
        c34820GfuA01.ABM();
        C27361CtQ c27361CtQ = (C27361CtQ) C273418w.A0D(c273418wA01);
        Long lA0c = (threadKey == null || (strA0g = C18O.A0g(threadKey)) == null) ? null : C18O.A0c(strA0g);
        if (num != null) {
            strA0Z = AbstractC10760Rg.A0Z("messenger_community_messaging:", C24750yX.A04(AbstractC26312CbL.A00(num)));
        }
        C23949BSm c23949BSm = new C23949BSm(lA0c, strA0x, strA0Z, 2, z);
        synchronized (c27361CtQ) {
            c27361CtQ.A07 = c23949BSm;
            c27361CtQ.A00 = AbstractC22352AkD.A0A();
            ((C23K) C273418w.A0D(c27361CtQ.A04)).A00(c27361CtQ.A09);
            ((C23K) C273418w.A0D(c27361CtQ.A04)).A00(c27361CtQ.A08);
        }
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27361CtQ.A03);
        long j = Long.parseLong(c23949BSm.A01);
        String str2 = c23949BSm.A02;
        if (str2 == null) {
            str2 = "";
        }
        boolean z2 = c23949BSm.A03;
        C22463Am3 c22463Am3A00 = C22463Am3.A00(c23949BSm, c27361CtQ, 43);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3A00);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59034Th7(mailboxFeatureA0Z, mailboxFutureImplA06, str2, 0, j, z2), false);
        AbstractC93754aD.A0z(c27361CtQ.A06).schedule(new RunnableC28718Dff(c23949BSm, c27361CtQ), 10000L, TimeUnit.MILLISECONDS);
        MutableLiveData mutableLiveData = c27361CtQ.A00;
        mutableLiveData.observe(lifecycleOwner, new DGI(context, c0x0, mutableLiveData, pj8, fbUserSession, c34820GfuA01, d8u, cl6, threadSummary, num, str, function1, function2, z));
    }

    public static final void A01(C0X0 c0x0, D8U d8u, CL6 cl6) {
        if (cl6 != CL6.A03) {
            AbstractC22360AkL.A1B(d8u.A05, c0x0);
            if (C0A8.A01(c0x0)) {
                List listA11 = AbstractC22353AkE.A11(c0x0);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(listA11);
                for (Object obj : listA11) {
                    if (obj instanceof ChannelJoiningBottomSheetDialogFragment) {
                        arrayListA0y.add(obj);
                    }
                }
                Iterator it = arrayListA0y.iterator();
                while (it.hasNext()) {
                    AbstractC22359AkK.A1D((Fragment) it.next(), c0x0);
                }
            }
        }
    }

    public static final void A02(Pj8 pj8, D8U d8u, ThreadSummary threadSummary, Integer num, String str, String str2, Map map) {
        C22724AqU.A01((C22724AqU) AbstractC93744aC.A0f(d8u.A01, 83048), new CommunityMessagingLoggerModel(null, pj8, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), AbstractC22353AkE.A0x(threadSummary.A0i), null, num != null ? C24750yX.A04(AbstractC26312CbL.A00(num)) : "channel_join", "messenger", str2, str, null, map), null);
    }
}
