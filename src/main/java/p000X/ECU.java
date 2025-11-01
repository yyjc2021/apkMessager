package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.messaging.privacy.plugins.core.mesetting.PrivacyShortcutsSetting;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ECU implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f1597$t;
    public final Object A00;

    @NeverInline
    public ECU(Object obj, int i) {
        this.f1597$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0101  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        F3X f3x;
        EWE ewe;
        EWF ewf;
        Object value;
        C31771EsO c31771EsO;
        boolean z;
        Object value2;
        C31771EsO c31771EsO2;
        boolean z2;
        Object value3;
        C31771EsO c31771EsO3;
        boolean z3;
        Object value4;
        C31771EsO c31771EsO4;
        boolean z4;
        switch (this.f1597$t) {
            case 0:
                MusicData musicData = (MusicData) obj;
                MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment = (MusicStickerViewerPopupBottomSheetFragment) this.A00;
                musicStickerViewerPopupBottomSheetFragment.A0z();
                C133746Pz c133746Pz = (C133746Pz) AbstractC22356AkH.A0l(musicStickerViewerPopupBottomSheetFragment, 49494);
                if (musicData == null) {
                    AbstractC165617oR.A1T(c133746Pz, 2132028804);
                } else {
                    TLM tlm = new TLM((MontageMusicSticker) musicStickerViewerPopupBottomSheetFragment.A01.getValue());
                    tlm.A05 = musicData;
                    tlm.A02 = AbstractC93754aD.A0A(musicData.A02);
                    MontageMusicSticker montageMusicSticker = new MontageMusicSticker(tlm);
                    FbUserSession fbUserSession = musicStickerViewerPopupBottomSheetFragment.fbUserSession;
                    C6HV c6hv = C6HV.A0Y;
                    C6HZ c6hz = C6HZ.A04;
                    C81463qK c81463qK = (C81463qK) AbstractC272018e.A05(83179);
                    musicStickerViewerPopupBottomSheetFragment.requireContext();
                    MontageFeedbackOverlay montageFeedbackOverlay = new MontageFeedbackOverlay(montageMusicSticker);
                    C24750yX.A0G(fbUserSession, 0);
                    boolean zA1a = AbstractC22357AkI.A1a(c81463qK);
                    J7G j7g = (J7G) C1C7.A05(fbUserSession, 101167);
                    MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                    builder.A0E = c6hv;
                    builder.A04(AbstractC147896v0.A06(fbUserSession, c81463qK, j7g, c6hv));
                    builder.A0A = c6hz;
                    builder.A0Y = zA1a;
                    builder.A03(AbstractC147896v0.A05(fbUserSession, c81463qK, j7g, c6hv));
                    builder.A07 = AbstractC147896v0.A00(c6hz);
                    C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
                    c147906v1.A0O = zA1a;
                    c147906v1.A0L = zA1a;
                    builder.A02 = new MediaPickerEnvironment(c147906v1);
                    builder.A0F = montageFeedbackOverlay;
                    MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                    Intent intentA0E = C18N.A0E(musicStickerViewerPopupBottomSheetFragment.requireContext(), MontageComposerActivity.class);
                    intentA0E.putExtra("fragment_params", montageComposerFragmentParamsA00);
                    AbstractC10200Or.A09(musicStickerViewerPopupBottomSheetFragment.requireContext(), intentA0E);
                }
                return C0Es.A00;
            case 1:
                InterfaceC881848y interfaceC881848y = (InterfaceC881848y) obj;
                C40271pN c40271pN = (C40271pN) this.A00;
                c40271pN.A00 = interfaceC881848y;
                C24750yX.A0G(interfaceC881848y, 0);
                boolean zEquals = interfaceC881848y.equals(C40291pP.A00);
                C40191pC c40191pC = ((C4LP) c40271pN).A00;
                if (zEquals) {
                    c40191pC.A05(c40271pN);
                } else {
                    c40191pC.A05(c40271pN);
                    C40191pC c40191pC2 = ((C4LP) c40271pN).A00;
                    FbUserSession fbUserSession2 = c40271pN.A03;
                    if (c40191pC2.A09(c40271pN) || ((C4LP) c40271pN).A00.A08(c40271pN)) {
                        ((AbstractC30199ECs) C273418w.A0D(c40271pN.A05)).A07(fbUserSession2);
                    }
                }
                return C0Es.A00;
            case 2:
                ((PrivacyShortcutsSetting) this.A00).A07.DJE();
                return C0Es.A00;
            case 3:
                if (C28995Dkl.A00(5, interfaceC09350Kg)) {
                    C28995Dkl c28995Dkl = (C28995Dkl) interfaceC09350Kg;
                    int i = c28995Dkl.A00;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c28995Dkl.A00 = i - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 5);
                    }
                    Object obj2 = c28995Dkl.A02;
                    C0AY c0ay = C0AY.A02;
                    int i2 = c28995Dkl.A00;
                    if (i2 == 0) {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        C31757Es4 c31757Es4 = (C31757Es4) obj;
                        if (c31757Es4 == null || c31757Es4.A0H) {
                            f3x = F3X.A00;
                        } else {
                            F3W f3w = new F3W();
                            f3w.A00 = c31757Es4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            f3x = f3w;
                        }
                        c28995Dkl.A00 = 1;
                        if (interfaceC17470kT.emit(f3x, c28995Dkl) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                }
                return C0Es.A00;
            case 4:
                C31771EsO c31771EsO5 = (C31771EsO) obj;
                ewe = (EWE) this.A00;
                ewe.A0D = c31771EsO5.A03;
                ewe.A0C = c31771EsO5.A02;
                ewe.A0B = c31771EsO5.A01;
                ewe.A08 = (Long) c31771EsO5.A00;
                EWE.A03(ewe);
                return C0Es.A00;
            case 5:
                ewe = (EWE) this.A00;
                ewe.A0M.addAll((Collection) obj);
                EWE.A03(ewe);
                return C0Es.A00;
            case 6:
                ewf = (EWF) this.A00;
                ewf.A0I.addAll((Collection) obj);
                EWF.A02(ewf);
                return C0Es.A00;
            case 7:
                C31771EsO c31771EsO6 = (C31771EsO) obj;
                ewf = (EWF) this.A00;
                ewf.A0A = c31771EsO6.A03;
                ewf.A09 = c31771EsO6.A02;
                EWF.A02(ewf);
                return C0Es.A00;
            case 8:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C0WC c0wc = ((C23122AxY) this.A00).A02;
                do {
                    value = c0wc.getValue();
                    c31771EsO = (C31771EsO) value;
                    z = c31771EsO.A03;
                } while (!c0wc.AH4(value, new C31771EsO(c31771EsO.A00, 0, c31771EsO.A02, zA1U, z)));
                return C0Es.A00;
            case 9:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C0WC c0wc2 = ((C23122AxY) this.A00).A02;
                do {
                    value2 = c0wc2.getValue();
                    c31771EsO2 = (C31771EsO) value2;
                    z2 = c31771EsO2.A01;
                } while (!c0wc2.AH4(value2, new C31771EsO(c31771EsO2.A00, 0, c31771EsO2.A02, z2, zA1U2)));
                return C0Es.A00;
            case 10:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                C0WC c0wc3 = ((C23122AxY) this.A00).A02;
                do {
                    value3 = c0wc3.getValue();
                    c31771EsO3 = (C31771EsO) value3;
                    z3 = c31771EsO3.A03;
                } while (!c0wc3.AH4(value3, new C31771EsO(c31771EsO3.A00, 0, zA1U3, c31771EsO3.A01, z3)));
                return C0Es.A00;
            default:
                C0WC c0wc4 = ((C23122AxY) this.A00).A02;
                do {
                    value4 = c0wc4.getValue();
                    c31771EsO4 = (C31771EsO) value4;
                    z4 = c31771EsO4.A03;
                } while (!c0wc4.AH4(value4, new C31771EsO(obj, 0, c31771EsO4.A02, c31771EsO4.A01, z4)));
                return C0Es.A00;
        }
    }
}
