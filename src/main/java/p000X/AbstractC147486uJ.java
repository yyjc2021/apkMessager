package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickersByPackIdsParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.sticker.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.sticker.event.FetchSelectedPackEvent;
import com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerTagClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.UpdateSelectedTab;
import com.facebook.xapp.messaging.composer.sticker.event.UpdateStickerTabData;
import com.facebook.xapp.messaging.composer.stickersearch.event.ActivateStickerSearch;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC147486uJ {
    public static final InterfaceC163957lL A01 = new C147496uK();
    public static final InterfaceC163137jx A03 = new C147506uL();
    public static final InterfaceC146526si A02 = InterfaceC146526si.A01;
    public static final InterfaceC163037jn A00 = new C147516uM();

    public static final C25840CGi A00(C25844CGm c25844CGm) {
        C24750yX.A0G(c25844CGm, 0);
        C25840CGi c25840CGi = new C25840CGi(c25844CGm);
        AbstractC93744aC.A12(18, c25840CGi, c25844CGm.A02);
        A0F(c25844CGm.A01, 26, c25840CGi);
        A0F(c25844CGm.A00, 27, c25840CGi);
        return c25840CGi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.AlQ] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.CGm] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.AlQ, X.CGl] */
    public static final ImmutableList A01(C70H c70h, boolean z) {
        ImmutableList immutableList = c70h.A02;
        C24750yX.A0C(immutableList);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator it = immutableList.iterator();
        while (it.hasNext()) {
            ?? c25844CGm = (AbstractC22426AlQ) it.next();
            if (c25844CGm instanceof C25843CGl) {
                C25843CGl c25843CGl = (C25843CGl) c25844CGm;
                C24750yX.A0G(c25843CGl, 0);
                C25838CGg c25838CGg = new C25838CGg(c25843CGl);
                AbstractC93744aC.A12(16, c25838CGg, c25843CGl.A00);
                AbstractC93744aC.A12(16, c25838CGg, z);
                c25844CGm = new C25843CGl((AbstractC22425AlP) c25838CGg);
                c25844CGm.A00 = c25838CGg.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else if (c25844CGm instanceof C25844CGm) {
                C25840CGi c25840CGiA00 = A00((C25844CGm) c25844CGm);
                AbstractC93744aC.A12(18, c25840CGiA00, z);
                c25844CGm = new C25844CGm(c25840CGiA00);
            }
            arrayListA1R.add(c25844CGm);
        }
        return C18N.A0d(arrayListA1R);
    }

    public static final List A02(ThreadKey threadKey, C146646su c146646su, Capabilities capabilities, List list) {
        ArrayList arrayListA0t;
        if (threadKey == null || c146646su == null || !c146646su.A01(threadKey)) {
            arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                Sticker sticker = (Sticker) obj;
                if (C5x9.A02(sticker, capabilities) && !AbstractC184588mE.A00(sticker)) {
                    arrayListA0t.add(obj);
                }
            }
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : list) {
                if (C5x9.A02((Sticker) obj2, capabilities)) {
                    arrayListA0t.add(obj2);
                }
            }
        }
        return arrayListA0t;
    }

    public static void A03(int i, int i2, Object obj) {
        new C22397Akx(i, i2).invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(FbUserSession fbUserSession, ThreadKey threadKey, C146646su c146646su, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, UpdateStickerTabData updateStickerTabData, C146616sr c146616sr, C70H c70h, InterfaceC22131AgH interfaceC22131AgH, C167977tT c167977tT, AbstractC22426AlQ abstractC22426AlQ, AbstractC22426AlQ abstractC22426AlQ2, C167927tO c167927tO, C167927tO c167927tO2, InterfaceC146526si interfaceC146526si, InterfaceC146526si interfaceC146526si2, InterfaceC146526si interfaceC146526si3, String str, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        Object obj;
        C70G c70g;
        Object obj2;
        String str2;
        Object obj3;
        Object obj4;
        C1517073x c1517073x;
        Object obj5;
        String str3;
        Object obj6;
        Object obj7;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0J(updateStickerTabData, fbUserSession);
        C24750yX.A0G(interfaceC146526si, 7);
        C18O.A1Q(interfaceC146526si2, 8, interfaceC146526si3);
        AbstractC93764aE.A0l(15, capabilities, c70h, interfaceC22131AgH);
        C24750yX.A0G(c167977tT, 18);
        C24750yX.A0G(c167927tO, 19);
        C24750yX.A0G(c167927tO2, 20);
        boolean zA1Y = threadKey != null ? C18O.A1Y(c146646su != null ? Boolean.valueOf(c146646su.A02(threadKey, capabilities)) : null, true) : false;
        if (c146616sr != null) {
            z3 = C18N.A1X(C1CO.A03(), 72340486353851661L);
        }
        C155017Lw c155017Lw = new C155017Lw();
        c155017Lw.A00();
        c155017Lw.A01(C18P.A06(str));
        c155017Lw.A00 = "expression_tray_fetch_type";
        Integer num = updateStickerTabData.A00;
        String strA00 = C7VR.A00(num);
        c155017Lw.A01 = strA00;
        C1516873v c1516873v = new C1516873v(c155017Lw);
        c1516873v.A00 = c155017Lw.A00;
        c1516873v.A01 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, c1516873v);
        if (z2 && num == C0RG.A1G && (obj7 = updateStickerTabData.A01) != null) {
            List list = (List) obj7;
            if (!list.isEmpty()) {
                A0C(interfaceC1518978u, c70h, list, zA1Y);
                return;
            }
        }
        if (num != C0RG.A01 || (obj6 = updateStickerTabData.A01) == null) {
            if (num == C0RG.A0N && (obj5 = updateStickerTabData.A01) != null && ((List) obj5).isEmpty() && c167977tT.A00.get() == 0 && (z || z3)) {
                C155047Lz c155047Lz = new C155047Lz();
                c155047Lz.A00 = 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1517073x = c155047Lz;
            } else {
                if (num == C0RG.A0C && (obj4 = updateStickerTabData.A01) != null) {
                    A0B(interfaceC1518978u, c70h, A02(threadKey, c146646su, capabilities, (List) obj4), zA1Y);
                    return;
                }
                if (num == C0RG.A0Y && (obj3 = updateStickerTabData.A01) != null) {
                    A0A(interfaceC1518978u, c70h, A02(threadKey, c146646su, capabilities, (List) obj3));
                    return;
                }
                if (num == C0RG.A0j && (obj2 = updateStickerTabData.A01) != null) {
                    FWA fwa = (FWA) obj2;
                    ImmutableList immutableListA0d = C18N.A0d(fwa.A01);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C4GG c4ggA0e = C18N.A0e(c70h.A02);
                    while (c4ggA0e.hasNext()) {
                        Object c25844CGm = (AbstractC22426AlQ) c4ggA0e.next();
                        if (c25844CGm instanceof C25844CGm) {
                            C25840CGi c25840CGiA00 = A00((C25844CGm) c25844CGm);
                            A0F(immutableListA0d, 29, c25840CGiA00);
                            c25844CGm = new C25844CGm(c25840CGiA00);
                        }
                        builderA0x.add(c25844CGm);
                    }
                    c70g = new C70G(c70h);
                    ImmutableList immutableListBuild = builderA0x.build();
                    c70g.A02 = immutableListBuild;
                    C2N6.A07(immutableListBuild, "stickerTabs");
                    String str4 = fwa.A00;
                    c70g.A04 = str4;
                    str2 = "stickerRankingId";
                    str3 = str4;
                } else {
                    if (num == C0RG.A15 && (obj = updateStickerTabData.A01) != null) {
                        int size = ((List) obj).size();
                        c70g = new C70G(c70h);
                        c70g.A01 = size;
                        interfaceC1518978u.Cvj(new C70H(c70g));
                    }
                    if (num != C0RG.A00) {
                        return;
                    }
                    WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c137236bs);
                    List list2 = (List) updateStickerTabData.A01;
                    if (!z) {
                        int i = z3 ? 1 : 0;
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        int i2 = i == 0 ? 2 : 1;
                        if (abstractC22426AlQ2 != null) {
                            i2++;
                        }
                        if (abstractC22426AlQ != null) {
                            i2++;
                        }
                        AtomicInteger atomicInteger = c167977tT.A00;
                        int i3 = atomicInteger.get();
                        AtomicInteger atomicInteger2 = c167977tT.A01;
                        int i4 = atomicInteger2.get();
                        if (i4 != -1 && (i3 = (i3 - i4) + i2) < 0) {
                            i3 = 0;
                        }
                        int i5 = i ^ 1;
                        if (i == 0) {
                            C25840CGi c25840CGi = new C25840CGi();
                            new C22373AkZ("sticker_search_id", 35).invoke(c25840CGi);
                            A03(C01892.fb_ic_magnifying_glass_outline_24, 22, c25840CGi);
                            A03(-8091765, 21, c25840CGi);
                            A03(2132033475, 20, c25840CGi);
                            c25840CGi.A00(AnonymousClass001.A1O(i3));
                            if (!z2 && list2 != null && !list2.isEmpty()) {
                                A0F(list2.get(0), 27, c25840CGi);
                            }
                            builderA0x2.add((Object) new C25844CGm(c25840CGi));
                        }
                        C137236bs c137236bs2 = (C137236bs) weakReferenceA1C.get();
                        Context context = c137236bs2 != null ? c137236bs2.A00 : null;
                        C7M0 c7m0 = new C7M0();
                        new C22373AkZ("recent_stickers_id", 35).invoke(c7m0);
                        A03(C01892.fb_ic_recents_filled_20, 22, c7m0);
                        A0F(EnumC78663l7.A0M, 28, c7m0);
                        EnumC41571rt enumC41571rt = EnumC41571rt.A2G;
                        C41611rx c41611rx = C41601rw.A02;
                        A03(c41611rx.A03(context, enumC41571rt), 21, c7m0);
                        A03(c41611rx.A03(context, EnumC41571rt.A1U), 23, c7m0);
                        A03(2132031467, 20, c7m0);
                        c7m0.A00(AnonymousClass001.A1P(i3, i5));
                        builderA0x2.add((Object) new C25841CGj(c7m0));
                        if (abstractC22426AlQ != null) {
                            builderA0x2.add((Object) abstractC22426AlQ);
                        }
                        if (abstractC22426AlQ2 != null) {
                            builderA0x2.add((Object) abstractC22426AlQ2);
                        }
                        int i6 = i3 - i2;
                        if (list2 != null) {
                            int i7 = 0;
                            for (Object obj8 : list2) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    AbstractC16250gj.A1L();
                                    throw C0RU.createAndThrow();
                                }
                                StickerPack stickerPack = (StickerPack) obj8;
                                if (i != 0) {
                                    z4 = true;
                                    if (i7 != i6) {
                                        z4 = false;
                                    }
                                }
                                C25839CGh c25839CGh = new C25839CGh();
                                new C22373AkZ(stickerPack.A0B, 35).invoke(c25839CGh);
                                c25839CGh.A00(z4);
                                A0F(stickerPack, 25, c25839CGh);
                                builderA0x2.add((Object) new C25842CGk(c25839CGh));
                                i7 = i8;
                            }
                        }
                        ImmutableList immutableListBuild2 = builderA0x2.build();
                        int size2 = immutableListBuild2.size() - 1;
                        if (size2 < 0) {
                            size2 = 0;
                        }
                        int iMin = Math.min(i3, size2);
                        atomicInteger2.set(i2);
                        atomicInteger.set(iMin);
                        C70G c70g2 = new C70G(c70h);
                        c70g2.A02 = immutableListBuild2;
                        int i9 = iMin;
                        if (z3) {
                            i9 = 0;
                        }
                        c70g2.A00 = i9;
                        c70g2.A08 = false;
                        interfaceC1518978u.Cvj(new C70H(c70g2));
                        if (immutableListBuild2.size() > 0) {
                            if (z3) {
                                int i10 = 0;
                                int iMin2 = Math.min(i2, immutableListBuild2.size() - 1);
                                if (0 <= iMin2) {
                                    while (true) {
                                        A0E(interfaceC22131AgH, (AbstractC22426AlQ) AbstractC93744aC.A0g(immutableListBuild2, i10), interfaceC146526si, interfaceC146526si2, interfaceC146526si3, c167927tO, c167927tO2, weakReferenceA1C, z2);
                                        if (i10 == iMin2) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                            } else {
                                A0E(interfaceC22131AgH, (AbstractC22426AlQ) AbstractC93744aC.A0g(immutableListBuild2, iMin), interfaceC146526si, interfaceC146526si2, interfaceC146526si3, c167927tO, c167927tO2, weakReferenceA1C, z2);
                            }
                        }
                        C154997Lu c154997Lu = new C154997Lu();
                        c154997Lu.A00();
                        c154997Lu.A01(str != null ? str.hashCode() : 0);
                        c1517073x = new C1517073x(c154997Lu);
                    }
                }
            }
            AbstractC167517se.A02(c137236bs, c1517073x);
            return;
        }
        String str5 = updateStickerTabData.A02;
        ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
        C4GG c4ggA0e2 = C18N.A0e(c70h.A02);
        while (c4ggA0e2.hasNext()) {
            Object c25844CGm2 = (AbstractC22426AlQ) c4ggA0e2.next();
            if (c25844CGm2 instanceof C25842CGk) {
                C25842CGk c25842CGk = (C25842CGk) c25844CGm2;
                if (C24750yX.areEqual(c25842CGk.A05, str5)) {
                    C25839CGh c25839CGh2 = new C25839CGh(c25842CGk);
                    StickerPack stickerPack2 = c25842CGk.A00;
                    C24750yX.A0G(stickerPack2, 0);
                    A0F(stickerPack2, 25, c25839CGh2);
                    A0F(obj6, 29, c25839CGh2);
                    c25844CGm2 = new C25842CGk(c25839CGh2);
                } else if (c25844CGm2 instanceof C25844CGm) {
                    C25844CGm c25844CGm3 = (C25844CGm) c25844CGm2;
                    StickerPack stickerPack3 = c25844CGm3.A00;
                    if (C24750yX.areEqual(stickerPack3 != null ? stickerPack3.A0B : null, str5)) {
                        C25840CGi c25840CGiA002 = A00(c25844CGm3);
                        A0F(obj6, 26, c25840CGiA002);
                        c25844CGm2 = new C25844CGm(c25840CGiA002);
                    }
                }
            }
            builderA0x3.add(c25844CGm2);
        }
        c70g = new C70G(c70h);
        ImmutableList immutableListBuild3 = builderA0x3.build();
        c70g.A02 = immutableListBuild3;
        str2 = "stickerTabs";
        str3 = immutableListBuild3;
        C2N6.A07(str3, str2);
        interfaceC1518978u.Cvj(new C70H(c70g));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.AlQ] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.6ud] */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.AlQ, X.CGl] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.CGm] */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.AlQ] */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.CGk] */
    public static final void A05(FbUserSession fbUserSession, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, UpdateSelectedTab updateSelectedTab, C146616sr c146616sr, C70H c70h, InterfaceC22131AgH interfaceC22131AgH, C167977tT c167977tT, C167927tO c167927tO, C167927tO c167927tO2, InterfaceC146526si interfaceC146526si, InterfaceC146526si interfaceC146526si2, InterfaceC146526si interfaceC146526si3, boolean z) {
        Number numberValueOf;
        int iIntValue;
        Integer numValueOf;
        C24750yX.A0G(c137236bs, 0);
        AbstractC93764aE.A0k(2, updateSelectedTab, interfaceC146526si, interfaceC146526si2);
        AbstractC93754aD.A1M(fbUserSession, interfaceC146526si3);
        C24750yX.A0G(interfaceC22131AgH, 9);
        AbstractC93764aE.A15(c167977tT, c70h, c167927tO);
        C24750yX.A0G(c167927tO2, 13);
        if (updateSelectedTab instanceof C155037Ly) {
            String str = ((C155037Ly) updateSelectedTab).A00;
            ImmutableList immutableList = c70h.A02;
            C24750yX.A0C(immutableList);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                if (C24750yX.areEqual(((AbstractC22426AlQ) next).A05, str) && (numValueOf = Integer.valueOf(i)) != null) {
                    arrayListA0t.add(numValueOf);
                }
                i = i2;
            }
            numberValueOf = (Number) AbstractC12100Xa.A0V(arrayListA0t);
        } else {
            if (!(updateSelectedTab instanceof C155047Lz)) {
                throw C18N.A16();
            }
            numberValueOf = Integer.valueOf(((C155047Lz) updateSelectedTab).A00);
        }
        if (numberValueOf == null || (iIntValue = numberValueOf.intValue()) == c70h.A00 || !c70h.A05) {
            return;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList immutableList2 = c70h.A02;
        int size = immutableList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object c147676ud = (AbstractC22426AlQ) AbstractC93744aC.A0g(immutableList2, i3);
            if (AnonymousClass001.A1P(i3, iIntValue) != c147676ud.A07) {
                if (c147676ud instanceof C25842CGk) {
                    C25842CGk c25842CGk = (C25842CGk) c147676ud;
                    C24750yX.A0G(c25842CGk, 0);
                    C25839CGh c25839CGh = new C25839CGh(c25842CGk);
                    StickerPack stickerPack = c25842CGk.A00;
                    C24750yX.A0G(stickerPack, 0);
                    A0F(stickerPack, 25, c25839CGh);
                    c25839CGh.A00(AnonymousClass001.A1P(i3, iIntValue));
                    c147676ud = new C25842CGk(c25839CGh);
                } else if (c147676ud instanceof C25841CGj) {
                    C7M0 c7m0 = new C7M0(c147676ud);
                    c7m0.A00(AnonymousClass001.A1P(i3, iIntValue));
                    c147676ud = new C25841CGj(c7m0);
                } else if (c147676ud instanceof C25844CGm) {
                    C25840CGi c25840CGiA00 = A00((C25844CGm) c147676ud);
                    c25840CGiA00.A00(AnonymousClass001.A1P(i3, iIntValue));
                    c147676ud = new C25844CGm(c25840CGiA00);
                } else if (c147676ud instanceof C25843CGl) {
                    C25843CGl c25843CGl = (C25843CGl) c147676ud;
                    C24750yX.A0G(c25843CGl, 0);
                    C25838CGg c25838CGg = new C25838CGg(c25843CGl);
                    AbstractC93744aC.A12(16, c25838CGg, c25843CGl.A00);
                    c25838CGg.A00(AnonymousClass001.A1P(i3, iIntValue));
                    c147676ud = new C25843CGl((AbstractC22425AlP) c25838CGg);
                    c147676ud.A00 = c25838CGg.A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else if (c147676ud instanceof C147676ud) {
                    C147676ud c147676ud2 = (C147676ud) c147676ud;
                    C24750yX.A0G(c147676ud2, 0);
                    C147636uZ c147636uZ = new C147636uZ(c147676ud2);
                    AbstractC93744aC.A12(17, c147636uZ, c147676ud2.A00);
                    c147636uZ.A00(AnonymousClass001.A1P(i3, iIntValue));
                    c147676ud = new C147676ud(c147636uZ);
                }
            }
            builderA0x.add(c147676ud);
        }
        C70G c70g = new C70G(c70h);
        c70g.A00 = iIntValue;
        ImmutableList immutableListBuild = builderA0x.build();
        c70g.A02 = immutableListBuild;
        C2N6.A07(immutableListBuild, "stickerTabs");
        C70H c70h2 = new C70H(c70g);
        interfaceC1518978u.Cvj(c70h2);
        ImmutableList immutableList3 = c70h2.A02;
        if (immutableList3.size() > 0) {
            if (c146616sr == null || !C18N.A1X(C1CO.A03(), 72340486353851661L)) {
                A0E(interfaceC22131AgH, (AbstractC22426AlQ) AbstractC93744aC.A0g(immutableList3, iIntValue), interfaceC146526si, interfaceC146526si2, interfaceC146526si3, c167927tO, c167927tO2, AbstractC93734aB.A1C(c137236bs), z);
            } else {
                WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c137236bs);
                int i4 = iIntValue + 1;
                int i5 = iIntValue;
                if (iIntValue < 0) {
                    i5 = 0;
                }
                int iMin = Math.min(i4, immutableList3.size() - 1);
                if (i5 <= iMin) {
                    while (true) {
                        A0E(interfaceC22131AgH, (AbstractC22426AlQ) AbstractC93744aC.A0g(immutableList3, i5), interfaceC146526si, interfaceC146526si2, interfaceC146526si3, c167927tO, c167927tO2, weakReferenceA1C, z);
                        if (i5 == iMin) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
        c167977tT.A00.set(iIntValue);
    }

    public static final void A06(FbUserSession fbUserSession, C137236bs c137236bs, FetchSelectedPackEvent fetchSelectedPackEvent, C70H c70h) {
        C24750yX.A0G(c137236bs, 0);
        AbstractC93764aE.A0j(1, fetchSelectedPackEvent, fbUserSession, c70h);
        if (!(fetchSelectedPackEvent instanceof C155027Lx)) {
            throw C18N.A16();
        }
        int i = ((C155027Lx) fetchSelectedPackEvent).A00;
        if (i >= 0) {
            ImmutableList immutableList = c70h.A02;
            if (i < immutableList.size()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int i2 = i + 1;
                if (i <= i2) {
                    while (true) {
                        AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) AbstractC12100Xa.A0a(immutableList, i);
                        if (abstractC22426AlQ != null && (abstractC22426AlQ instanceof C25842CGk) && abstractC22426AlQ.A06 == null) {
                            arrayListA0t.add(abstractC22426AlQ.A05);
                        }
                        if (i == i2) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    return;
                }
                BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
                Bundle bundleA0G = C18N.A0G();
                ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
                FetchStickersByPackIdsParams fetchStickersByPackIdsParams = new FetchStickersByPackIdsParams();
                fetchStickersByPackIdsParams.A00 = immutableListA0d;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G.putParcelable("fetchStickersByPackIdsParams", fetchStickersByPackIdsParams);
                C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A0B("StickerPluginSpec"), blueServiceOperationFactory, "fetch_stickers_by_pack_ids", 202630504), true);
                C24750yX.A0C(c1ezA00);
                C1E6.A0E(new EG8(c137236bs, 10), c1ezA00, AbstractC93734aB.A1F(16422));
            }
        }
    }

    public static final void A07(ActivityResultEvent activityResultEvent, C137236bs c137236bs, InterfaceC22131AgH interfaceC22131AgH, EC8 ec8) {
        Bundle bundleExtra;
        Sticker sticker;
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0W(ec8, activityResultEvent, interfaceC22131AgH);
        if (activityResultEvent.A01 == -1 && activityResultEvent.A00 == 7378) {
            Intent intent = activityResultEvent.A02;
            if (intent != null && (bundleExtra = intent.getBundleExtra("extra_custom_sticker")) != null && (sticker = (Sticker) bundleExtra.getParcelable("sticker")) != null) {
                COR cor = COR.A05;
                StickerClickEvent stickerClickEvent = new StickerClickEvent();
                stickerClickEvent.A00 = sticker;
                stickerClickEvent.A01 = cor;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, stickerClickEvent);
            }
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c137236bs);
            Integer num = C0RG.A0C;
            Bundle bundle = Bundle.EMPTY;
            C24750yX.A0D(bundle);
            interfaceC22131AgH.ATq(ec8.AWD(bundle), num, "recent_stickers_id", weakReferenceA1C);
            C155037Ly c155037Ly = new C155037Ly();
            c155037Ly.A00 = "recent_stickers_id";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, c155037Ly);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A08(AnonymousClass799 anonymousClass799, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, OpenToStickerPackEvent openToStickerPackEvent, C70H c70h, InterfaceC163957lL interfaceC163957lL) {
        String str;
        C155037Ly c155037Ly;
        C24750yX.A0G(c137236bs, 0);
        AbstractC93764aE.A0k(2, c70h, openToStickerPackEvent, interfaceC163957lL);
        C24750yX.A0G(anonymousClass799, 5);
        Integer num = openToStickerPackEvent.A00;
        if (num == null) {
            C22419AlJ c22419AlJ = new C22419AlJ(42, c70h, c137236bs, anonymousClass799, interfaceC1518978u, openToStickerPackEvent);
            String str2 = openToStickerPackEvent.A02;
            String str3 = openToStickerPackEvent.A03;
            if (str2 != null) {
                interfaceC163957lL.ATg(str2, c22419AlJ);
                return;
            } else {
                if (str3 != null) {
                    if (AbstractC188278uD.A00(str3)) {
                        c22419AlJ.invoke(new C25835CGd());
                        return;
                    } else {
                        interfaceC163957lL.ATh(str3, c22419AlJ);
                        return;
                    }
                }
                return;
            }
        }
        Integer num2 = openToStickerPackEvent.A01;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (iIntValue == 1) {
                str = "avatar_stickers_id";
            } else {
                if (iIntValue == 0) {
                    if (num == C0RG.A00) {
                        String str4 = openToStickerPackEvent.A03;
                        ImmutableList immutableList = c70h.A02;
                        C24750yX.A0C(immutableList);
                        Iterator<E> it = immutableList.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            if (C24750yX.areEqual(((AbstractC22426AlQ) it.next()).A05, str4)) {
                                if (i != -1) {
                                    C155047Lz c155047Lz = new C155047Lz();
                                    c155047Lz.A00 = i;
                                    c155037Ly = c155047Lz;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AbstractC167517se.A02(c137236bs, c155037Ly);
                                }
                                return;
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                }
                if (iIntValue != 2) {
                    return;
                } else {
                    str = "sticker_search_id";
                }
            }
            C155037Ly c155037Ly2 = new C155037Ly();
            c155037Ly2.A00 = str;
            c155037Ly = c155037Ly2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, c155037Ly);
        }
    }

    public static void A09(InterfaceC1518978u interfaceC1518978u, C70H c70h, ImmutableList.Builder builder) {
        C70G c70g = new C70G(c70h);
        ImmutableList immutableListBuild = builder.build();
        c70g.A02 = immutableListBuild;
        C2N6.A07(immutableListBuild, "stickerTabs");
        interfaceC1518978u.Cvj(new C70H(c70g));
    }

    public static final void A0A(InterfaceC1518978u interfaceC1518978u, C70H c70h, List list) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(c70h.A02);
        while (c4ggA0e.hasNext()) {
            Object c147676ud = (AbstractC22426AlQ) c4ggA0e.next();
            if (c147676ud instanceof C147676ud) {
                C147676ud c147676ud2 = (C147676ud) c147676ud;
                List list2 = c147676ud2.A06;
                if (list2 != null && list2.equals(list)) {
                    return;
                }
                C147636uZ c147636uZ = new C147636uZ(c147676ud2);
                AbstractC93744aC.A12(17, c147636uZ, c147676ud2.A00);
                A0F(list, 29, c147636uZ);
                c147676ud = new C147676ud(c147636uZ);
            }
            builderA0x.add(c147676ud);
        }
        A09(interfaceC1518978u, c70h, builderA0x);
    }

    public static final void A0B(InterfaceC1518978u interfaceC1518978u, C70H c70h, List list, boolean z) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(c70h.A02);
        while (c4ggA0e.hasNext()) {
            AbstractC22426AlQ c25841CGj = (AbstractC22426AlQ) c4ggA0e.next();
            if (c25841CGj instanceof C25841CGj) {
                boolean z2 = c25841CGj.A08;
                List list2 = c25841CGj.A06;
                if (list2 != null && list2.equals(list) && z == z2) {
                    return;
                }
                C7M0 c7m0 = new C7M0(c25841CGj);
                A0F(list, 29, c7m0);
                AbstractC93744aC.A12(20, c7m0, z);
                c25841CGj = new C25841CGj(c7m0);
            }
            builderA0x.add((Object) c25841CGj);
        }
        A09(interfaceC1518978u, c70h, builderA0x);
    }

    public static final void A0C(InterfaceC1518978u interfaceC1518978u, C70H c70h, List list, boolean z) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(c70h.A02);
        while (c4ggA0e.hasNext()) {
            Object c25844CGm = (AbstractC22426AlQ) c4ggA0e.next();
            if (c25844CGm instanceof C25844CGm) {
                C25844CGm c25844CGm2 = (C25844CGm) c25844CGm;
                boolean z2 = c25844CGm2.A08;
                List list2 = c25844CGm2.A06;
                if (list2 != null && list2.equals(list) && z2 == z) {
                    return;
                }
                C25840CGi c25840CGiA00 = A00(c25844CGm2);
                A0F(list, 26, c25840CGiA00);
                AbstractC93744aC.A12(20, c25840CGiA00, z);
                c25844CGm = new C25844CGm(c25840CGiA00);
            }
            builderA0x.add(c25844CGm);
        }
        A09(interfaceC1518978u, c70h, builderA0x);
    }

    public static final void A0D(C137236bs c137236bs, C146906tL c146906tL, StickerTagClickEvent stickerTagClickEvent) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0H(stickerTagClickEvent, 1, c146906tL);
        C146906tL.A01(c146906tL, true);
        String str = stickerTagClickEvent.A00;
        C24750yX.A0G(str, 0);
        ActivateStickerSearch activateStickerSearch = new ActivateStickerSearch();
        activateStickerSearch.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, activateStickerSearch);
    }

    public static final void A0E(InterfaceC22131AgH interfaceC22131AgH, AbstractC22426AlQ abstractC22426AlQ, InterfaceC146526si interfaceC146526si, InterfaceC146526si interfaceC146526si2, InterfaceC146526si interfaceC146526si3, EC8 ec8, EC8 ec82, WeakReference weakReference, boolean z) {
        Integer num;
        ListenableFuture listenableFutureAWD;
        String str;
        if (abstractC22426AlQ instanceof C25842CGk) {
            C25842CGk c25842CGk = (C25842CGk) abstractC22426AlQ;
            List list = c25842CGk.A06;
            if (list == null || list.isEmpty() || !C24750yX.areEqual(((Sticker) C18N.A0p(list)).A0F, c25842CGk.A00.A0B)) {
                StickerPack stickerPack = c25842CGk.A00;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("extra_sticker_pack", stickerPack);
                String str2 = stickerPack.A0B;
                interfaceC22131AgH.ATq(interfaceC146526si.AWD(bundleA0G), C0RG.A01, str2, weakReference);
                return;
            }
            return;
        }
        if (abstractC22426AlQ instanceof C25841CGj) {
            num = C0RG.A0C;
            Bundle bundle = Bundle.EMPTY;
            C24750yX.A0D(bundle);
            listenableFutureAWD = ec8.AWD(bundle);
            str = "recent_stickers_id";
        } else {
            if (!(abstractC22426AlQ instanceof C147676ud)) {
                if (abstractC22426AlQ instanceof C25844CGm) {
                    C25844CGm c25844CGm = (C25844CGm) abstractC22426AlQ;
                    List list2 = c25844CGm.A01;
                    if (list2 == null || list2.isEmpty()) {
                        if (z) {
                            Integer num2 = C0RG.A1G;
                            Bundle bundle2 = Bundle.EMPTY;
                            C24750yX.A0D(bundle2);
                            interfaceC22131AgH.ATq(interfaceC146526si3.AWD(bundle2), num2, "sticker_search_id", weakReference);
                        } else {
                            StickerPack stickerPack2 = c25844CGm.A00;
                            if (stickerPack2 != null) {
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putParcelable("extra_sticker_pack", stickerPack2);
                                String str3 = stickerPack2.A0B;
                                interfaceC22131AgH.ATq(interfaceC146526si.AWD(bundleA0G2), C0RG.A01, str3, weakReference);
                            }
                        }
                    }
                    Bundle bundle3 = Bundle.EMPTY;
                    C24750yX.A0D(bundle3);
                    C1E6.A0D(new EG8(weakReference, 11), interfaceC146526si2.AWD(bundle3));
                    return;
                }
                return;
            }
            num = C0RG.A0Y;
            Bundle bundle4 = Bundle.EMPTY;
            C24750yX.A0D(bundle4);
            listenableFutureAWD = ec82.AWD(bundle4);
            str = "favorite_stickers_id";
        }
        interfaceC22131AgH.ATq(listenableFutureAWD, num, str, weakReference);
    }

    public static void A0F(Object obj, int i, Object obj2) {
        new C22405Al5(obj, i).invoke(obj2);
    }

    public static final boolean A0G(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C146906tL c146906tL, C146906tL c146906tL2, C146906tL c146906tL3, C70H c70h, String str, boolean z) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c70h, 4);
        C24750yX.A0G(c146906tL, 5);
        C24750yX.A0G(c146906tL2, 6);
        C24750yX.A0G(c146906tL3, 7);
        if (!c70h.A05) {
            return false;
        }
        C70G c70g = new C70G(c70h);
        ImmutableList immutableListA01 = A01(c70h, false);
        c70g.A02 = immutableListA01;
        C2N6.A07(immutableListA01, "stickerTabs");
        c70g.A05 = false;
        c70g.A07 = false;
        interfaceC1518978u.Cvj(new C70H(c70g));
        if (!C24750yX.areEqual(c146906tL.A00, true)) {
            COQ coq = COQ.A04;
            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "composer_surface", (Object) "row_selector");
            C24750yX.A0C(immutableMapM424of);
            AbstractC167517se.A02(c137236bs, new StickerLoggingEvent(coq, immutableMapM424of));
        }
        boolean zAreEqual = C24750yX.areEqual(c146906tL2.A00, true);
        C80L c80l = C80L.A07;
        AbstractC167517se.A02(c137236bs, zAreEqual ? AnonymousClass814.A00(c80l) : new ComposeMessageUserFlowEvent(c80l, C0RG.A01, C0RG.A00));
        C154997Lu c154997Lu = new C154997Lu();
        c154997Lu.A00();
        c154997Lu.A01(str != null ? str.hashCode() : 0);
        AbstractC93744aC.A12(11, c154997Lu, true);
        AbstractC167517se.A02(c137236bs, new C1517073x(c154997Lu));
        if (C24750yX.areEqual(c146906tL3.A00, true) && c70h.A07) {
            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
            AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
            if (!z) {
                AbstractC93744aC.A1K(c137236bs, 16);
            }
        }
        return true;
    }
}
