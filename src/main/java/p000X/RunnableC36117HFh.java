package p000X;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.HFh */
/* loaded from: classes7.dex */
public final class RunnableC36117HFh implements Runnable {
    public static final String __redex_internal_original_name = "MsysAdvancedCryptoAttachmentForwardHelper$sendAttachmentMessage$1";
    public final /* synthetic */ InterfaceC113135Si A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ HNB A02;
    public final /* synthetic */ GJH A03;
    public final /* synthetic */ FT8 A04;
    public final /* synthetic */ MailboxNullable A05;
    public final /* synthetic */ Long A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public RunnableC36117HFh(InterfaceC113135Si interfaceC113135Si, Message message, HNB hnb, GJH gjh, FT8 ft8, MailboxNullable mailboxNullable, Long l, String str, String str2) {
        this.A05 = mailboxNullable;
        this.A03 = gjh;
        this.A01 = message;
        this.A04 = ft8;
        this.A07 = str;
        this.A06 = l;
        this.A08 = str2;
        this.A00 = interfaceC113135Si;
        this.A02 = hnb;
    }

    public static int A00(AbstractList abstractList) {
        Object obj = abstractList.get(0);
        C24750yX.A0C(obj);
        return ((Number) obj).intValue();
    }

    public static void A01(Uri uri, C0M4 c0m4, AbstractCollection abstractCollection) {
        abstractCollection.add(GM2.A02(uri, (C37781kC) c0m4.get()));
    }

