package com.facebook.messaging.msys.thread.reactions.reactors.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.advancedcrypto.plugins.msgrreaction.msgrsenderfactory.MsgrSenderFactoryImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import p000X.ALY;
import p000X.AbstractC07670Bu;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC1732086v;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33555FrZ;
import p000X.AbstractC49822Hj;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BTR;
import p000X.C0CS;
import p000X.C0CT;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C112155Ng;
import p000X.C1281061o;
import p000X.C148706wT;
import p000X.C167487sb;
import p000X.C167537sg;
import p000X.C17700kr;
import p000X.C187108rC;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C195349Jh;
import p000X.C196989Pr;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C24750yX;
import p000X.C270717q;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29T;
import p000X.C37556Hsp;
import p000X.C38680IUv;
import p000X.C40699JOr;
import p000X.C41681s6;
import p000X.C41731sB;
import p000X.C42696KHo;
import p000X.C43847KmJ;
import p000X.C43848KmK;
import p000X.C4G6;
import p000X.C4H2;
import p000X.C51T;
import p000X.C96P;
import p000X.C9YR;
import p000X.HZX;
import p000X.IJE;
import p000X.InterfaceC22130AgG;
import p000X.InterfaceC44562Kyi;
import p000X.InterfaceC875945w;
import p000X.J1V;
import p000X.J6B;
import p000X.J6M;
import p000X.JKS;
import p000X.JNQ;
import p000X.JNR;
import p000X.JNS;
import p000X.KI2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MessageReactorsFragment extends SlidingSheetDialogFragment {
    public int A00;
    public LithoView A01;
    public MessageReactorsParams A02;
    public ThreadViewColorScheme A03;
    public InterfaceC22130AgG A04;
    public InterfaceC44562Kyi A06;
    public FbUserSession A09;
    public C40699JOr A0A;
    public C37556Hsp A0B;
    public InterfaceC875945w A05 = C96P.A00;
    public ImmutableMultimap A07 = ImmutableListMultimap.A00();
    public List A08 = C17700kr.A00;
    public final JNR A0C = new JNR(this);

    public static final LithoView A06(MessageReactorsFragment messageReactorsFragment, C4G6 c4g6) {
        Window window;
        LithoView lithoView = messageReactorsFragment.A01;
        String str = "lithoView";
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C24750yX.A0C(c41681s6);
            str = "messageReactorsReactionsListItemCreator";
            if (messageReactorsFragment.A0A != null) {
                C24750yX.A0G(c4g6, 0);
                Collection collectionAS3 = c4g6.AS3();
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(collectionAS3);
                Iterator it = collectionAS3.iterator();
                while (it.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it);
                    C24750yX.A0F(entryA13);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    Reactor reactor = (Reactor) entryA13.getValue();
                    if (reactor.A01.length() > 0) {
                        C24750yX.A0F(strA0j);
                        arrayListA0y.add(new BTR(reactor, strA0j, 29));
                    }
                }
                ImmutableList immutableListA00 = AbstractC07670Bu.A00(AbstractC12100Xa.A0s(arrayListA0y, new C270717q(new Function1[]{C43847KmJ.A00, C43848KmK.A00}, 2)));
                Dialog dialog = messageReactorsFragment.mDialog;
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    Context contextRequireContext = messageReactorsFragment.requireContext();
                    int size = c4g6.size();
                    if (size < 4) {
                        size = 4;
                    }
                    int i = size + 2;
                    int iA00 = (int) (AbstractC1732086v.A00(contextRequireContext) * 0.85d);
                    int iA002 = C0CS.A00(contextRequireContext, 60.0f) * i;
                    if (iA002 > iA00) {
                        iA002 = iA00;
                    }
                    window.setLayout(-1, iA002);
                }
                C38680IUv c38680IUv = new C38680IUv();
                IJE ije = new IJE(c38680IUv, c41681s6, 0, 0);
                ije.A03 = new String[]{"closeButton", "colorStrategy", "dataHandler", "fbUserSession", "initialSelectedTabIndex", "listItemCreator", "reactorsListItems"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                ije.A02 = bitSetA1D;
                ije.A01 = c38680IUv;
                ije.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession = messageReactorsFragment.A09;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    c38680IUv.A04 = fbUserSession;
                    bitSetA1D.set(3);
                    c38680IUv.A06 = new JNQ(messageReactorsFragment);
                    bitSetA1D.set(1);
                    c38680IUv.A00 = messageReactorsFragment.A00;
                    bitSetA1D.set(4);
                    InterfaceC44562Kyi interfaceC44562Kyi = messageReactorsFragment.A06;
                    if (interfaceC44562Kyi == null) {
                        str = "dataHandler";
                    } else {
                        c38680IUv.A09 = interfaceC44562Kyi;
                        bitSetA1D.set(2);
                        C40699JOr c40699JOr = messageReactorsFragment.A0A;
                        if (c40699JOr != null) {
                            c38680IUv.A08 = c40699JOr;
                            bitSetA1D.set(5);
                            C29T c29t = C29T.A0C;
                            int i2 = AbstractC49822Hj.A03(c29t).textSizeResId;
                            C38680IUv c38680IUv2 = ije.A01;
                            C41731sB c41731sB = ((AbstractC88894Cm) ije).A02;
                            c38680IUv2.A0B = Integer.valueOf(c41731sB.A05(i2));
                            ije.A01.A01 = AbstractC49822Hj.A04(c29t).A00(messageReactorsFragment.requireContext());
                            ije.A01.A0C = Integer.valueOf(c41731sB.A05(AbstractC49822Hj.A03(c29t).textSizeResId));
                            Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(messageReactorsFragment.requireContext());
                            C38680IUv c38680IUv3 = ije.A01;
                            c38680IUv3.A02 = typefaceA00;
                            c38680IUv3.A0A = immutableListA00;
                            ije.A02.set(6);
                            C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
                            ThreadViewColorScheme threadViewColorScheme = messageReactorsFragment.A03;
                            if (threadViewColorScheme == null) {
                                str = "threadColorScheme";
                            } else {
                                c195349JhA05.A2P(threadViewColorScheme.A0E);
                                c195349JhA05.A2L("");
                                c195349JhA05.A01.A00 = C9YR.A04;
                                ije.A01.A05 = AbstractC165627oS.A0U(c195349JhA05.A2N());
                                BitSet bitSet = ije.A02;
                                bitSet.set(0);
                                JNR jnr = messageReactorsFragment.A0C;
                                C38680IUv c38680IUv4 = ije.A01;
                                c38680IUv4.A07 = jnr;
                                C37556Hsp c37556Hsp = messageReactorsFragment.A0B;
                                if (c37556Hsp != null) {
                                    c38680IUv4.A03 = c37556Hsp;
                                    AbstractC88894Cm.A05(bitSet, ije.A03, 7);
                                    ije.A0D();
                                    lithoView.A11(ije.A01);
                                    return lithoView;
                                }
                                str = "onScrollListener";
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00ba A[Catch: Exception -> 0x0159, all -> 0x015f, TryCatch #2 {Exception -> 0x0159, blocks: (B:169:0x007a, B:171:0x007e, B:173:0x0084, B:189:0x00be, B:191:0x00ca, B:193:0x00d0, B:195:0x00d6, B:197:0x00dc, B:198:0x014f, B:188:0x00ba, B:174:0x0089, B:176:0x008f, B:178:0x0093, B:179:0x0098, B:185:0x00b1, B:182:0x009e, B:184:0x00ae, B:202:0x0155, B:203:0x0158), top: B:298:0x007a, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0378 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.1YE] */
    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        MessageReactorsParams messageReactorsParams;
        long j;
        int i2;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        C167537sg c167537sg;
        C167537sg c167487sb;
        List parcelableArrayList;
        FbUserSession fbUserSession;
        InterfaceC44562Kyi aly;
        int iBHe;
        ImmutableMultimap immutableMultimap;
        byte[] byteArray;
        int iA02 = C0DX.A02(1252888737);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (messageReactorsParams = (MessageReactorsParams) bundle2.getParcelable("PARAM_ARGS")) != null) {
            this.A02 = messageReactorsParams;
            this.A03 = (ThreadViewColorScheme) AbstractC165617oR.A0l(this, 66153);
            this.A09 = C18P.A0L(this);
            Context contextRequireContext = requireContext();
            MessageReactorsParams messageReactorsParams2 = this.A02;
            String str = "reactorsParams";
            if (messageReactorsParams2 != null) {
                ThreadKey threadKey = messageReactorsParams2.A01;
                FbUserSession fbUserSession2 = this.A09;
                if (fbUserSession2 != null) {
                    JKS jks = (JKS) C1Y5.A00("com_facebook_messaging_msys_thread_reactions_reactors_plugins_interfaces_senderfactory_ReactionsSenderFactoryInterfaceSpec", "All", new Object[]{contextRequireContext, threadKey, fbUserSession2, messageReactorsParams2.A03, this.A05});
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    J6M j6m = jks.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = j6m.A05;
                    c1ye.A05("messaging.msys.thread.reactions.reactors.senderfactory.ReactionsSenderFactoryInterfaceSpec", "getReactionsSender");
                    try {
                        C1YE c1ye2 = j6m.A08;
                        if (c1ye2 != 0) {
                            if (j6m.A08 == C1Y5.A03) {
                            }
                            IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("Reactions sender is required for all thread types. Please add implementations for ReactionsSenderFactoryInterface for new thread types.");
                            C0DX.A08(-1683043482, iA02);
                            throw illegalArgumentExceptionA0L;
                        }
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye2 = j6m.A05;
                            c1ye2.A02("messaging.advancedcrypto.msgrreaction.msgrsenderfactory.MsgrSenderFactoryImplementation");
                            try {
                                C4H2 c4h2 = j6m.A02;
                                if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.advancedcrypto.plugins.msgrreaction.AdvancedcryptoMsgrreactionKillSwitch")) == null) {
                                    int i3 = C1Y5.A00;
                                    int i4 = J1V.A00;
                                    if (i4 != i3 || (bool = J1V.A01) == null) {
                                        if (J1V.A01 == null || i4 != i3) {
                                            atomicInteger.getAndIncrement();
                                            c1ye2.A03("messaging.advancedcrypto.msgrreaction.AdvancedcryptoMsgrreactionKillSwitch");
                                            try {
                                                try {
                                                    J1V.A01 = true;
                                                    J1V.A00 = i3;
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                c1ye2.A01();
                                            }
                                        }
                                        zBooleanValue = J1V.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                } else {
                                    zBooleanValue = boolBZU.booleanValue();
                                }
                                if (zBooleanValue) {
                                    ThreadKey threadKey2 = j6m.A04;
                                    C24750yX.A0G(threadKey2, 0);
                                    if (threadKey2.A15() || threadKey2.A1S() || threadKey2.A16() || threadKey2.A1D()) {
                                        FbUserSession fbUserSession3 = j6m.A01;
                                        Context context = j6m.A00;
                                        HeterogeneousMap heterogeneousMap = j6m.A07;
                                        InterfaceC875945w interfaceC875945w = j6m.A06;
                                        C24750yX.A0G(fbUserSession3, 1);
                                        C24750yX.A0G(context, 3);
                                        C24750yX.A0G(heterogeneousMap, 4);
                                        C24750yX.A0G(interfaceC875945w, 5);
                                        MsgrSenderFactoryImplementation msgrSenderFactoryImplementation = new MsgrSenderFactoryImplementation();
                                        ((J6B) msgrSenderFactoryImplementation).A01 = fbUserSession3;
                                        ((J6B) msgrSenderFactoryImplementation).A05 = threadKey2;
                                        ((J6B) msgrSenderFactoryImplementation).A00 = context;
                                        msgrSenderFactoryImplementation.A07 = heterogeneousMap;
                                        ((J6B) msgrSenderFactoryImplementation).A04 = C273318u.A00(67523);
                                        ((J6B) msgrSenderFactoryImplementation).A03 = C273318u.A00(68532);
                                        ((J6B) msgrSenderFactoryImplementation).A02 = C273318u.A00(68531);
                                        C271918d.A00(69014).get();
                                        ((J6B) msgrSenderFactoryImplementation).A06 = new C112155Ng(threadKey2);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        msgrSenderFactoryImplementation.A01 = fbUserSession3;
                                        msgrSenderFactoryImplementation.A04 = threadKey2;
                                        msgrSenderFactoryImplementation.A00 = context;
                                        msgrSenderFactoryImplementation.A06 = heterogeneousMap;
                                        msgrSenderFactoryImplementation.A05 = interfaceC875945w;
                                        msgrSenderFactoryImplementation.A02 = C273518x.A00(68537);
                                        msgrSenderFactoryImplementation.A03 = C273318u.A00(68493);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        j6m.A03 = msgrSenderFactoryImplementation;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    j6m.A08 = obj;
                                    C18P.A17(c1ye2);
                                    if (j6m.A08 == C1Y5.A03) {
                                        try {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.advancedcrypto.msgrreaction.msgrsenderfactory.MsgrSenderFactoryImplementation", "getReactionsSender");
                                            try {
                                                MsgrSenderFactoryImplementation msgrSenderFactoryImplementation2 = j6m.A03;
                                                C273418w.A0G(msgrSenderFactoryImplementation2.A02);
                                                FbUserSession fbUserSession4 = msgrSenderFactoryImplementation2.A01;
                                                ThreadKey threadKey3 = msgrSenderFactoryImplementation2.A04;
                                                if (C1281061o.A00(threadKey3)) {
                                                    C273418w.A0G(msgrSenderFactoryImplementation2.A03);
                                                    c167487sb = new C167487sb(msgrSenderFactoryImplementation2.A00, fbUserSession4, new C148706wT(threadKey3), ((J6B) msgrSenderFactoryImplementation2).A06, msgrSenderFactoryImplementation2.A05, msgrSenderFactoryImplementation2.A06);
                                                } else {
                                                    C273418w.A0G(((J6B) msgrSenderFactoryImplementation2).A04);
                                                    ThreadKey threadKey4 = ((J6B) msgrSenderFactoryImplementation2).A05;
                                                    C24750yX.A0G(threadKey4, 0);
                                                    C1BN.A0A();
                                                    if (threadKey4.A1S() || C18N.A1X(C1CO.A08(), 36318707311720507L) || threadKey4.A16()) {
                                                        C273418w.A0G(((J6B) msgrSenderFactoryImplementation2).A02);
                                                        c167537sg = new C167537sg(((J6B) msgrSenderFactoryImplementation2).A00, ((J6B) msgrSenderFactoryImplementation2).A01, new C148706wT(threadKey4), ((J6B) msgrSenderFactoryImplementation2).A06, msgrSenderFactoryImplementation2.A07);
                                                    } else {
                                                        C273418w.A0G(((J6B) msgrSenderFactoryImplementation2).A03);
                                                        Context context2 = ((J6B) msgrSenderFactoryImplementation2).A00;
                                                        FbUserSession fbUserSession5 = ((J6B) msgrSenderFactoryImplementation2).A01;
                                                        C18P.A1I(context2, fbUserSession5);
                                                        C42696KHo c42696KHo = new C42696KHo();
                                                        c42696KHo.A00 = AbstractC29061Hl.A00(context2, fbUserSession5, 65700);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c167537sg = c42696KHo;
                                                    }
                                                    c167487sb = c167537sg;
                                                }
                                                C18P.A18(c1ye);
                                                if (c167487sb != null) {
                                                    this.A04 = c167487sb;
                                                    MessageReactorsParams messageReactorsParams3 = this.A02;
                                                    if (messageReactorsParams3 != null) {
                                                        boolean zIsEmpty = messageReactorsParams3.A08.isEmpty();
                                                        MessageReactorsParams messageReactorsParams4 = this.A02;
                                                        if (zIsEmpty) {
                                                            if (messageReactorsParams4 != null) {
                                                                if (bundle == null || (byteArray = bundle.getByteArray("ARG_UPDATED_REACTIONS_MAP")) == null) {
                                                                    immutableMultimap = messageReactorsParams4.A04;
                                                                    this.A07 = immutableMultimap;
                                                                    aly = new ALY(immutableMultimap);
                                                                    this.A06 = aly;
                                                                    C24750yX.A0G(C0RG.A01, 1);
                                                                    C40699JOr c40699JOr = new C40699JOr();
                                                                    c40699JOr.A00 = AbstractC22354AkF.A0D();
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    this.A0A = c40699JOr;
                                                                    this.A0B = new C37556Hsp(new C187108rC(this, 0));
                                                                    if (bundle != null) {
                                                                        iBHe = bundle.getInt("SAVED_SELECTED_TAB_INDEX");
                                                                    } else {
                                                                        MessageReactorsParams messageReactorsParams5 = this.A02;
                                                                        if (messageReactorsParams5 != null) {
                                                                            String str2 = messageReactorsParams5.A07;
                                                                            if (str2.length() > 0) {
                                                                                InterfaceC44562Kyi interfaceC44562Kyi = this.A06;
                                                                                if (interfaceC44562Kyi == null) {
                                                                                    str = "dataHandler";
                                                                                } else {
                                                                                    iBHe = interfaceC44562Kyi.BHe(str2);
                                                                                }
                                                                            } else {
                                                                                iBHe = messageReactorsParams5.A00;
                                                                            }
                                                                        }
                                                                    }
                                                                    this.A00 = iBHe;
                                                                    i = 350589332;
                                                                } else {
                                                                    Parcel parcelObtain = Parcel.obtain();
                                                                    parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                                                                    parcelObtain.setDataPosition(0);
                                                                    HashMultimap hashMultimap = new HashMultimap();
                                                                    C51T.A0B(parcelObtain, hashMultimap);
                                                                    immutableMultimap = (ImmutableMultimap) ((C4G6) AbstractC33555FrZ.A00.invoke(hashMultimap));
                                                                    if (immutableMultimap == null) {
                                                                    }
                                                                    this.A07 = immutableMultimap;
                                                                    aly = new ALY(immutableMultimap);
                                                                    this.A06 = aly;
                                                                    C24750yX.A0G(C0RG.A01, 1);
                                                                    C40699JOr c40699JOr2 = new C40699JOr();
                                                                    c40699JOr2.A00 = AbstractC22354AkF.A0D();
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    this.A0A = c40699JOr2;
                                                                    this.A0B = new C37556Hsp(new C187108rC(this, 0));
                                                                    if (bundle != null) {
                                                                    }
                                                                    this.A00 = iBHe;
                                                                    i = 350589332;
                                                                }
                                                            }
                                                        } else if (messageReactorsParams4 != null) {
                                                            if (Build.VERSION.SDK_INT >= 33) {
                                                                if (bundle != null) {
                                                                    parcelableArrayList = bundle.getParcelableArrayList("ARG_UPDATED_REACTION_COUNTS", MessageReactionCount.class);
                                                                    if (parcelableArrayList == null) {
                                                                    }
                                                                    this.A08 = parcelableArrayList;
                                                                    Context contextRequireContext2 = requireContext();
                                                                    fbUserSession = this.A09;
                                                                    if (fbUserSession != null) {
                                                                        ImmutableList immutableListA0d = C18N.A0d(this.A08);
                                                                        MessageReactorsParams messageReactorsParams6 = this.A02;
                                                                        if (messageReactorsParams6 != null) {
                                                                            long j2 = messageReactorsParams6.A01.A04;
                                                                            String str3 = messageReactorsParams6.A06;
                                                                            JNS jns = new JNS(this);
                                                                            KI2 ki2 = new KI2();
                                                                            ki2.A01 = contextRequireContext2;
                                                                            ki2.A03 = fbUserSession;
                                                                            ki2.A02 = this;
                                                                            ki2.A00 = j2;
                                                                            ki2.A08 = str3;
                                                                            ki2.A07 = jns;
                                                                            ki2.A0B = true;
                                                                            ki2.A04 = AbstractC93734aB.A0W();
                                                                            ki2.A05 = C273318u.A00(66265);
                                                                            ki2.A06 = C273318u.A00(115074);
                                                                            ki2.A0A = C18N.A10();
                                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                            Iterator<E> it = immutableListA0d.iterator();
                                                                            while (it.hasNext()) {
                                                                                Object next = it.next();
                                                                                if (((MessageReactionCount) next).A00 > 0) {
                                                                                    arrayListA0t.add(next);
                                                                                }
                                                                            }
                                                                            ki2.A09 = AbstractC12100Xa.A0g(AbstractC12100Xa.A0s(arrayListA0t, new HZX(9)));
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            aly = ki2;
                                                                            this.A06 = aly;
                                                                            C24750yX.A0G(C0RG.A01, 1);
                                                                            C40699JOr c40699JOr22 = new C40699JOr();
                                                                            c40699JOr22.A00 = AbstractC22354AkF.A0D();
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            this.A0A = c40699JOr22;
                                                                            this.A0B = new C37556Hsp(new C187108rC(this, 0));
                                                                            if (bundle != null) {
                                                                            }
                                                                            this.A00 = iBHe;
                                                                            i = 350589332;
                                                                        }
                                                                    }
                                                                }
                                                                parcelableArrayList = messageReactorsParams4.A08;
                                                                this.A08 = parcelableArrayList;
                                                                Context contextRequireContext22 = requireContext();
                                                                fbUserSession = this.A09;
                                                                if (fbUserSession != null) {
                                                                }
                                                            } else {
                                                                if (bundle != null) {
                                                                    parcelableArrayList = bundle.getParcelableArrayList("ARG_UPDATED_REACTION_COUNTS");
                                                                    if (parcelableArrayList == null) {
                                                                    }
                                                                    this.A08 = parcelableArrayList;
                                                                    Context contextRequireContext222 = requireContext();
                                                                    fbUserSession = this.A09;
                                                                    if (fbUserSession != null) {
                                                                    }
                                                                }
                                                                parcelableArrayList = messageReactorsParams4.A08;
                                                                this.A08 = parcelableArrayList;
                                                                Context contextRequireContext2222 = requireContext();
                                                                fbUserSession = this.A09;
                                                                if (fbUserSession != null) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    C24750yX.A0O(str);
                                                }
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = 820237276;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    IllegalArgumentException illegalArgumentExceptionA0L2 = AnonymousClass001.A0L("Reactions sender is required for all thread types. Please add implementations for ReactionsSenderFactoryInterface for new thread types.");
                                    C0DX.A08(-1683043482, iA02);
                                    throw illegalArgumentExceptionA0L2;
                                }
                            } catch (Exception e3) {
                                j6m.A08 = C1Y5.A03;
                                throw e3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye2.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i2 = -1763805368;
                            C0CT.A00(j, i2);
                            throw th;
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                C24750yX.A0O("fbUserSession");
            } else {
                C24750yX.A0O(str);
            }
            throw C0RU.createAndThrow();
        }
        C18960nH.A0G("MessageReactorsFragment", "MessageReactorsFragment was instantiated without required arguments.");
        A10();
        i = -150436238;
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(-1628675666);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        }
        this.A01 = new LithoView(AbstractC22357AkI.A0I(this));
        InterfaceC44562Kyi interfaceC44562Kyi = this.A06;
        if (interfaceC44562Kyi == null) {
            C24750yX.A0O("dataHandler");
            throw C0RU.createAndThrow();
        }
        LithoView lithoViewA06 = A06(this, interfaceC44562Kyi.B8r(this.A00));
        C0DX.A08(1395312653, iA02);
        return lithoViewA06;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putInt("SAVED_SELECTED_TAB_INDEX", this.A00);
        Parcel parcelObtain = Parcel.obtain();
        ImmutableMultimap immutableMultimap = this.A07;
        C24750yX.A0F(parcelObtain);
        C18P.A1I(immutableMultimap, parcelObtain);
        C51T.A0D(parcelObtain, immutableMultimap);
        bundle.putByteArray("ARG_UPDATED_REACTIONS_MAP", parcelObtain.marshall());
        bundle.putParcelableArrayList("ARG_UPDATED_REACTION_COUNTS", AnonymousClass001.A0v(this.A08));
    }
}
