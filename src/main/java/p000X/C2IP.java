package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2IP */
/* loaded from: classes2.dex */
public final class C2IP implements InterfaceC77103i2 {
    public final C273418w A00 = C273518x.A00(69479);
    public final C273418w A04 = C273518x.A00(66288);
    public final C273418w A01 = C273518x.A00(65805);
    public final C273418w A02 = C273518x.A00(65842);
    public final C273418w A05 = C273518x.A00(65843);
    public final C273418w A03 = C273518x.A00(68468);

    public static final int A00(int[] iArr, int i, int i2) {
        if (i2 > 0 && i2 < 11) {
            if (i2 > 1) {
                if (iArr[1] == 65039) {
                    i2--;
                } else {
                    System.arraycopy(iArr, 1, iArr, 2, i2 - 1);
                }
            }
            iArr[1] = i;
            if (iArr[i2] != 65039) {
                i2++;
            }
            AbstractC88624Ba abstractC88624Ba = AbstractC54582bz.A00;
            int[] iArr2 = abstractC88624Ba.A01;
            if (abstractC88624Ba.A02(iArr2, iArr, i2) == i2) {
                return i2;
            }
            if (i2 >= 6 && i2 < iArr.length - 1) {
                int i3 = i2 + 1;
                iArr[i2] = i;
                if (abstractC88624Ba.A02(iArr2, iArr, i3) == i3) {
                    return i3;
                }
            }
        }
        return -1;
    }

    private final C1I6 A01() {
        return (C1I6) this.A05.A00.get();
    }

    private final C123725s7 A02(String str, int i) {
        C50052Ij c50052IjA00 = C29181Hz.A00((C29181Hz) this.A01.A00.get());
        Typeface typeface = c50052IjA00 != null ? c50052IjA00.A00 : null;
        C24750yX.A0G(str, 0);
        return new C123725s7(typeface, str, i);
    }

    public static final BasicEmoji A03(C2IP c2ip, String str) {
        if (!AbstractC79953nV.A00(str)) {
            return null;
        }
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        c2ip.A01().A01();
        c2ip.A02.A00.get();
        return new BasicEmoji(str);
    }

