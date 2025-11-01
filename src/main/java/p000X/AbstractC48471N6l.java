package p000X;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlinx.coroutines.android.AndroidDispatcherFactory;

/* renamed from: X.N6l, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48471N6l {
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (r0 <= 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        r4.add(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A00(BufferedReader bufferedReader) throws IOException {
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                String strA0r = AbstractC93744aC.A0r(AbstractC18130li.A0I(line, "#", line));
                int i = 0;
                while (true) {
                    int length = strA0r.length();
                    if (i >= length) {
                        break;
                    }
                    char cCharAt = strA0r.charAt(i);
                    if (cCharAt != '.' && !Character.isJavaIdentifierPart(cCharAt)) {
                        throw AbstractC10760Rg.A04("Illegal service provider class name: ", strA0r);
                    }
                    i++;
                }
            } else {
                return AbstractC12100Xa.A0m(linkedHashSetA1B);
            }
        }
    }

    public static final List A01(ClassLoader classLoader) {
        List listA00;
        try {
            ArrayList list = Collections.list(classLoader.getResources(AbstractC10760Rg.A0Z("META-INF/services/", AndroidDispatcherFactory.class.getName())));
            ArrayList arrayListA0y = AbstractC22356AkH.A0y(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                URL url = (URL) it.next();
                String string = url.toString();
                if (AbstractC18140lj.A0d(string, "jar", false)) {
                    String strA0H = AbstractC18130li.A0H(string, "jar:file:", string);
                    C24750yX.A0H(strA0H, 0, strA0H);
                    int iA04 = AbstractC18130li.A04(strA0H, '!', 0);
                    if (iA04 != -1) {
                        strA0H = C24750yX.A05(strA0H, 0, iA04);
                    }
                    String strA0H2 = AbstractC18130li.A0H(string, "!/", string);
                    JarFile jarFile = new JarFile(strA0H, false);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strA0H2)), "UTF-8"));
                        try {
                            listA00 = A00(bufferedReader);
                            bufferedReader.close();
                            jarFile.close();
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                jarFile.close();
                                throw th2;
                            } catch (Throwable th3) {
                                AbstractC22810u3.A01(th, th3);
                                throw th;
                            }
                        }
                    }
                } else {
                    BufferedReader bufferedReaderA0y = AbstractC44812L6r.A0y(url.openStream());
                    try {
                        listA00 = A00(bufferedReaderA0y);
                        bufferedReaderA0y.close();
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            C0GM.A00(bufferedReaderA0y, th4);
                            throw th5;
                        }
                    }
                }
                AbstractC11850Vz.A05(listA00, arrayListA0y);
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayListA0y);
            if (setA0x.isEmpty()) {
                throw AnonymousClass001.A0L("No providers were loaded with FastServiceLoader");
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(setA0x);
            Iterator it2 = setA0x.iterator();
            while (it2.hasNext()) {
                Class<?> cls = Class.forName(AnonymousClass001.A0h(it2), false, classLoader);
                if (!AndroidDispatcherFactory.class.isAssignableFrom(cls)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Expected service of class ");
                    sbA0k.append(AndroidDispatcherFactory.class);
                    throw AnonymousClass002.A05(cls, ", but found ", sbA0k);
                }
                arrayListA1R.add(AndroidDispatcherFactory.class.cast(cls.getDeclaredConstructor(null).newInstance(null)));
            }
            return arrayListA1R;
        } catch (Throwable unused) {
            return AbstractC12100Xa.A0m(ServiceLoader.load(AndroidDispatcherFactory.class, classLoader));
        }
    }
}
