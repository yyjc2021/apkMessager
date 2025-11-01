package p000X;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.RBn */
/* loaded from: classes10.dex */
public final class C54578RBn implements InterfaceC56014RuK {
    public InterfaceC56024RuU A00;
    public C53734QZx A01;
    public C53783Qb5 A02;
    public QSX A03;
    public final /* synthetic */ C54579RBo A04;

    public C54578RBn(C54579RBo c54579RBo) {
        this.A04 = c54579RBo;
    }

    public final void A00(Context context, Surface surface, C53734QZx c53734QZx, QRt qRt, QSX qsx) {
        C24750yX.A0G(qsx, 4);
        C54579RBo c54579RBo = this.A04;
        this.A00 = c54579RBo.A03.A00(context, surface, null, c53734QZx, c54579RBo.A00, c54579RBo.A02, qRt, qsx);
        this.A01 = c53734QZx;
    }

    @Override // p000X.InterfaceC56014RuK
    public void A5n(MediaEffect mediaEffect, String str, String str2, int i) {
        C24750yX.A0G(str, 1);
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56024RuU.A5m(mediaEffect, str, str2, i);
    }

    @Override // p000X.InterfaceC56014RuK
    public RB6 ANo() {
        try {
            C53783Qb5 c53783Qb5 = this.A02;
            if (c53783Qb5 != null) {
                return c53783Qb5.A02(250000L);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        } catch (Throwable th) {
            C53734QZx c53734QZx = this.A01;
            if (c53734QZx == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A0Z("mMediaTranscodeParams.mDebugStats: ", c53734QZx.A0I), th);
        }
    }

    @Override // p000X.InterfaceC56014RuK
    public void AOV(String str) {
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56024RuU.AOV(str);
    }

    @Override // p000X.InterfaceC56014RuK
    public void AP3(long j) {
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56024RuU.AP3(j * 1000);
    }

    @Override // p000X.InterfaceC56014RuK
    public void AQh(String str) {
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56024RuU.AQh(str);
    }

    @Override // p000X.InterfaceC56014RuK
    public void AUb() {
        IllegalStateException illegalStateExceptionA00;
        QZR qzr = new QZR();
        C53783Qb5 c53783Qb5 = this.A02;
        if (c53783Qb5 != null) {
            try {
                c53783Qb5.A05();
            } finally {
                try {
                } catch (Throwable th) {
                }
            }
        }
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU != null) {
            interfaceC56024RuU.release();
        }
        qzr.A02();
    }

    @Override // p000X.InterfaceC56014RuK
    public String Am4() {
        C53783Qb5 c53783Qb5 = this.A02;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        MediaCodec mediaCodec = c53783Qb5.A05;
        String name = null;
        try {
            name = mediaCodec.getName();
            return name;
        } catch (IllegalStateException unused) {
            return name;
        }
    }

