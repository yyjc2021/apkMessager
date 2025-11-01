package p000X;

/* renamed from: X.56a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1081856a {
    public static final Integer A00(EnumC1081956b enumC1081956b) {
        switch (enumC1081956b.ordinal()) {
            case 0:
            case 1:
            case 3:
            case 4:
                return C0RG.A01;
            case 2:
                return C0RG.A0C;
            case 5:
            case 6:
                return C0RG.A0N;
            case 7:
            case 9:
            default:
                return C0RG.A15;
            case 8:
                return C0RG.A00;
            case 10:
            case 11:
                return C0RG.A0Y;
            case 12:
                return C0RG.A0j;
            case 13:
            case 14:
                return C0RG.A0u;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final EnumC1081956b A01(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1914449536:
                    if (str.equals("com.facebook.mlite")) {
                        return EnumC1081956b.A0D;
                    }
                    break;
                case -662003450:
                    if (str.equals("com.instagram.android")) {
                        return EnumC1081956b.A09;
                    }
                    break;
                case -122760062:
                    if (str.equals("com.instagram.barcelona")) {
                        return EnumC1081956b.A02;
                    }
                    break;
                case 77031720:
                    if (str.equals("com.oculus.twilight")) {
                        return EnumC1081956b.A0G;
                    }
                    break;
                case 419128298:
                    if (str.equals("com.facebook.wakizashi")) {
                        return EnumC1081956b.A04;
                    }
                    break;
                case 714499313:
                    if (str.equals("com.facebook.katana")) {
                        return EnumC1081956b.A03;
                    }
                    break;
                case 908042537:
                    if (str.equals("com.facebook.lite")) {
                        return EnumC1081956b.A06;
                    }
                    break;
                case 908140028:
                    if (str.equals("com.facebook.orca")) {
                        return EnumC1081956b.A0B;
                    }
                    break;
                case 960643064:
                    if (str.equals("com.facebook.stella")) {
                        return EnumC1081956b.A0E;
                    }
                    break;
                case 1328373580:
                    if (str.equals("com.facebook.stella_debug")) {
                        return EnumC1081956b.A0F;
                    }
                    break;
            }
        }
        return EnumC1081956b.A0H;
    }

    public static final EnumC1081956b A02(C56Y c56y) {
        if (c56y != null) {
            switch (c56y.ordinal()) {
                case 0:
                    return EnumC1081956b.A03;
                case 1:
                    return EnumC1081956b.A04;
                case 2:
                    return EnumC1081956b.A06;
                case 3:
                    return EnumC1081956b.A07;
                case 4:
                    return EnumC1081956b.A05;
                case 5:
                    return EnumC1081956b.A09;
                case 7:
                    return EnumC1081956b.A0A;
                case 8:
                    return EnumC1081956b.A02;
                case 9:
                    return EnumC1081956b.A0D;
                case 10:
                    return EnumC1081956b.A0B;
                case 11:
                    return EnumC1081956b.A0C;
                case 12:
                    return EnumC1081956b.A0G;
                case 16:
                    return EnumC1081956b.A0I;
            }
        }
        return EnumC1081956b.A0H;
    }

    public static final C56Y A03(EnumC1081956b enumC1081956b) {
        if (enumC1081956b == null) {
            return null;
        }
        switch (enumC1081956b.ordinal()) {
            case 0:
                return C56Y.A02;
            case 1:
                return C56Y.A03;
            case 2:
                return C56Y.A05;
            case 3:
                return C56Y.A06;
            case 4:
                return C56Y.A04;
            case 5:
                return C56Y.A07;
            case 6:
                return C56Y.A09;
            case 7:
                return C56Y.A08;
            case 8:
                return C56Y.A0H;
            case 9:
                return C56Y.A0C;
            case 10:
                return C56Y.A0A;
            case 11:
                return C56Y.A0B;
            case 12:
                return C56Y.A0G;
            case 13:
                return C56Y.A0D;
            case 14:
                return C56Y.A0E;
            case 15:
                return C56Y.A0I;
            default:
                return null;
        }
    }
}
