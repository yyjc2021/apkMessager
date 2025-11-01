package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.ipc.composer.config.ComposerConfiguration;
import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.facebook.ipc.inspiration.config.EditorConfig;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;

/* renamed from: X.Qj4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53927Qj4 {
    public static final ComposerRichTextStyle A00(String str, String str2) {
        C18P.A1I(str, str2);
        return new ComposerRichTextStyle(null, null, null, null, null, null, null, null, "#FFFFFFFF", null, "", "", str, "#FF000000", "", null, null, "default", null, str, null, null, str2, null, str, "", null, AnonymousClass001.A0x(), 0.0d, 0.0d, false, false);
    }

    public static final boolean A01(InterfaceC56063RvD interfaceC56063RvD) {
        EditorConfig editorConfigAl4;
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 == null || (editorConfigAl4 = inspirationConfigurationA00.Al4()) == null) {
            return false;
        }
        return editorConfigAl4.A0A;
    }

    public final boolean A02(FbUserSession fbUserSession, InterfaceC56063RvD interfaceC56063RvD) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, interfaceC56063RvD);
        if (A01(interfaceC56063RvD) || A03(fbUserSession, interfaceC56063RvD)) {
            return zA0Q;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(FbUserSession fbUserSession, InterfaceC56063RvD interfaceC56063RvD) {
        boolean z;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, interfaceC56063RvD);
        InspirationConfiguration inspirationConfiguration = interfaceC56063RvD.Afo().A11;
        if (inspirationConfiguration != null) {
            z = inspirationConfiguration.A3c == zA0Q;
        }
        boolean zA05 = AbstractC54084QoI.A05(((InterfaceC55644Rm7) interfaceC56063RvD).AyH());
        if (z && zA05 && C18N.A1X(C1CO.A03(), 72340791296530294L)) {
            return zA0Q;
        }
        return false;
    }

    public final boolean A04(FbUserSession fbUserSession, InterfaceC56063RvD interfaceC56063RvD) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, interfaceC56063RvD);
        if (A01(interfaceC56063RvD) || !A03(fbUserSession, interfaceC56063RvD)) {
            return false;
        }
        return zA0Q;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A05(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        ComposerConfiguration composerConfigurationAfo = interfaceC56063RvD.Afo();
        InspirationConfiguration inspirationConfiguration = composerConfigurationAfo.A11;
        if (inspirationConfiguration == null || !inspirationConfiguration.A3N) {
            boolean zA0y = AbstractC54100Qp2.A0y(interfaceC56063RvD);
            C1BN.A0A();
            InspirationConfiguration inspirationConfiguration2 = composerConfigurationAfo.A11;
            if (inspirationConfiguration2 != null) {
                boolean z = inspirationConfiguration2.A3c;
                boolean zA05 = AbstractC54084QoI.A05(((InterfaceC55644Rm7) interfaceC56063RvD).AyH());
                if (z && zA05 && !zA0y && !A01(interfaceC56063RvD) && C18N.A1X(C1CO.A03(), 72340791296726905L)) {
                    return true;
                }
            }
        }
        return false;
    }
}
