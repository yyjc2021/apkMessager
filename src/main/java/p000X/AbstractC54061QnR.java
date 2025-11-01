package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.QnR */
/* loaded from: classes10.dex */
public abstract class AbstractC54061QnR {
    public static final Map A00 = AnonymousClass001.A0w();
    public static final Set A01 = AnonymousClass001.A0x();
    public static final byte[] A03 = {80, 75, 3, 4};
    public static final byte[] A02 = {31, -117, 8};

    public static C5NP A00(Context context, String str, int i) {
        Object objA03;
        if (str != null && (objA03 = C5MM.A01.A00.A03(str)) != null) {
            return new C5NP(objA03);
        }
        try {
            C5MW c5mw = new C5MW(C5MS.A02(context.getResources().openRawResource(i)));
            if (A06(c5mw, A03).booleanValue()) {
                return A02(context, str, new ZipInputStream(new PdC(c5mw)));
            }
            if (!A06(c5mw, A02).booleanValue()) {
                return A03(new PdC(c5mw), str);
            }
            try {
                return A03(new GZIPInputStream(new PdC(c5mw)), str);
            } catch (IOException e) {
                return new C5NP((Throwable) e);
            }
        } catch (Resources.NotFoundException e2) {
            return new C5NP((Throwable) e2);
        }
    }

