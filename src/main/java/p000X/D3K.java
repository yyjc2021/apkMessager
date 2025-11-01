package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetModel;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.model.ChannelJoiningBottomSheetSubtitleModel;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbottomsheet.CommunityMessagingDisablingBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.events.joiningbottomsheetsubtitle.EventsJoiningBottomSheetSubtitle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D3K {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    /* JADX WARN: Removed duplicated region for block: B:63:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, Pj8 pj8, FbUserSession fbUserSession, D3K d3k, CL6 cl6, C27115Cp7 c27115Cp7, ThreadSummary threadSummary, Integer num, String str, Function0 function0) {
        boolean z;
        Object objPrevious;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, threadSummary, c0x0);
        C24750yX.A0G(num, 5);
        ThreadKey threadKey = threadSummary.A0g;
        if (threadKey == null || AbstractC165617oR.A0j(threadKey) == null) {
            z = false;
        } else {
            HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
            C24750yX.A0C(heterogeneousMapB06);
            z = true;
            if (!AbstractC68783Db.A00(heterogeneousMapB06)) {
            }
        }
        if (AbstractC52392Tx.A02(threadSummary)) {
            if (C18N.A1X(C461821h.A00((C461821h) C273418w.A0D(d3k.A03)), 36317461773496866L)) {
                ((GAK) C273418w.A0D(d3k.A04)).A00(context, fbUserSession, threadSummary);
                return;
            } else {
                C273318u.A06(d3k.A00.A00.A00, 82251);
                D0E.A00(c0x0, threadSummary);
                return;
            }
        }
        if (z) {
            Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
            long j = threadSummary.A06;
            C27782D3y c27782D3y = C27782D3y.A00;
            C26335Cbm c26335Cbm = CommunityMessagingDisablingBottomSheetDialogFragment.A06;
            if (lA0j == null) {
                throw AnonymousClass001.A0O();
            }
            c27782D3y.A00(c0x0, null, c26335Cbm, lA0j.longValue(), j);
            return;
        }
        C273418w.A0G(d3k.A02);
        CL6 cl62 = CL6.A03;
        C0M4 c0m4 = d3k.A02.A00;
        if (cl6 == cl62) {
            D8U.A00(context, c0x0, lifecycleOwner, pj8, fbUserSession, (D8U) c0m4.get(), cl62, threadSummary, num, str, new C22435AlZ(0, d3k, context, c27115Cp7, c0x0, fbUserSession, function0, threadSummary), null, false);
            return;
        }
        c0m4.get();
        if (cl6 == CL6.A05) {
            A01(context, c0x0, fbUserSession, d3k, c27115Cp7, threadSummary, num, str, null, function0);
            return;
        }
        if (C0A8.A01(c0x0)) {
            ListIterator listIteratorA14 = AbstractC22362AkN.A14(c0x0);
            while (true) {
                if (!listIteratorA14.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIteratorA14.previous();
                    if (((Fragment) objPrevious).mView != null) {
                        break;
                    }
                }
            }
            Fragment fragment = (Fragment) objPrevious;
            if (fragment != null) {
                MutableLiveData mutableLiveDataA01 = ((N3J) AbstractC93754aD.A0m(d3k.A00, fbUserSession, 131658)).A01(threadSummary.A0i.A04);
                DGH dgh = new DGH(context, c0x0, mutableLiveDataA01, fbUserSession, d3k, c27115Cp7, threadSummary, num, str, function0);
                if (mutableLiveDataA01 != null) {
                    mutableLiveDataA01.observe(fragment.getViewLifecycleOwner(), dgh);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, D3K d3k, C27115Cp7 c27115Cp7, ThreadSummary threadSummary, Integer num, String str, List list, Function0 function0) {
        boolean z;
        String string;
        int i;
        ChannelJoiningBottomSheetSubtitleModel channelJoiningBottomSheetSubtitleModel;
        ChannelJoiningBottomSheetSubtitleModel channelJoiningBottomSheetSubtitleModel2;
        C27323Csd c27323Csd = new C27323Csd(context, c0x0, fbUserSession, d3k, c27115Cp7, function0);
        C27110Cp1 c27110Cp1 = (C27110Cp1) AbstractC93744aC.A0f(d3k.A00, 82746);
        GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
        boolean zA1W = C18O.A1W(groupThreadDataAqk.A05, C2Mz.A02);
        boolean z2 = groupThreadDataAqk.A0F;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A17() && zA1W && !z2) {
            C27618Cyj c27618Cyj = (C27618Cyj) C273418w.A0D(c27110Cp1.A00);
            long j = threadSummary.A06;
            if (c27618Cyj.A02(fbUserSession, j)) {
                C0M4 c0m4 = c27618Cyj.A00.A00;
                if (AbstractC22360AkL.A0g(c0m4, j).Ac4(108367866034061316L) || AbstractC22360AkL.A0g(c0m4, j).Ac4(108367883213733903L)) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        ImmutableList.m410of();
        String strValueOf = String.valueOf(threadSummary.A1s);
        C2N6.A07(strValueOf, "channelName");
        MigColorScheme migColorSchemeA01 = ((C135306Wa) C273418w.A0D(c27110Cp1.A01)).A01(context, fbUserSession, threadSummary);
        C2N6.A07(migColorSchemeA01, "colorScheme");
        String strA0x = AbstractC22353AkE.A0x(threadKey);
        C2N6.A07(strA0x, "threadId");
        C26714CiN c26714CiN = (C26714CiN) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_joiningbottomsheetsubtitle_ChannelJoiningBottomSheetSubtitleInterfaceSpec", "All", new Object[]{context, threadSummary, list});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        D3X d3x = c26714CiN.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = d3x.A06;
        c1ye.A05("messaging.communitymessaging.joiningbottomsheetsubtitle.ChannelJoiningBottomSheetSubtitleInterfaceSpec", "getSubtitle");
        try {
            int i2 = d3x.A00;
            int i3 = i2;
            if (i2 == -1) {
                ?? A1N = AnonymousClass001.A1N(D3X.A01(d3x) ? 1 : 0);
                int i4 = A1N;
                if (D3X.A00(d3x)) {
                    i4 = A1N + 1;
                }
                d3x.A00 = i4;
                i3 = i4;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i3);
            try {
                if (D3X.A01(d3x)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.events.joiningbottomsheetsubtitle.EventsJoiningBottomSheetSubtitle", "getSubtitle");
                    try {
                        EventsJoiningBottomSheetSubtitle eventsJoiningBottomSheetSubtitle = d3x.A04;
                        List list2 = eventsJoiningBottomSheetSubtitle.A01;
                        if (list2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        Long l = ((BQZ) list2.get(0)).A06;
                        if (l != null) {
                            C1D3 c1d3A0E = AbstractC22364AkP.A0E();
                            sbA0k.append(eventsJoiningBottomSheetSubtitle.A00.getString(2132019897, AbstractC22364AkP.A0d(c1d3A0E, l, "EEE"), AbstractC22364AkP.A0d(c1d3A0E, l, "MMMM"), AbstractC22364AkP.A0d(c1d3A0E, l, "dd"), AbstractC22364AkP.A0d(c1d3A0E, l, "hh:mm aa")));
                        }
                        String str2 = ((BQZ) list2.get(0)).A09;
                        if (str2 != null) {
                            if (sbA0k.length() > 0) {
                                sbA0k.append(" \u2022 ");
                            }
                            sbA0k.append(str2);
                        }
                        String strA03 = C24750yX.A03(sbA0k);
                        if (AbstractC18130li.A0Q(strA03)) {
                            channelJoiningBottomSheetSubtitleModel2 = null;
                        } else {
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            Float fA0o = AbstractC22355AkG.A0o();
                            HashSet hashSetA0e = AbstractC93764aE.A0e("bottomPadding", hashSetA0x, hashSetA0x);
                            C29T c29t = C29T.A0D;
                            HashSet hashSetA13 = AbstractC22362AkN.A13("textStyle", hashSetA0e);
                            channelJoiningBottomSheetSubtitleModel2 = new ChannelJoiningBottomSheetSubtitleModel();
                            channelJoiningBottomSheetSubtitleModel2.A01 = fA0o;
                            channelJoiningBottomSheetSubtitleModel2.A02 = null;
                            channelJoiningBottomSheetSubtitleModel2.A03 = strA03;
                            channelJoiningBottomSheetSubtitleModel2.A00 = c29t;
                            channelJoiningBottomSheetSubtitleModel2.A04 = Collections.unmodifiableSet(hashSetA13);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        arrayListA0u.add(channelJoiningBottomSheetSubtitleModel2);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (D3X.A00(d3x)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channeljoining.bottomsheetsubtitle.ChatDescriptionBottomSheetSubtitle", "getSubtitle");
                    String str3 = d3x.A03.A00.Aqk().A0A;
                    if (str3 == null) {
                        channelJoiningBottomSheetSubtitleModel = null;
                    } else {
                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                        channelJoiningBottomSheetSubtitleModel = new ChannelJoiningBottomSheetSubtitleModel();
                        channelJoiningBottomSheetSubtitleModel.A01 = null;
                        channelJoiningBottomSheetSubtitleModel.A02 = null;
                        channelJoiningBottomSheetSubtitleModel.A03 = str3;
                        channelJoiningBottomSheetSubtitleModel.A00 = null;
                        channelJoiningBottomSheetSubtitleModel.A04 = Collections.unmodifiableSet(hashSetA0x2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    arrayListA0u.add(channelJoiningBottomSheetSubtitleModel);
                }
                while (true) {
                    int size = arrayListA0u.size();
                    int i5 = d3x.A00;
                    int i6 = i5;
                    if (i5 == -1) {
                        ?? A1N2 = AnonymousClass001.A1N(D3X.A01(d3x) ? 1 : 0);
                        int i7 = A1N2;
                        if (D3X.A00(d3x)) {
                            i7 = A1N2 + 1;
                        }
                        d3x.A00 = i7;
                        i6 = i7;
                    }
                    if (size >= i6) {
                        break;
                    } else {
                        arrayListA0u.add(null);
                    }
                }
                c1ye.A00();
                ImmutableList immutableListA0d = C18N.A0d(AbstractC12100Xa.A0j(arrayListA0u));
                if (zA1W && z2 && C18N.A1X(C273418w.A09(c27110Cp1.A00), 36320489723281845L)) {
                    i = 2132019926;
                } else if (z) {
                    i = 2132019854;
                } else {
                    if (zA1W) {
                        string = null;
                        String strA0y = AbstractC22353AkE.A0y(threadSummary);
                        String strA10 = AbstractC22362AkN.A10(threadSummary);
                        ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel = new ChannelJoiningBottomSheetModel();
                        channelJoiningBottomSheetModel.A09 = zA1W;
                        C2N6.A07(strValueOf, "channelName");
                        channelJoiningBottomSheetModel.A03 = strValueOf;
                        C2N6.A07(migColorSchemeA01, "colorScheme");
                        channelJoiningBottomSheetModel.A00 = migColorSchemeA01;
                        channelJoiningBottomSheetModel.A04 = strA10;
                        channelJoiningBottomSheetModel.A05 = strA0y;
                        channelJoiningBottomSheetModel.A0A = z2;
                        channelJoiningBottomSheetModel.A06 = string;
                        channelJoiningBottomSheetModel.A07 = str;
                        channelJoiningBottomSheetModel.A02 = num;
                        channelJoiningBottomSheetModel.A01 = immutableListA0d;
                        C2N6.A07(strA0x, "threadId");
                        channelJoiningBottomSheetModel.A08 = strA0x;
                        channelJoiningBottomSheetModel.A0B = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        CHG chg = MigBottomSheetDialogFragment.A00;
                        if (C0A8.A01(c0x0)) {
                            return;
                        }
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("thread_summary", threadSummary);
                        bundleA0G.putParcelable("model", channelJoiningBottomSheetModel);
                        ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment = new ChannelJoiningBottomSheetDialogFragment();
                        channelJoiningBottomSheetDialogFragment.setArguments(bundleA0G);
                        channelJoiningBottomSheetDialogFragment.A01 = c27323Csd;
                        channelJoiningBottomSheetDialogFragment.A0x(c0x0, AbstractC76793hO.A00(273));
                        return;
                    }
                    i = 2132019898;
                }
                string = context.getString(i);
                String strA0y2 = AbstractC22353AkE.A0y(threadSummary);
                String strA102 = AbstractC22362AkN.A10(threadSummary);
                ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel2 = new ChannelJoiningBottomSheetModel();
                channelJoiningBottomSheetModel2.A09 = zA1W;
                C2N6.A07(strValueOf, "channelName");
                channelJoiningBottomSheetModel2.A03 = strValueOf;
                C2N6.A07(migColorSchemeA01, "colorScheme");
                channelJoiningBottomSheetModel2.A00 = migColorSchemeA01;
                channelJoiningBottomSheetModel2.A04 = strA102;
                channelJoiningBottomSheetModel2.A05 = strA0y2;
                channelJoiningBottomSheetModel2.A0A = z2;
                channelJoiningBottomSheetModel2.A06 = string;
                channelJoiningBottomSheetModel2.A07 = str;
                channelJoiningBottomSheetModel2.A02 = num;
                channelJoiningBottomSheetModel2.A01 = immutableListA0d;
                C2N6.A07(strA0x, "threadId");
                channelJoiningBottomSheetModel2.A08 = strA0x;
                channelJoiningBottomSheetModel2.A0B = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                if (C0A8.A01(c0x0)) {
                }
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }
}
