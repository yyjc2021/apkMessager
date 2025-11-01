package p000X;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes8.dex */
public abstract class JD7 {
    /* JADX WARN: Removed duplicated region for block: B:41:0x0165 A[PHI: r8
      0x0165: PHI (r8v8 int) = (r8v7 int), (r8v6 int) binds: [B:68:0x01cc, B:40:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static StaticLayout A00(Layout.Alignment alignment, TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3;
        int length;
        int iCodePointCount;
        CharSequence charSequenceA0x = charSequence;
        if (i != -1) {
            C24750yX.A0G(alignment, 6);
            CharSequence charSequence2 = charSequenceA0x;
            C24750yX.A0G(charSequenceA0x, 1);
            StringBuilder sb = new StringBuilder((CharSequence) "");
            sb.append(charSequenceA0x);
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(sb, 0, sb.length(), textPaint, i2).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
            C24750yX.A0F(staticLayoutBuild);
            if (staticLayoutBuild.getLineCount() > i) {
                int i4 = i - 1;
                int lineStart = staticLayoutBuild.getLineStart(i4);
                String strSubstring = sb.substring(lineStart, staticLayoutBuild.getLineEnd(i4));
                StringBuilder sb2 = new StringBuilder(strSubstring);
                int length2 = sb2.length();
                sb2.append((CharSequence) "\u2026");
                float fMeasureText = textPaint.measureText(sb2, 0, sb2.length());
                boolean z = true;
                while (fMeasureText > i2) {
                    if (z) {
                        iCodePointCount = Character.codePointCount("\u2026", 0, "\u2026".length());
                        int iCodePointCount2 = sb2.codePointCount(0, length2);
                        if (iCodePointCount > iCodePointCount2) {
                            C18960nH.A0E("EllipsizeTextUtil.trimLineToFitSuffix#SuffixLongerThanContent", C18N.A0x(Locale.US, "Suffix longer than content: '%s', suffix: '%s', endOfLinePosition: %d trimCodePoints: %d", Arrays.copyOf(new Object[]{strSubstring, "\u2026", Integer.valueOf(length2), Integer.valueOf(iCodePointCount)}, 4)));
                            iCodePointCount = iCodePointCount2;
                        }
                    } else {
                        iCodePointCount = 1;
                    }
                    try {
                        length2 = sb2.offsetByCodePoints(length2, -iCodePointCount);
                        sb2.setLength(length2);
                        sb2.append((CharSequence) "\u2026");
                        fMeasureText = textPaint.measureText(sb2, 0, sb2.length());
                        z = false;
                    } catch (IndexOutOfBoundsException unused) {
                        C18960nH.A0E("EllipsizeTextUtil.trimLineToFitSuffix#IndexOutOfBoundsException", C18N.A0x(Locale.US, "Attempted to trim line: '%s', suffix: '%s', endOfLinePosition: %d trimCodePoints: %d", Arrays.copyOf(new Object[]{strSubstring, "\u2026", Integer.valueOf(length2), Integer.valueOf(iCodePointCount)}, 4)));
                    }
                }
                sb2.setLength(length2);
                int length3 = sb2.length() + lineStart;
                int length4 = "".length();
                if (length3 < length4) {
                    charSequence2 = "";
                } else {
                    StringBuilder sb3 = new StringBuilder(sb.subSequence(length4, lineStart + sb2.length()));
                    String strSubstring2 = sb.substring(length4);
                    C24750yX.A0C(strSubstring2);
                    String string = sb3.toString();
                    String string2 = strSubstring2.toString();
                    int length5 = sb3.length();
                    C24750yX.A0G(string, 0);
                    int length6 = string.length() - 1;
                    int iA05 = AbstractC18130li.A05(string, '@', length6);
                    if (iA05 != -1) {
                        int iEnd = -1;
                        if (string2 != null && iA05 >= 0 && iA05 < string2.length() && string2.charAt(iA05) == '@') {
                            Matcher matcher = AbstractC40539JIg.A00.matcher(string2);
                            C24750yX.A0C(matcher);
                            if (matcher.find(iA05) && iA05 == matcher.start()) {
                                iEnd = matcher.end(1);
                            }
                        }
                        if (iEnd > length5) {
                            i3 = length5 - iA05;
                            sb3.setLength(sb3.length() - i3);
                            length = sb3.length();
                            while (length > 0 && Character.isWhitespace(sb3.charAt(length - 1))) {
                                length--;
                            }
                            sb3.setLength(length);
                            charSequence2 = sb3;
                        } else {
                            iA05 = AbstractC18130li.A05(string, '#', length6);
                            if (iA05 != -1) {
                                int iEnd2 = -1;
                                if (string2 != null && iA05 >= 0 && iA05 < string2.length() && string2.charAt(iA05) == '#') {
                                    Pattern patternCompile = J1M.A00;
                                    if (patternCompile == null) {
                                        try {
                                            patternCompile = Pattern.compile("(#(\\w|\\x{23}\\x{20e3}|\\x{2a}\\x{20e3}|\\x{30}\\x{20e3}|\\x{31}\\x{20e3}|\\x{32}\\x{20e3}|\\x{33}\\x{20e3}|\\x{34}\\x{20e3}|\\x{35}\\x{20e3}|\\x{36}\\x{20e3}|\\x{37}\\x{20e3}|\\x{38}\\x{20e3}|\\x{39}\\x{20e3}|\\x{a9}\\x{fe0f}|\\x{ae}\\x{fe0f}|\\x{203c}\\x{fe0f}|\\x{2049}\\x{fe0f}|\\x{2122}\\x{fe0f}|\\x{2139}\\x{fe0f}|\\x{2194}\\x{fe0f}|\\x{2195}\\x{fe0f}|\\x{2196}\\x{fe0f}|\\x{2197}\\x{fe0f}|\\x{2198}\\x{fe0f}|\\x{2199}\\x{fe0f}|\\x{21a9}\\x{fe0f}|\\x{21aa}\\x{fe0f}|\\x{2328}\\x{fe0f}|\\x{23cf}\\x{fe0f}|\\x{23ed}\\x{fe0f}|\\x{23ee}\\x{fe0f}|\\x{23ef}\\x{fe0f}|\\x{23f1}\\x{fe0f}|\\x{23f2}\\x{fe0f}|\\x{23f8}\\x{fe0f}|\\x{23f9}\\x{fe0f}|\\x{23fa}\\x{fe0f}|\\x{24c2}\\x{fe0f}|\\x{25aa}\\x{fe0f}|\\x{25ab}\\x{fe0f}|\\x{25b6}\\x{fe0f}|\\x{25c0}\\x{fe0f}|\\x{25fb}\\x{fe0f}|\\x{25fc}\\x{fe0f}|\\x{2600}\\x{fe0f}|\\x{2601}\\x{fe0f}|\\x{2602}\\x{fe0f}|\\x{2603}\\x{fe0f}|\\x{2604}\\x{fe0f}|\\x{260e}\\x{fe0f}|\\x{2611}\\x{fe0f}|\\x{2618}\\x{fe0f}|\\x{261d}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{2620}\\x{fe0f}|\\x{2622}\\x{fe0f}|\\x{2623}\\x{fe0f}|\\x{2626}\\x{fe0f}|\\x{262a}\\x{fe0f}|\\x{262e}\\x{fe0f}|\\x{262f}\\x{fe0f}|\\x{2638}\\x{fe0f}|\\x{2639}\\x{fe0f}|\\x{263a}\\x{fe0f}|\\x{2640}\\x{fe0f}|\\x{2642}\\x{fe0f}|\\x{265f}\\x{fe0f}|\\x{2660}\\x{fe0f}|\\x{2663}\\x{fe0f}|\\x{2665}\\x{fe0f}|\\x{2666}\\x{fe0f}|\\x{2668}\\x{fe0f}|\\x{267b}\\x{fe0f}|\\x{267e}\\x{fe0f}|\\x{2692}\\x{fe0f}|\\x{2694}\\x{fe0f}|\\x{2695}\\x{fe0f}|\\x{2696}\\x{fe0f}|\\x{2697}\\x{fe0f}|\\x{2699}\\x{fe0f}|\\x{269b}\\x{fe0f}|\\x{269c}\\x{fe0f}|\\x{26a0}\\x{fe0f}|\\x{26a7}\\x{fe0f}|\\x{26b0}\\x{fe0f}|\\x{26b1}\\x{fe0f}|\\x{26c8}\\x{fe0f}|\\x{26cf}\\x{fe0f}|\\x{26d1}\\x{fe0f}|\\x{26d3}\\x{fe0f}|\\x{26e9}\\x{fe0f}|\\x{26f0}\\x{fe0f}|\\x{26f1}\\x{fe0f}|\\x{26f4}\\x{fe0f}|\\x{26f7}\\x{fe0f}|\\x{26f8}\\x{fe0f}|\\x{26f9}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{2702}\\x{fe0f}|\\x{2708}\\x{fe0f}|\\x{2709}\\x{fe0f}|\\x{270a}[\\x{1f3fb}-\\x{1f3ff}]|\\x{270b}[\\x{1f3fb}-\\x{1f3ff}]|\\x{270c}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{270d}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{270f}\\x{fe0f}|\\x{2712}\\x{fe0f}|\\x{2714}\\x{fe0f}|\\x{2716}\\x{fe0f}|\\x{271d}\\x{fe0f}|\\x{2721}\\x{fe0f}|\\x{2733}\\x{fe0f}|\\x{2734}\\x{fe0f}|\\x{2744}\\x{fe0f}|\\x{2747}\\x{fe0f}|\\x{2763}\\x{fe0f}|\\x{2764}\\x{fe0f}|\\x{27a1}\\x{fe0f}|\\x{2934}\\x{fe0f}|\\x{2935}\\x{fe0f}|\\x{2b05}\\x{fe0f}|\\x{2b06}\\x{fe0f}|\\x{2b07}\\x{fe0f}|\\x{3030}\\x{fe0f}|\\x{303d}\\x{fe0f}|\\x{3297}\\x{fe0f}|\\x{3299}\\x{fe0f}|\\x{1f170}\\x{fe0f}|\\x{1f171}\\x{fe0f}|\\x{1f17e}\\x{fe0f}|\\x{1f17f}\\x{fe0f}|\\x{1f1e6}[\\x{1f1e8}-\\x{1f1ec}\\x{1f1ee}\\x{1f1f1}\\x{1f1f2}\\x{1f1f4}\\x{1f1f6}-\\x{1f1fa}\\x{1f1fc}\\x{1f1fd}\\x{1f1ff}]|\\x{1f1e7}[\\x{1f1e6}\\x{1f1e7}\\x{1f1e9}-\\x{1f1ef}\\x{1f1f1}-\\x{1f1f4}\\x{1f1f6}-\\x{1f1f9}\\x{1f1fb}\\x{1f1fc}\\x{1f1fe}\\x{1f1ff}]|\\x{1f1e8}[\\x{1f1e6}\\x{1f1e8}\\x{1f1e9}\\x{1f1eb}-\\x{1f1ee}\\x{1f1f0}-\\x{1f1f5}\\x{1f1f7}\\x{1f1fa}-\\x{1f1ff}]|\\x{1f1e9}[\\x{1f1ea}\\x{1f1ec}\\x{1f1ef}\\x{1f1f0}\\x{1f1f2}\\x{1f1f4}\\x{1f1ff}]|\\x{1f1ea}[\\x{1f1e6}\\x{1f1e8}\\x{1f1ea}\\x{1f1ec}\\x{1f1ed}\\x{1f1f7}-\\x{1f1fa}]|\\x{1f1eb}[\\x{1f1ee}-\\x{1f1f0}\\x{1f1f2}\\x{1f1f4}\\x{1f1f7}]|\\x{1f1ec}[\\x{1f1e6}\\x{1f1e7}\\x{1f1e9}-\\x{1f1ee}\\x{1f1f1}-\\x{1f1f3}\\x{1f1f5}-\\x{1f1fa}\\x{1f1fc}\\x{1f1fe}]|\\x{1f1ed}[\\x{1f1f0}\\x{1f1f2}\\x{1f1f3}\\x{1f1f7}\\x{1f1f9}\\x{1f1fa}]|\\x{1f1ee}[\\x{1f1e8}-\\x{1f1ea}\\x{1f1f1}-\\x{1f1f4}\\x{1f1f6}-\\x{1f1f9}]|\\x{1f1ef}[\\x{1f1ea}\\x{1f1f2}\\x{1f1f4}\\x{1f1f5}]|\\x{1f1f0}[\\x{1f1ea}\\x{1f1ec}-\\x{1f1ee}\\x{1f1f2}\\x{1f1f3}\\x{1f1f5}\\x{1f1f7}\\x{1f1fc}\\x{1f1fe}\\x{1f1ff}]|\\x{1f1f1}[\\x{1f1e6}-\\x{1f1e8}\\x{1f1ee}\\x{1f1f0}\\x{1f1f7}-\\x{1f1fb}\\x{1f1fe}]|\\x{1f1f2}[\\x{1f1e6}\\x{1f1e8}-\\x{1f1ed}\\x{1f1f0}-\\x{1f1ff}]|\\x{1f1f3}[\\x{1f1e6}\\x{1f1e8}\\x{1f1ea}-\\x{1f1ec}\\x{1f1ee}\\x{1f1f1}\\x{1f1f4}\\x{1f1f5}\\x{1f1f7}\\x{1f1fa}\\x{1f1ff}]|\\x{1f1f4}\\x{1f1f2}|\\x{1f1f5}[\\x{1f1e6}\\x{1f1ea}-\\x{1f1ed}\\x{1f1f0}-\\x{1f1f3}\\x{1f1f7}-\\x{1f1f9}\\x{1f1fc}\\x{1f1fe}]|\\x{1f1f6}\\x{1f1e6}|\\x{1f1f7}[\\x{1f1ea}\\x{1f1f4}\\x{1f1f8}\\x{1f1fa}\\x{1f1fc}]|\\x{1f1f8}[\\x{1f1e6}-\\x{1f1ea}\\x{1f1ec}-\\x{1f1f4}\\x{1f1f7}-\\x{1f1f9}\\x{1f1fb}\\x{1f1fd}-\\x{1f1ff}]|\\x{1f1f9}[\\x{1f1e6}\\x{1f1e8}\\x{1f1e9}\\x{1f1eb}-\\x{1f1ed}\\x{1f1ef}-\\x{1f1f4}\\x{1f1f7}\\x{1f1f9}\\x{1f1fb}\\x{1f1fc}\\x{1f1ff}]|\\x{1f1fa}[\\x{1f1e6}\\x{1f1ec}\\x{1f1f2}\\x{1f1f3}\\x{1f1f8}\\x{1f1fe}\\x{1f1ff}]|\\x{1f1fb}[\\x{1f1e6}\\x{1f1e8}\\x{1f1ea}\\x{1f1ec}\\x{1f1ee}\\x{1f1f3}\\x{1f1fa}]|\\x{1f1fc}[\\x{1f1eb}\\x{1f1f8}]|\\x{1f1fd}\\x{1f1f0}|\\x{1f1fe}[\\x{1f1ea}\\x{1f1f9}]|\\x{1f1ff}[\\x{1f1e6}\\x{1f1f2}\\x{1f1fc}]|\\x{1f202}\\x{fe0f}|\\x{1f237}\\x{fe0f}|\\x{1f321}\\x{fe0f}|\\x{1f324}\\x{fe0f}|\\x{1f325}\\x{fe0f}|\\x{1f326}\\x{fe0f}|\\x{1f327}\\x{fe0f}|\\x{1f328}\\x{fe0f}|\\x{1f329}\\x{fe0f}|\\x{1f32a}\\x{fe0f}|\\x{1f32b}\\x{fe0f}|\\x{1f32c}\\x{fe0f}|\\x{1f336}\\x{fe0f}|\\x{1f37d}\\x{fe0f}|\\x{1f385}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f396}\\x{fe0f}|\\x{1f397}\\x{fe0f}|\\x{1f399}\\x{fe0f}|\\x{1f39a}\\x{fe0f}|\\x{1f39b}\\x{fe0f}|\\x{1f39e}\\x{fe0f}|\\x{1f39f}\\x{fe0f}|\\x{1f3c2}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f3c3}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f3c4}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f3c7}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f3ca}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f3cb}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{1f3cc}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{1f3cd}\\x{fe0f}|\\x{1f3ce}\\x{fe0f}|\\x{1f3d4}\\x{fe0f}|\\x{1f3d5}\\x{fe0f}|\\x{1f3d6}\\x{fe0f}|\\x{1f3d7}\\x{fe0f}|\\x{1f3d8}\\x{fe0f}|\\x{1f3d9}\\x{fe0f}|\\x{1f3da}\\x{fe0f}|\\x{1f3db}\\x{fe0f}|\\x{1f3dc}\\x{fe0f}|\\x{1f3dd}\\x{fe0f}|\\x{1f3de}\\x{fe0f}|\\x{1f3df}\\x{fe0f}|\\x{1f3f3}\\x{fe0f}|\\x{1f3f5}\\x{fe0f}|\\x{1f3f7}\\x{fe0f}|\\x{1f43f}\\x{fe0f}|\\x{1f441}\\x{fe0f}|\\x{1f442}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f443}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f446}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f447}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f448}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f449}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f44a}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f44b}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f44c}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f44d}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f44e}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f44f}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f450}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f466}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f467}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f468}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f469}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f46b}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f46c}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f46d}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f46e}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f470}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f471}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f472}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f473}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f474}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f475}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f476}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f477}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f478}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f47c}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f481}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f482}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f483}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f485}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f486}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f487}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f48f}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f491}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f4aa}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f4fd}\\x{fe0f}|\\x{1f549}\\x{fe0f}|\\x{1f54a}\\x{fe0f}|\\x{1f56f}\\x{fe0f}|\\x{1f570}\\x{fe0f}|\\x{1f573}\\x{fe0f}|\\x{1f574}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{1f575}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{1f576}\\x{fe0f}|\\x{1f577}\\x{fe0f}|\\x{1f578}\\x{fe0f}|\\x{1f579}\\x{fe0f}|\\x{1f57a}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f587}\\x{fe0f}|\\x{1f58a}\\x{fe0f}|\\x{1f58b}\\x{fe0f}|\\x{1f58c}\\x{fe0f}|\\x{1f58d}\\x{fe0f}|\\x{1f590}[\\x{1f3fb}-\\x{1f3ff}\\x{fe0f}]|\\x{1f595}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f596}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f5a5}\\x{fe0f}|\\x{1f5a8}\\x{fe0f}|\\x{1f5b1}\\x{fe0f}|\\x{1f5b2}\\x{fe0f}|\\x{1f5bc}\\x{fe0f}|\\x{1f5c2}\\x{fe0f}|\\x{1f5c3}\\x{fe0f}|\\x{1f5c4}\\x{fe0f}|\\x{1f5d1}\\x{fe0f}|\\x{1f5d2}\\x{fe0f}|\\x{1f5d3}\\x{fe0f}|\\x{1f5dc}\\x{fe0f}|\\x{1f5dd}\\x{fe0f}|\\x{1f5de}\\x{fe0f}|\\x{1f5e1}\\x{fe0f}|\\x{1f5e3}\\x{fe0f}|\\x{1f5e8}\\x{fe0f}|\\x{1f5ef}\\x{fe0f}|\\x{1f5f3}\\x{fe0f}|\\x{1f5fa}\\x{fe0f}|\\x{1f645}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f646}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f647}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f64b}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f64c}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f64d}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f64e}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f64f}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f6a3}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f6b4}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f6b5}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f6b6}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f6c0}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f6cb}\\x{fe0f}|\\x{1f6cc}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f6cd}\\x{fe0f}|\\x{1f6ce}\\x{fe0f}|\\x{1f6cf}\\x{fe0f}|\\x{1f6e0}\\x{fe0f}|\\x{1f6e1}\\x{fe0f}|\\x{1f6e2}\\x{fe0f}|\\x{1f6e3}\\x{fe0f}|\\x{1f6e4}\\x{fe0f}|\\x{1f6e5}\\x{fe0f}|\\x{1f6e9}\\x{fe0f}|\\x{1f6f0}\\x{fe0f}|\\x{1f6f3}\\x{fe0f}|\\x{1f90c}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f90f}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f918}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f919}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f91a}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f91b}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f91c}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f91d}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f91e}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f91f}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f926}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f930}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f931}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f932}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f933}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f934}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f935}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f936}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f937}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f938}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f939}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f93d}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f93e}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f977}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9b5}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9b6}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9b8}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9b9}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9bb}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9cd}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9ce}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9cf}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d1}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d2}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d3}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d4}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d5}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d6}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d7}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d8}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9d9}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9da}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9db}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9dc}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1f9dd}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1fac3}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1fac4}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1fac5}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf0}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf1}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf2}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf3}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf4}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf5}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf6}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf7}[\\x{1f3fb}-\\x{1f3ff}]|\\x{1faf8}[\\x{1f3fb}-\\x{1f3ff}]|[\\x{2712}\\x{2714}\\x{2716}\\x{271d}\\x{2721}\\x{2728}\\x{2733}\\x{2734}\\x{2744}\\x{2747}\\x{274c}\\x{274e}\\x{2753}-\\x{2755}\\x{2757}\\x{2763}\\x{2764}\\x{2795}-\\x{2797}\\x{27a1}\\x{27b0}\\x{27bf}\\x{2934}\\x{2935}\\x{2b05}-\\x{2b07}\\x{2b1b}\\x{2b1c}\\x{2b50}\\x{2b55}\\x{3030}\\x{303d}\\x{1f004}\\x{1f0cf}\\x{1f170}\\x{1f171}\\x{1f17e}\\x{1f17f}\\x{1f18e}\\x{1f191}-\\x{1f19a}\\x{1f201}\\x{1f202}\\x{1f21a}\\x{1f22f}\\x{1f232}-\\x{1f23a}\\x{1f250}\\x{1f251}\\x{1f300}-\\x{1f321}\\x{1f324}-\\x{1f393}\\x{1f396}\\x{1f397}\\x{1f399}-\\x{1f39b}\\x{1f39e}-\\x{1f3f0}\\x{1f3f3}-\\x{1f3f5}\\x{1f3f7}-\\x{1f4fd}\\x{1f4ff}-\\x{1f53d}\\x{1f549}-\\x{1f54e}\\x{1f550}-\\x{1f567}\\x{1f56f}\\x{1f570}\\x{1f573}-\\x{1f57a}\\x{1f587}\\x{1f58a}-\\x{1f58d}\\x{1f590}\\x{1f595}\\x{1f596}\\x{1f5a4}\\x{1f5a5}\\x{1f5a8}\\x{1f5b1}\\x{1f5b2}\\x{1f5bc}\\x{1f5c2}-\\x{1f5c4}\\x{1f5d1}-\\x{1f5d3}\\x{1f5dc}-\\x{1f5de}\\x{1f5e1}\\x{1f5e3}\\x{1f5e8}\\x{1f5ef}\\x{1f5f3}\\x{1f5fa}-\\x{1f64f}\\x{1f680}-\\x{1f6c5}\\x{1f6cb}-\\x{1f6d2}\\x{1f6d5}-\\x{1f6d7}\\x{1f6dc}-\\x{1f6e5}\\x{1f6e9}\\x{1f6eb}\\x{1f6ec}\\x{1f6f0}\\x{1f6f3}-\\x{1f6fc}\\x{1f7e0}-\\x{1f7eb}\\x{1f7f0}\\x{1f90c}-\\x{1f93a}\\x{1f93c}-\\x{1f945}\\x{1f947}-\\x{1f9e5}\\x{3297}\\x{1f9e6}-\\x{1f9f9}\\x{3299}\\x{1f9fa}-\\x{1f9ff}\\x{1fa70}-\\x{1fa7c}\\x{1fa80}-\\x{1fa88}\\x{1fa90}-\\x{1fabd}\\x{1fabf}-\\x{1fac5}\\x{1face}-\\x{1fadb}\\x{1fae0}-\\x{1fae8}\\x{1faf0}-\\x{1faf8}\\x{a9}\\x{ae}\\x{203c}\\x{2049}\\x{2122}\\x{2139}\\x{2194}-\\x{2199}\\x{21a9}\\x{21aa}\\x{231a}\\x{231b}\\x{2328}\\x{23cf}\\x{23e9}-\\x{23f3}\\x{23f8}-\\x{23fa}\\x{24c2}\\x{25aa}\\x{25ab}\\x{25b6}\\x{25c0}\\x{25fb}-\\x{25fe}\\x{2600}-\\x{2604}\\x{260e}\\x{2611}\\x{2614}\\x{2615}\\x{2618}\\x{261d}\\x{2620}\\x{2622}\\x{2623}\\x{2626}\\x{262a}\\x{262e}\\x{262f}\\x{2638}-\\x{263a}\\x{2640}\\x{2642}\\x{2648}-\\x{2653}\\x{265f}\\x{2660}\\x{2663}\\x{2665}\\x{2666}\\x{2668}\\x{267b}\\x{267e}\\x{267f}\\x{2692}-\\x{2697}\\x{2699}\\x{269b}\\x{269c}\\x{26a0}\\x{26a1}\\x{26a7}\\x{26aa}\\x{26ab}\\x{26b0}\\x{26b1}\\x{26bd}\\x{26be}\\x{26c4}\\x{26c5}\\x{26c8}\\x{26ce}\\x{26cf}\\x{26d1}\\x{26d3}\\x{26d4}\\x{26e9}\\x{26ea}\\x{26f0}-\\x{26f5}\\x{26f7}-\\x{26fa}\\x{26fd}\\x{2702}\\x{2705}\\x{2708}-\\x{270d}\\x{270f}]|[\\x{fe00}-\\x{fe0f}\\x{200d}])+)", 66);
                                        } catch (PatternSyntaxException unused2) {
                                            patternCompile = Pattern.compile("(#(\\w|[\u1f004\u1f170\u1f171\u1f17e\u1f17f\u1f18e\u1f192\u1f194\u1f195\u1f197\u1f199\u1f19a\u1f1e7\u1f1e8\u1f1e9\u1f1ea\u1f1ea\u1f1eb\u1f1ec\u1f1ee\u1f1ef\u1f1f0\u1f1f3\u1f1f5\u1f1f7\u1f1f7\u1f1f7\u1f1f8\u1f1f8\u1f1f9\u1f1fa\u1f1fa\u1f201\u1f202\u1f21a\u1f22f\u1f233\u1f235\u1f236\u1f237\u1f238\u1f239\u1f23a\u1f250\u1f300\u1f302\u1f303\u1f304\u1f305\u1f306\u1f307\u1f308\u1f30a\u1f319\u1f31f\u1f334\u1f335\u1f337\u1f338\u1f339\u1f33a\u1f33b\u1f33e\u1f340\u1f341\u1f342\u1f343\u1f345\u1f346\u1f349\u1f34a\u1f34e\u1f353\u1f354\u1f358\u1f359\u1f35a\u1f35b\u1f35c\u1f35d\u1f35e\u1f35f\u1f361\u1f362\u1f363\u1f366\u1f367\u1f370\u1f371\u1f372\u1f373\u1f374\u1f375\u1f376\u1f378\u1f37a\u1f37b\u1f380\u1f381\u1f382\u1f383\u1f384\u1f385\u1f386\u1f387\u1f388\u1f389\u1f38c\u1f38d\u1f38e\u1f38f\u1f390\u1f391\u1f392\u1f393\u1f3a1\u1f3a2\u1f3a4\u1f3a5\u1f3a6\u1f3a7\u1f3a8\u1f3a9\u1f3ab\u1f3ac\u1f3af\u1f3b0\u1f3b1\u1f3b5\u1f3b6\u1f3b7\u1f3b8\u1f3ba\u1f3be\u1f3bf\u1f3c0\u1f3c1\u1f3c3\u1f3c4\u1f3c6\u1f3c8\u1f3ca\u1f3e0\u1f3e2\u1f3e3\u1f3e5\u1f3e6\u1f3e7\u1f3e8\u1f3e9\u1f3ea\u1f3eb\u1f3ec\u1f3ed\u1f3ef\u1f3f0\u1f40d\u1f40e\u1f411\u1f412\u1f414\u1f417\u1f418\u1f419\u1f41a\u1f41b\u1f41f\u1f420\u1f424\u1f426\u1f427\u1f428\u1f42b\u1f42c\u1f42d\u1f42e\u1f42f\u1f430\u1f431\u1f433\u1f434\u1f435\u1f436\u1f437\u1f438\u1f439\u1f43a\u1f43b\u1f440\u1f442\u1f443\u1f444\u1f446\u1f447\u1f448\u1f449\u1f44a\u1f44b\u1f44c\u1f44d\u1f44e\u1f44f\u1f450\u1f451\u1f452\u1f454\u1f455\u1f457\u1f458\u1f459\u1f45c\u1f45f\u1f460\u1f461\u1f462\u1f463\u1f466\u1f467\u1f468\u1f469\u1f46b\u1f46e\u1f46f\u1f471\u1f472\u1f473\u1f474\u1f475\u1f476\u1f477\u1f478\u1f47b\u1f47c\u1f47d\u1f47e\u1f47f\u1f480\u1f481\u1f482\u1f483\u1f484\u1f485\u1f486\u1f487\u1f488\u1f489\u1f48a\u1f48b\u1f48d\u1f48e\u1f48f\u1f490\u1f491\u1f492\u1f493\u1f494\u1f497\u1f498\u1f499\u1f49a\u1f49b\u1f49c\u1f49d\u1f49f\u1f4a1\u1f4a2\u1f4a3\u1f4a4\u1f4a6\u1f4a8\u1f4a9\u1f4aa\u1f4b0\u1f4b1\u1f4b1\u1f4b9\u1f4b9\u1f4ba\u1f4bb\u1f4bc\u1f4bd\u1f4bf\u1f4c0\u1f4d6\u1f4dd\u1f4e0\u1f4e1\u1f4e2\u1f4e3\u1f4e9\u1f4eb\u1f4ee\u1f4f1\u1f4f2\u1f4f3\u1f4f4\u1f4f6\u1f4f7\u1f4fa\u1f4fb\u1f4fc\u1f50a\u1f50d\u1f511\u1f512\u1f513\u1f514\u1f51d\u1f51e\u1f525\u1f528\u1f52b\u1f52f\u1f530\u1f531\u1f532\u1f533\u1f534\u1f550\u1f551\u1f552\u1f553\u1f554\u1f555\u1f556\u1f557\u1f558\u1f559\u1f55a\u1f55b\u1f5fb\u1f5fc\u1f5fd\u1f601\u1f602\u1f603\u1f604\u1f609\u1f60a\u1f60c\u1f60d\u1f60f\u1f612\u1f613\u1f614\u1f616\u1f618\u1f61a\u1f61c\u1f61d\u1f61e\u1f620\u1f621\u1f622\u1f623\u1f625\u1f628\u1f62a\u1f62d\u1f630\u1f631\u1f632\u1f633\u1f637\u1f645\u1f646\u1f647\u1f64c\u1f64f\u1f680\u1f683\u1f684\u1f685\u1f687\u1f689\u1f68c\u1f68f\u1f691\u1f692\u1f693\u1f695\u1f697\u1f699\u1f69a\u1f6a2\u1f6a4\u1f6a5\u1f6a7\u1f6ac\u1f6ad\u1f6b2\u1f6b6\u1f6b9\u1f6ba\u1f6bb\u1f6bc\u1f6bd\u1f6be\u1f6c0\u263a\u2728\u2755\u2754\u270a\u270c\u270b\u261d\u2600\u2614\u2601\u26c4\u26a1\u2615\u303d\u2666\u2663\u2660\u26f3\u26be\u26bd\u27bf\u260e\u2702\u26ea\u26fa\u26f5\u26f2\u2668\u26a0\u26fd\u20e3\u20e3\u20e3\u20e3\u20e3\u20e3\u20e3\u2b05\u2b07\u2b06\u20e3\u20e3\u20e3\u20e3\u27a1\u2197\u2196\u2198\u2199\u25c0\u25b6\u23ea\u23e9\u267f\u2733\u3297\u3299\u2734\u2648\u2649\u264a\u264b\u264c\u264d\u264e\u26ce\u2653\u2652\u2651\u2650\u264f\u274c\u2b55])+)", 66);
                                        }
                                    }
                                    J1M.A00 = patternCompile;
                                    Pattern pattern = J1M.A00;
                                    if (pattern == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    Matcher matcher2 = pattern.matcher(string2);
                                    C24750yX.A0C(matcher2);
                                    if (matcher2.find(iA05) && matcher2.start() == iA05) {
                                        iEnd2 = matcher2.end(1);
                                    }
                                }
                                if (iEnd2 > length5) {
                                }
                                sb3.setLength(sb3.length() - i3);
                                length = sb3.length();
                                while (length > 0) {
                                    length--;
                                }
                                sb3.setLength(length);
                                charSequence2 = sb3;
                            }
                            i3 = 0;
                            sb3.setLength(sb3.length() - i3);
                            length = sb3.length();
                            while (length > 0) {
                            }
                            sb3.setLength(length);
                            charSequence2 = sb3;
                        }
                    }
                }
            }
            if (!C24750yX.areEqual(charSequence2, charSequenceA0x)) {
                charSequenceA0x = AbstractC36437HSs.A0x(charSequence2, "\u2026");
                C24750yX.A0F(charSequenceA0x);
            }
        }
        return new StaticLayout(charSequenceA0x, textPaint, i2, alignment, 1.0f, 0.0f, false);
    }
}
