package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.style.URLSpan;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.OpenGraphShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.share.model.LinksPreview;
import com.facebook.share.model.ShareItem;
import com.facebook.videocodec.base.SphericalMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.p123io.Files;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HFg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36116HFg implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowIntentModelParser$parseIntent$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ G53 A02;
    public final /* synthetic */ C33933FyM A03;
    public final /* synthetic */ C32934FfP A04;

    public RunnableC36116HFg(Intent intent, FbUserSession fbUserSession, G53 g53, C33933FyM c33933FyM, C32934FfP c32934FfP) {
        this.A02 = g53;
        this.A00 = intent;
        this.A03 = c33933FyM;
        this.A04 = c32934FfP;
        this.A01 = fbUserSession;
    }

    public static final FY3 A00(String str, Throwable th) {
        C24750yX.A0G(str, 0);
        FY3 fy3 = new FY3();
        fy3.A01 = str;
        fy3.A02 = th;
        fy3.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fy3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x034c A[Catch: Exception -> 0x0376, PHI: r9
      0x034c: PHI (r9v18 ??) = (r9v50 ??), (r9v51 ??) binds: [B:60:0x019b, B:104:0x0339] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x0376, blocks: (B:45:0x0145, B:47:0x014b, B:48:0x0158, B:49:0x015f, B:50:0x0163, B:52:0x0169, B:54:0x0173, B:56:0x0177, B:58:0x0184, B:105:0x033b, B:106:0x0348, B:59:0x0199, B:61:0x019d, B:63:0x01a9, B:103:0x0335, B:65:0x01af, B:67:0x01b3, B:107:0x034c, B:109:0x0350, B:70:0x01c3, B:71:0x01e9, B:73:0x01ef, B:74:0x0203, B:75:0x020b, B:77:0x0211, B:79:0x021e, B:81:0x0222, B:85:0x0277, B:95:0x0317, B:84:0x026e, B:112:0x0364, B:113:0x0368, B:88:0x02ec, B:90:0x02f0, B:92:0x0301, B:96:0x0323, B:98:0x0327, B:100:0x032b, B:114:0x0369), top: B:208:0x0145 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03f6 A[PHI: r9
      0x03f6: PHI (r9v2 java.lang.String) = (r9v52 java.lang.String), (r9v53 java.lang.String) binds: [B:16:0x0082, B:136:0x03f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04de A[PHI: r9
      0x04de: PHI (r9v3 java.lang.String) = (r9v56 java.lang.String), (r9v57 java.lang.String), (r9v58 java.lang.String) binds: [B:139:0x03fe, B:141:0x0404, B:150:0x043e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x033b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[LOOP:2: B:50:0x0163->B:223:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01af A[Catch: Exception -> 0x0376, TryCatch #3 {Exception -> 0x0376, blocks: (B:45:0x0145, B:47:0x014b, B:48:0x0158, B:49:0x015f, B:50:0x0163, B:52:0x0169, B:54:0x0173, B:56:0x0177, B:58:0x0184, B:105:0x033b, B:106:0x0348, B:59:0x0199, B:61:0x019d, B:63:0x01a9, B:103:0x0335, B:65:0x01af, B:67:0x01b3, B:107:0x034c, B:109:0x0350, B:70:0x01c3, B:71:0x01e9, B:73:0x01ef, B:74:0x0203, B:75:0x020b, B:77:0x0211, B:79:0x021e, B:81:0x0222, B:85:0x0277, B:95:0x0317, B:84:0x026e, B:112:0x0364, B:113:0x0368, B:88:0x02ec, B:90:0x02f0, B:92:0x0301, B:96:0x0323, B:98:0x0327, B:100:0x032b, B:114:0x0369), top: B:208:0x0145 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ec A[Catch: Exception -> 0x0376, TryCatch #3 {Exception -> 0x0376, blocks: (B:45:0x0145, B:47:0x014b, B:48:0x0158, B:49:0x015f, B:50:0x0163, B:52:0x0169, B:54:0x0173, B:56:0x0177, B:58:0x0184, B:105:0x033b, B:106:0x0348, B:59:0x0199, B:61:0x019d, B:63:0x01a9, B:103:0x0335, B:65:0x01af, B:67:0x01b3, B:107:0x034c, B:109:0x0350, B:70:0x01c3, B:71:0x01e9, B:73:0x01ef, B:74:0x0203, B:75:0x020b, B:77:0x0211, B:79:0x021e, B:81:0x0222, B:85:0x0277, B:95:0x0317, B:84:0x026e, B:112:0x0364, B:113:0x0368, B:88:0x02ec, B:90:0x02f0, B:92:0x0301, B:96:0x0323, B:98:0x0327, B:100:0x032b, B:114:0x0369), top: B:208:0x0145 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0323 A[Catch: Exception -> 0x0376, TryCatch #3 {Exception -> 0x0376, blocks: (B:45:0x0145, B:47:0x014b, B:48:0x0158, B:49:0x015f, B:50:0x0163, B:52:0x0169, B:54:0x0173, B:56:0x0177, B:58:0x0184, B:105:0x033b, B:106:0x0348, B:59:0x0199, B:61:0x019d, B:63:0x01a9, B:103:0x0335, B:65:0x01af, B:67:0x01b3, B:107:0x034c, B:109:0x0350, B:70:0x01c3, B:71:0x01e9, B:73:0x01ef, B:74:0x0203, B:75:0x020b, B:77:0x0211, B:79:0x021e, B:81:0x0222, B:85:0x0277, B:95:0x0317, B:84:0x026e, B:112:0x0364, B:113:0x0368, B:88:0x02ec, B:90:0x02f0, B:92:0x0301, B:96:0x0323, B:98:0x0327, B:100:0x032b, B:114:0x0369), top: B:208:0x0145 }] */
    /* JADX WARN: Type inference failed for: r2v15, types: [X.GQ9] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.FLf, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16, types: [X.FY4] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.facebook.messaging.send.trigger.NavigationTrigger] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [X.5VO] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws FileNotFoundException {
        FY3 fy3A00;
        ShareItem shareItem;
        OpenGraphShareIntentModel openGraphShareIntentModel;
        ImmutableList immutableListCopyOf;
        ArrayList parcelableArrayListExtra;
        Bundle extras;
        BroadcastFlowIntentModel textShareIntentModel;
        ?? r9;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ?? r3;
        String str6;
        String str7;
        Throwable thA1I;
        String str8;
        FY4 fy4;
        boolean z;
        int length;
        String str9;
        FY4 fy42;
        String str10;
        Throwable thA0L;
        Uri data;
        G53 g53 = this.A02;
        ?? r6 = this.A00;
        C33933FyM c33933FyM = this.A03;
        C32934FfP c32934FfP = this.A04;
        FbUserSession fbUserSession = this.A01;
        BroadcastFlowIntentModel broadcastFlowIntentModel = (BroadcastFlowIntentModel) r6.getParcelableExtra("extra_share_model");
        if (broadcastFlowIntentModel == null) {
            C32754Fav c32754Fav = g53.A02;
            C33927FyG c33927FyG = new C33927FyG(c33933FyM);
            String str11 = "Couldn't open file";
            String str12 = "ERROR_SECURITY";
            C24750yX.A0G(c32934FfP, 1);
            if (C18N.A1X(C1CO.A08(), 2342158941976537551L) && (data = r6.getData()) != null) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = c32754Fav.A00.getContentResolver().openFileDescriptor(data, "r");
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        fy3A00 = A00("ERROR_SECURITY", ECF.A1I("Result of uri is null"));
                        str12 = str12;
                        str11 = str11;
                    } else if (AbstractC12610aP.A03(parcelFileDescriptorOpenFileDescriptor)) {
                        fy3A00 = A00("ERROR_SECURITY", ECF.A1I("Attempted to retrieve internal file"));
                        str12 = str12;
                        str11 = str11;
                    }
                } catch (IOException unused) {
                    fy3A00 = A00(str12, ECF.A1I(str11));
                } catch (SecurityException unused2) {
                    fy3A00 = A00(str12, ECF.A1I(str11));
                }
                str10 = fy3A00.A01;
                if (str10 == null) {
                }
                thA0L = fy3A00.A02;
                if (thA0L == null) {
                }
                g53.A04.setException(thA0L);
                C273418w.A0E(g53.A01).execute(new HD0(c33933FyM, str10));
                return;
            }
            G4S g4s = c32754Fav.A03;
            C33926FyF c33926FyF = new C33926FyF(c33927FyG);
            ?? A00 = AnonymousClass000.A00(1);
            boolean zHasExtra = r6.hasExtra(A00);
            String str13 = A00;
            if (zHasExtra) {
                String type = r6.getType();
                List parcelableArrayListExtra2 = r6.getParcelableArrayListExtra(A00);
                Parcelable parcelableExtra = r6.getParcelableExtra(A00);
                if (parcelableArrayListExtra2 == null) {
                    parcelableArrayListExtra2 = parcelableExtra != null ? ImmutableList.m411of((Object) parcelableExtra) : ImmutableList.m410of();
                    C24750yX.A0F(parcelableArrayListExtra2);
                }
                try {
                } catch (Exception e) {
                    AbstractC19000nL.A04("MediaShareIntentModelParser", "Failed to request permissions for media sharing", e);
                }
                if (AnonymousClass001.A1U(ECF.A1D(c32934FfP.A00(type, parcelableArrayListExtra2)))) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    ArrayList parcelableArrayListExtra3 = r6.getParcelableArrayListExtra(A00);
                    String stringExtra = r6.getStringExtra("ShareType");
                    EnumC32463FLf enumC32463FLfA00 = "ShareType.forward".equals(stringExtra) ? EnumC32463FLf.A0A : AbstractC34268GFr.A00(r6.getExtras());
                    if (parcelableArrayListExtra3 != null) {
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        A00 = parcelableArrayListExtra3.iterator();
                        while (A00.hasNext()) {
                            ECG.A1O(g4s.A04.A00((Uri) A00.next(), null, type), builder2);
                        }
                        C4GG c4ggA0m = ECI.A0m(builder2.build());
                        while (c4ggA0m.hasNext()) {
                            builder.add(c4ggA0m.next());
                        }
                    } else {
                        Uri uri = (Uri) r6.getParcelableExtra(A00);
                        if (uri != null) {
                            ECG.A1O(g4s.A04.A00(uri, (Uri) r6.getParcelableExtra("com.facebook.orca.extra.EXTERNAL_URI"), type), builder);
                        }
                    }
                    String stringExtra2 = C18N.A1X(C273418w.A09(g4s.A01), 36321662248962007L) ? r6.getStringExtra("caption_text") : null;
                    C32815Fcb c32815Fcb = g4s.A03;
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    C33929FyI c33929FyI = new C33929FyI(c33926FyF);
                    try {
                    } catch (Exception e2) {
                        FY4 fy43 = new FY4();
                        fy43.A01 = "ERROR_GENERIC";
                        fy43.A02 = e2;
                        fy43.A00 = null;
                        r3 = fy43;
                        str5 = A00;
                    }
                    if (immutableListA01.isEmpty()) {
                        thA1I = ECF.A1I("Empty media resources");
                        FY4 fy44 = new FY4();
                        fy44.A01 = "ERROR_GENERIC";
                        fy42 = fy44;
                        str9 = A00;
                    } else {
                        C4GG c4ggA0e = C18N.A0e(immutableListA01);
                        while (c4ggA0e.hasNext()) {
                            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(c4ggA0e);
                            C5VO c5vo = mediaResourceA0q.A0R;
                            if (c5vo == C5VO.A0I) {
                                Uri uri2 = mediaResourceA0q.A0G;
                                if (uri2 != null) {
                                    C273418w.A0G(c32815Fcb.A06);
                                    ImmutableSet immutableSet = C34170GAm.A04;
                                    String path = uri2.getPath();
                                    if (path != null) {
                                        ImmutableSet immutableSet2 = C34170GAm.A04;
                                        String strA01 = Files.A01(path);
                                        C24750yX.A0C(strA01);
                                        z = !immutableSet2.contains(C24750yX.A04(strA01));
                                        if (z) {
                                        }
                                    }
                                }
                                str7 = "ERROR_FORMAT_NOT_SUPPORTED";
                                thA1I = ECF.A1I("Invalid file type");
                                fy4 = new FY4();
                                str8 = A00;
                                break;
                            }
                            A00 = A00;
                            if (c5vo != C5VO.A0F) {
                                String str14 = mediaResourceA0q.A0y;
                                if (str14 == null) {
                                    str7 = "ERROR_FORMAT_NOT_SUPPORTED";
                                    thA1I = ECF.A1I("Invalid file type");
                                    fy4 = new FY4();
                                    str8 = A00;
                                    break;
                                }
                                C273418w.A0G(c32815Fcb.A05);
                                z = !C34160G9x.A02.contains(C24750yX.A04(str14));
                                if (z) {
                                }
                            } else {
                                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(mediaResourceA0q.A0G.toString());
                                if (fileExtensionFromUrl != null) {
                                    int length2 = fileExtensionFromUrl.length();
                                    A00 = fileExtensionFromUrl;
                                    if (length2 != 0) {
                                        length = A00.length();
                                        A00 = A00;
                                        if (length != 0) {
                                        }
                                        str7 = "ERROR_FORMAT_NOT_SUPPORTED";
                                        thA1I = ECF.A1I("Invalid file type");
                                        fy4 = new FY4();
                                        str8 = A00;
                                        break;
                                    }
                                    String str15 = mediaResourceA0q.A0y;
                                    A00 = fileExtensionFromUrl;
                                    if (str15 != null) {
                                        A00 = ((GCP) C273418w.A0D(c32815Fcb.A03)).A00(str15);
                                    }
                                    if (A00 == 0) {
                                        str7 = "ERROR_FORMAT_NOT_SUPPORTED";
                                        thA1I = ECF.A1I("Invalid file type");
                                        fy4 = new FY4();
                                        str8 = A00;
                                        break;
                                    }
                                    A00 = A00;
                                    length = A00.length();
                                    A00 = A00;
                                    if (length != 0) {
                                    }
                                    str7 = "ERROR_FORMAT_NOT_SUPPORTED";
                                    thA1I = ECF.A1I("Invalid file type");
                                    fy4 = new FY4();
                                    str8 = A00;
                                    break;
                                }
                            }
                        }
                        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) ((C32994Fgt) C273418w.A0D(c32815Fcb.A02)).A01(fbUserSession, new C33928FyH(c33929FyI), immutableListA01).get());
                        C24750yX.A0F(immutableListCopyOf2);
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        C4GG c4ggA0e2 = C18N.A0e(immutableListCopyOf2);
                        while (c4ggA0e2.hasNext()) {
                            builder3.add((Object) ((C5VN) C273418w.A0D(c32815Fcb.A04)).A09(fbUserSession, AbstractC93734aB.A0q(c4ggA0e2)));
                        }
                        ImmutableList immutableListBuild = builder3.build();
                        C4GG c4ggA0m2 = ECI.A0m(immutableListBuild);
                        while (c4ggA0m2.hasNext()) {
                            MediaResource mediaResourceA0q2 = AbstractC93734aB.A0q(c4ggA0m2);
                            C24750yX.A0F(mediaResourceA0q2);
                            A00 = mediaResourceA0q2.A0R;
                            if (A00 == C5VO.A0I) {
                                Uri uri3 = mediaResourceA0q2.A0G;
                                if (uri3 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C32993Fgs c32993Fgs = (C32993Fgs) C273418w.A0D(c32815Fcb.A08);
                                EFY efyAT6 = ((InterfaceC55713RnE) C273418w.A0D(c32815Fcb.A07)).AT6(uri3);
                                C273418w.A0G(((C54182bI) C273418w.A0D(c32993Fgs.A04)).A00);
                                C34338GIu c34338GIu = (C34338GIu) C273418w.A0D(c32993Fgs.A05);
                                long j = efyAT6.A0D;
                                int i = efyAT6.A0C;
                                int i2 = efyAT6.A0A;
                                int i3 = efyAT6.A0B;
                                long j2 = efyAT6.A09;
                                long j3 = efyAT6.A0E;
                                int i4 = efyAT6.A08;
                                SphericalMetadata sphericalMetadata = efyAT6.A0F;
                                C53733QZw c53733QZw = new C53733QZw(sphericalMetadata == null ? null : new com.facebook.videolite.transcoder.base.SphericalMetadata(sphericalMetadata.A00, sphericalMetadata.A01), efyAT6.A04, null, efyAT6.A02, efyAT6.A07, efyAT6.A05, efyAT6.A01, efyAT6.A00, efyAT6.A03, efyAT6.A06, "VIDEO", null, Collections.emptySet(), i, i2, i3, 0, 0, i4, j, j2, j3, true);
                                c34338GIu.A00.get();
                                if (AbstractC53950Qjh.A00(c53733QZw, GF3.A00(), Double.valueOf((-1.0d) / 1000.0d), Double.valueOf((-2.0d) / 1000.0d), false) > EFZ.A00()) {
                                    str7 = "ERROR_VIDEO_TOO_LARGE";
                                }
                                thA1I = ECF.A1I("Media too large");
                                fy4 = new FY4();
                                str8 = A00;
                                fy4.A01 = str7;
                                fy42 = fy4;
                                str9 = str8;
                            } else if (A00 == C5VO.A0G) {
                                C273418w.A0G(c32815Fcb.A01);
                                String str16 = mediaResourceA0q2.A0y;
                                long j4 = mediaResourceA0q2.A07;
                                if (AbstractC47167MdX.A00(str16) == MimeType.A03) {
                                    if (j4 <= Constants.LOAD_RESULT_NEED_REOPTIMIZATION * C1Vd.A00(AbstractC33510Fqp.A00, C1CO.A08(), 20)) {
                                        if (A00 == C5VO.A04 || A00 == C5VO.A0F) {
                                            if (mediaResourceA0q2.A07 > 26214400) {
                                            }
                                        }
                                    }
                                    str7 = "ERROR_FILE_TOO_LARGE";
                                    thA1I = ECF.A1I("Media too large");
                                    fy4 = new FY4();
                                    str8 = A00;
                                    fy4.A01 = str7;
                                    fy42 = fy4;
                                    str9 = str8;
                                }
                            }
                        }
                        FY4 fy45 = new FY4();
                        fy45.A00 = immutableListBuild;
                        fy45.A01 = null;
                        r3 = fy45;
                        str5 = A00;
                        ImmutableList immutableList = r3.A00;
                        str6 = r3.A01;
                        if (str6 == null || immutableList == null) {
                            Throwable th = r3.A02;
                            if (str6 == null) {
                                str6 = "ERROR_GENERIC";
                            }
                            fy3A00 = A00(str6, th);
                            str4 = r3;
                            str3 = str5;
                        } else {
                            Bundle extras2 = r6.getExtras();
                            if (extras2 == null) {
                                extras2 = Bundle.EMPTY;
                            }
                            C24750yX.A0F(extras2);
                            NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(extras2, G4S.A05);
                            ?? r2 = g4s.A02;
                            String stringExtra3 = r6.getStringExtra(AbstractC44809L6o.A00(341));
                            MediaShareIntentModel mediaShareIntentModel = new MediaShareIntentModel(stringExtra3 == null ? null : r2.A02(r6, fbUserSession, stringExtra3), navigationTriggerA00, enumC32463FLfA00, immutableList, stringExtra, stringExtra2);
                            fy3A00 = new FY3();
                            fy3A00.A00 = mediaShareIntentModel;
                            fy3A00.A01 = null;
                            fy3A00.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            str4 = r3;
                            str3 = str5;
                        }
                    }
                    fy42.A02 = thA1I;
                    fy42.A00 = null;
                    r3 = fy42;
                    str5 = str9;
                    ImmutableList immutableList2 = r3.A00;
                    str6 = r3.A01;
                    if (str6 == null) {
                        Throwable th2 = r3.A02;
                        if (str6 == null) {
                        }
                        fy3A00 = A00(str6, th2);
                        str4 = r3;
                        str3 = str5;
                    }
                } else {
                    fy3A00 = A00("ERROR_NO_PERMISSIONS", ECF.A1I("Media permissions not granted"));
                    str4 = str12;
                    str3 = A00;
                }
                str12 = str4;
                str11 = str3;
                str13 = str3;
                if (fy3A00.A00 == null) {
                    String stringExtra4 = r6.getStringExtra("android.intent.extra.TEXT");
                    String str17 = str13;
                    if (stringExtra4 != null) {
                        str17 = str13;
                        if (stringExtra4.length() != 0) {
                            Spannable spannableA05 = ECH.A05(stringExtra4);
                            if (C8Vw.A00(spannableA05, null, null, null, 1)) {
                                URLSpan uRLSpan = ((URLSpan[]) spannableA05.getSpans(0, spannableA05.length(), URLSpan.class))[0];
                                String str18 = !stringExtra4.equals(uRLSpan.getURL()) ? stringExtra4 : "";
                                EnumC32463FLf enumC32463FLfA002 = AbstractC34268GFr.A00(r6.getExtras());
                                String url = uRLSpan.getURL();
                                if (url == null) {
                                    NavigationTrigger navigationTriggerA06 = C34316GHw.A01;
                                    extras = r6.getExtras();
                                    if (extras != null) {
                                        navigationTriggerA06 = ECL.A06(extras, AbstractC34291GGt.A00(extras, navigationTriggerA06));
                                    }
                                    textShareIntentModel = new TextShareIntentModel(navigationTriggerA06, enumC32463FLfA002, stringExtra4);
                                    str2 = url;
                                } else {
                                    int length3 = url.length();
                                    if (length3 == 0 || str18.length() != 0) {
                                        if (length3 != 0 && C18N.A1X(C1CO.A03(), 72339915123789379L)) {
                                            NavigationTrigger navigationTriggerA062 = C34316GHw.A01;
                                            Bundle extras3 = r6.getExtras();
                                            if (extras3 != null) {
                                                navigationTriggerA062 = ECL.A06(extras3, AbstractC34291GGt.A00(extras3, navigationTriggerA062));
                                            }
                                            C24750yX.A0G(enumC32463FLfA002, 4);
                                            LinkShareIntentModel linkShareIntentModel = new LinkShareIntentModel();
                                            linkShareIntentModel.A04 = url;
                                            linkShareIntentModel.A02 = stringExtra4;
                                            linkShareIntentModel.A00 = navigationTriggerA062;
                                            linkShareIntentModel.A01 = enumC32463FLfA002;
                                            linkShareIntentModel.A03 = null;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            str = url;
                                            r9 = linkShareIntentModel;
                                            fy3A00 = new FY3();
                                            fy3A00.A00 = r9;
                                            fy3A00.A01 = null;
                                            fy3A00.A02 = null;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            str12 = str;
                                            str11 = r9;
                                            str17 = r9;
                                            if (r9 == 0) {
                                                ?? A002 = AbstractC34268GFr.A00(r6.getExtras());
                                                if (r6.hasExtra("link")) {
                                                    LinksPreview linksPreview = (LinksPreview) r6.getParcelableExtra("link");
                                                    C24750yX.A0G(A002, 2);
                                                    openGraphShareIntentModel = new OpenGraphShareIntentModel();
                                                    openGraphShareIntentModel.A01 = linksPreview;
                                                    shareItem = null;
                                                    openGraphShareIntentModel.A03 = null;
                                                } else {
                                                    if (r6.hasExtra("media") && (parcelableArrayListExtra = r6.getParcelableArrayListExtra("media")) != null) {
                                                        immutableListCopyOf = ImmutableList.copyOf((Collection) parcelableArrayListExtra);
                                                        C24750yX.A0G(A002, 2);
                                                        openGraphShareIntentModel = new OpenGraphShareIntentModel();
                                                        shareItem = null;
                                                        openGraphShareIntentModel.A01 = null;
                                                    } else if (!r6.hasExtra("share") || (shareItem = (ShareItem) r6.getParcelableExtra("share")) == null) {
                                                        fy3A00 = A00("ERROR_GENERIC", ECF.A1I("External intent not supported"));
                                                        str12 = A002;
                                                        str11 = str17;
                                                    } else {
                                                        C24750yX.A0G(A002, 2);
                                                        openGraphShareIntentModel = new OpenGraphShareIntentModel();
                                                        immutableListCopyOf = null;
                                                        openGraphShareIntentModel.A01 = null;
                                                    }
                                                    openGraphShareIntentModel.A03 = immutableListCopyOf;
                                                }
                                                openGraphShareIntentModel.A02 = shareItem;
                                                openGraphShareIntentModel.A00 = A002;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                fy3A00 = new FY3();
                                                fy3A00.A00 = openGraphShareIntentModel;
                                                fy3A00.A01 = null;
                                                fy3A00.A02 = null;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                str12 = A002;
                                                str11 = str17;
                                            }
                                        }
                                        NavigationTrigger navigationTriggerA063 = C34316GHw.A01;
                                        extras = r6.getExtras();
                                        if (extras != null) {
                                        }
                                        textShareIntentModel = new TextShareIntentModel(navigationTriggerA063, enumC32463FLfA002, stringExtra4);
                                        str2 = url;
                                    } else {
                                        NavigationTrigger navigationTriggerA064 = C34316GHw.A01;
                                        Bundle extras4 = r6.getExtras();
                                        if (extras4 != null) {
                                            navigationTriggerA064 = ECL.A06(extras4, AbstractC34291GGt.A00(extras4, navigationTriggerA064));
                                        }
                                        textShareIntentModel = new LinkShareIntentModel(navigationTriggerA064, enumC32463FLfA002, url);
                                        str2 = url;
                                    }
                                }
                            } else {
                                NavigationTrigger navigationTrigger = C34316GHw.A02;
                                Bundle extras5 = r6.getExtras();
                                ?? A06 = navigationTrigger;
                                if (extras5 != null) {
                                    A06 = ECL.A06(extras5, AbstractC34291GGt.A00(extras5, navigationTrigger));
                                }
                                textShareIntentModel = new TextShareIntentModel(A06, AbstractC34268GFr.A00(r6.getExtras()), stringExtra4);
                                str2 = A06;
                            }
                            str = str2;
                            r9 = textShareIntentModel;
                            fy3A00 = new FY3();
                            fy3A00.A00 = r9;
                            fy3A00.A01 = null;
                            fy3A00.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            str12 = str;
                            str11 = r9;
                            str17 = r9;
                            if (r9 == 0) {
                            }
                        }
                    }
                }
                str10 = fy3A00.A01;
                if (str10 == null) {
                    broadcastFlowIntentModel = fy3A00.A00;
                    if (broadcastFlowIntentModel == null) {
                        str10 = "ERROR_GENERIC";
                    }
                }
                thA0L = fy3A00.A02;
                if (thA0L == null) {
                    thA0L = AnonymousClass001.A0L("Could not parse intent");
                }
                g53.A04.setException(thA0L);
                C273418w.A0E(g53.A01).execute(new HD0(c33933FyM, str10));
                return;
            }
        }
        G53.A00(fbUserSession, g53, broadcastFlowIntentModel);
    }
}
