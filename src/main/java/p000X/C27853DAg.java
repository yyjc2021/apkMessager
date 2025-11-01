package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DAg */
/* loaded from: classes6.dex */
public final class C27853DAg {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public static final SettableFuture A00(C27853DAg c27853DAg, Long l, int i, int i2) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, c27853DAg, 68);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27853DAg.A01);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C28289DTj(0, mailboxFeatureA0Z, mailboxFutureImplA04, numValueOf, numValueOf2, l));
        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
        return settableFutureA0f;
    }

    public static final SettableFuture A01(C27853DAg c27853DAg, Long l, int i, int i2, long j) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, c27853DAg, 70);
        C99364kY c99364kY = (C99364kY) C273418w.A0D(c27853DAg.A01);
        Long lValueOf = Long.valueOf(j);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c99364kY);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DT7(c99364kY, mailboxFutureImplA04, lValueOf, l, numValueOf, numValueOf2));
        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
        return settableFutureA0f;
    }

    public static final SettableFuture A02(C27853DAg c27853DAg, Long l, int i, int i2, long j, long j2, boolean z) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, c27853DAg, 69);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27853DAg.A01);
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j2);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DTO(0, mailboxFeatureA0Z, mailboxFutureImplA04, lValueOf, lValueOf2, l, numValueOf, numValueOf2, z));
        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
        return settableFutureA0f;
    }

    public static final SettableFuture A03(C27853DAg c27853DAg, Long l, int i, int i2, long j, boolean z) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, c27853DAg, 67);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27853DAg.A01);
        Long lValueOf = Long.valueOf(j);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DTN(1, mailboxFeatureA0Z, numValueOf2, numValueOf, lValueOf, mailboxFutureImplA04, l, z));
        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
        return settableFutureA0f;
    }

    public static final String A04(String str) {
        String strA03 = "";
        if (AbstractC18130li.A0Q(str)) {
            return "";
        }
        try {
            strA03 = C24750yX.A03(Uri.fromFile(AnonymousClass001.A0G(str)));
            return strA03;
        } catch (NullPointerException e) {
            C18960nH.A0Q("MediaManagerDataFetcher", e, AbstractC10760Rg.A0Z("NullPointerException thrown when attempting to fetch the URI from mediaFilepath: ", str));
            return strA03;
        }
    }

    public static final List A05(List list) {
        Map mapA0E;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Iterable iterable;
        if (list == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            if (!(obj instanceof Map) || (mapA0E = (Map) obj) == null) {
                mapA0E = C05A.A0E();
            }
            Object obj2 = mapA0E.get("full_file_path");
            String str9 = obj2 instanceof String ? (String) obj2 : null;
            if (str9 == null) {
                str9 = "";
            }
            String strA04 = A04(str9);
            Object obj3 = mapA0E.get("mime_type");
            if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
                str = "";
            }
            Object obj4 = mapA0E.get("prev_file_path");
            if (!(obj4 instanceof String) || (str2 = (String) obj4) == null) {
                str2 = "";
            }
            String strA042 = A04(str2);
            Object obj5 = mapA0E.get("preview_mime_type");
            if (!(obj5 instanceof String) || (str3 = (String) obj5) == null) {
                str3 = "";
            }
            Object obj6 = mapA0E.get("attachment_persistent_id");
            if (!(obj6 instanceof String) || (str4 = (String) obj6) == null) {
                str4 = "";
            }
            Object obj7 = mapA0E.get("attachment_pk");
            if (obj7 == null) {
                obj7 = 0L;
            }
            long jLongValue = ((Number) obj7).longValue();
            Object obj8 = mapA0E.get("message_pk");
            if (obj8 == null) {
                obj8 = 0L;
            }
            long jA07 = AnonymousClass001.A07(obj8);
            Object obj9 = mapA0E.get(AbstractC76793hO.A00(35));
            if (obj9 == null) {
                obj9 = 0L;
            }
            long jA072 = AnonymousClass001.A07(obj9);
            Object obj10 = mapA0E.get("timestamp_ms");
            if (obj10 == null) {
                obj10 = 0L;
            }
            long jA073 = AnonymousClass001.A07(obj10);
            Object obj11 = mapA0E.get("playable_duration_ms");
            if (obj11 == null) {
                obj11 = 0L;
            }
            Long l = (Long) obj11;
            Object obj12 = mapA0E.get("is_hd");
            if (obj12 == null) {
                obj12 = false;
            }
            boolean zA1U = AnonymousClass001.A1U(obj12);
            Object obj13 = mapA0E.get("is_current_user_sender");
            if (obj13 == null) {
                obj13 = false;
            }
            boolean zA1U2 = AnonymousClass001.A1U(obj13);
            Object obj14 = mapA0E.get("thread_name");
            if (!(obj14 instanceof String) || (str5 = (String) obj14) == null) {
                str5 = "";
            }
            Object obj15 = mapA0E.get("thread_picture_url_csv");
            if (!(obj15 instanceof String) || (str6 = (String) obj15) == null) {
                str6 = "";
            }
            List listA0w = C18O.A0w(str6, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA0w);
            Iterator it = listA0w.iterator();
            while (it.hasNext()) {
                AbstractC165637oT.A1T(arrayListA1R2, it);
            }
            ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayListA1R2);
            Object obj16 = mapA0E.get("thread_picture_fallback_url_csv");
            if (!(obj16 instanceof String) || (str7 = (String) obj16) == null) {
                str7 = "";
            }
            List listA0w2 = C18O.A0w(str7, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            ArrayList arrayListA1R3 = AnonymousClass177.A1R(listA0w2);
            Iterator it2 = listA0w2.iterator();
            while (it2.hasNext()) {
                AbstractC165637oT.A1T(arrayListA1R3, it2);
            }
            ImmutableList immutableListA002 = AbstractC07670Bu.A00(arrayListA1R3);
            Object obj17 = mapA0E.get("thread_picture_url_expiration_timestamp_ms_csv");
            if (!(obj17 instanceof String) || (str8 = (String) obj17) == null) {
                str8 = "";
            }
            List listA0w3 = C18O.A0w(str8, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it3 = listA0w3.iterator();
            while (it3.hasNext()) {
                Long lA0g = AbstractC18180ln.A0g(AbstractC93744aC.A0r(AnonymousClass001.A0h(it3)));
                if (lA0g != null) {
                    arrayListA0t.add(lA0g);
                }
            }
            ImmutableList immutableListA003 = AbstractC07670Bu.A00(arrayListA0t);
            Object obj18 = mapA0E.get("thread_participant_fbids");
            if (!(obj18 instanceof ArrayList) || (iterable = (ArrayList) obj18) == null) {
                iterable = C17700kr.A00;
            }
            ImmutableList immutableListA004 = AbstractC07670Bu.A00(iterable);
            Object obj19 = mapA0E.get("preview_media_height");
            if (obj19 == null) {
                obj19 = 0;
            }
            int iA01 = AnonymousClass001.A01(obj19);
            Object obj20 = mapA0E.get("preview_media_width");
            if (obj20 == null) {
                obj20 = 0;
            }
            int iA012 = AnonymousClass001.A01(obj20);
            Object obj21 = mapA0E.get("full_media_height");
            if (obj21 == null) {
                obj21 = 0;
            }
            int iA013 = AnonymousClass001.A01(obj21);
            Object obj22 = mapA0E.get("full_media_width");
            if (obj22 == null) {
                obj22 = 0;
            }
            int iA014 = AnonymousClass001.A01(obj22);
            ImmutableList.m410of();
            ImmutableList.m410of();
            ImmutableList.m410of();
            ImmutableList.m410of();
            C2N6.A07(strA04, "filepath");
            C2N6.A07(strA042, "previewFilepath");
            C2N6.A07(immutableListA00, "threadPicUrls");
            C2N6.A07(immutableListA002, "threadPicUrlFallbacks");
            C2N6.A07(immutableListA003, "threadPicUrlExpirationTimestamps");
            C2N6.A07(immutableListA004, "threadParticipantFbids");
            MediaItem mediaItem = new MediaItem();
            mediaItem.A0D = str4;
            mediaItem.A04 = jLongValue;
            mediaItem.A05 = jA072;
            C2N6.A07(strA04, "filepath");
            mediaItem.A0E = strA04;
            mediaItem.A00 = iA013;
            mediaItem.A01 = iA014;
            mediaItem.A0J = zA1U2;
            mediaItem.A0K = zA1U;
            mediaItem.A06 = jA07;
            mediaItem.A0F = str;
            mediaItem.A0C = l;
            C2N6.A07(strA042, "previewFilepath");
            mediaItem.A0G = strA042;
            mediaItem.A02 = iA01;
            mediaItem.A0H = str3;
            mediaItem.A03 = iA012;
            mediaItem.A0I = str5;
            C2N6.A07(immutableListA004, "threadParticipantFbids");
            mediaItem.A08 = immutableListA004;
            C2N6.A07(immutableListA003, "threadPicUrlExpirationTimestamps");
            mediaItem.A09 = immutableListA003;
            C2N6.A07(immutableListA002, "threadPicUrlFallbacks");
            mediaItem.A0A = immutableListA002;
            C2N6.A07(immutableListA00, "threadPicUrls");
            mediaItem.A0B = immutableListA00;
            mediaItem.A07 = jA073;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(mediaItem);
            i = i2;
        }
        return AbstractC12100Xa.A0m(arrayListA1R);
    }
}
