package p000X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Deprecated
/* renamed from: X.4un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104384un {
    public final List A00 = new ArrayList();
    public static final Pattern A02 = Pattern.compile("\\{([#]?)([^ }]+)\\}");
    public static final Pattern A01 = Pattern.compile("\\{([#!]?)([^ }]+)(?: ([^}]+))?\\}");
    public static final Pattern A03 = Pattern.compile("&?([^=]+)=([^&]+)");

    public static HashMap A00(String str) {
        HashMap map = new HashMap();
        Matcher matcher = A03.matcher(str);
        while (matcher.find()) {
            map.put(Uri.decode(matcher.group(1)), Uri.decode(matcher.group(2)));
        }
        return map;
    }

    public static String[] A01(String str) {
        String[] strArr;
        String strSubstring;
        int i = 0;
        boolean z = false;
        while (true) {
            if (i >= str.length()) {
                strArr = new String[2];
                strArr[0] = str;
                strSubstring = "";
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != '?') {
                if (cCharAt == '{') {
                    z = true;
                } else if (cCharAt == '}') {
                    z = false;
                }
            } else if (!z) {
                strArr = new String[2];
                strArr[0] = str.substring(0, i);
                strSubstring = str.substring(i + 1);
                break;
            }
            i++;
        }
        strArr[1] = strSubstring;
        return strArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e8, code lost:
    
        r6.putLong(r4, java.lang.Long.parseLong(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f2, code lost:
    
        if (r1 != p000X.C0RG.A0C) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f4, code lost:
    
        if (r3 == null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f6, code lost:
    
        r6.putBoolean(r4, java.lang.Boolean.parseBoolean(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01fe, code lost:
    
        r6.putString(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0202, code lost:
    
        r1 = new p000X.AnonymousClass536(r6, r2.A03);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x020a, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x022e, code lost:
    
        throw new p000X.C36178HHr("Invalid template syntax");
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:?, code lost:
    
        throw new p000X.C36178HHr("Duplicate template key");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:?, code lost:
    
        throw new p000X.C36178HHr("Duplicate template key");
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:?, code lost:
    
        throw new p000X.C36178HHr("Query parameter does not match templating syntax");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r0 = A01(r20);
        r10 = r0[0];
        r17 = r0[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
    
        if (r2.A02 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        r2.A01 = new java.util.HashMap();
        r2.A00 = new java.util.ArrayList();
        r0 = A01(r3);
        r12 = r0[0];
        r16 = r0[1];
        r13 = p000X.C104384un.A02.matcher(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        if (r12.endsWith("/") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r12 = r12.substring(0, r12.length() - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        r9 = new java.util.HashSet();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        if (r13.find() == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        r6 = r13.group(0);
        r3 = r13.group(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        if (r6 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a0, code lost:
    
        r15 = "#".equals(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        if (r15 == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
    
        r14 = java.lang.Long.class;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00aa, code lost:
    
        r4 = r13.group(2);
        r2.A00.add(new p000X.C10230Ou(r14, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bc, code lost:
    
        if (r9.add(r4) == false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
    
        if (r15 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
    
        r0 = "([^/]+)";
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c4, code lost:
    
        r0 = "(-?[0-9]+)";
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
    
        r12 = r12.replace(r6, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cb, code lost:
    
        r14 = java.lang.String.class;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ce, code lost:
    
        r2.A02 = java.util.regex.Pattern.compile(p000X.AbstractC10760Rg.A0Z(r12, "[/]?"));
        r15 = A00(r16).entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00eb, code lost:
    
        if (r15.hasNext() == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ed, code lost:
    
        r4 = (java.util.Map.Entry) r15.next();
        r6 = p000X.C104384un.A01.matcher((java.lang.CharSequence) r4.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
    
        if (r6.matches() == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0105, code lost:
    
        r12 = p000X.C0RG.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0111, code lost:
    
        if ("#".equals(r6.group(1)) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0113, code lost:
    
        r12 = p000X.C0RG.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0115, code lost:
    
        r14 = r6.group(2);
        r13 = r6.group(3);
        r6 = (java.lang.String) r4.getKey();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0128, code lost:
    
        if (r9.add(r6) == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012a, code lost:
    
        if (r14 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012c, code lost:
    
        r4 = r2.A01;
        r3 = new p000X.C7Qy();
        r3.A02 = r14;
        r3.A00 = r12;
        r3.A01 = r13;
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013a, code lost:
    
        if (r13 != null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013c, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013d, code lost:
    
        r3.A03 = r0;
        r4.put(r6, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014d, code lost:
    
        if ("!".equals(r6.group(1)) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014f, code lost:
    
        r12 = p000X.C0RG.A0C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0152, code lost:
    
        r0 = r2.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0154, code lost:
    
        if (r0 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0156, code lost:
    
        r8 = r0.matcher(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015e, code lost:
    
        if (r8.matches() == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0160, code lost:
    
        r6 = new android.os.Bundle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0167, code lost:
    
        if (r2.A00 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016f, code lost:
    
        if (r7 >= r2.A00.size()) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0171, code lost:
    
        r3 = (p000X.C10230Ou) r2.A00.get(r7);
        r4 = r8.group(r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0183, code lost:
    
        if (r3.A00 != java.lang.Long.class) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0185, code lost:
    
        if (r4 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0187, code lost:
    
        r6.putLong((java.lang.String) r3.A01, java.lang.Long.parseLong(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0193, code lost:
    
        r6.putString((java.lang.String) r3.A01, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019a, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x019d, code lost:
    
        r7 = A00(r17);
        r0 = r2.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (r0 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a5, code lost:
    
        r8 = r0.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b1, code lost:
    
        if (r8.hasNext() == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b3, code lost:
    
        r0 = (java.util.Map.Entry) r8.next();
        r3 = r0.getKey();
        r1 = (p000X.C7Qy) r0.getValue();
        r4 = r1.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c7, code lost:
    
        if (r1.A03 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cd, code lost:
    
        if (r7.containsKey(r3) != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d4, code lost:
    
        if (r7.containsKey(r3) == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d6, code lost:
    
        r3 = (java.lang.String) r7.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01dc, code lost:
    
        r1 = r1.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e0, code lost:
    
        if (r1 != p000X.C0RG.A01) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e3, code lost:
    
        r3 = r1.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e6, code lost:
    
        if (r3 == null) goto L158;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass536 A02(String str) {
        AnonymousClass536 anonymousClass536;
        if (str == null) {
            throw new FQD("Key may not be null");
        }
        for (C104394uo c104394uo : this.A00) {
            synchronized (c104394uo) {
                int length = str.length();
                String str2 = c104394uo.A04;
                int length2 = str2.length();
                int i = 0;
                int i2 = 0;
                while (true) {
                    anonymousClass536 = null;
                    if (i2 >= length2) {
                        break;
                    }
                    char cCharAt = str2.charAt(i2);
                    boolean z = i2 == length2 + (-1);
                    if (cCharAt == '{' || cCharAt == '?' || cCharAt == '%' || (z && cCharAt == '/')) {
                        break;
                    }
                    if (i2 >= length || cCharAt != str.charAt(i2)) {
                        break;
                    }
                    i2++;
                }
            }
            if (anonymousClass536 != null) {
                return anonymousClass536;
            }
        }
        return null;
    }

    public void A03(String str, Object obj) {
        if (str == null) {
            throw new C36178HHr("Key template may not be null");
        }
        this.A00.add(new C104394uo(this, obj, str));
    }
}
