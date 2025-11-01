package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49182Eu {
    public long A00;
    public String A01;
    public boolean A02;
    public double A03;
    public String A04;

    @NeverInline
    public C49182Eu(String str) {
        if (str == null) {
            this.A01 = "NULL";
            str = "n/a";
        } else {
            this.A01 = "STRING";
        }
        this.A04 = str;
    }

    public static String A00(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -1838656495:
                    str2 = "STRING";
                    break;
                case 72655:
                    str2 = "INT";
                    break;
                case 2044650:
                    str2 = "BOOL";
                    break;
                case 66988604:
                    str2 = "FLOAT";
                    break;
            }
            if (str.equals(str2)) {
                return str;
            }
        }
        return null;
    }

    public double A01() throws C79383mU {
        String str = this.A01;
        if (str.equals("INT")) {
            return this.A00;
        }
        if (str.equals("FLOAT")) {
            return this.A03;
        }
        throw new C79383mU("Invalid value type");
    }

    public long A02() throws C79383mU {
        String str = this.A01;
        if (str.equals("INT")) {
            return this.A00;
        }
        if (str.equals("FLOAT")) {
            return (long) this.A03;
        }
        throw new C79383mU("Invalid value type");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String strValueOf = this.A04;
        if (strValueOf == null) {
            String str = this.A01;
            switch (str.hashCode()) {
                case 72655:
                    if (!str.equals("INT")) {
                        strValueOf = "n/a";
                        break;
                    } else {
                        strValueOf = String.valueOf(this.A00);
                        break;
                    }
                case 2044650:
                    if (str.equals("BOOL")) {
                        strValueOf = String.valueOf(this.A02);
                        break;
                    }
                    break;
                case 66988604:
                    if (str.equals("FLOAT")) {
                        strValueOf = String.valueOf(this.A03);
                        break;
                    }
                    break;
            }
            this.A04 = strValueOf;
        }
        return strValueOf;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C49182Eu(String str, String str2) throws C79383mU {
        if (str != null) {
            if (str2 == null) {
                str = "NULL";
            } else {
                switch (str.hashCode()) {
                    case -1838656495:
                        if (str.equals("STRING")) {
                            this.A04 = str2;
                            break;
                        }
                        break;
                    case 72655:
                        if (str.equals("INT")) {
                            try {
                                this.A00 = Long.parseLong(str2);
                                break;
                            } catch (NumberFormatException unused) {
                                throw new C79383mU("Invalid integer", str2);
                            }
                        }
                        break;
                    case 2044650:
                        if (str.equals("BOOL")) {
                            if (!str2.equals("true") && !str2.equals("false")) {
                                throw new C79383mU("Invalid boolean", str2);
                            }
                            this.A02 = Boolean.parseBoolean(str2);
                            break;
                        }
                        break;
                    case 66988604:
                        if (str.equals("FLOAT")) {
                            try {
                                this.A03 = Double.parseDouble(str2);
                                break;
                            } catch (NumberFormatException unused2) {
                                throw new C79383mU("Invalid float", str2);
                            }
                        }
                        break;
                }
            }
            this.A01 = str;
            return;
        }
        throw new C79383mU("Invalid value type");
    }
}
