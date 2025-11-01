package p000X;

import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4G5 */
/* loaded from: classes3.dex */
public abstract class C4G5 {
    public static final Spannable A00(C4G5 c4g5, CharSequence charSequence, int i, int i2, int i3, boolean z) {
        int iCharCount;
        Spannable spannable = null;
        while (true) {
            boolean z2 = true;
            while (i < i2) {
                int iCodePointAt = Character.codePointAt(charSequence, i);
                if (Character.isWhitespace(iCodePointAt)) {
                    i += Character.charCount(iCodePointAt);
                } else if (z2) {
                    int iA00 = AbstractC50072Il.A00.A00(charSequence, i, i2);
                    if (iA00 <= i) {
                        i += Character.charCount(iCodePointAt);
                    } else {
                        int iCodePointAt2 = iA00 < i2 ? Character.codePointAt(charSequence, iA00) : 32;
                        if (Character.isWhitespace(iCodePointAt2)) {
                            C50062Ik c50062Ik = (C50062Ik) c4g5;
                            String strA03 = ((C2IN) c50062Ik.A03.A00.get()).A03(C56642gE.A03(charSequence, i, iA00));
                            if (strA03 == null) {
                                iCharCount = Character.charCount(iCodePointAt2);
                                spannable = spannable;
                            } else {
                                BasicEmoji basicEmoji = new BasicEmoji(strA03);
                                C50052Ij c50052IjA00 = C29181Hz.A00(((C54602c1) c50062Ik.A04.A00.get()).A00);
                                C79123m0 c79123m0 = new C79123m0(c50052IjA00 != null ? c50052IjA00.A00 : null, basicEmoji, i3);
                                Spannable spannable2 = spannable;
                                if (spannable == null) {
                                    if (z || !(charSequence instanceof Spannable)) {
                                        SpannableString spannableString = new SpannableString(charSequence);
                                        int length = spannableString.length();
                                        spannable2 = spannableString;
                                        if (length < i2) {
                                            C18960nH.A0D(C50062Ik.class, "Background modification: %d -> %d (%d)", Arrays.copyOf(C18O.A1a(Integer.valueOf(i2), Integer.valueOf(spannableString.length()), charSequence.length()), 3));
                                            return null;
                                        }
                                    } else {
                                        spannable2 = (Spannable) charSequence;
                                    }
                                }
                                spannable2.setSpan(c79123m0, i, iA00, 33);
                                iCharCount = Character.charCount(iCodePointAt2);
                                spannable = spannable2;
                            }
                            i = iCharCount + iA00;
                        } else {
                            i = Character.charCount(iCodePointAt2) + iA00;
                        }
                    }
                    z2 = false;
                } else {
                    i += Character.charCount(iCodePointAt);
                }
            }
            return spannable;
        }
    }

    private final boolean A01(Spannable spannable, int i, int i2, int i3, int i4) {
        boolean z = false;
        while (i2 < i3) {
            AbstractC88624Ba abstractC88624Ba = AbstractC54582bz.A00;
            int i5 = -1;
            int iA01 = i2;
            while (true) {
                iA01 = abstractC88624Ba.A01(spannable, abstractC88624Ba.A01, 1116, iA01, i3);
                if (iA01 < 0) {
                    break;
                }
                i5 = iA01;
            }
            if (i5 == -1) {
                i2++;
            } else {
                C50052Ij c50052IjA00 = C29181Hz.A00(((C54602c1) ((C50062Ik) this).A04.A00.get()).A00);
                C54672c9 c54672c9 = new C54672c9(c50052IjA00 != null ? c50052IjA00.A00 : null, i4);
                if (i5 <= i) {
                    spannable.setSpan(c54672c9, i2, i5, 33);
                    z = true;
                }
                i2 = i5;
            }
        }
        return z;
    }

