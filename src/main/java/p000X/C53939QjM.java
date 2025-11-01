package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.ipc.composer.config.ComposerConfiguration;
import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.photos.creativeediting.model.CreativeEditingData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;

/* renamed from: X.QjM */
/* loaded from: classes10.dex */
public final class C53939QjM {
    public static final C54052Qn8 A05 = new C54052Qn8();
    public static final PersistableRect A06 = AbstractC53947Qjd.A02(AbstractC50864Ofz.A0R());
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final C54058QnI A00(C53939QjM c53939QjM) {
        return (C54058QnI) C273418w.A0D(c53939QjM.A02);
    }

    private final boolean A01(PeB peB, float f, float f2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93744aC.A0f(this.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        boolean z = false;
        if (peB == PeB.A03) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (f >= mobileConfigUnsafeContext.AxI(36602505865795854L) && f2 >= mobileConfigUnsafeContext.AxI(36602505865861391L) && f / f2 <= ((float) mobileConfigUnsafeContext.AkJ(37165455819014806L))) {
                z = true;
            }
        }
        return z || ((double) (f / f2)) <= 0.75d;
    }

    public final ComposerMedia A02(ComposerMedia composerMedia, InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0I(composerMedia, interfaceC56063RvD);
        MediaData mediaDataA01 = composerMedia.A01();
        C24750yX.A0C(mediaDataA01);
        FbUserSession fbUserSession = C19p.A07;
        if (!A05(C273418w.A04(this.A04), composerMedia.A0I, mediaDataA01.type, mediaDataA01.A01(), mediaDataA01.A00() + 1)) {
            return composerMedia;
        }
        float fA00 = C54052Qn8.A00(mediaDataA01.A01(), mediaDataA01.A00(), C54058QnI.A01(A00(this)), A00(this).A08());
        if (fA00 == 1.0f) {
            if (A07(interfaceC56063RvD.Afo(), mediaDataA01, composerMedia.A0K)) {
                fA00 = (float) Math.sqrt(mediaDataA01.aspectRatio / A00(this).A06());
            }
        }
        int i = mediaDataA01.orientation;
        if (i == 90 || i == 270) {
            fA00 = 1.0f / fA00;
        }
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        TMM tmm = new TMM();
        tmm.A01 = fA00 * fA00;
        c53931QjA.A0K = new CreativeEditingData(tmm);
        return new ComposerMedia(c53931QjA);
    }

    public final PersistableRect A03(PersistableRect persistableRect) throws Resources.NotFoundException {
        PersistableRect persistableRect2 = ((QHT) C273418w.A0D(this.A03)).A00;
        int iA08 = A00(this).A08();
        float f = persistableRect2.A00;
        float f2 = persistableRect2.A03;
        int i = iA08 - ((int) (f - f2));
        int dimensionPixelSize = ((Context) C273418w.A0D(this.A01)).getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d) * 2;
        int iA082 = (A00(this).A08() - i) - dimensionPixelSize;
        int iA01 = C54058QnI.A01(A00(this)) - dimensionPixelSize;
        float f3 = (int) (persistableRect.A00 - persistableRect.A03);
        float f4 = (int) (persistableRect.A02 - persistableRect.A01);
        float fMin = Math.min(iA082 / f3, iA01 / f4);
        int i2 = (int) (f3 * fMin);
        int i3 = (int) (f4 * fMin);
        int iA083 = ((A00(this).A08() - i) - i2) / 2;
        int iA012 = (C54058QnI.A01(A00(this)) - i3) / 2;
        float f5 = iA012 + i3;
        float f6 = iA083;
        return new PersistableRect(f2 + i2 + f6, iA012, f5, f2 + f6);
    }

    public final boolean A04(int i, int i2) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A04);
        float f = i;
        if (A01(PeB.A03, f, i2 + 1)) {
            return false;
        }
        return f / ((float) i2) > ((float) C54058QnI.A01(A00(this))) / ((float) A00(this).A08());
    }

    public final boolean A05(FbUserSession fbUserSession, InspirationMediaState inspirationMediaState, PeB peB, float f, float f2) {
        C18O.A1M(fbUserSession, 0, peB);
        return A01(peB, f, f2) || (inspirationMediaState != null && inspirationMediaState.A00() == PhT.A0V && f / f2 > A00(this).A06());
    }

    public final boolean A06(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM);
        if (composerMediaA02 == null) {
            return false;
        }
        MediaData mediaDataA01 = composerMediaA02.A01();
        C24750yX.A0C(mediaDataA01);
        int i = mediaDataA01.width;
        int i2 = mediaDataA01.height;
        FbUserSession fbUserSession = C19p.A07;
        return A05(C273418w.A04(this.A04), composerMediaA02.A0I, mediaDataA01.type, i, i2);
    }

    public final boolean A07(ComposerConfiguration composerConfiguration, MediaData mediaData, CreativeEditingData creativeEditingData) {
        A00(this);
        if (!C54058QnI.A05(composerConfiguration) || mediaData.aspectRatio >= A00(this).A06()) {
            return false;
        }
        return creativeEditingData == null || creativeEditingData.A01 == 1.0f;
    }
}
