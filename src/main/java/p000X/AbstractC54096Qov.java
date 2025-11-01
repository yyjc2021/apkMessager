package p000X;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.inspiration.genai.aiexpander.model.AIExpanderImage;
import com.facebook.inspiration.magicmontage.model.InspirationMagicMontageData;
import com.facebook.inspiration.model.DownloadRemoteMediaInUEGModel;
import com.facebook.inspiration.model.InspirationAIBackdropData;
import com.facebook.inspiration.model.InspirationAIExpanderData;
import com.facebook.inspiration.model.InspirationAiImagineData;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.inspiration.model.InspirationState;
import com.facebook.inspiration.model.InspirationVideoPlaybackState;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.inspiration.model.movableoverlay.InspirationTextParams;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.inspiration.model.InspirationProcessedMediaData;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.OriginalMediaData;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Qov */
/* loaded from: classes10.dex */
public abstract class AbstractC54096Qov {
    public static final Uri A00(ComposerMedia composerMedia) {
        MediaData mediaDataA01;
        if (composerMedia == null || (mediaDataA01 = composerMedia.A01()) == null) {
            return null;
        }
        return mediaDataA01.A03();
    }

    public static final Pit A01(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        return AbstractC54084QoI.A03(A02(interfaceC55644Rm7)) ? Pit.VIDEO : AbstractC54084QoI.A01(A02(interfaceC55644Rm7)) ? Pit.PHOTO : Pit.UNKNOWN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ComposerMedia A02(InterfaceC55644Rm7 interfaceC55644Rm7) {
        InspirationState inspirationStateAtf;
        int i;
        if (interfaceC55644Rm7 == null || (inspirationStateAtf = ((InterfaceC55659RmM) interfaceC55644Rm7).Atf()) == null || (i = inspirationStateAtf.A04) < 0) {
            return null;
        }
        ImmutableList immutableListAyH = interfaceC55644Rm7.AyH();
        if (i < immutableListAyH.size()) {
            return (ComposerMedia) immutableListAyH.get(i);
        }
        return null;
    }

    public static final InspirationOverlayParamsHolder A03(InterfaceC55644Rm7 interfaceC55644Rm7, PhX phX) {
        InspirationEditingData inspirationEditingData;
        ImmutableList immutableList;
        C24750yX.A0G(interfaceC55644Rm7, 0);
        ComposerMedia composerMediaA02 = A02(interfaceC55644Rm7);
        Object obj = null;
        if (composerMediaA02 == null || (inspirationEditingData = composerMediaA02.A0H) == null || (immutableList = inspirationEditingData.A0U) == null) {
            return null;
        }
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InspirationStickerParams inspirationStickerParams = ((InspirationOverlayParamsHolder) next).A00;
            if (inspirationStickerParams != null && inspirationStickerParams.A01() == phX) {
                obj = next;
                break;
            }
        }
        return (InspirationOverlayParamsHolder) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0065 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MediaItem A04(Uri uri, C174378Ce c174378Ce, OriginalMediaData originalMediaData, C53910QiS c53910QiS, String str, String str2, String str3, long j) throws IOException {
        int i;
        int i2;
        int i3;
        boolean z;
        C24750yX.A0G(c53910QiS, 0);
        Integer num = C0RG.A00;
        MediaItem mediaItemA01 = c53910QiS.A01(uri, originalMediaData, num, num, str, str2, str3, false);
        if (mediaItemA01 == null) {
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource((Context) null, uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                i = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : 0;
            } catch (RuntimeException e) {
                e = e;
                i = 0;
            }
            try {
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                i2 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : 0;
                try {
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                    i3 = strExtractMetadata3 != null ? Integer.parseInt(strExtractMetadata3) : 0;
                } catch (RuntimeException e2) {
                    e = e2;
                    C18960nH.A0R("InspirationAttachmentUtil", e, "Exception thrown while extracting video metadata.");
                    mediaMetadataRetriever.release();
                    i3 = 0;
                    if (i <= 0) {
                    }
                    MediaData mediaData = mediaItemA01.A00;
                    C24750yX.A0G(mediaData, 0);
                    QlH qlH = new QlH(mediaData);
                    qlH.A08 = i;
                    qlH.A05 = i2;
                    qlH.A07 = i3;
                    qlH.A02 = AbstractC53800QbW.A00(i, i2, i3);
                    qlH.A0D = j;
                    qlH.A0G = originalMediaData;
                    return AbstractC50866Og1.A0S(qlH);
                }
            } catch (RuntimeException e3) {
                e = e3;
                i2 = 0;
                C18960nH.A0R("InspirationAttachmentUtil", e, "Exception thrown while extracting video metadata.");
                mediaMetadataRetriever.release();
                i3 = 0;
                if (i <= 0) {
                    i2 = c174378Ce.A00;
                    i = c174378Ce.A01;
                    z = false;
                    if (i2 > i) {
                    }
                    if (z) {
                    }
                    i3 = z ? 90 : 0;
                    if (i > 0) {
                    }
                    throw C18N.A0k();
                }
                MediaData mediaData2 = mediaItemA01.A00;
                C24750yX.A0G(mediaData2, 0);
                QlH qlH2 = new QlH(mediaData2);
                qlH2.A08 = i;
                qlH2.A05 = i2;
                qlH2.A07 = i3;
                qlH2.A02 = AbstractC53800QbW.A00(i, i2, i3);
                qlH2.A0D = j;
                qlH2.A0G = originalMediaData;
                return AbstractC50866Og1.A0S(qlH2);
            }
            if (i <= 0 || i2 <= 0) {
                i2 = c174378Ce.A00;
                i = c174378Ce.A01;
                z = false;
                if (i2 > i) {
                    z = true;
                    i = i2;
                }
                if (z) {
                    i2 = i;
                }
                i3 = z ? 90 : 0;
                if (i > 0 || i2 <= 0) {
                    throw C18N.A0k();
                }
            }
            MediaData mediaData22 = mediaItemA01.A00;
            C24750yX.A0G(mediaData22, 0);
            QlH qlH22 = new QlH(mediaData22);
            qlH22.A08 = i;
            qlH22.A05 = i2;
            qlH22.A07 = i3;
            qlH22.A02 = AbstractC53800QbW.A00(i, i2, i3);
            qlH22.A0D = j;
            qlH22.A0G = originalMediaData;
            return AbstractC50866Og1.A0S(qlH22);
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    public static final MediaData A05(ComposerMedia composerMedia) {
        MediaData mediaData;
        if (composerMedia == null) {
            return null;
        }
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        if (inspirationEditingData != null && (mediaData = inspirationEditingData.A0P) != null) {
            return mediaData;
        }
        MediaData mediaDataA01 = composerMedia.A01();
        C24750yX.A0C(mediaDataA01);
        return mediaDataA01;
    }

    public static final MediaData A06(ComposerMedia composerMedia) {
        if (composerMedia == null) {
            return null;
        }
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        if (!A0V(inspirationEditingData)) {
            return A05(composerMedia);
        }
        if (inspirationEditingData == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InspirationProcessedMediaData inspirationProcessedMediaData = inspirationEditingData.A0L;
        if (inspirationProcessedMediaData != null) {
            return inspirationProcessedMediaData.A00;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    public static final MediaData A07(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        ComposerMedia composerMediaA02 = A02(interfaceC55644Rm7);
        if (composerMediaA02 != null) {
            return composerMediaA02.A01();
        }
        return null;
    }

    public static final ImmutableList A08(ComposerMedia composerMedia, InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        return A09(composerMedia, interfaceC55644Rm7.AyH(), ((InterfaceC55659RmM) interfaceC55644Rm7).Atf().A04);
    }

    public static final ImmutableList A09(ComposerMedia composerMedia, ImmutableList immutableList, int i) {
        C24750yX.A0G(immutableList, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = immutableList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != i) {
                builder.add(immutableList.get(i2));
            } else {
                builder.add((Object) composerMedia);
            }
        }
        return C1C4.A01(builder);
    }

    public static final ImmutableList A0A(InterfaceC55644Rm7 interfaceC55644Rm7) {
        MediaData mediaDataA01;
        C24750yX.A0G(interfaceC55644Rm7, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(interfaceC55644Rm7.AyH());
        while (c4ggA0e.hasNext()) {
            ComposerMedia composerMedia = (ComposerMedia) c4ggA0e.next();
            InspirationEditingData inspirationEditingData = composerMedia.A0H;
            if (inspirationEditingData == null || (mediaDataA01 = inspirationEditingData.A0P) == null) {
                mediaDataA01 = composerMedia.A01();
                C24750yX.A0C(mediaDataA01);
            }
            builder.add((Object) new MediaItem(mediaDataA01));
        }
        return C1C4.A01(builder);
    }

    public static final String A0B(InterfaceC55644Rm7 interfaceC55644Rm7) {
        String str;
        C24750yX.A0G(interfaceC55644Rm7, 0);
        MediaData mediaDataA07 = A07(interfaceC55644Rm7);
        if (mediaDataA07 == null || (str = mediaDataA07.f3526id) == null) {
            return null;
        }
        return Integer.valueOf(str.hashCode()).toString();
    }

    public static final String A0C(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        MediaData mediaDataA07 = A07(interfaceC55644Rm7);
        return mediaDataA07 != null ? String.valueOf(Math.abs(mediaDataA07.f3526id.hashCode())) : "unknown_media_default_id";
    }

    public static final void A0D(ComposerMedia composerMedia, InterfaceC55644Rm7 interfaceC55644Rm7, PhT phT, InterfaceC55667RmU interfaceC55667RmU) {
        ImmutableList immutableListA09;
        C24750yX.A0I(interfaceC55667RmU, interfaceC55644Rm7);
        if (composerMedia == null) {
            C18960nH.A0F("InspirationAttachmentUtil", "Attempted to update ComposerMedia with nothing.");
            return;
        }
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        InspirationState inspirationStateAtf = ((InterfaceC55659RmM) interfaceC55644Rm7).Atf();
        int iA00 = C54073Qnk.A00(phT, inspirationStateAtf.A01);
        InspirationMediaState inspirationMediaState = composerMedia.A0I;
        C53727QZq c53727QZq = inspirationMediaState != null ? new C53727QZq(inspirationMediaState) : new C53727QZq();
        c53727QZq.A00(phT);
        c53727QZq.A01(composerMedia.A01().A03().toString());
        c53727QZq.A01 = iA00;
        c53727QZq.A07 = null;
        c53727QZq.A0A = "CAMERA".equals(PxT.A00(phT));
        c53931QjA.A0I = new InspirationMediaState(c53727QZq);
        ComposerMedia composerMedia2 = new ComposerMedia(c53931QjA);
        if (composerMedia2.A0I == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListAyH = interfaceC55644Rm7.AyH();
        if (immutableListAyH.isEmpty()) {
            immutableListA09 = ImmutableList.m411of((Object) composerMedia2);
            C24750yX.A0C(immutableListA09);
        } else {
            immutableListA09 = A09(composerMedia2, immutableListAyH, inspirationStateAtf.A04);
        }
        ((InterfaceC55645Rm8) interfaceC55667RmU).D1A(immutableListA09);
    }

    public static final void A0E(InterfaceC55644Rm7 interfaceC55644Rm7, InterfaceC55662RmP interfaceC55662RmP) {
        C24750yX.A0G(interfaceC55644Rm7, 2);
        InspirationVideoPlaybackState inspirationVideoPlaybackStateAti = ((InterfaceC55661RmO) interfaceC55644Rm7).Ati();
        boolean z = !inspirationVideoPlaybackStateAti.A02;
        C53686QWu c53686QWu = new C53686QWu(inspirationVideoPlaybackStateAti);
        c53686QWu.A02 = z;
        interfaceC55662RmP.D0C(new InspirationVideoPlaybackState(c53686QWu));
    }

    public static final void A0F(C53925Qj2 c53925Qj2, MediaItem mediaItem) {
        c53925Qj2.A0P = mediaItem.A00;
        c53925Qj2.A0L = null;
        c53925Qj2.A0a = null;
        c53925Qj2.A02(C53939QjM.A06);
        c53925Qj2.A0N = null;
        c53925Qj2.A0W = null;
        c53925Qj2.A06 = null;
        c53925Qj2.A07 = null;
        c53925Qj2.A08 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0G(FbUserSession fbUserSession, InterfaceC56063RvD interfaceC56063RvD, InterfaceC56063RvD interfaceC56063RvD2) {
        boolean z;
        PhY phYApY;
        boolean z2;
        C53927Qj4 c53927Qj4;
        InspirationAiImagineData inspirationAiImagineData;
        InspirationAiImagineData inspirationAiImagineData2;
        InspirationAIBackdropData inspirationAIBackdropData;
        InspirationAIBackdropData inspirationAIBackdropData2;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(interfaceC56063RvD, interfaceC56063RvD2);
        InspirationState inspirationStateAtf = ((InterfaceC55659RmM) interfaceC56063RvD).Atf();
        int i = inspirationStateAtf.A04;
        InspirationState inspirationStateAtf2 = ((InterfaceC55659RmM) interfaceC56063RvD2).Atf();
        if (i == inspirationStateAtf2.A04) {
            InspirationConfiguration inspirationConfiguration = interfaceC56063RvD2.Afo().A11;
            if (((InterfaceC55652RmF) interfaceC56063RvD2).AtS().A02() != Pg7.A0L) {
                z = false;
                PhY phYApY2 = inspirationStateAtf2.ApY();
                C24750yX.A0C(phYApY2);
                phYApY = inspirationStateAtf.ApY();
                C24750yX.A0C(phYApY);
                boolean zA1W = C18O.A1W(phYApY2, PhY.A17);
                PhY phY = PhY.A02;
                boolean z3 = phYApY2 != phY || (phYApY == phY && phYApY2 == PhY.A0e);
                if (phYApY != PhY.A0h) {
                    boolean z4 = phYApY2 == PhY.A0e;
                    if (inspirationConfiguration == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (AbstractC52998Pxa.A00(inspirationConfiguration) && ((InterfaceC55654RmH) interfaceC56063RvD2).AtZ().A0C != null) {
                        z2 = true;
                        if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36322340853861189L)) {
                        }
                        DownloadRemoteMediaInUEGModel downloadRemoteMediaInUEGModel = inspirationConfiguration.A0M;
                        boolean zA1W2 = C18O.A1W(downloadRemoteMediaInUEGModel == null ? downloadRemoteMediaInUEGModel.A00() : null, PhT.A0M);
                        c53927Qj4 = QS8.A02;
                        return c53927Qj4.A02(fbUserSession, interfaceC56063RvD2) ? true : true;
                    }
                    z2 = false;
                    DownloadRemoteMediaInUEGModel downloadRemoteMediaInUEGModel2 = inspirationConfiguration.A0M;
                    boolean zA1W22 = C18O.A1W(downloadRemoteMediaInUEGModel2 == null ? downloadRemoteMediaInUEGModel2.A00() : null, PhT.A0M);
                    c53927Qj4 = QS8.A02;
                    if (c53927Qj4.A02(fbUserSession, interfaceC56063RvD2) && !c53927Qj4.A05(interfaceC56063RvD2)) {
                        InterfaceC55644Rm7 interfaceC55644Rm7 = (InterfaceC55644Rm7) interfaceC56063RvD;
                        InterfaceC55644Rm7 interfaceC55644Rm72 = (InterfaceC55644Rm7) interfaceC56063RvD2;
                        C18O.A1K(interfaceC55644Rm7, 0, interfaceC55644Rm72);
                        if (A0K(interfaceC55644Rm72) && A0K(interfaceC55644Rm7)) {
                            InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC55644Rm72;
                            InterfaceC55659RmM interfaceC55659RmM2 = (InterfaceC55659RmM) interfaceC55644Rm7;
                            if (A0V(AbstractC53797QbT.A00(interfaceC55659RmM)) != A0V(AbstractC53797QbT.A00(interfaceC55659RmM2))) {
                                return true;
                            }
                            if (A0V(AbstractC53797QbT.A00(interfaceC55659RmM)) && A0V(AbstractC53797QbT.A00(interfaceC55659RmM2)) && !C24750yX.areEqual(A0B(interfaceC55644Rm7), A0B(interfaceC55644Rm72))) {
                                return true;
                            }
                        }
                        ComposerMedia composerMediaA02 = A02(interfaceC55644Rm72);
                        if (composerMediaA02 != null) {
                            InspirationMediaState inspirationMediaState = composerMediaA02.A0I;
                            if (inspirationMediaState == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (inspirationMediaState.A00() == PhT.A0A) {
                                return true;
                            }
                        }
                        InspirationMultiCaptureState inspirationMultiCaptureStateAtZ = ((InterfaceC55654RmH) interfaceC56063RvD).AtZ();
                        int i2 = inspirationMultiCaptureStateAtZ.A01;
                        InspirationMultiCaptureState inspirationMultiCaptureStateAtZ2 = ((InterfaceC55654RmH) interfaceC56063RvD2).AtZ();
                        if (i2 != inspirationMultiCaptureStateAtZ2.A01) {
                            return true;
                        }
                        MediaData mediaData = inspirationMultiCaptureStateAtZ.A0E;
                        Uri uriA03 = mediaData != null ? mediaData.A03() : null;
                        if (!C24750yX.areEqual(uriA03, inspirationMultiCaptureStateAtZ2.A0E != null ? r0.A03() : null)) {
                            return true;
                        }
                        ImmutableList immutableListAyH = interfaceC55644Rm7.AyH();
                        InterfaceC55659RmM interfaceC55659RmM3 = (InterfaceC55659RmM) interfaceC55644Rm7;
                        int i3 = interfaceC55659RmM3.Atf().A04;
                        ComposerMedia composerMedia = (ComposerMedia) immutableListAyH.get(i3);
                        ComposerMedia composerMedia2 = (ComposerMedia) interfaceC55644Rm72.AyH().get(i3);
                        InspirationEditingData inspirationEditingData = composerMedia.A0H;
                        InspirationMagicMontageData inspirationMagicMontageData = inspirationEditingData != null ? inspirationEditingData.A05 : null;
                        if ((!C24750yX.areEqual(inspirationMagicMontageData, composerMedia2.A0H != null ? r1.A05 : null)) || z || zA1W || z3 || z4 || z2 || A0Q(interfaceC55644Rm7) || A0Q(interfaceC55644Rm72)) {
                            return true;
                        }
                        InspirationEditingData inspirationEditingDataA00 = AbstractC53797QbT.A00((InterfaceC55659RmM) interfaceC55644Rm72);
                        InspirationEditingData inspirationEditingDataA002 = AbstractC53797QbT.A00(interfaceC55659RmM3);
                        String str = null;
                        boolean zAreEqual = C24750yX.areEqual((inspirationEditingDataA00 == null || (inspirationAIBackdropData2 = inspirationEditingDataA00.A06) == null) ? null : inspirationAIBackdropData2.A07, (inspirationEditingDataA002 == null || (inspirationAIBackdropData = inspirationEditingDataA002.A06) == null) ? null : inspirationAIBackdropData.A07);
                        String str2 = (inspirationEditingDataA00 == null || (inspirationAiImagineData2 = inspirationEditingDataA00.A08) == null) ? null : inspirationAiImagineData2.A07;
                        if (inspirationEditingDataA002 != null && (inspirationAiImagineData = inspirationEditingDataA002.A08) != null) {
                            str = inspirationAiImagineData.A07;
                        }
                        boolean zAreEqual2 = C24750yX.areEqual(str2, str);
                        if (!zAreEqual || !zAreEqual2 || zA1W22) {
                            return true;
                        }
                    }
                }
            } else {
                if (inspirationConfiguration == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                z = true;
                if (inspirationConfiguration.A16 == null) {
                }
                PhY phYApY22 = inspirationStateAtf2.ApY();
                C24750yX.A0C(phYApY22);
                phYApY = inspirationStateAtf.ApY();
                C24750yX.A0C(phYApY);
                boolean zA1W3 = C18O.A1W(phYApY22, PhY.A17);
                PhY phY2 = PhY.A02;
                if (phYApY22 != phY2) {
                    if (phYApY != PhY.A0h) {
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0H(ComposerMedia composerMedia) {
        String strA0Y;
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        if (inspirationEditingData == null) {
            return false;
        }
        ImmutableList immutableList = inspirationEditingData.A0T;
        C24750yX.A0C(immutableList);
        ImmutableList immutableList2 = inspirationEditingData.A0U;
        C24750yX.A0C(immutableList2);
        Iterator it = AbstractC12100Xa.A0e(immutableList2, immutableList).iterator();
        while (it.hasNext()) {
            InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) it.next();
            if (inspirationOverlayParamsHolder.A00 != null) {
                return true;
            }
            InspirationTextParams inspirationTextParams = inspirationOverlayParamsHolder.A01;
            if (inspirationTextParams != null && (strA0Y = inspirationTextParams.A02().textWithEntities.A0Y()) != null && strA0Y.length() != 0) {
                return true;
            }
        }
        InspirationDoodleParams inspirationDoodleParamsAtU = inspirationEditingData.AtU();
        return (inspirationDoodleParamsAtU == null || inspirationDoodleParamsAtU.A01 == null) ? false : true;
    }

    public static final boolean A0I(ComposerMedia composerMedia) {
        String strA0Y;
        C24750yX.A0G(composerMedia, 0);
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        if (inspirationEditingData == null) {
            return false;
        }
        ImmutableList immutableList = inspirationEditingData.A0T;
        C24750yX.A0C(immutableList);
        ImmutableList immutableList2 = inspirationEditingData.A0U;
        C24750yX.A0C(immutableList2);
        Iterator it = AbstractC12100Xa.A0e(immutableList2, immutableList).iterator();
        while (it.hasNext()) {
            InspirationTextParams inspirationTextParams = ((InspirationOverlayParamsHolder) it.next()).A01;
            if (inspirationTextParams != null && (strA0Y = inspirationTextParams.A02().textWithEntities.A0Y()) != null && strA0Y.length() != 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A0J(ComposerMedia composerMedia, PhX phX) {
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        if (inspirationEditingData != null) {
            ImmutableList immutableList = inspirationEditingData.A0U;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
                    if (inspirationStickerParamsA0P != null && inspirationStickerParamsA0P.A01() == phX) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0K(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        return AbstractC50863Ofy.A1T(interfaceC55644Rm7.AyH());
    }

    public static final boolean A0L(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        return interfaceC55644Rm7.AyH().size() > 1;
    }

    public static final boolean A0M(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        ImmutableList immutableListAyH = interfaceC55644Rm7.AyH();
        boolean z = false;
        if (!(immutableListAyH instanceof Collection) || !immutableListAyH.isEmpty()) {
            Iterator<E> it = immutableListAyH.iterator();
            while (it.hasNext()) {
                if (((ComposerMedia) it.next()).A01() == null || !(!AbstractC44809L6o.A00(395).equals(r2.f3526id))) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    public static final boolean A0N(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        MediaData mediaDataA07 = A07(interfaceC55644Rm7);
        if (mediaDataA07 == null) {
            return false;
        }
        String strA00 = mediaDataA07.unifiedStoriesMediaSource;
        if (strA00 == null) {
            strA00 = PxT.A00(C53818Qgh.A00.A0B((InterfaceC55659RmM) interfaceC55644Rm7));
        }
        return "CAMERA".equals(strA00);
    }

    public static final boolean A0O(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        return AbstractC54084QoI.A01(A02(interfaceC55644Rm7));
    }

    public static final boolean A0P(InterfaceC55644Rm7 interfaceC55644Rm7) {
        C24750yX.A0G(interfaceC55644Rm7, 0);
        return AbstractC54084QoI.A03(A02(interfaceC55644Rm7));
    }

    public static final boolean A0Q(InterfaceC55644Rm7 interfaceC55644Rm7) {
        InspirationEditingData inspirationEditingData;
        InspirationAIExpanderData inspirationAIExpanderData;
        ComposerMedia composerMediaA02 = A02(interfaceC55644Rm7);
        if (composerMediaA02 != null && (inspirationEditingData = composerMediaA02.A0H) != null && (inspirationAIExpanderData = inspirationEditingData.A07) != null) {
            String strA03 = C24750yX.A03(composerMediaA02.A01().A03());
            ImmutableList immutableList = inspirationAIExpanderData.A06;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (C24750yX.areEqual(((AIExpanderImage) it.next()).A02, strA03)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0R(InterfaceC56063RvD interfaceC56063RvD) {
        ImmutableList immutableListA0N = C54099Qoy.A0N(interfaceC56063RvD);
        if (!(immutableListA0N instanceof Collection) || !immutableListA0N.isEmpty()) {
            Iterator<E> it = immutableListA0N.iterator();
            while (it.hasNext()) {
                InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
                if (inspirationStickerParamsA0P != null && inspirationStickerParamsA0P.A19) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0S(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfiguration;
        ImmutableList immutableList;
        C24750yX.A0G(interfaceC56063RvD, 0);
        PhT phTA0B = C53818Qgh.A00.A0B((InterfaceC55659RmM) interfaceC56063RvD);
        return ((PhT.A08 != phTA0B && PhT.A0K != phTA0B && PhT.A0A != phTA0B) || (inspirationConfiguration = interfaceC56063RvD.Afo().A11) == null || (immutableList = inspirationConfiguration.A0w) == null || immutableList.isEmpty()) ? false : true;
    }

    public static final boolean A0T(InterfaceC56063RvD interfaceC56063RvD, InterfaceC56063RvD interfaceC56063RvD2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC56063RvD, interfaceC56063RvD2);
        if (!AbstractC54100Qp2.A0Y((InterfaceC55658RmL) interfaceC56063RvD2)) {
            MediaData mediaDataA05 = A05(A02((InterfaceC55644Rm7) interfaceC56063RvD));
            Uri uriA03 = mediaDataA05 != null ? mediaDataA05.A03() : null;
            MediaData mediaDataA052 = A05(A02((InterfaceC55644Rm7) interfaceC56063RvD2));
            Uri uriA032 = mediaDataA052 != null ? mediaDataA052.A03() : null;
            if (uriA03 != null && uriA032 != null && !uriA03.equals(uriA032)) {
                return zA0Q;
            }
        }
        return false;
    }

    public static final boolean A0U(InterfaceC56063RvD interfaceC56063RvD, InterfaceC56063RvD interfaceC56063RvD2) {
        C24750yX.A0G(interfaceC56063RvD2, 1);
        if (!AbstractC54100Qp2.A0Y((InterfaceC55658RmL) interfaceC56063RvD2)) {
            MediaData mediaDataA05 = A05(A02((InterfaceC55644Rm7) interfaceC56063RvD));
            MediaData mediaDataA052 = A05(A02((InterfaceC55644Rm7) interfaceC56063RvD2));
            if (mediaDataA05 != null) {
                if (mediaDataA052 == null || mediaDataA05.type != mediaDataA052.type) {
                    return true;
                }
            } else if (mediaDataA052 != null) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A0V(InspirationEditingData inspirationEditingData) {
        InspirationProcessedMediaData inspirationProcessedMediaData;
        return (inspirationEditingData == null || (inspirationProcessedMediaData = inspirationEditingData.A0L) == null || inspirationProcessedMediaData.A00 == null) ? false : true;
    }

    public static final boolean A0W(InspirationMediaState inspirationMediaState) {
        C24750yX.A0G(inspirationMediaState, 0);
        PhT phTA00 = inspirationMediaState.A00();
        return phTA00 == PhT.A08 || phTA00 == PhT.A0A || phTA00 == PhT.A0K || (phTA00 == PhT.A07 && inspirationMediaState.A0A);
    }
}
