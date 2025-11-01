package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gt8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35484Gt8 implements HPS {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    @Override // p000X.HPS
    public Class BH7() {
        return ForwardIntentModel.class;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0249, code lost:
    
        if (r1.isEmpty() != false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x027d, code lost:
    
        if (r2 != null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02ad, code lost:
    
        if (r5 != null) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b0, code lost:
    
        if (r2.contains(p000X.C6GL.A0e) == true) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bd, code lost:
    
        if (r5 != null) goto L145;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b5 A[EXC_TOP_SPLITTER, PHI: r2
      0x01b5: PHI (r2v10 com.facebook.stickers.model.Sticker) = (r2v9 com.facebook.stickers.model.Sticker), (r2v16 com.facebook.stickers.model.Sticker) binds: [B:89:0x01a0, B:91:0x01b3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // p000X.HPS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        ImmutableList immutableListBuild;
        Uri uri;
        C5VO c5vo;
        InterfaceC36310HNl c21237ADs;
        Uri uri2;
        C5VS c5vsA00;
        C5VO c5vo2;
        Uri uri3;
        Share share;
        String str;
        ImmutableList immutableListBGY;
        C119085j7 c119085j7A0x;
        String strA15;
        ImmutableList immutableListBGY2;
        ForwardIntentModel forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(forwardIntentModel, 0);
        Message message = forwardIntentModel.A00;
        int iOrdinal = C82883ss.A00((C82883ss) C273418w.A0D(this.A05), message).ordinal();
        if (iOrdinal == 6) {
            ImmutableList immutableListA0E = ((C83343tv) C273418w.A0D(this.A02)).A0E(message);
            C24750yX.A0C(immutableListA0E);
            if (!immutableListA0E.isEmpty()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(immutableListA0E);
                while (c4ggA0e.hasNext()) {
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c4ggA0e.next();
                    C24750yX.A0F(imageAttachmentData);
                    C24750yX.A0G(imageAttachmentData, 0);
                    MediaResource mediaResource = imageAttachmentData.A09;
                    if (mediaResource != null) {
                        uri = (mediaResource.A0R == C5VO.A03 && "video/mp4".equalsIgnoreCase(mediaResource.A0y)) ? mediaResource.A0F : mediaResource.A0G;
                    } else {
                        ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A05;
                        if (imageAttachmentUris == null || (uri = imageAttachmentUris.A04) == null || imageAttachmentData.A07 == C8VT.MP4) {
                            ImageAttachmentUris imageAttachmentUris2 = imageAttachmentData.A06;
                            if (imageAttachmentUris2 != null) {
                                uri = imageAttachmentUris2.A04;
                            }
                        }
                    }
                    if (uri != null) {
                        C5VS c5vsA002 = C5VS.A00();
                        c5vsA002.A0G = uri;
                        if (mediaResource == null || (c5vo = mediaResource.A0R) == null) {
                            c5vo = C5VO.A0G;
                        }
                        c5vsA002.A0R = c5vo;
                        ECG.A1O(c5vsA002, builder);
                    }
                }
                immutableListBuild = builder.build();
            }
            return new C34320GIa(C0RG.A00, ECF.A1I("No support message type when loading fallback preview"));
        }
        if (iOrdinal == 8) {
            VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) C273418w.A0D(this.A02)).A0C(message);
            if (videoAttachmentDataA0C != null && (uri2 = videoAttachmentDataA0C.A0F) != null) {
                c5vsA00 = C5VS.A00();
                c5vsA00.A0G = uri2;
                c5vsA00.A08 = videoAttachmentDataA0C.A04;
                c5vo2 = C5VO.A0I;
                c5vsA00.A0R = c5vo2;
                immutableListBuild = ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vsA00));
            }
            return new C34320GIa(C0RG.A00, ECF.A1I("No support message type when loading fallback preview"));
        }
        if (iOrdinal == 5) {
            String str2 = message.A1w;
            Sticker stickerA02 = null;
            if (str2 != null) {
                stickerA02 = ((C139266fc) AbstractC29061Hl.A04(this.A00, this.A01, 66663)).A02(str2);
                if (stickerA02 == null) {
                    try {
                        stickerA02 = (Sticker) ((C143066mV) C273418w.A0D(this.A03)).A01(this.A01, str2).get();
                    } catch (Exception unused) {
                    }
                }
                C35448GsS c35448GsS = new C35448GsS();
                c35448GsS.A00 = stickerA02;
                c21237ADs = c35448GsS;
            }
            return new C34320GIa(c21237ADs);
        }
        if (iOrdinal == 7) {
            AudioAttachmentData audioAttachmentDataA0A = ((C83343tv) C273418w.A0D(this.A02)).A0A(message, null);
            if (audioAttachmentDataA0A != null && (uri3 = audioAttachmentDataA0A.A01) != null) {
                c5vsA00 = C5VS.A00();
                c5vsA00.A0G = uri3;
                c5vsA00.A08 = audioAttachmentDataA0A.A00;
                c5vo2 = C5VO.A04;
                c5vsA00.A0R = c5vo2;
                immutableListBuild = ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vsA00));
            }
        } else if (iOrdinal == 10) {
            C32672FVh c32672FVh = (C32672FVh) C273418w.A0D(this.A06);
            C24750yX.A0G(this.A01, 0);
            InterfaceC22304AjR interfaceC22304AjR = message.A09;
            if (interfaceC22304AjR != null) {
                C273418w.A0G(c32672FVh.A01);
                if (GE0.A00(interfaceC22304AjR)) {
                    C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
                    if (c118265hNBG0 != null) {
                        C118275hO c118275hOA0y = c118265hNBG0.A0y();
                        Uri uriA04 = null;
                        if (c118275hOA0y != null && c118275hOA0y.A0t(243764420) != null) {
                            try {
                                String strA0t = c118275hOA0y.A0t(243764420);
                                C24750yX.A0F(strA0t);
                                uriA04 = C0C4.A04(strA0t);
                            } catch (SecurityException e) {
                                C18960nH.A0H("XMAToPreviewModelMapper", "Can't parse XMA's fav icon uri", e);
                            }
                        }
                        c21237ADs = new C21236ADr(uriA04, c118265hNBG0.A0i(), c118265hNBG0.A0q(), null);
                    }
                } else {
                    C273418w.A0G(c32672FVh.A01);
                    C118265hN c118265hNBG02 = interfaceC22304AjR.BG0();
                    if (c118265hNBG02 == null || (immutableListBGY2 = c118265hNBG02.BGY()) == null || !immutableListBGY2.contains(C6GL.A1B)) {
                        C273418w.A0G(c32672FVh.A01);
                        if (c118265hNBG02 == null || (immutableListBGY = c118265hNBG02.BGY()) == null || !immutableListBGY.contains(C6GL.A1G)) {
                            C273418w.A0G(c32672FVh.A01);
                            if (c118265hNBG02 != null) {
                                ImmutableList immutableListBGY3 = c118265hNBG02.BGY();
                                if (immutableListBGY3 != null) {
                                }
                            }
                            String str3 = forwardIntentModel.A02;
                            if (str3 != null) {
                                if (str3.length() == 0) {
                                }
                            }
                        }
                    }
                    try {
                        C138736ef c138736efAyI = c118265hNBG02.AyI();
                        Uri uriA042 = null;
                        if (c138736efAyI != null && (c119085j7A0x = c138736efAyI.A0x()) != null && (strA15 = AbstractC165607oQ.A15(c119085j7A0x)) != null) {
                            try {
                                uriA042 = C0C4.A04(strA15);
                            } catch (SecurityException unused2) {
                                C18960nH.A0E("XMAToPreviewModelMapper", "Can't parse XMA's image uri");
                            }
                        }
                        HT4 ht4A0J = C18N.A0J(c118265hNBG02, C58462jc.class, 281035123, 229578494);
                        String strA0q = ht4A0J == null ? c118265hNBG02.A0q() : ht4A0J.A0k();
                        String strA0i = c118265hNBG02.A0i();
                        C183048jR c183048jRA0x = c118265hNBG02.A0x();
                        String strA0k = c183048jRA0x == null ? null : c183048jRA0x.A0k();
                        HT4 ht4A0J2 = C18N.A0J(c118265hNBG02, C138726ee.class, -896505829, -389312696);
                        c21237ADs = new C21237ADs(uriA042, strA0k, "FALLBACK_XMA_PREVIEW_ID", ht4A0J2 == null ? null : ht4A0J2.A0k(), strA0i, strA0q);
                    } catch (IllegalArgumentException unused3) {
                        C18960nH.A0E("XMAToPreviewModelMapper", "Can't construct XMA data model");
                    }
                }
            }
            ImmutableList immutableList = message.A19;
            if (immutableList != null && !immutableList.isEmpty() && (share = (Share) immutableList.get(0)) != null && (str = share.A0C) != null && str.length() != 0) {
                C273418w.A0G(this.A04);
                Context context = this.A00;
                FbUserSession fbUserSession = this.A01;
                C18P.A1I(context, fbUserSession);
                C35494GtJ c35494GtJ = new C35494GtJ();
                c35494GtJ.A00 = context;
                c35494GtJ.A01 = fbUserSession;
                c35494GtJ.A02 = C273518x.A00(99306);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c21237ADs = c35494GtJ.Bdp(new LinkShareIntentModel(forwardIntentModel.A01, forwardIntentModel.BDW(), str)).A00;
            }
        }
        return new C34320GIa(C0RG.A00, ECF.A1I("No support message type when loading fallback preview"));
        C35446GsQ c35446GsQ = new C35446GsQ();
        c35446GsQ.A00 = immutableListBuild;
        c21237ADs = c35446GsQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C34320GIa(c21237ADs);
    }
}
