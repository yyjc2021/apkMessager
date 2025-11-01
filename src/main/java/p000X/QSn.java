package p000X;

import com.facebook.composer.media.ComposerMedia;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public abstract class QSn {
    public static final ComposerMedia A00(ComposerMedia composerMedia, InterfaceC56063RvD interfaceC56063RvD) {
        InspirationEditingData inspirationEditingData;
        C24750yX.A0G(interfaceC56063RvD, 1);
        if (!PxW.A00(interfaceC56063RvD) || (inspirationEditingData = composerMedia.A0H) == null) {
            return composerMedia;
        }
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableListSubList = composerMedia.A0R;
        if (immutableListSubList.size() >= 20) {
            immutableListSubList = immutableListSubList.subList((immutableListSubList.size() - 20) + 1, immutableListSubList.size());
        }
        C24750yX.A0F(immutableListSubList);
        builder.addAll(immutableListSubList);
        builder.add((Object) inspirationEditingData);
        c53931QjA.A04(builder.build());
        c53931QjA.A03(ImmutableList.m410of());
        return new ComposerMedia(c53931QjA);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ComposerMedia A01(ComposerMedia composerMedia, InterfaceC56063RvD interfaceC56063RvD, boolean z) {
        boolean zA1W = AbstractC93744aC.A1W(interfaceC56063RvD);
        ImmutableList immutableList = composerMedia.A0R;
        C24750yX.A0C(immutableList);
        InspirationEditingData inspirationEditingData = (InspirationEditingData) AbstractC12100Xa.A0X(immutableList);
        if (inspirationEditingData == null) {
            return composerMedia;
        }
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53931QjA.A0H = inspirationEditingData;
        c53931QjA.A04(immutableList.subList(zA1W ? 1 : 0, ECF.A06(immutableList)));
        if (z) {
            if (((InterfaceC55659RmM) interfaceC56063RvD).Atf().ApY() != PhY.A0W) {
                InterfaceC55652RmF interfaceC55652RmF = (InterfaceC55652RmF) interfaceC56063RvD;
                Pg7 pg7A02 = interfaceC55652RmF.AtS().A02();
                if (pg7A02 == Pg7.A0D || (pg7A02 == Pg7.A0S && ((InterfaceC55663RmQ) interfaceC55652RmF).Atg().A00() == EnumC52159Pdm.A02)) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    builder.addAll(composerMedia.A0P);
                    builder.add((Object) composerMedia.A0H);
                    c53931QjA.A03(builder.build());
                }
            }
        }
        return new ComposerMedia(c53931QjA);
    }
}
