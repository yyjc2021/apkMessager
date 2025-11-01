package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3tL */
/* loaded from: classes3.dex */
public class C83153tL extends AbstractC70093Je {
    public final String A00;
    public final boolean A01;
    public final AbstractC63372to A02;
    public final C38381lL A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    public C83153tL(AbstractC63372to abstractC63372to, C38381lL c38381lL, String str, String str2, String str3) {
        this.A02 = abstractC63372to;
        this.A03 = c38381lL;
        this.A01 = abstractC63372to.A09(EnumC38841m5.A0W);
        this.A06 = abstractC63372to.A09(EnumC38841m5.A07);
        this.A00 = str;
        this.A04 = str2;
        this.A05 = str3;
    }

    public static String A00(String str, int i) {
        int length = str.length();
        if (length == i) {
            return null;
        }
        char cCharAt = str.charAt(i);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i);
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(length - i);
        while (true) {
            sbA0l.append(lowerCase);
            i++;
            if (i >= length) {
                break;
            }
            char cCharAt2 = str.charAt(i);
            lowerCase = Character.toLowerCase(cCharAt2);
            if (cCharAt2 == lowerCase) {
                sbA0l.append((CharSequence) str, i, length);
                break;
            }
        }
        return sbA0l.toString();
    }

    public static String A01(String str, int i) {
        int i2;
        int length = str.length();
        if (length == i) {
            return null;
        }
        char cCharAt = str.charAt(i);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase || ((i2 = i + 1) < length && Character.isUpperCase(str.charAt(i2)))) {
            return str.substring(i);
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(length - i);
        sbA0l.append(lowerCase);
        sbA0l.append((CharSequence) str, i2, length);
        return sbA0l.toString();
    }

    @Override // p000X.AbstractC70093Je
    public String A02(C1084557k c1084557k, String str) {
        String str2 = this.A05;
        if (str2 == null) {
            return null;
        }
        if (!this.A06) {
            AbstractC38111ku abstractC38111kuA04 = c1084557k.A04();
            if (abstractC38111kuA04.A0A()) {
                abstractC38111kuA04 = abstractC38111kuA04.A09();
            }
            Class cls = Boolean.TYPE;
            Class cls2 = abstractC38111kuA04._class;
            if (cls2 != cls && cls2 != Boolean.class && cls2 != AtomicBoolean.class) {
                return null;
            }
        }
        if (!str.startsWith(str2)) {
            return null;
        }
        boolean z = this.A01;
        int length = str2.length();
        return z ? A01(str, length) : A00(str, length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0045, code lost:
    
        if (r1.startsWith(r0) == false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x006a  */
    @Override // p000X.AbstractC70093Je
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A03(C1084557k c1084557k, String str) {
        String name;
        String str2 = this.A04;
        if (str2 != null && str.startsWith(str2)) {
            if ("getCallbacks".equals(str)) {
                Class<?> returnType = c1084557k.A00.getReturnType();
                if (returnType.isArray()) {
                    name = returnType.getComponentType().getName();
                    if (name.contains(".cglib")) {
                        String str3 = (name.startsWith("net.sf.cglib") || name.startsWith("org.hibernate.repackage.cglib")) ? "groovy.lang" : "org.springframework.cglib";
                    }
                }
                boolean z = this.A01;
                int length = str2.length();
                return !z ? A01(str, length) : A00(str, length);
            }
            if ("getMetaClass".equals(str)) {
                name = c1084557k.A00.getReturnType().getName();
            }
            boolean z2 = this.A01;
            int length2 = str2.length();
            if (!z2) {
            }
        }
        return null;
    }
}
