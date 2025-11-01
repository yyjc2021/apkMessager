package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.6Ty */
/* loaded from: classes4.dex */
public final class C134766Ty extends C79Z {
    public FrameLayout A00;
    public S3Y A01;
    public final FbUserSession A03;
    public final C273418w A09;
    public final InterfaceC141096ir A0E;
    public final InterfaceC164467mE A0F;
    public final InterfaceC1519378y A0G;
    public final InterfaceC50464OTy A0H;
    public final Context A0I;
    public final C273418w A04 = C273518x.A00(147528);
    public final C273418w A07 = C273518x.A00(32873);
    public final C273418w A08 = C273518x.A00(16759);
    public final C273418w A0A = C273518x.A00(68226);
    public final C273418w A05 = C273518x.A00(16880);
    public final C273418w A0D = C273518x.A00(16398);
    public final C273418w A0B = C273518x.A00(16414);
    public final C273418w A0C = C273318u.A00(68090);
    public WeakReference A02 = new WeakReference(null);
    public final C273418w A06 = C273518x.A00(67425);

    public C134766Ty(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC1519378y interfaceC1519378y, InterfaceC50464OTy interfaceC50464OTy) {
        this.A0I = context;
        this.A0E = interfaceC141096ir;
        this.A0H = interfaceC50464OTy;
        this.A0G = interfaceC1519378y;
        this.A0F = interfaceC164467mE;
        this.A03 = fbUserSession;
        this.A09 = C273318u.A01(context, 98717);
        interfaceC163697ks.Cm5(this);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.6Ty) */
    public static final synchronized void A00(C134766Ty c134766Ty) {
        synchronized (c134766Ty) {
            if (c134766Ty.A01 == null) {
                S3Y s3y = new S3Y(c134766Ty.A0F.getContext());
                c134766Ty.A01 = s3y;
                FrameLayout frameLayout = c134766Ty.A00;
                if (frameLayout == null) {
                    throw AnonymousClass001.A0O();
                }
                frameLayout.addView(s3y);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:267:0x0184, code lost:
    
        r1 = r4.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0186, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0187, code lost:
    
        r1.A01 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0189, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0361 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C134766Ty c134766Ty, ImmutableList immutableList, ImmutableList immutableList2) {
        EnumC171507zT enumC171507zT;
        ThreadSummary threadSummaryA00;
        ParticipantInfo participantInfo;
        boolean z;
        C4DA c4daA00;
        C4DA c4da;
        int i;
        String strA00;
        C0SJ c0sj = new C0SJ(0);
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) it.next();
            if (interfaceC22329Ajq instanceof C181488gO) {
                String str = ((C181488gO) interfaceC22329Ajq).A03.A1q;
                if (str == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                c0sj.put(str, interfaceC22329Ajq);
            }
        }
        int size = immutableList2.size();
        boolean z2 = true;
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (immutableList2.get(i2) instanceof C181488gO) {
                E e = immutableList2.get(i2);
                C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.messaging.threadview.rows.RowMessageItem");
                C181488gO c181488gO = (C181488gO) e;
                Message message = c181488gO.A03;
                String str2 = message.A1q;
                if (str2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (!c0sj.containsKey(str2) || AbstractC139246fZ.A02(message)) {
                    C8ZH c8zh = (C8ZH) c134766Ty.A0C.A00.get();
                    C24750yX.A0G(c134766Ty.A03, 0);
                    Message message2 = c181488gO.A03;
                    if (message2 == null) {
                        C24750yX.A0F(message2);
                    }
                    if (c8zh.A01.A00.get() == C02P.A0Q && (c8zh.A04.A01(message2.A1w) || C171387zH.A00(message2.A0F().A00))) {
                        enumC171507zT = EnumC171507zT.A04;
                    } else {
                        C171407zJ c171407zJ = c8zh.A02;
                        String str3 = message2.A1w;
                        if (!c171407zJ.A00(str3)) {
                            String str4 = message2.A0F().A00;
                            if (C24750yX.areEqual(C171407zJ.A01, str4)) {
                                enumC171507zT = EnumC171507zT.A02;
                            } else if (c8zh.A06.A00(str3) || !(str4 == null || AbstractC18130li.A0Q(str4) || !C171427zL.A01.contains(str4))) {
                                enumC171507zT = EnumC171507zT.A0A;
                            } else if (AbstractC139246fZ.A02(message2)) {
                                enumC171507zT = EnumC171507zT.A07;
                            } else {
                                GenericAdminMessageInfo genericAdminMessageInfo = message2.A0D;
                                C8ZK c8zk = null;
                                if (genericAdminMessageInfo != null) {
                                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                                    if (genericAdminMessageExtensibleData == null) {
                                        genericAdminMessageExtensibleData = null;
                                    }
                                    InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
                                    if (instantGameInfoProperties != null) {
                                        c8zk = instantGameInfoProperties.A00;
                                    }
                                }
                                if (c8zk == C8ZK.LEADERBOARD_1ST) {
                                    enumC171507zT = EnumC171507zT.A06;
                                } else if (c8zh.A05.A00(str4)) {
                                    enumC171507zT = EnumC171507zT.A09;
                                } else if (c8zh.A03.A00(str4)) {
                                    enumC171507zT = EnumC171507zT.A03;
                                } else {
                                    C8YU c8yu = c181488gO.A04;
                                    C8ZN c8zn = (C8ZN) c8yu.A00(C8ZN.class);
                                    C0M4 c0m4 = c8zh.A00.A00;
                                    c0m4.get();
                                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315099539449271L) || c8zn == null || c8zn.A00.isEmpty()) {
                                        C8ZN c8zn2 = (C8ZN) c8yu.A00(C8ZN.class);
                                        c0m4.get();
                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315099539449271L) && c8zn2 != null && !c8zn2.A00.isEmpty()) {
                                            ImmutableList immutableList3 = c8zn2.A00;
                                            if (!immutableList3.isEmpty() && ((MagicWordRange) immutableList3.get(0)).A03) {
                                                enumC171507zT = EnumC171507zT.A05;
                                            }
                                        }
                                        enumC171507zT = EnumC171507zT.A08;
                                    } else {
                                        ImmutableList immutableList4 = c8zn.A00;
                                        if (immutableList4.isEmpty() || !((MagicWordRange) immutableList4.get(0)).A03) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (enumC171507zT != EnumC171507zT.A08) {
                        if (!z2 || enumC171507zT == EnumC171507zT.A05) {
                            if (enumC171507zT == EnumC171507zT.A05 && !z3 && (threadSummaryA00 = InterfaceC1519378y.A00(c134766Ty.A0G)) != null && (!((C182088hX) AbstractC93744aC.A0c(c134766Ty.A0F.getContext(), 1, 68367)).A02(threadSummaryA00) || (participantInfo = message.A0L) == null || participantInfo.A0F == C2MA.NOT_BLOCKED)) {
                                if (((C54182bI) C273418w.A0D(c134766Ty.A06)).A00(threadSummaryA00.A0i)) {
                                    if (threadSummaryA00.A0C <= message.A05) {
                                        ((InterfaceC88614Az) c134766Ty.A04.A00.get()).DDo(C0RG.A0C, C0RG.A00, new RunnableC50153OEn(c134766Ty, c181488gO, enumC171507zT, (immutableList2.size() - 1) - i2), "maybeRunEffectsForMessage");
                                        z3 = true;
                                    }
                                } else if (threadSummaryA00.A0C < message.A05) {
                                }
                            }
                        }
                    }
                } else {
                    C181488gO c181488gO2 = (C181488gO) c0sj.get(str2);
                    if (!c181488gO.A0d || message.A09 == null) {
                        z = false;
                        C0M4 c0m42 = c134766Ty.A07.A00;
                        c4daA00 = C82883ss.A00((C82883ss) c0m42.get(), message);
                        c4da = C4DA.PAYMENT;
                        if (c4daA00 != c4da || z) {
                            ((InterfaceC88614Az) c134766Ty.A04.A00.get()).DDo(C0RG.A0C, C0RG.A00, new RunnableC50119ODf(message, c134766Ty, c181488gO2), "maybeRunPaymentEffectForMessage");
                            z3 = true;
                        }
                        if (c181488gO2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (c181488gO2.A03.A04() == C2A9.A0M && !c181488gO2.A0j && (c181488gO.A03.A04() == C2A9.A0N || c181488gO.A0j)) {
                            String str5 = message.A1q;
                            StringBuilder sb = new StringBuilder();
                            sb.append(EnumC114065Wr.MESSAGE_SENT);
                            sb.append(str5);
                            String string = sb.toString();
                            C4DA c4daA002 = C82883ss.A00((C82883ss) c0m42.get(), message);
                            C114775aW c114775aW = (C114775aW) c134766Ty.A0A.A00.get();
                            if (c4daA002 == c4da) {
                                C24750yX.A0G(string, 0);
                                strA00 = AbstractC76793hO.A00(612);
                            } else {
                                C24750yX.A0G(string, 1);
                                strA00 = "sent";
                            }
                            C114775aW.A02(c114775aW, strA00, string);
                        }
                        if (c134766Ty.A0H.isVisible()) {
                            ImmutableCollection immutableCollectionA0H = c181488gO2.A03.A00().A01.A0H();
                            C24750yX.A0C(immutableCollectionA0H);
                            ImmutableMultimap immutableMultimap = c181488gO.A03.A00().A00;
                            C24750yX.A0C(immutableMultimap);
                            C4GG it2 = immutableMultimap.AS3().iterator();
                            C24750yX.A0C(it2);
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it2.next();
                                C24750yX.A0F(entry);
                                ReactionMetaData reactionMetaData = (ReactionMetaData) entry.getValue();
                                UserKey userKey = reactionMetaData.A00;
                                C24750yX.A0C(userKey);
                                c134766Ty.A08.A00.get();
                                ImmutableSet immutableSet = C2A7.A07;
                                if (!userKey.equals(AbstractC272018e.A05(66272)) && !immutableCollectionA0H.contains(userKey) && reactionMetaData.A01 != C0RG.A01) {
                                    break;
                                }
                            }
                        }
                        C8Z7 c8z7 = c181488gO.A06;
                        synchronized (c8z7) {
                            C8Z7 c8z72 = c181488gO2.A06;
                            synchronized (c8z72) {
                                i = c8z72.A00;
                            }
                            c8z7.A00 = i;
                            if (c8z7.A06 || !c8z72.A06) {
                                c8z7.A06 = c8z72.A06;
                            }
                        }
                    } else {
                        C0M4 c0m43 = c134766Ty.A08.A00;
                        if (((C2A7) c0m43.get()).A12(message) || ((C2A7) c0m43.get()).A11(message)) {
                            z = true;
                        }
                        C0M4 c0m422 = c134766Ty.A07.A00;
                        c4daA00 = C82883ss.A00((C82883ss) c0m422.get(), message);
                        c4da = C4DA.PAYMENT;
                        if (c4daA00 != c4da) {
                            ((InterfaceC88614Az) c134766Ty.A04.A00.get()).DDo(C0RG.A0C, C0RG.A00, new RunnableC50119ODf(message, c134766Ty, c181488gO2), "maybeRunPaymentEffectForMessage");
                            z3 = true;
                            if (c181488gO2 != null) {
                            }
                        }
                    }
                }
                z2 = false;
            }
        }
    }
}
