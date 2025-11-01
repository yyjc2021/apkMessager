package p000X;

import android.net.Uri;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5x9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5x9 {
    public static final boolean A00(Uri uri) {
        if (!uri.equals(Uri.EMPTY)) {
            return false;
        }
        ((C19p) C272118f.A01(66011)).A02();
        return C18N.A1X(C1CO.A08(), 36322495487364119L);
    }

    @NeverInline
    public static final boolean A01(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        return EnumC143496nE.PAIR_AI_GENERATED == sticker.A0A || AbstractC188278uD.A00(sticker.A0F);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(Sticker sticker, Capabilities capabilities) {
        C24750yX.A0G(sticker, 0);
        EnumC143496nE enumC143496nE = sticker.A0A;
        int iOrdinal = enumC143496nE == null ? -1 : enumC143496nE.ordinal();
        int i = 282;
        if (iOrdinal == -1) {
            String str = sticker.A0F;
            if (!AbstractC188278uD.A00(str)) {
                if (!AbstractC184588mE.A01(str)) {
                }
            }
        } else if (iOrdinal == 6 || iOrdinal == 2 || iOrdinal == 5) {
            i = 149;
        } else if (iOrdinal != 4) {
            i = 3;
        }
        return capabilities.A00(i);
    }

    public static final boolean A03(String str) {
        return "369239263222822".equals(str) || "369239343222814".equals(str) || "369239383222810".equals(str) || "1414612202018851".equals(str) || "1414612185352186".equals(str) || "1414612162018855".equals(str);
    }

    public static final boolean A04(String str) {
        if (str != null) {
            return "227878347358915".equals(str) || "369239263222822".equals(str) || "369239343222814".equals(str) || "369239383222810".equals(str) || "1414612202018851".equals(str) || "1414612185352186".equals(str) || "1414612162018855".equals(str);
        }
        return false;
    }

    @NeverInline
    public final boolean A05(Sticker sticker) {
        Uri uri;
        C24750yX.A0G(sticker, 0);
        Uri uri2 = sticker.A01;
        return ((uri2 == null || A00(uri2)) && ((uri = sticker.A00) == null || A00(uri))) ? false : true;
    }
}
