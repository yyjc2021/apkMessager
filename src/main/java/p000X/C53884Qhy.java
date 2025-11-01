package p000X;

import com.facebook.composer.media.ComposerMedia;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.inspiration.model.movableoverlay.InspirationTextParams;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.OriginalMediaData;
import com.facebook.photos.creativeediting.model.CreativeEditingData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Qhy */
/* loaded from: classes10.dex */
public final class C53884Qhy {
    public static InspirationEditingData A01;
    public final C273418w A00 = C273318u.A00(148327);

    public static final ComposerMedia A00(ComposerMedia composerMedia) {
        TMM tmm;
        MediaData mediaDataA01;
        OriginalMediaData originalMediaData;
        String string = null;
        if (composerMedia == null) {
            return null;
        }
        if (!AbstractC54084QoI.A01(composerMedia) || AbstractC54084QoI.A02(composerMedia)) {
            VideoCreativeEditingData videoCreativeEditingData = composerMedia.A0M;
            if (videoCreativeEditingData != null) {
                string = videoCreativeEditingData.A0N;
            }
        } else {
            string = composerMedia.A01().A03().toString();
        }
        C53925Qj2 c53925Qj2A00 = InspirationEditingData.A00(composerMedia.A0H);
        c53925Qj2A00.A0X = string;
        CreativeEditingData creativeEditingData = composerMedia.A0K;
        if (creativeEditingData != null) {
            tmm = new TMM(creativeEditingData);
            CreativeEditingData creativeEditingData2 = composerMedia.A0K;
            if (creativeEditingData2 != null && !AbstractC18580mU.A00(creativeEditingData2.A01, 1.0f) && (originalMediaData = (mediaDataA01 = composerMedia.A01()).originalMediaData) != null && !AbstractC18140lj.A0c(originalMediaData.A09, mediaDataA01.f3526id, false)) {
                tmm.A01 = 1.0f;
            }
        } else {
            tmm = new TMM();
        }
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53931QjA.A0H = new InspirationEditingData(c53925Qj2A00);
        c53931QjA.A0K = new CreativeEditingData(tmm);
        return new ComposerMedia(c53931QjA);
    }

    public static final C53925Qj2 A01(ComposerMedia composerMedia, C53884Qhy c53884Qhy, InspirationEditingData inspirationEditingData, boolean z) {
        MediaData mediaDataA01 = composerMedia.A01();
        C24750yX.A0C(mediaDataA01);
        float fA02 = AbstractC53800QbW.A02(mediaDataA01);
        C0M4 c0m4 = c53884Qhy.A00.A00;
        float fA06 = ((C54058QnI) c0m4.get()).A06();
        if (inspirationEditingData.A0P != null && fA02 > fA06 && AbstractC165607oQ.A01(fA02, fA06) > 0.001f) {
            ImmutableList immutableList = inspirationEditingData.A0U;
            if (!immutableList.isEmpty()) {
                boolean z2 = inspirationEditingData.A0d;
                if (!z ? z2 : !z2) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int iA08 = ((C54058QnI) c0m4.get()).A08();
                    C54058QnI c54058QnI = (C54058QnI) c0m4.get();
                    PersistableRect persistableRectAyP = inspirationEditingData.AyP();
                    C24750yX.A0C(persistableRectAyP);
                    PersistableRect persistableRectA0E = c54058QnI.A0E(AbstractC53947Qjd.A01(persistableRectAyP), composerMedia);
                    float f = persistableRectA0E.A00 - persistableRectA0E.A03;
                    float f2 = iA08;
                    int i = (int) ((f2 - f) / 2.0f);
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) c4ggA0e.next();
                        InspirationStickerParams inspirationStickerParams = inspirationOverlayParamsHolder.A00;
                        if (inspirationStickerParams != null) {
                            C53943QjU c53943QjU = new C53943QjU(inspirationStickerParams);
                            float f3 = inspirationStickerParams.A05;
                            c53943QjU.A05 = z ? ((f3 * f2) - i) / f : ((f3 * f) + i) / f2;
                            float f4 = inspirationStickerParams.A01;
                            c53943QjU.A01 = z ? (f4 * f2) / f : (f4 * f) / f2;
                            builder.add((Object) new InspirationOverlayParamsHolder(new InspirationStickerParams(c53943QjU), null));
                        }
                        InspirationTextParams inspirationTextParams = inspirationOverlayParamsHolder.A01;
                        if (inspirationTextParams != null) {
                            C53940QjN c53940QjN = new C53940QjN(inspirationTextParams);
                            float f5 = inspirationTextParams.A09;
                            c53940QjN.A09 = z ? ((f5 * f2) - i) / f : ((f5 * f) + i) / f2;
                            float f6 = inspirationTextParams.A01;
                            c53940QjN.A01 = z ? (f6 * f2) / f : (f6 * f) / f2;
                            builder.add((Object) new InspirationOverlayParamsHolder(null, new InspirationTextParams(c53940QjN)));
                        }
                    }
                    C53925Qj2 c53925Qj2 = new C53925Qj2(inspirationEditingData);
                    c53925Qj2.A0d = z;
                    c53925Qj2.A03(builder.build());
                    return c53925Qj2;
                }
            }
        }
        return new C53925Qj2(inspirationEditingData);
    }

    public final ImmutableList A02(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 1);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ComposerMedia composerMediaA00 = (ComposerMedia) c4ggA0e.next();
            InspirationEditingData inspirationEditingData = composerMediaA00.A0H;
            if (inspirationEditingData != null && inspirationEditingData.A0K != null) {
                C53931QjA c53931QjA = new C53931QjA(composerMediaA00);
                C53925Qj2 c53925Qj2A01 = A01(composerMediaA00, this, inspirationEditingData, true);
                c53925Qj2A01.A0K = null;
                composerMediaA00 = C53931QjA.A00(c53931QjA, c53925Qj2A01);
            }
            builderA0x.add((Object) composerMediaA00);
        }
        return C1C4.A01(builderA0x);
    }
}
