package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.p116ui.media.attachments.model.AnimatedImageTranscodingData;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* renamed from: X.NmJ */
/* loaded from: classes9.dex */
public final class C49334NmJ implements C4G0, InterfaceC50454OTk {
    public Context A00;
    public FbUserSession A01;
    public N22 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public N1V A0G;
    public Boolean A0H;

    public static ImmutableList A00(C49334NmJ c49334NmJ, MediaResource mediaResource) {
        String str;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        if (!C5VN.A02(mediaResource)) {
            Uri uri = mediaResource.A0E;
            return uri != null ? ImmutableList.m412of((Object) new C8D8(), (Object) AbstractC44810L6p.A0H(c49334NmJ.A0B).A1U(new C53908QiQ(uri, C53908QiQ.A01), true)) : immutableListM410of;
        }
        AnimatedMediaPreprocessData animatedMediaPreprocessData = mediaResource.A0N;
        Preconditions.checkNotNull(animatedMediaPreprocessData);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new C8D8());
        if (animatedMediaPreprocessData != null && (str = animatedMediaPreprocessData.A07) != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            arrayListA0t.add(AbstractC44810L6p.A0H(c49334NmJ.A0B).A1U(new C53908QiQ(uriA04, C53908QiQ.A01), false));
        }
        ImmutableList immutableList = animatedMediaPreprocessData.A03;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                AnimatedImageTranscodingData animatedImageTranscodingData = (AnimatedImageTranscodingData) it.next();
                String str2 = animatedImageTranscodingData.A04;
                if (str2 != null) {
                    try {
                        Uri uriA042 = C0C4.A04(str2);
                        if (uriA042 != null) {
                            RA7 ra7A1U = AbstractC44810L6p.A0H(c49334NmJ.A0B).A1U(new C53908QiQ(uriA042, QTZ.A01(animatedImageTranscodingData.A03)), true);
                            float f = animatedImageTranscodingData.A02;
                            float f2 = animatedImageTranscodingData.A00;
                            float f3 = animatedImageTranscodingData.A01;
                            ra7A1U.A04 = f;
                            ra7A1U.A02 = f2;
                            ra7A1U.A03 = f3;
                            RA7.A02(ra7A1U);
                            arrayListA0t.add(ra7A1U);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
            }
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public static String A01(QGE qge) {
        Optional optional = qge.A00;
        if (!optional.isPresent()) {
            return ".mp4";
        }
        String str = (String) optional.get();
        return (str.equals(AbstractC50862Ofx.A00(26)) || str.equals(AbstractC50862Ofx.A00(27))) ? ".3gp" : ".mp4";
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "trim";
            case 1:
                return "transcode";
            default:
                return "transcode_from_image";
        }
    }

    @Override // p000X.InterfaceC50454OTk
    public boolean AEC(FbUserSession fbUserSession, String str) {
        N1V n1v = this.A0G;
        synchronized (n1v) {
            Future future = (Future) n1v.A00.AsH(str);
            if (future == null) {
                return false;
            }
            return future.cancel(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x0172, code lost:
    
        if (r19 != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0174, code lost:
    
        if (r22 == false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0176, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0179, code lost:
    
        if (r2 == null) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x017b, code lost:
    
        if (r18 == null) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x017e, code lost:
    
        r2 = ((p000X.L9O) r33.A03.get()).A03(r8.A0G);
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x018d, code lost:
    
        if (r18 != null) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x019b, code lost:
    
        if (r2.length() >= r18.length()) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x019f, code lost:
    
        if (r8.A0E == null) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x01a1, code lost:
    
        r3 = new p000X.C5VS();
        r3.A08(r8);
        r3.A0S = r8;
        r3.A03(android.net.Uri.fromFile(r18));
        r3.A0x = "video/mp4";
        r7 = r8.A0R;
        r6 = p000X.C5VO.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x01bb, code lost:
    
        if (r7 != r6) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x01bd, code lost:
    
        r2 = r8.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x01bf, code lost:
    
        r3.A04 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x01c2, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x01c4, code lost:
    
        if (r7 != r6) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x01c7, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x01c9, code lost:
    
        r2 = r8.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x01cb, code lost:
    
        r3.A00 = r2;
        r3.A04(com.facebook.common.util.ExifOrientation.A0A);
        r3.A0E = null;
        r3.A17 = false;
        r3.A07 = 0;
        r3.A02 = -1;
        r3.A01 = -2;
        r3.A0C = com.facebook.p116ui.media.attachments.model.MediaResource.A1G;
        r3.A15 = r22;
        r4 = ((p000X.C5VN) r0.get()).A09(r0, new com.facebook.p116ui.media.attachments.model.MediaResource(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x01fb, code lost:
    
        if (r22 != false) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x01fd, code lost:
    
        r6 = new p000X.C5VS();
        r6.A08(r8);
        r6.A0E = null;
        r6.A0A(r21, java.lang.Boolean.TRUE.toString());
        r4 = new com.facebook.p116ui.media.attachments.model.MediaResource(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0217, code lost:
    
        if (r18 == null) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0219, code lost:
    
        p000X.AbstractC44812L6r.A1T(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0220, code lost:
    
        if (r23 == p000X.C0RG.A0N) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0222, code lost:
    
        r23 = p000X.C0RG.A0C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0224, code lost:
    
        if (r13 == null) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0226, code lost:
    
        r6 = r33.A0G;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0228, code lost:
    
        monitor-enter(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0229, code lost:
    
        r6.A00(r13);
        r6.A00.BUV(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0233, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0248, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x02dc, code lost:
    
        throw p000X.AnonymousClass001.A0P("Resized file is null but expected to be used");
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x02dd, code lost:
    
        monitor-exit(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x02de, code lost:
    
        if (r4 == null) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x02e4, code lost:
    
        if (r4.A07 > 0) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x02ea, code lost:
    
        if (r26 != 1) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x02ec, code lost:
    
        ((p000X.C117295fK) r2.get()).A0F(r8, A02(r24), p000X.AnonymousClass001.A0T("phase one file empty, falling back to normal upload"), r5, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0308, code lost:
    
        return com.facebook.fbservice.service.OperationResult.A02(p000X.EnumC37701k2.PHASE_ONE_TRANSCODING_ERROR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0309, code lost:
    
        r2 = (p000X.C49Y) r33.A04.get();
        r1 = p000X.AnonymousClass001.A08(p000X.AbstractC93724aA.A00(136));
        r1.putExtra("resource", r8);
        r2.Cur(r1);
        r2 = (p000X.C117295fK) r2.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x032d, code lost:
    
        switch(r23.intValue()) {
            case 1: goto L355;
            case 2: goto L354;
            case 3: goto L353;
            default: goto L345;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0330, code lost:
    
        r6 = com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset.UNKNOWN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0333, code lost:
    
        r3 = A02(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x033a, code lost:
    
        if (r26 == 2) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x033c, code lost:
    
        r0 = p000X.C117295fK.A00(r2, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0340, code lost:
    
        if (r0 == null) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0342, code lost:
    
        r2 = r0.A01;
        p000X.C117295fK.A03(r2, r0.A02, "compression_finish");
        r2.A0C("transcode_attempts", r5);
        r2.A0E(p000X.AbstractC50862Ofx.A00(279), r6);
        r2.A0E(p000X.AbstractC93724aA.A00(1552), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0367, code lost:
    
        return com.facebook.fbservice.service.OperationResult.A05(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0368, code lost:
    
        r6 = "failure_ignored";
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x036b, code lost:
    
        r6 = "results_discarded";
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x036e, code lost:
    
        r6 = "completed";
     */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) throws Exception {
        AbstractC48258MyA c46232LuQ;
        Integer num;
        int i;
        C7Qi c7QiA00;
        C7Qi c7QiA002;
        EnumC37701k2 enumC37701k2;
        String str;
        String str2 = c1nl.A06;
        if (!C18M.A00(255).equals(str2)) {
            throw AbstractC10760Rg.A04("Unknown operation type: ", str2);
        }
        String str3 = c1nl.A05;
        Bundle bundle = c1nl.A00;
        MediaResource mediaResourceA09 = (MediaResource) bundle.getParcelable("mediaResource");
        if (mediaResourceA09 == null) {
            enumC37701k2 = EnumC37701k2.OTHER;
            str = "MediaResource is null.";
        } else {
            C0M4 c0m4 = this.A06;
            c0m4.get();
            if (!C5VN.A04(mediaResourceA09)) {
                mediaResourceA09 = ((C5VN) c0m4.get()).A09(this.A01, mediaResourceA09);
            }
            if (C183888l0.A03(mediaResourceA09) || mediaResourceA09.A0R == C5VO.A03) {
                boolean z = bundle.getBoolean("transcode", false);
                boolean zA05 = C5VN.A05(mediaResourceA09);
                boolean z2 = bundle.getBoolean("trimEndToPreviousSyncPoint", false);
                int i2 = bundle.getInt("phase", -1);
                MediaResource mediaResourceA092 = null;
                if (zA05) {
                    c46232LuQ = new C46231LuP(this);
                    num = C0RG.A0C;
                } else if (z) {
                    c46232LuQ = new C46233LuR(this, z2, AnonymousClass001.A1P(i2, 1));
                    num = C0RG.A01;
                } else {
                    c46232LuQ = new C46232LuQ(this);
                    num = C0RG.A00;
                }
                try {
                    long j = bundle.getLong(AbstractC93724aA.A00(1130));
                    C0M4 c0m42 = this.A07;
                    C117295fK c117295fK = (C117295fK) c0m42.get();
                    if (i2 != 2 && (c7QiA002 = C117295fK.A00(c117295fK, mediaResourceA09)) != null) {
                        C2R7 c2r7 = c7QiA002.A01;
                        C117295fK.A03(c2r7, c7QiA002.A02, "compression_start");
                        c2r7.A0D("estimated_new_size", j);
                        c2r7.A0G("should_transcode", z);
                        c2r7.A0G("trimmed_or_cropped", C5VN.A08(mediaResourceA09));
                    }
                    Integer num2 = C0RG.A0Y;
                    boolean z3 = bundle.getBoolean("isOutOfSpace", false);
                    long j2 = mediaResourceA09.A07;
                    this.A05.get();
                    boolean zA1T = C18O.A1T((j2 > EFZ.A00() ? 1 : (j2 == EFZ.A00() ? 0 : -1)));
                    boolean zA06 = C5VN.A06(mediaResourceA09);
                    if ((!zA06 && !zA1T) || !z3) {
                        String str4 = "transcoded_video_larger";
                        C0M4 c0m43 = this.A0C;
                        c0m43.get();
                        FbUserSession fbUserSession = this.A01;
                        int iA08 = C18N.A08(C1CO.A08(), 36592614557025297L);
                        i = 0;
                        boolean z4 = false;
                        File fileA00 = null;
                        while (true) {
                            if (i >= iA08) {
                                break;
                            }
                            i++;
                            try {
                                if (str3 == null) {
                                    throw AnonymousClass001.A0L("Operation ID cannot be null");
                                }
                                fileA00 = c46232LuQ.A00(mediaResourceA09, str3);
                                num2 = C0RG.A01;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Throwable th) {
                                try {
                                    if (!(th instanceof Exception) && !(th instanceof UnsatisfiedLinkError)) {
                                        throw th;
                                    }
                                    if (i >= iA08) {
                                        NDS nds = (NDS) c0m43.get();
                                        if (C5VN.A06(mediaResourceA09)) {
                                            throw th;
                                        }
                                        long jA01 = j2;
                                        if (j2 == 0) {
                                            jA01 = ((L9O) nds.A01.get()).A01(mediaResourceA09.A0G);
                                            if (jA01 == 0) {
                                                throw th;
                                            }
                                        }
                                        if (!NDS.A00(fbUserSession, nds, jA01)) {
                                            throw th;
                                        }
                                        z4 = true;
                                    }
                                    str4 = "transcoding_failed";
                                    num2 = C0RG.A0N;
                                    if (C5VN.A07(mediaResourceA09) && !(!MediaResource.A1G.equals(mediaResourceA09.A0C)) && mediaResourceA09.A0E == null && !C5VN.A02(mediaResourceA09) && i + 1 == iA08 && num == C0RG.A01) {
                                        NDS nds2 = (NDS) c0m43.get();
                                        long j3 = mediaResourceA09.A08;
                                        if (j3 > 0) {
                                            long jA012 = j2;
                                            if (j2 == 0) {
                                                jA012 = ((L9O) nds2.A01.get()).A01(mediaResourceA09.A0G);
                                                if (jA012 == 0) {
                                                }
                                            }
                                            if (C18N.A1X(C1CO.A08(), 2342154148793223958L)) {
                                                if (NDS.A00(fbUserSession, nds2, (long) (jA012 * (mediaResourceA09.A00() / j3)))) {
                                                    c46232LuQ = new C46232LuQ(this);
                                                    num = C0RG.A00;
                                                }
                                            }
                                        }
                                    }
                                } catch (CancellationException e2) {
                                    e = e2;
                                    C117295fK c117295fK2 = (C117295fK) this.A07.get();
                                    if (i2 == 2 || (c7QiA00 = C117295fK.A00(c117295fK2, mediaResourceA09)) == null) {
                                        throw e;
                                    }
                                    C2R7 c2r72 = c7QiA00.A01;
                                    C117295fK.A03(c2r72, c7QiA00.A02, "compression_finish");
                                    c2r72.A0C("transcode_attempts", i);
                                    c2r72.A0E(AbstractC93724aA.A00(1014), AbstractC47210MeJ.A00(C0RG.A00));
                                    throw e;
                                } catch (Exception e3) {
                                    e = e3;
                                    ((C117295fK) this.A07.get()).A0F(mediaResourceA09, A02(num), e, i, i2);
                                    C18960nH.A06(C49334NmJ.class, "MediaUploadVideoResizeHandler_Exception", e);
                                    throw e;
                                }
                            }
                        }
                    } else {
                        ((C117295fK) c0m42.get()).A0F(mediaResourceA09, A02(num), AnonymousClass001.A0T("Not enough disk space to create new edited video."), 0, i2);
                        return OperationResult.A03(EnumC37701k2.OTHER, "Not enough disk space to create new edited video.");
                    }
                } catch (CancellationException e4) {
                    e = e4;
                    i = 0;
                } catch (Exception e5) {
                    e = e5;
                    i = 0;
                }
            } else {
                enumC37701k2 = EnumC37701k2.OTHER;
                str = "MediaResource is not a video.";
            }
        }
        return OperationResult.A03(enumC37701k2, str);
    }
}
