package p000X;

import android.content.Context;
import androidx.work.impl.WorkerWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.avatar.stickerguide.lib.impl.StickerTypeaheadImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.avatar.stickersuggestions.repository.StickerSuggestionsRepository;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.quickpromotion.bottomsheet.QPBottomSheet;
import com.facebook.quickpromotion.filterextensions.impl.PostLoadInitializer;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.8q8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186498q8 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f432$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186498q8(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f432$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        int i2;
        C186498q8 c186498q8;
        Object obj6;
        Object obj7;
        Object obj8;
        int i3;
        switch (this.f432$t) {
            case 0:
                obj2 = this.A02;
                obj3 = this.A03;
                i = 0;
                C186498q8 c186498q82 = new C186498q8(obj2, obj3, interfaceC09350Kg, i, 42);
                c186498q82.A01 = obj;
                return c186498q82;
            case 1:
                obj6 = this.A02;
                obj7 = this.A01;
                obj8 = this.A03;
                i3 = 1;
                return new C186498q8(obj6, obj7, obj8, interfaceC09350Kg, i3);
            case 2:
                obj6 = this.A02;
                obj7 = this.A01;
                obj8 = this.A03;
                i3 = 2;
                return new C186498q8(obj6, obj7, obj8, interfaceC09350Kg, i3);
            case 3:
                obj3 = this.A03;
                obj2 = this.A02;
                i = 3;
                C186498q8 c186498q822 = new C186498q8(obj2, obj3, interfaceC09350Kg, i, 42);
                c186498q822.A01 = obj;
                return c186498q822;
            case 4:
                obj6 = this.A02;
                obj7 = this.A01;
                obj8 = this.A03;
                i3 = 4;
                return new C186498q8(obj6, obj7, obj8, interfaceC09350Kg, i3);
            case 5:
                obj2 = this.A02;
                obj3 = this.A03;
                i = 5;
                C186498q8 c186498q8222 = new C186498q8(obj2, obj3, interfaceC09350Kg, i, 42);
                c186498q8222.A01 = obj;
                return c186498q8222;
            case 6:
                obj6 = this.A02;
                obj8 = this.A03;
                obj7 = this.A01;
                i3 = 6;
                return new C186498q8(obj6, obj7, obj8, interfaceC09350Kg, i3);
            case 7:
                return new C186498q8(this.A03, this.A01, interfaceC09350Kg, 7);
            case 8:
                obj4 = this.A03;
                obj5 = this.A01;
                i2 = 8;
                c186498q8 = new C186498q8(obj4, obj5, interfaceC09350Kg, i2);
                c186498q8.A02 = obj;
                return c186498q8;
            case 9:
                c186498q8 = new C186498q8(this.A03, this.A01, interfaceC09350Kg, 9);
                c186498q8.A02 = obj;
                return c186498q8;
            case 10:
                obj4 = this.A03;
                obj5 = this.A01;
                i2 = 10;
                c186498q8 = new C186498q8(obj4, obj5, interfaceC09350Kg, i2);
                c186498q8.A02 = obj;
                return c186498q8;
            default:
                obj6 = this.A02;
                obj8 = this.A03;
                obj7 = this.A01;
                i3 = 11;
                return new C186498q8(obj6, obj7, obj8, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C186498q8) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x030b, code lost:
    
        if (r0 == r4) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x034f, code lost:
    
        if (r0 == r3) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x039b  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA00;
        Object objA002;
        StickerSuggestionsController stickerSuggestionsController;
        StickerTypeaheadImpl stickerTypeaheadImpl;
        Object c0ak;
        ThreadParticipant threadParticipantA02;
        ParticipantInfo participantInfo;
        String str;
        C141726k5 c141726k5;
        Iterator it;
        C119245jk c119245jk;
        final C4KY c4ky;
        Function0 c187348rc;
        Object objA003;
        InterfaceC17470kT interfaceC17470kT;
        InterfaceC17500kW interfaceC17500kWB3X;
        switch (this.f432$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C4KY c4ky2 = (C4KY) this.A01;
                ELS els = new ELS(c4ky2, 1);
                ((C175788Ij) this.A02).A00.CmN((Context) this.A03, els, new LBA(0));
                L73 l73 = new L73(10, this.A02, els);
                this.A00 = 1;
                objA00 = AbstractC85313yE.A00(this, l73, c4ky2);
                break;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    WorkerWrapper workerWrapper = (WorkerWrapper) this.A02;
                    Context context = workerWrapper.A00;
                    C101824pG c101824pG = workerWrapper.A04;
                    AbstractC44838L7w abstractC44838L7w = (AbstractC44838L7w) this.A01;
                    InterfaceC50426OSe interfaceC50426OSe = (InterfaceC50426OSe) this.A03;
                    InterfaceC161337gx interfaceC161337gx = workerWrapper.A06;
                    this.A00 = 1;
                    if (C4AU.A00(context, interfaceC50426OSe, abstractC44838L7w, c101824pG, interfaceC161337gx, this) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        C0AX.A01(obj);
                        return obj;
                    }
                    C0AX.A01(obj);
                }
                C101804pE.A01();
                ListenableFuture listenableFutureStartWork = ((AbstractC44838L7w) this.A01).startWork();
                C24750yX.A0C(listenableFutureStartWork);
                AbstractC44838L7w abstractC44838L7w2 = (AbstractC44838L7w) this.A01;
                this.A00 = 2;
                objA002 = AbstractC88744Br.A00(abstractC44838L7w2, listenableFutureStartWork, this);
                return objA002 == c0ay2 ? c0ay2 : objA002;
            case 2:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C102814r1 c102814r1 = (C102814r1) this.A02;
                C101824pG c101824pG2 = (C101824pG) this.A01;
                C24750yX.A0G(c101824pG2, 0);
                List list = c102814r1.A00;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((OXT) obj2).BRG(c101824pG2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((OXT) it2.next()).DFR(c101824pG2.A0B));
                }
                InterfaceC17500kW interfaceC17500kWA01 = AbstractC07440Ax.A01(new C36447HTf(AbstractC12100Xa.A0m(arrayList2).toArray(new InterfaceC17500kW[0]), 0));
                C187218rP c187218rP = new C187218rP(this.A03, this.A01, 0);
                this.A00 = 1;
                objA00 = interfaceC17500kWA01.collect(c187218rP, this);
                break;
            case 3:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                String str2 = (String) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A03;
                if (threadKey != null && (stickerTypeaheadImpl = (stickerSuggestionsController = (StickerSuggestionsController) this.A02).A00) != null) {
                    String str3 = stickerSuggestionsController.A06;
                    this.A00 = 1;
                    objA00 = stickerSuggestionsController.A02(stickerTypeaheadImpl, threadKey, str2, str3, this);
                    break;
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                StickerSuggestionsRepository stickerSuggestionsRepository = (StickerSuggestionsRepository) ((StickerSuggestionsController) this.A02).A0H.A00.get();
                this.A00 = 1;
                ((InterfaceC164777mk) stickerSuggestionsRepository.A02.getValue()).DCU();
                objA00 = C0Es.A00;
                break;
            case 5:
                C0AY c0ay3 = C0AY.A02;
                int i6 = this.A00;
                try {
                    if (i6 == 0) {
                        C0AX.A01(obj);
                        c141726k5 = (C141726k5) this.A02;
                        ThreadKey threadKey2 = (ThreadKey) this.A03;
                        Capabilities capabilities = C141726k5.A0C;
                        C113085Ry c113085RyA01 = C5Rw.A01(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) c141726k5.A07.A00.get(), threadKey2, false, false);
                        this.A01 = c141726k5;
                        this.A00 = 1;
                        obj = C5L7.A00(c113085RyA01.A00(), this);
                        if (obj == c0ay3) {
                            return c0ay3;
                        }
                    } else {
                        if (i6 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        c141726k5 = (C141726k5) this.A01;
                        C0AX.A01(obj);
                    }
                    c0ak = (ThreadSummary) obj;
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 == null) {
                    c141726k5.A01 = (ThreadSummary) c0ak;
                    C141726k5 c141726k52 = (C141726k5) this.A02;
                    boolean zA1P = ((ThreadKey) this.A03).A1P();
                    ThreadSummary threadSummary = c141726k52.A01;
                    if (!zA1P) {
                        if (threadSummary != null) {
                            threadParticipantA02 = C2P5.A02(threadSummary);
                            if (threadParticipantA02 != null) {
                                C141726k5 c141726k53 = (C141726k5) this.A02;
                                str = participantInfo.A0G.f3830id;
                                if (str != null) {
                                }
                            }
                        }
                        C24750yX.A0O("threadSummary");
                        throw C0RU.createAndThrow();
                    }
                    if (threadSummary != null) {
                        threadParticipantA02 = (ThreadKey.A0o(threadSummary.A0i) && threadSummary.A1B.size() == 2) ? C2P5.A01(threadSummary) : null;
                        if (threadParticipantA02 != null && (participantInfo = threadParticipantA02.A05) != null) {
                            C141726k5 c141726k532 = (C141726k5) this.A02;
                            str = participantInfo.A0G.f3830id;
                            if (str != null) {
                                Long l = new Long(Long.parseLong(str));
                                if (l.longValue() == -1) {
                                    l = null;
                                }
                                if (l != null) {
                                    c141726k532.A00 = l.longValue();
                                    Capabilities capabilities2 = participantInfo.A0I;
                                    C24750yX.A0C(capabilities2);
                                    boolean zEquals = capabilities2.equals(C141726k5.A0C);
                                    C141726k5 c141726k54 = (C141726k5) this.A02;
                                    if (zEquals) {
                                        ((C23K) C273418w.A0D(c141726k54.A06)).A00(c141726k54.A08);
                                    } else {
                                        C141726k5.A00(c141726k54, capabilities2);
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O("threadSummary");
                    throw C0RU.createAndThrow();
                }
                C18960nH.A0I("SafetyInterventionsLauncher", "Failed to fetch thread summary", thA00);
                return C0Es.A00;
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                String string = AbstractC066106z.A00().toString();
                C24750yX.A0C(string);
                QPBottomSheet qPBottomSheet = (QPBottomSheet) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                AbstractC120575mF abstractC120575mFA00 = QPBottomSheet.A00(fbUserSession, (InterstitialTrigger) this.A01, qPBottomSheet, string);
                c0ay = null;
                if (abstractC120575mFA00 == null) {
                    C18960nH.A0E(AbstractC93724aA.A00(827), "QP bottom sheet controller was not returned");
                    return null;
                }
                InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A01;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(interstitialTrigger, 1);
                C119195jf c119195jfA05 = abstractC120575mFA00.A00.A05(fbUserSession, interstitialTrigger, string);
                C03R c03rA17 = c119195jfA05 == null ? null : C18N.A17(abstractC120575mFA00.AuD(), c119195jfA05);
                if (c03rA17 != null) {
                    return C18N.A17(abstractC120575mFA00, c03rA17);
                }
                return c0ay;
            case 7:
                C0AY c0ay4 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C0AX.A01(obj);
                    it = ((List) this.A03).iterator();
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    it = (Iterator) this.A02;
                    C0AX.A01(obj);
                }
                while (it.hasNext()) {
                    C119235jj c119235jj = (C119235jj) ((C119195jf) it.next()).A02.getValue();
                    if (c119235jj != null && (c119245jk = (C119245jk) c119235jj.A01.getValue()) != null) {
                        PostLoadInitializer postLoadInitializer = (PostLoadInitializer) this.A01;
                        this.A02 = it;
                        this.A00 = 1;
                        if (PostLoadInitializer.A01(postLoadInitializer, c119245jk, this) == c0ay4) {
                            return c0ay4;
                        }
                    }
                }
                return C0Es.A00;
            case 8:
                objA002 = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                c4ky = (C4KY) this.A02;
                final Collection collection = (Collection) this.A01;
                AbstractC63362tn abstractC63362tn = new AbstractC63362tn(collection) { // from class: X.5UC
                    @Override // p000X.AbstractC63362tn
                    public void A01(Set set) {
                        C24750yX.A0G(set, 0);
                        C4KY c4ky3 = c4ky;
                        C26208CYp c26208CYp = new C26208CYp();
                        c26208CYp.A00 = set;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C5UA.A00(c26208CYp, c4ky3);
                    }
                };
                Mailbox mailbox = (Mailbox) this.A03;
                mailbox.addStoredProcedureChangedListener(abstractC63362tn);
                c187348rc = new C187348rc(32, abstractC63362tn, mailbox, this.A01);
                this.A00 = 1;
                objA003 = AbstractC85313yE.A00(this, c187348rc, c4ky);
                break;
            case 9:
                objA002 = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                c4ky = (C4KY) this.A02;
                if (!((C4GJ) this.A01).A09(new C187208rO(c4ky, 39))) {
                    c4ky.AGG(null);
                }
                this.A00 = 1;
                c187348rc = new C5U9();
                objA003 = AbstractC85313yE.A00(this, c187348rc, c4ky);
                break;
            case 10:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 == 1) {
                        interfaceC17470kT = (InterfaceC17470kT) this.A02;
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                interfaceC17470kT = (InterfaceC17470kT) this.A02;
                C5UB c5ub = C5UB.A00;
                this.A02 = interfaceC17470kT;
                this.A00 = 1;
                if (interfaceC17470kT.emit(c5ub, this) == c0ay) {
                    return c0ay;
                }
                Object obj3 = this.A03;
                C24750yX.A0F(obj3);
                C0G7 c0g7A00 = C0G6.A00(new C186498q8(obj3, this.A01, null, 8));
                this.A02 = null;
                this.A00 = 2;
                objA00 = C0B1.A02(this, c0g7A00, interfaceC17470kT);
                break;
            default:
                objA002 = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC22180Ah9 interfaceC22180Ah9 = (InterfaceC22180Ah9) this.A02;
                if (interfaceC22180Ah9 != null && (interfaceC17500kWB3X = interfaceC22180Ah9.B3X(((Number) this.A03).longValue())) != null) {
                    C187378rg c187378rg = new C187378rg(this.A01, 9);
                    this.A00 = 1;
                    objA003 = interfaceC17500kWB3X.collect(c187378rg, this);
                    break;
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186498q8(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f432$t = i;
        this.A03 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186498q8(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f432$t = i;
        this.A02 = obj;
        this.A03 = obj2;
    }
}
