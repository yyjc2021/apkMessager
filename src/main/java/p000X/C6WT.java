package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.View;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.neo.threadviewbannerentrypoint.KidThreadBannerNotificationsManager;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Platform;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C06G;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C201569hP;
import p000X.C24750yX;
import p000X.C4G6;
import p000X.C4GG;
import p000X.C4LP;
import p000X.C51536Ov0;
import p000X.C51643Owq;
import p000X.C6WT;
import p000X.C6WW;
import p000X.C6WX;
import p000X.C6WZ;
import p000X.C7SS;
import p000X.C7ZM;
import p000X.EnumC136396aQ;
import p000X.EnumC136406aR;
import p000X.QFK;
import p000X.QFL;
import redex.C$StoreFenceHelper;

/* renamed from: X.6WT */
/* loaded from: classes4.dex */
public final class C6WT {
    public ThreadSummary A00;
    public C6XI A01;
    public boolean A02;
    public final Context A03;
    public final C0M4 A05;
    public final Set A0C;
    public final C4G6 A0A = new ArrayListMultimap();
    public final Comparator A0D = new C187428rm(this, 9);
    public final ResultReceiver A04 = new ResultReceiver(new Handler()) { // from class: com.facebook.messaging.threadview.notificationbanner.ThreadViewNotificationController$2
        public final /* synthetic */ C6WT A00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThreadViewNotificationController$2(Handler handler, C6WT this) {
            super(handler);
            c6wt = this;
        }

        /* JADX WARN: Removed duplicated region for block: B:143:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x015e  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0181  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x01ab  */
        @Override // android.os.ResultReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onReceiveResult(int i, Bundle bundle) throws Resources.NotFoundException {
            C7ZM c7zm;
            String string;
            int size;
            C6WT c6wt = c6wt;
            AbstractC93744aC.A17(c6wt.A03);
            if (i == 100) {
                Serializable serializable = bundle.getSerializable("notification_type");
                KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager = (KidThreadBannerNotificationsManager) C6WT.A02(c6wt).get(serializable);
                if (kidThreadBannerNotificationsManager != null) {
                    C4G6 c4g6 = c6wt.A0A;
                    c4g6.CoB(serializable);
                    C201569hP c201569hP = kidThreadBannerNotificationsManager.A01;
                    c4g6.Cjx(c201569hP != null ? ImmutableList.m411of((Object) c201569hP) : KidThreadBannerNotificationsManager.A0C, serializable);
                    Set setKeySet = c4g6.keySet();
                    if (!setKeySet.isEmpty()) {
                        ImmutableList immutableListA03 = c6wt.A03();
                        if (immutableListA03.isEmpty()) {
                            C4LP c4lp = (C4LP) c6wt.A05.get();
                            c4lp.A00.A05(c4lp);
                        } else {
                            EnumC136396aQ enumC136396aQ = EnumC136396aQ.A04;
                            int i2 = -1;
                            if (setKeySet.size() == 1) {
                                enumC136396aQ = (EnumC136396aQ) setKeySet.iterator().next();
                                Iterator it = c6wt.A0C.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    it.next();
                                    if (EnumC136396aQ.A03 == enumC136396aQ) {
                                        i2 = C01932._name_removed__res_0x7f1e0535;
                                        break;
                                    }
                                }
                            }
                            C6WW c6ww = c6wt.A08;
                            c6ww.A06 = setKeySet;
                            c6ww.A01 = immutableListA03;
                            ArrayList arrayList = c6ww.A02;
                            arrayList.clear();
                            LinkedHashSet linkedHashSet = c6ww.A03;
                            linkedHashSet.clear();
                            LinkedHashSet linkedHashSet2 = c6ww.A05;
                            linkedHashSet2.clear();
                            LinkedHashSet linkedHashSet3 = c6ww.A04;
                            linkedHashSet3.clear();
                            C06G c06g = new C06G();
                            C4GG it2 = immutableListA03.iterator();
                            while (it2.hasNext()) {
                                C201569hP c201569hP2 = (C201569hP) it2.next();
                                C6WT c6wt2 = c6ww.A07;
                                EnumC136396aQ enumC136396aQA00 = C6WT.A00(c6wt2, c201569hP2);
                                KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager2 = (KidThreadBannerNotificationsManager) C6WT.A02(c6wt2).get(C6WT.A00(c6wt2, c201569hP2));
                                if (kidThreadBannerNotificationsManager2 != null && (c6ww.A06.size() == 1 || !c06g.contains(enumC136396aQA00))) {
                                    if (!enumC136396aQA00.equals(enumC136396aQ)) {
                                        c06g.add(enumC136396aQA00);
                                        arrayList.add(c201569hP2.A00);
                                        linkedHashSet.add(kidThreadBannerNotificationsManager2.A04.getResources().getString(2132026334));
                                        linkedHashSet2.add(c201569hP2.A04);
                                        linkedHashSet3.add(c201569hP2.A03);
                                        c6ww.A00 = c201569hP2.A01;
                                    }
                                }
                            }
                            int size2 = c6ww.A01.size();
                            C0M4 c0m4 = c6ww.A07.A06;
                            C7ZM c7zm2 = (C7ZM) c0m4.get();
                            if (size2 == 1) {
                                linkedHashSet = linkedHashSet2;
                            }
                            String strA00 = c7zm2.A00(Arrays.asList(linkedHashSet.toArray()));
                            if (c6ww.A01.size() == 1) {
                                c7zm = (C7ZM) c0m4.get();
                            } else {
                                int size3 = c6ww.A06.size();
                                c7zm = (C7ZM) c0m4.get();
                                if (size3 == 1) {
                                    linkedHashSet3 = linkedHashSet2;
                                } else {
                                    string = c7zm.A00.getResources().getString(2132029336, AnonymousClass001.A1Z(c6ww.A01.size()));
                                    c6ww.A01.size();
                                    Bundle bundle2 = c6ww.A01.size() != 1 ? c6ww.A00 : null;
                                    size = arrayList.size();
                                    Collection collectionSubList = arrayList;
                                    if (size > 3) {
                                        collectionSubList = arrayList.subList(0, 3);
                                    }
                                    EnumC136406aR enumC136406aR = EnumC136406aR.A04;
                                    View view = null;
                                    for (EnumC136396aQ enumC136396aQ2 : c4g6.keySet()) {
                                        EnumC136406aR enumC136406aR2 = enumC136396aQ2.secondaryViewPriority;
                                        if (enumC136406aR2.priority > enumC136406aR.priority) {
                                            enumC136406aR = enumC136406aR2;
                                            Object obj = c4g6.AWR(enumC136396aQ2).toArray()[0];
                                            if (obj instanceof C201569hP) {
                                                view = ((C201569hP) obj).A02;
                                            }
                                        }
                                    }
                                    C24750yX.A0C(ImmutableList.m410of());
                                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(collectionSubList);
                                    C24750yX.A0G(immutableListCopyOf, 0);
                                    C24750yX.A0G(enumC136396aQ, 0);
                                    C7SS c7ss = new C7SS();
                                    c7ss.A04 = immutableListCopyOf;
                                    c7ss.A05 = strA00;
                                    c7ss.A06 = string;
                                    c7ss.A02 = view;
                                    c7ss.A01 = bundle2;
                                    c7ss.A00 = i2;
                                    c7ss.A03 = enumC136396aQ;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C0M4 c0m42 = c6wt.A05;
                                    C6WZ c6wz = (C6WZ) c0m42.get();
                                    C6WX c6wx = c6wt.A07;
                                    c6wz.A04 = c7ss;
                                    c6wz.A03 = c6wx;
                                    C6WZ.A00(c6wz);
                                    C4LP c4lp2 = (C4LP) c0m42.get();
                                    c4lp2.A00.A09(c4lp2);
                                }
                            }
                            string = c7zm.A00(Arrays.asList(linkedHashSet3.toArray()));
                            c6ww.A01.size();
                            if (c6ww.A01.size() != 1) {
                            }
                            size = arrayList.size();
                            Collection collectionSubList2 = arrayList;
                            if (size > 3) {
                            }
                            EnumC136406aR enumC136406aR3 = EnumC136406aR.A04;
                            View view2 = null;
                            while (r14.hasNext()) {
                            }
                            C24750yX.A0C(ImmutableList.m410of());
                            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf(collectionSubList2);
                            C24750yX.A0G(immutableListCopyOf2, 0);
                            C24750yX.A0G(enumC136396aQ, 0);
                            C7SS c7ss2 = new C7SS();
                            c7ss2.A04 = immutableListCopyOf2;
                            c7ss2.A05 = strA00;
                            c7ss2.A06 = string;
                            c7ss2.A02 = view2;
                            c7ss2.A01 = bundle2;
                            c7ss2.A00 = i2;
                            c7ss2.A03 = enumC136396aQ;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C0M4 c0m422 = c6wt.A05;
                            C6WZ c6wz2 = (C6WZ) c0m422.get();
                            C6WX c6wx2 = c6wt.A07;
                            c6wz2.A04 = c7ss2;
                            c6wz2.A03 = c6wx2;
                            C6WZ.A00(c6wz2);
                            C4LP c4lp22 = (C4LP) c0m422.get();
                            c4lp22.A00.A09(c4lp22);
                        }
                    }
                    Iterator it3 = c6wt.A0B.iterator();
                    while (it3.hasNext()) {
                        C51643Owq c51643Owq = ((QFK) it3.next()).A00;
                        ImmutableList immutableListA032 = c51643Owq.A02.A03();
                        C51536Ov0 c51536Ov0 = c51643Owq.A03;
                        QFL qfl = new QFL(c51643Owq);
                        c51536Ov0.A01 = immutableListA032;
                        c51536Ov0.A00 = qfl;
                        c51536Ov0.A07();
                        if (c51643Owq.A01 != null && c51643Owq.A03.A01.size() <= 1) {
                            c51643Owq.A01.AOh(null, C0RG.A0N);
                        }
                    }
                }
            }
        }
    };
    public final C0M4 A06 = new C271918d(99435);
    public final C6WV A09 = (C6WV) AbstractC272018e.A05(49357);
    public final List A0B = new ArrayList();
    public final C6WW A08 = new C6WW(this);
    public final C6WX A07 = new C6WX(this);

    public C6WT(Context context) {
        this.A03 = context;
        this.A05 = new C271918d(context, 49358);
        this.A0C = C28231Dh.A02(context, 94);
    }

    public static EnumC136396aQ A00(C6WT c6wt, C201569hP c201569hP) {
        C4G6 c4g6 = c6wt.A0A;
        for (EnumC136396aQ enumC136396aQ : c4g6.keySet()) {
            if (c4g6.AWR(enumC136396aQ).contains(c201569hP)) {
                return enumC136396aQ;
            }
        }
        return EnumC136396aQ.A04;
    }

    public static ImmutableMap A01(C6WT c6wt, EnumC136396aQ enumC136396aQ) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        ThreadSummary threadSummary = c6wt.A00;
        String strA0g = threadSummary != null ? C18O.A0g(threadSummary.A0i) : null;
        if (!Platform.stringIsNullOrEmpty(strA0g)) {
            AnonymousClass066.A01(strA0g, "threadId cannot be null after null-check");
            builderA0O.put("thread_id", strA0g);
        }
        C4G6 c4g6 = c6wt.A0A;
        builderA0O.put("number_of_activities", String.valueOf(c4g6.size()));
        HashMap mapA02 = A02(c6wt);
        if (enumC136396aQ != null) {
            builderA0O.put("activity_type", enumC136396aQ.analyticsName);
            if (mapA02.get(enumC136396aQ) != null) {
                ImmutableList immutableList = KidThreadBannerNotificationsManager.A0C;
            }
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator itA12 = AnonymousClass001.A12(c4g6.AA8());
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!C0DB.A01((Collection) entryA13.getValue()) && entryA13.getKey() != null) {
                    jSONArray.put(((EnumC136396aQ) entryA13.getKey()).analyticsName);
                    if (mapA02.get(entryA13.getKey()) != null) {
                        ImmutableList immutableList2 = KidThreadBannerNotificationsManager.A0C;
                    }
                }
            }
            String string = jSONArray.toString();
            AnonymousClass066.A00(string);
            builderA0O.put("activity_types", string);
        }
        return builderA0O.build();
    }

    public static HashMap A02(C6WT c6wt) {
        Set set;
        if (!c6wt.A02 && (set = c6wt.A0C) != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((KidThreadBannerNotificationsManager) it.next()).A03 = new WeakReference(c6wt.A04);
            }
            c6wt.A02 = true;
        }
        HashMap map = new HashMap();
        Iterator it2 = c6wt.A0C.iterator();
        while (it2.hasNext()) {
            map.put(EnumC136396aQ.A03, it2.next());
        }
        return map;
    }

    public ImmutableList A03() {
        ArrayList arrayListA0v = AnonymousClass001.A0v(this.A0A.values());
        Collections.sort(arrayListA0v, this.A0D);
        return ImmutableList.copyOf(AbstractC88604Ay.A01(arrayListA0v).A04(new C8u1(this, 1)));
    }

    public void A04(C201569hP c201569hP) {
        if (A02(this).get(A00(this, c201569hP)) != null) {
            this.A09.A00(A01(this, EnumC136396aQ.A03), C0RG.A0C);
        }
    }

    public void A05(C201569hP c201569hP) {
        KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager = (KidThreadBannerNotificationsManager) A02(this).get(A00(this, c201569hP));
        if (kidThreadBannerNotificationsManager != null) {
            Bundle bundle = c201569hP.A01;
            if (bundle != null) {
                String string = bundle.getString("kidUserIdKey");
                if (!Platform.stringIsNullOrEmpty(string)) {
                    C201699he c201699he = kidThreadBannerNotificationsManager.A00;
                    String strA00 = c201699he != null ? c201699he.A00() : C33651cP.A0k;
                    ((C34367GKd) kidThreadBannerNotificationsManager.A09.get()).A02(kidThreadBannerNotificationsManager.A04, kidThreadBannerNotificationsManager.A07, C0RG.A0C, strA00, Long.parseLong(string));
                }
            }
            this.A09.A00(A01(this, EnumC136396aQ.A03), C0RG.A01);
        }
    }
}
