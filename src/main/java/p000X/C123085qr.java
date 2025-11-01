package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.media.prefetch.source.MediaPrefetchRequestSource;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.facebook.stickers.service.models.FetchStickersResult;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.5qr */
/* loaded from: classes4.dex */
public final class C123085qr implements CallerContextable {
    public static long A0J = 0;
    public static final String __redex_internal_original_name = "MediaPrefetchHandler";
    public final C0M4 A08;
    public final C0M4 A0A;
    public final Context A0G;
    public final LruCache A0H;
    public final C0M4 A00 = C271818c.A00(32879);
    public final C0M4 A07 = C271918d.A00(69455);
    public final C0M4 A01 = C271918d.A00(65947);
    public final C0M4 A09 = C271818c.A00(16437);
    public final C0M4 A04 = C271818c.A00(67198);
    public final C0M4 A05 = C271818c.A00(32785);
    public final C0M4 A06 = C271918d.A00(100834);
    public final C0M4 A0C = C271918d.A00(69266);
    public final C0M4 A0B = C271818c.A00(16758);
    public final C0M4 A0E = C271818c.A00(99701);
    public final C0M4 A0I = C271918d.A00(148114);
    public final C0M4 A03 = C271818c.A00(49291);
    public final C0M4 A02 = AbstractC93744aC.A0H();
    public final C0M4 A0D = C271918d.A00(98412);
    public final C123095qs A0F = (C123095qs) C272118f.A01(67809);

    public C123085qr() {
        Context contextA00 = AbstractC272018e.A00();
        this.A0G = contextA00;
        this.A0A = C271918d.A00(66038);
        this.A08 = new C27801Bb((Context) AbstractC272018e.A07(contextA00, 66026), 68048);
        this.A0H = new LruCache(200);
    }

    public static EnumC139346fk A00(Integer num, boolean z) {
        EnumC139346fk enumC139346fk = EnumC139346fk.A0K;
        switch (num.intValue()) {
            case 0:
                return EnumC139346fk.A0G;
            case 1:
                return EnumC139346fk.A0F;
            case 2:
                return EnumC139346fk.A0E;
            case 3:
                return EnumC139346fk.A0D;
            case 4:
            default:
                return enumC139346fk;
            case 5:
                return z ? EnumC139346fk.A0I : EnumC139346fk.A0H;
            case 6:
                return EnumC139346fk.A0J;
        }
    }

