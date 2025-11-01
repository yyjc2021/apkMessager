package p000X;

import com.facebook.composer.media.ComposerMedia;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.google.common.collect.ImmutableList;

/* renamed from: X.QbT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53797QbT {
    public static final InspirationEditingData A00(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM);
        if (composerMediaA02 != null) {
            return composerMediaA02.A0H;
        }
        return null;
    }

    public static final ImmutableList A01(InterfaceC55659RmM interfaceC55659RmM, InspirationVideoEditingData inspirationVideoEditingData, ImmutableList immutableList) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InterfaceC55644Rm7 interfaceC55644Rm7 = (InterfaceC55644Rm7) interfaceC55659RmM;
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02(interfaceC55644Rm7);
        if (composerMediaA02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InspirationEditingData inspirationEditingData = composerMediaA02.A0H;
        C53925Qj2 c53925Qj2 = inspirationEditingData != null ? new C53925Qj2(inspirationEditingData) : C54099Qoy.A08(interfaceC55659RmM);
        ImmutableList immutableListAyH = interfaceC55644Rm7.AyH();
        C53931QjA c53931QjA = new C53931QjA(composerMediaA02);
        c53925Qj2.A0D = inspirationVideoEditingData;
        c53925Qj2.A03(immutableList);
        return AbstractC54096Qov.A09(C53931QjA.A00(c53931QjA, c53925Qj2), immutableListAyH, interfaceC55659RmM.Atf().A04);
    }

    public static final boolean A02(ComposerMedia composerMedia) {
        String str;
        C24750yX.A0G(composerMedia, 0);
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        return (inspirationEditingData == null || (str = inspirationEditingData.A0Y) == null || str.length() == 0) ? false : true;
    }
}
