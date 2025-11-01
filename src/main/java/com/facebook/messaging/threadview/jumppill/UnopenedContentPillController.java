package com.facebook.messaging.threadview.jumppill;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import p000X.A4Y;
import p000X.A5z;
import p000X.AEF;
import p000X.AbstractC066106z;
import p000X.AbstractC156167Uc;
import p000X.AbstractC156177Ud;
import p000X.AbstractC165597oP;
import p000X.AbstractC29061Hl;
import p000X.AbstractC41102JcB;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BSP;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C118265hN;
import p000X.C134476Sv;
import p000X.C135986Zd;
import p000X.C136066Zm;
import p000X.C136076Zn;
import p000X.C152537Bm;
import p000X.C154917Le;
import p000X.C158017b4;
import p000X.C181488gO;
import p000X.C187818sd;
import p000X.C187828se;
import p000X.C18N;
import p000X.C18O;
import p000X.C1927196v;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2A9;
import p000X.C2P5;
import p000X.C35301fk;
import p000X.C41681s6;
import p000X.C4GG;
import p000X.C4KZ;
import p000X.C61692qy;
import p000X.C62112rg;
import p000X.C6SR;
import p000X.C6TQ;
import p000X.C82883ss;
import p000X.C83343tv;
import p000X.C9OR;
import p000X.E8H;
import p000X.InterfaceC165367nq;
import p000X.InterfaceC21983Adg;
import p000X.InterfaceC22304AjR;
import p000X.InterfaceC22329Ajq;

