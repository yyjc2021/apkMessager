package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.121, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass121 implements AnonymousClass120 {
    public final String A00;
    public final HashMap A01 = AnonymousClass001.A0w();

    public synchronized Object A01(InterfaceC256211y interfaceC256211y) {
        HashMap map;
        try {
            map = this.A01;
            if (!map.containsKey(interfaceC256211y)) {
                map.put(interfaceC256211y, interfaceC256211y.BMp().newInstance());
            }
        } catch (Exception e) {
            throw new RuntimeException(String.format("Incorrect usage for %s type %s", interfaceC256211y.Av1(), interfaceC256211y.BMp()), e);
        }
        return map.get(interfaceC256211y);
    }

    public synchronized JSONObject A02(boolean z) {
        JSONObject jSONObjectA15;
        jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA10 = AnonymousClass001.A10(this.A01);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            jSONObjectA15.putOpt(((InterfaceC256211y) entryA13.getKey()).Av1(), entryA13.getValue());
        }
        return jSONObjectA15;
    }

    public synchronized void A03(InterfaceC256211y interfaceC256211y, Object obj) {
        this.A01.put(interfaceC256211y, obj);
    }

    public String toString() {
        try {
            return A02(false).toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public AnonymousClass121(String str) {
        this.A00 = str;
    }

    public static void A00(InterfaceC256211y interfaceC256211y, AnonymousClass121 anonymousClass121) {
        ((AtomicLong) anonymousClass121.A01(interfaceC256211y)).incrementAndGet();
    }
}
