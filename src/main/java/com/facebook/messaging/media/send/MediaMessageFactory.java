package com.facebook.messaging.media.send;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC33510Fqp;
import p000X.AbstractC47167MdX;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C102184ps;
import p000X.C183888l0;
import p000X.C18O;
import p000X.C1Ae;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1Vd;
import p000X.C205739pR;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29008Dky;
import p000X.C2AH;
import p000X.C32666FUr;
import p000X.C32993Fgs;
import p000X.C5L7;
import p000X.C5QV;
import p000X.C93784aG;
import p000X.CP3;
import p000X.CP4;
import p000X.DO5;
import p000X.ECG;
import p000X.ECH;
import p000X.ECJ;
import p000X.GU0;
import p000X.H7L;
import p000X.HGI;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class MediaMessageFactory {
    public Context A00;
    public Context A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;

    public static final C2AH A00(Context context, FbUserSession fbUserSession, C5QV c5qv, MediaMessageFactory mediaMessageFactory, ThreadKey threadKey, ThreadSummary threadSummary, ComposerAppAttribution composerAppAttribution, Capabilities capabilities, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, String str2, List list, int i) throws CP4 {
        String string;
        ThreadKey threadKey2 = (list.isEmpty() || AbstractC93734aB.A0r(list, 0).A0K == null) ? threadKey : AbstractC93734aB.A0r(list, 0).A0K;
        if (threadKey != null && threadKey != threadKey2) {
            if (c5qv == null || (string = c5qv.toString()) == null) {
                string = "n/a";
            }
            C273418w.A06(mediaMessageFactory.A04).DBL("media_message_factory_incorrect_thread_key", AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Thread ThreadKey and MediaResource ThreadKey are different. threadThreadKey = %s, mediaResourceThreadKey = %s, trigger = %s, mediaType = %s, numAttachments = %s, editedFromOriginal = %s", threadKey, threadKey2, string, !list.isEmpty() ? AbstractC93734aB.A0r(list, 0).A0R : "n/a", Integer.valueOf(list.size()), list.isEmpty() ? "n/a" : Boolean.valueOf(AbstractC93734aB.A0r(list, 0).A14))));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
            C273418w.A0G(mediaMessageFactory.A09);
            if (C183888l0.A00(mediaResourceA0q)) {
                String str3 = mediaResourceA0q.A0y;
                if (str3 != null) {
                    C32666FUr c32666FUr = (C32666FUr) C273418w.A0D(mediaMessageFactory.A06);
                    long j = mediaResourceA0q.A07;
                    GU0 gu0 = GU0.A00;
                    C24750yX.A0G(fbUserSession, 0);
                    if (AbstractC47167MdX.A00(str3) == MimeType.A03) {
                        int iA00 = C1Vd.A00(AbstractC33510Fqp.A00, C1CO.A08(), 20);
                        if (j > Constants.LOAD_RESULT_NEED_REOPTIMIZATION * iA00) {
                            C93784aG c93784aG = (C93784aG) AbstractC93744aC.A0f(c32666FUr.A01, 68401);
                            Context context2 = c32666FUr.A00;
                            C23061AwO c23061AwOA04 = c93784aG.A04(context2);
                            c23061AwOA04.A0M(2132023251);
                            c23061AwOA04.A0J(C18O.A0f(context2, Integer.valueOf(iA00), 2132023250));
                            c23061AwOA04.A09(gu0);
                            c23061AwOA04.A0K(false);
                            c23061AwOA04.A03();
                            String str4 = mediaResourceA0q.A10;
                            CP4 cp4 = new CP4("Gif is too large to send.");
                            cp4.offlineThreadingId = str4;
                            cp4.errorCode = 5;
                            throw cp4;
                        }
                    }
                }
                arrayListA0t.add(ECG.A0k(ECH.A0p(mediaMessageFactory.A07), new HGI(4, fbUserSession, mediaResourceA0q, mediaMessageFactory)));
            }
        }
        return ECJ.A0Z(mediaMessageFactory.A0I, new H7L(context, fbUserSession, c5qv, mediaMessageFactory, threadKey2, threadSummary, composerAppAttribution, capabilities, immutableMap, immutableMap2, str, str2, i), C1E6.A00(arrayListA0t));
    }

    public static final void A01(C5QV c5qv, MediaMessageFactory mediaMessageFactory, Throwable th) {
        MessagingPerformanceLogger.A09(ECH.A0G(mediaMessageFactory.A0C)).markerEnd(5512262, (short) 3);
        if (th instanceof CP3) {
            ((C32993Fgs) C273418w.A0D(mediaMessageFactory.A0K)).A01(new DO5(0), c5qv.toString());
            return;
        }
        ECH.A1T(ECH.A0e(mediaMessageFactory.A0H), 2132022349);
        C273418w.A06(mediaMessageFactory.A04).softReport("MediaMessageFactory", "Error Loading Media", th);
        C273418w.A0C(((C205739pR) C273418w.A0D(mediaMessageFactory.A0A)).A00).markerEnd(5505172, (short) 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(Context context, FbUserSession fbUserSession, C5QV c5qv, ThreadKey threadKey, ThreadSummary threadSummary, ComposerAppAttribution composerAppAttribution, Capabilities capabilities, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, String str2, List list, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29008Dky c29008Dky;
        MediaMessageFactory mediaMessageFactory;
        String str3 = str2;
        C5QV c5qv2 = c5qv;
        if (C29008Dky.A02(13, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i2 = c29008Dky.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i3 = c29008Dky.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            try {
                C02M.A05("MediaSender.createMessageWithBatchedMediaResourcesInSuspendMethod", -1575066251);
                if (str2 != null) {
                    MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(this.A0C);
                    C1BN.A09();
                    C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLoggerA0G);
                    C102184ps.A00(c102184psA03).markerPoint(5505076, str3.hashCode(), "create_message_list_start");
                    MessagingPerformanceLogger.A0F(messagingPerformanceLoggerA0G);
                }
                C2AH c2ahA00 = A00(context, fbUserSession, c5qv2, this, threadKey, threadSummary, composerAppAttribution, capabilities, immutableMap, immutableMap2, str, str3, list, i);
                c29008Dky.A01 = this;
                c29008Dky.A02 = fbUserSession;
                c29008Dky.A03 = c5qv2;
                c29008Dky.A04 = str3;
                c29008Dky.A00 = 1;
                objA00 = C5L7.A00(c2ahA00, c29008Dky);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                mediaMessageFactory = this;
                C02M.A00(-482335027);
                if (str3 != null) {
                }
                return objA00;
            } catch (Throwable th) {
                th = th;
                mediaMessageFactory = this;
                A01(c5qv2, mediaMessageFactory, th);
                C02M.A00(-1466315527);
                if (str3 != null) {
                }
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            str3 = (String) c29008Dky.A04;
            c5qv2 = (C5QV) c29008Dky.A03;
            mediaMessageFactory = (MediaMessageFactory) c29008Dky.A01;
            try {
                C0AX.A01(objA00);
                C02M.A00(-482335027);
                if (str3 != null) {
                    ECH.A0G(mediaMessageFactory.A0C).A0f(str3);
                }
                return objA00;
            } catch (Throwable th2) {
                th = th2;
                try {
                    A01(c5qv2, mediaMessageFactory, th);
                    C02M.A00(-1466315527);
                    if (str3 != null) {
                        return null;
                    }
                    ECH.A0G(mediaMessageFactory.A0C).A0f(str3);
                    return null;
                } finally {
                }
            }
        }
    }
}
