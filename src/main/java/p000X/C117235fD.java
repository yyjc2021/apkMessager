package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5fD */
/* loaded from: classes4.dex */
public final class C117235fD implements HRG, C4H3, CallerContextable {
    public static final ImmutableSet A0P;
    public static final ImmutableSet A0Q;
    public static final String __redex_internal_original_name = "MediaUploadManagerImpl";
    public C5fG A00;
    public C868442g A01;
    public final FbUserSession A02;
    public final C49Y A03;
    public final C117255fF A04;
    public final C117515fg A05;
    public final C117475fc A06;
    public final InterfaceC50553OYf A07;
    public final C4EB A08;
    public final C0NH A09;
    public final C77713jH A0A;
    public final C02S A0B;
    public final C0M4 A0C = new C271818c(100972);
    public final MessagingPerformanceLogger A0D;
    public final C117415fW A0E;
    public final C117405fV A0F;
    public final C117425fX A0G;
    public final C117495fe A0H;
    public final C117265fH A0I;
    public final C117395fU A0J;
    public final C117455fa A0K;
    public final C2A7 A0L;
    public final C5VN A0M;
    public final Set A0N;
    public final Executor A0O;

    static {
        C5VO c5vo = C5VO.A0G;
        C5VO c5vo2 = C5VO.A0I;
        C5VO c5vo3 = C5VO.A04;
        C5VO c5vo4 = C5VO.A0F;
        C5VO c5vo5 = C5VO.A06;
        C5VO c5vo6 = C5VO.A07;
        C5VO c5vo7 = C5VO.A05;
        C5VO c5vo8 = C5VO.A08;
        C5VO c5vo9 = C5VO.A03;
        C5VO c5vo10 = C5VO.A0B;
        C5VO c5vo11 = C5VO.A0C;
        A0P = ImmutableSet.A07(c5vo, c5vo2, c5vo3, c5vo4, c5vo5, c5vo6, c5vo7, c5vo8, c5vo9, c5vo10, c5vo11, C5VO.A0H, C5VO.A0E);
        A0Q = ImmutableSet.A07(c5vo, c5vo2, c5vo5, c5vo6, c5vo8, c5vo9, c5vo10, c5vo11);
    }

    public C117235fD(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
        C117255fF c117255fF = (C117255fF) C272118f.A01(132625);
        C5VN c5vn = (C5VN) C272118f.A01(49287);
        C2A7 c2a7 = (C2A7) C272118f.A01(16759);
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        Executor executor = (Executor) C272118f.A01(16398);
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
        C868442g c868442g = (C868442g) C272118f.A01(99625);
        C5fG c5fG = (C5fG) AbstractC272018e.A05(132624);
        C77713jH c77713jH = (C77713jH) C272118f.A01(32774);
        C117265fH c117265fH = (C117265fH) AbstractC272018e.A05(132628);
        C117395fU c117395fU = (C117395fU) AbstractC272018e.A05(132629);
        C117405fV c117405fV = (C117405fV) AbstractC272018e.A05(132622);
        C02S c02s = (C02S) C272118f.A01(131140);
        C29561Jx c29561Jx = (C29561Jx) C272118f.A01(67657);
        C117415fW c117415fW = (C117415fW) C1C7.A04(fbUserSession, 132621);
        C117425fX c117425fX = (C117425fX) C1C7.A04(fbUserSession, 132623);
        C117455fa c117455fa = (C117455fa) C1C7.A04(fbUserSession, 132631);
        C117475fc c117475fc = (C117475fc) C1C7.A04(fbUserSession, 132630);
        C117515fg c117515fg = (C117515fg) C1C7.A04(fbUserSession, 132627);
        C117495fe c117495fe = (C117495fe) C1C7.A04(fbUserSession, 132626);
        c29561Jx.A00(this);
        this.A04 = c117255fF;
        this.A0H = c117495fe;
        this.A0E = c117415fW;
        this.A0M = c5vn;
        this.A0L = c2a7;
        this.A03 = c49y;
        this.A09 = c0nh;
        this.A0O = executor;
        this.A0D = messagingPerformanceLogger;
        this.A0G = c117425fX;
        this.A05 = c117515fg;
        this.A01 = c868442g;
        this.A00 = c5fG;
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(300L, TimeUnit.SECONDS);
        this.A07 = c31701Wa.A02();
        this.A0F = c117405fV;
        this.A0N = Collections.newSetFromMap(new ConcurrentHashMap());
        C187628sF c187628sF = new C187628sF(this, 6);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(c187628sF, "com.facebook.orca.media.upload.MEDIA_TRANSCODE_PROGRESS");
        c1Dq.A05(c187628sF, "com.facebook.orca.media.upload.MEDIA_TRANSCODE_COMPLETE");
        c1Dq.A05(c187628sF, "com.facebook.orca.media.upload.MEDIA_UPLOAD_PROGRESS");
        c1Dq.A05(c187628sF, "com.facebook.orca.media.upload.MEDIA_UPLOAD_COMPLETE");
        c1Dq.A05(c187628sF, "com.facebook.orca.media.upload.MEDIA_GET_FBID_COMPLETE");
        c1Dq.A05(c187628sF, "com.facebook.orca.media.upload.MEDIA_STREAMING_UPLOAD_FAILUE");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A08 = c28301DrA02;
        c28301DrA02.Cm1();
        this.A0A = c77713jH;
        this.A0I = c117265fH;
        this.A06 = c117475fc;
        this.A0K = c117455fa;
        this.A0J = c117395fU;
        this.A0B = c02s;
    }

