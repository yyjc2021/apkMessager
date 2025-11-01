package p000X;

import android.content.Context;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4N1, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4N1 implements Cloneable {
    public Context A00;
    public boolean A01;
    public Map A02;
    public final String A03;

    public C4N1(String str) {
        this.A03 = str;
    }

    public static void A00(C4N1 c4n1, Map map, boolean z) {
        if (map != null) {
            if (c4n1.A02 == null) {
                c4n1.A02 = map;
                return;
            }
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (z && c4n1.A02.containsKey(strA0h)) {
                    throw C18O.A0X("key ", strA0h, " is already used");
                }
                Object obj = map.get(strA0h);
                if (obj != null) {
                    c4n1.A02.put(strA0h, obj);
                }
            }
        }
    }

    public Object A02(String str) {
        Context context;
        synchronized (this) {
            if (this.A01 || (context = this.A00) == null) {
                Map map = this.A02;
                return map != null ? map.get(str) : null;
            }
            Map mapA08 = A08(context);
            synchronized (this) {
                if (this.A01) {
                    Map map2 = this.A02;
                    if (map2 != null) {
                        obj = map2.get(str);
                    }
                } else {
                    this.A01 = true;
                    A00(this, mapA08, true);
                    Map map3 = this.A02;
                    if (map3 != null) {
                        obj = map3.get(str);
                    }
                }
            }
            return obj;
        }
    }

    public final String A03() {
        return AbstractC10760Rg.A0Y(getClass().getName(), A04(), ":");
    }

    public abstract long A04();

    public abstract Bundle A05();

    public abstract C4XT A06(C1279360w c1279360w);

    public abstract C4N1 A07(Context context, Bundle bundle);

    public Map A08(Context context) {
        return null;
    }

    public void A09(C4N1 c4n1) {
    }
}
