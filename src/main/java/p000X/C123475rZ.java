package p000X;

import android.graphics.drawable.Drawable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.5rZ */
/* loaded from: classes4.dex */
public final class C123475rZ extends AbstractC64232va {
    public final C49892Hq A00 = new C49892Hq();
    public final AnonymousClass488 A01;

    public C123475rZ(C49892Hq c49892Hq, AnonymousClass488 anonymousClass488) {
        A00(c49892Hq, this);
        this.A01 = anonymousClass488;
    }

    public static void A00(C49892Hq c49892Hq, C123475rZ c123475rZ) {
        C49892Hq c49892Hq2 = c123475rZ.A00;
        int i = 0;
        while (true) {
            Object[] objArr = c49892Hq2.A01;
            if (i >= 5) {
                break;
            }
            objArr[i] = null;
            i++;
        }
        c49892Hq2.A00 = (short) 0;
        if (c49892Hq != null) {
            short s = c49892Hq.A00;
            for (int i2 = 0; i2 < s; i2++) {
                c49892Hq2.A03(c49892Hq.A01(i2), new WeakReference(c49892Hq.A01[c49892Hq.A01(i2)]));
            }
        }
    }

    public static void A01(C123475rZ c123475rZ, float f) {
        Object obj;
        C49892Hq c49892Hq = c123475rZ.A00;
        short s = c49892Hq.A00;
        for (int i = 0; i < s; i++) {
            Reference reference = (Reference) c49892Hq.A01[c49892Hq.A01(i)];
            if (reference != null && (obj = reference.get()) != null) {
                if ((obj instanceof Drawable) && ((Drawable) obj).getCallback() == null) {
                    reference.clear();
                } else {
                    c123475rZ.A01.Cvl(obj, f);
                }
            }
        }
    }

    @Override // p000X.AbstractC64232va
    public float A03(long j) {
        Object obj;
        Map map = this.A03;
        if (map != null && map.size() > 1) {
            throw AnonymousClass001.A0T("Trying to check for single input of node with multiple inputs!");
        }
        Map map2 = this.A03;
        boolean zContainsKey = map2 == null ? false : map2.containsKey("default_input");
        Reference reference = (Reference) this.A00.A02();
        if (reference != null && (obj = reference.get()) != null) {
            if (!(obj instanceof Drawable) || ((Drawable) obj).getCallback() != null) {
                if (!zContainsKey) {
                    return this.A01.AVv(obj);
                }
                Map map3 = this.A03;
                if (map3 != null && map3.size() > 1) {
                    throw AnonymousClass001.A0T("Trying to get single input of node with multiple inputs!");
                }
                float f = A02("default_input").A00;
                A01(this, f);
                return f;
            }
            reference.clear();
        }
        if (!zContainsKey) {
            return super.A00;
        }
        Map map4 = this.A03;
        if (map4 == null || map4.size() <= 1) {
            return A02("default_input").A00;
        }
        throw AnonymousClass001.A0T("Trying to get single input of node with multiple inputs!");
    }
}