    private final List A04() {
        A01().A01();
        C273418w.A0G(this.A02);
        EmojiSet.Metadata[] metadataArr = new EmojiSet.Metadata[9];
        C18P.A1E(EnumC681738u.A0A, new Emoji[0], metadataArr, 0);
        EnumC681738u enumC681738u = EnumC681738u.A0B;
        Emoji[] emojiArr = new Emoji[393];
        C18N.A1P("\u1f600", emojiArr, 0);
        emojiArr[1] = C18N.A0Y("\u1f603");
        emojiArr[2] = C18N.A0Y("\u1f604");
        emojiArr[3] = C18N.A0Y("\u1f601");
        emojiArr[4] = C18N.A0Y("\u1f606");
        emojiArr[5] = C18N.A0Y("\u1f979");
        emojiArr[6] = C18N.A0Y("\u1f605");
        emojiArr[7] = C18N.A0Y("\u1f602");
        emojiArr[8] = C18N.A0Y("\u1f923");
        C18N.A1P("\u1f972", emojiArr, 9);
        emojiArr[10] = C18N.A0Y("\u263a\ufe0f");
        emojiArr[11] = C18N.A0Y("\u1f60a");
        emojiArr[12] = C18N.A0Y("\u1f607");
        emojiArr[13] = C18N.A0Y("\u1f642");
        emojiArr[14] = C18N.A0Y("\u1f643");
        emojiArr[15] = C18N.A0Y("\u1f609");
        emojiArr[16] = C18N.A0Y("\u1f60c");
        emojiArr[17] = C18N.A0Y("\u1f60d");
        emojiArr[18] = C18N.A0Y("\u1f970");
        emojiArr[19] = C18N.A0Y("\u1f618");
        emojiArr[20] = C18N.A0Y("\u1f617");
        emojiArr[21] = C18N.A0Y("\u1f619");
        emojiArr[22] = C18N.A0Y("\u1f61a");
        emojiArr[23] = C18N.A0Y("\u1f60b");
        emojiArr[24] = C18N.A0Y("\u1f61b");
        emojiArr[25] = C18N.A0Y("\u1f61d");
        emojiArr[26] = C18N.A0Y("\u1f61c");
        emojiArr[27] = C18N.A0Y("\u1f92a");
        emojiArr[28] = C18N.A0Y("\u1f928");
        emojiArr[29] = C18N.A0Y("\u1f9d0");
        emojiArr[30] = C18N.A0Y("\u1f913");
        emojiArr[31] = C18N.A0Y("\u1f60e");
        emojiArr[32] = C18N.A0Y("\u1f978");
        emojiArr[33] = C18N.A0Y("\u1f929");
        emojiArr[34] = C18N.A0Y("\u1f973");
        emojiArr[35] = C18N.A0Y("\u1f60f");
        emojiArr[36] = C18N.A0Y("\u1f612");
        emojiArr[37] = C18N.A0Y("\u1f61e");
        emojiArr[38] = C18N.A0Y("\u1f614");
        emojiArr[39] = C18N.A0Y("\u1f61f");
        emojiArr[40] = C18N.A0Y("\u1f615");
        emojiArr[41] = C18N.A0Y("\u1f641");
        emojiArr[42] = C18N.A0Y("\u2639\ufe0f");
        emojiArr[43] = C18N.A0Y("\u1f623");
        emojiArr[44] = C18N.A0Y("\u1f616");
        emojiArr[45] = C18N.A0Y("\u1f62b");
        emojiArr[46] = C18N.A0Y("\u1f629");
        emojiArr[47] = C18N.A0Y("\u1f97a");
        emojiArr[48] = C18N.A0Y("\u1f622");
        emojiArr[49] = C18N.A0Y("\u1f62d");
        emojiArr[50] = C18N.A0Y("\u1f624");
        emojiArr[51] = C18N.A0Y("\u1f620");
        emojiArr[52] = C18N.A0Y("\u1f621");
        emojiArr[53] = C18N.A0Y("\u1f92c");
        emojiArr[54] = C18N.A0Y("\u1f92f");
        emojiArr[55] = C18N.A0Y("\u1f633");
        emojiArr[56] = C18N.A0Y("\u1f975");
        emojiArr[57] = C18N.A0Y("\u1f976");
        emojiArr[58] = C18N.A0Y("\u1f636\u200d\u1f32b\ufe0f");
        emojiArr[59] = C18N.A0Y("\u1f631");
        emojiArr[60] = C18N.A0Y("\u1f628");
        emojiArr[61] = C18N.A0Y("\u1f630");
        emojiArr[62] = C18N.A0Y("\u1f625");
        emojiArr[63] = C18N.A0Y("\u1f613");
        emojiArr[64] = C18N.A0Y("\u1f917");
        emojiArr[65] = C18N.A0Y("\u1f914");
        emojiArr[66] = C18N.A0Y("\u1fae3");
        emojiArr[67] = C18N.A0Y("\u1f92d");
        emojiArr[68] = C18N.A0Y("\u1fae2");
        emojiArr[69] = C18N.A0Y("\u1fae1");
        emojiArr[70] = C18N.A0Y("\u1f92b");
        emojiArr[71] = C18N.A0Y("\u1fae0");
        emojiArr[72] = C18N.A0Y("\u1f925");
        emojiArr[73] = C18N.A0Y("\u1f636");
        emojiArr[74] = C18N.A0Y("\u1fae5");
        emojiArr[75] = C18N.A0Y("\u1f610");
        emojiArr[76] = C18N.A0Y("\u1fae4");
        emojiArr[77] = C18N.A0Y("\u1f611");
        emojiArr[78] = C18N.A0Y("\u1f62c");
        emojiArr[79] = C18N.A0Y("\u1f644");
        emojiArr[80] = C18N.A0Y("\u1f62f");
        emojiArr[81] = C18N.A0Y("\u1f626");
        emojiArr[82] = C18N.A0Y("\u1f627");
        emojiArr[83] = C18N.A0Y("\u1f62e");
        emojiArr[84] = C18N.A0Y("\u1f632");
        emojiArr[85] = C18N.A0Y("\u1f971");
        emojiArr[86] = C18N.A0Y("\u1fae9");
        emojiArr[87] = C18N.A0Y("\u1f634");
        emojiArr[88] = C18N.A0Y("\u1f924");
        emojiArr[89] = C18N.A0Y("\u1f62a");
        emojiArr[90] = C18N.A0Y("\u1f62e\u200d\u1f4a8");
        emojiArr[91] = C18N.A0Y("\u1f635");
        emojiArr[92] = C18N.A0Y("\u1f635\u200d\u1f4ab");
        emojiArr[93] = C18N.A0Y("\u1f910");
        emojiArr[94] = C18N.A0Y("\u1f974");
        emojiArr[95] = C18N.A0Y("\u1f922");
        emojiArr[96] = C18N.A0Y("\u1f92e");
        emojiArr[97] = C18N.A0Y("\u1f927");
        emojiArr[98] = C18N.A0Y("\u1f637");
        emojiArr[99] = C18N.A0Y("\u1f912");
        emojiArr[100] = C18N.A0Y("\u1f915");
        emojiArr[101] = C18N.A0Y("\u1f911");
        emojiArr[102] = C18N.A0Y("\u1f920");
        emojiArr[103] = C18N.A0Y("\u1f608");
        emojiArr[104] = C18N.A0Y("\u1f47f");
        emojiArr[105] = C18N.A0Y("\u1f479");
        emojiArr[106] = C18N.A0Y("\u1f47a");
        emojiArr[107] = C18N.A0Y("\u1f921");
        emojiArr[108] = C18N.A0Y("\u1f4a9");
        emojiArr[109] = C18N.A0Y("\u1f47b");
        emojiArr[110] = C18N.A0Y("\u1f480");
        emojiArr[111] = C18N.A0Y("\u2620\ufe0f");
        emojiArr[112] = C18N.A0Y("\u1f47d");
        emojiArr[113] = C18N.A0Y("\u1f47e");
        emojiArr[114] = C18N.A0Y("\u1f916");
        emojiArr[115] = C18N.A0Y("\u1f383");
        emojiArr[116] = C18N.A0Y("\u1f63a");
        emojiArr[117] = C18N.A0Y("\u1f638");
        emojiArr[118] = C18N.A0Y("\u1f639");
        emojiArr[119] = C18N.A0Y("\u1f63b");
        emojiArr[120] = C18N.A0Y("\u1f63c");
        emojiArr[121] = C18N.A0Y("\u1f63d");
        emojiArr[122] = C18N.A0Y("\u1f640");
        emojiArr[123] = C18N.A0Y("\u1f63f");
        emojiArr[124] = C18N.A0Y("\u1f63e");
        emojiArr[125] = C18N.A0Y("\u1f932");
        emojiArr[126] = C18N.A0Y("\u1f450");
        emojiArr[127] = C18N.A0Y("\u1f64c");
        emojiArr[128] = C18N.A0Y("\u1f44f");
        emojiArr[129] = C18N.A0Y("\u1f91d");
        emojiArr[130] = C18N.A0Y("\u1f44d");
        emojiArr[131] = C18N.A0Y("\u1f44e");
        emojiArr[132] = C18N.A0Y("\u1f44a");
        emojiArr[133] = C18N.A0Y("\u270a");
        emojiArr[134] = C18N.A0Y("\u1f91b");
        emojiArr[135] = C18N.A0Y("\u1f91c");
        emojiArr[136] = C18N.A0Y("\u1f91e");
        emojiArr[137] = C18N.A0Y("\u270c\ufe0f");
        emojiArr[138] = C18N.A0Y("\u1f91f");
        emojiArr[139] = C18N.A0Y("\u1f918");
        emojiArr[140] = C18N.A0Y("\u1f44c");
        emojiArr[141] = C18N.A0Y("\u1f90f");
        emojiArr[142] = C18N.A0Y("\u1f448");
        emojiArr[143] = C18N.A0Y("\u1f449");
        emojiArr[144] = C18N.A0Y("\u1f446");
        emojiArr[145] = C18N.A0Y("\u1f447");
        emojiArr[146] = C18N.A0Y("\u261d\ufe0f");
        emojiArr[147] = C18N.A0Y("\u270b");
        emojiArr[148] = C18N.A0Y("\u1f91a");
        emojiArr[149] = C18N.A0Y("\u1f590\ufe0f");
        emojiArr[150] = C18N.A0Y("\u1f596");
        emojiArr[151] = C18N.A0Y("\u1f44b");
        emojiArr[152] = C18N.A0Y("\u1f919");
        emojiArr[153] = C18N.A0Y("\u1f4aa");
        emojiArr[154] = C18N.A0Y("\u1f595");
        emojiArr[155] = C18N.A0Y("\u270d\ufe0f");
        emojiArr[156] = C18N.A0Y("\u1f64f");
        emojiArr[157] = C18N.A0Y("\u1f9be");
        emojiArr[158] = C18N.A0Y("\u1f9bf");
        emojiArr[159] = C18N.A0Y("\u1f9b6");
        emojiArr[160] = C18N.A0Y("\u1f9b5");
        emojiArr[161] = C18N.A0Y("\u1f484");
        emojiArr[162] = C18N.A0Y("\u1f48b");
        emojiArr[163] = C18N.A0Y("\u1f444");
        emojiArr[164] = C18N.A0Y("\u1f9b7");
        emojiArr[165] = C18N.A0Y("\u1f445");
        emojiArr[166] = C18N.A0Y("\u1f442");
        emojiArr[167] = C18N.A0Y("\u1f9bb");
        emojiArr[168] = C18N.A0Y("\u1f443");
        emojiArr[169] = C18N.A0Y("\u1f463");
        emojiArr[170] = C18N.A0Y("\u1f441\ufe0f");
        emojiArr[171] = C18N.A0Y("\u1f440");
        emojiArr[172] = C18N.A0Y("\u1f9e0");
        emojiArr[173] = C18N.A0Y("\u1f5e3\ufe0f");
        emojiArr[174] = C18N.A0Y("\u1f464");
        emojiArr[175] = C18N.A0Y("\u1f465");
        emojiArr[176] = C18N.A0Y("\u1f476");
        emojiArr[177] = C18N.A0Y("\u1f467");
        emojiArr[178] = C18N.A0Y("\u1f9d2");
        emojiArr[179] = C18N.A0Y("\u1f466");
        emojiArr[180] = C18N.A0Y("\u1f469");
        emojiArr[181] = C18N.A0Y("\u1f9d1");
        emojiArr[182] = C18N.A0Y("\u1f468");
        emojiArr[183] = C18N.A0Y("\u1f469\u200d\u1f9b1");
        emojiArr[184] = C18N.A0Y("\u1f468\u200d\u1f9b1");
        emojiArr[185] = C18N.A0Y("\u1f469\u200d\u1f9b0");
        emojiArr[186] = C18N.A0Y("\u1f468\u200d\u1f9b0");
        emojiArr[187] = C18N.A0Y("\u1f471\u200d\u2640\ufe0f");
        emojiArr[188] = C18N.A0Y("\u1f471\u200d\u2642\ufe0f");
        emojiArr[189] = C18N.A0Y("\u1f469\u200d\u1f9b3");
        emojiArr[190] = C18N.A0Y("\u1f468\u200d\u1f9b3");
        emojiArr[191] = C18N.A0Y("\u1f469\u200d\u1f9b2");
        emojiArr[192] = C18N.A0Y("\u1f468\u200d\u1f9b2");
        emojiArr[193] = C18N.A0Y("\u1f9d4");
        emojiArr[194] = C18N.A0Y("\u1f475");
        emojiArr[195] = C18N.A0Y("\u1f9d3");
        emojiArr[196] = C18N.A0Y("\u1f474");
        emojiArr[197] = C18N.A0Y("\u1f472");
        emojiArr[198] = C18N.A0Y("\u1f473\u200d\u2640\ufe0f");
        emojiArr[199] = C18N.A0Y("\u1f473\u200d\u2642\ufe0f");
        emojiArr[200] = C18N.A0Y("\u1f9d5");
        emojiArr[201] = C18N.A0Y("\u1f46e\u200d\u2640\ufe0f");
        emojiArr[202] = C18N.A0Y("\u1f46e\u200d\u2642\ufe0f");
        emojiArr[203] = C18N.A0Y("\u1f477\u200d\u2640\ufe0f");
        emojiArr[204] = C18N.A0Y("\u1f477\u200d\u2642\ufe0f");
        emojiArr[205] = C18N.A0Y("\u1f482\u200d\u2640\ufe0f");
        emojiArr[206] = C18N.A0Y("\u1f482\u200d\u2642\ufe0f");
        emojiArr[207] = C18N.A0Y("\u1f575\ufe0f\u200d\u2640\ufe0f");
        emojiArr[208] = C18N.A0Y("\u1f575\ufe0f\u200d\u2642\ufe0f");
        emojiArr[209] = C18N.A0Y("\u1f469\u200d\u2695\ufe0f");
        emojiArr[210] = C18N.A0Y("\u1f468\u200d\u2695\ufe0f");
        emojiArr[211] = C18N.A0Y("\u1f469\u200d\u1f33e");
        emojiArr[212] = C18N.A0Y("\u1f468\u200d\u1f33e");
        emojiArr[213] = C18N.A0Y("\u1f469\u200d\u1f373");
        emojiArr[214] = C18N.A0Y("\u1f468\u200d\u1f373");
        emojiArr[215] = C18N.A0Y("\u1f469\u200d\u1f393");
        emojiArr[216] = C18N.A0Y("\u1f468\u200d\u1f393");
        emojiArr[217] = C18N.A0Y("\u1f469\u200d\u1f3a4");
        emojiArr[218] = C18N.A0Y("\u1f468\u200d\u1f3a4");
        emojiArr[219] = C18N.A0Y("\u1f469\u200d\u1f3eb");
        emojiArr[220] = C18N.A0Y("\u1f468\u200d\u1f3eb");
        emojiArr[221] = C18N.A0Y("\u1f469\u200d\u1f3ed");
        emojiArr[222] = C18N.A0Y("\u1f468\u200d\u1f3ed");
        emojiArr[223] = C18N.A0Y("\u1f469\u200d\u1f4bb");
        emojiArr[224] = C18N.A0Y("\u1f468\u200d\u1f4bb");
        emojiArr[225] = C18N.A0Y("\u1f469\u200d\u1f4bc");
        emojiArr[226] = C18N.A0Y("\u1f468\u200d\u1f4bc");
        emojiArr[227] = C18N.A0Y("\u1f469\u200d\u1f527");
        emojiArr[228] = C18N.A0Y("\u1f468\u200d\u1f527");
        emojiArr[229] = C18N.A0Y("\u1f469\u200d\u1f52c");
        emojiArr[230] = C18N.A0Y("\u1f468\u200d\u1f52c");
        emojiArr[231] = C18N.A0Y("\u1f469\u200d\u1f3a8");
        emojiArr[232] = C18N.A0Y("\u1f468\u200d\u1f3a8");
        emojiArr[233] = C18N.A0Y("\u1f469\u200d\u1f692");
        emojiArr[234] = C18N.A0Y("\u1f468\u200d\u1f692");
        emojiArr[235] = C18N.A0Y("\u1f469\u200d\u2708\ufe0f");
        emojiArr[236] = C18N.A0Y("\u1f468\u200d\u2708\ufe0f");
        emojiArr[237] = C18N.A0Y("\u1f469\u200d\u1f680");
        emojiArr[238] = C18N.A0Y("\u1f468\u200d\u1f680");
        emojiArr[239] = C18N.A0Y("\u1f469\u200d\u2696\ufe0f");
        emojiArr[240] = C18N.A0Y("\u1f468\u200d\u2696\ufe0f");
        emojiArr[241] = C18N.A0Y("\u1f470");
        emojiArr[242] = C18N.A0Y("\u1f935");
        emojiArr[243] = C18N.A0Y("\u1f478");
        emojiArr[244] = C18N.A0Y("\u1f934");
        emojiArr[245] = C18N.A0Y("\u1f9b8\u200d\u2640\ufe0f");
        emojiArr[246] = C18N.A0Y("\u1f9b8\u200d\u2642\ufe0f");
        emojiArr[247] = C18N.A0Y("\u1f9b9\u200d\u2640\ufe0f");
        emojiArr[248] = C18N.A0Y("\u1f9b9\u200d\u2642\ufe0f");
        emojiArr[249] = C18N.A0Y("\u1f936");
        emojiArr[250] = C18N.A0Y("\u1f385");
        emojiArr[251] = C18N.A0Y("\u1f9d9\u200d\u2640\ufe0f");
        emojiArr[252] = C18N.A0Y("\u1f9d9\u200d\u2642\ufe0f");
        emojiArr[253] = C18N.A0Y("\u1f9dd\u200d\u2640\ufe0f");
        emojiArr[254] = C18N.A0Y("\u1f9dd\u200d\u2642\ufe0f");
        emojiArr[255] = C18N.A0Y("\u1f9db\u200d\u2640\ufe0f");
        emojiArr[256] = C18N.A0Y("\u1f9db\u200d\u2642\ufe0f");
        emojiArr[257] = C18N.A0Y("\u1f9df\u200d\u2640\ufe0f");
        emojiArr[258] = C18N.A0Y("\u1f9df\u200d\u2642\ufe0f");
        emojiArr[259] = C18N.A0Y("\u1f9de\u200d\u2640\ufe0f");
        emojiArr[260] = C18N.A0Y("\u1f9de\u200d\u2642\ufe0f");
        emojiArr[261] = C18N.A0Y("\u1f9dc\u200d\u2640\ufe0f");
        emojiArr[262] = C18N.A0Y("\u1f9dc\u200d\u2642\ufe0f");
        emojiArr[263] = C18N.A0Y("\u1f9da\u200d\u2640\ufe0f");
        emojiArr[264] = C18N.A0Y("\u1f9da\u200d\u2642\ufe0f");
        emojiArr[265] = C18N.A0Y("\u1f47c");
        emojiArr[266] = C18N.A0Y("\u1f930");
        emojiArr[267] = C18N.A0Y("\u1f931");
        emojiArr[268] = C18N.A0Y("\u1f647\u200d\u2640\ufe0f");
        emojiArr[269] = C18N.A0Y("\u1f647\u200d\u2642\ufe0f");
        emojiArr[270] = C18N.A0Y("\u1f481\u200d\u2640\ufe0f");
        emojiArr[271] = C18N.A0Y("\u1f481\u200d\u2642\ufe0f");
        emojiArr[272] = C18N.A0Y("\u1f645\u200d\u2640\ufe0f");
        emojiArr[273] = C18N.A0Y("\u1f645\u200d\u2642\ufe0f");
        emojiArr[274] = C18N.A0Y("\u1f646\u200d\u2640\ufe0f");
        emojiArr[275] = C18N.A0Y("\u1f646\u200d\u2642\ufe0f");
        emojiArr[276] = C18N.A0Y("\u1f64b\u200d\u2640\ufe0f");
        emojiArr[277] = C18N.A0Y("\u1f64b\u200d\u2642\ufe0f");
        emojiArr[278] = C18N.A0Y("\u1f926\u200d\u2640\ufe0f");
        emojiArr[279] = C18N.A0Y("\u1f926\u200d\u2642\ufe0f");
        emojiArr[280] = C18N.A0Y("\u1f937\u200d\u2640\ufe0f");
        emojiArr[281] = C18N.A0Y("\u1f937\u200d\u2642\ufe0f");
        emojiArr[282] = C18N.A0Y("\u1f9cf\u200d\u2640\ufe0f");
        emojiArr[283] = C18N.A0Y("\u1f9cf\u200d\u2642\ufe0f");
        emojiArr[284] = C18N.A0Y("\u1f64e\u200d\u2640\ufe0f");
        emojiArr[285] = C18N.A0Y("\u1f64e\u200d\u2642\ufe0f");
        emojiArr[286] = C18N.A0Y("\u1f64d\u200d\u2640\ufe0f");
        emojiArr[287] = C18N.A0Y("\u1f64d\u200d\u2642\ufe0f");
        emojiArr[288] = C18N.A0Y("\u1f487\u200d\u2640\ufe0f");
        emojiArr[289] = C18N.A0Y("\u1f487\u200d\u2642\ufe0f");
        emojiArr[290] = C18N.A0Y("\u1f486\u200d\u2640\ufe0f");
        emojiArr[291] = C18N.A0Y("\u1f486\u200d\u2642\ufe0f");
        emojiArr[292] = C18N.A0Y("\u1f9d6\u200d\u2640\ufe0f");
        emojiArr[293] = C18N.A0Y("\u1f9d6\u200d\u2642\ufe0f");
        emojiArr[294] = C18N.A0Y("\u1f485");
        emojiArr[295] = C18N.A0Y("\u1f933");
        emojiArr[296] = C18N.A0Y("\u1f483");
        emojiArr[297] = C18N.A0Y("\u1f57a");
        emojiArr[298] = C18N.A0Y("\u1f46f\u200d\u2640\ufe0f");
        emojiArr[299] = C18N.A0Y("\u1f46f\u200d\u2642\ufe0f");
        emojiArr[300] = C18N.A0Y("\u1f574\ufe0f");
        emojiArr[301] = C18N.A0Y("\u1f6b6\u200d\u2640\ufe0f");
        emojiArr[302] = C18N.A0Y("\u1f6b6\u200d\u2642\ufe0f");
        emojiArr[303] = C18N.A0Y("\u1f9cd\u200d\u2640\ufe0f");
        emojiArr[304] = C18N.A0Y("\u1f9cd\u200d\u2642\ufe0f");
        emojiArr[305] = C18N.A0Y("\u1f9ce\u200d\u2640\ufe0f");
        emojiArr[306] = C18N.A0Y("\u1f9ce\u200d\u2642\ufe0f");
        emojiArr[307] = C18N.A0Y("\u1f469\u200d\u1f9af");
        emojiArr[308] = C18N.A0Y("\u1f468\u200d\u1f9af");
        emojiArr[309] = C18N.A0Y("\u1f469\u200d\u1f9bc");
        emojiArr[310] = C18N.A0Y("\u1f468\u200d\u1f9bc");
        emojiArr[311] = C18N.A0Y("\u1f469\u200d\u1f9bd");
        emojiArr[312] = C18N.A0Y("\u1f468\u200d\u1f9bd");
        emojiArr[313] = C18N.A0Y("\u1f3c3\u200d\u2640\ufe0f");
        emojiArr[314] = C18N.A0Y("\u1f3c3\u200d\u2642\ufe0f");
        emojiArr[315] = C18N.A0Y("\u1f46b");
        emojiArr[316] = C18N.A0Y("\u1f46d");
        emojiArr[317] = C18N.A0Y("\u1f46c");
        emojiArr[318] = C18N.A0Y("\u1f491");
        emojiArr[319] = C18N.A0Y("\u1f469\u200d\u2764\ufe0f\u200d\u1f469");
        emojiArr[320] = C18N.A0Y("\u1f468\u200d\u2764\ufe0f\u200d\u1f468");
        emojiArr[321] = C18N.A0Y("\u1f48f");
        emojiArr[322] = C18N.A0Y("\u1f469\u200d\u2764\ufe0f\u200d\u1f48b\u200d\u1f469");
        emojiArr[323] = C18N.A0Y("\u1f468\u200d\u2764\ufe0f\u200d\u1f48b\u200d\u1f468");
        emojiArr[324] = C18N.A0Y("\u1f468\u200d\u1f469\u200d\u1f466");
        emojiArr[325] = C18N.A0Y("\u1f468\u200d\u1f469\u200d\u1f467");
        emojiArr[326] = C18N.A0Y("\u1f468\u200d\u1f469\u200d\u1f467\u200d\u1f466");
        emojiArr[327] = C18N.A0Y("\u1f468\u200d\u1f469\u200d\u1f466\u200d\u1f466");
        emojiArr[328] = C18N.A0Y("\u1f468\u200d\u1f469\u200d\u1f467\u200d\u1f467");
        emojiArr[329] = C18N.A0Y("\u1f469\u200d\u1f469\u200d\u1f466");
        emojiArr[330] = C18N.A0Y("\u1f469\u200d\u1f469\u200d\u1f467");
        emojiArr[331] = C18N.A0Y("\u1f469\u200d\u1f469\u200d\u1f467\u200d\u1f466");
        emojiArr[332] = C18N.A0Y("\u1f469\u200d\u1f469\u200d\u1f466\u200d\u1f466");
        emojiArr[333] = C18N.A0Y("\u1f469\u200d\u1f469\u200d\u1f467\u200d\u1f467");
        emojiArr[334] = C18N.A0Y("\u1f468\u200d\u1f468\u200d\u1f466");
        emojiArr[335] = C18N.A0Y("\u1f468\u200d\u1f468\u200d\u1f467");
        emojiArr[336] = C18N.A0Y("\u1f468\u200d\u1f468\u200d\u1f467\u200d\u1f466");
        emojiArr[337] = C18N.A0Y("\u1f468\u200d\u1f468\u200d\u1f466\u200d\u1f466");
        emojiArr[338] = C18N.A0Y("\u1f468\u200d\u1f468\u200d\u1f467\u200d\u1f467");
        emojiArr[339] = C18N.A0Y("\u1f469\u200d\u1f466");
        emojiArr[340] = C18N.A0Y("\u1f469\u200d\u1f467");
        emojiArr[341] = C18N.A0Y("\u1f469\u200d\u1f467\u200d\u1f466");
        emojiArr[342] = C18N.A0Y("\u1f469\u200d\u1f466\u200d\u1f466");
        emojiArr[343] = C18N.A0Y("\u1f469\u200d\u1f467\u200d\u1f467");
        emojiArr[344] = C18N.A0Y("\u1f468\u200d\u1f466");
        emojiArr[345] = C18N.A0Y("\u1f468\u200d\u1f467");
        emojiArr[346] = C18N.A0Y("\u1f468\u200d\u1f467\u200d\u1f466");
        emojiArr[347] = C18N.A0Y("\u1f468\u200d\u1f466\u200d\u1f466");
        emojiArr[348] = C18N.A0Y("\u1f468\u200d\u1f467\u200d\u1f467");
        emojiArr[349] = C18N.A0Y("\u1f9f6");
        emojiArr[350] = C18N.A0Y("\u1f9f5");
        emojiArr[351] = C18N.A0Y("\u1f9e5");
        emojiArr[352] = C18N.A0Y("\u1f97c");
        emojiArr[353] = C18N.A0Y("\u1f45a");
        emojiArr[354] = C18N.A0Y("\u1f455");
        emojiArr[355] = C18N.A0Y("\u1f456");
        emojiArr[356] = C18N.A0Y("\u1f454");
        emojiArr[357] = C18N.A0Y("\u1f457");
        emojiArr[358] = C18N.A0Y("\u1fa71");
        emojiArr[359] = C18N.A0Y("\u1f459");
        emojiArr[360] = C18N.A0Y("\u1fa73");
        emojiArr[361] = C18N.A0Y("\u1fa72");
        emojiArr[362] = C18N.A0Y("\u1f458");
        emojiArr[363] = C18N.A0Y("\u1f97b");
        emojiArr[364] = C18N.A0Y("\u1f9ba");
        emojiArr[365] = C18N.A0Y("\u1f97f");
        emojiArr[366] = C18N.A0Y("\u1f460");
        emojiArr[367] = C18N.A0Y("\u1f461");
        emojiArr[368] = C18N.A0Y("\u1f462");
        emojiArr[369] = C18N.A0Y("\u1fa70");
        emojiArr[370] = C18N.A0Y("\u1f45e");
        emojiArr[371] = C18N.A0Y("\u1f45f");
        emojiArr[372] = C18N.A0Y("\u1f97e");
        emojiArr[373] = C18N.A0Y("\u1f9e6");
        emojiArr[374] = C18N.A0Y("\u1f9e4");
        emojiArr[375] = C18N.A0Y("\u1f9e3");
        emojiArr[376] = C18N.A0Y("\u1f3a9");
        emojiArr[377] = C18N.A0Y("\u1f9e2");
        emojiArr[378] = C18N.A0Y("\u1f452");
        emojiArr[379] = C18N.A0Y("\u1f393");
        emojiArr[380] = C18N.A0Y("\u26d1\ufe0f");
        emojiArr[381] = C18N.A0Y("\u1f451");
        emojiArr[382] = C18N.A0Y("\u1f48d");
        return C2IN.A01(enumC681738u, metadataArr, emojiArr);
    }

