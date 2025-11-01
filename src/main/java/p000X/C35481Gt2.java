package p000X;

import android.net.Uri;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Gt2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35481Gt2 implements HQH {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C83343tv A05;
    public C82883ss A06;
    public static final C273418w A08 = AbstractC165607oQ.A0O();
    public static final C0M4 A07 = AbstractC93734aB.A0b();

    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ImmutableList A00(FbUserSession fbUserSession, ThreadKey threadKey, ForwardIntentModel forwardIntentModel, String str, boolean z, boolean z2) {
        C5QF c5qfA02;
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        Message message = forwardIntentModel.A00;
        if (A01(message)) {
            A6P a6p = (A6P) C273418w.A0D(this.A03);
            ImmutableList.Builder builder3 = ImmutableList.builder();
            GroupedMessageForwardMetadata groupedMessageForwardMetadata = message.A0q;
            List list = groupedMessageForwardMetadata.A01;
            List list2 = groupedMessageForwardMetadata.A02;
            int i = 0;
            while (true) {
                ImmutableList immutableList = message.A18;
                if (i >= immutableList.size()) {
                    break;
                }
                String strA0z = ECI.A0z(a6p);
                C5QF c5qfA022 = A6P.A02(fbUserSession, message, threadKey, a6p, strA0z, str, A6P.A08(threadKey, ImmutableList.m411of((Object) immutableList.get(i)), strA0z));
                c5qfA022.A1b = C18N.A0w(list, i);
                c5qfA022.A05 = ECI.A08(list2, i);
                ECH.A1N(c5qfA022, builder3);
                i++;
            }
            ECG.A1P(builder3, builder2);
        } else {
            ThreadKey threadKey2 = message.A0V;
            if (threadKey2 == null) {
                A6P a6p2 = (A6P) C273418w.A0D(this.A03);
                String strA0z2 = ECI.A0z(a6p2);
                c5qfA02 = A6P.A02(fbUserSession, message, threadKey, a6p2, strA0z2, str, A6P.A08(threadKey, message.A18, strA0z2));
                ECH.A1N(c5qfA02, builder2);
            } else {
                Object obj = message.A09;
                if (C24750yX.areEqual(obj != null ? ((HT4) obj).A0m() : null, "XMAV2")) {
                    AbstractC165617oR.A19(this.A01, fbUserSession, 0);
                    boolean zA15 = threadKey2.A15();
                    if (zA15 || threadKey.A15() || !C18N.A1X(C1CO.A08(), 36325351627249963L)) {
                        C273418w.A0G(this.A01);
                        if (!zA15 || !C18N.A1X(C1CO.A08(), 36325351627446573L)) {
                            A6P a6p3 = (A6P) C273418w.A0D(this.A03);
                            String strA13 = AbstractC93734aB.A13(message);
                            AiForwardedMetadata aiForwardedMetadata = message.A0m;
                            c5qfA02 = ECH.A0L(fbUserSession, threadKey, a6p3, ECI.A0z(a6p3));
                            C5QF.A00(c5qfA02, strA13);
                            c5qfA02.A0m = aiForwardedMetadata;
                        }
                        ECH.A1N(c5qfA02, builder2);
                    }
                }
            }
        }
        builder.addAll(C1C4.A01(builder2));
        if (z2 && str != null && str.length() != 0 && !z) {
            builder.add((Object) ((A6P) C273418w.A0D(this.A03)).A0J(fbUserSession, threadKey, str));
        }
        return C1C4.A01(builder);
    }

    public static final boolean A01(Message message) {
        GroupedMessageForwardMetadata groupedMessageForwardMetadata;
        List list;
        ImmutableList immutableList = message.A18;
        return (immutableList == null || immutableList.size() <= 1 || (groupedMessageForwardMetadata = message.A0q) == null || (list = groupedMessageForwardMetadata.A01) == null || groupedMessageForwardMetadata.A02 == null || list.size() != immutableList.size()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e1  */
    @Override // p000X.HQH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        Object objA0p;
        C5VS c5vsA00;
        AudioData audioData;
        AudioData audioData2;
        Uri uriBuild;
        VideoData videoData;
        VideoData videoData2;
        Uri uri;
        String path;
        Message messageA0E;
        ImmutableList immutableListA14;
        String strA13;
        ForwardIntentModel forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel;
        boolean zA0Q = C24750yX.A0Q(0, threadKey, forwardIntentModel);
        ImmutableList.Builder builder = ImmutableList.builder();
        FbUserSession fbUserSession = this.A00;
        ImmutableList.Builder builder2 = ImmutableList.builder();
        Message message = forwardIntentModel.A00;
        ThreadKey threadKey2 = message.A0V;
        if (threadKey2 == null || threadKey2.A15() != zA0Q) {
            C83343tv c83343tv = this.A05;
            ImmutableList immutableListA0E = c83343tv.A0E(message);
            C24750yX.A0C(immutableListA0E);
            FbUserSession fbUserSession2 = this.A00;
            VideoAttachmentData videoAttachmentDataA0C = c83343tv.A0C(message);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            if (immutableListA0E.isEmpty()) {
                if (videoAttachmentDataA0C != null) {
                    C24750yX.A0G(fbUserSession2, 0);
                    c5vsA00 = new C5VS();
                    VideoDataSource videoDataSourceA00 = videoAttachmentDataA0C.A00();
                    Integer numA01 = null;
                    if (videoDataSourceA00 != null) {
                        uriBuild = videoDataSourceA00.A07;
                        if (uriBuild != null && (numA01 = GGQ.A01(uriBuild)) == null && C18N.A1X(C1CO.A03(), 72340915850582168L)) {
                            uriBuild = uriBuild.buildUpon().scheme("file").build();
                            numA01 = C0RG.A01;
                        }
                    } else {
                        uriBuild = null;
                    }
                    if (uriBuild == null || C0RG.A01 != numA01 || (path = uriBuild.getPath()) == null || !AnonymousClass001.A1V(path)) {
                        if (C0RG.A00 != numA01) {
                            Attachment attachment = (Attachment) ECF.A1C(message.A10);
                            if (attachment == null || (videoData = attachment.A08) == null || (uriBuild = videoData.A0B) == null) {
                                uriBuild = Uri.EMPTY;
                                C273418w.A06(A08).DBI("ForwardMessageCreator", "message attachments is empty - video playable uri");
                            }
                        } else if (uriBuild == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    }
                    if (videoDataSourceA00 != null) {
                        Uri uri2 = videoAttachmentDataA0C.A0F;
                        if (uri2 == null) {
                            Attachment attachment2 = (Attachment) ECF.A1C(message.A10);
                            if (attachment2 == null || (videoData2 = attachment2.A08) == null || (uri2 = videoData2.A0C) == null) {
                                uri2 = Uri.EMPTY;
                                C273418w.A06(A08).DBI("ForwardMessageCreator", "message attachments is empty - video thumbnail uri");
                            }
                            c5vsA00.A0F = uri2;
                        } else if (C0RG.A01 != GGQ.A00(uri2) || (uri = videoDataSourceA00.A07) == null) {
                            if (C0RG.A00 != GGQ.A00(uri2)) {
                            }
                            c5vsA00.A0F = uri2;
                        } else {
                            String path2 = uri.getPath();
                            if (path2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (!AnonymousClass001.A1V(path2)) {
                            }
                            c5vsA00.A0F = uri2;
                        }
                        C24750yX.A0C(immutableListA14);
                        builder.addAll(immutableListA14);
                        if (str != null && str.length() != 0 && ((strA13 = AbstractC93734aB.A13(message)) == null || strA13.length() <= 0 || message.A09 != null || !message.A10.isEmpty())) {
                            builder.add((Object) ((A6P) C273418w.A0D(this.A03)).A0J(fbUserSession, threadKey, str));
                        }
                        return C1C4.A01(builder);
                    }
                    c5vsA00.A03(uriBuild);
                    c5vsA00.A07(C5VO.A0I);
                    c5vsA00.A08 = videoAttachmentDataA0C.A04;
                    c5vsA00.A0x = videoAttachmentDataA0C.A0L;
                    c5vsA00.A00 = videoAttachmentDataA0C.A08;
                    c5vsA00.A04 = videoAttachmentDataA0C.A0C;
                } else {
                    if (C82883ss.A00(this.A06, message) == C4DA.AUDIO_CLIP) {
                        ImmutableList immutableList = message.A18;
                        if (AbstractC165607oQ.A1a(immutableList) && AbstractC165607oQ.A1a(message.A10)) {
                            throw AnonymousClass001.A0L("Cannot find attachment as part of Audio Message");
                        }
                        MediaResource mediaResource = (MediaResource) ECF.A1C(immutableList);
                        Uri uri3 = mediaResource != null ? mediaResource.A0G : null;
                        MediaResource mediaResource2 = (MediaResource) AbstractC12100Xa.A0V(immutableList);
                        Long lValueOf = mediaResource2 != null ? Long.valueOf(mediaResource2.A08) : null;
                        MediaResource mediaResource3 = (MediaResource) AbstractC12100Xa.A0V(immutableList);
                        String str2 = mediaResource3 != null ? mediaResource3.A0y : null;
                        ImmutableList immutableList2 = message.A10;
                        Attachment attachment3 = (Attachment) ECF.A1C(immutableList2);
                        Uri uri4 = (attachment3 == null || (audioData2 = attachment3.A05) == null) ? null : audioData2.A02;
                        Attachment attachment4 = (Attachment) AbstractC12100Xa.A0V(immutableList2);
                        Long lA0l = (attachment4 == null || (audioData = attachment4.A05) == null) ? null : C18N.A0l(audioData.A00);
                        Attachment attachment5 = (Attachment) AbstractC12100Xa.A0V(immutableList2);
                        String str3 = attachment5 != null ? attachment5.A0N : null;
                        if (uri3 == null || uri3.getScheme() == null) {
                            str2 = str3;
                            uri3 = uri4;
                            lValueOf = lA0l;
                            c5vsA00 = C5VS.A00();
                            c5vsA00.A08 = AbstractC93754aD.A0A(lValueOf);
                            if (uri3 == null) {
                                uri3 = Uri.EMPTY;
                            }
                            C24750yX.A0F(uri3);
                            c5vsA00.A03(uri3);
                            c5vsA00.A07(C5VO.A04);
                            c5vsA00.A0x = str2;
                        } else {
                            Integer numA00 = GGQ.A00(uri3);
                            if (C0RG.A01 != numA00) {
                                if (C0RG.A00 != numA00) {
                                }
                                c5vsA00 = C5VS.A00();
                                c5vsA00.A08 = AbstractC93754aD.A0A(lValueOf);
                                if (uri3 == null) {
                                }
                                C24750yX.A0F(uri3);
                                c5vsA00.A03(uri3);
                                c5vsA00.A07(C5VO.A04);
                                c5vsA00.A0x = str2;
                            } else {
                                String path3 = uri3.getPath();
                                if (path3 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if (!AnonymousClass001.A1V(path3)) {
                                }
                                c5vsA00 = C5VS.A00();
                                c5vsA00.A08 = AbstractC93754aD.A0A(lValueOf);
                                if (uri3 == null) {
                                }
                                C24750yX.A0F(uri3);
                                c5vsA00.A03(uri3);
                                c5vsA00.A07(C5VO.A04);
                                c5vsA00.A0x = str2;
                            }
                        }
                        C24750yX.A0C(immutableListA14);
                        builder.addAll(immutableListA14);
                        if (str != null) {
                            builder.add((Object) ((A6P) C273418w.A0D(this.A03)).A0J(fbUserSession, threadKey, str));
                        }
                        return C1C4.A01(builder);
                    }
                    ImmutableList immutableList3 = message.A18;
                    if (!immutableList3.isEmpty()) {
                        objA0p = immutableList3.get(0);
                        builderA0x.add(objA0p);
                    }
                }
                objA0p = AbstractC93734aB.A0p(c5vsA00);
                builderA0x.add(objA0p);
            } else {
                C4GG c4ggA0e = C18N.A0e(immutableListA0E);
                while (c4ggA0e.hasNext()) {
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c4ggA0e.next();
                    C24750yX.A0F(imageAttachmentData);
                    C5VS c5vs = new C5VS();
                    ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A06;
                    Uri uri5 = imageAttachmentUris.A02;
                    C24750yX.A0B(uri5);
                    c5vs.A0G = uri5;
                    c5vs.A0F = imageAttachmentUris.A01;
                    c5vs.A02();
                    c5vs.A0x = imageAttachmentData.A0D;
                    c5vs.A04 = imageAttachmentData.A03;
                    c5vs.A00 = imageAttachmentData.A02;
                    ECG.A1O(c5vs, builderA0x);
                }
            }
            messageA0E = ((A6P) C273418w.A0D(this.A03)).A0E(fbUserSession, message, threadKey, C1C4.A01(builderA0x));
        } else {
            boolean zA01 = A01(message);
            A6P a6p = (A6P) C273418w.A0D(this.A03);
            if (zA01) {
                ImmutableList immutableList4 = message.A18;
                boolean zA1X = C18N.A1X(C18N.A0N(A07), 36321803982882984L);
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                GroupedMessageForwardMetadata groupedMessageForwardMetadata = message.A0q;
                if (groupedMessageForwardMetadata != null) {
                    List list = groupedMessageForwardMetadata.A01;
                    List list2 = groupedMessageForwardMetadata.A02;
                    if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
                        for (int i = 0; i < immutableList4.size(); i++) {
                            C5QF c5qfA01 = A6P.A01(fbUserSession, message, threadKey, a6p);
                            c5qfA01.A1S = (Long) list2.get(i);
                            c5qfA01.A0D(C18N.A0w(list, i));
                            c5qfA01.A0H(A6P.A09(ECI.A0z(a6p), ImmutableList.m411of((Object) immutableList4.get(i))));
                            if (zA1X) {
                                c5qfA01.A0q = groupedMessageForwardMetadata;
                            }
                            ECH.A1N(c5qfA01, builderA0x2);
                        }
                    }
                }
                immutableListA14 = builderA0x2.build();
                C24750yX.A0C(immutableListA14);
                builder.addAll(immutableListA14);
                if (str != null) {
                }
                return C1C4.A01(builder);
            }
            messageA0E = a6p.A0E(fbUserSession, message, threadKey, message.A18);
        }
        immutableListA14 = ECF.A14(builder2, messageA0E);
        C24750yX.A0C(immutableListA14);
        builder.addAll(immutableListA14);
        if (str != null) {
        }
        return C1C4.A01(builder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    @Override // p000X.HQH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ ImmutableList AL8(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        boolean z;
        boolean zA00;
        Message messageA0g;
        Message messageA0J;
        int iOrdinal;
        ImmutableList immutableListM411of;
        String str2 = str;
        ForwardIntentModel forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel;
        ?? A0Q = C24750yX.A0Q(0, threadKey, forwardIntentModel);
        FbUserSession fbUserSession = this.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        C82883ss c82883ss = this.A06;
        Message message = forwardIntentModel.A00;
        C4DA c4daA00 = C82883ss.A00(c82883ss, message);
        C24750yX.A0C(c4daA00);
        String strA13 = AbstractC93734aB.A13(message);
        if (strA13 == null || strA13.length() <= 0 || message.A09 != null) {
            z = false;
        } else {
            z = true;
            if (!message.A10.isEmpty()) {
            }
        }
        if (strA13 == null || strA13.length() == 0) {
            zA00 = false;
        } else {
            Spannable spannableA05 = ECH.A05(strA13);
            C273418w.A0G(this.A02);
            zA00 = C8Vw.A00(spannableA05, null, null, null, A0Q == true ? 1 : 0);
        }
        boolean z2 = false;
        boolean zA1W = C18O.A1W(c4daA00, C4DA.AUDIO_CLIP);
        C4DA c4da = C4DA.PHOTOS;
        if (c4daA00 == c4da && message.A18.size() > A0Q) {
            z2 = true;
        }
        ThreadKey threadKey2 = message.A0V;
        if (!threadKey.A13() || c4daA00 != c4da || threadKey2 == null) {
            if (threadKey.A1Q() && message.A1f != null) {
                ImmutableList immutableList = message.A10;
                if (immutableList.size() > A0Q) {
                    A6P a6p = (A6P) C273418w.A0D(this.A03);
                    if (immutableList.size() > A0Q) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        int size = immutableList.size();
                        for (int i = 0; i < size; i++) {
                            Attachment attachmentA0j = ECF.A0j(immutableList, i);
                            C5QF c5qfA0C = a6p.A0C(fbUserSession, message, a6p.A09.A00(fbUserSession));
                            c5qfA0C.A1a = attachmentA0j.A0H;
                            c5qfA0C.A0F(ImmutableList.m410of());
                            ECH.A1N(c5qfA0C, builderA0x);
                        }
                        immutableListM411of = builderA0x.build();
                    } else {
                        immutableListM411of = ImmutableList.m411of((Object) A6P.A06(fbUserSession, message, a6p.A09.A00(fbUserSession), a6p));
                    }
                    builder.addAll(immutableListM411of);
                }
            }
            if (threadKey.A1T() && threadKey2 != null && (threadKey2.A15() || ((((C41201r9) C273418w.A0D(this.A04)).A07(threadKey2) || threadKey2.A16()) && !zA1W && !z2))) {
                return A00(fbUserSession, threadKey, forwardIntentModel, str2, z, A0Q);
            }
            boolean zA0a = ThreadKey.A0a(threadKey);
            builder = ImmutableList.builder();
            A6P a6p2 = (A6P) C273418w.A0D(this.A03);
            if (zA0a) {
                if ((str == null || str2.isEmpty() || !(message.A09 != null || (iOrdinal = C82883ss.A00((C82883ss) a6p2.A04.get(), message).ordinal()) == 6 || iOrdinal == 8 || iOrdinal == 5 || iOrdinal == 7)) && z) {
                    messageA0g = A6P.A06(fbUserSession, message, threadKey, a6p2);
                } else {
                    C5QF c5qfA0C2 = a6p2.A0C(fbUserSession, message, threadKey);
                    C5QF.A00(c5qfA0C2, strA13);
                    c5qfA0C2.A1b = message.A1f;
                    c5qfA0C2.A0T = threadKey2;
                    c5qfA0C2.A1S = Long.valueOf(message.A05);
                    c5qfA0C2.A2J = !zA00;
                    messageA0g = AbstractC93734aB.A0g(c5qfA0C2);
                }
                builder.add((Object) messageA0g);
                if (str != null && str2.length() != 0 && !z) {
                    messageA0J = ((A6P) C273418w.A0D(this.A03)).A0J(fbUserSession, threadKey, str2);
                    builder.add((Object) messageA0J);
                }
            } else {
                if (!z) {
                    C5QF c5qfA0C3 = a6p2.A0C(fbUserSession, message, threadKey);
                    c5qfA0C3.A1b = message.A1f;
                    c5qfA0C3.A0T = threadKey2;
                    c5qfA0C3.A1S = Long.valueOf(message.A05);
                    c5qfA0C3.A2J = !zA00;
                    if (message.A0L != null) {
                        a6p2.A03.get();
                        if (C18N.A1V(C1DO.A0A, C1CO.A0B(fbUserSession, 0), 36312956350765245L)) {
                            c5qfA0C3.A1J = Integer.valueOf(A6P.A00(message, a6p2));
                        }
                    }
                    messageA0g = AbstractC93734aB.A0g(c5qfA0C3);
                }
                builder.add((Object) messageA0g);
                if (str != null) {
                    messageA0J = ((A6P) C273418w.A0D(this.A03)).A0J(fbUserSession, threadKey, str2);
                    builder.add((Object) messageA0J);
                }
            }
        } else if (threadKey2.A15()) {
            immutableListM411of = A00(fbUserSession, threadKey, forwardIntentModel, str2, false, false);
            builder.addAll(immutableListM411of);
        } else {
            if (threadKey2.A1T()) {
                A6P a6p3 = (A6P) C273418w.A0D(this.A03);
                String strA0z = ECI.A0z(a6p3);
                C5QF c5qfA0C4 = a6p3.A0C(fbUserSession, message, threadKey);
                c5qfA0C4.A0H(ImmutableList.copyOf((Collection) A6P.A08(threadKey, message.A18, strA0z)));
                c5qfA0C4.A1q = strA0z;
                c5qfA0C4.A1b = message.A1f;
                c5qfA0C4.A0T = threadKey2;
                c5qfA0C4.A1S = Long.valueOf(message.A05);
                if (str == null || str2.isEmpty()) {
                    str2 = strA13;
                }
                C5QF.A00(c5qfA0C4, str2);
                if (message.A0L != null) {
                    a6p3.A03.get();
                    if (C18N.A1V(C1DO.A0A, C1CO.A0B(fbUserSession, 0), 36312956350765245L)) {
                        c5qfA0C4.A1J = Integer.valueOf(A6P.A00(message, a6p3));
                    }
                }
                messageA0J = AbstractC93734aB.A0g(c5qfA0C4);
            }
            builder.add((Object) messageA0J);
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.HQH
    public Class BH7() {
        return ForwardIntentModel.class;
    }
}
