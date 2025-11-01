package p000X;

import android.net.Uri;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.reliability.AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.4tx */
/* loaded from: classes4.dex */
public final class C104134tx {
    public static final C28051Cd A07 = (C28051Cd) C1DM.A2X.A06("rich_media_reliability_serialized");
    public final C0M4 A01 = new C271818c(131160);
    public final C0M4 A04 = new C271818c(32873);
    public final C0M4 A03 = new C271818c(65663);
    public final C0M4 A02 = new C271818c(65727);
    public LinkedHashMap A00 = null;
    public final Set A06 = new HashSet();
    public final Set A05 = new HashSet();

    public static AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo A00(FbUserSession fbUserSession, C104134tx c104134tx, Message message) {
        String path;
        String str = message.A1w;
        if (!AbstractC29281Ij.A09(str)) {
            long jA0D = C18P.A0D(c104134tx.A01);
            String strA01 = ((C82883ss) c104134tx.A04.get()).A01(fbUserSession, message);
            ThreadKey threadKey = message.A0V;
            C0CO.A02(str);
            return new AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo(threadKey, strA01, str, jA0D);
        }
        if (!A04(message)) {
            return null;
        }
        long jA0D2 = C18P.A0D(c104134tx.A01);
        String strA012 = ((C82883ss) c104134tx.A04.get()).A01(fbUserSession, message);
        ThreadKey threadKey2 = message.A0V;
        ImmutableList immutableList = message.A18;
        String strA013 = AbstractC93734aB.A0r(immutableList, 0).A01();
        MediaResourceSendSource mediaResourceSendSource = AbstractC93734aB.A0r(immutableList, 0).A0Z;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(mediaResourceSendSource.A00.analyticsName);
        String str2 = mediaResourceSendSource.A02;
        if (str2 != null) {
            sbA0k.append("#");
            sbA0k.append(str2);
        }
        String strA03 = C24750yX.A03(sbA0k);
        String str3 = AbstractC93734aB.A0r(immutableList, 0).A0Z.A01.analyticsName;
        MediaResourceCameraPosition mediaResourceCameraPosition = AbstractC93734aB.A0r(immutableList, 0).A0Y;
        String string = mediaResourceCameraPosition == MediaResourceCameraPosition.A01 ? EnumC113705Vb.A04.analyticsName : mediaResourceCameraPosition.toString();
        MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
        Uri uri = mediaResourceA0r.A0G;
        String str4 = (uri == null || (path = uri.getPath()) == null || !AbstractC18130li.A0V(path, "rtc-snapshot-", false)) ? mediaResourceA0r.A0n : "VIDEO_CALL";
        int size = immutableList.size();
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo = new AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo();
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mqttAttempts = 0;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.graphAttempts = 0;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.preparationAttempts = -1;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.numOfFailure = 0;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.outcome = Fhs.A00(C0RG.A00);
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.startTimestamp = jA0D2;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.messageType = strA012;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.threadType = threadKey2 != null ? threadKey2.A06.toString() : null;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.threadKey = threadKey2 != null ? threadKey2.A0z() : null;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.sendSource = strA013;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.entryPoint = strA03;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mediaSource = str3;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.cameraPosition = string;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.cameraMode = str4;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.numberOfSubAttachments = size;
        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.preparationAttempts = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
    }

    public static void A01(AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo, C104134tx c104134tx, Message message) {
        if (A04(message)) {
            ImmutableList immutableList = message.A18;
            C4GG it = immutableList.iterator();
            int i = 0;
            while (it.hasNext()) {
                i = (int) (i + AbstractC93734aB.A0q(it).A07);
            }
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.sizeInBytesOriginally = i;
            MediaResource mediaResource = (MediaResource) C18N.A0p(immutableList);
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mediaType = mediaResource.A0R.name().toLowerCase(Locale.US);
            String str = mediaResource.A0y;
            if (str != null) {
                aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mimeType = str;
            }
            EnumC113715Vc enumC113715Vc = mediaResource.A0Q;
            if (enumC113715Vc != null) {
                aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.photoQualityOption = enumC113715Vc.name();
            }
            String str2 = message.A1q;
            if (str2 != null) {
                Set set = c104134tx.A06;
                if (set.contains(str2)) {
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.isTwoPhase = true;
                    set.remove(str2);
                }
            }
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.originalHeight = mediaResource.A00;
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.originalWidth = mediaResource.A04;
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.originalVideoBitrate = mediaResource.A03;
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.mediaDurationMs = mediaResource.A08;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.4tx) */
    public static synchronized void A02(C104134tx c104134tx) {
        synchronized (c104134tx) {
            try {
                if (c104134tx.A00 != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        objectOutputStream.writeObject(c104134tx.A00);
                        objectOutputStream.flush();
                        String str = new String(Base64.encode(byteArrayOutputStream.toByteArray(), 0));
                        objectOutputStream.close();
                        C48c c48cA0V = C18P.A0V(c104134tx.A03);
                        c48cA0V.CkF(A07, str);
                        c48cA0V.commit();
                    } catch (IOException e) {
                        C18N.A0I(c104134tx.A02).softReport("rich_media_reliabilities_serialization_failed", e);
                        C48c c48cA0V2 = C18P.A0V(c104134tx.A03);
                        c48cA0V2.Co4(A07);
                        c48cA0V2.commit();
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r10v0 X.4tx) */
    public static synchronized boolean A03(C104134tx c104134tx) {
        boolean zA1S;
        synchronized (c104134tx) {
            if (c104134tx.A00 == null) {
                C0M4 c0m4 = c104134tx.A03;
                c0m4.get();
                c104134tx.A00 = C18N.A10();
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C28051Cd c28051Cd = A07;
                String strBGI = fbSharedPreferencesA0Q.BGI(c28051Cd, null);
                if (strBGI != null) {
                    try {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(strBGI, 0))).readObject();
                        C0CO.A02(linkedHashMap);
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo = (AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo) entryA13.getValue();
                            if (C18P.A0D(c104134tx.A01) - aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.startTimestamp < 259200000) {
                                c104134tx.A00.put(AnonymousClass001.A0j(entryA13), aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo);
                            }
                        }
                    } catch (Exception unused) {
                        C48c c48cA0V = C18P.A0V(c0m4);
                        c48cA0V.Co4(c28051Cd);
                        c48cA0V.commit();
                    }
                }
            }
            zA1S = AnonymousClass001.A1S(c104134tx.A00);
        }
        return zA1S;
    }

    public static boolean A04(Message message) {
        ImmutableList immutableList = message.A18;
        return (immutableList == null || immutableList.isEmpty() || immutableList.contains(null)) ? false : true;
    }

    public static boolean A05(Message message) {
        if (A04(message) || (!AbstractC29281Ij.A09(message.A1w))) {
            return true;
        }
        ImmutableList immutableList = message.A10;
        return (immutableList == null || immutableList.isEmpty() || immutableList.contains(null)) ? false : true;
    }

    public synchronized void A06(String str, Throwable th) {
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T;
        if (!AbstractC29281Ij.A0A(str) && A03(this) && (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T = AbstractC93754aD.A0T(this, str)) != null) {
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.exceptionInfo = th.toString();
            A02(this);
        }
    }

    public synchronized void A07(boolean z, String str) {
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T;
        if (A03(this) && str != null && (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T = AbstractC93754aD.A0T(this, str)) != null) {
            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.isSendByServer = z;
            A02(this);
        }
    }
}
