package p000X;

import android.os.Looper;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.06F */
/* loaded from: classes.dex */
public final class C06F {
    public final Map A00 = new HashMap(4);
    public volatile boolean A01;
    public volatile boolean A02;
    public final /* synthetic */ C056902k A03;

    private final synchronized void A02() {
        this.A01 = false;
    }

    public void A05() {
        Map map;
        synchronized (this) {
            if (this.A01) {
                throw AnonymousClass001.A0T("Trying to freeze an editor that is already frozen!");
            }
            this.A01 = true;
            map = this.A00;
        }
        try {
            C06G c06gA00 = A00(map);
            if (!c06gA00.isEmpty()) {
                C056902k c056902k = this.A03;
                C056902k.A04(c056902k, c06gA00);
                c056902k.A0B.execute(new Runnable() { // from class: X.0E8
                    public static final String __redex_internal_original_name = "LightSharedPreferencesImpl$EditorImpl$apply$1";

                    public C0E8() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        C06F.A04(this.A00);
                    }
                });
            }
        } finally {
            A02();
        }
    }

    @NeverInline
    public void A07(String str) {
        C24750yX.A0G(str, 0);
        if (this.A01) {
            A03(this);
        }
        this.A00.put(str, C056902k.A0F);
    }

    public void A08(String str, int i) {
        C24750yX.A0G(str, 0);
        if (this.A01) {
            A03(this);
        }
        this.A00.put(str, Integer.valueOf(i));
    }

    public void A09(String str, long j) {
        C24750yX.A0G(str, 0);
        if (this.A01) {
            A03(this);
        }
        this.A00.put(str, Long.valueOf(j));
    }

    @NeverInline
    public void A0A(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (this.A01) {
            A03(this);
        }
        if (str2 == null) {
            this.A00.put(str, C056902k.A0F);
        } else {
            this.A00.put(str, str2);
        }
    }

    public void A0B(String str, Set set) {
        C24750yX.A0G(str, 0);
        A03(this);
        this.A00.put(str, set);
    }

    @NeverInline
    public void A0C(String str, boolean z) {
        C24750yX.A0G(str, 0);
        A03(this);
        this.A00.put(str, Boolean.valueOf(z));
    }

    public boolean A0E(int i) {
        Map map;
        if (i != 0 && C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            C18960nH.A0G("LightSharedPreferencesImpl", "commit is called on the main thread.");
        }
        synchronized (this) {
            if (this.A01) {
                throw AnonymousClass001.A0T("Trying to freeze an editor that is already frozen!");
            }
            this.A01 = true;
            map = this.A00;
        }
        try {
            C06G c06gA00 = A00(map);
            if (c06gA00.isEmpty()) {
                return true;
            }
            C056902k.A04(this.A03, c06gA00);
            return A04(this);
        } finally {
            A02();
        }
    }

    public C06F(C056902k c056902k) {
        this.A03 = c056902k;
    }

    private final C06G A00(Map map) {
        C06G c06g = new C06G();
        C056902k c056902k = this.A03;
        synchronized (c056902k.A04) {
            if (this.A02) {
                Map map2 = c056902k.A08;
                c06g.addAll(map2.keySet());
                map2.clear();
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == C056902k.A0F) {
                    c056902k.A08.remove(str);
                } else {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    Map map3 = c056902k.A08;
                    if (!value.equals(map3.get(str))) {
                        map3.put(str, value);
                    }
                }
                c06g.add(str);
            }
            c056902k.A0C.compareAndSet(false, !c06g.isEmpty());
        }
        this.A02 = false;
        map.clear();
        return c06g;
    }

    public static C06F A01(Object obj) {
        C056902k c056902k = (C056902k) obj;
        C056902k.A03(c056902k);
        return new C06F(c056902k);
    }

    public static final void A03(C06F c06f) {
        if (c06f.A01) {
            throw new ConcurrentModificationException("Editors shouldn't be modified during commit!");
        }
    }

    public static final boolean A04(C06F c06f) throws IOException {
        HashMap map;
        C057102n c057102n;
        File file;
        File fileCreateTempFile;
        int i;
        C056902k c056902k = c06f.A03;
        AtomicBoolean atomicBoolean = c056902k.A0C;
        if (!atomicBoolean.get()) {
            return true;
        }
        synchronized (c056902k.A04) {
            atomicBoolean.set(false);
            map = new HashMap(c056902k.A08);
        }
        try {
            c057102n = c056902k.A02;
            file = (File) c057102n.A01.get();
            fileCreateTempFile = File.createTempFile(AbstractC10760Rg.A0M(file.getName(), '.'), ".tmp", file.getParentFile());
        } catch (IOException e) {
            C18960nH.A0I("LightSharedPreferencesImpl", "Commit to disk failed.", e);
            return false;
        }
        if (fileCreateTempFile == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile), 512));
        try {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeInt(map.size());
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    dataOutputStream.close();
                    synchronized (c057102n.A00) {
                        try {
                            if (!fileCreateTempFile.renameTo(file)) {
                                if (!fileCreateTempFile.delete()) {
                                    C18960nH.A0F("LightSharedPreferencesStorage", "Unable to delete temporary preferences file.");
                                }
                                throw AnonymousClass001.A0H("Failed to replace the current preference file!");
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                C24750yX.A0G(value, 0);
                if (value instanceof Boolean) {
                    i = 0;
                } else if (value instanceof Integer) {
                    i = 1;
                } else if (value instanceof Long) {
                    i = 2;
                } else if (value instanceof Float) {
                    i = 3;
                } else if (value instanceof Double) {
                    i = 4;
                } else if (value instanceof String) {
                    i = 5;
                } else {
                    if (!(value instanceof Set)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(value, "Unsupported type: ", sbA0k);
                        throw AnonymousClass001.A0L(sbA0k.toString());
                    }
                    i = 6;
                }
                dataOutputStream.write(i);
                dataOutputStream.writeUTF(str);
                switch (i) {
                    case 0:
                        dataOutputStream.writeBoolean(((Boolean) value).booleanValue());
                        break;
                    case 1:
                        dataOutputStream.writeInt(((Integer) value).intValue());
                        break;
                    case 2:
                        dataOutputStream.writeLong(((Long) value).longValue());
                        break;
                    case 3:
                        dataOutputStream.writeFloat(((Float) value).floatValue());
                        break;
                    case 4:
                        dataOutputStream.writeDouble(((Double) value).doubleValue());
                        break;
                    case 5:
                        dataOutputStream.writeUTF((String) value);
                        break;
                    default:
                        Set set = (Set) value;
                        C24750yX.A0G(set, 1);
                        dataOutputStream.writeInt(set.size());
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            dataOutputStream.writeUTF(AnonymousClass001.A0h(it2));
                        }
                        break;
                }
                C18960nH.A0I("LightSharedPreferencesImpl", "Commit to disk failed.", e);
                return false;
            }
        } catch (Throwable th2) {
            dataOutputStream.close();
            throw th2;
        }
    }

    @NeverInline
    public void A06() {
        if (this.A01) {
            A03(this);
        }
        this.A02 = true;
    }

    public boolean A0D() {
        return A0E(this.A03.A01);
    }
}
