package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.56A */
/* loaded from: classes4.dex */
public final class C56A {
    public final C273418w A00 = C273518x.A00(67668);
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public C56A() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = C273318u.A01(contextA00, 65603);
        this.A04 = C273518x.A00(16436);
        this.A03 = C273318u.A00(65660);
        this.A02 = C273518x.A00(16587);
        this.A05 = C273518x.A00(98440);
    }

    public final void A00(final FbUserSession fbUserSession) {
        C2TU c2tu;
        C24750yX.A0G(fbUserSession, 0);
        final C101074nl c101074nl = (C101074nl) C1C7.A02(null, fbUserSession, 98466);
        final ImmutableList immutableListA00 = c101074nl.BIz(EnumC28011By.A0M).A00();
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = immutableListA00.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (ThreadKey.A0q((ThreadKey) next)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C18N.A1R(arrayList2, ((ThreadKey) it2.next()).A0w());
        }
        if (C1CO.A06().Ac4(18311842174688262L)) {
            Context contextA00 = FbInjector.A00();
            C24750yX.A0C(contextA00);
            c2tu = (C2TU) AbstractC272018e.A07(contextA00, 65603);
        } else {
            c2tu = (C2TU) this.A01.A00.get();
        }
        C17700kr c17700kr = C17700kr.A00;
        this.A05.A00.get();
        MailboxFutureImpl mailboxFutureImplA00 = c2tu.A00(null, arrayList2, c17700kr, c17700kr, 100, true, C54932cd.A00(fbUserSession));
        mailboxFutureImplA00.Cwv((Executor) this.A04.A00.get());
        mailboxFutureImplA00.D4A(new MailboxCallback() { // from class: X.56C
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                C56562g1 c56562g1;
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (c56562g1 = (C56562g1) mailboxNullable.value) != null) {
                    C56A c56a = this;
                    C101074nl c101074nl2 = c101074nl;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int count = c56562g1.mResultSet.getCount();
                    for (int i = 0; i < count; i++) {
                        if (!C18O.A1Y(c56562g1.mResultSet.getNullableBoolean(i, 45), true)) {
                            Long lValueOf = Long.valueOf(c56562g1.mResultSet.getLong(i, 10));
                            List listA0t = (List) linkedHashMap.get(lValueOf);
                            if (listA0t == null) {
                                listA0t = AnonymousClass001.A0t();
                                linkedHashMap.put(lValueOf, listA0t);
                            }
                            listA0t.add(Integer.valueOf(i));
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = linkedHashMap.entrySet().iterator();
                    while (it3.hasNext()) {
                        List list = (List) C18P.A0g(it3);
                        int iA01 = AnonymousClass001.A01(AbstractC12100Xa.A0W(list));
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                int iA08 = C18P.A08(it4);
                                if (!c56562g1.mResultSet.getBoolean(iA08, 46)) {
                                    iA01 = iA08;
                                    break;
                                }
                            }
                        }
                        AnonymousClass001.A1J(arrayList3, iA01);
                    }
                    HashMap map = new HashMap();
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        int iA082 = C18P.A08(it5);
                        map.put(Long.valueOf(c56562g1.mResultSet.getLong(iA082, 10)), ((C56572g2) C273418w.A0D(c56a.A03)).A03(c56562g1, iA082));
                    }
                    ImmutableList immutableListA002 = c101074nl2.BIz(EnumC28011By.A0M).A00();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it6 = immutableListA002.iterator();
                    C24750yX.A0C(it6);
                    while (it6.hasNext()) {
                        ThreadKey threadKey = (ThreadKey) it6.next();
                        if (ThreadKey.A0q(threadKey)) {
                            builder.add((Object) new C82663sU(threadKey, map.get(Long.valueOf(threadKey.A0w()))));
                        }
                    }
                    C4GG it7 = builder.build().iterator();
                    while (it7.hasNext()) {
                        C82663sU c82663sU = (C82663sU) it7.next();
                        ThreadKey threadKey2 = (ThreadKey) c82663sU.A00;
                        MontageBucketPreview montageBucketPreview = (MontageBucketPreview) c82663sU.A01;
                        ThreadSummary threadSummaryBJ9 = c101074nl2.BJ9(threadKey2);
                        if (threadSummaryBJ9 == null) {
                            break;
                        }
                        C2MQ c2mq = new C2MQ(threadSummaryBJ9);
                        c2mq.A10 = montageBucketPreview;
                        C101074nl.A0P(c101074nl2, c2mq);
                    }
                }
                C56A c56a2 = this;
                ((C476427v) c56a2.A00.A00.get()).A03(new C56Q());
                C1OF c1of = (C1OF) c56a2.A02.A00.get();
                ImmutableList immutableList = immutableListA00;
                ArrayList arrayList4 = new ArrayList();
                Iterator<E> it8 = immutableList.iterator();
                while (it8.hasNext()) {
                    Object next2 = it8.next();
                    if (ThreadKey.A0q((ThreadKey) next2)) {
                        arrayList4.add(next2);
                    }
                }
                c1of.A0M(null, "MontageMsysThreadsCacheUpdater", new ArrayList(arrayList4));
            }
        });
    }
}
