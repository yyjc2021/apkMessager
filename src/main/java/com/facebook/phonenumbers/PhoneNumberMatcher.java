package com.facebook.phonenumbers;

import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.lang.Character;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes4.dex */
public final class PhoneNumberMatcher implements Iterator {
    public static final Pattern LEAD_CLASS;
    public static final Pattern MATCHING_BRACKETS;
    public static final Pattern PATTERN;
    public final PhoneNumberUtil.Leniency leniency;
    public long maxTries;
    public final PhoneNumberUtil phoneUtil;
    public final String preferredRegion;
    public final CharSequence text;
    public static final Pattern PUB_PAGES = Pattern.compile("\\d{1,5}-+\\d{1,5}\\s{0,4}\\(\\d{1,4}");
    public static final Pattern SLASH_SEPARATED_DATES = Pattern.compile("(?:(?:[0-3]?\\d/[01]?\\d)|(?:[01]?\\d/[0-3]?\\d))/(?:[12]\\d)?\\d{2}");
    public static final Pattern TIME_STAMPS = Pattern.compile("[12]\\d{3}[-/]?[01]\\d[-/]?[0-3]\\d +[0-2]\\d$");
    public static final Pattern TIME_STAMPS_SUFFIX = Pattern.compile(":[0-5]\\d");
    public static final Pattern[] INNER_MATCHES = {Pattern.compile("/+(.*)"), Pattern.compile("(\\([^(]*)"), Pattern.compile("(?:\\p{Z}-|-\\p{Z})\\p{Z}*(.+)"), Pattern.compile("[\u2012-\u2015\uff0d]\\p{Z}*(.+)"), Pattern.compile("\\.+\\p{Z}*([^.]+)"), Pattern.compile("\\p{Z}+(\\P{Z}+)")};
    public State state = State.NOT_READY;
    public PhoneNumberMatch lastMatch = null;
    public int searchIndex = 0;

    public enum State {
        NOT_READY,
        READY,
        DONE
    }