    @Override // p000X.InterfaceC77103i2
    public boolean A6A(Spannable spannable) {
        return A6B(spannable, 0, spannable.length());
    }

    @Override // p000X.InterfaceC77103i2
    public boolean A6B(Spannable spannable, int i, int i2) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A01().A01();
        C50062Ik c50062Ik = (C50062Ik) this.A04.A00.get();
        return c50062Ik.A04(spannable, (int) TypedValue.applyDimension(1, 32.0f, c50062Ik.A02.getResources().getDisplayMetrics()), i, i2, true);
    }

    @Override // p000X.InterfaceC77103i2
    public boolean A7b(Spannable spannable, int i) {
        A01().A01();
        C4G5 c4g5 = (C4G5) this.A04.A00.get();
        C24750yX.A0G(spannable, 0);
        return c4g5.A04(spannable, i, 0, -1, true);
    }

    @Override // p000X.InterfaceC77103i2
    public boolean A7c(Spannable spannable, int i) {
        C24750yX.A0G(spannable, 0);
        A01().A01();
        return ((C4G5) this.A04.A00.get()).A04(spannable, i, 0, -1, true);
    }

    @Override // p000X.InterfaceC77103i2
    public void A7d(Spannable spannable, int i, int i2, int i3, boolean z) {
        A01().A01();
        ((C4G5) this.A04.A00.get()).A04(spannable, i, i2, i3, z);
    }

    @Override // p000X.InterfaceC77103i2
    public List A9E(List list, int i) {
        C24750yX.A0G(list, 0);
        if (i >= 127995 && i <= 127999) {
            int[] iArrA05 = C56642gE.A05();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Emoji emojiA0Y = (Emoji) it.next();
                C24750yX.A0G(emojiA0Y, 1);
                int iA00 = A00(iArrA05, i, C56642gE.A00(emojiA0Y.A00(), iArrA05));
                if (iA00 >= 0) {
                    emojiA0Y = C18N.A0Y(new String(iArrA05, 0, iA00));
                }
                arrayListA0t.add(emojiA0Y);
            }
            C56642gE.A04(iArrA05);
            list = Collections.unmodifiableList(arrayListA0t);
            C24750yX.A0C(list);
        }
        C1BN.A09();
        A01().A01();
        return list;
    }

    @Override // p000X.InterfaceC77103i2
    public List AKC() {
        C1BN.A09();
        List listA04 = A04();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = listA04.size();
        for (int i = 0; i < size; i++) {
            arrayListA0t.add(A01().A00((EmojiSet.Metadata) listA04.get(i)));
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
        C24750yX.A0C(listUnmodifiableList);
        return listUnmodifiableList;
    }

    @Override // p000X.InterfaceC77103i2
    public List AKD(int i) {
        C1BN.A09();
        List listA04 = A04();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = listA04.size();
        for (int i2 = 0; i2 < size; i2++) {
            EmojiSet.Metadata metadata = (EmojiSet.Metadata) listA04.get(i2);
            arrayListA0t.add(A01().A00(new EmojiSet.Metadata(metadata.A00, A9E(metadata.A01, i))));
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
        C24750yX.A0C(listUnmodifiableList);
        return listUnmodifiableList;
    }

    @Override // p000X.InterfaceC77103i2
    public Drawable AbQ(Emoji emoji) {
        C24750yX.A0G(emoji, 0);
        return Alb(emoji, AbstractC143086mX.A00);
    }

    @Override // p000X.InterfaceC77103i2
    public Drawable Alb(Emoji emoji, int i) {
        C24750yX.A0G(emoji, 0);
        A01().A01();
        return A02(emoji.A00(), i);
    }

    @Override // p000X.InterfaceC77103i2
    @NeverInline
    public Drawable Alc(String str, int i) {
        if (!BcV(str)) {
            return null;
        }
        A01().A01();
        if (str != null) {
            return A02(str, i);
        }
        return null;
    }

    @Override // p000X.InterfaceC77103i2
    public Drawable Ald(Context context, String str, int i) {
        BasicEmoji basicEmojiA03 = A03(this, str);
        if (basicEmojiA03 == null) {
            return null;
        }
        A01().A01();
        C50052Ij c50052IjA00 = C29181Hz.A00((C29181Hz) this.A01.A00.get());
        if (c50052IjA00 != null && c50052IjA00.A00 != null) {
            return A02(basicEmojiA03.A00(), i);
        }
        C1BN.A0E(context);
        C2FW c2fwA00 = ((C82U) C273418w.A0D(this.A03)).A00(context, basicEmojiA03, C82T.A03);
        if (c2fwA00 == null) {
            return null;
        }
        c2fwA00.setBounds(0, 0, i, i);
        return c2fwA00;
    }

    @Override // p000X.InterfaceC77103i2
    public List Alf(Emoji emoji) {
        List listA07;
        int i;
        String str;
        C24750yX.A0G(emoji, 0);
        A01();
        String strA00 = emoji.A00();
        C24750yX.A0G(strA00, 2);
        int[] iArrA05 = C56642gE.A05();
        int iA00 = C56642gE.A00(strA00, iArrA05);
        if (iA00 <= 1 || (i = iArrA05[1]) < 127995 || i > 127999) {
            int iA002 = A00(iArrA05, 127995, iA00);
            if (iA002 < 0) {
                C56642gE.A04(iArrA05);
                listA07 = C24750yX.A07(emoji);
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(emoji);
                int i2 = 127995;
                do {
                    iArrA05[1] = i2;
                    arrayListA0t.add(C18N.A0Y(new String(iArrA05, 0, iA002)));
                    i2++;
                } while (i2 != 128000);
                C56642gE.A04(iArrA05);
                List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
                C24750yX.A0C(listUnmodifiableList);
                listA07 = listUnmodifiableList;
            }
        } else {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (iA00 <= 2) {
                str = new String(iArrA05, 0, 1);
            } else {
                int i3 = iA00 - 2;
                System.arraycopy(iArrA05, 2, iArrA05, 1, i3);
                str = new String(iArrA05, 0, iA00 - 1);
                System.arraycopy(iArrA05, 1, iArrA05, 2, i3);
            }
            arrayListA0t2.add(C18N.A0Y(str));
            int i4 = 127995;
            do {
                iArrA05[1] = i4;
                arrayListA0t2.add(C18N.A0Y(new String(iArrA05, 0, iA00)));
                i4++;
            } while (i4 != 128000);
            C56642gE.A04(iArrA05);
            listA07 = arrayListA0t2;
        }
        C1BN.A09();
        A01().A01();
        return listA07;
    }

    @Override // p000X.InterfaceC77103i2
    public List Alg(String str) {
        C24750yX.A0G(str, 0);
        int length = str.length();
        ArrayList arrayList = null;
        int i = 0;
        while (i < length) {
            int iA00 = AbstractC54582bz.A00.A00(str, i, length);
            if (iA00 <= i) {
                i++;
            } else {
                String strSubstring = str.substring(i, iA00);
                C24750yX.A0C(strSubstring);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                A01().A01();
                this.A02.A00.get();
                arrayList.add(new BasicEmoji(strSubstring));
                i = iA00;
            }
        }
        if (arrayList == null) {
            return C17700kr.A00;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C24750yX.A0C(listUnmodifiableList);
        return listUnmodifiableList;
    }

    @Override // p000X.InterfaceC77103i2
    public Drawable B1h(Context context, C82T c82t, String str) {
        C2FW c2fwA00;
        BasicEmoji basicEmojiA03 = A03(this, str);
        if (basicEmojiA03 == null) {
            return null;
        }
        Drawable drawableAlb = Alb(basicEmojiA03, AbstractC143086mX.A00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343248017827600L) || (c2fwA00 = ((C82U) this.A03.A00.get()).A00(context, basicEmojiA03, c82t)) == null) {
            return drawableAlb;
        }
        c2fwA00.A07(drawableAlb);
        return c2fwA00;
    }

    @Override // p000X.InterfaceC77103i2
    public int BEL(Emoji emoji) {
        int iCodePointAt;
        C24750yX.A0G(emoji, 0);
        String strA00 = emoji.A00();
        if (strA00.length() < 3 || (iCodePointAt = Character.codePointAt(strA00, Character.charCount(Character.codePointAt(strA00, 0)))) < 127995 || iCodePointAt > 127999) {
            return 0;
        }
        return iCodePointAt;
    }

    @Override // p000X.InterfaceC77103i2
    public boolean BRp(Emoji emoji) {
        int i;
        C24750yX.A0G(emoji, 0);
        int[] iArrA05 = C56642gE.A05();
        int iA00 = C56642gE.A00(emoji.A00(), iArrA05);
        if (iA00 <= 1 || (i = iArrA05[1]) < 127995 || i > 127999) {
            int iA002 = A00(iArrA05, 127995, iA00);
            if (iA002 >= 0) {
                C273418w.A0G(this.A02);
                AbstractC88624Ba abstractC88624Ba = AbstractC54582bz.A00;
                if (abstractC88624Ba.A02(abstractC88624Ba.A01, iArrA05, iA002) == iA002) {
                    A01().A01();
                } else {
                    iA002 = -1;
                }
            }
            C56642gE.A04(iArrA05);
            if (iA002 < 0) {
                return false;
            }
        } else {
            C56642gE.A04(iArrA05);
        }
        return true;
    }

    @Override // p000X.InterfaceC77103i2
    public boolean Bbp(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        return Bbq(charSequence, Integer.MAX_VALUE);
    }

    @Override // p000X.InterfaceC77103i2
    public boolean Bbq(CharSequence charSequence, int i) {
        if (charSequence.length() == 0) {
            return false;
        }
        A01().A01();
        C50062Ik c50062Ik = (C50062Ik) this.A04.A00.get();
        if (charSequence.length() == 0) {
            return false;
        }
        int length = charSequence.length();
        int iCharCount = 0;
        boolean z = true;
        int i2 = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            if (Character.isWhitespace(iCodePointAt)) {
                iCharCount += Character.charCount(iCodePointAt);
                z = true;
            } else {
                int iA00 = AbstractC54582bz.A00.A00(charSequence, iCharCount, length);
                if (iCharCount >= iA00) {
                    if (!z || iCharCount >= (iA00 = AbstractC50072Il.A00.A00(charSequence, iCharCount, length))) {
                        return false;
                    }
                    if (((C2IN) c50062Ik.A03.A00.get()).A03(C56642gE.A03(charSequence, iCharCount, iA00)) == null) {
                        return false;
                    }
                }
                i2++;
                if (i2 > i) {
                    return false;
                }
                iCharCount = iA00;
                z = false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC77103i2
    public boolean BcV(String str) {
        if (!AbstractC79953nV.A00(str)) {
            return false;
        }
        A01().A01();
        return true;
    }

    @Override // p000X.InterfaceC77103i2
    public CharSequence BjE(CharSequence charSequence, float f) {
        return charSequence == null ? "" : BjF((int) (f + 0.5f), charSequence);
    }

    @Override // p000X.InterfaceC77103i2
    public CharSequence BjF(int i, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        A01().A01();
        return ((C4G5) this.A04.A00.get()).A03(i, charSequence);
    }
}