    public static C5NP A01(Context context, String str, String str2) {
        Object objA03;
        if (str2 != null && (objA03 = C5MM.A01.A00.A03(str2)) != null) {
            return new C5NP(objA03);
        }
        try {
            C5MW c5mw = new C5MW(C5MS.A02(context.getAssets().open(str)));
            return A06(c5mw, A03).booleanValue() ? A02(context, str2, new ZipInputStream(new PdC(c5mw))) : A06(c5mw, A02).booleanValue() ? A03(new GZIPInputStream(new PdC(c5mw)), str2) : A03(new PdC(c5mw), str2);
        } catch (IOException e) {
            return new C5NP((Throwable) e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x001e A[Catch: IOException -> 0x0248, all -> 0x0252, TryCatch #3 {IOException -> 0x0248, blocks: (B:157:0x000b, B:159:0x0017, B:160:0x001e, B:163:0x0027, B:165:0x0033, B:166:0x0036, B:167:0x003b, B:169:0x004b, B:170:0x004f, B:172:0x005b, B:176:0x0079, B:212:0x013f, B:177:0x007e, B:180:0x0088, B:182:0x0090, B:184:0x0098, B:186:0x00a0, B:188:0x00a8, B:190:0x00b0, B:191:0x00b4, B:206:0x010b, B:208:0x0115, B:209:0x0128, B:205:0x00f6, B:210:0x012d), top: B:266:0x000b, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x023b A[Catch: all -> 0x0252, TryCatch #2 {all -> 0x0252, blocks: (B:155:0x0000, B:157:0x000b, B:159:0x0017, B:160:0x001e, B:163:0x0027, B:165:0x0033, B:166:0x0036, B:167:0x003b, B:169:0x004b, B:170:0x004f, B:172:0x005b, B:176:0x0079, B:212:0x013f, B:177:0x007e, B:180:0x0088, B:182:0x0090, B:184:0x0098, B:186:0x00a0, B:188:0x00a8, B:190:0x00b0, B:191:0x00b4, B:206:0x010b, B:208:0x0115, B:209:0x0128, B:205:0x00f6, B:210:0x012d, B:214:0x0142, B:215:0x0153, B:216:0x0157, B:218:0x015d, B:219:0x016d, B:221:0x0173, B:223:0x0181, B:224:0x0192, B:225:0x0196, B:227:0x019c, B:228:0x01a7, B:230:0x01ad, B:232:0x01bf, B:234:0x01cb, B:235:0x01e3, B:237:0x01e9, B:238:0x01f1, B:240:0x01f7, B:242:0x01ff, B:244:0x0214, B:247:0x021e, B:248:0x022a, B:250:0x0233, B:252:0x023b, B:253:0x0242, B:255:0x0249), top: B:265:0x0000, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5NP A02(Context context, String str, ZipInputStream zipInputStream) throws IOException {
        C5NP c5np;
        try {
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            C5NP c5np2 = null;
            if (str != null) {
                try {
                    C111875Me c111875Me = (C111875Me) C5MM.A01.A00.A03(str);
                    if (c111875Me != null) {
                        c5np2 = new C5NP(c111875Me);
                    } else {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        C111875Me c111875Me2 = null;
                        while (nextEntry != null) {
                            String name = nextEntry.getName();
                            if (name.contains("__MACOSX")) {
                                zipInputStream.closeEntry();
                            } else if (nextEntry.getName().equalsIgnoreCase(AbstractC93724aA.A00(1306))) {
                                zipInputStream.closeEntry();
                            } else if (nextEntry.getName().contains(".json")) {
                                try {
                                    c5np = new C5NP(AbstractC111885Mf.A00(new C111855Mc(new C5MW(C5MS.A02(zipInputStream)))));
                                } catch (Exception e) {
                                    c5np = new C5NP((Throwable) e);
                                }
                                c111875Me2 = (C111875Me) c5np.A00;
                            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                                String[] strArrSplit = name.split("/");
                                mapA0w.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                            } else if (name.contains(".ttf") || name.contains(".otf")) {
                                String[] strArrSplit2 = name.split("/");
                                String str2 = strArrSplit2[strArrSplit2.length - 1];
                                String str3 = str2.split("\\.")[0];
                                File fileA0F = AnonymousClass001.A0F(context.getCacheDir(), str2);
                                new FileOutputStream(fileA0F);
                                try {
                                    FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F);
                                    try {
                                        byte[] bArr = new byte[4096];
                                        while (true) {
                                            int i = zipInputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            }
                                            fileOutputStreamA0b.write(bArr, 0, i);
                                        }
                                        fileOutputStreamA0b.flush();
                                        fileOutputStreamA0b.close();
                                    } catch (Throwable th) {
                                        try {
                                            fileOutputStreamA0b.close();
                                        } catch (Throwable th2) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    QSc.A01(AbstractC10760Rg.A12(AbstractC93724aA.A00(876), str3, AbstractC93724aA.A00(510), str2, ". "), th3);
                                }
                                Typeface typefaceCreateFromFile = Typeface.createFromFile(fileA0F);
                                if (!fileA0F.delete()) {
                                    QSc.A00(AbstractC10760Rg.A0k(AbstractC93724aA.A00(683), fileA0F.getAbsolutePath(), "."));
                                }
                                mapA0w2.put(str3, typefaceCreateFromFile);
                            } else {
                                zipInputStream.closeEntry();
                            }
                            nextEntry = zipInputStream.getNextEntry();
                        }
                        if (c111875Me2 == null) {
                            c5np2 = new C5NP((Throwable) AnonymousClass001.A0L(AbstractC93724aA.A00(875)));
                        } else {
                            Iterator itA10 = AnonymousClass001.A10(mapA0w);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                Iterator itA0u = C18O.A0u(c111875Me2.A01());
                                while (true) {
                                    if (itA0u.hasNext()) {
                                        C7Z2 c7z2 = (C7Z2) itA0u.next();
                                        if (c7z2.A04.equals(strA0j)) {
                                            c7z2.A02 = AbstractC111935Mk.A02((Bitmap) entryA13.getValue(), c7z2.A01, c7z2.A00);
                                            break;
                                        }
                                    }
                                }
                            }
                            Iterator itA102 = AnonymousClass001.A10(mapA0w2);
                            while (itA102.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                Iterator itA0u2 = C18O.A0u(c111875Me2.A0A);
                                boolean z = false;
                                while (itA0u2.hasNext()) {
                                    C52525Pos c52525Pos = (C52525Pos) itA0u2.next();
                                    if (c52525Pos.A01.equals(entryA132.getKey())) {
                                        c52525Pos.A00 = (Typeface) entryA132.getValue();
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    QSc.A00(AbstractC10760Rg.A0k(AbstractC93724aA.A00(823), AnonymousClass001.A0j(entryA132), AbstractC93724aA.A00(508)));
                                }
                            }
                            if (mapA0w.isEmpty()) {
                                Iterator itA12 = AnonymousClass001.A12(c111875Me2.A01());
                                while (itA12.hasNext()) {
                                    C7Z2 c7z22 = (C7Z2) C18P.A0g(itA12);
                                    if (c7z22 == null) {
                                        break;
                                    }
                                    String str4 = c7z22.A04;
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inScaled = true;
                                    options.inDensity = 160;
                                    if (str4.startsWith("data:") && str4.indexOf("base64,") > 0) {
                                        try {
                                            byte[] bArrDecode = Base64.decode(AnonymousClass001.A0W(str4.indexOf(44), str4), 0);
                                            c7z22.A02 = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                        } catch (IllegalArgumentException e2) {
                                            QSc.A01("data URL did not have correct base64 format.", e2);
                                        }
                                    }
                                }
                                if (str != null) {
                                    C5MM.A01.A00.A05(str, c111875Me2);
                                }
                                c5np2 = new C5NP(c111875Me2);
                            } else {
                                if (str != null) {
                                }
                                c5np2 = new C5NP(c111875Me2);
                            }
                        }
                    }
                } catch (IOException e3) {
                    c5np2 = new C5NP((Throwable) e3);
                }
            }
            return c5np2;
        } finally {
            AbstractC111935Mk.A04(zipInputStream);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0022 A[Catch: Exception -> 0x0035, all -> 0x003f, TryCatch #0 {Exception -> 0x0035, blocks: (B:24:0x0010, B:26:0x001c, B:27:0x0022, B:29:0x0028, B:30:0x002f), top: B:38:0x0010, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5NP A03(InputStream inputStream, String str) throws IOException {
        C5NP c5np;
        C111855Mc c111855Mc = new C111855Mc(new C5MW(C5MS.A02(inputStream)));
        try {
            if (str != null) {
                try {
                    C111875Me c111875Me = (C111875Me) C5MM.A01.A00.A03(str);
                    if (c111875Me != null) {
                        c5np = new C5NP(c111875Me);
                    } else {
                        C111875Me c111875MeA00 = AbstractC111885Mf.A00(c111855Mc);
                        if (str != null) {
                            C5MM.A01.A00.A05(str, c111875MeA00);
                        }
                        c5np = new C5NP(c111875MeA00);
                    }
                } catch (Exception e) {
                    c5np = new C5NP((Throwable) e);
                }
            }
            return c5np;
        } finally {
            AbstractC111935Mk.A04(c111855Mc);
        }
    }

    public static C53985QkQ A04(final InputStream inputStream, String str) {
        return A05(new Runnable() { // from class: X.RLO
            public static final String __redex_internal_original_name = "LottieCompositionFactory$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                AbstractC111935Mk.A04(inputStream);
            }
        }, str, new CallableC43210Kas(str, inputStream, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53985QkQ A05(Runnable runnable, String str, Callable callable) {
        C53985QkQ c53985QkQ = null;
        if (str == null) {
            c53985QkQ = new C53985QkQ(callable, false);
            if (str != null) {
                AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
                c53985QkQ.A03(new R15(str, atomicBooleanA1K, 0));
                c53985QkQ.A02(new R15(str, atomicBooleanA1K, 1));
                if (!atomicBooleanA1K.get()) {
                    Map map = A00;
                    map.put(str, c53985QkQ);
                    if (map.size() == 1) {
                        ArrayList arrayListA0v = AnonymousClass001.A0v(A01);
                        if (0 < arrayListA0v.size()) {
                            arrayListA0v.get(0);
                            throw AnonymousClass001.A0R("onIdleChanged");
                        }
                    }
                }
            }
        } else {
            Object objA03 = C5MM.A01.A00.A03(str);
            if (objA03 != null) {
                c53985QkQ = new C53985QkQ();
                c53985QkQ.A02 = new LinkedHashSet(1);
                c53985QkQ.A01 = new LinkedHashSet(1);
                c53985QkQ.A00 = AnonymousClass001.A09();
                c53985QkQ.A03 = null;
                C53985QkQ.A00(new C5NP(objA03), c53985QkQ);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            Map map2 = A00;
            if (map2.containsKey(str)) {
                c53985QkQ = (C53985QkQ) map2.get(str);
            }
            if (c53985QkQ != null) {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
        return c53985QkQ;
    }

    public static Boolean A06(InterfaceC56221RyP interfaceC56221RyP, byte[] bArr) {
        try {
            InterfaceC56221RyP interfaceC56221RyPCgp = interfaceC56221RyP.Cgp();
            for (byte b : bArr) {
                if (interfaceC56221RyPCgp.readByte() != b) {
                    return false;
                }
            }
            interfaceC56221RyPCgp.close();
            return AnonymousClass001.A0K();
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }
}
