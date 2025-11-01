package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.tray.model.metadata.montage.TrayListItemMontageMetadata;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata;
import com.facebook.messaging.tray.model.metadata.ranklogging.TrayListItemRankLoggingMetadata;
import com.facebook.messaging.tray.plugins.processor.apendcloseconnection.LowInventoryAppendCloseConnectionsProcessor;
import com.facebook.messaging.tray.plugins.processor.contacttypefilter.ContactTypeFilterProcessor;
import com.facebook.messaging.tray.plugins.processor.deduplicate.LoaderResultDeduplicationProcessor;
import com.facebook.messaging.tray.plugins.processor.pagesfilter.PagesFilterProcessor;
import com.facebook.messaging.tray.plugins.processor.presencelimit.LimitPresenceCountProcessor;
import com.facebook.messaging.tray.plugins.processor.presenceoffrank.PresenceOffLegacyRankingProcessor;
import com.facebook.messaging.tray.plugins.processor.ranktype.TrayRankingTypeProcessor;
import com.facebook.messaging.tray.plugins.processor.unreachable.UnreachableFilterProcessor;
import com.facebook.messaging.tray.plugins.processor.vmrank.LoaderResultValueModelRankingProcessor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1hr */
/* loaded from: classes2.dex */
public final class C36491hr {
    public C35851gj A00;
    public C36521hu A01;
    public final C273418w A06 = C273318u.A00(68321);
    public final C273418w A02 = C273318u.A00(67032);
    public final C273418w A03 = C273518x.A00(67028);
    public final C273418w A05 = C273518x.A00(68262);
    public final C273418w A04 = C273318u.A00(16447);
    public final AtomicBoolean A07 = new AtomicBoolean(false);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:861:0x07b6 A[Catch: Exception -> 0x0a1e, all -> 0x0a20, TryCatch #1 {Exception -> 0x0a1e, blocks: (B:634:0x0150, B:636:0x015b, B:638:0x0161, B:640:0x0167, B:641:0x016f, B:643:0x0175, B:645:0x018b, B:650:0x019c, B:651:0x01a3, B:649:0x0194, B:657:0x01c0, B:659:0x01c7, B:661:0x01d7, B:662:0x01f1, B:664:0x01f5, B:669:0x01fe, B:672:0x0211, B:681:0x023d, B:682:0x0263, B:684:0x0269, B:690:0x028f, B:694:0x029a, B:695:0x029e, B:697:0x02a4, B:699:0x02b4, B:701:0x02bc, B:703:0x02de, B:704:0x02ee, B:705:0x02ff, B:706:0x0303, B:715:0x0332, B:717:0x0339, B:720:0x0371, B:721:0x03ad, B:723:0x03b3, B:725:0x03bb, B:970:0x0a1d, B:726:0x03c0, B:728:0x03d0, B:960:0x0a0d, B:729:0x0412, B:731:0x042e, B:732:0x0475, B:733:0x047b, B:742:0x04a7, B:744:0x04ae, B:746:0x04b2, B:748:0x04ca, B:755:0x0522, B:753:0x04e9, B:750:0x04d8, B:752:0x04e7, B:754:0x04f7, B:764:0x0545, B:766:0x0550, B:768:0x0556, B:769:0x0564, B:771:0x056a, B:773:0x0579, B:775:0x057d, B:778:0x058b, B:779:0x058f, B:788:0x05c2, B:790:0x05cd, B:791:0x05d6, B:793:0x05dc, B:794:0x05e0, B:795:0x05ed, B:797:0x05f3, B:799:0x0619, B:801:0x061d, B:802:0x0621, B:805:0x0626, B:807:0x0633, B:808:0x063d, B:810:0x0643, B:811:0x0644, B:820:0x0670, B:822:0x0683, B:824:0x068d, B:826:0x0695, B:828:0x06ba, B:830:0x06cb, B:831:0x06e1, B:833:0x0711, B:835:0x0717, B:836:0x071f, B:838:0x0725, B:840:0x073b, B:842:0x0743, B:844:0x0749, B:845:0x0752, B:847:0x0758, B:849:0x0773, B:851:0x0777, B:853:0x0786, B:856:0x0790, B:867:0x07d6, B:858:0x07a6, B:859:0x07b0, B:861:0x07b6, B:863:0x07be, B:865:0x07d0, B:866:0x07d2, B:857:0x0794, B:876:0x0809, B:878:0x0833, B:881:0x084c, B:884:0x085e, B:886:0x086b, B:890:0x0886, B:892:0x0890, B:894:0x0896, B:907:0x08e1, B:908:0x08ec, B:897:0x089e, B:898:0x08a7, B:900:0x08ad, B:901:0x08bb, B:902:0x08c7, B:904:0x08cd, B:906:0x08dd, B:889:0x0883, B:917:0x091a, B:918:0x0929, B:920:0x092f, B:922:0x093e, B:923:0x0942, B:925:0x0958, B:926:0x0960, B:928:0x0966, B:929:0x0967, B:938:0x0993, B:939:0x09a2, B:941:0x09a8, B:943:0x09ba, B:945:0x09be, B:946:0x09c2, B:948:0x09d8, B:949:0x09de, B:951:0x09e4, B:952:0x09e5), top: B:984:0x0150, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:880:0x084b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C56482ff A00(C36491hr c36491hr, ImmutableMap immutableMap, int i, boolean z) {
        long j;
        ImmutableList.Builder builder;
        List list;
        ImmutableList.Builder builder2;
        C4GG c4ggA0e;
        C56472fe c56472fe;
        C56472fe c56472fe2;
        C56472fe c56472fe3 = new C56472fe();
        c56472fe3.A00 = i;
        c56472fe3.A04 = z;
        C56482ff c56482ff = new C56482ff(c56472fe3);
        C36521hu c36521hu = c36491hr.A01;
        if (c36521hu != null) {
            C36511ht c36511ht = c36521hu.A00.A00;
            String[] strArr = c36511ht.A0A;
            if (strArr == null) {
                int i2 = c36511ht.A00;
                if (i2 == -1) {
                    i2 = C36511ht.A02(c36511ht) ? 1 : 0;
                    if (C36511ht.A08(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A04(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A0A(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A07(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A00(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A03(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A06(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A01(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A05(c36511ht)) {
                        i2++;
                    }
                    if (C36511ht.A09(c36511ht)) {
                        i2++;
                    }
                    c36511ht.A00 = i2;
                }
                strArr = new String[i2];
                int i3 = 0;
                if (C36511ht.A02(c36511ht)) {
                    strArr[0] = "CLOSE_CONNECTIONS_LOAD_STATUS_PROCESSOR_KEY";
                    i3 = 1;
                }
                if (C36511ht.A08(c36511ht)) {
                    strArr[i3] = "RANK_TYPE_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A04(c36511ht)) {
                    strArr[i3] = "DEDUPLICATE_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A0A(c36511ht)) {
                    strArr[i3] = "VALUE_MODEL_RANK_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A07(c36511ht)) {
                    strArr[i3] = "PRESENCE_OFF_LEGACY_RANK_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A00(c36511ht)) {
                    strArr[i3] = "AI_BOT_LIMIT_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A03(c36511ht)) {
                    strArr[i3] = "CONTACT_TYPE_FILTER_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A06(c36511ht)) {
                    strArr[i3] = "PRESENCE_COUNT_LIMIT_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A01(c36511ht)) {
                    strArr[i3] = "APPEND_CLOSE_CONNECTIONS_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A05(c36511ht)) {
                    strArr[i3] = "PAGES_FILTER_PROCESSOR_KEY";
                    i3++;
                }
                if (C36511ht.A09(c36511ht)) {
                    strArr[i3] = "REACHABLE_FILTER_PROCESSOR_KEY";
                }
                c36511ht.A0A = strArr;
            }
            C09U c09u = new C09U(strArr);
            while (c09u.hasNext()) {
                String str = (String) c09u.next();
                C36521hu c36521hu2 = c36491hr.A01;
                if (c36521hu2 != null) {
                    C36511ht c36511ht2 = c36521hu2.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c36511ht2.A0M;
                    c1ye.A05("messaging.tray.processor.InboxTrayLoaderResultProcessorInterfaceSpec", "processLoaderResult");
                    try {
                        if (str.equals("CLOSE_CONNECTIONS_LOAD_STATUS_PROCESSOR_KEY") && C36511ht.A02(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.closeconnections.CloseConnectionsLoadStatusProcessor", "processLoaderResult");
                            try {
                                try {
                                    Collection collection = (Collection) immutableMap.get("CLOSECONNECTIONS");
                                    boolean z2 = false;
                                    if (collection == null || collection.isEmpty()) {
                                        c56472fe2 = new C56472fe(c56482ff);
                                        c56472fe2.A03 = false;
                                    } else if (immutableMap.isEmpty()) {
                                        z2 = true;
                                        c56472fe2 = new C56472fe(c56482ff);
                                        c56472fe2.A03 = z2;
                                    } else {
                                        for (Map.Entry entry : immutableMap.entrySet()) {
                                            Object key = entry.getKey();
                                            List list2 = (List) entry.getValue();
                                            if (!C24750yX.areEqual(key, "CLOSECONNECTIONS") && !list2.isEmpty()) {
                                                break;
                                            }
                                        }
                                        z2 = true;
                                        c56472fe2 = new C56472fe(c56482ff);
                                        c56472fe2.A03 = z2;
                                    }
                                    c56482ff = new C56482ff(c56472fe2);
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        } else if (str.equals("RANK_TYPE_PROCESSOR_KEY") && C36511ht.A08(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.ranktype.TrayRankingTypeProcessor", "processLoaderResult");
                            TrayRankingTypeProcessor trayRankingTypeProcessor = c36511ht2.A07;
                            int i4 = 0;
                            if (!c56482ff.A03) {
                                if (!(((C31951Xi) trayRankingTypeProcessor.A02.A00.get()).A07() || ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) trayRankingTypeProcessor.A01.A00.get())).Ac4(72340009613070182L)) || (c56482ff.A00 == 0 && c56482ff.A04)) {
                                    i4 = 1;
                                } else if (((C31991Xn) trayRankingTypeProcessor.A01.A00.get()).A03(trayRankingTypeProcessor.A00)) {
                                    i4 = 2;
                                }
                            }
                            C56472fe c56472fe4 = new C56472fe(c56482ff);
                            c56472fe4.A01 = i4;
                            c56482ff = new C56482ff(c56472fe4);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("DEDUPLICATE_PROCESSOR_KEY") && C36511ht.A04(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.deduplicate.LoaderResultDeduplicationProcessor", "processLoaderResult");
                            LoaderResultDeduplicationProcessor loaderResultDeduplicationProcessor = c36511ht2.A03;
                            C56472fe c56472fe5 = new C56472fe(c56482ff);
                            boolean z3 = c56482ff.A03;
                            int i5 = c56482ff.A01;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            boolean zA07 = ((C31951Xi) loaderResultDeduplicationProcessor.A00.A00.get()).A07();
                            for (Map.Entry entry2 : immutableMap.entrySet()) {
                                Object key2 = entry2.getKey();
                                C24750yX.A0C(key2);
                                Object value = entry2.getValue();
                                C24750yX.A0C(value);
                                List<C56462fd> list3 = (List) value;
                                if (!key2.equals("CLOSECONNECTIONS") || !zA07 || z3 || i5 == 1) {
                                    if (!key2.equals("ACTIVENOW") || i5 != 1) {
                                        for (C56462fd c56462fd : list3) {
                                            String str2 = c56462fd.A00.A17;
                                            if (linkedHashMap.containsKey(str2)) {
                                                C56462fd c56462fd2 = (C56462fd) linkedHashMap.get(str2);
                                                if (c56462fd2 != null) {
                                                    C56452fc c56452fc = new C56452fc();
                                                    c56452fc.A00(c56462fd2.A00);
                                                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                                                    HeterogeneousMap heterogeneousMapA00 = c56462fd2.A00();
                                                    C24750yX.A0C(heterogeneousMapA00);
                                                    C35821gg c35821ggA01 = C35811gf.A01(heterogeneousMapA00);
                                                    HeterogeneousMap heterogeneousMapA002 = c56462fd.A00();
                                                    C24750yX.A0C(heterogeneousMapA002);
                                                    Map c06a = c35821ggA01.A00;
                                                    if (c06a == null) {
                                                        Map map = c35821ggA01.A01;
                                                        c06a = new C06A(map.size());
                                                        c06a.putAll(map);
                                                        c35821ggA01.A00 = c06a;
                                                    }
                                                    c06a.putAll(heterogeneousMapA002.A00);
                                                    c56452fc.A01(c35821ggA01.A00());
                                                    c56462fd = new C56462fd(c56452fc);
                                                }
                                            }
                                            linkedHashMap.put(str2, c56462fd);
                                        }
                                    }
                                }
                            }
                            c56472fe5.A02 = AbstractC07670Bu.A00(linkedHashMap.values());
                            c56482ff = new C56482ff(c56472fe5);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("VALUE_MODEL_RANK_PROCESSOR_KEY") && C36511ht.A0A(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.vmrank.LoaderResultValueModelRankingProcessor", "processLoaderResult");
                            LoaderResultValueModelRankingProcessor loaderResultValueModelRankingProcessor = c36511ht2.A09;
                            if (c56482ff.A01 == 2) {
                                FbUserSession fbUserSession = loaderResultValueModelRankingProcessor.A00;
                                ((C35991gy) ((C43921wR) loaderResultValueModelRankingProcessor.A02.A00.get()).A00.A00.get()).A02.A00.get();
                                String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36883027361334680L);
                                C24750yX.A0C(strBGD);
                                if (strBGD.length() == 0) {
                                    strBGD = "{\"ctr_multiply_values\" : {\"base_values\" : {\"is_active || is_recently_active\" : {\"viewed\" : \"inbox_active_now\"}, \"top_threads && top_threads_bound\": {\"viewed\": \"-500\"}}},\"ctr_value_features\": {\"inbox_active_now\": \"inbox_active_now\", \"is_active\": \"is_active\", \"is_recently_active\": \"is_recently_active\", \"top_threads\": \"top_thread_index>-1\", \"top_threads_bound\": \"top_thread_index<3\"}}";
                                }
                                C36171hI c36171hIA00 = C48162Af.A00(fbUserSession, loaderResultValueModelRankingProcessor.A05, (C48162Af) loaderResultValueModelRankingProcessor.A04.A00.get(), strBGD, c56482ff.A02, new String[0], true, true, true);
                                C24750yX.A0C(c36171hIA00);
                                ImmutableList immutableList = c36171hIA00.A01;
                                ImmutableList immutableList2 = c36171hIA00.A00;
                                C24750yX.A0B(immutableList2);
                                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList2, 10));
                                Iterator<E> it = immutableList2.iterator();
                                int i6 = 0;
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    int i7 = i6 + 1;
                                    if (i6 < 0) {
                                        AbstractC16250gj.A1L();
                                    } else {
                                        C56462fd c56462fd3 = (C56462fd) next;
                                        C56452fc c56452fc2 = new C56452fc();
                                        c56452fc2.A02 = new HashSet();
                                        if (c56462fd3 != null) {
                                            c56452fc2.A01 = c56462fd3.A01;
                                            c56452fc2.A00 = c56462fd3.A00;
                                            c56452fc2.A02 = new HashSet(c56462fd3.A02);
                                            Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
                                            HeterogeneousMap heterogeneousMapA003 = c56462fd3.A00();
                                            C24750yX.A0C(heterogeneousMapA003);
                                            C35821gg c35821ggA012 = C35811gf.A01(heterogeneousMapA003);
                                            AnonymousClass289 anonymousClass289 = TrayListItemRankLoggingMetadata.A01;
                                            E e2 = immutableList.get(i6);
                                            C24750yX.A0C(e2);
                                            c35821ggA012.A01(anonymousClass289, new TrayListItemRankLoggingMetadata((RankingLoggingItem) e2));
                                            c56452fc2.A01(c35821ggA012.A00());
                                            arrayList.add(new C56462fd(c56452fc2));
                                            i6 = i7;
                                        } else {
                                            C2N6.A06(c56462fd3);
                                        }
                                    }
                                    throw C0RU.createAndThrow();
                                }
                                C0M4 c0m4 = loaderResultValueModelRankingProcessor.A01.A00;
                                if (((int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).AxI(72621484595085967L)) > 0) {
                                    ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayList);
                                    ArrayList arrayListA0e = AbstractC12100Xa.A0e(AbstractC12100Xa.A0o(immutableListA00, (int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).AxI(72621484595085967L)), AbstractC12100Xa.A0s(AbstractC12100Xa.A0p(immutableListA00, (int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).AxI(72621484595085967L)), new C63172tS(loaderResultValueModelRankingProcessor, 4)));
                                    c56472fe = new C56472fe(c56482ff);
                                    c56472fe.A02 = AbstractC07670Bu.A00(arrayListA0e);
                                } else {
                                    c56472fe = new C56472fe(c56482ff);
                                    c56472fe.A02 = AbstractC07670Bu.A00(arrayList);
                                }
                                c56482ff = new C56482ff(c56472fe);
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("PRESENCE_OFF_LEGACY_RANK_PROCESSOR_KEY") && C36511ht.A07(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.presenceoffrank.PresenceOffLegacyRankingProcessor", "processLoaderResult");
                            final PresenceOffLegacyRankingProcessor presenceOffLegacyRankingProcessor = c36511ht2.A06;
                            if (c56482ff.A01 == 1) {
                                if (presenceOffLegacyRankingProcessor.A00 == null) {
                                    C31991Xn c31991Xn = (C31991Xn) C272118f.A01(68262);
                                    presenceOffLegacyRankingProcessor.A00 = ((C36001gz) C273418w.A0D(presenceOffLegacyRankingProcessor.A01)).A02(((C18N.A1X(C31991Xn.A01(c31991Xn), 72340009615036272L) || !((C31951Xi) C273418w.A0D(c31991Xn.A01)).A07()) && C18N.A1X(C31991Xn.A01(c31991Xn), 72340009614839662L)) ? EnumC36231hP.A0B : EnumC36231hP.A07);
                                }
                                C56472fe c56472fe6 = new C56472fe(c56482ff);
                                ImmutableList immutableList3 = c56482ff.A02;
                                C24750yX.A0C(immutableList3);
                                final C63172tS c63172tS = new C63172tS(new C62702se(6), 3);
                                c56472fe6.A02 = AbstractC07670Bu.A00(AbstractC12100Xa.A0s(immutableList3, new Comparator() { // from class: X.3aU
                                    @Override // java.util.Comparator
                                    public final int compare(Object obj, Object obj2) {
                                        Float fValueOf;
                                        Number numberA0m;
                                        TrayListItemMontageMetadata trayListItemMontageMetadata;
                                        Map map2;
                                        Number numberA0m2;
                                        TrayListItemMontageMetadata trayListItemMontageMetadata2;
                                        int iCompare = c63172tS.compare(obj, obj2);
                                        if (iCompare != 0) {
                                            return iCompare;
                                        }
                                        C56462fd c56462fd4 = (C56462fd) obj2;
                                        HeterogeneousMap heterogeneousMapA004 = c56462fd4.A00();
                                        AnonymousClass289 anonymousClass2892 = TrayListItemNotesMetadata.A01;
                                        TrayListItemNotesMetadata trayListItemNotesMetadata = (TrayListItemNotesMetadata) heterogeneousMapA004.A00(anonymousClass2892);
                                        float fFloatValue = 0.0f;
                                        if ((trayListItemNotesMetadata != null ? trayListItemNotesMetadata.A00 : null) != null || (trayListItemMontageMetadata2 = (TrayListItemMontageMetadata) heterogeneousMapA004.A00(TrayListItemMontageMetadata.A01)) == null || trayListItemMontageMetadata2.A00 == null) {
                                            Map map3 = presenceOffLegacyRankingProcessor.A00;
                                            fValueOf = Float.valueOf((map3 == null || (numberA0m = C18N.A0m(c56462fd4.A00.A17, map3)) == null) ? 0.0f : numberA0m.floatValue());
                                        } else {
                                            fValueOf = Float.valueOf(0.0f);
                                        }
                                        C56462fd c56462fd5 = (C56462fd) obj;
                                        HeterogeneousMap heterogeneousMapA005 = c56462fd5.A00();
                                        TrayListItemNotesMetadata trayListItemNotesMetadata2 = (TrayListItemNotesMetadata) heterogeneousMapA005.A00(anonymousClass2892);
                                        if (((trayListItemNotesMetadata2 != null && trayListItemNotesMetadata2.A00 != null) || (trayListItemMontageMetadata = (TrayListItemMontageMetadata) heterogeneousMapA005.A00(TrayListItemMontageMetadata.A01)) == null || trayListItemMontageMetadata.A00 == null) && (map2 = presenceOffLegacyRankingProcessor.A00) != null && (numberA0m2 = C18N.A0m(c56462fd5.A00.A17, map2)) != null) {
                                            fFloatValue = numberA0m2.floatValue();
                                        }
                                        return C06B.A00(fValueOf, Float.valueOf(fFloatValue));
                                    }
                                }));
                                c56482ff = new C56482ff(c56472fe6);
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("AI_BOT_LIMIT_PROCESSOR_KEY") && C36511ht.A00(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.aibotlimit.AiBotLimitProcessor", "processLoaderResult");
                            Collection collection2 = (Collection) immutableMap.get("ACTIVENOW");
                            if (collection2 != null && !collection2.isEmpty()) {
                                ImmutableList immutableList4 = c56482ff.A02;
                                C24750yX.A0C(immutableList4);
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                Iterator<E> it2 = immutableList4.iterator();
                                int i8 = 0;
                                while (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    C56462fd c56462fd4 = (C56462fd) next2;
                                    if (c56462fd4.A00.A0B()) {
                                        int i9 = i8 + 1;
                                        if (i8 >= 1) {
                                            i8 = i9;
                                            if (c56462fd4.A00().A00(TrayListItemNotesMetadata.A01) != null) {
                                            }
                                        }
                                        i8 = i9;
                                    }
                                    builder3.add(next2);
                                }
                                ImmutableList immutableListBuild = builder3.build();
                                C24750yX.A0C(immutableListBuild);
                                C56472fe c56472fe7 = new C56472fe(c56482ff);
                                c56472fe7.A02 = immutableListBuild;
                                c56482ff = new C56482ff(c56472fe7);
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("CONTACT_TYPE_FILTER_PROCESSOR_KEY") && C36511ht.A03(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.contacttypefilter.ContactTypeFilterProcessor", "processLoaderResult");
                            ContactTypeFilterProcessor contactTypeFilterProcessor = c36511ht2.A02;
                            if (C18960nH.A01.BYv(3)) {
                                ImmutableList immutableList5 = c56482ff.A02;
                                immutableList5.size();
                                Iterator<E> it3 = immutableList5.iterator();
                                while (it3.hasNext()) {
                                    it3.next();
                                }
                            }
                            ImmutableList immutableList6 = c56482ff.A02;
                            C24750yX.A0C(immutableList6);
                            ImmutableList.Builder builder4 = ImmutableList.builder();
                            Iterator<E> it4 = immutableList6.iterator();
                            while (it4.hasNext()) {
                                Object next3 = it4.next();
                                boolean zAc4 = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) contactTypeFilterProcessor.A01.A00.get())).Ac4(72340009620934540L);
                                Integer num = ((C56462fd) next3).A00.A10;
                                if (zAc4) {
                                    if (num == C0RG.A01) {
                                        builder4.add(next3);
                                    }
                                } else if (num != C0RG.A0C) {
                                    builder4.add(next3);
                                }
                            }
                            ImmutableList immutableListBuild2 = builder4.build();
                            C24750yX.A0C(immutableListBuild2);
                            if (!immutableListBuild2.equals(immutableList6)) {
                                C31941Xh c31941Xh = (C31941Xh) contactTypeFilterProcessor.A00.A00.get();
                                synchronized (c31941Xh) {
                                    try {
                                        C31941Xh.A01(c31941Xh, "active_now_has_page", "active_now_has_page");
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                            C56472fe c56472fe8 = new C56472fe(c56482ff);
                            c56472fe8.A02 = immutableListBuild2;
                            c56482ff = new C56482ff(c56472fe8);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("PRESENCE_COUNT_LIMIT_PROCESSOR_KEY") && C36511ht.A06(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.presencelimit.LimitPresenceCountProcessor", "processLoaderResult");
                            LimitPresenceCountProcessor limitPresenceCountProcessor = c36511ht2.A05;
                            if (((C31951Xi) limitPresenceCountProcessor.A03.A00.get()).A07() && (list = (List) immutableMap.get("ACTIVENOW")) != null && (!list.isEmpty())) {
                                C0M4 c0m42 = ((C36011h1) limitPresenceCountProcessor.A01.A00.get()).A00.A00;
                                C31991Xn c31991Xn2 = (C31991Xn) c0m42.get();
                                int iAxI = ((!((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn2)).Ac4(72340009619230589L) || ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn2)).Ac4(72340009622114200L)) ? (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592189361422935L) : (int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m42.get())).AxI(72621484595872401L)) + ((int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m42.get())).AxI(72621484598887066L));
                                ((C31931Xg) AbstractC272018e.A05(67933)).A01("load_active_users_show_count", iAxI);
                                ImmutableList immutableList7 = c56482ff.A02;
                                C24750yX.A0C(immutableList7);
                                if (immutableList7.size() > iAxI) {
                                    if (immutableMap.isEmpty()) {
                                        builder2 = new ImmutableList.Builder();
                                        c4ggA0e = C18N.A0e(immutableList7);
                                        int i10 = 0;
                                        while (c4ggA0e.hasNext()) {
                                        }
                                        ImmutableList immutableListBuild3 = builder2.build();
                                        C24750yX.A0C(immutableListBuild3);
                                        C56472fe c56472fe9 = new C56472fe(c56482ff);
                                        c56472fe9.A02 = immutableListBuild3;
                                        c56482ff = new C56482ff(c56472fe9);
                                    } else {
                                        for (Map.Entry entry3 : immutableMap.entrySet()) {
                                            Object key3 = entry3.getKey();
                                            List list4 = (List) entry3.getValue();
                                            if (!C24750yX.areEqual(key3, "ACTIVENOW") && !C24750yX.areEqual(key3, "CLOSECONNECTIONS") && !list4.isEmpty()) {
                                                builder2 = ImmutableList.builder();
                                                Iterator<E> it5 = immutableList7.iterator();
                                                int i11 = 0;
                                                while (it5.hasNext()) {
                                                    Object next4 = it5.next();
                                                    C56462fd c56462fd5 = (C56462fd) next4;
                                                    if (((C46M) limitPresenceCountProcessor.A02.A00.get()).BcN(c56462fd5.A00.A0n)) {
                                                        int i12 = i11 + 1;
                                                        if (i11 >= iAxI) {
                                                            HeterogeneousMap heterogeneousMapA004 = c56462fd5.A00();
                                                            C24750yX.A0C(heterogeneousMapA004);
                                                            if (heterogeneousMapA004.A00(TrayListItemNotesMetadata.A01) == null) {
                                                                i11 = i12;
                                                                if (heterogeneousMapA004.A00(TrayListItemMontageMetadata.A01) != null) {
                                                                }
                                                            }
                                                        }
                                                        i11 = i12;
                                                    }
                                                    builder2.add(next4);
                                                }
                                                ImmutableList immutableListBuild32 = builder2.build();
                                                C24750yX.A0C(immutableListBuild32);
                                                C56472fe c56472fe92 = new C56472fe(c56482ff);
                                                c56472fe92.A02 = immutableListBuild32;
                                                c56482ff = new C56482ff(c56472fe92);
                                            }
                                        }
                                        builder2 = new ImmutableList.Builder();
                                        c4ggA0e = C18N.A0e(immutableList7);
                                        int i102 = 0;
                                        while (c4ggA0e.hasNext()) {
                                            C56462fd c56462fd6 = (C56462fd) c4ggA0e.next();
                                            if (i102 >= iAxI) {
                                                break;
                                            }
                                            if (((C46M) C273418w.A0D(limitPresenceCountProcessor.A02)).BcN(c56462fd6.A00.A0n)) {
                                                i102++;
                                            }
                                            builder2.add((Object) c56462fd6);
                                        }
                                        ImmutableList immutableListBuild322 = builder2.build();
                                        C24750yX.A0C(immutableListBuild322);
                                        C56472fe c56472fe922 = new C56472fe(c56482ff);
                                        c56472fe922.A02 = immutableListBuild322;
                                        c56482ff = new C56482ff(c56472fe922);
                                    }
                                }
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("APPEND_CLOSE_CONNECTIONS_PROCESSOR_KEY") && C36511ht.A01(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.apendcloseconnection.LowInventoryAppendCloseConnectionsProcessor", "processLoaderResult");
                            LowInventoryAppendCloseConnectionsProcessor lowInventoryAppendCloseConnectionsProcessor = c36511ht2.A01;
                            int i13 = ((User) AbstractC272018e.A05(66265)).A0H;
                            C0M4 c0m43 = lowInventoryAppendCloseConnectionsProcessor.A01.A00;
                            if (i13 < ((int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m43.get())).AxI(72621484596462228L))) {
                                boolean z4 = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m43.get())).Ac4(72340009619689344L);
                                if (((C31951Xi) lowInventoryAppendCloseConnectionsProcessor.A02.A00.get()).A07() && z4) {
                                    ImmutableList immutableList8 = c56482ff.A02;
                                    C24750yX.A0C(immutableList8);
                                    boolean z5 = false;
                                    if (immutableList8.size() == 1 && C24750yX.areEqual(((C56462fd) immutableList8.get(0)).A00.A17, ((FbUserSessionImpl) lowInventoryAppendCloseConnectionsProcessor.A00).A00)) {
                                        z5 = true;
                                    } else {
                                        immutableList8.isEmpty();
                                    }
                                    List<C56462fd> list5 = (List) immutableMap.get("CLOSECONNECTIONS");
                                    if (list5 != null && !list5.isEmpty()) {
                                        C56472fe c56472fe10 = new C56472fe(c56482ff);
                                        if (z5) {
                                            builder = new ImmutableList.Builder();
                                            builder.addAll(immutableList8);
                                            builder.addAll(list5);
                                        } else {
                                            HashSet hashSet = new HashSet();
                                            Iterator<E> it6 = immutableList8.iterator();
                                            while (it6.hasNext()) {
                                                hashSet.add(((C56462fd) it6.next()).A00.A17);
                                            }
                                            builder = new ImmutableList.Builder();
                                            builder.addAll(immutableList8);
                                            for (C56462fd c56462fd7 : list5) {
                                                if (!hashSet.contains(c56462fd7.A00.A17)) {
                                                    builder.add((Object) c56462fd7);
                                                }
                                            }
                                        }
                                        ImmutableList immutableListBuild4 = builder.build();
                                        C24750yX.A0C(immutableListBuild4);
                                        c56472fe10.A02 = immutableListBuild4;
                                        c56482ff = new C56482ff(c56472fe10);
                                    }
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                        } else if (str.equals("PAGES_FILTER_PROCESSOR_KEY") && C36511ht.A05(c36511ht2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.pagesfilter.PagesFilterProcessor", "processLoaderResult");
                            PagesFilterProcessor pagesFilterProcessor = c36511ht2.A04;
                            ImmutableList immutableList9 = c56482ff.A02;
                            C24750yX.A0C(immutableList9);
                            ImmutableList.Builder builder5 = ImmutableList.builder();
                            Iterator<E> it7 = immutableList9.iterator();
                            while (it7.hasNext()) {
                                Object next5 = it7.next();
                                if (!((C56462fd) next5).A00.A0D()) {
                                    builder5.add(next5);
                                }
                            }
                            ImmutableList immutableListBuild5 = builder5.build();
                            C24750yX.A0C(immutableListBuild5);
                            C273418w c273418wA02 = AbstractC29061Hl.A02(pagesFilterProcessor.A00, 67406);
                            if (!immutableListBuild5.equals(immutableList9)) {
                                C31941Xh c31941Xh2 = (C31941Xh) c273418wA02.A00.get();
                                synchronized (c31941Xh2) {
                                    try {
                                        C31941Xh.A01(c31941Xh2, "active_now_has_page", "active_now_has_page");
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            C56472fe c56472fe11 = new C56472fe(c56482ff);
                            c56472fe11.A02 = immutableListBuild5;
                            c56482ff = new C56482ff(c56472fe11);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            if (!str.equals("REACHABLE_FILTER_PROCESSOR_KEY") || !C36511ht.A09(c36511ht2)) {
                                c1ye.A00();
                                throw AnonymousClass001.A0O();
                            }
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.tray.processor.unreachable.UnreachableFilterProcessor", "processLoaderResult");
                            UnreachableFilterProcessor unreachableFilterProcessor = c36511ht2.A08;
                            ImmutableList immutableList10 = c56482ff.A02;
                            C24750yX.A0C(immutableList10);
                            ImmutableList.Builder builder6 = ImmutableList.builder();
                            Iterator<E> it8 = immutableList10.iterator();
                            while (it8.hasNext()) {
                                Object next6 = it8.next();
                                User user = ((C56462fd) next6).A00;
                                C24750yX.A0C(user);
                                C2LD c2ld = user.A0g;
                                if (c2ld != C2LD.A0K && c2ld != C2LD.A09) {
                                    builder6.add(next6);
                                }
                            }
                            ImmutableList immutableListBuild6 = builder6.build();
                            C24750yX.A0C(immutableListBuild6);
                            C273418w c273418wA022 = AbstractC29061Hl.A02(unreachableFilterProcessor.A00, 67406);
                            if (!immutableListBuild6.equals(immutableList10)) {
                                C31941Xh c31941Xh3 = (C31941Xh) C273418w.A0D(c273418wA022);
                                synchronized (c31941Xh3) {
                                    try {
                                        C31941Xh.A01(c31941Xh3, "active_now_has_unreachable", "active_now_has_unreachable");
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                            }
                            C56472fe c56472fe12 = new C56472fe(c56482ff);
                            c56472fe12.A02 = immutableListBuild6;
                            c56482ff = new C56482ff(c56472fe12);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
            }
            return c56482ff;
        }
        C24750yX.A0O("processorInterface");
        throw C0RU.createAndThrow();
    }

    public static final ListenableFuture A01(C36491hr c36491hr, ImmutableMap immutableMap, boolean z) {
        C1I7 c1i7 = (C1I7) c36491hr.A02.A00.get();
        c1i7.A05 = new CallableC63512uA(c36491hr, immutableMap, 0, z);
        c1i7.A03("TrayLoaderResultProcessor");
        c1i7.A02("Foreground");
        return ((C1IT) c36491hr.A03.A00.get()).A03(c1i7.A01(), "None");
    }

    public static final ListenableFuture A02(final C36491hr c36491hr, final ImmutableMap immutableMap, final boolean z) {
        ListenableFuture listenableFutureA0A = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c36491hr.A05.A00.get())).Ac4(72340009613791080L) ? C1E6.A0A(new C4AA() { // from class: X.3V5
            @Override // p000X.C4AA
            public final ListenableFuture ADF() {
                return C1E6.A09(C36491hr.A00(this.A00, immutableMap, 0, z));
            }
        }, C1E5.A01) : ((AnonymousClass469) c36491hr.A04.A00.get()).submit(new CallableC63512uA(c36491hr, immutableMap, 1, z));
        C24750yX.A0C(listenableFutureA0A);
        return listenableFutureA0A;
    }
}