    @Override // p000X.InterfaceC56014RuK
    public MediaFormat B3l() {
        C53783Qb5 c53783Qb5 = this.A02;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        MediaFormat mediaFormat = c53783Qb5.A00;
        if (mediaFormat != null) {
            return mediaFormat;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56014RuK
    public int B3s() {
        C53734QZx c53734QZx = this.A01;
        if (c53734QZx != null) {
            return (c53734QZx.A0B + c53734QZx.A05) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0095 A[PHI: r12 r14 r32
      0x0095: PHI (r12v1 int) = (r12v0 int), (r12v8 int) binds: [B:123:0x003d, B:125:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r14v1 int) = (r14v0 int), (r14v6 int) binds: [B:123:0x003d, B:125:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r32v1 boolean) = (r32v0 boolean), (r32v3 boolean) binds: [B:123:0x003d, B:125:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x009b  */
    /* JADX WARN: Type inference failed for: r0v36, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.Qb5] */
    @Override // p000X.InterfaceC56014RuK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cim(Context context, C53733QZw c53733QZw, C53734QZx c53734QZx, C52400Pmg c52400Pmg, QSX qsx) throws P6F {
        int i;
        boolean z;
        C53783Qb5 c53783Qb5;
        int i2;
        EnumC52166Pdw enumC52166Pdw;
        C53783Qb5 c53783Qb5A07;
        C52872Pus c52872Pus;
        String str;
        MediaCodec mediaCodecCreateByCodecName;
        HashMap mapA0E;
        C24750yX.A0G(context, 0);
        C18O.A1M(c52400Pmg, 2, qsx);
        this.A03 = qsx;
        C52872Pus c52872Pus2 = c53734QZx.A0G;
        Pfp pfp = c52872Pus2 != null ? c52872Pus2.A02 : Pfp.A0B;
        int i3 = c53734QZx.A0C;
        if (i3 <= 0 || (i = c53734QZx.A0A) <= 0) {
            throw new P6F(AbstractC93744aC.A0v("Invalid dimensions: width=%d, height=%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(i3), c53734QZx.A0A), 2)));
        }
        C52550PpJ c52550PpJ = null;
        boolean z2 = false;
        int i4 = 1;
        int i5 = 256;
        int i6 = -1;
        int iA00 = c53734QZx.A00();
        int i7 = c53734QZx.A03;
        int i8 = c53734QZx.A02;
        if (c52872Pus2 != null) {
            i4 = c52872Pus2.A01;
            i5 = c52872Pus2.A00;
            z2 = true;
            if (c52872Pus2.A04) {
                c52550PpJ = new C52550PpJ();
                c52550PpJ.A02 = 7;
                c52550PpJ.A01 = 6;
                c52550PpJ.A00 = 2;
                z = true;
            } else {
                z = false;
            }
        }
        C54579RBo c54579RBo = this.A04;
        C54044Qmv c54044Qmv = c54579RBo.A00;
        boolean zA2I = qsx.A2I();
        if (c54044Qmv == null || (mapA0E = c54044Qmv.A0E(PfR.A05)) == null) {
            int i9 = c53734QZx.A0D;
            if (i9 != -1) {
                i6 = i9;
            }
        } else {
            Iterator itA11 = AnonymousClass001.A11(mapA0E);
            int i10 = 0;
            int i11 = 0;
            while (itA11.hasNext()) {
                Iterator itA00 = C53778Qax.A00((C53778Qax) itA11.next());
                while (itA00.hasNext()) {
                    if (AbstractC50863Ofy.A0W(itA00).A04(zA2I)) {
                        i10++;
                    }
                    i11++;
                }
            }
            if (i10 > 0 && i10 == i11 && qsx.A1u()) {
                i6 = 2;
            }
        }
        MediaFormat mediaFormatA00 = Q8U.A00(pfp, c52550PpJ, i6, i, i7, i5, i4, iA00, i8, i3, z2);
        Map map = c53734QZx.A0K;
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                mediaFormatA00.setInteger((String) entryA13.getKey(), AbstractC50864Ofz.A0F(entryA13));
            }
        }
        if (!z && c53733QZw != null && qsx.A1c()) {
            mediaFormatA00.setInteger("color-transfer", 3);
            mediaFormatA00.setInteger("color-standard", 1);
            mediaFormatA00.setInteger("color-range", 2);
        }
        try {
            if (!qsx.A0u() || (c52872Pus = c53734QZx.A0G) == null || (str = c52872Pus.A03) == null) {
                i2 = 6;
                C54048Qn3 c54048Qn3 = QYO.A01;
                String str2 = pfp.value;
                enumC52166Pdw = EnumC52166Pdw.A03;
                c53783Qb5A07 = c54048Qn3.A07(mediaFormatA00, enumC52166Pdw, qsx, str2, c53734QZx.A0I);
            } else {
                C54048Qn3 c54048Qn32 = QYO.A01;
                enumC52166Pdw = EnumC52166Pdw.A03;
                String str3 = c53734QZx.A0I;
                i2 = 6;
                try {
                    mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                    try {
                        mediaCodecCreateByCodecName = C54048Qn3.A02(mediaCodecCreateByCodecName, mediaFormatA00, enumC52166Pdw, c54048Qn32, qsx);
                        c53783Qb5A07 = mediaCodecCreateByCodecName;
                    } catch (Exception e) {
                        e = e;
                        Locale locale = Locale.US;
                        String strA02 = StrictModeDI.empty;
                        String strA03 = mediaCodecCreateByCodecName != 0 ? C54048Qn3.A03(mediaCodecCreateByCodecName, mediaFormatA00) : StrictModeDI.empty;
                        if (e instanceof MediaCodec.CodecException) {
                            strA02 = AbstractC54086QoK.A02((MediaCodec.CodecException) e);
                        }
                        throw C18N.A0r(C18N.A0x(locale, "media codec:%s, format:%s, input type:%s, codecName:%s, mediaCodecException:%s, debugInfo:", Arrays.copyOf(new Object[]{strA03, mediaFormatA00, enumC52166Pdw, str, strA02, str3}, 6)), e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    mediaCodecCreateByCodecName = 0;
                }
            }
            this.A02 = c53783Qb5A07;
            try {
                c53783Qb5A07.A04();
                QNM qnm = c54579RBo.A03;
                C53783Qb5 c53783Qb52 = this.A02;
                if (c53783Qb52 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC54086QoK.A09(C18O.A1W(c53783Qb52.A08, C0RG.A01), null);
                Surface surface = c53783Qb52.A06;
                if (surface == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A00 = qnm.A00(context, surface, c53733QZw, c53734QZx, c54044Qmv, c54579RBo.A02, null, qsx);
                this.A01 = c53734QZx;
            } catch (Exception e3) {
            }
        } catch (Throwable th) {
            if (qsx.A1b() && (c53783Qb5 = this.A02) != null) {
                try {
                    c53783Qb5.A05();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cmx(RB6 rb6) {
        C53783Qb5 c53783Qb5 = this.A02;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        c53783Qb5.A07(rb6, c53783Qb5.A0B);
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cob(MediaEffect mediaEffect, String str, String str2) {
        C24750yX.A0G(str, 1);
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56024RuU.Coa(mediaEffect, str, str2);
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cpy(long j) {
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56024RuU.APg(j * 1000);
    }

    @Override // p000X.InterfaceC56014RuK
    public void DAq() {
        C53783Qb5 c53783Qb5 = this.A02;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC54086QoK.A09(C18O.A1W(c53783Qb5.A08, C0RG.A01), null);
        c53783Qb5.A05.signalEndOfInputStream();
    }

    @Override // p000X.InterfaceC56014RuK
    public void flush() {
        InterfaceC56024RuU interfaceC56024RuU = this.A00;
        if (interfaceC56024RuU == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56024RuU.flush();
    }
}
