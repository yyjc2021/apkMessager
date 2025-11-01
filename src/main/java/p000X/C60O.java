package p000X;

import android.content.Context;
import android.util.Pair;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.60O, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C60O {
    public LifecycleOwner A00;
    public ServiceException A01;
    public ThreadKey A02;
    public InterfaceC165357np A03;
    public InterfaceC22169Agx A05;
    public InterfaceC165037nE A06;
    public C180638eX A07;
    public C1277760e A08;
    public C135496Wv A09;
    public Capabilities A0A;
    public ImmutableList A0B;
    public Number A0C;
    public boolean A0D;
    public final Context A0E;
    public final MediatorLiveData A0F;
    public final FbUserSession A0G;
    public final C4EB A0H;
    public final C273418w A0K;
    public final C273418w A0N;
    public final C273418w A0O;
    public final InterfaceC162507iq A0S;
    public final InterfaceC162507iq A0T;
    public final C1277360a A0U;
    public final InterfaceC164257lq A0V;
    public final Set A0W;
    public final Context A0X;
    public final C60R A0Y;
    public final C273418w A0J = C273518x.A00(67682);
    public final C273418w A0R = C273518x.A00(68284);
    public final C273418w A0Q = C273518x.A00(66917);
    public final C273418w A0L = C273518x.A00(66918);
    public final C273418w A0M = C273518x.A00(66919);
    public final C273418w A0I = C273518x.A00(16424);
    public final C273418w A0P = C273318u.A00(67367);
    public C60P A04 = C60P.A07;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.60d] */
    public C60O(FbUserSession fbUserSession, Context context) {
        this.A0E = context;
        this.A0G = fbUserSession;
        this.A0N = C273318u.A01(context, 66811);
        this.A0X = context;
        this.A0K = C27791Ba.A00(context, 65619);
        this.A0O = AbstractC29061Hl.A02(fbUserSession, 66803);
        C60R c60r = new C60R(fbUserSession, context);
        this.A0Y = c60r;
        this.A0S = c60r.A00;
        this.A0T = c60r.A01;
        this.A0U = c60r.A02;
        this.A0F = new MediatorLiveData();
        this.A0B = ImmutableList.m410of();
        this.A0W = new C0SN(0);
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A0K.A00.get()));
        c1Dq.A05(new C30201ECu(this, 12), "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI");
        this.A0H = c1Dq.A02();
        this.A0A = C5TE.A06;
        final C1277560c c1277560c = new C1277560c(fbUserSession, new C1277460b(this));
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession2 = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A0V = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316014367484423L) ? new InterfaceC164257lq(c1277560c) { // from class: X.60d
            public final InterfaceC164257lq A00;

            {
                this.A00 = c1277560c;
            }

            @Override // p000X.InterfaceC164257lq
            public void Ctr(FbUserSession fbUserSession3, C60U c60u, C180688eh c180688eh, boolean z) {
                C24750yX.A0G(c60u, 1);
                if (z) {
                    MessagesCollection messagesCollection = c60u.A01;
                    C60U c60u2 = null;
                    if (messagesCollection != null) {
                        int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36597489344253789L);
                        if (messagesCollection.A03) {
                            ImmutableList immutableList = messagesCollection.A01;
                            if (iAxI < immutableList.size()) {
                                C5T1 c5t1A00 = MessagesCollection.A00(messagesCollection);
                                c5t1A00.A01(immutableList.subList(0, iAxI));
                                c5t1A00.A03 = false;
                                MessagesCollection messagesCollection2 = new MessagesCollection(c5t1A00);
                                User user = c60u.A05;
                                ThreadSummary threadSummary = c60u.A03;
                                C60X c60x = c60u.A07;
                                List list = c60u.A08;
                                DataFetchDisposition dataFetchDisposition = c60u.A00;
                                ThreadCustomization threadCustomization = c60u.A02;
                                C60Y c60y = c60u.A04;
                                C33901cz c33901cz = c60u.A06;
                                C24750yX.A0G(c60x, 2);
                                C24750yX.A0G(dataFetchDisposition, 6);
                                C24750yX.A0G(c60y, 8);
                                C24750yX.A0G(c33901cz, 9);
                                c60u2 = new C60U(dataFetchDisposition, messagesCollection2, threadCustomization, threadSummary, c60y, user, c33901cz, c60x, list, true);
                            }
                        }
                    }
                    InterfaceC164257lq interfaceC164257lq = this.A00;
                    if (c60u2 == null) {
                        interfaceC164257lq.Ctr(fbUserSession3, c60u, c180688eh, true);
                        return;
                    }
                    interfaceC164257lq.Ctr(fbUserSession3, c60u2, c180688eh, true);
                }
                this.A00.Ctr(fbUserSession3, c60u, c180688eh, false);
            }

            @Override // p000X.InterfaceC164257lq
            public void Cty(C60U c60u, C180688eh c180688eh) {
                C24750yX.A0G(c60u, 0);
                this.A00.Cty(c60u, c180688eh);
            }

            @Override // p000X.InterfaceC164257lq
            public void clear() {
                this.A00.clear();
            }
        } : c1277560c;
    }

    public static final InterfaceC182638if A00(C60O c60o, C60U c60u) {
        if (c60o.A0A.A00(47)) {
            return C141266jF.A00;
        }
        C33901cz c33901cz = c60u.A06;
        Object obj = C141266jF.A00;
        Object objA02 = c33901cz.A02(null, InterfaceC182638if.class);
        if (objA02 != null) {
            obj = objA02;
        }
        return (InterfaceC182638if) obj;
    }

    public static final C180688eh A01(C60O c60o) {
        ArrayList arrayList;
        C135496Wv c135496Wv = c60o.A09;
        if (c135496Wv != null) {
            C6SR c6sr = c135496Wv.A00;
            if (C6SR.A13(c6sr)) {
                C136086Zo c136086Zo = (C136086Zo) c6sr.A3A.get();
                FbUserSession fbUserSession = c6sr.A0F;
                if (fbUserSession != null) {
                    arrayList = c136086Zo.A03(fbUserSession);
                } else {
                    AnonymousClass066.A00(fbUserSession);
                }
            } else {
                arrayList = new ArrayList();
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
            C24750yX.A0C(immutableListCopyOf);
            C135496Wv c135496Wv2 = c60o.A09;
            if (c135496Wv2 != null) {
                ImmutableList immutableListM410of = ImmutableList.m410of();
                ImmutableList immutableListCopyOf2 = ImmutableList.copyOf(c135496Wv2.A00.A0r.A08.values());
                C24750yX.A0C(immutableListCopyOf2);
                C135496Wv c135496Wv3 = c60o.A09;
                if (c135496Wv3 != null) {
                    ImmutableSet immutableSetA08 = ImmutableSet.A08(c135496Wv3.A00.A3b);
                    C24750yX.A0C(immutableSetA08);
                    C135496Wv c135496Wv4 = c60o.A09;
                    if (c135496Wv4 != null) {
                        C6SR c6sr2 = c135496Wv4.A00;
                        return new C180688eh(c6sr2.A0h, c6sr2.A11, immutableListCopyOf2, immutableListCopyOf, immutableListM410of, immutableSetA08, c6sr2.A1W);
                    }
                }
            }
            C24750yX.A0O("rowItemsCallbacks");
        } else {
            C24750yX.A0O("rowItemsCallbacks");
        }
        throw C0RU.createAndThrow();
    }

    public static final ImmutableList A02(C60U c60u) {
        ImmutableList immutableListA02;
        MessagesCollection messagesCollection = c60u.A01;
        List list = c60u.A08;
        if (messagesCollection == null) {
            immutableListA02 = ImmutableList.m410of();
        } else {
            if (messagesCollection.A03) {
                if (list == null) {
                    immutableListA02 = messagesCollection.A01;
                } else {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    builder.addAll(list);
                    immutableListA02 = C1C4.A02(builder, messagesCollection.A01);
                }
                if (immutableListA02 == null) {
                    C24750yX.A0F(immutableListA02);
                    return immutableListA02;
                }
                return immutableListA02;
            }
            immutableListA02 = messagesCollection.A01;
        }
        C24750yX.A0C(immutableListA02);
        return immutableListA02;
    }

    public static final void A03(ThreadKey threadKey, C60O c60o, List list) {
        if (C24750yX.areEqual(threadKey, c60o.A02)) {
            ((C22G) c60o.A0J.A00.get()).A00(c60o.A0F, ImmutableList.copyOf((Collection) list));
        }
    }

    public static final void A04(C60O c60o, C60P c60p) {
        MessagesCollection messagesCollection = c60p.A01;
        List list = c60p.A05;
        int size = messagesCollection != null ? 0 + messagesCollection.A01.size() : 0;
        if (list != null) {
            size += list.size();
        }
        InterfaceC165357np interfaceC165357np = c60o.A03;
        if (interfaceC165357np != null) {
            interfaceC165357np.D41(size);
        }
        C181238fx c181238fx = (C181238fx) c60o.A0R.A00.get();
        InterfaceC162507iq interfaceC162507iq = c60o.A0S;
        C24750yX.A0G(interfaceC162507iq, 0);
        C60Z c60z = (C60Z) interfaceC162507iq;
        if (((C1CI) c181238fx.A00.A00.get()).A0A()) {
            c60z.A00.setValue(c60p);
        } else {
            c60z.A00.postValue(c60p);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02df A[Catch: all -> 0x047a, TryCatch #1 {all -> 0x047a, blocks: (B:3:0x0008, B:5:0x0016, B:7:0x001e, B:9:0x005a, B:10:0x0062, B:13:0x008a, B:15:0x00dc, B:16:0x00e2, B:18:0x00e8, B:20:0x0100, B:21:0x010b, B:23:0x0114, B:25:0x0122, B:26:0x0130, B:28:0x013b, B:30:0x0149, B:35:0x0154, B:38:0x015a, B:40:0x0164, B:41:0x0169, B:45:0x017a, B:134:0x032d, B:139:0x0343, B:141:0x036c, B:143:0x0373, B:148:0x0385, B:150:0x03b4, B:152:0x03b9, B:154:0x03bf, B:156:0x03c7, B:158:0x03ce, B:160:0x03d2, B:161:0x03d6, B:146:0x0380, B:162:0x03e5, B:164:0x03ff, B:184:0x0479, B:165:0x0404, B:170:0x0410, B:171:0x0444, B:172:0x0453, B:174:0x0459, B:46:0x0195, B:47:0x01ac, B:49:0x01b2, B:51:0x01c0, B:53:0x01cc, B:56:0x01d4, B:58:0x01da, B:60:0x01e0, B:62:0x01e6, B:63:0x01ea, B:64:0x01fa, B:66:0x0200, B:81:0x0234, B:83:0x023a, B:85:0x0240, B:87:0x0244, B:88:0x0248, B:93:0x025a, B:100:0x0271, B:102:0x0277, B:104:0x0283, B:106:0x0289, B:95:0x025e, B:97:0x026a, B:114:0x02a4, B:116:0x02b8, B:118:0x02c0, B:121:0x02c8, B:131:0x030b, B:133:0x0316, B:137:0x0334, B:125:0x02d9, B:126:0x02df, B:127:0x02e3, B:183:0x0475, B:70:0x0210, B:72:0x0214, B:74:0x021a, B:129:0x02ec, B:130:0x02f2, B:180:0x0464, B:181:0x0469, B:182:0x046e), top: B:190:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C60O c60o, C60U c60u, C180688eh c180688eh) {
        boolean z;
        boolean z2;
        Pair pair;
        int iIntValue;
        InterfaceC22329Ajq interfaceC22329Ajq;
        Integer num;
        int iIntValue2;
        boolean z3;
        Message messageB38;
        C02M.A05("ThreadViewFragmentViewModel.computeRowItemsForPendingSendInner", -165414079);
        try {
            ThreadKey threadKey = c60o.A02;
            if (((C60U) c60o.A0U.getValue()).A04.A00 <= 0) {
                throw AnonymousClass001.A0P("Existing thread must be non-empty with either messages or pending messages");
            }
            MessagesCollection messagesCollection = c60u.A01;
            ImmutableList immutableList = c60o.A0B;
            c60o.A0B = A02(c60u);
            C60Y c60y = c60u.A04;
            c60o.A0C = c60y.A03.A02;
            C6HM c6hm = (C6HM) c60o.A0N.A00.get();
            Context context = c60o.A0E;
            FbUserSession fbUserSession = c60o.A0G;
            ImmutableList immutableList2 = c60o.A0B;
            C24750yX.A0B(immutableList2);
            C24750yX.A0F(immutableList);
            ThreadSummary threadSummary = c60u.A03;
            ImmutableSet immutableSet = c180688eh.A05;
            if (messagesCollection != null) {
                z = messagesCollection.A02;
                z2 = messagesCollection.A03;
            } else {
                z = true;
                z2 = true;
            }
            ImmutableList immutableList3 = c180688eh.A04;
            ImmutableList immutableList4 = c180688eh.A03;
            ImmutableCollection immutableCollection = c180688eh.A02;
            MontageBucketInfo montageBucketInfo = c180688eh.A00;
            boolean zA00 = c60o.A0A.A00(20);
            ImmutableList immutableList5 = (ImmutableList) c60o.A0F.getValue();
            if (immutableList5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Set set = c60o.A0W;
            InterfaceC182638if interfaceC182638ifA00 = A00(c60o, c60u);
            Capabilities capabilities = c60o.A0A;
            C24750yX.A0G(immutableList, 4);
            C24750yX.A0G(immutableList4, 10);
            C24750yX.A0G(set, 15);
            C24750yX.A0G(capabilities, 17);
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c6hm.A04.A00.get();
            C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
            c102184psA03.A02.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342158894733797716L)) {
                Iterator it = c102184psA03.A08.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    QuickPerformanceLogger quickPerformanceLoggerA00 = C102184ps.A00(c102184psA03);
                    int iHashCode = strA0h.hashCode();
                    quickPerformanceLoggerA00.markerAnnotate(5505076, iHashCode, "is_pending", true);
                    if (C102184ps.A04(c102184psA03, strA0h)) {
                        C102184ps.A00(c102184psA03).markerAnnotate(231283540, iHashCode, "is_pending", true);
                    }
                }
            }
            MessagingPerformanceLogger.A0F(messagingPerformanceLogger);
            if (immutableList2.size() <= 3) {
                throw AbstractC93744aC.A0V();
            }
            List listA05 = C17700kr.A00;
            C51192Og c51192Og = new C51192Og();
            int size = immutableList2.size();
            for (int i = 0; i < size; i++) {
                c51192Og.put(immutableList2.get(i), Integer.valueOf(i));
            }
            ImmutableList immutableListBuild = null;
            int iIntValue3 = -1;
            int size2 = immutableList.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i2 = size2 - 1;
                    Integer num2 = (Integer) c51192Og.get(immutableList.get(size2));
                    if (num2 != null) {
                        int iIntValue4 = num2.intValue();
                        if (iIntValue4 != -1) {
                            int i3 = iIntValue4 - 1;
                            while (i3 >= 0 && i2 >= 0 && immutableList2.get(i3) == immutableList.get(i2)) {
                                i3--;
                                i2--;
                            }
                            pair = new Pair(Integer.valueOf(i3 + 1), num2);
                        }
                    } else if (i2 < 0) {
                        break;
                    } else {
                        size2 = i2;
                    }
                }
                pair = null;
            } else {
                pair = null;
            }
            List listA052 = null;
            if (pair == null) {
                iIntValue = -1;
                interfaceC22329Ajq = null;
                C6HM.A03(fbUserSession, null, immutableList5, "Could not find any message overlap", immutableList2, immutableList, null, -1, -1, false);
            } else {
                iIntValue3 = ((Number) pair.first).intValue();
                iIntValue = ((Number) pair.second).intValue();
                C4GG it2 = immutableList5.iterator();
                C24750yX.A0C(it2);
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) it2.next();
                    Integer numBBN = interfaceC22329Ajq2.BBN();
                    Integer num3 = C0RG.A00;
                    if (numBBN != num3 && (num = (Integer) c51192Og.get(interfaceC22329Ajq2.B38())) != null) {
                        int iIntValue5 = num.intValue();
                        if (iIntValue5 > iIntValue) {
                            break;
                        }
                        if (iIntValue5 >= iIntValue3) {
                            Message messageB382 = interfaceC22329Ajq2.B38();
                            if (messageB382 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (it2.hasNext()) {
                                ImmutableSet immutableSet2 = C2A7.A07;
                                boolean zA0W = messageB382.A0D != null ? C2A7.A0W(messageB382) : false;
                                C0M4 c0m4 = c6hm.A03.A00;
                                boolean zA02 = ((C82883ss) c0m4.get()).A02(messageB382);
                                while (it2.hasNext()) {
                                    interfaceC22329Ajq = (InterfaceC22329Ajq) it2.next();
                                    Integer numBBN2 = interfaceC22329Ajq.BBN();
                                    if (numBBN2 != num3) {
                                        if ((zA02 || zA0W) && numBBN != C0RG.A0C) {
                                            Message messageB383 = interfaceC22329Ajq.B38();
                                            if (messageB383 != null) {
                                                boolean zA0W2 = C2A7.A0W(messageB383);
                                                boolean zA022 = ((C82883ss) c0m4.get()).A02(messageB383);
                                                if ((!zA02 || zA022) && (!zA0W || zA0W2)) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                        Message messageB384 = interfaceC22329Ajq.B38();
                                        if (messageB384 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (it2.hasNext()) {
                                            boolean zA0W3 = messageB384.A0D != null ? C2A7.A0W(messageB384) : false;
                                            boolean zA023 = ((C82883ss) c0m4.get()).A02(messageB384);
                                            if ((zA023 || zA0W3) && numBBN2 != C0RG.A0C) {
                                                while (it2.hasNext()) {
                                                    InterfaceC22329Ajq interfaceC22329Ajq3 = (InterfaceC22329Ajq) it2.next();
                                                    if (interfaceC22329Ajq3.BBN() != num3 && (messageB38 = interfaceC22329Ajq3.B38()) != null) {
                                                        boolean zA0W4 = C2A7.A0W(messageB38);
                                                        boolean zA024 = ((C82883ss) c0m4.get()).A02(messageB38);
                                                        if ((zA023 && !zA024) || (zA0W3 && !zA0W4)) {
                                                            break;
                                                        } else {
                                                            interfaceC22329Ajq = interfaceC22329Ajq3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        Integer num4 = (Integer) c51192Og.get(interfaceC22329Ajq.B38());
                                        if (num4 == null || (iIntValue2 = num4.intValue()) < iIntValue3 || iIntValue2 > iIntValue) {
                                            break;
                                        }
                                        Message messageB385 = interfaceC22329Ajq.B38();
                                        Function function = C6HM.A08;
                                        String strA0Z = AbstractC10760Rg.A0Z("Newest unchanged item has a null oldest message: ", (String) function.apply(interfaceC22329Ajq));
                                        if (messageB385 != null) {
                                            Integer num5 = (Integer) c51192Og.get(messageB385);
                                            if (num5 != null) {
                                                z3 = true;
                                                if (num5.intValue() < 0) {
                                                }
                                                String strA0Z2 = AbstractC10760Rg.A0Z("Newest unchanged item's oldest message is not present in messages: ", (String) function.apply(interfaceC22329Ajq));
                                                if (z3) {
                                                    C0OO.A02(z3, strA0Z2);
                                                } else {
                                                    if (num5 == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    int iIntValue6 = num5.intValue();
                                                    if (iIntValue6 >= immutableList2.size() - 1) {
                                                        C6HM.A03(fbUserSession, interfaceC22329Ajq, immutableList5, "Could not find an unchanged item before the beginning of previousRowItems", immutableList2, immutableList, null, iIntValue3, iIntValue, false);
                                                    } else {
                                                        listA05 = AbstractC29301Ir.A05(immutableList2.subList(0, iIntValue6 + 2));
                                                    }
                                                }
                                            }
                                            z3 = false;
                                            String strA0Z22 = AbstractC10760Rg.A0Z("Newest unchanged item's oldest message is not present in messages: ", (String) function.apply(interfaceC22329Ajq));
                                            if (z3) {
                                            }
                                        } else {
                                            C0OO.A01(messageB385, strA0Z);
                                        }
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            }
                        }
                    }
                }
                interfaceC22329Ajq = null;
                C6HM.A03(fbUserSession, null, immutableList5, "Could not find an unchanged item within the message overlap", immutableList2, immutableList, null, iIntValue3, iIntValue, false);
            }
            if (!listA05.isEmpty() && threadSummary != null) {
                ArrayList arrayListA02 = C6HM.A02(fbUserSession, c6hm, new C181248fy(context, interfaceC182638ifA00, threadSummary, montageBucketInfo, c60y, null, capabilities, immutableList4, immutableCollection, listA05, immutableList3, immutableSet, set, 0L, z, z2, zA00, false, false, false));
                if (interfaceC22329Ajq == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int size3 = arrayListA02.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        break;
                    }
                    if (!interfaceC22329Ajq.Bat((InterfaceC22329Ajq) arrayListA02.get(i4))) {
                        i4++;
                    } else if (i4 >= 0) {
                        ImmutableList immutableListSubList = immutableList5.subList(immutableList5.indexOf(interfaceC22329Ajq) + 1, immutableList5.size());
                        List listA053 = AbstractC29301Ir.A05(arrayListA02.subList(i4, arrayListA02.size()));
                        C24750yX.A0G(listA053, 0);
                        if (((C34581eE) c6hm.A05.A00.get()).A00()) {
                            Iterator it3 = listA053.iterator();
                            loop5: while (true) {
                                boolean z4 = false;
                                while (it3.hasNext()) {
                                    Object next = it3.next();
                                    if (next instanceof C197449Rs) {
                                        it3.remove();
                                        z4 = true;
                                    } else if (z4 && (next instanceof C178098Yy)) {
                                        it3.remove();
                                    }
                                }
                                break loop5;
                            }
                        }
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.addAll(listA053);
                        builder.addAll(immutableListSubList);
                        immutableListBuild = builder.build();
                    }
                }
                C6HM.A03(fbUserSession, interfaceC22329Ajq, immutableList5, "Newest unchanged item from previousRowItems not found in pendingRowItems", immutableList2, immutableList, arrayListA02, iIntValue3, iIntValue, true);
                listA052 = immutableListBuild;
            }
            ArrayList arrayList = new ArrayList();
            if (immutableListBuild == null) {
                if (threadSummary != null) {
                    List listA054 = AbstractC29301Ir.A05(immutableList2);
                    C24750yX.A0C(listA054);
                    listA052 = AbstractC29301Ir.A05(C6HM.A02(fbUserSession, c6hm, new C181248fy(context, interfaceC182638ifA00, threadSummary, montageBucketInfo, c60y, null, capabilities, immutableList4, immutableCollection, listA054, immutableList3, immutableSet, set, 0L, z, z2, zA00, false, false, false)));
                } else {
                    listA052 = arrayList;
                }
            }
            A03(threadKey, c60o, listA052);
            C182328i2 c182328i2 = (C182328i2) c60o.A0O.A00.get();
            synchronized (c182328i2) {
                try {
                    c182328i2.A00.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            C02M.A00(553289803);
        } catch (Throwable th2) {
            C02M.A00(1988433889);
            throw th2;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.60O) */
    public static final synchronized void A06(C60O c60o, Class cls, Object obj, String str) {
        synchronized (c60o) {
            InterfaceC162507iq interfaceC162507iq = c60o.A0T;
            C33901cz c33901cz = (C33901cz) interfaceC162507iq.getValue();
            if (c33901cz == null || !C24750yX.areEqual(c33901cz.A02(str, cls), obj)) {
                C24750yX.A0G(c33901cz, 0);
                C478428q c478428q = new C478428q(c33901cz.A00);
                if (obj == null) {
                    c478428q.A00.remove(Integer.valueOf(C33901cz.A00(cls, str)));
                } else {
                    c478428q.A02(cls, obj, str);
                }
                ((C60Z) interfaceC162507iq).A00.setValue(c478428q.A00());
            }
        }
    }

    public int A07(String str) {
        C24750yX.A0G(str, 0);
        ImmutableList immutableList = (ImmutableList) this.A0F.getValue();
        if (immutableList != null) {
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) immutableList.get(i);
                if ((interfaceC22329Ajq instanceof C181488gO) && str.equals(((C181488gO) interfaceC22329Ajq).A03.A1f)) {
                    return (immutableList.size() - 1) - i;
                }
            }
        }
        return -1;
    }

    public C60U A08() {
        return (C60U) this.A0U.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09() {
        boolean z;
        ImmutableList immutableList = (ImmutableList) this.A0F.getValue();
        if (immutableList != null) {
            z = immutableList.isEmpty();
        }
        this.A0V.Ctr(this.A0G, A08(), A01(this), !(!z));
    }
}