    /* JADX WARN: Removed duplicated region for block: B:366:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x072e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int iIntValue;
        String str;
        Long l;
        String str2;
        C190878yk c190878yk;
        Boolean bool;
        String str3;
        AudioData audioData;
        Uri uri;
        VideoData videoData;
        Uri uri2;
        String path;
        VideoData videoData2;
        Uri uri3;
        String path2;
        Object obj = this.A05.value;
        GJH gjh = this.A03;
        String str4 = ((FbUserSessionImpl) gjh.A02).A00;
        Message message = this.A01;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null || obj == null) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
        ArrayList arrayListA0t7 = AnonymousClass001.A0t();
        ArrayList arrayListA0t8 = AnonymousClass001.A0t();
        ArrayList arrayListA0t9 = AnonymousClass001.A0t();
        ArrayList arrayListA0t10 = AnonymousClass001.A0t();
        ArrayList arrayListA0t11 = AnonymousClass001.A0t();
        ArrayList arrayListA0t12 = AnonymousClass001.A0t();
        ArrayList arrayListA0t13 = AnonymousClass001.A0t();
        ArrayList arrayListA0t14 = AnonymousClass001.A0t();
        ArrayList arrayListA0t15 = AnonymousClass001.A0t();
        ArrayList arrayListA0t16 = AnonymousClass001.A0t();
        ArrayList arrayListA0t17 = AnonymousClass001.A0t();
        ArrayList arrayListA0t18 = AnonymousClass001.A0t();
        ArrayList arrayListA0t19 = AnonymousClass001.A0t();
        ArrayList arrayListA0t20 = AnonymousClass001.A0t();
        ArrayList arrayListA0t21 = AnonymousClass001.A0t();
        ArrayList arrayListA0t22 = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(message.A18);
        while (c4ggA0e.hasNext()) {
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(c4ggA0e);
            try {
                C24750yX.A0F(mediaResourceA0q);
                C24750yX.A0G(mediaResourceA0q, 1);
                String str5 = mediaResourceA0q.A0y;
                str3 = "image/png";
                if (str5 != null && C24750yX.A0W("video/", 1, str5)) {
                    C34401GPp c34401GPp = (C34401GPp) C273418w.A0D(gjh.A08);
                    C60262oM c60262oM = new C60262oM(c34401GPp.A00, (C60212oG) C273418w.A0D(c34401GPp.A07), (OZF) C273418w.A0D(c34401GPp.A02), (C60192oE) C273418w.A0D(c34401GPp.A03), (C60222oI) C273418w.A0D(c34401GPp.A05), c34401GPp.A01, (C4LK) C273418w.A0D(c34401GPp.A04), "tam_video_download");
                    Uri uriA00 = Uri.EMPTY;
                    Uri uriA002 = uriA00;
                    Uri uri4 = mediaResourceA0q.A0G;
                    Integer numA00 = GGQ.A00(uri4);
                    Integer num = C0RG.A0C;
                    if (num == numA00 || C0RG.A0Y == numA00 || C0RG.A00 == numA00) {
                        uriA00 = C34401GPp.A00(uri4, c34401GPp, c60262oM);
                    } else if (C0RG.A01 == numA00 && (path2 = uri4.getPath()) != null && AnonymousClass001.A1V(path2)) {
                        uriA00 = uri4;
                    }
                    if (C24750yX.areEqual(uriA00, uriA002)) {
                        ImmutableList immutableList = message.A10;
                        if (!immutableList.isEmpty() && ((videoData2 = ((Attachment) AbstractC93744aC.A0g(immutableList, 0)).A08) == null || (uri3 = videoData2.A0B) == null || (uriA00 = C34401GPp.A00(uri3, c34401GPp, c60262oM)) == null)) {
                            uriA00 = Uri.EMPTY;
                        }
                    }
                    Uri uri5 = mediaResourceA0q.A0F;
                    if (uri5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Integer numA002 = GGQ.A00(uri5);
                    if (num == numA002 || C0RG.A0Y == numA002 || C0RG.A00 == numA002) {
                        uriA002 = C34401GPp.A00(uri5, c34401GPp, c60262oM);
                    } else if (C0RG.A01 == numA002 && (path = uri5.getPath()) != null && AnonymousClass001.A1V(path)) {
                        uriA002 = uri5;
                    }
                    if (C24750yX.areEqual(uriA002, uriA00)) {
                        ImmutableList immutableList2 = message.A10;
                        if (!immutableList2.isEmpty() && ((videoData = ((Attachment) AbstractC93744aC.A0g(immutableList2, 0)).A08) == null || (uri2 = videoData.A0C) == null || (uriA002 = C34401GPp.A00(uri2, c34401GPp, c60262oM)) == null)) {
                            uriA002 = Uri.EMPTY;
                        }
                    }
                    C5VS c5vsA01 = C5VS.A01(mediaResourceA0q);
                    C24750yX.A0F(uriA00);
                    c5vsA01.A03(uriA00);
                    c5vsA01.A0F = uriA002;
                    c5vsA01.A07(C5VO.A0I);
                    c5vsA01.A0x = str5;
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA01);
                    int iA00 = C0RE.A00(mediaResourceA0p.A0H);
                    if (iA00 != 90) {
                        boolean z2 = iA00 == 270;
                        Uri uri6 = mediaResourceA0p.A0G;
                        C0M4 c0m4 = gjh.A06.A00;
                        A01(uri6, c0m4, arrayListA0t8);
                        Uri uri7 = mediaResourceA0p.A0F;
                        A01(uri7, c0m4, arrayListA0t9);
                        AnonymousClass001.A1J(arrayListA0t, 4);
                        if (uri7 != null) {
                            String lastPathSegment = uri7.getLastPathSegment();
                            if (lastPathSegment == null) {
                                lastPathSegment = "";
                            }
                            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(lastPathSegment));
                            if (mimeTypeFromExtension != null && mimeTypeFromExtension.length() != 0) {
                                str3 = mimeTypeFromExtension;
                            }
                        }
                        arrayListA0t3.add(str3);
                        String str6 = mediaResourceA0p.A0y;
                        if (str6 == null) {
                            str6 = "video/mp4";
                        }
                        arrayListA0t2.add(str6);
                        AnonymousClass001.A1J(arrayListA0t4, z2 ? mediaResourceA0p.A04 : mediaResourceA0p.A00);
                        AnonymousClass001.A1J(arrayListA0t5, z2 ? mediaResourceA0p.A00 : mediaResourceA0p.A04);
                        AnonymousClass001.A1J(arrayListA0t11, z2 ? mediaResourceA0p.A04 : mediaResourceA0p.A00);
                        AnonymousClass001.A1J(arrayListA0t10, z2 ? mediaResourceA0p.A00 : mediaResourceA0p.A04);
                        C18N.A1R(arrayListA0t6, mediaResourceA0p.A07);
                        C18N.A1R(arrayListA0t12, mediaResourceA0p.A08);
                        arrayListA0t13.add(0);
                        String str7 = mediaResourceA0p.A0s;
                        if (str7 == null) {
                            str7 = "";
                        }
                        arrayListA0t7.add(str7);
                        arrayListA0t17.add(null);
                        arrayListA0t15.add(null);
                        arrayListA0t16.add(null);
                        arrayListA0t20.add(null);
                        arrayListA0t22.add(null);
                        arrayListA0t19.add(null);
                        arrayListA0t18.add(null);
                        arrayListA0t14.add(null);
                    }
                } else {
                    if (str5 == null) {
                        return;
                    }
                    if (C24750yX.A0W("audio/", 1, str5)) {
                        C34401GPp c34401GPp2 = (C34401GPp) C273418w.A0D(gjh.A08);
                        C60262oM c60262oM2 = new C60262oM(c34401GPp2.A00, (C60212oG) C273418w.A0D(c34401GPp2.A07), (OZF) C273418w.A0D(c34401GPp2.A02), (C60192oE) C273418w.A0D(c34401GPp2.A03), (C60222oI) C273418w.A0D(c34401GPp2.A05), c34401GPp2.A01, (C4LK) C273418w.A0D(c34401GPp2.A04), "tam_audio_download");
                        Uri uriA003 = Uri.EMPTY;
                        C24750yX.A0D(uriA003);
                        Uri uri8 = mediaResourceA0q.A0G;
                        Integer numA003 = GGQ.A00(uri8);
                        if (C0RG.A0C == numA003 || C0RG.A0Y == numA003 || C0RG.A00 == numA003) {
                            uriA003 = C34401GPp.A00(uri8, c34401GPp2, c60262oM2);
                        } else if (C0RG.A01 == numA003 && !C24750yX.areEqual(uri8, uriA003)) {
                            uriA003 = uri8;
                        }
                        Uri uri9 = Uri.EMPTY;
                        if (C24750yX.areEqual(uriA003, uri9)) {
                            ImmutableList immutableList3 = message.A10;
                            if (!immutableList3.isEmpty() && ((audioData = ((Attachment) AbstractC93744aC.A0g(immutableList3, 0)).A05) == null || (uri = audioData.A02) == null || (uriA003 = C34401GPp.A00(uri, c34401GPp2, c60262oM2)) == null)) {
                                uriA003 = Uri.EMPTY;
                                C24750yX.A0D(uri9);
                            }
                        }
                        C5VS c5vsA012 = C5VS.A01(mediaResourceA0q);
                        c5vsA012.A03(uriA003);
                        c5vsA012.A07(C5VO.A04);
                        MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c5vsA012);
                        A01(mediaResourceA0p2.A0G, gjh.A06.A00, arrayListA0t8);
                        AnonymousClass001.A1J(arrayListA0t, 5);
                        arrayListA0t3.add("");
                        String str8 = mediaResourceA0p2.A0y;
                        if (str8 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        arrayListA0t2.add(str8);
                        Integer numA0r = AbstractC22354AkF.A0r();
                        arrayListA0t4.add(numA0r);
                        arrayListA0t5.add(numA0r);
                        arrayListA0t11.add(numA0r);
                        arrayListA0t10.add(numA0r);
                        C18N.A1R(arrayListA0t12, mediaResourceA0p2.A08);
                        arrayListA0t13.add(0);
                        String str9 = mediaResourceA0p2.A0s;
                        if (str9 == null) {
                            str9 = "";
                        }
                        arrayListA0t7.add(str9);
                        arrayListA0t9.add("");
                        arrayListA0t20.add(null);
                        arrayListA0t22.add(null);
                        arrayListA0t19.add(null);
                        arrayListA0t18.add(null);
                        arrayListA0t14.add(null);
                    } else if (C24750yX.A0W("image/", 1, str5)) {
                        boolean zEquals = "image/gif".equals(str5);
                        C34401GPp c34401GPp3 = (C34401GPp) C273418w.A0D(gjh.A08);
                        C60262oM c60262oM3 = new C60262oM(c34401GPp3.A00, (C60212oG) C273418w.A0D(c34401GPp3.A07), (OZF) C273418w.A0D(c34401GPp3.A02), (C60192oE) C273418w.A0D(c34401GPp3.A03), (C60222oI) C273418w.A0D(c34401GPp3.A05), c34401GPp3.A01, zEquals ? "tam_gif_download" : "tam_image_download");
                        Uri uriA004 = mediaResourceA0q.A0G;
                        Integer numA004 = GGQ.A00(uriA004);
                        Integer num2 = C0RG.A0C;
                        Uri uriA005 = (num2 == numA004 || C0RG.A0Y == numA004) ? C34401GPp.A00(uriA004, c34401GPp3, c60262oM3) : uriA004;
                        Uri uri10 = mediaResourceA0q.A0F;
                        if (uri10 == null) {
                            uriA004 = uriA005;
                        } else {
                            Integer numA005 = GGQ.A00(uriA004);
                            if (num2 == numA005 || C0RG.A0Y == numA005) {
                                uriA004 = C34401GPp.A00(uri10, c34401GPp3, c60262oM3);
                            }
                        }
                        C5VS c5vsA013 = C5VS.A01(mediaResourceA0q);
                        c5vsA013.A03(uriA005);
                        c5vsA013.A0F = uriA004;
                        c5vsA013.A0R = zEquals ? C5VO.A03 : C5VO.A0G;
                        MediaResource mediaResourceA0p3 = AbstractC93734aB.A0p(c5vsA013);
                        Uri uri11 = mediaResourceA0p3.A0G;
                        C0M4 c0m42 = gjh.A06.A00;
                        A01(uri11, c0m42, arrayListA0t8);
                        A01(mediaResourceA0p3.A0F, c0m42, arrayListA0t9);
                        AnonymousClass001.A1J(arrayListA0t, zEquals ? 3 : 2);
                        arrayListA0t3.add(zEquals ? "image/gif" : "image/png");
                        String str10 = mediaResourceA0p3.A0y;
                        if (str10 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        arrayListA0t2.add(str10);
                        Integer numValueOf = Integer.valueOf(mediaResourceA0p3.A00);
                        arrayListA0t4.add(numValueOf);
                        Integer numValueOf2 = Integer.valueOf(mediaResourceA0p3.A04);
                        arrayListA0t5.add(numValueOf2);
                        arrayListA0t11.add(numValueOf);
                        arrayListA0t10.add(numValueOf2);
                        C18N.A1R(arrayListA0t6, mediaResourceA0p3.A07);
                        C18N.A1R(arrayListA0t12, 0L);
                        arrayListA0t13.add(0);
                        String str11 = mediaResourceA0p3.A0s;
                        if (str11 == null) {
                            str11 = "";
                        }
                        arrayListA0t7.add(str11);
                        arrayListA0t14.add(Boolean.valueOf(mediaResourceA0p3.A0Q.equals(EnumC113715Vc.A04)));
                    } else {
                        if (!str5.equals("application/pdf")) {
                            return;
                        }
                        C34401GPp c34401GPp4 = (C34401GPp) C273418w.A0D(gjh.A08);
                        C60262oM c60262oM4 = new C60262oM(c34401GPp4.A00, (C60212oG) C273418w.A0D(c34401GPp4.A07), (OZF) C273418w.A0D(c34401GPp4.A02), (C60192oE) C273418w.A0D(c34401GPp4.A03), (C60222oI) C273418w.A0D(c34401GPp4.A05), c34401GPp4.A01, "tam_file_download");
                        Uri uriA006 = mediaResourceA0q.A0G;
                        Integer numA006 = GGQ.A00(uriA006);
                        if (C0RG.A0C == numA006 || C0RG.A0Y == numA006) {
                            uriA006 = C34401GPp.A00(uriA006, c34401GPp4, c60262oM4);
                        }
                        C5VS c5vsA014 = C5VS.A01(mediaResourceA0q);
                        c5vsA014.A03(uriA006);
                        c5vsA014.A07(C5VO.A0A);
                        MediaResource mediaResourceA0p4 = AbstractC93734aB.A0p(c5vsA014);
                        A01(mediaResourceA0p4.A0G, gjh.A06.A00, arrayListA0t8);
                        AnonymousClass001.A1J(arrayListA0t, 6);
                        String str12 = mediaResourceA0p4.A0y;
                        if (str12 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        arrayListA0t2.add(str12);
                        C18N.A1R(arrayListA0t6, mediaResourceA0p4.A07);
                        String str13 = mediaResourceA0p4.A0s;
                        if (str13 == null) {
                            str13 = "";
                        }
                        arrayListA0t7.add(str13);
                    }
                }
            } catch (Exception e) {
                C18960nH.A0H("MsysAdvancedCryptoAttachmentForwardHelper", "Encountered exception while forwarding", e);
                return;
            }
        }
        String strA01 = message.A1r;
        if (strA01 != null || (strA01 = ((C113775Vj) C273418w.A0D(gjh.A04)).A01(15)) != null) {
            ((C113775Vj) C273418w.A0D(gjh.A0B)).A02(gjh.A01, threadKey, null, strA01, false);
        }
        FT8 ft8 = this.A04;
        Integer num3 = (ft8 == null || (bool = ft8.A00) == null || !bool.booleanValue()) ? null : 0;
        Integer num4 = message.A1Q;
        if (num4 != null && (((iIntValue = num4.intValue()) == 7 || iIntValue == 28) && (str = this.A07) != null && (l = this.A06) != null)) {
            EES ees = new EES();
            NoteMetadata noteMetadata = message.A0v;
            EZQ ezq = (noteMetadata == null || (c190878yk = noteMetadata.A00) == null) ? null : new EZQ(c190878yk.A00);
            try {
                if (ezq == null) {
                    AbstractC93734aB.A1Z("note_metadata", ees.A00);
                } else {
                    AbstractC93734aB.A1O(ees, ezq.A00, "note_metadata");
                }
            } catch (JSONException unused) {
            }
            C113765Vi c113765Vi = new C113765Vi(ees.A00);
            C37781kC c37781kC = (C37781kC) C273418w.A0D(gjh.A06);
            long j = threadKey.A01;
            long jLongValue = l.longValue();
            String str14 = (String) arrayListA0t2.get(0);
            int iA002 = A00(arrayListA0t4);
            int iA003 = A00(arrayListA0t5);
            Number number = (Number) arrayListA0t6.get(0);
            String str15 = (String) arrayListA0t7.get(0);
            String str16 = (String) arrayListA0t8.get(0);
            String str17 = (String) arrayListA0t3.get(0);
            int iA004 = A00(arrayListA0t11);
            int iA005 = A00(arrayListA0t10);
            Boolean bool2 = (Boolean) arrayListA0t14.get(0);
            String str18 = (String) arrayListA0t9.get(0);
            Number number2 = (Number) arrayListA0t12.get(0);
            String str19 = this.A08;
            Long lA0g = (!ECJ.A1M() || (str2 = message.A1q) == null) ? null : AbstractC18180ln.A0g(str2);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientNoteGifReply");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C59107TiK(c113765Vi, c1070751eA07, c37781kC, bool2, number, number2, lA0g, str, str14, str15, str16, str17, str18, strA01, str19, iA02, iA002, iA003, iA004, iA005, j, jLongValue), false), iA02);
            return;
        }
        C273418w.A0G(gjh.A0A);
        C112155Ng c112155Ng = new C112155Ng(threadKey);
        String str20 = message.A1g;
        if (str20 != null) {
            int iHashCode = C18O.A0c(str20).hashCode();
            long jNowNanos = AwakeTimeSinceBootClock.INSTANCE.nowNanos();
            String str21 = message.A1q;
            c112155Ng.DBn(str21 != null ? AbstractC18180ln.A0g(str21) : null, GJH.A00(A00(arrayListA0t)), iHashCode, 0, jNowNanos);
            c112155Ng.A8U(iHashCode, "is_resend", "true");
            c112155Ng.A8U(iHashCode, "send_type", GJH.A00(A00(arrayListA0t)));
            AbstractC113835Vp.A00(c112155Ng, AbstractC93724aA.A00(272), iHashCode);
        }
        C37781kC c37781kC2 = (C37781kC) C273418w.A0D(gjh.A06);
        long j2 = threadKey.A01;
        Long lA0c = null;
        List listA07 = C24750yX.A07(null);
        String str22 = this.A08;
        C113755Vh c113755Vh = gjh.A0C;
        C24750yX.A0G(c113755Vh, 2);
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo == null || C24750yX.areEqual(participantInfo.A0G.f3830id, str4)) {
            z = c113755Vh.A01(message);
        }
        if (ECJ.A1M()) {
            String str23 = message.A1q;
            if (str23 != null) {
                lA0c = AbstractC18180ln.A0g(str23);
            }
        } else if (str20 != null) {
            lA0c = C18O.A0c(str20);
        }
        c37781kC2.A0G(this.A00, new EDN(24, message, this.A02, c112155Ng), null, lA0c, num3, strA01, str22, null, arrayListA0t, arrayListA0t2, arrayListA0t4, arrayListA0t5, arrayListA0t3, arrayListA0t11, arrayListA0t10, arrayListA0t7, arrayListA0t6, arrayListA0t12, listA07, arrayListA0t13, arrayListA0t14, arrayListA0t9, arrayListA0t8, arrayListA0t15, arrayListA0t16, arrayListA0t18, arrayListA0t19, arrayListA0t20, arrayListA0t21, arrayListA0t22, j2, z);
    }
}
