package p000X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.os.SystemClock;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.FileDescriptor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QRJ {
    public static HashSet A0E = AnonymousClass001.A0x();
    public long A00;
    public Qm7 A01;
    public C52849PuT A02;
    public C52888PvA A03;
    public C54055QnF A04;
    public C51801P3g A05;
    public InterfaceC56101Rvr A06;
    public QYE A07;
    public C53786QbC A08;
    public C53759QaS A09;
    public InterfaceC55867RrL A0A;
    public volatile CameraDevice A0B;
    public volatile boolean A0C;
    public volatile boolean A0D;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ff  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.P3g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C53759QaS A00(CaptureRequest.Builder builder, OYO oyo, C54482R7p c54482R7p, InterfaceC56020RuQ interfaceC56020RuQ, FileDescriptor fileDescriptor, String str, int i, int i2, int i3, long j, boolean z) throws NumberFormatException {
        C54055QnF c54055QnF;
        ?? r3;
        int i4;
        int i5;
        int i6;
        int iIntValue;
        InterfaceC55867RrL interfaceC55867RrLBNT;
        C52888PvA c52888PvA;
        C53759QaS c53759QaSDCu;
        C54055QnF c54055QnF2;
        InterfaceC55937Rso interfaceC55937Rso;
        C51801P3g c51801P3g;
        Integer num;
        EncoderProfiles encoderProfilesA00;
        int codec;
        this.A02.A01("Method recordVideo() must run on the Optic Background Thread.");
        if (this.A0B == null || this.A07 == null || this.A05 == null || (c54055QnF = this.A04) == null || this.A03 == null) {
            throw AnonymousClass001.A0P("Cannot start recording video, camera is closed");
        }
        if (this.A06 == null) {
            throw AnonymousClass001.A0P("Cannot setup media recorder, trying to setup camera params without a StartupSettings.");
        }
        long[] jArr = new long[1];
        c54055QnF.A0C(jArr, z);
        C51801P3g c51801P3g2 = this.A05;
        C53393QFe c53393QFe = AbstractC53883Qhv.A0B;
        int i7 = 3;
        if (AbstractC50865Og0.A0D(c53393QFe, c51801P3g2) != 0 && builder != null) {
            C53735QZy c53735QZy = new C53735QZy();
            C53735QZy.A00(c53393QFe, c53735QZy, 3);
            this.A05.A06(c53735QZy.A01());
            r3 = this.A05;
            AbstractC53614QSz.A01(builder, r3, this.A07, 0);
            this.A04.A07();
        }
        C06D.A02(builder);
        AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_CAPTURE_INTENT, 3);
        if (this.A05 == null) {
            throw AnonymousClass001.A0P("Cannot start recording video, camera is closed");
        }
        if (this.A06 == null) {
            throw AnonymousClass001.A0P("Cannot setup media recorder, trying to setup camera params without a StartupSettings.");
        }
        Qm7 qm7 = this.A01;
        try {
            r3 = i;
            i4 = Integer.parseInt(Qm7.A01(qm7, r3).A02);
            i5 = r3;
        } catch (CameraAccessException unused) {
            AbstractC54007Qlg.A02("CameraInventory", "Failed to load CameraInfo to obtain camera id");
            i4 = 0;
            i5 = r3;
        }
        CamcorderProfile camcorderProfile = CamcorderProfile.get(i4, 1);
        try {
            i6 = Integer.parseInt(Qm7.A01(qm7, i5).A02);
        } catch (CameraAccessException unused2) {
            AbstractC54007Qlg.A02("CameraInventory", "Failed to load CameraInfo to obtain camera id");
            i6 = 0;
        }
        QYE qye = this.A07;
        C06D.A02(qye);
        try {
            HashMap map = new HashMap(7);
            AbstractC44810L6p.A1M("camera_id", map, i6);
            AbstractC44810L6p.A1M(AbstractC165597oP.A00(447), map, i5);
            AbstractC44810L6p.A1M("requested_quality", map, 1);
            AbstractC44810L6p.A1M("profile_suggested_codec", map, camcorderProfile.videoCodec);
            AbstractC44810L6p.A1O("is_camera_hlg_supported", map, AbstractC50864Ofz.A1a(QYE.A0P, qye));
            HashSet hashSet = A0E;
            Integer numValueOf = Integer.valueOf(i6);
            if (!hashSet.contains(numValueOf)) {
                hashSet.add(numValueOf);
                List listA13 = AbstractC50863Ofy.A13(QYE.A0w, qye);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                for (int i8 = 0; i8 < listA13.size(); i8++) {
                    sbA0k.append(String.valueOf(listA13.get(i8)));
                    if (i8 < AnonymousClass001.A05(listA13)) {
                        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    }
                }
                String string = sbA0k.toString();
                if (string.isEmpty()) {
                    string = "none";
                }
                map.put("supported_dynamic_profiles", string);
                HashMap mapA0w = AnonymousClass001.A0w();
                for (C52752Psn c52752Psn : Q6L.A00(i6)) {
                    if (Build.VERSION.SDK_INT >= 33 && (encoderProfilesA00 = c52752Psn.A00()) != null) {
                        for (EncoderProfiles.VideoProfile videoProfile : encoderProfilesA00.getVideoProfiles()) {
                            if (videoProfile != null && ((codec = videoProfile.getCodec()) == 5 || codec == 8)) {
                                int hdrFormat = videoProfile.getHdrFormat();
                                String string2 = Integer.toString(codec);
                                AbstractC93734aB.A1U(string2, mapA0w, Boolean.TRUE.equals(mapA0w.getOrDefault(string2, false)) || hdrFormat != 0);
                            }
                        }
                    }
                }
                map.put("hdr_codecs", !mapA0w.isEmpty() ? AbstractC44811L6q.A0j(mapA0w) : "not found");
            }
            AbstractC93744aC.A1M((Boolean) qye.A02(QYE.A0Y), "is_realtime_timestamp_supported", map);
            AbstractC54007Qlg.A00(45, i5, map);
        } catch (Exception unused3) {
        }
        C06D.A02(this.A05);
        C51801P3g c51801P3g3 = this.A05;
        C53393QFe c53393QFe2 = AbstractC53883Qhv.A0z;
        Object objA05 = c51801P3g3.A05(c53393QFe2);
        C51801P3g c51801P3g4 = this.A05;
        if (objA05 == null) {
            c53393QFe2 = AbstractC53883Qhv.A0r;
        }
        C53992Qki c53992Qki = (C53992Qki) AbstractC50863Ofy.A0l(c53393QFe2, c51801P3g4);
        camcorderProfile.videoCodec = 2;
        camcorderProfile.videoFrameWidth = c53992Qki.A02;
        camcorderProfile.videoFrameHeight = c53992Qki.A01;
        QYE qye2 = this.A07;
        C06D.A02(qye2);
        boolean zA1a = AbstractC50864Ofz.A1a(QYE.A0r, qye2);
        int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0x, this.A05);
        if (zA1a) {
            iA0D /= SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        }
        camcorderProfile.videoFrameRate = iA0D;
        InterfaceC56101Rvr interfaceC56101Rvr = this.A06;
        if (!(interfaceC56101Rvr instanceof P3O) || (num = ((P3O) interfaceC56101Rvr).A01) == null) {
            Object objAWK = interfaceC56101Rvr.AWK(InterfaceC56101Rvr.A0c);
            if (objAWK.equals(PfD.HIGH)) {
                iIntValue = 5000000;
            } else {
                if (!objAWK.equals(PfD.MEDIUM)) {
                    if (objAWK.equals(PfD.LOW)) {
                        iIntValue = 1000000;
                    }
                    if (AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0G, this.A06)) {
                        camcorderProfile.audioChannels = 2;
                    }
                    C06D.A02(interfaceC56020RuQ);
                    interfaceC55867RrLBNT = interfaceC56020RuQ.BNT();
                    this.A0A = interfaceC55867RrLBNT;
                    if (interfaceC55867RrLBNT == null) {
                        R8Q r8q = new R8Q();
                        r8q.A00 = new N2I(oyo);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0A = r8q;
                    }
                    c52888PvA = this.A03;
                    c52888PvA.A09.A06("Method setFocusModeForVideo() must run on the Optic Background Thread.");
                    if (c52888PvA.A01 != null && c52888PvA.A00 != null && (c54055QnF2 = c52888PvA.A05) != null && builder != null && c52888PvA.A08 != null && (interfaceC55937Rso = c54055QnF2.A0B) != null) {
                        c52888PvA.A0E = true;
                        if (!c52888PvA.A0C) {
                            c52888PvA.A00();
                        } else if (AbstractC50864Ofz.A1a(QYE.A0I, c52888PvA.A08)) {
                            c51801P3g = c52888PvA.A07;
                            if (c51801P3g == null) {
                            }
                        } else if (AbstractC50864Ofz.A1a(QYE.A0H, c52888PvA.A08)) {
                            i7 = 4;
                            c51801P3g = c52888PvA.A07;
                            if (c51801P3g == null) {
                                C53393QFe c53393QFe3 = AbstractC53883Qhv.A0f;
                                if (c51801P3g.A05(c53393QFe3) == null || AnonymousClass001.A01(c52888PvA.A07.A05(c53393QFe3)) != 1) {
                                    AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_AF_TRIGGER, 2);
                                    interfaceC55937Rso.AEL(builder.build(), c54482R7p);
                                }
                                AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_AF_MODE, i7);
                                AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_AF_TRIGGER, 0);
                                interfaceC55937Rso.D46(builder.build(), c54482R7p);
                            }
                        }
                    }
                    if (str == null) {
                        InterfaceC55867RrL interfaceC55867RrL = this.A0A;
                        int iA05 = this.A01.A05(i5, i2, i3);
                        boolean zA1a2 = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0N, this.A05);
                        C54055QnF c54055QnF3 = this.A04;
                        if (c54055QnF3 != null) {
                            boolean z2 = c54055QnF3.A0R;
                            c53759QaSDCu = interfaceC55867RrL.DCv(camcorderProfile, str, jArr, i5, iA05, true, zA1a2, z2, z);
                        }
                    } else {
                        if (fileDescriptor == null) {
                            throw AnonymousClass001.A0L("Cannot start recording video, both filePath and fileDescriptor cannot be null, one must contain a valid value");
                        }
                        InterfaceC55867RrL interfaceC55867RrL2 = this.A0A;
                        int iA052 = this.A01.A05(i5, i2, i3);
                        boolean zA1a3 = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0N, this.A05);
                        C54055QnF c54055QnF4 = this.A04;
                        if (c54055QnF4 != null) {
                            boolean z3 = c54055QnF4.A0R;
                            c53759QaSDCu = interfaceC55867RrL2.DCu(camcorderProfile, fileDescriptor, i5, iA052, true, zA1a3, z3);
                        }
                    }
                    this.A09 = c53759QaSDCu;
                    this.A09 = c53759QaSDCu;
                    C06D.A02(c53759QaSDCu);
                    c53759QaSDCu.A02(C53759QaS.A0W, Long.valueOf(j));
                    return this.A09;
                }
                iIntValue = 3000000;
            }
        } else {
            iIntValue = num.intValue();
        }
        camcorderProfile.videoBitRate = iIntValue;
        if (AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0G, this.A06)) {
        }
        C06D.A02(interfaceC56020RuQ);
        interfaceC55867RrLBNT = interfaceC56020RuQ.BNT();
        this.A0A = interfaceC55867RrLBNT;
        if (interfaceC55867RrLBNT == null) {
        }
        c52888PvA = this.A03;
        c52888PvA.A09.A06("Method setFocusModeForVideo() must run on the Optic Background Thread.");
        if (c52888PvA.A01 != null) {
            c52888PvA.A0E = true;
            if (!c52888PvA.A0C) {
            }
        }
        if (str == null) {
        }
        this.A09 = c53759QaSDCu;
        this.A09 = c53759QaSDCu;
        C06D.A02(c53759QaSDCu);
        c53759QaSDCu.A02(C53759QaS.A0W, Long.valueOf(j));
        return this.A09;
    }

    public Exception A01(String str) {
        this.A02.A01("Method stopVideoRecording() must be run on the background thread.");
        InterfaceC55867RrL interfaceC55867RrL = this.A0A;
        if (interfaceC55867RrL != null) {
            try {
                interfaceC55867RrL.DDR(str);
                e = null;
            } catch (Exception e) {
                e = e;
            }
            this.A0A = null;
        } else {
            e = null;
        }
        this.A09 = null;
        this.A0D = false;
        this.A0C = false;
        return e;
    }

    public void A02(final CaptureRequest.Builder builder, QQJ qqj, final OYO oyo, final C54482R7p c54482R7p, final InterfaceC56020RuQ interfaceC56020RuQ, final FileDescriptor fileDescriptor, final String str, final int i, final int i2, final int i3, final boolean z, boolean z2) {
        Exception excA0W;
        C54055QnF c54055QnF = this.A04;
        if (c54055QnF == null || !c54055QnF.A0S || this.A05 == null) {
            StringBuilder sbA0n = AnonymousClass001.A0n(this.A04 == null ? "PreviewController is null" : "Preview has not started");
            sbA0n.append(", mCameraSettings:");
            excA0W = C18O.A0W("Cannot start recording video, camera is not ready or has been closed: ", AnonymousClass001.A0b(this.A05, sbA0n));
        } else if (this.A0D) {
            excA0W = AnonymousClass001.A0P("Cannot start recording video, there is a video already being recorded");
        } else {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (str != null || fileDescriptor != null) {
                this.A0D = true;
                this.A0C = z;
                this.A08.A00(new P3X(builder, qqj, this, c54482R7p, z2), AbstractC36434HSp.A00(403), new Callable() { // from class: X.RY6
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        QRJ qrj = this;
                        FileDescriptor fileDescriptor2 = fileDescriptor;
                        String str2 = str;
                        int i4 = i;
                        int i5 = i2;
                        int i6 = i3;
                        InterfaceC56020RuQ interfaceC56020RuQ2 = interfaceC56020RuQ;
                        OYO oyo2 = oyo;
                        return qrj.A00(builder, oyo2, c54482R7p, interfaceC56020RuQ2, fileDescriptor2, str2, i4, i5, i6, jElapsedRealtime, z);
                    }
                });
                return;
            }
            excA0W = AnonymousClass001.A0L("Cannot start recording video, both filePath and fileDescriptor cannot be null, one must contain a valid value");
        }
        qqj.A03(excA0W);
    }
}
