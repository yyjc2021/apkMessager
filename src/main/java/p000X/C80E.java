package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.80E, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C80E {
    public static String A00 = "";
    public static String A01 = "";
    public static String A02 = "";
    public static String A03 = "";
    public static String A04 = "";
    public static final Set A05 = new LinkedHashSet();
    public static final Set A06 = new LinkedHashSet();

    public static final CO5 A00(COS cos) {
        int iOrdinal = cos.ordinal();
        if (iOrdinal == 1) {
            return CO5.A0B;
        }
        if (iOrdinal == 2) {
            return CO5.A0A;
        }
        switch (iOrdinal) {
            case 5:
                return CO5.A0P;
            case 6:
                return CO5.A0N;
            case 7:
            default:
                return CO5.A0Q;
            case 8:
                return CO5.A0D;
            case 9:
                return CO5.A07;
            case 10:
                return CO5.A08;
            case 11:
                return CO5.A09;
            case 12:
                return CO5.A05;
            case 13:
                return CO5.A0C;
            case 14:
                return CO5.A06;
        }
    }

    public static final CO5 A01(COR cor) {
        switch (cor.ordinal()) {
            case 1:
                return CO5.A01;
            case 2:
            default:
                return CO5.A0Q;
            case 3:
            case 10:
                return CO5.A0F;
            case 4:
                return CO5.A0G;
            case 5:
                return CO5.A0L;
            case 6:
                return CO5.A0I;
            case 7:
                return CO5.A0P;
            case 8:
                return CO5.A0N;
            case 9:
                return CO5.A0O;
        }
    }

    public static final String A02(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -1446666299:
                    str2 = "keyframes";
                    break;
                case -1096937569:
                    str2 = "lottie";
                    break;
                case 111145:
                    str2 = "png";
                    break;
                case 3645340:
                    str2 = "webp";
                    break;
            }
            if (str.equals(str2)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(EnumC77263iL enumC77263iL, ThreadKey threadKey, Sticker sticker, COR cor, String str) {
        String str2;
        EnumC198459Zb enumC198459ZbA00;
        if (C24750yX.areEqual(str, "")) {
            return;
        }
        EnumC143496nE enumC143496nE = sticker.A0A;
        if (enumC143496nE != null) {
            str2 = sticker.A0F;
            if (AbstractC202349io.A00(enumC143496nE, str2) != null) {
                enumC198459ZbA00 = AbstractC202349io.A00(enumC143496nE, str2);
            } else {
                str2 = sticker.A0F;
                enumC198459ZbA00 = AbstractC188278uD.A00(str2) ? EnumC198459Zb.PAIR_AI_GENERATED : EnumC198459Zb.REGULAR;
            }
        }
        if (enumC198459ZbA00 == EnumC198459Zb.REGULAR || enumC198459ZbA00 == EnumC198459Zb.PAIR_AI_GENERATED || enumC198459ZbA00 == EnumC198459Zb.CUSTOM || enumC198459ZbA00 == EnumC198459Zb.AVATAR || enumC198459ZbA00 == EnumC198459Zb.CUTOUT_STICKER) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "msg_click_send_sticker");
            C271918d c271918dA00 = C271918d.A00(69267);
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("creation_session_id", str);
                c62112rgA0A.A5q(A01(cor), "send_source");
                c62112rgA0A.A7f(C18M.A00(466), (threadKey.A15() && enumC198459ZbA00 == EnumC198459Zb.PAIR_AI_GENERATED) ? ConstantsKt.CAMERA_ID_FRONT : sticker.A0D);
                c62112rgA0A.A7f(AbstractC93724aA.A00(158), str2);
                c62112rgA0A.A5q(enumC198459ZbA00, AbstractC93724aA.A00(205));
                AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
                c62112rgA0A.A7f("format", AbstractC184588mE.A01(str2) ? "webp" : A02(((C208809w7) c271918dA00.get()).A00(sticker)));
                c62112rgA0A.Beo();
            }
        }
    }

    public static final boolean A04(ThreadKey threadKey) {
        if (threadKey.A12() || threadKey.A11()) {
            return C18N.A1X(C1CO.A08(), 36320339401785597L);
        }
        return false;
    }
}