    public static void A01(final Uri uri, final FbUserSession fbUserSession, final CallerContext callerContext, final C123105qt c123105qt, final C123085qr c123085qr, final Message message, final Integer num, final Integer num2, final boolean z, final boolean z2, final boolean z3) {
        if (uri != null) {
            if (C0CP.A04(uri) || DGWRegionHintManager.SERVICE_KEY_MSYS.equals(uri.getScheme()) || (C0CP.A02(uri) && uri.getHost() != null && uri.getHost().endsWith("tam-attachment"))) {
                if (z) {
                    C0M4 c0m4 = c123085qr.A0D;
                    c0m4.get();
                    C28061Ce c28061Ce = C111485Kq.A02;
                    if (message != null) {
                        ((C111485Kq) c0m4.get()).A01(uri.toString(), ((C6GH) c123085qr.A08.get()).A06(message));
                    }
                }
                ((Executor) c123085qr.A09.get()).execute(new Runnable() { // from class: X.66J
                    public static final String __redex_internal_original_name = "MediaPrefetchHandler$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C4AG c4agA0C;
                        Attachment attachment;
                        final C123085qr c123085qr2 = c123085qr;
                        Uri uri2 = uri;
                        boolean z4 = z;
                        Integer num3 = num;
                        boolean z5 = z2;
                        Message message2 = message;
                        boolean z6 = z3;
                        CallerContext callerContext2 = callerContext;
                        C123105qt c123105qt2 = c123105qt;
                        Integer num4 = num2;
                        C2F8 c2f8A01 = C2F8.A01(uri2);
                        if (z4) {
                            c2f8A01.A05 = !MediaPrefetchRequestSource.A00(num3) ? EnumC49262Fc.A03 : z5 ? EnumC49262Fc.A02 : EnumC49262Fc.A04;
                        }
                        if (message2 != null && (attachment = (Attachment) AbstractC53412Zr.A09(message2.A10, null)) != null) {
                            attachment.A00();
                        }
                        c2f8A01.A09 = new C66K((C105094wT) c123085qr2.A0A.get());
                        c2f8A01.A0D = Boolean.valueOf(z6);
                        C2CD c2cdA04 = c2f8A01.A04();
                        final int iHashCode = c2cdA04.hashCode();
                        int iHashCode2 = uri2.hashCode();
                        C123095qs c123095qs = c123085qr2.A0F;
                        long jNow = ((InterfaceC17960lN) c123095qs.A00.A00.get()).now();
                        C0M4 c0m42 = c123095qs.A01.A00;
                        if (!((QuickPerformanceLogger) c0m42.get()).isMarkerOn(454049059, iHashCode)) {
                            ((LightweightQuickPerformanceLogger) c0m42.get()).markerStartWithCancelPolicy(454049059, true, iHashCode);
                        }
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        C123095qs.A01(c123095qs, numValueOf, numValueOf, "instance_id");
                        C123095qs.A01(c123095qs, numValueOf, callerContext2, "caller_context");
                        C123095qs.A01(c123095qs, numValueOf, Integer.valueOf(iHashCode2), "uri_hash");
                        C123095qs.A01(c123095qs, numValueOf, Boolean.valueOf(z5), "prefetchToBitmap");
                        C123095qs.A01(c123095qs, numValueOf, Long.valueOf(jNow), "start_time_ms");
                        if (c123105qt2 != null) {
                            C123095qs.A01(c123095qs, numValueOf, "MediaMessagePrefetcher", "batch_trigger");
                            C123095qs.A01(c123095qs, numValueOf, String.valueOf(c123105qt2.A02), "batch_size");
                            C123095qs.A01(c123095qs, numValueOf, String.valueOf(c123105qt2.A01), "batch_instanceId");
                            long j = c123105qt2.A00;
                            C123095qs.A01(c123095qs, numValueOf, Long.valueOf(j), "batch_start_timestamp_ms");
                            C123095qs.A01(c123095qs, numValueOf, Long.valueOf(jNow - j), "trigger_to_start_time_ms");
                            C123095qs.A01(c123095qs, numValueOf, c123105qt2.toString(), "batch_info");
                        }
                        if (num4 != null) {
                            C123095qs.A01(c123095qs, numValueOf, num4.toString(), "batch_index");
                        }
                        if (z5) {
                            boolean zA1X = C18N.A1X(C1CO.A03(), 72342792751424655L);
                            C2DT c2dt = (C2DT) c123085qr2.A05.get();
                            c4agA0C = zA1X ? C2DT.A02(EnumC49262Fc.A02, c2dt, null, c2cdA04, callerContext2) : c2dt.A0B(c2cdA04, callerContext2);
                        } else {
                            c4agA0C = ((C2DT) c123085qr2.A05.get()).A0C(c2cdA04, callerContext2);
                        }
                        c4agA0C.DDv(new C4JS() { // from class: X.66o
                            @Override // p000X.C4JS
                            public void A03(C4AG c4ag) {
                                C123095qs.A00(c4ag, c123085qr2.A0F, Integer.valueOf(iHashCode), "onNewResult", (short) 2);
                            }

                            @Override // p000X.C4JS
                            public void A04(C4AG c4ag) {
                                C123095qs.A00(c4ag, c123085qr2.A0F, Integer.valueOf(iHashCode), c4ag.Anr() == null ? "onFailure" : c4ag.Anr().toString(), (short) 3);
                            }
                        }, (Executor) c123085qr2.A09.get());
                    }
                });
            }
        }
    }

    public static void A02(Uri uri, FbUserSession fbUserSession, C123085qr c123085qr, Integer num, String str, String str2, boolean z) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322997985103541L) && str != null) {
            LruCache lruCache = c123085qr.A0H;
            if (lruCache.get(str) != null) {
                return;
            } else {
                lruCache.put(str, str);
            }
        }
        c123085qr.A0A(uri, fbUserSession, A00(num, z), str, str2);
    }

    public static void A03(final Uri uri, final CallerContext callerContext, final C123085qr c123085qr, final MontageCard montageCard, final Integer num, final boolean z) {
        if (uri == null || !C0CP.A04(uri)) {
            return;
        }
        C0M4 c0m4 = c123085qr.A0D;
        c0m4.get();
        C28061Ce c28061Ce = C111485Kq.A02;
        ((C111485Kq) c0m4.get()).A01(uri.toString(), ((C6GH) c123085qr.A08.get()).A07(montageCard));
        ((Executor) c123085qr.A09.get()).execute(new Runnable() { // from class: X.6fb
            public static final String __redex_internal_original_name = "MediaPrefetchHandler$7";

            @Override // java.lang.Runnable
            public void run() {
                C2F8 c2f8A01 = C2F8.A01(uri);
                C123085qr c123085qr2 = c123085qr;
                boolean zA00 = MediaPrefetchRequestSource.A00(num);
                boolean z2 = z;
                c2f8A01.A05 = !zA00 ? EnumC49262Fc.A03 : z2 ? EnumC49262Fc.A02 : EnumC49262Fc.A04;
                Attachment attachment = (Attachment) AbstractC53412Zr.A09(montageCard.A01(), null);
                if (attachment != null) {
                    attachment.A00();
                }
                c2f8A01.A09 = new C66K((C105094wT) c123085qr2.A0A.get());
                C2CD c2cdA04 = c2f8A01.A04();
                C2DT c2dt = (C2DT) c123085qr2.A05.get();
                CallerContext callerContext2 = callerContext;
                (z2 ? c2dt.A0B(c2cdA04, callerContext2) : c2dt.A0C(c2cdA04, callerContext2)).DDv(new C4JS() { // from class: X.6fi
                    @Override // p000X.C4JS
                    public void A03(C4AG c4ag) {
                    }

                    @Override // p000X.C4JS
                    public void A04(C4AG c4ag) {
                    }
                }, (Executor) c123085qr2.A09.get());
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(final FbUserSession fbUserSession, final CallerContext callerContext, final C123085qr c123085qr, final Message message, final Integer num, final boolean z, final boolean z2) {
        Uri uri;
        Uri uriA00;
        Integer num2;
        ParticipantInfo participantInfo;
        String str;
        if (message == null || C2A7.A0l(message)) {
            return;
        }
        if (z && num == C0RG.A0C) {
            String str2 = message.A0L.A0G.f3830id;
            Preconditions.checkNotNull(str2);
            if (!c123085qr.A07(fbUserSession, str2)) {
                return;
            }
        }
        C0M4 c0m4 = c123085qr.A00;
        if (((C83343tv) c0m4.get()).A0H(message) && (!((C2A6) c123085qr.A0B.get()).A03(C0RG.A00) || C2A7.A0B(fbUserSession, message))) {
            if (MediaPrefetchRequestSource.A00(num)) {
                int iA08 = ((C83343tv) c0m4.get()).A08(message);
                ImmutableList immutableListA0E = ((C83343tv) c0m4.get()).A0E(message);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w = AnonymousClass001.A0w();
                C4GG it = immutableListA0E.iterator();
                while (it.hasNext()) {
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) it.next();
                    if (z) {
                        ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A06;
                        arrayListA0t.add(imageAttachmentUris.A02);
                        uriA00 = imageAttachmentUris.A04;
                    } else {
                        ImageAttachmentUris imageAttachmentUris2 = imageAttachmentData.A05;
                        if (imageAttachmentUris2 != null) {
                            Uri uriA002 = AbstractC156107Tw.A00(imageAttachmentUris2, iA08);
                            if (imageAttachmentData.A07 == C8VT.MP4) {
                                mapA0w.put(uriA002, imageAttachmentData.A0C);
                            } else {
                                arrayListA0t.add(uriA002);
                            }
                        } else {
                            uriA00 = AbstractC156107Tw.A00(imageAttachmentData.A06, iA08);
                        }
                    }
                    arrayListA0t.add(uriA00);
                }
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    A01((Uri) it2.next(), fbUserSession, callerContext, null, c123085qr, message, num, null, z, z2, true);
                }
                for (Uri uri2 : mapA0w.keySet()) {
                    String str3 = (String) mapA0w.get(uri2);
                    if (str3 != null) {
                        c123085qr.A0A(uri2, fbUserSession, A00(num, false), str3, null);
                    }
                }
            } else if (z || (participantInfo = message.A0L) == null || (str = participantInfo.A0G.f3830id) == null || !str.equals(((FbUserSessionImpl) fbUserSession).A00)) {
                C2AD c2ad = (C2AD) C1C7.A04(fbUserSession, 68065);
                if (((C83343tv) c0m4.get()).A0G(message)) {
                    C24750yX.A0G(num, 0);
                    num2 = C0RG.A0C;
                } else {
                    C24750yX.A0G(num, 0);
                    num2 = C0RG.A0N;
                }
                if (C2AD.A00(c2ad, num2, num)) {
                }
            }
        }
        VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) c0m4.get()).A0C(message);
        if (videoAttachmentDataA0C != null) {
            if (!MediaPrefetchRequestSource.A00(num)) {
                C2AD c2ad2 = (C2AD) C1C7.A04(fbUserSession, 68065);
                C24750yX.A0G(num, 0);
                if (C2AD.A00(c2ad2, C0RG.A00, num)) {
                    A01(videoAttachmentDataA0C.A0F, fbUserSession, callerContext, null, c123085qr, message, num, null, z, z2, true);
                }
            }
        }
        C139266fc c139266fc = (C139266fc) C1C7.A04(fbUserSession, 66663);
        String str4 = message.A1w;
        if (!AbstractC29281Ij.A0A(str4) && c139266fc.A02(str4) == null) {
            if (!z) {
                C2AD c2ad3 = (C2AD) C1C7.A04(fbUserSession, 68065);
                C24750yX.A0G(num, 0);
                if (C2AD.A00(c2ad3, C0RG.A0Y, num)) {
                }
            } else if (MediaPrefetchRequestSource.A00(num)) {
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("fetchStickersParams", new FetchStickersParams(C0RG.A01, AnonymousClass001.A0v(AbstractC93744aC.A0y(str4))));
                C1E6.A0C(c123085qr.A09, new AbstractC45222La6() { // from class: X.9Cr
                    @Override // p000X.C45I
                    public /* bridge */ /* synthetic */ void A02(Object obj) {
                        FbUserSession fbUserSession2;
                        Integer num3;
                        boolean z3;
                        Message message2;
                        Uri uriA04;
                        C4GG it3 = ((FetchStickersResult) ((OperationResult) obj).A09()).A00.iterator();
                        while (it3.hasNext()) {
                            Sticker sticker = (Sticker) it3.next();
                            C123085qr c123085qr2 = c123085qr;
                            C0M4 c0m42 = c123085qr2.A0C;
                            if (((C139276fd) c0m42.get()).A04(sticker) != null) {
                                fbUserSession2 = fbUserSession;
                                num3 = num;
                                z3 = z;
                                message2 = message;
                                uriA04 = ((C139276fd) c0m42.get()).A04(sticker);
                            } else if (((C139276fd) c0m42.get()).A0A(sticker) != null) {
                                fbUserSession2 = fbUserSession;
                                num3 = num;
                                z3 = z;
                                message2 = message;
                                uriA04 = ((C139276fd) c0m42.get()).A0A(sticker);
                            }
                            C123085qr.A01(uriA04, fbUserSession2, callerContext, null, c123085qr2, message2, num3, null, z3, z2, true);
                        }
                    }

                    @Override // p000X.AbstractC30612EWe
                    public void A05(ServiceException serviceException) {
                        C18960nH.A05(C123085qr.class, "Error prefetching stickers.", serviceException);
                    }
                }, C1ER.A00(C1EO.A01(bundleA0G, fbUserSession, callerContext, (BlueServiceOperationFactory) c123085qr.A01.get(), "fetch_stickers", 0, 1804367341), true));
            }
        }
        AudioAttachmentData audioAttachmentDataA0A = ((C83343tv) c0m4.get()).A0A(message, null);
        if (audioAttachmentDataA0A != null) {
            C2AD c2ad4 = (C2AD) C1C7.A04(fbUserSession, 68065);
            C24750yX.A0G(num, 0);
            if (C2AD.A00(c2ad4, C0RG.A01, num) && (uri = audioAttachmentDataA0A.A01) != null) {
                ((C6UY) c123085qr.A04.get()).A01(fbUserSession, new C1521379v(true, uri));
            }
        }
        c123085qr.A0B(fbUserSession, message, num, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(final FbUserSession fbUserSession, final CallerContext callerContext, final C123085qr c123085qr, final MontageCard montageCard, final Integer num, final boolean z) {
        MontageUser montageUser;
        if (montageCard == null || (montageUser = montageCard.A08) == null) {
            return;
        }
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            String str = montageUser.A01.f3830id;
            Preconditions.checkNotNull(str);
            if (!c123085qr.A07(fbUserSession, str)) {
                return;
            }
        }
        C0M4 c0m4 = c123085qr.A07;
        C64M c64m = (C64M) c0m4.get();
        if (montageCard.A07 == EnumC54922cc.A03) {
            if (MediaPrefetchRequestSource.A00(num)) {
                C2AD c2ad = (C2AD) C1C7.A04(fbUserSession, 68065);
                if (((C64M) c0m4.get()).A02(montageCard)) {
                    C24750yX.A0G(num, 0);
                } else {
                    C24750yX.A0G(num, 0);
                    num2 = C0RG.A0N;
                }
                if (C2AD.A00(c2ad, num2, num)) {
                    ImmutableList immutableListA01 = ((C64M) c0m4.get()).A01(fbUserSession, montageCard);
                    ArrayList arrayList = new ArrayList();
                    C4GG it = immutableListA01.iterator();
                    while (it.hasNext()) {
                        ImageAttachmentUris imageAttachmentUris = ((ImageAttachmentData) it.next()).A06;
                        arrayList.add(imageAttachmentUris.A02);
                        arrayList.add(imageAttachmentUris.A04);
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        A03((Uri) it2.next(), callerContext, c123085qr, montageCard, num, z);
                    }
                }
            }
        } else if (!montageCard.A01().isEmpty() || !montageCard.A02().isEmpty()) {
            C4GG it3 = montageCard.A01().iterator();
            C24750yX.A0C(it3);
            while (true) {
                if (it3.hasNext()) {
                    Attachment attachment = (Attachment) it3.next();
                    c64m.A00.A00.get();
                    C24750yX.A0F(attachment);
                    if (C82903su.A01(attachment)) {
                        break;
                    }
                } else {
                    ImmutableList immutableListA02 = montageCard.A02();
                    C24750yX.A0C(immutableListA02);
                    if (!(immutableListA02 instanceof Collection) || !immutableListA02.isEmpty()) {
                        Iterator<E> it4 = immutableListA02.iterator();
                        while (it4.hasNext()) {
                            MediaResource mediaResource = (MediaResource) it4.next();
                            C24750yX.A0F(mediaResource);
                            if (C183888l0.A02(mediaResource)) {
                            }
                        }
                    }
                }
            }
            if (MediaPrefetchRequestSource.A00(num)) {
            }
        }
        VideoAttachmentData videoAttachmentDataA00 = ((C64M) c0m4.get()).A00(fbUserSession, montageCard);
        if (videoAttachmentDataA00 != null) {
            if (!MediaPrefetchRequestSource.A00(num)) {
                C2AD c2ad2 = (C2AD) C1C7.A04(fbUserSession, 68065);
                C24750yX.A0G(num, 0);
                if (C2AD.A00(c2ad2, C0RG.A00, num)) {
                    A03(videoAttachmentDataA00.A0F, callerContext, c123085qr, montageCard, num, z);
                }
            }
        }
        C139266fc c139266fc = (C139266fc) C1C7.A04(fbUserSession, 66663);
        String str2 = montageCard.A0L;
        if (!AbstractC29281Ij.A0A(str2) && c139266fc.A02(str2) == null && MediaPrefetchRequestSource.A00(num)) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("fetchStickersParams", new FetchStickersParams(C0RG.A01, new ArrayList(Arrays.asList(str2))));
            C1E6.A0E(new AbstractC45222La6() { // from class: X.8yr
                @Override // p000X.C45I
                public /* bridge */ /* synthetic */ void A02(Object obj) {
                    Integer num3;
                    MontageCard montageCard2;
                    Uri uriA04;
                    C4GG it5 = ((FetchStickersResult) ((OperationResult) obj).A09()).A00.iterator();
                    while (it5.hasNext()) {
                        Sticker sticker = (Sticker) it5.next();
                        C123085qr c123085qr2 = c123085qr;
                        C0M4 c0m42 = c123085qr2.A0C;
                        if (((C139276fd) c0m42.get()).A04(sticker) != null) {
                            num3 = num;
                            montageCard2 = montageCard;
                            uriA04 = ((C139276fd) c0m42.get()).A04(sticker);
                        } else if (((C139276fd) c0m42.get()).A0A(sticker) != null) {
                            num3 = num;
                            montageCard2 = montageCard;
                            uriA04 = ((C139276fd) c0m42.get()).A0A(sticker);
                        }
                        C123085qr.A03(uriA04, callerContext, c123085qr2, montageCard2, num3, z);
                    }
                }

                @Override // p000X.AbstractC30612EWe
                public void A05(ServiceException serviceException) {
                    C18960nH.A05(C123085qr.class, "Error prefetching stickers.", serviceException);
                }
            }, C1ER.A00(C1EO.A01(bundle, fbUserSession, callerContext, (BlueServiceOperationFactory) c123085qr.A01.get(), "fetch_stickers", 0, 1875515973), true), (Executor) c123085qr.A09.get());
        }
        final VideoAttachmentData videoAttachmentDataA002 = ((C64M) c0m4.get()).A00(fbUserSession, montageCard);
        if (videoAttachmentDataA002 != null) {
            if (!MediaPrefetchRequestSource.A00(num)) {
                C2AD c2ad3 = (C2AD) C1C7.A04(fbUserSession, 68065);
                C24750yX.A0G(num, 0);
                if (!C2AD.A00(c2ad3, C0RG.A00, num)) {
                    return;
                }
            }
            ((Executor) c123085qr.A09.get()).execute(new Runnable() { // from class: X.6fg
                public static final String __redex_internal_original_name = "MediaPrefetchHandler$5";

                /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws IOException {
                    boolean z2;
                    boolean z3;
                    String str3;
                    ImmutableMap immutableMap;
                    C123085qr c123085qr2 = c123085qr;
                    long jNow = ((InterfaceC17960lN) c123085qr2.A02.get()).now();
                    if (jNow - C123085qr.A0J > 90000) {
                        C0M4 c0m42 = c123085qr2.A03;
                        if (((FbVpsController) c0m42.get()).A0L()) {
                            c0m42.get();
                            C123085qr.A0J = jNow;
                        }
                    }
                    VideoAttachmentData videoAttachmentData = videoAttachmentDataA002;
                    VideoDataSource videoDataSourceA00 = videoAttachmentData.A00();
                    if (videoDataSourceA00 == null || C0CP.A03(videoDataSourceA00.A07)) {
                        return;
                    }
                    String str4 = videoAttachmentData.A0K;
                    C0M4 c0m43 = c123085qr2.A0E;
                    C139336fj c139336fj = (C139336fj) c0m43.get();
                    FbUserSession fbUserSession2 = fbUserSession;
                    if (c139336fj.A03(fbUserSession2, str4) == null) {
                        MontageCard montageCard2 = montageCard;
                        ImmutableList immutableListA012 = montageCard2.A0B;
                        if (immutableListA012 == null) {
                            immutableListA012 = montageCard2.A01();
                        }
                        Attachment attachment2 = (Attachment) AbstractC53412Zr.A09(immutableListA012, null);
                        if (attachment2 != null && (immutableMap = attachment2.A09) != null && immutableMap.containsKey("dash_manifest")) {
                            C45V c45vA00 = C4NU.A00(videoDataSourceA00);
                            c45vA00.A07 = (String) immutableMap.get("dash_manifest");
                            videoDataSourceA00 = new VideoDataSource(c45vA00);
                        }
                        String str5 = videoDataSourceA00.A0B;
                        if (str5 != null) {
                            ((C139336fj) c0m43.get()).A07(fbUserSession2, new XMACacheData(str5, String.valueOf(videoDataSourceA00.A07)), str4);
                        }
                    }
                    XMACacheData xMACacheDataA03 = ((C139336fj) c0m43.get()).A03(fbUserSession2, str4);
                    String str6 = videoDataSourceA00.A0B;
                    boolean z4 = false;
                    if (str6 != null) {
                        z2 = C123085qr.A09(videoDataSourceA00);
                    }
                    if (xMACacheDataA03 == null || xMACacheDataA03.dashManifest == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                        if (C123085qr.A08(c123085qr2, xMACacheDataA03)) {
                        }
                    }
                    C0M4 c0m44 = c123085qr2.A0D;
                    c0m44.get();
                    C28061Ce c28061Ce = C111485Kq.A02;
                    ((C111485Kq) c0m44.get()).A02(str4, ((C6GH) c123085qr2.A08.get()).A07(montageCard));
                    if (z2) {
                        if (z3) {
                            Uri uri = videoDataSourceA00.A07;
                            boolean zA02 = C0CU.A02(uri);
                            if (xMACacheDataA03 != null && xMACacheDataA03.progressiveUrl != null && !C123085qr.A08(c123085qr2, xMACacheDataA03)) {
                                z4 = true;
                            }
                            if (zA02) {
                                if (!z4 || (str3 = xMACacheDataA03.progressiveUrl) == null) {
                                    return;
                                } else {
                                    uri = Uri.parse(str3);
                                }
                            }
                            if (uri != null) {
                                C123085qr.A02(uri, fbUserSession2, c123085qr2, num, str4, null, true);
                                return;
                            }
                            return;
                        }
                        str6 = xMACacheDataA03.dashManifest;
                    }
                    if (str6 != null) {
                        C123085qr.A02(Uri.EMPTY, fbUserSession2, c123085qr2, num, str4, str6, true);
                    }
                }
            });
        }
    }

    public static boolean A06(Uri uri) {
        String host;
        if (uri != null) {
            return (C0CU.A04(uri) || (C0CU.A05(uri) && (host = uri.getHost()) != null && C18O.A1V(host, C0CU.A03))) && uri.getQueryParameter("oe") != null;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean A07(FbUserSession fbUserSession, String str) {
        boolean zA1U;
        C7Sh c7Sh = (C7Sh) C1C7.A02(this.A0G, fbUserSession, 163916);
        synchronized (c7Sh) {
            C24750yX.A0G(str, 0);
            Map map = c7Sh.A08;
            if (map.containsKey(str)) {
                Object obj = map.get(str);
                C24750yX.A0F(obj);
                zA1U = AnonymousClass001.A1U(obj);
            } else {
                zA1U = true;
                if (!C24750yX.areEqual(((FbUserSessionImpl) c7Sh.A01).A00, str)) {
                    double dAkJ = ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(((C51432Pj) C273418w.A0D(c7Sh.A05)).A01)).AkJ(37155169372733532L);
                    if (dAkJ <= 1.0d) {
                        if (dAkJ >= 0.0d) {
                            C36241hQ c36241hQ = (C36241hQ) C273418w.A0D(c7Sh.A06);
                            EnumC36231hP enumC36231hP = EnumC36231hP.A0N;
                            if (((C36601i2) c36241hQ.A01.get(enumC36231hP)) == null && C273418w.A00(c7Sh.A03) - c7Sh.A00 > 60000) {
                                if (C273418w.A07(c7Sh.A02).A0A()) {
                                    C18960nH.A0G(c7Sh.A07, "Trying to prefetch on UI thread");
                                } else {
                                    C61652qu c61652quA00 = ((C36621i4) C273418w.A0D(c7Sh.A04)).A00(enumC36231hP);
                                    String str2 = c61652quA00.A01;
                                    ImmutableList immutableList = (ImmutableList) c61652quA00.A00;
                                    C36241hQ c36241hQ2 = (C36241hQ) C273418w.A0D(c7Sh.A06);
                                    C36601i2 c36601i2 = new C36601i2(enumC36231hP, immutableList, str2);
                                    c36241hQ2.A01.put(c36601i2.A00, c36601i2);
                                    c7Sh.A00 = C273418w.A00(c7Sh.A03);
                                }
                            }
                            C36601i2 c36601i22 = (C36601i2) ((C36241hQ) C273418w.A0D(c7Sh.A06)).A01.get(enumC36231hP);
                            if (c36601i22 != null) {
                                ImmutableList immutableList2 = c36601i22.A01;
                                if (immutableList2.size() != 0) {
                                    int iCeil = (int) Math.ceil(immutableList2.size() * dAkJ);
                                    for (int i = 0; i < iCeil; i++) {
                                        if (C24750yX.areEqual(((C38261l9) immutableList2.get(i)).A04, str)) {
                                            C18N.A1O(str, true, map);
                                        }
                                    }
                                    C18N.A1O(str, false, map);
                                }
                            }
                        }
                        return false;
                    }
                }
            }
            return zA1U;
        }
    }

    public static boolean A08(C123085qr c123085qr, XMACacheData xMACacheData) {
        long jA07 = AbstractC93734aB.A07(C18P.A0D(c123085qr.A02) - xMACacheData.timeStamp);
        if (jA07 <= 86400) {
            return false;
        }
        if (jA07 >= 115200) {
            return true;
        }
        String str = xMACacheData.progressiveUrl;
        if (str != null) {
            Uri uri = C0CP.A00;
            if (A06(Uri.parse(str))) {
                String str2 = xMACacheData.progressiveUrl;
                return C0CU.A02(str2 != null ? Uri.parse(str2) : null);
            }
        }
        String str3 = xMACacheData.dashManifest;
        if (str3 != null) {
            return C157987b0.A01(str3);
        }
        return false;
    }

    public static boolean A09(VideoDataSource videoDataSource) {
        Uri uri = videoDataSource.A07;
        if (uri != null && A06(uri)) {
            return C0CU.A02(uri);
        }
        String str = videoDataSource.A0B;
        if (str != null) {
            return C157987b0.A01(str);
        }
        return false;
    }

    public void A0A(Uri uri, FbUserSession fbUserSession, EnumC139346fk enumC139346fk, String str, String str2) {
        C139356fl c139356fl = (C139356fl) this.A0I.get();
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(uri, 2);
        C24750yX.A0G(enumC139346fk, 5);
        c139356fl.A00(uri, fbUserSession, null, enumC139346fk, str, str2);
    }

    public void A0B(FbUserSession fbUserSession, Message message, Integer num, boolean z, boolean z2) {
        C118265hN c118265hNBG0;
        C0M4 c0m4 = this.A00;
        VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) c0m4.get()).A0C(message);
        if (videoAttachmentDataA0C == null) {
            C83343tv c83343tv = (C83343tv) c0m4.get();
            InterfaceC22304AjR interfaceC22304AjR = message.A09;
            if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || c118265hNBG0.AyI() == null || !c118265hNBG0.BGY().contains(C6GL.A1N) || (videoAttachmentDataA0C = C83343tv.A03(c83343tv, message)) == null) {
                return;
            }
        }
        if (A0D(fbUserSession, message, num)) {
            ((Executor) this.A09.get()).execute(new EM8(fbUserSession, videoAttachmentDataA0C, this, message, num, z, z2));
        }
    }

    public boolean A0C(FbUserSession fbUserSession, CallerContext callerContext, C123105qt c123105qt, Integer num, Integer num2, List list, boolean z, boolean z2) {
        if (!list.isEmpty() && !((C2A6) this.A0B.get()).A03(C0RG.A00)) {
            C2AD c2ad = (C2AD) C1C7.A04(fbUserSession, 68065);
            C24750yX.A0G(num, 0);
            if (C2AD.A00(c2ad, C0RG.A0N, num)) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    A01((Uri) it.next(), fbUserSession, callerContext, c123105qt, this, null, num, num2, false, z, z2);
                }
                return true;
            }
        }
        return false;
    }

    public boolean A0D(FbUserSession fbUserSession, Message message, Integer num) {
        if (MediaPrefetchRequestSource.A00(num)) {
            return true;
        }
        C2A6 c2a6 = (C2A6) this.A0B.get();
        Integer num2 = C0RG.A00;
        if (c2a6.A03(num2) && (message == null || !C2A7.A0B(fbUserSession, message))) {
            return false;
        }
        C2AD c2ad = (C2AD) C1C7.A04(fbUserSession, 68065);
        C24750yX.A0G(num, 0);
        return C2AD.A00(c2ad, num2, num);
    }
}
