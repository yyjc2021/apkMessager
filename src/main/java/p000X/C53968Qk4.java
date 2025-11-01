package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qk4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53968Qk4 {
    public static final ImmutableSet A00;
    public static final ImmutableList A01;
    public static final ImmutableMap A02;
    public static final ImmutableSet A03;
    public static final ImmutableSet A04;
    public static final ImmutableSet A05;

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03("OMX.ittiam.video.encoder.avc", "OMX.Exynos.avc.enc");
        C24750yX.A0C(immutableSetA03);
        A03 = immutableSetA03;
        ImmutableMap immutableMapA16 = ECF.A16(ECF.A15(), "OMX.qcom.video.encoder.avc", 21);
        C24750yX.A0C(immutableMapA16);
        A02 = immutableMapA16;
        C1F6 c1f6 = new C1F6();
        c1f6.A08("OMX.qcom.video.decoder.avc");
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        A05 = immutableSetBuild;
        ImmutableSet immutableSetA032 = ImmutableSet.A03("OMX.ittiam.video.decoder.avc", "OMX.Exynos.AVC.Decoder");
        C24750yX.A0C(immutableSetA032);
        A00 = immutableSetA032;
        ImmutableSet immutableSetA05 = ImmutableSet.A05("GT-S6812i", "GT-I8552", "GT-I8552B", "GT-I8262B");
        C24750yX.A0C(immutableSetA05);
        A04 = immutableSetA05;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) "OMX.SEC.AVC.Encoder", (Object) "OMX.SEC.avc.enc");
        C24750yX.A0C(immutableListM412of);
        A01 = immutableListM412of;
    }

    public static final RA0 A00(MediaCodec mediaCodec, MediaFormat mediaFormat, Surface surface) {
        try {
            mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
            boolean z = surface != null;
            Integer num = C0RG.A00;
            RA0 ra0 = new RA0();
            ra0.A02 = num;
            ra0.A00 = mediaCodec;
            ra0.A01 = null;
            ra0.A03 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ra0;
        } catch (IllegalStateException unused) {
            throw C18O.A0W("codec name:", mediaCodec.getName());
        }
    }

    public static final boolean A01(String str) {
        C24750yX.A0G(str, 0);
        return str.equals(Q8A.A00(C0RG.A0C)) || str.equals(Q8A.A00(C0RG.A0N)) || str.equals(Q8A.A00(C0RG.A0j)) || str.equals(Q8A.A00(C0RG.A0Y)) || str.equals(Q8A.A00(C0RG.A00));
    }
}
