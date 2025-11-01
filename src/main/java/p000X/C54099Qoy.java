package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.movableoverlay.InspirationAIGeneratedTextInputParams;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.inspiration.model.movableoverlay.InspirationTextParams;
import com.facebook.ipc.composer.config.ComposerConfiguration;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Qoy */
/* loaded from: classes10.dex */
public final class C54099Qoy {
    public static final C54099Qoy A00 = new C54099Qoy();

    public static final int A00(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 != null) {
            ImmutableList immutableList = inspirationEditingDataA09.A0U;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
                    if ((inspirationStickerParamsA0P != null ? inspirationStickerParamsA0P.A01() : null) == PhX.A08) {
                        return 2;
                    }
                }
            }
        }
        return 0;
    }

    public static final int A01(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        int i = 0;
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (((InspirationOverlayParamsHolder) it.next()).A01 != null && (i = i + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
        }
        return i;
    }

    public static final InspirationDoodleParams A02(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 != null) {
            return inspirationEditingDataA09.AtU();
        }
        return null;
    }

    public static final InspirationOverlayParamsHolder A03(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        ImmutableList immutableListA0N = A0N(interfaceC56063RvD);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListA0N.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InspirationStickerParams inspirationStickerParams = ((InspirationOverlayParamsHolder) next).A00;
            if ((inspirationStickerParams != null ? inspirationStickerParams.A01() : null) == PhX.A0j) {
                arrayListA0t.add(next);
            }
        }
        return (InspirationOverlayParamsHolder) AbstractC12100Xa.A0a(arrayListA0t, 0);
    }

    public static final InspirationStickerParams A04(PhX phX, InterfaceC56063RvD interfaceC56063RvD) {
        Object next;
        C24750yX.A0G(interfaceC56063RvD, 1);
        Iterator<E> it = A0N(interfaceC56063RvD).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InspirationStickerParams inspirationStickerParams = ((InspirationOverlayParamsHolder) next).A00;
            if (inspirationStickerParams != null && inspirationStickerParams.A01() == phX) {
                break;
            }
        }
        InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) next;
        if (inspirationOverlayParamsHolder != null) {
            return inspirationOverlayParamsHolder.A00;
        }
        return null;
    }

    public static final InspirationStickerParams A05(ImmutableList immutableList, ImmutableList immutableList2) {
        Object objA0W;
        C24750yX.A0I(immutableList, immutableList2);
        List listA0T = A0T(immutableList2);
        if (!immutableList.isEmpty()) {
            List listA0T2 = A0T(immutableList);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA0T) {
                if (!AbstractC12100Xa.A15(listA0T2, obj)) {
                    arrayListA0t.add(obj);
                }
            }
            if (arrayListA0t.isEmpty()) {
                return null;
            }
            objA0W = AbstractC12100Xa.A0W(arrayListA0t);
        } else {
            if (immutableList2.isEmpty()) {
                return null;
            }
            objA0W = AbstractC12100Xa.A0W(immutableList2);
        }
        return ((InspirationOverlayParamsHolder) objA0W).A00;
    }

    public static final InspirationTextParams A06(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) AbstractC12100Xa.A0Q(A0S(A0N(interfaceC56063RvD)));
        if (inspirationOverlayParamsHolder != null) {
            return inspirationOverlayParamsHolder.A01;
        }
        return null;
    }

    public static final InspirationTextParams A07(ImmutableList immutableList, String str) {
        if (str == null) {
            return null;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            InspirationTextParams inspirationTextParams = ((InspirationOverlayParamsHolder) c4ggA0e.next()).A01;
            if (C24750yX.areEqual(inspirationTextParams != null ? inspirationTextParams.A0e : null, str)) {
                return inspirationTextParams;
            }
        }
        return null;
    }

    public static final C53925Qj2 A08(InterfaceC55659RmM interfaceC55659RmM) {
        C53925Qj2 c53925Qj2 = new C53925Qj2();
        c53925Qj2.A0P = AbstractC54096Qov.A05(AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM));
        return c53925Qj2;
    }

    public static final InspirationEditingData A09(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM);
        if (composerMediaA02 != null) {
            return composerMediaA02.A0H;
        }
        return null;
    }

    public static final ImmutableList A0A(Uri uri, C174378Ce c174378Ce, ComposerMedia composerMedia, InterfaceC55659RmM interfaceC55659RmM, int i, int i2) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        C53925Qj2 c53925Qj2 = inspirationEditingData != null ? new C53925Qj2(inspirationEditingData) : A08(interfaceC55659RmM);
        ImmutableList immutableListAyH = ((InterfaceC55644Rm7) interfaceC55659RmM).AyH();
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53925Qj2.A0Y = uri.toString();
        c53925Qj2.A0O = PeB.A03;
        C53925Qj2.A00(c53925Qj2, "mediaTypeGeneratedFromPhoto");
        c53925Qj2.A01 = i;
        c53925Qj2.A00 = i2;
        c53925Qj2.A03 = c174378Ce.A01;
        c53925Qj2.A02 = c174378Ce.A00;
        return AbstractC54096Qov.A09(C53931QjA.A00(c53931QjA, c53925Qj2), immutableListAyH, interfaceC55659RmM.Atf().A04);
    }

    public static final ImmutableList A0B(ComposerMedia composerMedia, InterfaceC55659RmM interfaceC55659RmM, InspirationVideoEditingData inspirationVideoEditingData, ImmutableList immutableList) {
        C24750yX.A0G(interfaceC55659RmM, 1);
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        C53925Qj2 c53925Qj2 = inspirationEditingData != null ? new C53925Qj2(inspirationEditingData) : A08(interfaceC55659RmM);
        ImmutableList immutableListAyH = ((InterfaceC55644Rm7) interfaceC55659RmM).AyH();
        C53931QjA c53931QjA = new C53931QjA(composerMedia);
        c53925Qj2.A03(immutableList);
        c53925Qj2.A0D = inspirationVideoEditingData;
        c53925Qj2.A0F = QSm.A01(interfaceC55659RmM, immutableList);
        return AbstractC54096Qov.A09(C53931QjA.A00(c53931QjA, c53925Qj2), immutableListAyH, interfaceC55659RmM.Atf().A04);
    }

    public static final ImmutableList A0C(InterfaceC55659RmM interfaceC55659RmM) {
        ImmutableList immutableListCopyOf;
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 == null) {
            immutableListCopyOf = ImmutableList.m410of();
        } else {
            ImmutableList immutableList = inspirationEditingDataA09.A0U;
            C24750yX.A0C(immutableList);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                InspirationTextParams inspirationTextParams = ((InspirationOverlayParamsHolder) it.next()).A01;
                if (inspirationTextParams != null) {
                    arrayListA0t.add(inspirationTextParams);
                }
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        }
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    public static final ImmutableList A0D(InterfaceC55659RmM interfaceC55659RmM) {
        ImmutableList immutableListBuild;
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(inspirationEditingDataA09.A0U);
            while (c4ggA0e.hasNext()) {
                InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) c4ggA0e.next();
                InspirationStickerParams inspirationStickerParams = inspirationOverlayParamsHolder.A00;
                if ((inspirationStickerParams != null ? inspirationStickerParams.A01() : null) != PhX.A0j) {
                    if ((inspirationStickerParams != null ? inspirationStickerParams.A01() : null) != PhX.A0O) {
                        builder.add((Object) inspirationOverlayParamsHolder);
                    }
                }
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final ImmutableList A0E(InterfaceC55659RmM interfaceC55659RmM) {
        ImmutableList immutableListBuild;
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(inspirationEditingDataA09.A0U);
            while (c4ggA0e.hasNext()) {
                InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) c4ggA0e.next();
                InspirationStickerParams inspirationStickerParams = inspirationOverlayParamsHolder.A00;
                if ((inspirationStickerParams != null ? inspirationStickerParams.A01() : null) != PhX.A08) {
                    builder.add((Object) inspirationOverlayParamsHolder);
                }
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final ImmutableList A0F(InterfaceC55659RmM interfaceC55659RmM, InspirationVideoEditingData inspirationVideoEditingData, ImmutableList immutableList) {
        C24750yX.A0I(interfaceC55659RmM, immutableList);
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM);
        if (composerMediaA02 != null) {
            return A0B(composerMediaA02, interfaceC55659RmM, inspirationVideoEditingData, immutableList);
        }
        throw AnonymousClass001.A0O();
    }

    public static final ImmutableList A0G(InterfaceC55659RmM interfaceC55659RmM, InspirationDoodleParams inspirationDoodleParams) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InterfaceC55644Rm7 interfaceC55644Rm7 = (InterfaceC55644Rm7) interfaceC55659RmM;
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02(interfaceC55644Rm7);
        if (composerMediaA02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InspirationEditingData inspirationEditingData = composerMediaA02.A0H;
        C53925Qj2 c53925Qj2 = inspirationEditingData != null ? new C53925Qj2(inspirationEditingData) : A08(interfaceC55659RmM);
        ImmutableList immutableListAyH = interfaceC55644Rm7.AyH();
        C53931QjA c53931QjA = new C53931QjA(composerMediaA02);
        c53925Qj2.A0E = inspirationDoodleParams;
        C53925Qj2.A00(c53925Qj2, "inspirationDoodleParams");
        return AbstractC54096Qov.A09(C53931QjA.A00(c53931QjA, c53925Qj2), immutableListAyH, interfaceC55659RmM.Atf().A04);
    }

    public static final ImmutableList A0H(InterfaceC55659RmM interfaceC55659RmM, ImmutableList immutableList) {
        InspirationEditingData inspirationEditingData;
        C24750yX.A0G(interfaceC55659RmM, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC55659RmM);
        if (composerMediaA02 != null && (inspirationEditingData = composerMediaA02.A0H) != null) {
            ImmutableList immutableList2 = inspirationEditingData.A0U;
            C24750yX.A0C(immutableList2);
            C4GG c4ggA0e = C18N.A0e(immutableList2);
            while (c4ggA0e.hasNext()) {
                InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) c4ggA0e.next();
                InspirationStickerParams inspirationStickerParams = inspirationOverlayParamsHolder.A00;
                if (inspirationStickerParams != null && !inspirationStickerParams.A1P) {
                    builderA0x.add((Object) inspirationOverlayParamsHolder);
                }
            }
        }
        C4GG c4ggA0e2 = C18N.A0e(immutableList);
        while (c4ggA0e2.hasNext()) {
            InterfaceC56026RuX interfaceC56026RuX = (InterfaceC56026RuX) c4ggA0e2.next();
            InspirationStickerParams inspirationStickerParams2 = null;
            InspirationTextParams inspirationTextParams = null;
            if (interfaceC56026RuX instanceof InspirationStickerParams) {
                inspirationStickerParams2 = (InspirationStickerParams) interfaceC56026RuX;
            } else {
                inspirationTextParams = (InspirationTextParams) interfaceC56026RuX;
            }
            builderA0x.add((Object) new InspirationOverlayParamsHolder(inspirationStickerParams2, inspirationTextParams));
        }
        return C1C4.A01(builderA0x);
    }

    public static final ImmutableList A0I(InspirationStickerParams inspirationStickerParams, InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        if (inspirationStickerParams == null) {
            return ((InterfaceC55644Rm7) interfaceC56063RvD).AyH();
        }
        InspirationOverlayParamsHolder inspirationOverlayParamsHolder = new InspirationOverlayParamsHolder(inspirationStickerParams, null);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.addAll(A0N(interfaceC56063RvD));
        builderA0x.add((Object) inspirationOverlayParamsHolder);
        return A0P(interfaceC56063RvD, C1C4.A01(builderA0x), false);
    }

    public static final ImmutableList A0J(InspirationStickerParams inspirationStickerParams, InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        InspirationOverlayParamsHolder inspirationOverlayParamsHolder = new InspirationOverlayParamsHolder(inspirationStickerParams, null);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.addAll(A0N(interfaceC56063RvD));
        builderA0x.add((Object) inspirationOverlayParamsHolder);
        return A0O(interfaceC56063RvD, C1C4.A01(builderA0x));
    }

    public static final ImmutableList A0K(InspirationStickerParams inspirationStickerParams, InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(A0N(interfaceC56063RvD));
        while (true) {
            if (!c4ggA0e.hasNext()) {
                return A0P(interfaceC56063RvD, C1C4.A01(builderA0x), false);
            }
            InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) c4ggA0e.next();
            InspirationStickerParams inspirationStickerParams2 = inspirationOverlayParamsHolder.A00;
            if (C24750yX.areEqual(inspirationStickerParams2 != null ? inspirationStickerParams2.A14 : null, inspirationStickerParams.A14)) {
                inspirationOverlayParamsHolder = new InspirationOverlayParamsHolder(inspirationStickerParams, null);
            }
            builderA0x.add((Object) inspirationOverlayParamsHolder);
        }
    }

    public static final ImmutableList A0L(InspirationTextParams inspirationTextParams, InterfaceC56063RvD interfaceC56063RvD) {
        C18O.A1K(interfaceC56063RvD, 0, inspirationTextParams);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(A0N(interfaceC56063RvD));
        while (c4ggA0e.hasNext()) {
            InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) c4ggA0e.next();
            InspirationTextParams inspirationTextParams2 = inspirationOverlayParamsHolder.A01;
            if (C24750yX.areEqual(inspirationTextParams2 != null ? inspirationTextParams2.A0e : null, inspirationTextParams.A0e)) {
                inspirationOverlayParamsHolder = new InspirationOverlayParamsHolder(inspirationOverlayParamsHolder.A00, inspirationTextParams);
            }
            builderA0x.add((Object) inspirationOverlayParamsHolder);
        }
        return A0P(interfaceC56063RvD, C1C4.A01(builderA0x), false);
    }

    public static final ImmutableList A0M(InterfaceC56063RvD interfaceC56063RvD) {
        ImmutableList immutableList;
        boolean zA0Z = A0Z(interfaceC56063RvD);
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC56063RvD;
        if (zA0Z) {
            ImmutableList immutableList2 = interfaceC55659RmM.Atf().A0I;
            C24750yX.A0F(immutableList2);
            return immutableList2;
        }
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 != null && (immutableList = inspirationEditingDataA09.A0T) != null) {
            return immutableList;
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public static final ImmutableList A0N(InterfaceC56063RvD interfaceC56063RvD) {
        ImmutableList immutableListM410of;
        C24750yX.A0G(interfaceC56063RvD, 0);
        boolean zA0Z = A0Z(interfaceC56063RvD);
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC56063RvD;
        if (!zA0Z) {
            InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
            if (inspirationEditingDataA09 == null || (immutableListM410of = inspirationEditingDataA09.A0U) == null) {
                immutableListM410of = ImmutableList.m410of();
            }
            return immutableListM410of;
        }
        immutableListM410of = interfaceC55659RmM.Atf().A0J;
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public static final ImmutableList A0O(InterfaceC56063RvD interfaceC56063RvD, ImmutableList immutableList) {
        C24750yX.A0I(interfaceC56063RvD, immutableList);
        ComposerMedia composerMediaA02 = AbstractC54096Qov.A02((InterfaceC55644Rm7) interfaceC56063RvD);
        if (composerMediaA02 == null) {
            throw AnonymousClass001.A0O();
        }
        ComposerMedia composerMediaA00 = QSn.A00(composerMediaA02, interfaceC56063RvD);
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC56063RvD;
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        return A0B(composerMediaA00, interfaceC55659RmM, inspirationEditingDataA09 != null ? inspirationEditingDataA09.A0D : null, immutableList);
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0034 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A0P(InterfaceC56063RvD interfaceC56063RvD, ImmutableList immutableList, boolean z) {
        InterfaceC88924Cq interfaceC88924Cq;
        long j;
        String str;
        C24750yX.A0I(interfaceC56063RvD, immutableList);
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC56063RvD;
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (z) {
            ImmutableList immutableListA0N = A0N(interfaceC56063RvD);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
                if (inspirationStickerParamsA0P != null && (str = inspirationStickerParamsA0P.A14) != null) {
                    arrayListA0t.add(str);
                }
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayListA0t);
            Iterator<E> it2 = immutableListA0N.iterator();
            while (it2.hasNext()) {
                InspirationStickerParams inspirationStickerParamsA0P2 = AbstractC50866Og1.A0P(it2);
                if (inspirationStickerParamsA0P2 != null && !setA0x.contains(inspirationStickerParamsA0P2.A14) && inspirationStickerParamsA0P2.A00 > 0.0d && AbstractC44810L6p.A01(inspirationStickerParamsA0P2.A0x) > 0) {
                    PersistableRect persistableRectAyc = inspirationStickerParamsA0P2.Ayc();
                    C24750yX.A0C(persistableRectAyc);
                    if (AbstractC53947Qjd.A01(persistableRectAyc).width() > 0.0f) {
                        C273418w c273418wA00 = C273518x.A00(131089);
                        switch (inspirationStickerParamsA0P2.A01().ordinal()) {
                            case 26:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                            case 60:
                            case 65:
                                interfaceC88924Cq = (InterfaceC88924Cq) C273418w.A0D(c273418wA00);
                                j = 72340026797592618L;
                                if (!C18N.A1X(interfaceC88924Cq, j)) {
                                    break;
                                } else {
                                    ImmutableList immutableList2 = inspirationStickerParamsA0P2.A0l;
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    Iterator<E> it3 = immutableList2.iterator();
                                    while (true) {
                                        Uri uriA04 = null;
                                        if (!it3.hasNext()) {
                                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                            for (Object obj : arrayListA0t2) {
                                                if (C0CP.A03((Uri) obj)) {
                                                    arrayListA0t3.add(obj);
                                                }
                                            }
                                            if (arrayListA0t3.isEmpty()) {
                                                break;
                                            } else {
                                                Integer num = C0RG.A00;
                                                AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22672ApY(arrayListA0t3, null, 2), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 2);
                                                break;
                                            }
                                        } else {
                                            try {
                                                uriA04 = C0C4.A04(AnonymousClass001.A0h(it3));
                                            } catch (SecurityException unused) {
                                            }
                                            if (uriA04 != null) {
                                                arrayListA0t2.add(uriA04);
                                            }
                                        }
                                    }
                                }
                            case 45:
                                interfaceC88924Cq = (InterfaceC88924Cq) C273418w.A0D(c273418wA00);
                                j = 72340026797264934L;
                                if (!C18N.A1X(interfaceC88924Cq, j)) {
                                }
                                break;
                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                interfaceC88924Cq = (InterfaceC88924Cq) C273418w.A0D(c273418wA00);
                                j = 72340026797396007L;
                                if (!C18N.A1X(interfaceC88924Cq, j)) {
                                }
                                break;
                        }
                    }
                }
            }
        }
        return A0F(interfaceC55659RmM, inspirationEditingDataA09 != null ? inspirationEditingDataA09.A0D : null, immutableList);
    }

    public static final ImmutableList A0Q(InterfaceC56063RvD interfaceC56063RvD, List list) {
        C18O.A1K(interfaceC56063RvD, 0, list);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.addAll(A0N(interfaceC56063RvD));
        builderA0x.addAll(list);
        return A0P(interfaceC56063RvD, C1C4.A01(builderA0x), false);
    }

    public static final List A0R(ImmutableList immutableList) {
        InspirationAIGeneratedTextInputParams inspirationAIGeneratedTextInputParams;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) it.next();
            if (inspirationOverlayParamsHolder == null) {
                throw AnonymousClass001.A0O();
            }
            InspirationTextParams inspirationTextParams = inspirationOverlayParamsHolder.A01;
            if (inspirationTextParams != null && (inspirationAIGeneratedTextInputParams = inspirationTextParams.A0K) != null) {
                arrayListA19.add(inspirationAIGeneratedTextInputParams);
            }
        }
        return arrayListA19;
    }

    public static final List A0S(ImmutableList immutableList) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) next;
            if (inspirationOverlayParamsHolder == null) {
                throw AnonymousClass001.A0O();
            }
            if (inspirationOverlayParamsHolder.A01 != null) {
                arrayListA19.add(next);
            }
        }
        return arrayListA19;
    }

    public static final List A0T(List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        for (Object obj : list) {
            if (((InspirationOverlayParamsHolder) obj).A00 != null) {
                arrayListA19.add(obj);
            }
        }
        return arrayListA19;
    }

    public static final boolean A0U(PhX phX, InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 1);
        ImmutableList immutableListA0N = A0N(interfaceC56063RvD);
        if (!(immutableListA0N instanceof Collection) || !immutableListA0N.isEmpty()) {
            Iterator<E> it = immutableListA0N.iterator();
            while (it.hasNext()) {
                InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
                if (inspirationStickerParamsA0P != null && inspirationStickerParamsA0P.A01() == phX) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0V(PhX phX, InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        ImmutableList immutableListA0N = A0N(interfaceC56063RvD);
        if (!(immutableListA0N instanceof Collection) || !immutableListA0N.isEmpty()) {
            Iterator<E> it = immutableListA0N.iterator();
            while (it.hasNext()) {
                InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
                if (inspirationStickerParamsA0P != null && inspirationStickerParamsA0P.A01() == phX) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0W(InterfaceC55659RmM interfaceC55659RmM) {
        ImmutableList immutableList;
        InspirationEditingData inspirationEditingDataA09 = A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 != null && (immutableList = inspirationEditingDataA09.A0U) != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) it.next();
                if (inspirationOverlayParamsHolder != null && inspirationOverlayParamsHolder.A01 != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0X(InterfaceC56026RuX interfaceC56026RuX) {
        InspirationStickerParams inspirationStickerParams = interfaceC56026RuX instanceof InspirationStickerParams ? (InspirationStickerParams) interfaceC56026RuX : null;
        return inspirationStickerParams != null && inspirationStickerParams.A19 && inspirationStickerParams.A18;
    }

    public static final boolean A0Y(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            ImmutableList immutableList = inspirationConfigurationA00.A0x;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
                    if ((inspirationStickerParamsA0P != null ? inspirationStickerParamsA0P.A01() : null) == PhX.A0j) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0Z(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfiguration;
        C24750yX.A0G(interfaceC56063RvD, 0);
        ComposerConfiguration composerConfigurationAfo = interfaceC56063RvD.Afo();
        return composerConfigurationAfo != null && (inspirationConfiguration = composerConfigurationAfo.A11) != null && AbstractC54100Qp2.A0f((InterfaceC55659RmM) interfaceC56063RvD) && inspirationConfiguration.A24;
    }

    public static final boolean A0a(ImmutableList immutableList, ImmutableList immutableList2) {
        InspirationTextParams inspirationTextParams;
        InspirationTextParams inspirationTextParams2;
        String str;
        InspirationTextParams inspirationTextParams3;
        String str2;
        if (immutableList != immutableList2 && ((immutableList != null && !immutableList.isEmpty()) || (immutableList2 != null && !immutableList2.isEmpty()))) {
            if (immutableList != null && !immutableList.isEmpty() && immutableList2 != null && !immutableList2.isEmpty() && immutableList.size() == immutableList2.size()) {
                int iA00 = C03S.A00(AnonymousClass177.A1Q(immutableList, 10));
                if (iA00 < 16) {
                    iA00 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    InspirationOverlayParamsHolder inspirationOverlayParamsHolder = (InspirationOverlayParamsHolder) it.next();
                    InspirationStickerParams inspirationStickerParams = inspirationOverlayParamsHolder.A00;
                    if ((inspirationStickerParams == null || (str2 = inspirationStickerParams.A14) == null) && ((inspirationTextParams3 = inspirationOverlayParamsHolder.A01) == null || (str2 = inspirationTextParams3.A0e) == null)) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    linkedHashMap.put(str2, inspirationOverlayParamsHolder);
                }
                int iA002 = C03S.A00(AnonymousClass177.A1Q(immutableList2, 10));
                if (iA002 < 16) {
                    iA002 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA002);
                Iterator<E> it2 = immutableList2.iterator();
                while (it2.hasNext()) {
                    InspirationOverlayParamsHolder inspirationOverlayParamsHolder2 = (InspirationOverlayParamsHolder) it2.next();
                    InspirationStickerParams inspirationStickerParams2 = inspirationOverlayParamsHolder2.A00;
                    if ((inspirationStickerParams2 == null || (str = inspirationStickerParams2.A14) == null) && ((inspirationTextParams2 = inspirationOverlayParamsHolder2.A01) == null || (str = inspirationTextParams2.A0e) == null)) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    linkedHashMap2.put(str, inspirationOverlayParamsHolder2);
                }
                Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    InspirationOverlayParamsHolder inspirationOverlayParamsHolder3 = (InspirationOverlayParamsHolder) entryA13.getValue();
                    InspirationOverlayParamsHolder inspirationOverlayParamsHolder4 = (InspirationOverlayParamsHolder) linkedHashMap2.get(entryA13.getKey());
                    if (inspirationOverlayParamsHolder4 != null) {
                        if (inspirationOverlayParamsHolder3 != inspirationOverlayParamsHolder4) {
                            InspirationTextParams inspirationTextParams4 = inspirationOverlayParamsHolder3.A01;
                            if (inspirationTextParams4 != null && (inspirationTextParams = inspirationOverlayParamsHolder4.A01) != null) {
                                if (inspirationTextParams4 != inspirationTextParams) {
                                    float f = inspirationTextParams4.A09;
                                    if (AbstractC18580mU.A00(f, inspirationTextParams.A09)) {
                                        float f2 = inspirationTextParams4.A02;
                                        if (AbstractC18580mU.A00(f2, inspirationTextParams.A02)) {
                                            float f3 = inspirationTextParams4.A0A;
                                            if (AbstractC18580mU.A00(f3, inspirationTextParams.A0A)) {
                                                float f4 = inspirationTextParams4.A01;
                                                if (AbstractC18580mU.A00(f4, inspirationTextParams.A01)) {
                                                    double d = inspirationTextParams4.A00;
                                                    if (AbstractC18580mU.A00((float) d, (float) inspirationTextParams.A00)) {
                                                        float f5 = inspirationTextParams4.A03;
                                                        if (AbstractC18580mU.A00(f5, inspirationTextParams.A03)) {
                                                            C53940QjN c53940QjN = new C53940QjN(inspirationTextParams);
                                                            c53940QjN.A09 = f;
                                                            c53940QjN.A02 = f2;
                                                            c53940QjN.A0A = f3;
                                                            c53940QjN.A01 = f4;
                                                            c53940QjN.A00 = d;
                                                            c53940QjN.A03 = f5;
                                                            c53940QjN.A0H = inspirationTextParams4.A0H;
                                                            ImmutableList immutableList3 = inspirationTextParams4.A0S;
                                                            c53940QjN.A0S = immutableList3;
                                                            C2N6.A07(immutableList3, "uris");
                                                            inspirationOverlayParamsHolder4 = new InspirationOverlayParamsHolder(inspirationOverlayParamsHolder4.A00, new InspirationTextParams(c53940QjN));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                            if (!inspirationOverlayParamsHolder3.equals(inspirationOverlayParamsHolder4)) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean A0b(FbUserSession fbUserSession, InterfaceC56026RuX interfaceC56026RuX) {
        InspirationStickerParams inspirationStickerParams;
        PhX phXA01;
        C24750yX.A0G(fbUserSession, 0);
        if ((interfaceC56026RuX instanceof InspirationStickerParams) && (inspirationStickerParams = (InspirationStickerParams) interfaceC56026RuX) != null && (phXA01 = inspirationStickerParams.A01()) != null) {
            switch (phXA01.ordinal()) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 17:
                case 20:
                case 30:
                case 31:
                case 32:
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                case 49:
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                case 51:
                case 52:
                case 53:
                case 58:
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                case 64:
                    return true;
            }
        }
        if (C18N.A1X(C1CO.A03(), 2378183890705324097L)) {
            return false;
        }
        return A0X(interfaceC56026RuX);
    }
}
