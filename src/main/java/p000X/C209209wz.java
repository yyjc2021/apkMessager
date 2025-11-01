package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.threadview.params.HighlightRange;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wz */
/* loaded from: classes5.dex */
public final class C209209wz {
    public final /* synthetic */ C1GB A00;
    public final /* synthetic */ C1GB A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ InterfaceC187048r6 A03;
    public final /* synthetic */ C6T5 A04;
    public final /* synthetic */ InterfaceC22325Ajm A05;
    public final /* synthetic */ C6TD A06;
    public final /* synthetic */ C181488gO A07;
    public final /* synthetic */ C178278Zr A08;
    public final /* synthetic */ InterfaceC163777l0 A09;
    public final /* synthetic */ Capabilities A0A;

    public C209209wz(C1GB c1gb, C1GB c1gb2, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C6T5 c6t5, InterfaceC22325Ajm interfaceC22325Ajm, C6TD c6td, C181488gO c181488gO, C178278Zr c178278Zr, InterfaceC163777l0 interfaceC163777l0, Capabilities capabilities) {
        this.A06 = c6td;
        this.A07 = c181488gO;
        this.A02 = c41681s6;
        this.A03 = interfaceC187048r6;
        this.A0A = capabilities;
        this.A05 = interfaceC22325Ajm;
        this.A04 = c6t5;
        this.A09 = interfaceC163777l0;
        this.A00 = c1gb;
        this.A08 = c178278Zr;
        this.A01 = c1gb2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x01cd A[Catch: all -> 0x0572, TRY_LEAVE, TryCatch #8 {all -> 0x0572, blocks: (B:302:0x0138, B:304:0x013e, B:306:0x0152, B:323:0x01b1, B:327:0x01c7, B:329:0x01cd, B:331:0x01ff, B:335:0x0212, B:337:0x0218, B:364:0x02c1, B:366:0x02c9, B:370:0x02e0, B:372:0x02e6, B:374:0x02f0, B:481:0x055a, B:486:0x056b, B:487:0x0571, B:469:0x0542, B:339:0x022f, B:341:0x0235, B:343:0x024a, B:346:0x0253, B:348:0x0259, B:358:0x02a4, B:475:0x054e, B:359:0x02a8, B:361:0x02ae, B:463:0x0536, B:484:0x0563, B:309:0x015b, B:311:0x0161, B:321:0x01a9, B:457:0x052a, B:338:0x0220, B:467:0x0540, B:342:0x023d, B:305:0x0146, B:451:0x0524, B:312:0x0169, B:314:0x0194, B:315:0x0196, B:317:0x019c, B:318:0x019e, B:319:0x01a3, B:320:0x01a6, B:455:0x0528, B:349:0x0261, B:351:0x028c, B:352:0x028e, B:354:0x0297, B:355:0x0299, B:356:0x029e, B:357:0x02a1, B:473:0x054c, B:330:0x01d5, B:461:0x0534, B:373:0x02ee, B:479:0x0558), top: B:503:0x0138, inners: #0, #2, #3, #5, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0218 A[Catch: all -> 0x0572, TRY_LEAVE, TryCatch #8 {all -> 0x0572, blocks: (B:302:0x0138, B:304:0x013e, B:306:0x0152, B:323:0x01b1, B:327:0x01c7, B:329:0x01cd, B:331:0x01ff, B:335:0x0212, B:337:0x0218, B:364:0x02c1, B:366:0x02c9, B:370:0x02e0, B:372:0x02e6, B:374:0x02f0, B:481:0x055a, B:486:0x056b, B:487:0x0571, B:469:0x0542, B:339:0x022f, B:341:0x0235, B:343:0x024a, B:346:0x0253, B:348:0x0259, B:358:0x02a4, B:475:0x054e, B:359:0x02a8, B:361:0x02ae, B:463:0x0536, B:484:0x0563, B:309:0x015b, B:311:0x0161, B:321:0x01a9, B:457:0x052a, B:338:0x0220, B:467:0x0540, B:342:0x023d, B:305:0x0146, B:451:0x0524, B:312:0x0169, B:314:0x0194, B:315:0x0196, B:317:0x019c, B:318:0x019e, B:319:0x01a3, B:320:0x01a6, B:455:0x0528, B:349:0x0261, B:351:0x028c, B:352:0x028e, B:354:0x0297, B:355:0x0299, B:356:0x029e, B:357:0x02a1, B:473:0x054c, B:330:0x01d5, B:461:0x0534, B:373:0x02ee, B:479:0x0558), top: B:503:0x0138, inners: #0, #2, #3, #5, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x022f A[Catch: all -> 0x0572, TRY_ENTER, TryCatch #8 {all -> 0x0572, blocks: (B:302:0x0138, B:304:0x013e, B:306:0x0152, B:323:0x01b1, B:327:0x01c7, B:329:0x01cd, B:331:0x01ff, B:335:0x0212, B:337:0x0218, B:364:0x02c1, B:366:0x02c9, B:370:0x02e0, B:372:0x02e6, B:374:0x02f0, B:481:0x055a, B:486:0x056b, B:487:0x0571, B:469:0x0542, B:339:0x022f, B:341:0x0235, B:343:0x024a, B:346:0x0253, B:348:0x0259, B:358:0x02a4, B:475:0x054e, B:359:0x02a8, B:361:0x02ae, B:463:0x0536, B:484:0x0563, B:309:0x015b, B:311:0x0161, B:321:0x01a9, B:457:0x052a, B:338:0x0220, B:467:0x0540, B:342:0x023d, B:305:0x0146, B:451:0x0524, B:312:0x0169, B:314:0x0194, B:315:0x0196, B:317:0x019c, B:318:0x019e, B:319:0x01a3, B:320:0x01a6, B:455:0x0528, B:349:0x0261, B:351:0x028c, B:352:0x028e, B:354:0x0297, B:355:0x0299, B:356:0x029e, B:357:0x02a1, B:473:0x054c, B:330:0x01d5, B:461:0x0534, B:373:0x02ee, B:479:0x0558), top: B:503:0x0138, inners: #0, #2, #3, #5, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02e6 A[Catch: all -> 0x0572, TRY_LEAVE, TryCatch #8 {all -> 0x0572, blocks: (B:302:0x0138, B:304:0x013e, B:306:0x0152, B:323:0x01b1, B:327:0x01c7, B:329:0x01cd, B:331:0x01ff, B:335:0x0212, B:337:0x0218, B:364:0x02c1, B:366:0x02c9, B:370:0x02e0, B:372:0x02e6, B:374:0x02f0, B:481:0x055a, B:486:0x056b, B:487:0x0571, B:469:0x0542, B:339:0x022f, B:341:0x0235, B:343:0x024a, B:346:0x0253, B:348:0x0259, B:358:0x02a4, B:475:0x054e, B:359:0x02a8, B:361:0x02ae, B:463:0x0536, B:484:0x0563, B:309:0x015b, B:311:0x0161, B:321:0x01a9, B:457:0x052a, B:338:0x0220, B:467:0x0540, B:342:0x023d, B:305:0x0146, B:451:0x0524, B:312:0x0169, B:314:0x0194, B:315:0x0196, B:317:0x019c, B:318:0x019e, B:319:0x01a3, B:320:0x01a6, B:455:0x0528, B:349:0x0261, B:351:0x028c, B:352:0x028e, B:354:0x0297, B:355:0x0299, B:356:0x029e, B:357:0x02a1, B:473:0x054c, B:330:0x01d5, B:461:0x0534, B:373:0x02ee, B:479:0x0558), top: B:503:0x0138, inners: #0, #2, #3, #5, #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0365 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x046f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C178488aG A00(C178368a2 c178368a2) {
        boolean z;
        int iA00;
        long j;
        long j2;
        int iB2J;
        long j3;
        C28u c28u;
        ArrayList arrayListA0t;
        C0M4 c0m4;
        ImmutableList immutableListBuild;
        EnumC55002cn enumC55002cn;
        String str;
        String str2;
        String str3;
        String strA00;
        C178468aE c178468aEA2N;
        C178368a2 c178368a22 = c178368a2;
        C24750yX.A0G(c178368a22, 0);
        C6TD c6td = this.A06;
        C6TE c6te = c6td.A0M;
        C181488gO c181488gO = this.A07;
        ImmutableList immutableList = c181488gO.A0D;
        C41681s6 c41681s6 = this.A02;
        Context context = c41681s6.A0C;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        if (context != null && !immutableList.isEmpty()) {
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(c178368a22.A01);
            c6te.A06.get();
            if (!immutableList.isEmpty()) {
                ThreadViewColorScheme threadViewColorSchemeAf5 = interfaceC187048r6.Af5();
                Resources resources = context.getResources();
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    HighlightRange highlightRange = (HighlightRange) it.next();
                    int length = spannableStringBuilderA0A.length();
                    int i = highlightRange.A01;
                    if (i <= length) {
                        spannableStringBuilderA0A.setSpan(new C37189Hk7(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), 0, 0, threadViewColorSchemeAf5.A0A, threadViewColorSchemeAf5.A0B), i, Math.min(length, highlightRange.A00 + i), 33);
                    }
                }
            }
            c178368a22 = new C178368a2(c178368a22.A00, spannableStringBuilderA0A, c178368a22.A03, c178368a22.A04, c178368a22.A05, c178368a22.A02);
        }
        FbUserSession fbUserSession = c6td.A04;
        InterfaceC22325Ajm interfaceC22325Ajm = this.A05;
        C6T5 c6t5 = this.A04;
        InterfaceC163777l0 interfaceC163777l0 = this.A09;
        boolean zA1S = AnonymousClass001.A1S(this.A00);
        C1GB c1gb = this.A08 == null ? this.A01 : null;
        if (zA1S) {
            C273418w.A0G(c6td.A0H);
            z = c181488gO.A02() ? false : true;
        }
        C8ZM c8zm = (C8ZM) C273418w.A0D(c6td.A0C);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        if (c8zm.A00(message)) {
            C1922594k c1922594k = new C1922594k(c41681s6, new C1922494j());
            C1922494j c1922494j = c1922594k.A01;
            c1922494j.A00 = fbUserSession;
            BitSet bitSet = c1922594k.A02;
            bitSet.set(0);
            c1922494j.A02 = c181488gO;
            bitSet.set(1);
            c1922494j.A01 = c6t5;
            AbstractC88894Cm.A00(bitSet, c1922594k.A03);
            C18Q.A0O(c1922594k);
            c178468aEA2N = c1922494j;
        } else {
            C178418a9 c178418a9 = new C178418a9((C8a7) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_bubble_TextBubbleComponentInterfaceSpec", "All", new Object[]{context, c6td.A05, interfaceC187048r6, c181488gO, fbUserSession}));
            C178408a8 c178408a8 = c178418a9.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c178408a8.A0A;
            c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getBubbleColorOverride");
            C169397vs c169397vs = null;
            try {
                if (C178408a8.A04(c178408a8)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.powerups.giftbox.bubble.GiftBoxTextBubble", "getBubbleColorOverride");
                    try {
                        try {
                            Context context2 = c178408a8.A06;
                            C24750yX.A0G(context2, 0);
                            iA00 = context2.getColor(C01872._name_removed__res_0x7f1802e9);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getOutlineOverride");
                            if (C178408a8.A04(c178408a8)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.powerups.giftbox.bubble.GiftBoxTextBubble", "getOutlineOverride");
                                try {
                                    try {
                                        Context context3 = c178408a8.A06;
                                        C24750yX.A0G(context3, 0);
                                        Resources resources2 = context3.getResources();
                                        C24750yX.A0F(resources2);
                                        c169397vs = new C169397vs((int) (resources2.getDimensionPixelOffset(2132344911) / resources2.getDisplayMetrics().density), context3.getColor(C01872._name_removed__res_0x7f1802eb));
                                        C18P.A18(c1ye);
                                        c1ye.A00();
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        C0CT.A00(j, 820237276);
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } else {
                                c1ye.A00();
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getTextColorOverride");
                            try {
                                try {
                                    if (C178408a8.A03(c178408a8)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.powerups.fire.bubble.FirePowerUpTextBubble", "getTextColorOverride");
                                        InterfaceC187048r6 interfaceC187048r62 = c178408a8.A09;
                                        C24750yX.A0G(interfaceC187048r62, 0);
                                        iB2J = interfaceC187048r62.B0P().BOc();
                                        j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                        c1ye.A00();
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getTextAlignmentOverride");
                                        if (C178408a8.A05(c178408a8)) {
                                            c1ye.A00();
                                            c28u = C28u.FLEX_START;
                                        } else {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.powerupsavatar.common.textbubble.AvatarPowerUpTextBubble", "getTextAlignmentOverride");
                                            try {
                                                try {
                                                    c28u = C28u.CENTER;
                                                    C18P.A18(c1ye);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    C0CT.A00(j, 820237276);
                                                    throw th;
                                                }
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        }
                                        arrayListA0t = AnonymousClass001.A0t();
                                        if (((C178388a4) C273418w.A0D(c6td.A0D)).A06(c181488gO)) {
                                            SpannedString spannedString = new SpannedString(c178368a22.A01);
                                            arrayListA0t.add(AbstractC182408iA.A0B(message) ? new C38547IPo(spannedString, fbUserSession, new C43796KlI(iB2J, 1, interfaceC187048r6, c6td, c178368a22, c28u, interfaceC163777l0, c41681s6, c181488gO), iB2J, 24, 0L) : C6TD.A02(c41681s6, interfaceC187048r6, c178368a22, c6td, c181488gO, interfaceC163777l0, c28u, spannedString, iB2J));
                                        }
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        c0m4 = c6td.A08.A00;
                                        if (((C83343tv) c0m4.get()).A0I(message)) {
                                            immutableListBuild = ImmutableList.m410of();
                                        } else {
                                            c0m4.get();
                                            ImmutableList.Builder builder2 = ImmutableList.builder();
                                            C4GG it2 = message.A10.iterator();
                                            boolean z2 = false;
                                            while (it2.hasNext()) {
                                                Attachment attachment = (Attachment) it2.next();
                                                if (!C82903su.A01(attachment) && (enumC55002cn = attachment.A04) != EnumC55002cn.SELFIE_STICKER && attachment.A06 == null && (message.A09 != null || enumC55002cn != EnumC55002cn.NONE)) {
                                                    if (attachment.A0C == null && (str = attachment.A0I) != null && (str2 = attachment.A0N) != null && (str3 = attachment.A0M) != null) {
                                                        builder2.add((Object) new OtherAttachmentData(null, Integer.valueOf(attachment.A00), str, null, attachment.A0K, str3, str2));
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                            if (!z2) {
                                                C4GG it3 = C4IA.A01(message).iterator();
                                                while (it3.hasNext()) {
                                                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it3);
                                                    C5VO c5vo = mediaResourceA0q.A0R;
                                                    if (c5vo == C5VO.A0F || (c5vo == C5VO.A0I && !C82893st.A01(message))) {
                                                        String lastPathSegment = mediaResourceA0q.A0s;
                                                        if (AbstractC29281Ij.A0A(lastPathSegment)) {
                                                            lastPathSegment = mediaResourceA0q.A0G.getLastPathSegment();
                                                            Preconditions.checkNotNull(lastPathSegment);
                                                        }
                                                        builder2.add((Object) new OtherAttachmentData(mediaResourceA0q, Integer.valueOf((int) mediaResourceA0q.A07), lastPathSegment, null, null, message.A1f, mediaResourceA0q.A0y));
                                                    }
                                                }
                                            }
                                            C4GG c4ggA0e = C18N.A0e(builder2.build());
                                            while (c4ggA0e.hasNext()) {
                                                OtherAttachmentData otherAttachmentData = (OtherAttachmentData) c4ggA0e.next();
                                                C24750yX.A0F(otherAttachmentData);
                                                C24750yX.A0G(otherAttachmentData, 4);
                                                C9LQ c9lq = new C9LQ();
                                                c9lq.A00 = fbUserSession;
                                                c9lq.A02 = interfaceC187048r6;
                                                c9lq.A04 = c181488gO;
                                                c9lq.A01 = otherAttachmentData;
                                                c9lq.A03 = interfaceC22325Ajm;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c9lq);
                                            }
                                            immutableListBuild = builder.build();
                                        }
                                        C24750yX.A0C(immutableListBuild);
                                        arrayListA0t.addAll(immutableListBuild);
                                        if (!arrayListA0t.isEmpty()) {
                                            return null;
                                        }
                                        C0M4 c0m42 = c6td.A0E.A00;
                                        if (!((C8Z1) c0m42.get()).A06(((C6TM) C273418w.A0D(c6td.A0K)).A00(c181488gO)) && ((C8Z1) c0m42.get()).A05(message)) {
                                            C29Y c29y = C29X.A02;
                                            C24750yX.A0G(c29y, 6);
                                            C9LN c9ln = new C9LN();
                                            c9ln.A00 = fbUserSession;
                                            c9ln.A04 = c181488gO;
                                            c9ln.A02 = interfaceC187048r6;
                                            c9ln.A03 = interfaceC22325Ajm;
                                            c9ln.A01 = c29y;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0t.add(0, c9ln);
                                        }
                                        C178478aF c178478aFA05 = C178468aE.A05(c41681s6);
                                        c178478aFA05.A2P(fbUserSession);
                                        C178468aE c178468aE = c178478aFA05.A01;
                                        if (c178468aE.A07.isEmpty()) {
                                            c178468aE.A07 = arrayListA0t;
                                        } else {
                                            c178468aE.A07.addAll(arrayListA0t);
                                        }
                                        c178478aFA05.A2S(C6TD.A01(c6td, c181488gO, interfaceC163777l0));
                                        c178478aFA05.A2R(interfaceC187048r6);
                                        c178468aE.A09 = z;
                                        c178468aE.A02 = AbstractC165627oS.A0U(c1gb);
                                        c178468aE.A00 = iA00;
                                        c178468aE.A06 = c169397vs;
                                        C273418w.A0G(c6td.A0I);
                                        if (C101734oz.A00(fbUserSession)) {
                                            boolean z3 = c181488gO.A0Z;
                                            C184688mO c184688mO = (C184688mO) C273418w.A0D(c6td.A07);
                                            ThreadCustomization threadCustomizationAiP = interfaceC187048r6.AiP();
                                            strA00 = z3 ? c184688mO.A00(fbUserSession, message, threadCustomizationAiP) : c184688mO.A01(fbUserSession, message, threadCustomizationAiP, false);
                                        } else {
                                            strA00 = null;
                                        }
                                        c178478aFA05.A2L(strA00);
                                        c178468aE.A05 = c178418a9;
                                        c178468aEA2N = c178478aFA05.A2N();
                                    } else if (C178408a8.A04(c178408a8)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.powerups.giftbox.bubble.GiftBoxTextBubble", "getTextColorOverride");
                                        InterfaceC187048r6 interfaceC187048r63 = c178408a8.A09;
                                        C24750yX.A0G(interfaceC187048r63, 0);
                                        iB2J = interfaceC187048r63.B0P().BOc();
                                        j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                        c1ye.A00();
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getTextAlignmentOverride");
                                        if (C178408a8.A05(c178408a8)) {
                                        }
                                        arrayListA0t = AnonymousClass001.A0t();
                                        if (((C178388a4) C273418w.A0D(c6td.A0D)).A06(c181488gO)) {
                                        }
                                        ImmutableList.Builder builder3 = ImmutableList.builder();
                                        c0m4 = c6td.A08.A00;
                                        if (((C83343tv) c0m4.get()).A0I(message)) {
                                        }
                                        C24750yX.A0C(immutableListBuild);
                                        arrayListA0t.addAll(immutableListBuild);
                                        if (!arrayListA0t.isEmpty()) {
                                        }
                                    } else {
                                        if (C178408a8.A01(c178408a8)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.pinnedmessages.production.textbubblecomponent.PinnedMessagesListSelfTextBubble", "getTextColorOverride");
                                            try {
                                                try {
                                                    Context context4 = c178408a8.A06;
                                                    C181488gO c181488gO2 = c178408a8.A0B;
                                                    InterfaceC187048r6 interfaceC187048r64 = c178408a8.A09;
                                                    FbUserSession fbUserSession2 = c178408a8.A07;
                                                    C18O.A1K(context4, 0, c181488gO2);
                                                    C24750yX.A0G(interfaceC187048r64, 2);
                                                    C24750yX.A0G(fbUserSession2, 3);
                                                    C181278g2 c181278g2 = (C181278g2) C1C7.A02(context4, fbUserSession2, 66539);
                                                    C113755Vh c113755Vh = (C113755Vh) AbstractC272018e.A05(68352);
                                                    Message message2 = c181488gO2.A03;
                                                    Integer num = c181278g2.A00(message2) ? C0RG.A00 : C0RG.A01;
                                                    C24750yX.A0B(message2);
                                                    iB2J = interfaceC187048r64.B2J(num, c113755Vh.A01(message2) ? C0RG.A0N : C0RG.A00);
                                                    C18P.A18(c1ye);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    C0CT.A00(j, 820237276);
                                                    throw th;
                                                }
                                            } catch (Exception e3) {
                                                throw e3;
                                            }
                                        } else if (C178408a8.A05(c178408a8)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.powerupsavatar.common.textbubble.AvatarPowerUpTextBubble", "getTextColorOverride");
                                            iB2J = -1;
                                            j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
                                        } else {
                                            c1ye.A00();
                                            iB2J = 0;
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getTextAlignmentOverride");
                                            if (C178408a8.A05(c178408a8)) {
                                            }
                                            arrayListA0t = AnonymousClass001.A0t();
                                            if (((C178388a4) C273418w.A0D(c6td.A0D)).A06(c181488gO)) {
                                            }
                                            ImmutableList.Builder builder32 = ImmutableList.builder();
                                            c0m4 = c6td.A08.A00;
                                            if (((C83343tv) c0m4.get()).A0I(message)) {
                                            }
                                            C24750yX.A0C(immutableListBuild);
                                            arrayListA0t.addAll(immutableListBuild);
                                            if (!arrayListA0t.isEmpty()) {
                                            }
                                        }
                                        c1ye.A00();
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getTextAlignmentOverride");
                                        if (C178408a8.A05(c178408a8)) {
                                        }
                                        arrayListA0t = AnonymousClass001.A0t();
                                        if (((C178388a4) C273418w.A0D(c6td.A0D)).A06(c181488gO)) {
                                        }
                                        ImmutableList.Builder builder322 = ImmutableList.builder();
                                        c0m4 = c6td.A08.A00;
                                        if (((C83343tv) c0m4.get()).A0I(message)) {
                                        }
                                        C24750yX.A0C(immutableListBuild);
                                        arrayListA0t.addAll(immutableListBuild);
                                        if (!arrayListA0t.isEmpty()) {
                                        }
                                    }
                                } catch (Exception e4) {
                                    throw e4;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                            }
                        } catch (Exception e5) {
                            throw e5;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } else if (C178408a8.A01(c178408a8)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.pinnedmessages.production.textbubblecomponent.PinnedMessagesListSelfTextBubble", "getBubbleColorOverride");
                    try {
                        try {
                            Context context5 = c178408a8.A06;
                            C181488gO c181488gO3 = c178408a8.A0B;
                            InterfaceC187048r6 interfaceC187048r65 = c178408a8.A09;
                            FbUserSession fbUserSession3 = c178408a8.A07;
                            C18O.A1K(context5, 0, c181488gO3);
                            C24750yX.A0G(interfaceC187048r65, 2);
                            C24750yX.A0G(fbUserSession3, 3);
                            C181278g2 c181278g22 = (C181278g2) C1C7.A02(context5, fbUserSession3, 66539);
                            C113755Vh c113755Vh2 = (C113755Vh) AbstractC272018e.A05(68352);
                            Message message3 = c181488gO3.A03;
                            iA00 = AbstractC179568cG.A00(interfaceC187048r65, c181278g22.A00(message3) ? C0RG.A00 : C0RG.A01, c113755Vh2.A01(message3) ? C0RG.A0N : C0RG.A00);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getOutlineOverride");
                            if (C178408a8.A04(c178408a8)) {
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getTextColorOverride");
                            if (C178408a8.A03(c178408a8)) {
                            }
                        } catch (Exception e6) {
                            throw e6;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } else {
                    c1ye.A00();
                    iA00 = 0;
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getOutlineOverride");
                    if (C178408a8.A04(c178408a8)) {
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getTextColorOverride");
                    if (C178408a8.A03(c178408a8)) {
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        return AbstractC203309kY.A00(fbUserSession, c178468aEA2N, c41681s6, interfaceC22325Ajm, null, c181488gO, false);
    }
}
