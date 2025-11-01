package androidx.sharetarget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;
import p000X.C06A;
import p000X.C0I5;
import p000X.C122105p0;
import p000X.C7TE;
import p000X.RunnableC122135p3;

/* loaded from: classes4.dex */
public class ShortcutInfoCompatSaverImpl extends C7TE {
    public static final Object A07 = new Object();
    public static volatile ShortcutInfoCompatSaverImpl A08;
    public final Context A00;
    public final File A01;
    public final File A02;
    public final ExecutorService A05;
    public final ExecutorService A06;
    public final Map A04 = new C06A(0);
    public final Map A03 = new C06A(0);

    public ShortcutInfoCompatSaverImpl(Context context, ExecutorService executorService, ExecutorService executorService2) {
        this.A00 = context.getApplicationContext();
        this.A05 = executorService;
        this.A06 = executorService2;
        final File file = new File(context.getFilesDir(), "ShortcutInfoCompatSaver_share_targets");
        this.A01 = new File(file, "ShortcutInfoCompatSaver_share_targets_bitmaps");
        this.A02 = new File(file, "targets.xml");
        executorService.submit(new Runnable() { // from class: X.5oy
            public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$1";

            public static String A00(String str, XmlPullParser xmlPullParser) {
                String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
                return attributeValue == null ? xmlPullParser.getAttributeValue(null, str) : attributeValue;
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                try {
                    File file2 = file;
                    if ((!file2.exists() || file2.isDirectory() || file2.delete()) && !file2.exists()) {
                        file2.mkdirs();
                    }
                    ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.A00;
                    File file3 = shortcutInfoCompatSaverImpl.A01;
                    if ((!file3.exists() || file3.isDirectory() || file3.delete()) && !file3.exists()) {
                        file3.mkdirs();
                    }
                    Map map = shortcutInfoCompatSaverImpl.A04;
                    File file4 = shortcutInfoCompatSaverImpl.A02;
                    Context context2 = shortcutInfoCompatSaverImpl.A00;
                    C06A c06a = new C06A(0);
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file4);
                        try {
                            if (file4.exists()) {
                                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                xmlPullParserNewPullParser.setInput(fileInputStream, "UTF_8");
                                while (true) {
                                    int next = xmlPullParserNewPullParser.next();
                                    if (next == 1) {
                                        break;
                                    }
                                    if (next == 2 && xmlPullParserNewPullParser.getName().equals("target") && xmlPullParserNewPullParser.getName().equals("target")) {
                                        String strA00 = A00("id", xmlPullParserNewPullParser);
                                        String strA002 = A00("short_label", xmlPullParserNewPullParser);
                                        if (!TextUtils.isEmpty(strA00) && !TextUtils.isEmpty(strA002)) {
                                            int i = Integer.parseInt(A00("rank", xmlPullParserNewPullParser));
                                            String strA003 = A00("long_label", xmlPullParserNewPullParser);
                                            String strA004 = A00("disabled_message", xmlPullParserNewPullParser);
                                            String strA005 = A00("component", xmlPullParserNewPullParser);
                                            ComponentName componentNameUnflattenFromString = TextUtils.isEmpty(strA005) ? null : ComponentName.unflattenFromString(strA005);
                                            String strA006 = A00("icon_resource_name", xmlPullParserNewPullParser);
                                            String strA007 = A00("icon_bitmap_path", xmlPullParserNewPullParser);
                                            ArrayList arrayList = new ArrayList();
                                            HashSet hashSet = new HashSet();
                                            while (true) {
                                                int next2 = xmlPullParserNewPullParser.next();
                                                if (next2 != 1) {
                                                    if (next2 != 2) {
                                                        if (next2 == 3 && xmlPullParserNewPullParser.getName().equals("target")) {
                                                            break;
                                                        }
                                                    } else {
                                                        String name = xmlPullParserNewPullParser.getName();
                                                        if (name.equals("intent")) {
                                                            String strA008 = A00("action", xmlPullParserNewPullParser);
                                                            String strA009 = A00("targetPackage", xmlPullParserNewPullParser);
                                                            String strA0010 = A00("targetClass", xmlPullParserNewPullParser);
                                                            if (strA008 != null) {
                                                                Intent intent = new Intent(strA008);
                                                                if (!TextUtils.isEmpty(strA009) && !TextUtils.isEmpty(strA0010)) {
                                                                    intent.setClassName(strA009, strA0010);
                                                                }
                                                                arrayList.add(intent);
                                                            }
                                                        } else if (name.equals("categories")) {
                                                            String strA0011 = A00("name", xmlPullParserNewPullParser);
                                                            if (!TextUtils.isEmpty(strA0011)) {
                                                                hashSet.add(strA0011);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                            C122095oz c122095oz = new C122095oz(context2, strA00);
                                            C122045os c122045os = c122095oz.A00;
                                            c122045os.A0B = strA002;
                                            c122045os.A02 = i;
                                            if (!TextUtils.isEmpty(strA003)) {
                                                c122045os.A0C = strA003;
                                            }
                                            if (!TextUtils.isEmpty(strA004)) {
                                                c122045os.A0A = strA004;
                                            }
                                            if (componentNameUnflattenFromString != null) {
                                                c122045os.A04 = componentNameUnflattenFromString;
                                            }
                                            if (!arrayList.isEmpty()) {
                                                c122045os.A0P = (Intent[]) arrayList.toArray(new Intent[0]);
                                            }
                                            if (!hashSet.isEmpty()) {
                                                C0SN c0sn = new C0SN(0);
                                                c0sn.addAll(hashSet);
                                                c122045os.A0F = c0sn;
                                            }
                                            C122105p0 c122105p0 = new C122105p0(c122095oz.A00(), strA006, strA007);
                                            c06a.put(c122105p0.A00.A0D, c122105p0);
                                        }
                                    }
                                }
                            }
                            fileInputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        file4.delete();
                        Log.e("ShortcutInfoCompatSaver", AbstractC10760Rg.A0k("Failed to load saved values from file ", file4.getAbsolutePath(), ". Old state removed, new added"), e);
                    }
                    map.putAll(c06a);
                    shortcutInfoCompatSaverImpl.A03(new ArrayList(map.values()));
                } catch (Exception e2) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e2);
                }
            }
        });
    }

    public static ShortcutInfoCompatSaverImpl getInstance(Context context) {
        if (A08 == null) {
            synchronized (A07) {
                if (A08 == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    A08 = new ShortcutInfoCompatSaverImpl(context, new ThreadPoolExecutor(0, 1, 20L, timeUnit, new LinkedBlockingQueue()), new ThreadPoolExecutor(0, 1, 20L, timeUnit, new LinkedBlockingQueue()));
                }
            }
        }
        return A08;
    }

    public void A02(final C0I5 c0i5) {
        final ArrayList arrayList = new ArrayList(this.A04.values());
        Runnable runnable = new Runnable() { // from class: X.5p5
            public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$10";

            public static void A00(File file, File file2) {
                if (file2.isDirectory() && !file2.delete()) {
                    Log.e("AtomicFile", AnonymousClass001.A0Z(file2, "Failed to delete file which is a directory ", AnonymousClass001.A0k()));
                }
                if (file.renameTo(file2)) {
                    return;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Failed to rename ");
                sbA0k.append(file);
                Log.e("AtomicFile", AnonymousClass001.A0Z(file2, " to ", sbA0k));
            }

            public static void A01(String str, String str2, XmlSerializer xmlSerializer) throws IllegalStateException, IOException, IllegalArgumentException {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                xmlSerializer.attribute(null, str, str2);
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalStateException, IOException, IllegalArgumentException {
                boolean z;
                FileOutputStream fileOutputStream;
                boolean z2;
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.A00;
                List<C122105p0> list = arrayList;
                shortcutInfoCompatSaverImpl.A03(list);
                File file = shortcutInfoCompatSaverImpl.A02;
                File file2 = new File(AbstractC10760Rg.A0Z(file.getPath(), ".new"));
                File file3 = new File(AbstractC10760Rg.A0Z(file.getPath(), ".bak"));
                FileOutputStream fileOutputStream2 = null;
                try {
                    if (file3.exists()) {
                        A00(file3, file);
                    }
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                    } catch (FileNotFoundException unused) {
                        if (!file2.getParentFile().mkdirs()) {
                            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file2, "Failed to create directory for ", AnonymousClass001.A0k()));
                        }
                        try {
                            fileOutputStream = new FileOutputStream(file2);
                        } catch (FileNotFoundException e) {
                            throw new IOException(AnonymousClass001.A0Z(file2, "Failed to create new file ", AnonymousClass001.A0k()), e);
                        }
                    }
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                        xmlSerializerNewSerializer.setOutput(bufferedOutputStream, "UTF_8");
                        xmlSerializerNewSerializer.startDocument(null, true);
                        xmlSerializerNewSerializer.startTag(null, "share_targets");
                        for (C122105p0 c122105p0 : list) {
                            xmlSerializerNewSerializer.startTag(null, "target");
                            C122045os c122045os = c122105p0.A00;
                            A01("id", c122045os.A0D, xmlSerializerNewSerializer);
                            A01("short_label", c122045os.A0B.toString(), xmlSerializerNewSerializer);
                            A01("rank", Integer.toString(c122045os.A02), xmlSerializerNewSerializer);
                            if (!TextUtils.isEmpty(c122045os.A0C)) {
                                A01("long_label", c122045os.A0C.toString(), xmlSerializerNewSerializer);
                            }
                            if (!TextUtils.isEmpty(c122045os.A0A)) {
                                A01("disabled_message", c122045os.A0A.toString(), xmlSerializerNewSerializer);
                            }
                            ComponentName componentName = c122045os.A04;
                            if (componentName != null) {
                                A01("component", componentName.flattenToString(), xmlSerializerNewSerializer);
                            }
                            String str = c122105p0.A02;
                            if (!TextUtils.isEmpty(str)) {
                                A01("icon_resource_name", str, xmlSerializerNewSerializer);
                            }
                            String str2 = c122105p0.A01;
                            if (!TextUtils.isEmpty(str2)) {
                                A01("icon_bitmap_path", str2, xmlSerializerNewSerializer);
                            }
                            Intent[] intentArr = c122045os.A0P;
                            for (Intent intent : (Intent[]) Arrays.copyOf(intentArr, intentArr.length)) {
                                xmlSerializerNewSerializer.startTag(null, "intent");
                                A01("action", intent.getAction(), xmlSerializerNewSerializer);
                                if (intent.getComponent() != null) {
                                    A01("targetPackage", intent.getComponent().getPackageName(), xmlSerializerNewSerializer);
                                    A01("targetClass", intent.getComponent().getClassName(), xmlSerializerNewSerializer);
                                }
                                xmlSerializerNewSerializer.endTag(null, "intent");
                            }
                            for (String str3 : c122045os.A0F) {
                                if (!TextUtils.isEmpty(str3)) {
                                    xmlSerializerNewSerializer.startTag(null, "categories");
                                    A01("name", str3, xmlSerializerNewSerializer);
                                    xmlSerializerNewSerializer.endTag(null, "categories");
                                }
                            }
                            xmlSerializerNewSerializer.endTag(null, "target");
                        }
                        xmlSerializerNewSerializer.endTag(null, "share_targets");
                        xmlSerializerNewSerializer.endDocument();
                        bufferedOutputStream.flush();
                        fileOutputStream.flush();
                        try {
                            fileOutputStream.getFD().sync();
                            z2 = true;
                        } catch (IOException unused2) {
                            z2 = false;
                        }
                        if (!z2) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            Log.e("AtomicFile", "Failed to close file output stream", e2);
                        }
                        A00(file2, file);
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream2 = fileOutputStream;
                        Log.e("ShortcutInfoCompatSaver", AnonymousClass001.A0Z(file, "Failed to write to file ", AnonymousClass001.A0k()), e);
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.getFD().sync();
                                z = true;
                            } catch (IOException unused3) {
                                z = false;
                            }
                            if (!z) {
                                Log.e("AtomicFile", "Failed to sync file output stream");
                            }
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e4) {
                                Log.e("AtomicFile", "Failed to close file output stream", e4);
                            }
                            if (!file2.delete()) {
                                Log.e("AtomicFile", AnonymousClass001.A0Z(file2, "Failed to delete new file ", AnonymousClass001.A0k()));
                            }
                        }
                        throw C18N.A0r(AnonymousClass001.A0Z(file, "Failed to write to file ", AnonymousClass001.A0k()), e);
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            }
        };
        final C0I5 c0i52 = new C0I5();
        this.A06.submit(new RunnableC122135p3(c0i52, this, runnable));
        c0i52.addListener(new Runnable() { // from class: X.5p6
            public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$11";

            @Override // java.lang.Runnable
            public void run() throws ExecutionException, InterruptedException {
                try {
                    c0i52.get();
                    c0i5.A06(null);
                } catch (Exception e) {
                    c0i5.A07(e);
                }
            }
        }, this.A05);
    }

    public void A03(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((C122105p0) it.next()).A01;
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        for (File file : this.A01.listFiles()) {
            if (!arrayList.contains(file.getAbsolutePath())) {
                file.delete();
            }
        }
    }
}