    public static final boolean A02(CharSequence charSequence, int i, int i2) {
        int i3;
        int length = charSequence.length();
        if (i2 > length) {
            C18960nH.A0P("TypefaceEmojiUtilBase", "Invalid start: %d and stop value: %d passed for text: %s", Integer.valueOf(i), Integer.valueOf(i2), charSequence);
        }
        if (i2 > length) {
            i2 = length;
        }
        while (i < i2) {
            int iCodePointAt = Character.codePointAt(charSequence, i);
            if (iCodePointAt >= 169) {
                if (iCodePointAt >= 8252) {
                    if (iCodePointAt < 126980) {
                        i3 = 12953;
                    } else {
                        i3 = 983042;
                        if (iCodePointAt < 983040) {
                            i3 = 129791;
                        }
                    }
                    if (iCodePointAt <= i3) {
                        return true;
                    }
                } else if (iCodePointAt == 169 || iCodePointAt == 174) {
                    return true;
                }
            }
            i += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public CharSequence A03(int i, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        if (!(charSequence instanceof Spannable) || (charSequence instanceof Editable)) {
            C50062Ik c50062Ik = (C50062Ik) this;
            Boolean bool = c50062Ik.A00;
            if (bool == null) {
                bool = (Boolean) AbstractC272018e.A05(66290);
                c50062Ik.A00 = bool;
                if (bool == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
            }
            if (bool.booleanValue()) {
                Spannable spannableString = new SpannableString(charSequence);
                A04(spannableString, i, 0, -1, true);
                return spannableString;
            }
            int length = charSequence.length();
            if (A02(charSequence, 0, length)) {
                SpannableString spannableString2 = new SpannableString(charSequence);
                if (spannableString2.length() != length) {
                    C18960nH.A0D(C50062Ik.class, "Background modification: %d -> %d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(length), spannableString2.length()), 2));
                    length = spannableString2.length();
                }
                A01(spannableString2, length, 0, length, i);
                A00(this, spannableString2, 0, length, i, false);
                return spannableString2;
            }
            Spannable spannableA00 = A00(this, charSequence, 0, length, i, true);
            if (spannableA00 != null) {
                return spannableA00;
            }
        } else {
            Spannable spannable = (Spannable) charSequence;
            C24750yX.A0G(spannable, 0);
            A04(spannable, i, 0, -1, true);
        }
        return charSequence;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A04(Spannable spannable, int i, int i2, int i3, boolean z) {
        boolean z2;
        S3D[] s3dArr;
        AtomicInteger atomicInteger;
        int i4;
        int length = spannable.length();
        int i5 = i3 + i2;
        if (i3 == -1) {
            i5 = length;
        }
        C50062Ik c50062Ik = (C50062Ik) this;
        Boolean bool = c50062Ik.A00;
        if (bool == null) {
            bool = (Boolean) AbstractC272018e.A05(66290);
            c50062Ik.A00 = bool;
            if (bool == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        }
        if (bool.booleanValue()) {
            Boolean bool2 = (Boolean) AbstractC272018e.A05(69480);
            Boolean bool3 = c50062Ik.A01;
            if (bool3 == null) {
                c50062Ik.A01 = bool2;
                bool3 = bool2;
            }
            C24750yX.A0F(bool3);
            if (!bool3.booleanValue() || (s3dArr = (S3D[]) spannable.getSpans(0, spannable.length(), S3D.class)) == null || s3dArr.length <= 0) {
                spannable.setSpan(new S3D(), i2, i5, 33);
            } else {
                C09U c09u = new C09U(s3dArr);
                while (c09u.hasNext()) {
                    S3D s3d = (S3D) c09u.next();
                    do {
                        atomicInteger = s3d.A00;
                        i4 = atomicInteger.get();
                        if (i4 < 2) {
                        }
                    } while (!atomicInteger.compareAndSet(i4, i4 + 1));
                }
            }
        }
        if (A02(spannable, i2, i5)) {
            z2 = A01(spannable, length, i2, i5, i);
        }
        return (z && A00(this, spannable, 0, i5, i, false) != null) || z2;
    }
}
