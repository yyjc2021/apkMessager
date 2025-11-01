package p000X;

import android.net.Uri;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.ipc.inspiration.model.InspirationBackupEditingData;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Qnk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54073Qnk {
    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(PhT phT, int i) {
        boolean z;
        if (PhT.A08 == phT || PhT.A0K == phT) {
            z = true;
        } else {
            z = false;
            if (PhT.A0A == phT) {
            }
        }
        if (!z || i >= 330 || i < 30 || 60 > i) {
            return 0;
        }
        if (i < 120) {
            return 90;
        }
        if (150 > i) {
            return 0;
        }
        if (i < 210) {
            return 180;
        }
        return (240 > i || i >= 300) ? 0 : 270;
    }

    public static final int A01(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = C54099Qoy.A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 != null) {
            return inspirationEditingDataA09.A04;
        }
        return 0;
    }

    public static final ComposerMedia A02(ComposerMedia composerMedia, float f, float f2, float f3, float f4, int i, int i2) {
        float f5;
        float f6;
        if (composerMedia == null) {
            throw AnonymousClass001.A0O();
        }
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        C53925Qj2 c53925Qj2A00 = InspirationEditingData.A00(inspirationEditingData);
        InspirationZoomCropParams inspirationZoomCropParams = inspirationEditingData != null ? inspirationEditingData.A0N : null;
        boolean z = false;
        if (inspirationZoomCropParams != null) {
            f5 = inspirationZoomCropParams.A00;
            f6 = inspirationZoomCropParams.A01;
            z = inspirationZoomCropParams.A09;
        } else {
            f5 = 1.0f;
            f6 = 1.0f;
        }
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53925Qj2A00.A0N = new InspirationZoomCropParams(f5, f6, f, f4, f3, f2, i, i2, false, z, false);
        return C53931QjA.A00(c53931QjA, c53925Qj2A00);
    }

    public static final C53727QZq A03(PhT phT, MediaItem mediaItem, int i) {
        int iA00 = A00(phT, i);
        C53727QZq c53727QZq = new C53727QZq();
        c53727QZq.A00(phT);
        c53727QZq.A07 = null;
        c53727QZq.A01(mediaItem.A00.A03().toString());
        c53727QZq.A01 = iA00;
        c53727QZq.A07 = null;
        c53727QZq.A0A = "CAMERA".equals(PxT.A00(phT));
        return c53727QZq;
    }

    public static final C53727QZq A04(PhT phT, MediaData mediaData, boolean z) {
        Uri uriA03 = mediaData.A03();
        C53727QZq c53727QZq = new C53727QZq();
        c53727QZq.A01(uriA03.toString());
        c53727QZq.A00(phT);
        c53727QZq.A07 = null;
        c53727QZq.A0A = z;
        return c53727QZq;
    }

    public static final InspirationMediaState A05(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM);
        if (composerMediaA02 != null) {
            return composerMediaA02.A0I;
        }
        return null;
    }

    public static final PersistableRect A06(InterfaceC55659RmM interfaceC55659RmM) {
        PersistableRect persistableRectAyP;
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = C54099Qoy.A09(interfaceC55659RmM);
        return (inspirationEditingDataA09 == null || (persistableRectAyP = inspirationEditingDataA09.AyP()) == null) ? C53939QjM.A06 : persistableRectAyP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ImmutableList A07(InspirationMediaState inspirationMediaState, ImmutableList immutableList, int i) {
        C24750yX.A0G(immutableList, 1);
        if (i < 0 || i >= immutableList.size()) {
            throw C18N.A0k();
        }
        C53931QjA c53931QjA = new C53931QjA((ComposerMedia) immutableList.get(i));
        c53931QjA.A0I = inspirationMediaState;
        return AbstractC54096Qov.A09(new ComposerMedia(c53931QjA), immutableList, i);
    }

    public final ComposerMedia A08(ComposerMedia composerMedia, float f) {
        float f2;
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        C53925Qj2 c53925Qj2A00 = InspirationEditingData.A00(inspirationEditingData);
        C53559QOa c53559QOaA00 = InspirationBackupEditingData.A00(inspirationEditingData != null ? inspirationEditingData.A0K : null);
        InspirationZoomCropParams inspirationZoomCropParams = inspirationEditingData != null ? inspirationEditingData.A0N : null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        float f3 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        if (inspirationZoomCropParams != null) {
            f2 = inspirationZoomCropParams.A01;
            z = inspirationZoomCropParams.A08;
            z2 = inspirationZoomCropParams.A09;
            z3 = inspirationZoomCropParams.A0A;
            f3 = inspirationZoomCropParams.A02;
            i = inspirationZoomCropParams.A06;
            i2 = inspirationZoomCropParams.A07;
            f4 = inspirationZoomCropParams.A03;
            f5 = inspirationZoomCropParams.A05;
        } else {
            f2 = 1.0f;
        }
        InspirationZoomCropParams inspirationZoomCropParams2 = new InspirationZoomCropParams(f, f2, f3, f4, f, f5, i, i2, z, z2, z3);
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53925Qj2A00.A0N = inspirationZoomCropParams2;
        c53559QOaA00.A04 = inspirationZoomCropParams2;
        c53925Qj2A00.A0K = new InspirationBackupEditingData(c53559QOaA00);
        return C53931QjA.A00(c53931QjA, c53925Qj2A00);
    }

    public final ComposerMedia A09(ComposerMedia composerMedia, int i) {
        if (composerMedia == null) {
            throw AnonymousClass001.A0O();
        }
        C53925Qj2 c53925Qj2A00 = InspirationEditingData.A00(composerMedia.A0H);
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53925Qj2A00.A04 = i;
        return C53931QjA.A00(c53931QjA, c53925Qj2A00);
    }

    public final ComposerMedia A0A(ComposerMedia composerMedia, PersistableRect persistableRect) {
        C53925Qj2 c53925Qj2A00 = InspirationEditingData.A00(composerMedia.A0H);
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53925Qj2A00.A02(persistableRect);
        return C53931QjA.A00(c53931QjA, c53925Qj2A00);
    }

    public final PhT A0B(InterfaceC55659RmM interfaceC55659RmM) {
        PhT phTA00;
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationMediaState inspirationMediaStateA05 = A05(interfaceC55659RmM);
        return (inspirationMediaStateA05 == null || (phTA00 = inspirationMediaStateA05.A00()) == null) ? PhT.A0a : phTA00;
    }

    public final C53727QZq A0C(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM);
        if (composerMediaA02 == null) {
            throw AnonymousClass001.A0O();
        }
        InspirationMediaState inspirationMediaState = composerMediaA02.A0I;
        return inspirationMediaState != null ? new C53727QZq(inspirationMediaState) : new C53727QZq();
    }

    public final InspirationMediaState A0D(PhT phT, MediaData mediaData, boolean z) {
        C24750yX.A0G(mediaData, 1);
        return new InspirationMediaState(A04(phT, mediaData, z));
    }
}
