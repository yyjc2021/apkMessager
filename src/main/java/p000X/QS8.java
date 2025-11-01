package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.inspiration.model.InspirationBackgroundStyleModel;
import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MimeType;

/* loaded from: classes10.dex */
public final class QS8 {
    public static final C53927Qj4 A02 = new C53927Qj4();
    public C273418w A00;
    public C273418w A01;

    public final int A00(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        ComposerRichTextStyle composerRichTextStyleA03 = A03((InterfaceC55651RmE) interfaceC56063RvD);
        if (composerRichTextStyleA03 != null) {
            return Color.parseColor(AbstractC52999Pxb.A00(composerRichTextStyleA03) ? composerRichTextStyleA03.A0C : composerRichTextStyleA03.A0A);
        }
        InspirationConfiguration inspirationConfiguration = interfaceC56063RvD.Afo().A11;
        if (inspirationConfiguration != null) {
            return inspirationConfiguration.Al4().A00;
        }
        throw AnonymousClass001.A0O();
    }

    public final int A01(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        ComposerRichTextStyle composerRichTextStyleA03 = A03((InterfaceC55651RmE) interfaceC56063RvD);
        if (composerRichTextStyleA03 != null) {
            return Color.parseColor(composerRichTextStyleA03.A0A);
        }
        InspirationConfiguration inspirationConfiguration = interfaceC56063RvD.Afo().A11;
        if (inspirationConfiguration != null) {
            return inspirationConfiguration.Al4().A00;
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x002d, code lost:
    
        if (r1.equals("BOTTOM_TOP") == false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final GradientDrawable.Orientation A02(InterfaceC55651RmE interfaceC55651RmE) {
        C24750yX.A0G(interfaceC55651RmE, 0);
        ComposerRichTextStyle composerRichTextStyleA03 = A03(interfaceC55651RmE);
        if (composerRichTextStyleA03 != null) {
            String strAVe = GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(59), composerRichTextStyleA03.A0D);
            C24750yX.A0C(strAVe);
            switch (strAVe.hashCode()) {
                case -1196165855:
                    break;
                case -873241494:
                    if (strAVe.equals("RIGHT_LEFT")) {
                        return GradientDrawable.Orientation.RIGHT_LEFT;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                case -434150460:
                    if (strAVe.equals("LEFT_RIGHT")) {
                        return GradientDrawable.Orientation.LEFT_RIGHT;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                case 63310483:
                    if (strAVe.equals("BL_TR")) {
                        return GradientDrawable.Orientation.BL_TR;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                case 63489223:
                    if (strAVe.equals("BR_TL")) {
                        return GradientDrawable.Orientation.BR_TL;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                case 79933303:
                    if (strAVe.equals("TL_BR")) {
                        return GradientDrawable.Orientation.TL_BR;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                case 80112043:
                    if (strAVe.equals("TR_BL")) {
                        return GradientDrawable.Orientation.TR_BL;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                default:
                    return GradientDrawable.Orientation.TOP_BOTTOM;
            }
        }
        return GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public final ComposerRichTextStyle A03(InterfaceC55651RmE interfaceC55651RmE) {
        C24750yX.A0G(interfaceC55651RmE, 0);
        GQi gQi = (GQi) C273418w.A0D(this.A01);
        InspirationBackgroundStyleModel inspirationBackgroundStyleModelAax = interfaceC55651RmE.Aax();
        return gQi.A02(inspirationBackgroundStyleModelAax.A03, inspirationBackgroundStyleModelAax.A04);
    }

    public final MediaItem A04(int i, int i2) {
        ComposerRichTextStyle composerRichTextStyleA02 = ((GQi) C273418w.A0D(this.A01)).A02(i, i2);
        if (composerRichTextStyleA02 == null) {
            throw AnonymousClass001.A0O();
        }
        String str = composerRichTextStyleA02.A0L;
        if (str == null || AbstractC52999Pxb.A00(composerRichTextStyleA02)) {
            str = "";
        }
        return A05(AbstractC93734aB.A0F(str));
    }

    public final MediaItem A05(Uri uri) {
        QlH qlH = new QlH();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("background_dummy_id_");
        qlH.A06(AnonymousClass001.A0b(AbstractC066106z.A00(), sbA0k));
        qlH.A0E = PeB.A03;
        qlH.A04(uri);
        qlH.A0F = MimeType.A05;
        qlH.A08 = C54058QnI.A00(this.A00.A00);
        qlH.A05 = ((C54058QnI) C273418w.A0D(this.A00)).A08();
        return AbstractC50866Og1.A0S(qlH);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0011 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A06(InterfaceC55651RmE interfaceC55651RmE, InterfaceC55651RmE interfaceC55651RmE2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55651RmE, interfaceC55651RmE2);
        ComposerRichTextStyle composerRichTextStyleA03 = A03(interfaceC55651RmE);
        ComposerRichTextStyle composerRichTextStyleA032 = A03(interfaceC55651RmE2);
        if (composerRichTextStyleA03 == null) {
            if (composerRichTextStyleA032 == null) {
                return false;
            }
            return zA0Q;
        }
        if (composerRichTextStyleA032 != null) {
            boolean zA1U = AbstractC93754aD.A1U(interfaceC55651RmE2.Aax().A06 ? 1 : 0, interfaceC55651RmE.Aax().A06 ? 1 : 0);
            boolean zAreEqual = C24750yX.areEqual(composerRichTextStyleA03.A0O, composerRichTextStyleA032.A0O);
            if (zA1U || !zAreEqual) {
            }
        }
        return zA0Q;
    }
}
