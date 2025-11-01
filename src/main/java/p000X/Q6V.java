package p000X;

/* loaded from: classes10.dex */
public abstract class Q6V {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final EnumC52251Piw A00(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1479469166:
                    if (str.equals("INSTAGRAM")) {
                        return EnumC52251Piw.INSTAGRAM;
                    }
                    break;
                case -1373164234:
                    if (str.equals("INSTAGRAM_DIRECT")) {
                        return EnumC52251Piw.INSTAGRAM_DIRECT;
                    }
                    break;
                case -601251396:
                    if (str.equals("UNIFIED_THREADS")) {
                        return EnumC52251Piw.UNIFIED_THREADS;
                    }
                    break;
                case 760001057:
                    if (str.equals("UNIFIED_COMMENTS")) {
                        return EnumC52251Piw.UNIFIED_COMMENTS;
                    }
                    break;
                case 1279756998:
                    if (str.equals("FACEBOOK")) {
                        return EnumC52251Piw.FACEBOOK;
                    }
                    break;
                case 1350486771:
                    if (str.equals("MESSENGER")) {
                        return EnumC52251Piw.MESSENGER;
                    }
                    break;
            }
        }
        return EnumC52251Piw.UNKNOWN;
    }
}
