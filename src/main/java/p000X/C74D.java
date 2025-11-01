package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.74D */
/* loaded from: classes4.dex */
public final class C74D {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public InterfaceC22035AeX A07;
    public InterfaceC162937jd A08;
    public InterfaceC1519178w A09;
    public HeterogeneousMap A0A;
    public CharSequence A0B;
    public CharSequence A0C;
    public Integer A0D;
    public Long A0E;
    public Long A0F;
    public Long A0G;
    public Long A0H;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public Set A0W = new HashSet();
    public String A0I = "";
    public String A0J = "";
    public String A0K = "";
    public String A0L = "";
    public String A0M = "";
    public String A0N = "";

    @NeverInline
    public C74D() {
    }

    public static void A00(C74D c74d, String str) {
        if (c74d.A0W.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c74d.A0W);
        c74d.A0W = hashSet;
        hashSet.add(str);
    }

    @NeverInline
    public void A01(HeterogeneousMap heterogeneousMap) {
        this.A0A = heterogeneousMap;
        C2N6.A07(heterogeneousMap, "metadata");
        A00(this, "metadata");
    }

    @NeverInline
    public void A02(CharSequence charSequence) {
        this.A0C = charSequence;
        A00(this, "title");
    }

    @NeverInline
    public void A03(String str) {
        this.A0I = str;
        C2N6.A07(str, "cta1Title");
    }

    @NeverInline
    public void A04(String str) {
        this.A0J = str;
        C2N6.A07(str, "cta1Type");
    }

    @NeverInline
    public void A05(String str) {
        this.A0K = str;
        C2N6.A07(str, "cta2Title");
    }

    @NeverInline
    public void A06(String str) {
        this.A0L = str;
        C2N6.A07(str, "cta2Type");
    }
}
