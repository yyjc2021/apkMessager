package p000X;

import com.facebook.common.dextricks.DalvikConstants;
import java.util.List;

/* renamed from: X.27M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C27M implements C4JP, C4BZ {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public C27O A0K;
    public C27O A0L;
    public C27O A0M;
    public C27O A0N;
    public C27O A0O;
    public C27O A0P;
    public C2GQ A0Q;
    public C28u A0R;
    public EnumC681138n A0S;
    public C2GD A0T;
    public Boolean A0U;
    public Boolean A0V;
    public List A0W;
    public boolean A0X;
    public boolean A0Y;

    @Override // p000X.C4JP
    public void CgP(AnonymousClass277 anonymousClass277, int i) {
        this.A0I |= DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
        C27O c27o = this.A0N;
        if (c27o == null) {
            c27o = new C27O();
        }
        c27o.A02(anonymousClass277, i);
        this.A0N = c27o;
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C27M c27m = (C27M) obj;
        return equals(c27m) || (c27m != null && this.A0I == c27m.A0I && this.A0J == c27m.A0J && Float.compare(c27m.A0A, this.A0A) == 0 && this.A0H == c27m.A0H && Float.compare(c27m.A09, this.A09) == 0 && this.A0F == c27m.A0F && Float.compare(c27m.A07, this.A07) == 0 && this.A0D == c27m.A0D && Float.compare(c27m.A05, this.A05) == 0 && this.A0G == c27m.A0G && Float.compare(c27m.A08, this.A08) == 0 && this.A0E == c27m.A0E && Float.compare(c27m.A06, this.A06) == 0 && Float.compare(c27m.A01, this.A01) == 0 && Float.compare(c27m.A03, this.A03) == 0 && Float.compare(c27m.A04, this.A04) == 0 && this.A0B == c27m.A0B && Float.compare(c27m.A02, this.A02) == 0 && Float.compare(c27m.A00, this.A00) == 0 && this.A0X == c27m.A0X && this.A0Y == c27m.A0Y && C24750yX.areEqual(this.A0Q, c27m.A0Q) && this.A0R == c27m.A0R && this.A0T == c27m.A0T && C2HV.A01(this.A0P, c27m.A0P) && C2HV.A01(this.A0L, c27m.A0L) && C2HV.A01(this.A0K, c27m.A0K) && C2HV.A01(this.A0N, c27m.A0N) && C2HV.A01(this.A0M, c27m.A0M) && C2HV.A01(this.A0O, c27m.A0O) && C24750yX.areEqual(this.A0W, c27m.A0W) && C24750yX.areEqual(this.A0S, c27m.A0S) && C24750yX.areEqual(Integer.valueOf(this.A0C), Integer.valueOf(c27m.A0C)));
    }
}