/* loaded from: classes4.dex */
public final class UnopenedContentPillController {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(UnopenedContentPillController.class, "messageClassifier", "getMessageClassifier()Lcom/facebook/messaging/messageclassifier/MessageClassifier;"), new C072509z(UnopenedContentPillController.class, "attachmentDataFactory", "getAttachmentDataFactory()Lcom/facebook/messaging/attachments/AttachmentDataFactory;"), new C072509z(UnopenedContentPillController.class, "jumpPillLogger", "getJumpPillLogger()Lcom/facebook/messaging/threadview/jumppill/JumpPillLogger;")};
    public static final C136066Zm Companion = new C136066Zm();
    public static final int FALLBACK_NUMBER_OF_MESSAGES_VISIBLE = 5;
    public static final int MAX_UNREAD_COUNT_THRESHOLD = 200;
    public static final int PILL_APPEAR_ANIMATION_START_DIP = 50;
    public static final int PRECALCULATED_INITIALISED_POSITION = Integer.MIN_VALUE;
    public final C273418w attachmentDataFactory$delegate;
    public final InterfaceC21983Adg callback;
    public final C41681s6 compContext;
    public E8H componentCallback;
    public C154917Le containerView;
    public final Context context;
    public final FbUserSession fbUserSession;
    public int firstUnreadPosition;
    public TriState includeLastMessageInThreadLocal;
    public boolean isInSearchInChat;
    public boolean isVisible;
    public final C273418w jumpPillLogger$delegate;
    public long lastMessageAtInit;
    public long lastReadTimestamp;
    public final C273418w messageClassifier$delegate;
    public final InterfaceC165367nq messageListHelper;
    public boolean messageLoadRequested;
    public final FrameLayout parentView;
    public boolean pillDismissedByUserAction;
    public String pillId;
    public final C4KZ schemeUpdateObserver;
    public ThreadSummary threadSummaryLocal;
    public final C136076Zn unopenedContentGatingUtil;
    public int unreadCount;
    public ImmutableList unreadMessagesCollection;

    public UnopenedContentPillController(Context context, FbUserSession fbUserSession, FrameLayout frameLayout, InterfaceC165367nq interfaceC165367nq, InterfaceC21983Adg interfaceC21983Adg) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(frameLayout, 3);
        C24750yX.A0G(interfaceC165367nq, 4);
        this.context = context;
        this.fbUserSession = fbUserSession;
        this.parentView = frameLayout;
        this.messageListHelper = interfaceC165367nq;
        this.callback = interfaceC21983Adg;
        this.componentCallback = new C187828se(this, 4);
        this.includeLastMessageInThreadLocal = TriState.UNSET;
        this.compContext = new C41681s6(context);
        this.unopenedContentGatingUtil = new C136076Zn();
        this.messageClassifier$delegate = C273518x.A00(32873);
        this.attachmentDataFactory$delegate = C273518x.A00(32879);
        this.jumpPillLogger$delegate = C273518x.A00(69164);
        this.schemeUpdateObserver = new C187818sd(this, 3);
        this.componentCallback = new C187828se(this, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int computeNumberToLoad() {
        C152537Bm c152537Bm;
        int size = this.unreadCount;
        for (int positionWithMessageId = getPositionWithMessageId(this.lastMessageAtInit); -1 < positionWithMessageId; positionWithMessageId--) {
            InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01((C134476Sv) this.messageListHelper, positionWithMessageId);
            if (interfaceC22329AjqA01 instanceof C181488gO) {
                size--;
            } else if (interfaceC22329AjqA01 instanceof C1927196v) {
                C1927196v c1927196v = (C1927196v) interfaceC22329AjqA01;
                if (!c1927196v.A01) {
                    c152537Bm = c1927196v.A00;
                } else if (interfaceC22329AjqA01 instanceof AEF) {
                    AEF aef = (AEF) interfaceC22329AjqA01;
                    if (!aef.A03) {
                        c152537Bm = aef.A02;
                    }
                }
                size -= c152537Bm.A00.size();
            }
            if (size <= 0) {
                return 0;
            }
        }
        return size;
    }

    private final C83343tv getAttachmentDataFactory() {
        return (C83343tv) C273418w.A0D(this.attachmentDataFactory$delegate);
    }

    private final int getFirstMessageCollectionPositionInternal() {
        int iA00 = C134476Sv.A00((C134476Sv) this.messageListHelper);
        int i = 0;
        boolean z = false;
        while (true) {
            C134476Sv c134476Sv = (C134476Sv) this.messageListHelper;
            if (i >= iA00) {
                return C134476Sv.A00(c134476Sv);
            }
            InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c134476Sv, i);
            if (interfaceC22329AjqA01 instanceof C181488gO) {
                if (((C181488gO) interfaceC22329AjqA01).A03.A05 >= this.lastReadTimestamp) {
                    if (z) {
                        return i + 1;
                    }
                    return -1;
                }
                z = true;
            }
            i++;
        }
    }

    private final int getFirstUnopenedPositionInternal() {
        int iA00 = C134476Sv.A00((C134476Sv) this.messageListHelper);
        int i = 0;
        boolean z = false;
        while (true) {
            C134476Sv c134476Sv = (C134476Sv) this.messageListHelper;
            if (i >= iA00) {
                return C134476Sv.A00(c134476Sv);
            }
            InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c134476Sv, i);
            if (interfaceC22329AjqA01 instanceof C181488gO) {
                Message message = ((C181488gO) interfaceC22329AjqA01).A03;
                if (message.A05 >= this.lastReadTimestamp && messageHasUnopenedContent(message)) {
                    if (z) {
                        return i;
                    }
                    return -1;
                }
                z = true;
            }
            i++;
        }
    }

    @NeverInline
    public final A5z getJumpPillLogger() {
        return (A5z) C273418w.A0D(this.jumpPillLogger$delegate);
    }

    private final long getLastMessageId() {
        InterfaceC22329Ajq interfaceC22329Ajq;
        int size = ((C134476Sv) this.messageListHelper).A0Q.size();
        do {
            size--;
            if (-1 >= size) {
                return 0L;
            }
            interfaceC22329Ajq = (InterfaceC22329Ajq) ((C134476Sv) this.messageListHelper).A0Q.get(size);
        } while (!(interfaceC22329Ajq instanceof C181488gO));
        return ((C181488gO) interfaceC22329Ajq).Auf();
    }

    private final C82883ss getMessageClassifier() {
        return (C82883ss) C273418w.A0D(this.messageClassifier$delegate);
    }

    private final int getPositionWithMessageId(long j) {
        int iA00 = C134476Sv.A00((C134476Sv) this.messageListHelper);
        while (true) {
            iA00--;
            C134476Sv c134476Sv = (C134476Sv) this.messageListHelper;
            if (-1 >= iA00) {
                return C134476Sv.A00(c134476Sv) - 1;
            }
            InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c134476Sv, iA00);
            if ((interfaceC22329AjqA01 instanceof C181488gO) && ((C181488gO) interfaceC22329AjqA01).Auf() == j) {
                return iA00;
            }
        }
    }

    @NeverInline
    public final void hide() {
        InterfaceC21983Adg interfaceC21983Adg;
        C154917Le c154917Le = this.containerView;
        if (c154917Le != null && this.isVisible) {
            AbstractC41102JcB.A01(c154917Le);
        }
        if (this.isVisible && (interfaceC21983Adg = this.callback) != null) {
            C6TQ.A00(((C135986Zd) interfaceC21983Adg).A00, false);
        }
        this.isVisible = false;
        this.messageLoadRequested = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean messageHasUnopenedContent(Message message) {
        C118265hN c118265hNBG0;
        C2A9 c2a9A04 = message.A04();
        AbstractC156167Uc abstractC156167Uc = AbstractC156167Uc.$redex_init_class;
        if (c2a9A04.ordinal() == 1) {
            String strA13 = AbstractC93734aB.A13(message);
            if (strA13 == null || strA13.length() == 0) {
                int iOrdinal = C82883ss.A00(getMessageClassifier(), message).ordinal();
                if (iOrdinal == 8 || iOrdinal == 7) {
                    return true;
                }
            } else {
                getAttachmentDataFactory();
                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || c118265hNBG0.A0o() == null) {
                }
            }
        }
        return false;
    }

    private final boolean shouldShowPill() {
        ThreadSummary threadSummary = this.threadSummaryLocal;
        if (threadSummary != null && threadSummary.A0i.A1L()) {
            int iA1t = (((C134476Sv) this.messageListHelper).A07.A1t() - ((C134476Sv) this.messageListHelper).A07.A1r()) + 1;
            if (((C134476Sv) this.messageListHelper).A07.A1t() < 0 || ((C134476Sv) this.messageListHelper).A07.A1r() < 0) {
                iA1t = 5;
            }
            if (C2P5.A0H(threadSummary)) {
                int i = iA1t + 1;
                int i2 = this.unreadCount;
                if (i <= i2 && i2 < 200 && this.includeLastMessageInThreadLocal.asBoolean(true) && !this.pillDismissedByUserAction && C18N.A1X(AbstractC93734aB.A0o(this.fbUserSession, 0), 72339764799343425L) && !C18N.A1X(AbstractC93734aB.A0o(this.fbUserSession, 0), 72339764799605570L)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x0177, code lost:
    
        if (r11 > 0) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x01b8, code lost:
    
        if (r5.A04 != p000X.C0RG.A0C) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x01ba, code lost:
    
        r6 = r9.getQuantityString(com.facebook.orca.R.plurals._name_removed__res_0x7f12013c, r11, p000X.AnonymousClass001.A1Z(r11));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void show(ImmutableList immutableList) throws Resources.NotFoundException {
        UserKey userKey;
        String strA02;
        LithoView lithoView;
        int i;
        int i2;
        int i3;
        UserKey userKey2;
        int i4;
        String quantityString;
        if (this.containerView == null) {
            C154917Le c154917Le = new C154917Le(C41681s6.A00(this.compContext));
            this.containerView = c154917Le;
            this.parentView.addView(c154917Le, A4Y.A09.A00(C41681s6.A00(this.compContext)));
        }
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(this.compContext.A0C, 66203);
        A4Y a4y = (A4Y) AbstractC29061Hl.A04(C41681s6.A00(this.compContext), this.fbUserSession, 69165);
        C41681s6 c41681s6 = this.compContext;
        ThreadSummary threadSummary = this.threadSummaryLocal;
        boolean z = this.messageLoadRequested;
        E8H e8h = this.componentCallback;
        C18O.A1L(c41681s6, 0, migColorSchemeA0Z);
        C24750yX.A0G(e8h, 5);
        Resources resourcesA0F = C18N.A0F(c41681s6.A0C);
        C9OR c9or = null;
        if (immutableList != null && !immutableList.isEmpty()) {
            C273418w c273418wA00 = C273518x.A00(32879);
            C273418w c273418wA002 = C273518x.A00(32873);
            Integer num = C0RG.A0N;
            int iA05 = AnonymousClass001.A05(immutableList);
            int i5 = 0;
            if (iA05 >= 0) {
                i3 = 0;
                i = 0;
                i2 = 0;
                while (true) {
                    int i6 = iA05 - 1;
                    Message messageA0i = AbstractC93734aB.A0i(immutableList, iA05);
                    if (messageA0i.A04() == C2A9.A0N) {
                        String strA13 = AbstractC93734aB.A13(messageA0i);
                        if (strA13 == null || strA13.length() == 0) {
                            int iOrdinal = C82883ss.A00((C82883ss) C273418w.A0D(c273418wA002), messageA0i).ordinal();
                            if (iOrdinal == 8) {
                                if (num == num && i5 == 0) {
                                    num = C0RG.A00;
                                }
                                if (i == 0) {
                                    i5++;
                                }
                                i++;
                            } else if (iOrdinal == 7) {
                                if (num == num && i5 == 0) {
                                    num = C0RG.A01;
                                }
                                if (i2 == 0) {
                                    i5++;
                                }
                                i2++;
                            }
                        } else if (((C83343tv) C273418w.A0D(c273418wA00)).A0H(messageA0i)) {
                            if (num == num && i5 == 0) {
                                num = C0RG.A0C;
                            }
                            if (i3 == 0) {
                                i5++;
                            }
                            i3++;
                        }
                    }
                    if (i6 < 0) {
                        break;
                    } else {
                        iA05 = i6;
                    }
                }
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            BSP bsp = new BSP(num, i, i2, i3, i5);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int i7 = bsp.A00;
            if (i7 != 0) {
                if (i7 == 1) {
                    int i8 = bsp.A03;
                    if (i8 > 0) {
                        quantityString = resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f12013d, i8, AnonymousClass001.A1Z(i8));
                    } else {
                        int i9 = bsp.A01;
                        if (i9 > 0) {
                            quantityString = resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f12013e, i9, AnonymousClass001.A1Z(i9));
                        } else {
                            i4 = bsp.A02;
                        }
                    }
                    sbA0k.append(quantityString);
                } else if (i7 != 2) {
                    int iA00 = AbstractC156177Ud.A00(resourcesA0F, bsp, sbA0k);
                    sbA0k.append(" ");
                    quantityString = resourcesA0F.getString(2132034894, AnonymousClass001.A1Z(iA00));
                    sbA0k.append(quantityString);
                } else {
                    AbstractC156177Ud.A00(resourcesA0F, bsp, sbA0k);
                    AnonymousClass001.A1G(sbA0k);
                    int i10 = bsp.A03;
                    if (i10 > 0 && bsp.A04 != C0RG.A00) {
                        sbA0k.append(resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f12013d, i10, AnonymousClass001.A1Z(i10)));
                    }
                    int i11 = bsp.A01;
                    if (i11 > 0 && bsp.A04 != C0RG.A01) {
                        sbA0k.append(resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f12013e, i11, AnonymousClass001.A1Z(i11)));
                    }
                    i4 = bsp.A02;
                    if (i4 > 0) {
                    }
                }
            }
            String strA03 = C24750yX.A03(sbA0k);
            int iB7S = migColorSchemeA0Z.B7S();
            int i12 = bsp.A03 + bsp.A01 + bsp.A02;
            String quantityString2 = resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f12013b, i12, AnonymousClass001.A1Z(i12));
            C24750yX.A0G(quantityString2, 0);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                ParticipantInfo participantInfo = AbstractC93734aB.A0h(c4ggA0e).A0L;
                if (participantInfo != null && (userKey2 = participantInfo.A0G) != null) {
                    hashSetA0x.add(userKey2);
                }
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(hashSetA0x);
            if (strA03.length() != 0) {
                FbUserSession fbUserSession = a4y.A01;
                int iA002 = A4Y.A00(threadSummary, a4y, migColorSchemeA0Z);
                C29Y c29y = C29X.A02;
                c9or = new C9OR(fbUserSession, C61692qy.A01(null, C0RG.A01, "android.widget.Button", 0), e8h, migColorSchemeA0Z, null, null, quantityString2, strA03, arrayListA0v, iA002, iB7S, z, false);
            }
        }
        C154917Le c154917Le2 = this.containerView;
        if (c154917Le2 != null && c9or != null && (lithoView = c154917Le2.A00) != null) {
            lithoView.A10(c9or);
        }
        C154917Le c154917Le3 = this.containerView;
        if (c154917Le3 != null) {
            c154917Le3.setVisibility(0);
        }
        if (!this.isVisible) {
            Context contextA00 = C41681s6.A00(this.compContext);
            C154917Le c154917Le4 = this.containerView;
            if (c154917Le4 == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC41102JcB.A00(contextA00, c154917Le4, 50);
        }
        ThreadSummary threadSummary2 = this.threadSummaryLocal;
        if (threadSummary2 != null) {
            A5z jumpPillLogger = getJumpPillLogger();
            FbUserSession fbUserSession2 = this.fbUserSession;
            ThreadKey threadKey = threadSummary2.A0i;
            String str = this.pillId;
            if (str == null) {
                C24750yX.A0O("pillId");
                throw C0RU.createAndThrow();
            }
            C24750yX.A0G(fbUserSession2, 0);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_unopened_content_pill_impression");
            if (c62112rgA0A.isSampled() && immutableList != null) {
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = immutableList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Message messageA0i2 = AbstractC93734aB.A0i(immutableList, size);
                    if (messageA0i2.A04() == C2A9.A0N && (strA02 = A5z.A02(messageA0i2, jumpPillLogger)) != null) {
                        A5z.A03(messageA0i2, jumpPillLogger, strA02, arrayListA0t, linkedHashMapA10);
                    }
                    ParticipantInfo participantInfo2 = messageA0i2.A0L;
                    if (participantInfo2 != null && (userKey = participantInfo2.A0G) != null) {
                        linkedHashSet.add(userKey);
                    }
                }
                if (threadKey != null && !linkedHashMapA10.isEmpty()) {
                    c62112rgA0A.A7f("thread_id", C18O.A0g(threadKey));
                    AbstractC93734aB.A1K(A5z.A00(threadKey), c62112rgA0A);
                    c62112rgA0A.A7f("pill_id", str);
                    c62112rgA0A.A5q(A5z.A01(linkedHashMapA10), "pill_content_type");
                    c62112rgA0A.A6Z(AbstractC165597oP.A00(177), linkedHashMapA10);
                    c62112rgA0A.A6X("profile_pic_count", C18N.A0l(linkedHashSet.size()));
                    c62112rgA0A.A7u(AbstractC165597oP.A00(23), arrayListA0t);
                    c62112rgA0A.Beo();
                }
                arrayListA0t.clear();
                linkedHashSet.clear();
            }
        }
        this.isVisible = true;
        InterfaceC21983Adg interfaceC21983Adg = this.callback;
        if (interfaceC21983Adg != null) {
            C6TQ.A00(((C135986Zd) interfaceC21983Adg).A00, true);
        }
    }

    public final E8H getComponentCallback() {
        return this.componentCallback;
    }

    public final int getFirstMessageCollectionPosition() {
        int i = this.firstUnreadPosition;
        if (i >= 0) {
            return i;
        }
        int firstMessageCollectionPositionInternal = getFirstMessageCollectionPositionInternal();
        this.firstUnreadPosition = firstMessageCollectionPositionInternal;
        if (firstMessageCollectionPositionInternal >= 0) {
            return firstMessageCollectionPositionInternal;
        }
        int iComputeNumberToLoad = computeNumberToLoad();
        if (iComputeNumberToLoad > 0) {
            return -iComputeNumberToLoad;
        }
        return 0;
    }

    public final int getFirstUnopenedPosition() {
        int firstUnopenedPositionInternal = getFirstUnopenedPositionInternal();
        this.firstUnreadPosition = firstUnopenedPositionInternal;
        if (firstUnopenedPositionInternal >= 0) {
            return firstUnopenedPositionInternal;
        }
        int iComputeNumberToLoad = computeNumberToLoad();
        if (iComputeNumberToLoad > 0) {
            return -iComputeNumberToLoad;
        }
        return 0;
    }

    public final ThreadSummary getThreadSummary() {
        return this.threadSummaryLocal;
    }

    public final boolean isUnopenedMessageLoadRequested() {
        return this.messageLoadRequested;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public void onEnterSearchInChat() {
        this.isInSearchInChat = true;
        hide();
    }

    public void onLeaveSearchInChat() throws Resources.NotFoundException {
        this.isInSearchInChat = false;
        if (shouldShowPill()) {
            show(this.unreadMessagesCollection);
        }
    }

    public void onMessageReceived(MessagesCollection messagesCollection, boolean z, boolean z2) throws Resources.NotFoundException {
        if (messagesCollection != null) {
            long j = this.lastReadTimestamp;
            if (((int) j) != 0) {
                ImmutableList immutableList = messagesCollection.A01;
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    if (messageA0h.A05 <= j) {
                        break;
                    } else {
                        builder.add((Object) messageA0h);
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                boolean z3 = immutableList.size() < this.unreadCount;
                InterfaceC21983Adg interfaceC21983Adg = this.callback;
                if (interfaceC21983Adg != null) {
                    C135986Zd c135986Zd = (C135986Zd) interfaceC21983Adg;
                    if (z3) {
                        C6SR c6sr = c135986Zd.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        c6sr.A2d.get();
                        C158017b4.A00(c6sr.A0t, c6sr.A0u);
                    }
                }
                this.unreadMessagesCollection = immutableListA01;
                if (shouldShowPill()) {
                    show(immutableListA01);
                }
            }
        }
        if (z || z2 || !shouldShowPill()) {
            return;
        }
        this.firstUnreadPosition = getFirstMessageCollectionPositionInternal();
    }

    public void onScroll(int i) {
        if (this.isVisible) {
            boolean z = ((C134476Sv) this.messageListHelper).A07.A1r() < getFirstMessageCollectionPositionInternal();
            if (this.unreadMessagesCollection == null || !z) {
                return;
            }
            A5z jumpPillLogger = getJumpPillLogger();
            FbUserSession fbUserSession = this.fbUserSession;
            ThreadSummary threadSummary = this.threadSummaryLocal;
            ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
            ImmutableList immutableList = this.unreadMessagesCollection;
            String str = this.pillId;
            if (str == null) {
                C24750yX.A0O("pillId");
                throw C0RU.createAndThrow();
            }
            jumpPillLogger.A04(fbUserSession, threadKey, immutableList, str);
            this.pillDismissedByUserAction = true;
            hide();
        }
    }

    public void onThreadClosed() {
        this.pillId = C18O.A0e();
        hide();
        this.threadSummaryLocal = null;
        this.unreadMessagesCollection = null;
        this.messageLoadRequested = false;
        this.unreadCount = 0;
        this.pillDismissedByUserAction = false;
        ((C35301fk) AbstractC29061Hl.A04(C41681s6.A00(this.compContext), this.fbUserSession, 68397)).A01(this.schemeUpdateObserver);
    }

    public void onThreadOpened(ThreadSummary threadSummary, TriState triState, TriState triState2, long j) throws Resources.NotFoundException {
        C24750yX.A0G(threadSummary, 0);
        C24750yX.A0G(triState2, 2);
        this.threadSummaryLocal = threadSummary;
        this.lastReadTimestamp = threadSummary.A0C;
        this.includeLastMessageInThreadLocal = triState2;
        this.unreadCount = (int) j;
        this.pillId = AbstractC066106z.A00().toString();
        this.lastMessageAtInit = getLastMessageId();
        this.firstUnreadPosition = Integer.MIN_VALUE;
        if (shouldShowPill()) {
            show(this.unreadMessagesCollection);
        }
        FbUserSession fbUserSession = this.fbUserSession;
        Context context = this.compContext.A0C;
        C24750yX.A0C(context);
        ((C35301fk) AbstractC29061Hl.A04(context, fbUserSession, 68397)).A00(this.schemeUpdateObserver);
    }

    @NeverInline
    public void onThreadSummaryUpdated(ThreadSummary threadSummary, TriState triState, TriState triState2) {
        C24750yX.A0G(threadSummary, 0);
        C24750yX.A0G(triState2, 2);
        if (this.threadSummaryLocal != null) {
            this.threadSummaryLocal = threadSummary;
        }
        this.includeLastMessageInThreadLocal = triState2;
    }

    public void onThreadUnreadMessageCountUpdated(long j) {
    }

    public final void setComponentCallback(E8H e8h) {
        C24750yX.A0G(e8h, 0);
        this.componentCallback = e8h;
    }

    public final void unopenedMessageLoadCompleted() {
        this.messageLoadRequested = false;
        if (shouldShowPill()) {
            show(this.unreadMessagesCollection);
        }
    }

    public final void unopenedMessageLoadRequested() {
        this.messageLoadRequested = true;
        if (shouldShowPill()) {
            show(this.unreadMessagesCollection);
        }
    }
}
