package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.RzF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56263RzF {
    public byte A00;
    public byte A01;
    public float A04;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public float A0I;
    public float A0J;
    public int A0M;
    public C58926Tf8 A0Q;
    public C58927TfA A0R;
    public C58929TfC A0S;
    public C58929TfC A0T;
    public C58929TfC A0U;
    public C7Se A0V;
    public AbstractC56263RzF A0W;
    public C7JD A0X;
    public C7JD A0Y;
    public C7JD A0Z;
    public C7JD A0a;
    public C7JD A0b;
    public C7JD A0c;
    public C7JD A0d;
    public C158697cP A0e;
    public C158697cP A0f;
    public C158687cO A0g;
    public C158687cO A0h;
    public C7JE A0i;
    public C7JE A0j;
    public C7JE A0k;
    public C7JE A0l;
    public C7JE A0m;
    public C7JE A0n;
    public C7JE A0o;
    public C7JE A0p;
    public C7JE A0q;
    public Sf3 A0r;
    public String A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public float[] A0w;
    public AbstractC56263RzF[] A0x;
    public C7JE[] A0y;
    public String[] A0z;
    public int[] A10;
    public int A0N = -1;
    public int A0P = -1;
    public float A0E = 1.0f;
    public float A06 = 1.0f;
    public float A0H = -1.0f;
    public float A0F = -1.0f;
    public float A0G = -1.0f;
    public float A05 = -1.0f;
    public byte A03 = 0;
    public byte A02 = 0;
    public int A0O = -1;
    public int A0L = -1;
    public int A0K = -1;

    public void A02(Map map, Tf9[] tf9Arr) {
        AbstractC56263RzF abstractC56263RzF = this.A0W;
        if (abstractC56263RzF != null) {
            abstractC56263RzF.A02(map, tf9Arr);
        }
        AbstractC56263RzF[] abstractC56263RzFArr = this.A0x;
        if (abstractC56263RzFArr != null) {
            for (AbstractC56263RzF abstractC56263RzF2 : abstractC56263RzFArr) {
                abstractC56263RzF2.A02(map, tf9Arr);
            }
        }
        String[] strArr = this.A0z;
        if (strArr != null) {
            for (String str : strArr) {
                List listA0t = (List) map.get(str);
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    map.put(str, listA0t);
                }
                listA0t.add(this);
            }
        }
        if (tf9Arr != null) {
            for (Tf9 tf9 : tf9Arr) {
                for (int i = 0; i < tf9.A01.length; i++) {
                    if (this.A0M == tf9.A01[i]) {
                        tf9.A02[i] = this;
                    }
                }
            }
        }
    }
}
