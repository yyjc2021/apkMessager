package p000X;

import androidx.media3.common.DrmInitData;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.6No */
/* loaded from: classes4.dex */
public final class C133136No {
    public float A00;
    public float A01;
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
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public long A0P;
    public C133286Oe A0Q;
    public DrmInitData A0R;
    public C6OY A0S;
    public Object A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public List A0a;
    public List A0b;
    public boolean A0c;
    public byte[] A0d;

    public C133136No(C132756Mc c132756Mc) {
        this.A0W = c132756Mc.A0Y;
        this.A0X = c132756Mc.A0Z;
        this.A0b = c132756Mc.A0d;
        this.A0Y = c132756Mc.A0a;
        this.A0K = c132756Mc.A0M;
        this.A0H = c132756Mc.A0J;
        this.A03 = c132756Mc.A04;
        this.A0G = c132756Mc.A0I;
        this.A0U = c132756Mc.A0W;
        this.A0S = c132756Mc.A0U;
        this.A0T = c132756Mc.A0V;
        this.A0V = c132756Mc.A0X;
        this.A0Z = c132756Mc.A0b;
        this.A0C = c132756Mc.A0E;
        this.A0D = c132756Mc.A0F;
        this.A0a = c132756Mc.A0c;
        this.A0R = c132756Mc.A0T;
        this.A0P = c132756Mc.A0R;
        this.A0c = c132756Mc.A0e;
        this.A0O = c132756Mc.A0Q;
        this.A0B = c132756Mc.A0D;
        this.A08 = c132756Mc.A0A;
        this.A07 = c132756Mc.A09;
        this.A00 = c132756Mc.A01;
        this.A0I = c132756Mc.A0K;
        this.A01 = c132756Mc.A02;
        this.A0d = c132756Mc.A0f;
        this.A0L = c132756Mc.A0N;
        this.A0Q = c132756Mc.A0S;
        this.A0E = c132756Mc.A0G;
        this.A04 = c132756Mc.A06;
        this.A0J = c132756Mc.A0L;
        this.A0F = c132756Mc.A0H;
        this.A09 = c132756Mc.A0B;
        this.A0A = c132756Mc.A0C;
        this.A02 = c132756Mc.A03;
        this.A06 = c132756Mc.A08;
        this.A0M = c132756Mc.A0O;
        this.A0N = c132756Mc.A0P;
        this.A05 = c132756Mc.A07;
    }

    public void A00(DrmInitData drmInitData) {
        this.A0R = drmInitData;
        if (AbstractC116625dy.A02(EnumC116615dx.A0k) || drmInitData == null || this.A05 != 0) {
            return;
        }
        this.A05 = 2;
    }

    public void A01(String str) {
        this.A0V = AbstractC116985ea.A03(str);
    }

    public void A02(String str) {
        this.A0Z = AbstractC116985ea.A03(str);
    }

    public C133136No() {
        this.A0b = ImmutableList.m410of();
        this.A03 = -1;
        this.A0G = -1;
        this.A0C = -1;
        this.A0D = -1;
        this.A0P = Long.MAX_VALUE;
        this.A0O = -1;
        this.A0B = -1;
        this.A08 = -1;
        this.A07 = -1;
        this.A00 = -1.0f;
        this.A01 = 1.0f;
        this.A0L = -1;
        this.A0E = -1;
        this.A04 = -1;
        this.A0J = -1;
        this.A0F = -1;
        this.A02 = -1;
        this.A06 = 1;
        this.A0M = -1;
        this.A0N = -1;
        this.A05 = 0;
    }
}