    public static ContentAppAttribution A00(ContentAppAttribution contentAppAttribution, ImmutableList immutableList) {
        if (contentAppAttribution != null) {
            if (immutableList.size() == 1) {
                GBV gbv = new GBV();
                gbv.A00(contentAppAttribution);
                gbv.A08 = AbstractC93734aB.A0r(immutableList, 0).A02();
                return new ContentAppAttribution(gbv);
            }
            C18960nH.A0B(C117235fD.class, "Messages with content attribution should have only one MediaResource: %s", immutableList);
        }
        return null;
    }

    private MediaResource A01(MediaResource mediaResource) {
        MediaResource mediaResourceA00;
        String str;
        C30333EIp c30333EIpA01 = C117405fV.A01(this.A02, mediaResource);
        Integer num = c30333EIpA01.A03;
        if (num == C0RG.A0N || num == C0RG.A0C || C5VN.A03(mediaResource)) {
            if (C5VN.A06(mediaResource) && (mediaResourceA00 = this.A04.A00(mediaResource)) != null) {
                mediaResource = mediaResourceA00;
            }
            Comparator comparator = MediaResource.A1H;
            C5VS c5vsA01 = C5VS.A01(mediaResource);
            c5vsA01.A0U = c30333EIpA01.A00;
            return AbstractC93734aB.A0p(c5vsA01);
        }
        if (num != C0RG.A0Y) {
            C0NH c0nh = this.A09;
            switch (num.intValue()) {
                case 0:
                    str = "NOT_ACTIVE";
                    break;
                case 1:
                    str = "IN_PHASE_ONE_PROGRESS";
                    break;
                case 2:
                    str = "IN_PHASE_TWO_PROGRESS";
                    break;
                case 3:
                    str = "SUCCEEDED";
                    break;
                default:
                    str = "FAILED";
                    break;
            }
            c0nh.DBI("MESSENGER_MEDIA_UPLOAD_NOT_FINISHED", AbstractC10760Rg.A0Z("Media upload state is: ", str));
        }
        return mediaResource;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ListenableFuture A02(H9G h9g, MediaResource mediaResource) {
        boolean z;
        GDM gdm = (GDM) this.A0C.get();
        FbUserSession fbUserSession = this.A02;
        C24750yX.A0G(fbUserSession, 0);
        int iA06 = C18P.A06(mediaResource.A10);
        C0M4 c0m4 = gdm.A00.A00;
        ((MontageQuickPerformanceLogger) c0m4.get()).A02(fbUserSession, 481247024, iA06);
        ((MontageQuickPerformanceLogger) c0m4.get()).A03(mediaResource, 481247024, iA06);
        if (mediaResource.A0L != null) {
            z = ThreadKey.A0p(mediaResource.A0K);
        }
        C5VO c5vo = mediaResource.A0R;
        C5VO c5vo2 = C5VO.A03;
        if (c5vo == c5vo2 && EnumC118355hZ.A03.value.equals(mediaResource.A0y)) {
            C117265fH c117265fH = this.A0I;
            if (!C7XD.A01.contains(c5vo)) {
                throw AbstractC93744aC.A0V();
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            C117275fI c117275fI = c117265fH.A00;
            Integer num = C0RG.A00;
            c117275fI.A07(fbUserSession, mediaResource, C7VY.A00(null, settableFutureA0f, num, num));
            settableFutureA0f.setFuture(((C117455fa) C1C7.A02(null, fbUserSession, 132631)).A05(h9g, mediaResource));
        } else {
            if ((!z && c5vo == C5VO.A0G) || c5vo == C5VO.A06 || c5vo == C5VO.A0B) {
                return this.A06.A02(h9g, mediaResource);
            }
            if (z || c5vo == C5VO.A0I || c5vo == C5VO.A07 || c5vo == c5vo2 || c5vo == C5VO.A0C) {
                return this.A0K.A05(h9g, mediaResource);
            }
        }
        return this.A0J.A00(fbUserSession, h9g, mediaResource);
    }

    private void A03(MediaResource mediaResource) {
        String str;
        if (C5VN.A04(mediaResource)) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (mediaResource.A0y == null) {
            arrayListA0t.add("mime-type");
        }
        int iOrdinal = mediaResource.A0R.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2 && mediaResource.A08 <= 0) {
                str = TraceFieldType.Duration;
                arrayListA0t.add(str);
            }
        } else if (mediaResource.A04 == 0 || mediaResource.A00 == 0) {
            str = "size";
            arrayListA0t.add(str);
        }
        if (arrayListA0t.isEmpty()) {
            return;
        }
        new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(arrayListA0t);
    }

