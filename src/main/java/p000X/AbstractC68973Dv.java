package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.orcaslim.mca.MailboxOrcaSlim$ThreadListObserverCallback;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68973Dv {
    public static ThreadListItemSupplierImplementation A00(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C35611gH c35611gH, C35641gK c35641gK) {
        EnumC35341fo enumC35341fo;
        StaticUnitConfig staticUnitConfig = ThreadListItemSupplierImplementation.A0h;
        C24750yX.A0H(c35611gH, 1, c35641gK);
        C24750yX.A0G(abstractC90674Kz, 3);
        C18P.A1K(fbUserSession, context);
        final ThreadListItemSupplierImplementation threadListItemSupplierImplementation = new ThreadListItemSupplierImplementation();
        threadListItemSupplierImplementation.A0M = c35611gH;
        threadListItemSupplierImplementation.A0N = c35641gK;
        threadListItemSupplierImplementation.A06 = abstractC90674Kz;
        threadListItemSupplierImplementation.A05 = fbUserSession;
        threadListItemSupplierImplementation.A04 = context;
        threadListItemSupplierImplementation.A0B = AbstractC29061Hl.A00(context, fbUserSession, 16585);
        threadListItemSupplierImplementation.A0E = AbstractC29061Hl.A00(context, fbUserSession, 98354);
        threadListItemSupplierImplementation.A0O = new C114295Yt(fbUserSession);
        threadListItemSupplierImplementation.A0F = AbstractC29061Hl.A00(context, fbUserSession, 65702);
        threadListItemSupplierImplementation.A0C = AbstractC29061Hl.A00(context, fbUserSession, 65705);
        threadListItemSupplierImplementation.A0D = AbstractC29061Hl.A00(context, fbUserSession, 99775);
        threadListItemSupplierImplementation.A0I = AbstractC29061Hl.A02(fbUserSession, 68037);
        C3B0 c3b0 = new C3B0();
        c3b0.A01 = AbstractC29061Hl.A02(fbUserSession, 65744);
        c3b0.A00 = AbstractC29061Hl.A02(fbUserSession, 16751);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        threadListItemSupplierImplementation.A0P = c3b0;
        threadListItemSupplierImplementation.A0Y = ((FbUserSessionImpl) fbUserSession).A00;
        threadListItemSupplierImplementation.A0K = AbstractC29061Hl.A00(context, fbUserSession, 65965);
        C271918d.A00(67498).get();
        EnumC28011By enumC28011ByA00 = threadListItemSupplierImplementation.A0N.A00();
        AbstractC68963Du abstractC68963Du = AbstractC68963Du.$redex_init_class;
        switch (enumC28011ByA00.ordinal()) {
            case 1:
                enumC35341fo = EnumC35341fo.A0A;
                break;
            case 2:
            case 3:
                enumC35341fo = EnumC35341fo.A0D;
                break;
            case 4:
                enumC35341fo = EnumC35341fo.A03;
                break;
            case 14:
                enumC35341fo = EnumC35341fo.A0C;
                break;
            case 15:
                enumC35341fo = EnumC35341fo.A0E;
                break;
            case 16:
                enumC35341fo = EnumC35341fo.A08;
                break;
            case 21:
                enumC35341fo = EnumC35341fo.A0B;
                break;
            case 26:
                enumC35341fo = EnumC35341fo.A0G;
                break;
            case 31:
                enumC35341fo = EnumC35341fo.A09;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                enumC35341fo = EnumC35341fo.A04;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                enumC35341fo = EnumC35341fo.A0H;
                break;
            default:
                throw new C25040zi(AnonymousClass000.A00(16));
        }
        threadListItemSupplierImplementation.A0Q = new C37221j9(context, fbUserSession, enumC35341fo);
        threadListItemSupplierImplementation.A07 = C273518x.A00(131160);
        threadListItemSupplierImplementation.A09 = C273318u.A00(67363);
        threadListItemSupplierImplementation.A0A = C273518x.A00(67226);
        threadListItemSupplierImplementation.A0G = C273518x.A00(67227);
        threadListItemSupplierImplementation.A0H = C273518x.A00(67351);
        threadListItemSupplierImplementation.A0J = AbstractC29061Hl.A00(context, fbUserSession, 68027);
        threadListItemSupplierImplementation.A08 = C273518x.A00(67219);
        threadListItemSupplierImplementation.A0L = (C35401fu) abstractC90674Kz.A00(69568);
        threadListItemSupplierImplementation.A00 = 3;
        threadListItemSupplierImplementation.A0Z = C18N.A10();
        threadListItemSupplierImplementation.A0X = C18N.A0c();
        threadListItemSupplierImplementation.A0a = new AtomicBoolean(false);
        threadListItemSupplierImplementation.A03 = 20;
        threadListItemSupplierImplementation.A0R = (C37311jI) abstractC90674Kz.A00(68240);
        threadListItemSupplierImplementation.A0W = new C30260EFn(threadListItemSupplierImplementation, 10);
        threadListItemSupplierImplementation.A0T = new C30260EFn(threadListItemSupplierImplementation, 9);
        threadListItemSupplierImplementation.A0d = true;
        threadListItemSupplierImplementation.A0U = new MailboxOrcaSlim$ThreadListObserverCallback() { // from class: X.2yK
            @Override // com.facebook.orcaslim.mca.MailboxOrcaSlim$ThreadListObserverCallback
            public void callback(C2JS c2js, C2JT c2jt, C2JU c2ju, Set set, boolean z, int i, String str) {
                String strA0V;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("[LoadMoreIndicatorDebug] observerCallback: threadListLoadMoreState=");
                sbA0k.append(i);
                sbA0k.append(", orcaThreadList=");
                sbA0k.append(c2js == null ? "NULL" : AbstractC10760Rg.A0V("size=", C18N.A04(c2js)));
                sbA0k.append(", participantList=");
                sbA0k.append(c2jt != null ? AbstractC10760Rg.A0V("size=", C18N.A04(c2jt)) : "NULL");
                sbA0k.append(", updatedThreadKeysCount=");
                sbA0k.append(set != null ? set.size() : 0);
                C18960nH.A0F("MsysThreadListItemSupplierImplementation", sbA0k.toString());
                if (c2js == null || c2jt == null) {
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", "[LoadMoreIndicatorDebug] observerCallback: orcaThreadList or participantList is NULL - RETURNING EARLY");
                    return;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA00 = c2js.A00();
                ArrayList arrayListA002 = c2jt.A00();
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator it = arrayListA002.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C50792Lr c50792Lr = (C50792Lr) next;
                    List listA1H = AbstractC16250gj.A1H(c50792Lr.A0E, c50792Lr.A08);
                    Object arrayList = linkedHashMapA10.get(listA1H);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMapA10.put(listA1H, arrayList);
                    }
                    ((List) arrayList).add(next);
                }
                C18960nH.A0F("MsysThreadListItemSupplierImplementation", AbstractC10760Rg.A0i("[LoadMoreIndicatorDebug] observerCallback: Processing ", " thread rows", arrayListA00.size()));
                int size = arrayListA00.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C50802Ls c50802Ls = (C50802Ls) arrayListA00.get(i2);
                    ThreadListItemSupplierImplementation threadListItemSupplierImplementation2 = threadListItemSupplierImplementation;
                    StaticUnitConfig staticUnitConfig2 = ThreadListItemSupplierImplementation.A0h;
                    C45G c45gA00 = ((C2M5) threadListItemSupplierImplementation2.A0K.A00.get()).A00(c50802Ls.A06);
                    List list = (List) linkedHashMapA10.get(AbstractC16250gj.A1H(c50802Ls.A1V, Integer.valueOf(c50802Ls.A0B)));
                    if (list == null) {
                        list = C17700kr.A00;
                    }
                    ThreadSummary threadSummary = c45gA00.A09(c50802Ls, list, null).A00;
                    C24750yX.A0C(threadSummary);
                    arrayListA0t.add(threadSummary);
                }
                if (i != 3) {
                    if (i == 4) {
                        strA0V = "[LoadMoreIndicatorDebug] observerCallback: Incoming state is FULLY_LOADED - spinner should be dismissed";
                    }
                    ThreadListItemSupplierImplementation.A09(threadListItemSupplierImplementation, arrayListA0t, i);
                }
                strA0V = AbstractC10760Rg.A0V("[LoadMoreIndicatorDebug] observerCallback: Incoming state is IS_LOADING_MORE_REMOTE! This will show the loading spinner. threadCount=", arrayListA0t.size());
                C18960nH.A0F("MsysThreadListItemSupplierImplementation", strA0V);
                ThreadListItemSupplierImplementation.A09(threadListItemSupplierImplementation, arrayListA0t, i);
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadListItemSupplierImplementation;
    }
}
