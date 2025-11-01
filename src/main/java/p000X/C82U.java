package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* renamed from: X.82U */
/* loaded from: classes5.dex */
public final class C82U {
    public final C273418w A01 = C273518x.A00(16440);
    public final C273418w A00 = C273518x.A00(32785);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final C2FW A00(Context context, Emoji emoji, C82T c82t) {
        String str;
        C24750yX.A0G(context, 1);
        C24750yX.A0G(emoji, 2);
        String strA00 = emoji.A00();
        int iHashCode = ((C54652c6) AbstractC54632c4.A01).A00.A00.hashCode();
        if (AbstractC79953nV.A00(strA00)) {
            String hexString = Integer.toHexString(iHashCode);
            C56642gE c56642gE = Emoji.A02;
            if (strA00 == null) {
                C24750yX.A0F(strA00);
            }
            C24750yX.A0G(strA00, 0);
            StringBuilder sb = new StringBuilder();
            int[] iArrA05 = C56642gE.A05();
            int iA00 = C56642gE.A00(strA00, iArrA05);
            int iA06 = c56642gE.A06(iArrA05, iA00, false);
            for (int i = 0; i < iA06; i++) {
                if (i != 0) {
                    sb.append('_');
                }
                sb.append(Integer.toHexString(iArrA05[i]));
            }
            C56642gE.A04(iArrA05);
            String string = sb.toString();
            C24750yX.A0C(string);
            if (hexString == null) {
                C24750yX.A0F(hexString);
            }
            int i2 = Resources.getSystem().getDisplayMetrics().densityDpi;
            short s = c82t.wwwSizeLkp[i2 > 480 ? 4 : i2 > 320 ? 3 : i2 > 240 ? 2 : AbstractC165627oS.A1W(i2, 160)];
            int i3 = s & 3;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i3);
            sb2.append('/');
            sb2.append(s ^ i3);
            sb2.append('/');
            sb2.append(string);
            sb2.append(".png");
            String string2 = sb2.toString();
            char[] charArray = string2.toCharArray();
            C24750yX.A0C(charArray);
            int i4 = 317426846;
            for (char c : charArray) {
                i4 = ((i4 << 5) - i4) + c;
            }
            String hexString2 = Integer.toHexString(i4 & 255);
            C24750yX.A0C(hexString2);
            str = String.format(Locale.US, "%s/%s/%s/%s/%s", Arrays.copyOf(new Object[]{"https://www.facebook.com/images/mobileemoji", hexString, "emoji3", hexString2, string2}, 5));
            C24750yX.A0C(str);
        } else {
            str = null;
        }
        if (str == null) {
            return null;
        }
        C2FW c2fw = new C2FW(null, (C2DT) this.A00.A00.get(), (Executor) this.A01.A00.get());
        Resources resources = context.getResources();
        int i5 = c82t.f394dp;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("remote_emoji_");
        sb3.append(emoji);
        String string3 = sb3.toString();
        int iCeil = (int) Math.ceil(i5 * (resources.getDisplayMetrics().densityDpi / 160.0f));
        c2fw.A0B(iCeil, str, iCeil, string3);
        return c2fw;
    }
}