    private boolean A04(MediaResource mediaResource, boolean z) {
        int iOrdinal;
        return z && ((AbstractC29281Ij.A09(mediaResource.A0l) ^ true) || (((iOrdinal = mediaResource.A0R.ordinal()) == 0 || iOrdinal == 2 || iOrdinal == 1 || iOrdinal == 10 || iOrdinal == 13) && this.A0B.A02 == C02P.A0Q));
    }

    @Override // p000X.HRG
    public void A6L(JQ2 jq2) {
        this.A0N.add(jq2);
    }

    @Override // p000X.HRG
    public void AEI(MediaResource mediaResource) {
        C117415fW.A01(this.A0E, GLD.A00(mediaResource), mediaResource.A10);
    }

    @Override // p000X.HRG
    public void AEJ(String str) {
        ImmutableSet immutableSetA08;
        C117415fW c117415fW = this.A0E;
        synchronized (c117415fW) {
            immutableSetA08 = ImmutableSet.A08(c117415fW.A00.AWR(str));
        }
        Iterator<E> it = immutableSetA08.iterator();
        while (it.hasNext()) {
            C117415fW.A01(c117415fW, (GLD) it.next(), str);
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A08.DGl();
    }

    @Override // p000X.HRG
    public void ARr(Message message) {
        ThreadKey threadKey;
        if (C2A7.A0F(message)) {
            MessagingPerformanceLogger messagingPerformanceLogger = this.A0D;
            String str = message.A1q;
            messagingPerformanceLogger.A0l(str);
            messagingPerformanceLogger.A0o(str, "has_attachments");
            ImmutableList immutableList = message.A18;
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                ThreadKey threadKey2 = mediaResourceA0q.A0K;
                if ((threadKey2 != null || (threadKey2 = message.A0V) != null) && threadKey2.A1Q() && (threadKey = message.A0V) != null && !threadKey.A1Q()) {
                    threadKey2 = threadKey;
                }
                C5VS c5vsA01 = C5VS.A01(mediaResourceA0q);
                c5vsA01.A0K = threadKey2;
                c5vsA01.A0J = message.A0A;
                c5vsA01.A0z = str;
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA01);
                A03(mediaResourceA0p);
                boolean zA04 = A04(mediaResourceA0q, AbstractC93754aD.A1R(immutableList.size()));
                H9G h9g = new H9G(MFN.UPLOAD, C5fG.A00(mediaResourceA0p), AbstractC93734aB.A13(message), zA04);
                if (zA04 && message.A2B) {
                    h9g.mApiParams.put("is_cross_transport_forwarded", ConstantsKt.CAMERA_ID_BACK);
                }
                A02(h9g, mediaResourceA0p);
            }
        }
    }

    @Override // p000X.HRG
    public C152397Aw B12(MontageCard montageCard) {
        C30333EIp c30333EIpA01;
        EnumC30327EIj enumC30327EIj;
        if (montageCard.A02() == null || montageCard.A02().isEmpty()) {
            c30333EIpA01 = C30333EIp.A0D;
            enumC30327EIj = EnumC30327EIj.NO_MEDIA_ITEMS;
        } else {
            C4GG it = montageCard.A02().iterator();
            if (it.hasNext()) {
                c30333EIpA01 = C117405fV.A01(this.A02, AbstractC93734aB.A0q(it));
                Integer num = c30333EIpA01.A03;
                enumC30327EIj = num == C0RG.A0N ? EnumC30327EIj.SUCCEEDED : num == C0RG.A00 ? EnumC30327EIj.NOT_ALL_STARTED : num == C0RG.A01 ? EnumC30327EIj.IN_PHASE_ONE_PROGRESS : EnumC30327EIj.FAILED;
            } else {
                c30333EIpA01 = C30333EIp.A0D;
                enumC30327EIj = EnumC30327EIj.SUCCEEDED;
            }
        }
        return new C152397Aw(enumC30327EIj, c30333EIpA01);
    }

    @Override // p000X.HRG
    public double B7l(MediaResource mediaResource) {
        Number number;
        InterfaceC50553OYf interfaceC50553OYf = this.A07;
        if (mediaResource == null || (number = (Number) interfaceC50553OYf.AsH(GLD.A01(mediaResource))) == null) {
            return 0.0d;
        }
        return number.doubleValue();
    }

    @Override // p000X.HRG
    public C30333EIp BFW(MediaResource mediaResource) {
        return C117405fV.A01(this.A02, mediaResource);
    }

    @Override // p000X.HRG
    public C152397Aw BMB(Message message) {
        return this.A0F.A02(this.A02, message);
    }

    @Override // p000X.HRG
    public boolean Bcc() {
        Set setEntrySet;
        Integer num;
        Integer num2;
        C117495fe c117495fe = this.A0H;
        synchronized (c117495fe) {
            setEntrySet = c117495fe.A00.AA9().entrySet();
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            GLD gld = (GLD) entryA13.getKey();
            C30333EIp c30333EIp = (C30333EIp) entryA13.getValue();
            if (gld.A08 == C5VO.A0I && ((num = c30333EIp.A03) == (num2 = C0RG.A01) || num == C0RG.A0C)) {
                if (c30333EIp.A02 == num2) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.HRG
    public void Cou(JQ2 jq2) {
        this.A0N.remove(jq2);
    }

    @Override // p000X.HRG
    public MontageCard CsJ(MontageCard montageCard) {
        ImmutableList immutableListM411of;
        ContentAppAttribution contentAppAttribution;
        if (montageCard.A02() == null || montageCard.A02().isEmpty()) {
            return montageCard;
        }
        ContentAppAttribution contentAppAttribution2 = montageCard.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = montageCard.A02().iterator();
        while (it.hasNext()) {
            MediaResource mediaResourceA01 = A01(AbstractC93734aB.A0q(it));
            if (contentAppAttribution2 == null && (contentAppAttribution = mediaResourceA01.A0J) != null) {
                contentAppAttribution2 = contentAppAttribution;
            }
            builder.add((Object) mediaResourceA01);
        }
        ImmutableList immutableListBuild = builder.build();
        if (this.A01.A02(this.A02, ThreadKey.A0E(montageCard.A03))) {
            C5VS c5vsA00 = C5VS.A00();
            c5vsA00.A08((MediaResource) C18N.A0p(immutableListBuild));
            c5vsA00.A0U = null;
            immutableListM411of = ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vsA00));
        } else {
            immutableListM411of = immutableListBuild;
        }
        C56582g3 c56582g3 = new C56582g3(montageCard);
        c56582g3.A0C = immutableListM411of;
        c56582g3.A05 = A00(contentAppAttribution2, immutableListBuild);
        return c56582g3.A00();
    }

    @Override // p000X.HRG
    public Message CsP(Message message) {
        C5QF c5qf;
        ContentAppAttribution contentAppAttribution;
        ImmutableList immutableList = message.A18;
        if (immutableList == null || immutableList.isEmpty()) {
            return message;
        }
        ContentAppAttribution contentAppAttribution2 = message.A0A;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            MediaResource mediaResourceA01 = A01(AbstractC93734aB.A0q(it));
            if (contentAppAttribution2 == null && (contentAppAttribution = mediaResourceA01.A0J) != null) {
                contentAppAttribution2 = contentAppAttribution;
            }
            builder.add((Object) mediaResourceA01);
        }
        ImmutableList immutableListBuild = builder.build();
        if (this.A01.A02(this.A02, message.A0V)) {
            C5VS c5vsA00 = C5VS.A00();
            c5vsA00.A08(AbstractC93734aB.A0r(immutableListBuild, 0));
            c5vsA00.A0U = null;
            MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
            c5qf = new C5QF(message);
            c5qf.A0A = A00(contentAppAttribution2, immutableListBuild);
            c5qf.A1a = AbstractC93734aB.A0r(immutableListBuild, 0).A02();
            c5qf.A0H(ImmutableList.m411of((Object) mediaResourceA0p));
        } else {
            c5qf = new C5QF(message);
            c5qf.A0A = A00(contentAppAttribution2, immutableListBuild);
            c5qf.A0H(immutableListBuild);
        }
        return AbstractC93734aB.A0g(c5qf);
    }

    @Override // p000X.HRG
    public void D5P(Capabilities capabilities) {
        this.A0G.A00 = capabilities;
    }

    @Override // p000X.HRG
    public ListenableFuture DCr(MediaResource mediaResource) {
        return DCs(mediaResource, true);
    }

    @Override // p000X.HRG
    @NeverInline
    public ListenableFuture DCs(MediaResource mediaResource, boolean z) {
        H9G h9g = new H9G(MFN.UPLOAD, C5fG.A00(mediaResource), "", A04(mediaResource, z));
        Preconditions.checkArgument(A0P.contains(mediaResource.A0R));
        A03(mediaResource);
        return A02(h9g, mediaResource);
    }
}
