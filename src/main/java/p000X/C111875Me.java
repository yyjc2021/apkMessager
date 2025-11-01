package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Me */
/* loaded from: classes4.dex */
public final class C111875Me {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public Rect A05;
    public AnonymousClass033 A06;
    public C0AF A07;
    public List A08;
    public List A09;
    public Map A0A;
    public Map A0B;
    public Map A0C;
    public final C111985Mp A0D = new Object() { // from class: X.5Mp
        public final Set A01 = new C0SN(0);
        public final Map A00 = new HashMap();
        public final Comparator A02 = new C187428rm(this, 1);
    };
    public final HashSet A0E = new HashSet();
    public int A04 = 0;

    @NeverInline
    public float A00() {
        return (long) (((this.A00 - this.A03) / this.A01) * 1000.0f);
    }

    public Map A01() {
        float fA00 = AbstractC111935Mk.A00();
        if (fA00 != this.A02) {
            Iterator itA12 = AnonymousClass001.A12(this.A0B);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Map map = this.A0B;
                Object key = entryA13.getKey();
                C7Z2 c7z2 = (C7Z2) entryA13.getValue();
                float f = this.A02 / fA00;
                int i = (int) (c7z2.A01 * f);
                int i2 = (int) (c7z2.A00 * f);
                String str = c7z2.A05;
                String str2 = c7z2.A04;
                String str3 = c7z2.A03;
                C7Z2 c7z22 = new C7Z2();
                c7z22.A01 = i;
                c7z22.A00 = i2;
                c7z22.A05 = str;
                c7z22.A04 = str2;
                c7z22.A03 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Bitmap bitmap = c7z2.A02;
                if (bitmap != null) {
                    AbstractC11090Sv.A00(bitmap);
                    c7z22.A02 = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                }
                map.put(key, c7z22);
            }
        }
        this.A02 = fA00;
        return this.A0B;
    }

    public void A02(String str) {
        QSc.A00(str);
        this.A0E.add(str);
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("LottieComposition:\n");
        Iterator it = this.A08.iterator();
        while (it.hasNext()) {
            sbA0o.append(((C5NA) it.next()).A00("\t"));
        }
        return sbA0o.toString();
    }
}
