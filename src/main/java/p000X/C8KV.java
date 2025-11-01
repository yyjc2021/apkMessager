package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.8KV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8KV {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public Point A0C;
    public Rect A0D;
    public EnumC34131dQ A0E;
    public AbstractC198729aC A0F;
    public C53062Yh A0G;
    public Integer A0H;
    public String A0I;
    public String A0J;
    public Set A0K = new HashSet();
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;

    public static void A00(C8KV c8kv, String str) {
        if (c8kv.A0K.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c8kv.A0K);
        c8kv.A0K = hashSet;
        hashSet.add(str);
    }
}
