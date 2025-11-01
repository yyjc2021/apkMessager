package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JqX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41852JqX {
    public static final C41852JqX A03;
    public static final C41852JqX A04;
    public static final InterfaceC90634Ku A05;
    public static final String A06;
    public static final String A07;
    public int A00;
    public InterfaceC90634Ku A01;
    public boolean A02;

    static {
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A01;
        A05 = interfaceC90634Ku;
        A06 = Character.toString('\u200e');
        A07 = Character.toString('\u200f');
        C41852JqX c41852JqX = new C41852JqX();
        c41852JqX.A02 = false;
        c41852JqX.A00 = 2;
        c41852JqX.A01 = interfaceC90634Ku;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c41852JqX;
        C41852JqX c41852JqX2 = new C41852JqX();
        c41852JqX2.A02 = true;
        c41852JqX2.A00 = 2;
        c41852JqX2.A01 = interfaceC90634Ku;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c41852JqX2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
    
        if (r5 <= 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
    
        r2 = r5 - 1;
        r1 = r8.charAt(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        if (java.lang.Character.isLowSurrogate(r1) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        r1 = java.lang.Character.codePointBefore(r8, r5);
        r5 = r5 - java.lang.Character.charCount(r1);
        r0 = java.lang.Character.getDirectionality(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        switch(r0) {
            case 14: goto L69;
            case 15: goto L69;
            case 16: goto L70;
            case 17: goto L70;
            case 18: goto L71;
            default: goto L75;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        if (r4 != r3) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        if (r4 != r3) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0085, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0088, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008b, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
    
        if (r1 >= '\u0700') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0090, code lost:
    
        r0 = p000X.JIA.A00[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        r0 = java.lang.Character.getDirectionality(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(CharSequence charSequence) {
        byte directionality;
        byte[] bArr = JIA.A00;
        int length = charSequence.length();
        int iCharCount = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (iCharCount < length) {
                if (i == 0) {
                    char cCharAt = charSequence.charAt(iCharCount);
                    if (Character.isHighSurrogate(cCharAt)) {
                        int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        iCharCount += Character.charCount(iCodePointAt);
                        directionality = Character.getDirectionality(iCodePointAt);
                    } else {
                        iCharCount++;
                        directionality = cCharAt < '\u0700' ? JIA.A00[cCharAt] : Character.getDirectionality(cCharAt);
                    }
                    if (directionality != 0) {
                        if (directionality == 1 || directionality == 2) {
                            if (i3 == 0) {
                                return 1;
                            }
                        } else if (directionality != 9) {
                            switch (directionality) {
                                case 14:
                                case 15:
                                    i3++;
                                    i2 = -1;
                                    continue;
                                case 16:
                                case 17:
                                    i3++;
                                    i2 = 1;
                                    continue;
                                case 18:
                                    i3--;
                                    i2 = 0;
                                    continue;
                            }
                        }
                    } else if (i3 == 0) {
                        return -1;
                    }
                    i = i3;
                }
            } else if (i == 0) {
                return 0;
            }
        }
    }

    public static int A01(CharSequence charSequence) {
        byte directionality;
        byte[] bArr = JIA.A00;
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (length > 0) {
            char cCharAt = charSequence.charAt(length - 1);
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, length);
                length -= Character.charCount(iCodePointBefore);
                directionality = Character.getDirectionality(iCodePointBefore);
            } else {
                length--;
                directionality = cCharAt < '\u0700' ? JIA.A00[cCharAt] : Character.getDirectionality(cCharAt);
            }
            if (directionality != 0) {
                if (directionality == 1 || directionality == 2) {
                    if (i == 0) {
                        return 1;
                    }
                } else if (directionality != 9) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                    }
                } else {
                    continue;
                }
            } else if (i == 0) {
                return -1;
            }
            if (i2 == 0) {
                i2 = i;
            }
        }
        return 0;
    }
}