    static {
        String strA0x = AbstractC10760Rg.A0x("[^", "(\\[\uff08\uff3b", ")\\]\uff09\uff3d", "]");
        String strA0q = AbstractC10760Rg.A0q("{", InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "}", 0, 3);
        StringBuilder sb = new StringBuilder();
        sb.append("(?:[");
        sb.append("(\\[\uff08\uff3b");
        sb.append("])?(?:");
        sb.append(strA0x);
        sb.append("+[");
        sb.append(")\\]\uff09\uff3d");
        sb.append("])?");
        sb.append(strA0x);
        sb.append("+(?:[");
        sb.append("(\\[\uff08\uff3b");
        sb.append("]");
        sb.append(strA0x);
        sb.append("+[");
        sb.append(")\\]\uff09\uff3d");
        sb.append("])");
        sb.append(strA0q);
        sb.append(strA0x);
        sb.append("*");
        MATCHING_BRACKETS = Pattern.compile(sb.toString());
        String strA0q2 = AbstractC10760Rg.A0q("{", InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "}", 0, 2);
        String strA0q3 = AbstractC10760Rg.A0q("{", InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "}", 0, 4);
        String strA0q4 = AbstractC10760Rg.A0q("{", InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "}", 0, 20);
        String strA0Z = AbstractC10760Rg.A0Z("[-x\u2010-\u2015\u2212\u30fc\uff0d-\uff0f \u00a0\u00ad\u200b\u2060\u3000()\uff08\uff09\uff3b\uff3d.\\[\\]/~\u2053\u223c\uff5e]", strA0q3);
        String strA0Z2 = AbstractC10760Rg.A0Z("\\p{Nd}", AbstractC10760Rg.A0q("{", InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "}", 1, 20));
        String strA0k = AbstractC10760Rg.A0k("[", AbstractC10760Rg.A0Z("(\\[\uff08\uff3b", "+\uff0b"), "]");
        LEAD_CLASS = Pattern.compile(strA0k);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(?:");
        sb2.append(strA0k);
        sb2.append(strA0Z);
        sb2.append(")");
        sb2.append(strA0q2);
        sb2.append(strA0Z2);
        sb2.append("(?:");
        sb2.append(strA0Z);
        sb2.append(strA0Z2);
        sb2.append(")");
        sb2.append(strA0q4);
        sb2.append("(?:");
        sb2.append(";ext=(\\p{Nd}{1,7})|[ \u00a0\\t,]*(?:e?xt(?:ensi(?:o\u0301?|\u00f3))?n?|\uff45?\uff58\uff54\uff4e?|[x\uff58#\uff03~\uff5e]|int|anexo|\uff49\uff4e\uff54)[:\\.\uff0e]?[ \u00a0\\t,-]*(\\p{Nd}{1,7})#?|[- ]+(\\p{Nd}{1,5})#");
        sb2.append(")?");
        PATTERN = Pattern.compile(sb2.toString(), 66);
    }

    public PhoneNumberMatcher(PhoneNumberUtil phoneNumberUtil, String str, String str2, PhoneNumberUtil.Leniency leniency, long j) {
        if (phoneNumberUtil == null) {
            throw new NullPointerException();
        }
        this.phoneUtil = phoneNumberUtil;
        this.text = str == null ? "" : str;
        this.preferredRegion = str2;
        this.leniency = leniency;
        this.maxTries = Long.MAX_VALUE;
    }

    public static boolean isLatinLetter(char c) {
        if (Character.isLetter(c) || Character.getType(c) == 6) {
            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c);
            if (unicodeBlockOf.equals(Character.UnicodeBlock.BASIC_LATIN) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_1_SUPPLEMENT) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_EXTENDED_A) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_EXTENDED_ADDITIONAL) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_EXTENDED_B) || unicodeBlockOf.equals(Character.UnicodeBlock.COMBINING_DIACRITICAL_MARKS)) {
                return true;
            }
        }
        return false;
    }

    private PhoneNumberMatch parseAndVerify(String str, int i) throws NumberFormatException {
        char cCharAt;
        char cCharAt2;
        try {
            if (MATCHING_BRACKETS.matcher(str).matches() && !PUB_PAGES.matcher(str).find()) {
                if (this.leniency.compareTo(PhoneNumberUtil.Leniency.VALID) >= 0) {
                    if (i > 0 && !LEAD_CLASS.matcher(str).lookingAt() && ((cCharAt2 = this.text.charAt(i - 1)) == '%' || Character.getType(cCharAt2) == 26 || isLatinLetter(cCharAt2))) {
                        return null;
                    }
                    int length = str.length() + i;
                    if (length < this.text.length() && ((cCharAt = this.text.charAt(length)) == '%' || Character.getType(cCharAt) == 26 || isLatinLetter(cCharAt))) {
                        return null;
                    }
                }
                Phonenumber$PhoneNumber andKeepRawInput = this.phoneUtil.parseAndKeepRawInput(str, this.preferredRegion);
                if ((!this.phoneUtil.data.getRegionCodeForCountryCallingCode(andKeepRawInput.countryCode_).equals("IL") || this.phoneUtil.getNationalSignificantNumber(andKeepRawInput).length() != 4 || (i != 0 && (i <= 0 || this.text.charAt(i - 1) == '*'))) && this.leniency.verify(andKeepRawInput, str, this.phoneUtil)) {
                    andKeepRawInput.hasCountryCodeSource = false;
                    andKeepRawInput.countryCodeSource_ = Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN;
                    andKeepRawInput.hasRawInput = false;
                    andKeepRawInput.rawInput_ = "";
                    andKeepRawInput.hasPreferredDomesticCarrierCode = false;
                    andKeepRawInput.preferredDomesticCarrierCode_ = "";
                    return new PhoneNumberMatch(i, str, andKeepRawInput);
                }
            }
        } catch (NumberParseException unused) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x011d A[LOOP:2: B:102:0x00a4->B:125:0x011d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x012a A[EDGE_INSN: B:145:0x012a->B:130:0x012a BREAK  A[LOOP:0: B:81:0x0012->B:97:0x0081, LOOP_LABEL: LOOP:0: B:81:0x0012->B:97:0x0081], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x008e  */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean hasNext() throws NumberFormatException {
        PhoneNumberMatch andVerify;
        Pattern pattern;
        Matcher matcher;
        State state = this.state;
        if (state == State.NOT_READY) {
            int length = this.searchIndex;
            Matcher matcher2 = PATTERN.matcher(this.text);
            loop0: while (this.maxTries > 0 && matcher2.find(length)) {
                int iStart = matcher2.start();
                CharSequence charSequenceSubSequence = this.text.subSequence(iStart, matcher2.end());
                Pattern patternCompile = PhoneNumberUtil.LAZY_SECOND_NUMBER_START_PATTERN;
                if (patternCompile == null) {
                    patternCompile = Pattern.compile("[\\\\/] *x", 0);
                }
                PhoneNumberUtil.LAZY_SECOND_NUMBER_START_PATTERN = patternCompile;
                Matcher matcher3 = patternCompile.matcher(charSequenceSubSequence);
                if (matcher3.find()) {
                    charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher3.start());
                }
                if (!SLASH_SEPARATED_DATES.matcher(charSequenceSubSequence).find()) {
                    if (TIME_STAMPS.matcher(charSequenceSubSequence).find()) {
                        if (!TIME_STAMPS_SUFFIX.matcher(this.text.toString().substring(charSequenceSubSequence.length() + iStart)).lookingAt()) {
                            String string = charSequenceSubSequence.toString();
                            andVerify = parseAndVerify(string, iStart);
                            if (andVerify != null) {
                                break;
                            }
                            Pattern[] patternArr = INNER_MATCHES;
                            int i = 0;
                            do {
                                Matcher matcher4 = patternArr[i].matcher(string);
                                boolean z = true;
                                while (matcher4.find() && this.maxTries > 0) {
                                    if (z) {
                                        Pattern pattern2 = PhoneNumberUtil.LAZY_UNWANTED_END_CHAR_PATTERN;
                                        Pattern patternCompile2 = pattern2;
                                        if (pattern2 == null) {
                                            patternCompile2 = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$", 0);
                                        }
                                        PhoneNumberUtil.LAZY_UNWANTED_END_CHAR_PATTERN = patternCompile2;
                                        String strSubstring = string.substring(0, matcher4.start());
                                        Matcher matcher5 = patternCompile2.matcher(strSubstring);
                                        CharSequence charSequenceSubSequence2 = strSubstring;
                                        if (matcher5.find()) {
                                            charSequenceSubSequence2 = strSubstring.subSequence(0, matcher5.start());
                                        }
                                        andVerify = parseAndVerify(charSequenceSubSequence2.toString(), iStart);
                                        if (andVerify != null) {
                                            break loop0;
                                        }
                                        this.maxTries--;
                                        z = false;
                                        pattern = PhoneNumberUtil.LAZY_UNWANTED_END_CHAR_PATTERN;
                                        Pattern patternCompile3 = pattern;
                                        if (pattern == null) {
                                            patternCompile3 = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$", 0);
                                        }
                                        PhoneNumberUtil.LAZY_UNWANTED_END_CHAR_PATTERN = patternCompile3;
                                        String strGroup = matcher4.group(1);
                                        matcher = patternCompile3.matcher(strGroup);
                                        CharSequence charSequenceSubSequence3 = strGroup;
                                        if (matcher.find()) {
                                            charSequenceSubSequence3 = strGroup.subSequence(0, matcher.start());
                                        }
                                        andVerify = parseAndVerify(charSequenceSubSequence3.toString(), matcher4.start(1) + iStart);
                                        if (andVerify == null) {
                                            break loop0;
                                        }
                                        this.maxTries--;
                                    } else {
                                        pattern = PhoneNumberUtil.LAZY_UNWANTED_END_CHAR_PATTERN;
                                        Pattern patternCompile32 = pattern;
                                        if (pattern == null) {
                                        }
                                        PhoneNumberUtil.LAZY_UNWANTED_END_CHAR_PATTERN = patternCompile32;
                                        String strGroup2 = matcher4.group(1);
                                        matcher = patternCompile32.matcher(strGroup2);
                                        CharSequence charSequenceSubSequence32 = strGroup2;
                                        if (matcher.find()) {
                                        }
                                        andVerify = parseAndVerify(charSequenceSubSequence32.toString(), matcher4.start(1) + iStart);
                                        if (andVerify == null) {
                                        }
                                    }
                                }
                                i++;
                            } while (i < 6);
                        } else {
                            continue;
                        }
                    }
                }
                length = iStart + charSequenceSubSequence.length();
                this.maxTries--;
            }
            andVerify = null;
            this.lastMatch = andVerify;
            if (andVerify == null) {
                state = State.DONE;
            } else {
                this.searchIndex = andVerify.start + andVerify.rawString.length();
                state = State.READY;
            }
            this.state = state;
        }
        return state == State.READY;
    }

    @Override // java.util.Iterator
    @NeverInline
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        PhoneNumberMatch phoneNumberMatch = this.lastMatch;
        this.lastMatch = null;
        this.state = State.NOT_READY;
        return phoneNumberMatch;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0p();
    }
}
