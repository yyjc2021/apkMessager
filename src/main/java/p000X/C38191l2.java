package p000X;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1l2 */
/* loaded from: classes2.dex */
public final class C38191l2 implements InterfaceC76623fe {
    public boolean A00;
    public final C38181l1 A01;
    public final HashMap A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final Runnable A05;
    public final ScheduledExecutorService A06;

    public C38191l2(C38181l1 c38181l1, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 1);
        this.A06 = scheduledExecutorService;
        this.A01 = c38181l1;
        this.A02 = new HashMap();
        this.A05 = new Runnable() { // from class: X.1l3
            public static final String __redex_internal_original_name = "MetadataStoreImpl$updateTask$1";

            public RunnableC38201l3() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.Map] */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v2, types: [X.1l1] */
            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObject;
                C38191l2 c38191l2 = this.A00;
                c38191l2.A04.set(false);
                if (!c38191l2.A03.get()) {
                    C38191l2.A00(c38191l2);
                }
                ?? r4 = c38191l2.A02;
                synchronized (r4) {
                    if (c38191l2.A00) {
                        jSONObject = new JSONObject(C05A.A0A(r4));
                        c38191l2.A00 = false;
                    }
                }
                r4 = c38191l2.A01;
                synchronized (r4) {
                    if (jSONObject.length() == 0) {
                        synchronized (r4) {
                            try {
                                r4.A00.delete();
                                r4.A01.delete();
                            } finally {
                            }
                        }
                    } else {
                        synchronized (r4) {
                            try {
                                C38161kz c38161kz = r4.A00;
                                File parentFile = c38161kz.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                C38161kz c38161kz2 = r4.A01;
                                String string = jSONObject.toString();
                                C24750yX.A0C(string);
                                byte[] bytes = string.getBytes(AnonymousClass062.A05);
                                C24750yX.A0C(bytes);
                                c38161kz2.A00(bytes);
                                c38161kz2.renameTo(c38161kz);
                            } catch (IOException unused) {
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            }
        };
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
        scheduledExecutorService.execute(new Runnable() { // from class: X.1l4
            public static final String __redex_internal_original_name = "MetadataStoreImpl$1";

            public RunnableC38211l4() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C38191l2.A00(this.A00);
            }
        });
    }

    public static final void A00(C38191l2 c38191l2) {
        AtomicBoolean atomicBoolean = c38191l2.A03;
        if (atomicBoolean.get()) {
            return;
        }
        C38181l1 c38181l1 = c38191l2.A01;
        synchronized (c38181l1) {
            if (!atomicBoolean.get()) {
                try {
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(AbstractC38241l7.A00(c38181l1.A00));
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            AbstractC38271lA.A00(bufferedInputStream, byteArrayOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            C24750yX.A0C(byteArray);
                            String str = new String(byteArray, AnonymousClass062.A05);
                            bufferedInputStream.close();
                            JSONObject jSONObject = new JSONObject(str);
                            try {
                                HashMap map = new HashMap();
                                try {
                                    Iterator<String> itKeys = jSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        if (next != null) {
                                            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                                            C24750yX.A0C(jSONObject2);
                                            map.put(next, AbstractC38221l5.A00(jSONObject2));
                                        }
                                    }
                                } catch (JSONException unused) {
                                    map.clear();
                                }
                                HashMap map2 = c38191l2.A02;
                                synchronized (map2) {
                                    try {
                                        Iterator it = map.entrySet().iterator();
                                        while (it.hasNext()) {
                                            String str2 = (String) ((Map.Entry) it.next()).getKey();
                                            HashMap mapA0w = (HashMap) map.get(str2);
                                            if (mapA0w == null) {
                                                mapA0w = AnonymousClass001.A0w();
                                            }
                                            Object map3 = (Map) map2.get(str2);
                                            if (map3 == null) {
                                                map3 = new HashMap();
                                            }
                                            mapA0w.putAll(map3);
                                            map2.put(str2, mapA0w);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                atomicBoolean.set(true);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                C0GM.A00(bufferedInputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (IOException | JSONException unused2) {
                    }
                    atomicBoolean.set(true);
                } catch (Throwable th5) {
                }
            }
        }
    }

    public static final void A01(C38191l2 c38191l2) {
        if (c38191l2.A04.getAndSet(true)) {
            return;
        }
        c38191l2.A06.schedule(c38191l2.A05, 10L, TimeUnit.SECONDS);
    }

    @Override // p000X.InterfaceC76623fe
    public Object AWN(String str, String str2) {
        Object obj;
        A00(this);
        HashMap map = this.A02;
        synchronized (map) {
            Map map2 = (Map) map.get(str);
            obj = map2 != null ? map2.get(str2) : null;
        }
        return obj;
    }

    @Override // p000X.InterfaceC76623fe
    public HashMap AYZ() {
        A00(this);
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap map = this.A02;
        synchronized (map) {
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                mapA0w.put(AnonymousClass001.A0j(entryA13), new HashMap((Map) entryA13.getValue()));
            }
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC76623fe
    public void Co2(String str) {
        A00(this);
        HashMap map = this.A02;
        synchronized (map) {
            map.remove(str);
            this.A00 = true;
        }
        A01(this);
    }

    @Override // p000X.InterfaceC76623fe
    public void Cvs(Object obj, String str, String str2) {
        C24750yX.A0G(obj, 2);
        HashMap map = this.A02;
        synchronized (map) {
            Map mapA0w = (Map) map.get(str);
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
            }
            mapA0w.put(str2, obj);
            map.put(str, mapA0w);
            this.A00 = true;
        }
        A01(this);
    }

    @Override // p000X.InterfaceC76623fe
    public void Cw4(String str, JSONObject jSONObject) {
        HashMap mapA00 = AbstractC38221l5.A00(jSONObject);
        if (mapA00.isEmpty()) {
            return;
        }
        HashMap map = this.A02;
        synchronized (map) {
            Map map2 = (Map) map.get(str);
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.putAll(mapA00);
            map.put(str, map2);
            this.A00 = true;
        }
        A01(this);
    }
}
