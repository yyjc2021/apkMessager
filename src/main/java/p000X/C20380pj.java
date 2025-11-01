package p000X;

import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.Properties;

/* renamed from: X.0pj */
/* loaded from: classes.dex */
public final class C20380pj {
    public final File A00;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r10v0 X.0pj) */
    public static synchronized C20360ph A01(C20380pj c20380pj, String str, long j) {
        C20360ph c20360ph;
        RandomAccessFile randomAccessFileA0I;
        synchronized (c20380pj) {
            if (j < 0) {
                throw new IllegalArgumentException();
            }
            File file = c20380pj.A00;
            if (!file.exists() || file.length() <= j) {
                return null;
            }
            try {
                try {
                    randomAccessFileA0I = AnonymousClass001.A0I(file);
                } catch (IOException e) {
                    AbstractC23000uN.A00().C3q("AppStateParserRelAbs", e, null);
                    C18960nH.A0L("lacrima", "Could not read %s due to IO issue", e, str);
                    c20360ph = new C20360ph(-536L);
                }
            } catch (NumberFormatException e2) {
                AbstractC23000uN.A00().C3q("AppStateParserRelAbs", e2, null);
                C18960nH.A0L("lacrima", "Could not read %s", e2, str);
                c20360ph = new C20360ph(-647L);
            }
            try {
                if (A00(randomAccessFileA0I, j) == 1) {
                    c20360ph = new C20360ph(-425L);
                } else {
                    long j2 = randomAccessFileA0I.readLong();
                    if (j2 < 0) {
                        c20360ph = new C20360ph(-869L);
                    } else {
                        long j3 = randomAccessFileA0I.readLong();
                        c20360ph = j3 < 0 ? new C20360ph(-869L) : new C20360ph(j2, j3);
                    }
                }
                randomAccessFileA0I.close();
                return c20360ph;
            } catch (Throwable th) {
                try {
                    randomAccessFileA0I.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.0pj) */
    public static synchronized C20370pi A02(C20380pj c20380pj, int i, int i2) {
        String strA03;
        RandomAccessFile randomAccessFileA0I;
        synchronized (c20380pj) {
            File file = c20380pj.A00;
            if (file.exists()) {
                long j = i;
                if (file.length() > j) {
                    long j2 = i2;
                    if (file.length() > j2) {
                        boolean zA1N = false;
                        try {
                            randomAccessFileA0I = AnonymousClass001.A0I(file);
                            try {
                                zA1N = AnonymousClass001.A1N(A00(randomAccessFileA0I, j));
                                byte bA00 = A00(randomAccessFileA0I, j2);
                                strA03 = bA00 != 0 ? A03(randomAccessFileA0I, bA00) : null;
                            } catch (Throwable th) {
                                try {
                                    randomAccessFileA0I.close();
                                } catch (Throwable th2) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    } catch (IOException e) {
                                        e = e;
                                        strA03 = null;
                                        AbstractC23000uN.A00().C3q("AppStateParserSuccessState", e, null);
                                        e.getMessage();
                                        return new C20370pi(zA1N, strA03);
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            strA03 = null;
                            zA1N = false;
                        }
                        try {
                            randomAccessFileA0I.close();
                        } catch (IOException e3) {
                            e = e3;
                            AbstractC23000uN.A00().C3q("AppStateParserSuccessState", e, null);
                            e.getMessage();
                            return new C20370pi(zA1N, strA03);
                        }
                        return new C20370pi(zA1N, strA03);
                    }
                }
            }
            return null;
        }
    }

    public static String A03(RandomAccessFile randomAccessFile, int i) throws IOException {
        byte[] bArr = new byte[i];
        randomAccessFile.readFully(bArr, 0, i);
        return new String(bArr);
    }

    public synchronized char A05() {
        char cA00;
        File file = this.A00;
        if (!file.exists() || file.length() <= 196) {
            cA00 = AbstractC12420a0.A00(C0RG.A00);
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    cA00 = (char) A00(randomAccessFileA0I, 196L);
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserActivityCallbackStageSymbol", e, null);
                C18960nH.A0I("lacrima", "Could not read activity callback stage", e);
            }
        }
        return cA00;
    }

    public synchronized char A06() {
        File file = this.A00;
        if (file.exists() && file.length() > 1777) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    char cA00 = (char) A00(randomAccessFileA0I, 1777L);
                    if (cA00 == 0) {
                        cA00 = ' ';
                    }
                    randomAccessFileA0I.close();
                    return cA00;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserAppInitState", e, null);
                C18960nH.A0I("lacrima", "Could not read appInitState", e);
            }
        }
        return ' ';
    }

    public synchronized char A07() {
        File file = this.A00;
        if (file.exists() && file.length() > 166) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    char cA00 = (char) A00(randomAccessFileA0I, 166L);
                    randomAccessFileA0I.close();
                    return cA00;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserColdstartMode", e, null);
                C18960nH.A0I("lacrima", "Could not read cold start mode", e);
            }
        }
        return ' ';
    }

    public synchronized char A08() {
        char cA00;
        File file = this.A00;
        if (!file.exists() || file.length() <= 1) {
            cA00 = C0a6.A00(C0RG.A03);
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    cA00 = (char) A00(randomAccessFileA0I, 1L);
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserForegroundState", e, null);
                C18960nH.A0I("lacrima", "Could not read activity state", e);
            }
        }
        return cA00;
    }

    public synchronized char A09() {
        char cA00;
        File file = this.A00;
        if (!file.exists() || file.length() <= 0) {
            cA00 = EnumC20420pn.A0Z.mSymbol;
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    cA00 = (char) A00(randomAccessFileA0I, 0L);
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserStatus", e, null);
                C18960nH.A0I("lacrima", "Could not read status", e);
            }
        }
        return cA00;
    }

    public synchronized int A0A() {
        File file = this.A00;
        if (file.exists() && file.length() > 200) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    int iA00 = A00(randomAccessFileA0I, 200L) - 48;
                    randomAccessFileA0I.close();
                    return iA00;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserActivityCallbackState", e, null);
                C18960nH.A0I("lacrima", "Could not read activity callback state byte", e);
            }
        }
        return 0;
    }

    public synchronized int A0B() {
        File file = this.A00;
        if (file.exists() && file.length() > 749) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    randomAccessFileA0I.seek(749L);
                    int i = randomAccessFileA0I.readInt();
                    randomAccessFileA0I.close();
                    return i;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserAppThreadProcessState", e, null);
                C18960nH.A0I("lacrima", "Could not read application thread process state", e);
            }
        }
        return -1;
    }

    public synchronized int A0C(boolean z) {
        int i = z ? 203 : 204;
        File file = this.A00;
        if (file.exists()) {
            long j = i;
            if (file.length() > j) {
                try {
                    RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                    try {
                        byte bA00 = A00(randomAccessFileA0I, j);
                        randomAccessFileA0I.close();
                        return bA00;
                    } catch (Throwable th) {
                        try {
                            randomAccessFileA0I.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    AbstractC23000uN.A00().C3q("AppStateParserNumActivities", e, null);
                    C18960nH.A0I("lacrima", "Could not read number of activities byte", e);
                }
            }
        }
        return 0;
    }

    public synchronized long A0D() {
        File file = this.A00;
        if (file.exists() && file.length() > 1753) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    randomAccessFileA0I.seek(1753L);
                    long j = randomAccessFileA0I.readLong();
                    randomAccessFileA0I.close();
                    return j;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserAppThreadProcessStateUpdateTime", e, null);
                C18960nH.A0I("lacrima", "Could not read application thread process state update unixtime", e);
            }
        }
        return 0L;
    }

    public synchronized long A0E() {
        File file = this.A00;
        if (file.exists() && file.length() > 1761) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    randomAccessFileA0I.seek(1761L);
                    long j = randomAccessFileA0I.readLong();
                    randomAccessFileA0I.close();
                    return j;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserAppThreadProcessStateUptime", e, null);
                C18960nH.A0I("lacrima", "Could not read application thread process state update device uptime", e);
            }
        }
        return 0L;
    }

    public synchronized long A0F() {
        File file = this.A00;
        if (file.exists() && file.length() > 275) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    randomAccessFileA0I.seek(276L);
                    long j = randomAccessFileA0I.readLong();
                    randomAccessFileA0I.close();
                    return j;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserContentProviderDiedTime", e, null);
                C18960nH.A0I("lacrima", "Could not read content provider died time", e);
            }
        }
        return 0L;
    }

    public synchronized long A0G() {
        File file = this.A00;
        if (file.exists() && file.length() > 1769) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    randomAccessFileA0I.seek(1769L);
                    long j = randomAccessFileA0I.readLong();
                    randomAccessFileA0I.close();
                    return j;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserLastNavigationTime", e, null);
                C18960nH.A0I("lacrima", "Could not read LastNavigationTimeMs", e);
            }
        }
        return 0L;
    }

    public synchronized long A0H() {
        File file = this.A00;
        if (file.exists() && file.length() > 180) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    int iA00 = A00(randomAccessFileA0I, 180L);
                    if (iA00 != 0) {
                        byte[] bArr = new byte[iA00];
                        randomAccessFileA0I.readFully(bArr, 0, iA00);
                        long j = Long.parseLong(new String(bArr));
                        randomAccessFileA0I.close();
                        return j;
                    }
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException | NumberFormatException e) {
                AbstractC23000uN.A00().C3q("AppStateParserLastUpdate", e, null);
                C18960nH.A0I("lacrima", "Could not read end point", e);
            }
        }
        return 0L;
    }

    public synchronized long A0I() {
        File file = this.A00;
        if (file.exists() && file.length() > 167) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    int iA00 = A00(randomAccessFileA0I, 167L);
                    if (iA00 != 0) {
                        byte[] bArr = new byte[iA00];
                        randomAccessFileA0I.readFully(bArr, 0, iA00);
                        long j = Long.parseLong(new String(bArr));
                        randomAccessFileA0I.close();
                        return j;
                    }
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException | NumberFormatException e) {
                AbstractC23000uN.A00().C3q("AppStateParserTTFirstActivityTransition", e, null);
                C18960nH.A0I("lacrima", "Could not read time to first activity transition", e);
            }
        }
        return 0L;
    }

    public synchronized Boolean A0J() {
        boolean zValueOf;
        File file = this.A00;
        if (!file.exists() || file.length() <= 205) {
            zValueOf = false;
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    char cA00 = (char) A00(randomAccessFileA0I, 205L);
                    if (cA00 == ' ') {
                        randomAccessFileA0I.close();
                        return null;
                    }
                    zValueOf = Boolean.valueOf(cA00 == '1');
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserScreenLocked", e, null);
                C18960nH.A0I("lacrima", "Could not read lock screen byte", e);
            }
        }
        return zValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String A0K() {
        String next;
        char cA00;
        String str;
        RandomAccessFile randomAccessFileA0I;
        try {
            File file = this.A00;
            String canonicalPath = file.getCanonicalPath();
            if (!file.exists() || file.length() <= 2) {
                cA00 = ' ';
                File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(canonicalPath, "_entity"));
                if (cA00 != ' ') {
                    str = "NONE";
                } else if (cA00 == '!') {
                    str = "OTHERS";
                } else {
                    Properties properties = new Properties();
                    str = null;
                    try {
                        FileInputStream fileInputStream = new FileInputStream(fileA0G);
                        try {
                            properties.load(fileInputStream);
                            fileInputStream.close();
                            Iterator<String> it = properties.stringPropertyNames().iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                String property = properties.getProperty(next);
                                if (!TextUtils.isEmpty(property) && cA00 == property.charAt(0)) {
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    } catch (IOException unused) {
                        next = null;
                    }
                }
                next = str;
                if (next == null) {
                    next = "";
                }
            } else {
                try {
                    randomAccessFileA0I = AnonymousClass001.A0I(file);
                } catch (IOException e) {
                    AbstractC23000uN.A00().C3q("AppStateParserForegroundEntitySymbol", e, null);
                    C18960nH.A0I("lacrima", "Could not read foreground entity", e);
                }
                try {
                    cA00 = (char) A00(randomAccessFileA0I, 2L);
                    randomAccessFileA0I.close();
                    File fileA0G2 = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(canonicalPath, "_entity"));
                    if (cA00 != ' ') {
                    }
                    next = str;
                    if (next == null) {
                    }
                } catch (Throwable th3) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th4) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                    }
                    throw th3;
                }
            }
        } catch (IOException e2) {
            AbstractC23000uN.A00().C3q("AppStateParserForegroundEntityName", e2, null);
            next = "";
        }
        return next;
    }

    public synchronized String A0L() {
        String strA03;
        File file = this.A00;
        if (!file.exists() || file.length() <= 753) {
            strA03 = XplatRemoteAsset.UNKNOWN;
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    randomAccessFileA0I.seek(753L);
                    short s = randomAccessFileA0I.readShort();
                    if (s == 0) {
                        strA03 = XplatRemoteAsset.UNKNOWN;
                    } else {
                        strA03 = A03(randomAccessFileA0I, s <= 1000 ? s : (short) 1000);
                    }
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserAttributionID", e, null);
                C18960nH.A0I("lacrima", "Could not read attribution ID", e);
            }
        }
        return strA03;
    }

    public synchronized String A0M() {
        String strA03;
        File file = this.A00;
        if (!file.exists() || file.length() <= 275) {
            strA03 = "";
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    byte bA00 = A00(randomAccessFileA0I, 284L);
                    strA03 = bA00 == 0 ? XplatRemoteAsset.UNKNOWN : A03(randomAccessFileA0I, bA00);
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserContentProviderDiedName", e, null);
                C18960nH.A0I("lacrima", "Could not read content provider died name", e);
            }
        }
        return strA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String A0N() {
        String strA03;
        String strA032;
        RandomAccessFile randomAccessFileA0I;
        File file = this.A00;
        if (file.exists() && file.length() > 85) {
            try {
                randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    byte bA00 = A00(randomAccessFileA0I, 85L);
                    strA03 = bA00 == 0 ? XplatRemoteAsset.UNKNOWN : A03(randomAccessFileA0I, bA00);
                    randomAccessFileA0I.close();
                } finally {
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserEndpoint", e, null);
                C18960nH.A0I("lacrima", "Could not read end point", e);
            }
            if (file.exists() || file.length() <= 622) {
                strA032 = "";
            } else {
                try {
                    randomAccessFileA0I = AnonymousClass001.A0I(file);
                    try {
                        byte bA002 = A00(randomAccessFileA0I, 622L);
                        strA032 = bA002 == 0 ? "" : A03(randomAccessFileA0I, bA002);
                        randomAccessFileA0I.close();
                    } finally {
                    }
                } catch (IOException e2) {
                    AbstractC23000uN.A00().C3q("AppStateParserEndpoint2", e2, null);
                    C18960nH.A0I("lacrima", "Could not read end point", e2);
                }
            }
        }
        strA03 = XplatRemoteAsset.UNKNOWN;
        if (file.exists()) {
            strA032 = "";
        }
        return AbstractC10760Rg.A0Z(strA03, strA032);
    }

    public synchronized String A0O() {
        File file = this.A00;
        if (file.exists() && file.length() > 1987) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    int iA00 = A00(randomAccessFileA0I, 1987L) & 255;
                    if (iA00 == 0) {
                        randomAccessFileA0I.close();
                        return null;
                    }
                    String strA03 = A03(randomAccessFileA0I, iA00);
                    randomAccessFileA0I.close();
                    return strA03;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserIntent", e, null);
                C18960nH.A0I("lacrima", "Could not read intent", e);
            }
        }
        return null;
    }

    public synchronized String A0P() {
        String strA03;
        File file = this.A00;
        if (!file.exists() || file.length() <= 3) {
            strA03 = XplatRemoteAsset.UNKNOWN;
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    byte bA00 = A00(randomAccessFileA0I, 3L);
                    strA03 = bA00 == 0 ? XplatRemoteAsset.UNKNOWN : A03(randomAccessFileA0I, bA00);
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserNavMod", e, null);
                C18960nH.A0I("lacrima", "Could not read nav module", e);
            }
        }
        return strA03;
    }

    public synchronized String A0Q() {
        String strA03;
        File file = this.A00;
        if (!file.exists() || file.length() <= 1778) {
            strA03 = XplatRemoteAsset.UNKNOWN;
        } else {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    byte bA00 = A00(randomAccessFileA0I, 1778L);
                    strA03 = bA00 == 0 ? XplatRemoteAsset.UNKNOWN : A03(randomAccessFileA0I, bA00 & 255);
                    randomAccessFileA0I.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserEndpoint", e, null);
                C18960nH.A0I("lacrima", "Could not read previous endpoint", e);
            }
        }
        return strA03;
    }

    public synchronized String A0R() {
        File file = this.A00;
        if (file.exists() && file.length() > 2255) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    randomAccessFileA0I.seek(2255L);
                    int i = randomAccessFileA0I.readShort() & 65535;
                    if (i == 0) {
                        randomAccessFileA0I.close();
                        return null;
                    }
                    byte[] bArr = new byte[i];
                    randomAccessFileA0I.readFully(bArr, 0, i);
                    String str = new String(bArr);
                    randomAccessFileA0I.close();
                    return str;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserUDL", e, null);
                C18960nH.A0I("lacrima", "Could not read UDL data", e);
            }
        }
        return null;
    }

    public synchronized boolean A0S() {
        File file = this.A00;
        if (file.exists() && file.length() > 198) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 198L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserActivityFinishing", e, null);
                C18960nH.A0I("lacrima", "Could not read activity finishing byte", e);
            }
        }
        return false;
    }

    public synchronized boolean A0T() {
        File file = this.A00;
        if (file.exists() && file.length() > 275) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 275L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserContentProviderDied", e, null);
                C18960nH.A0I("lacrima", "Could not read content provider died byte", e);
            }
        }
        return false;
    }

    public synchronized boolean A0U() {
        File file = this.A00;
        if (file.exists() && file.length() > 178) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 178L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserForeroundUntilFirstActTrans", e, null);
                C18960nH.A0I("lacrima", "Could not read foreground until first activity transition", e);
            }
        }
        return false;
    }

    public synchronized boolean A0V() {
        File file = this.A00;
        if (file.exists() && file.length() > 202) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 202L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserHomeTaskSwitcher", e, null);
                C18960nH.A0I("lacrima", "Could not read home task switcher pressed byte", e);
            }
        }
        return false;
    }

    public synchronized boolean A0W() {
        File file = this.A00;
        if (file.exists() && file.length() > 1985) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 1985L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserMultiWindow", e, null);
                C18960nH.A0I("lacrima", "Could not read multi window mode byte", e);
            }
        }
        return false;
    }

    public synchronized boolean A0X() {
        File file = this.A00;
        if (file.exists() && file.length() > 2254) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 2254L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserOnUserLeaveHint", e, null);
                C18960nH.A0I("lacrima", "Could not read onUserLeaveHint called byte", e);
            }
        }
        return false;
    }

    public synchronized boolean A0Y() {
        File file = this.A00;
        if (file.exists() && file.length() > 1986) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 1986L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserPipMode", e, null);
                C18960nH.A0I("lacrima", "Could not read PIP mode byte", e);
            }
        }
        return false;
    }

    public synchronized boolean A0Z() {
        File file = this.A00;
        if (file.exists() && file.length() > 206) {
            try {
                RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                try {
                    boolean zA1P = AnonymousClass001.A1P((char) A00(randomAccessFileA0I, 206L), 49);
                    randomAccessFileA0I.close();
                    return zA1P;
                } catch (Throwable th) {
                    try {
                        randomAccessFileA0I.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AppStateParserSysBinderDied", e, null);
                C18960nH.A0I("lacrima", "Could not read system binder died byte", e);
            }
        }
        return false;
    }

    public static void A04(C19700oY c19700oY, C20380pj c20380pj) {
        C20370pi c20370piA02 = A02(c20380pj, 493, 494);
        if (c20370piA02 != null) {
            c19700oY.A07(AbstractC19630oQ.A0d, c20370piA02.A01);
            String str = c20370piA02.A00;
            if (str == null || str.length() <= 0) {
                return;
            }
            c19700oY.A0A(AbstractC19630oQ.A90, str);
        }
    }

    public C20380pj(File file, boolean z) {
        this.A00 = file;
    }

    public static byte A00(RandomAccessFile randomAccessFile, long j) throws IOException {
        randomAccessFile.seek(j);
        return randomAccessFile.readByte();
    }

    public C20380pj(File file) {
        this.A00 = file;
    }
}
