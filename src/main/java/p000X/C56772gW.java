package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2gW */
/* loaded from: classes2.dex */
public final class C56772gW {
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
    public int A0P;
    public int A0Q;
    public int A0R;
    public long A0S;
    public long A0T;
    public Uri A0U;
    public Uri A0V;
    public Uri A0W;
    public Uri A0X;
    public Uri A0Y;
    public Uri A0Z;
    public ImmutableList A0a;
    public ImmutableList A0b;
    public ImmutableList A0c;
    public ImmutableList A0d;
    public ImmutableList A0e;
    public String A0f;
    public String A0g;
    public String A0h;
    public String A0i;
    public String A0j;
    public String A0k;
    public String A0l;
    public Set A0m;
    public boolean A0n;
    public boolean A0o;

    public C56772gW(InterfaceC56752gU interfaceC56752gU) {
        this.A0m = new HashSet();
        C2N6.A06(interfaceC56752gU);
        if (interfaceC56752gU instanceof ThreadThemeInfo) {
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) interfaceC56752gU;
            this.A0f = threadThemeInfo.A0f;
            this.A0U = threadThemeInfo.A0U;
            this.A0V = threadThemeInfo.A0V;
            this.A0g = threadThemeInfo.A0g;
            this.A0a = threadThemeInfo.A0a;
            this.A00 = threadThemeInfo.A00;
            this.A01 = threadThemeInfo.A01;
            this.A02 = threadThemeInfo.A02;
            this.A03 = threadThemeInfo.A03;
            this.A04 = threadThemeInfo.A04;
            this.A05 = threadThemeInfo.A05;
            this.A06 = threadThemeInfo.A06;
            this.A07 = threadThemeInfo.A07;
            this.A0h = threadThemeInfo.A0h;
            this.A08 = threadThemeInfo.A08;
            this.A0i = threadThemeInfo.A0i;
            this.A0b = threadThemeInfo.A0b;
            this.A0c = threadThemeInfo.A0c;
            this.A09 = threadThemeInfo.A09;
            this.A0A = threadThemeInfo.A0A;
            this.A0B = threadThemeInfo.A0B;
            this.A0d = threadThemeInfo.A0d;
            this.A0C = threadThemeInfo.A0C;
            this.A0D = threadThemeInfo.A0D;
            this.A0E = threadThemeInfo.A0E;
            this.A0n = threadThemeInfo.A0n;
            this.A0o = threadThemeInfo.A0o;
            this.A0W = threadThemeInfo.A0W;
            this.A0X = threadThemeInfo.A0X;
            this.A0F = threadThemeInfo.A0F;
            this.A0G = threadThemeInfo.A0G;
            this.A0H = threadThemeInfo.A0H;
            this.A0I = threadThemeInfo.A0I;
            this.A0J = threadThemeInfo.A0J;
            this.A0S = threadThemeInfo.A0S;
            this.A0Y = threadThemeInfo.A0Y;
            this.A0K = threadThemeInfo.A0K;
            this.A0e = threadThemeInfo.A0e;
            this.A0L = threadThemeInfo.A0L;
            this.A0Z = threadThemeInfo.A0Z;
            this.A0M = threadThemeInfo.A0M;
            this.A0T = threadThemeInfo.A0T;
            this.A0j = threadThemeInfo.A0j;
            this.A0N = threadThemeInfo.A0N;
            this.A0O = threadThemeInfo.A0O;
            this.A0P = threadThemeInfo.A0P;
            this.A0Q = threadThemeInfo.A0Q;
            this.A0k = threadThemeInfo.A0k;
            this.A0l = threadThemeInfo.A0l;
            this.A0R = threadThemeInfo.A0R;
            this.A0m = new HashSet(threadThemeInfo.A0m);
            return;
        }
        ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) interfaceC56752gU;
        String str = threadThemeInfo2.A0f;
        this.A0f = str;
        if (str == null) {
            C2N6.A07(str, "accessibilityLabel");
            throw C0RU.createAndThrow();
        }
        this.A0U = threadThemeInfo2.A0U;
        this.A0V = threadThemeInfo2.A0V;
        A05(interfaceC56752gU.AZN());
        A01(threadThemeInfo2.A0a);
        this.A00 = threadThemeInfo2.A00;
        this.A01 = threadThemeInfo2.A01;
        this.A02 = threadThemeInfo2.A02;
        this.A03 = threadThemeInfo2.A03;
        this.A04 = threadThemeInfo2.A04;
        this.A05 = threadThemeInfo2.A05;
        this.A06 = threadThemeInfo2.A06;
        this.A07 = threadThemeInfo2.A07;
        this.A0h = threadThemeInfo2.A0h;
        this.A08 = threadThemeInfo2.A08;
        this.A0i = threadThemeInfo2.A0i;
        A02(threadThemeInfo2.A0b);
        A03(threadThemeInfo2.A0c);
        this.A09 = threadThemeInfo2.A09;
        this.A0A = threadThemeInfo2.A0A;
        this.A0B = threadThemeInfo2.A0B;
        A04(threadThemeInfo2.A0d);
        this.A0C = threadThemeInfo2.A0C;
        this.A0D = threadThemeInfo2.A0D;
        this.A0E = threadThemeInfo2.A0E;
        this.A0n = threadThemeInfo2.A0n;
        this.A0o = threadThemeInfo2.A0o;
        this.A0W = threadThemeInfo2.A0W;
        this.A0X = threadThemeInfo2.A0X;
        this.A0F = threadThemeInfo2.A0F;
        this.A0G = threadThemeInfo2.A0G;
        this.A0H = threadThemeInfo2.A0H;
        this.A0I = threadThemeInfo2.A0I;
        this.A0J = threadThemeInfo2.A0J;
        this.A0S = threadThemeInfo2.A0S;
        this.A0Y = threadThemeInfo2.A0Y;
        this.A0K = threadThemeInfo2.A0K;
        ImmutableList immutableList = threadThemeInfo2.A0e;
        this.A0e = immutableList;
        C2N6.A07(immutableList, "reactionAssets");
        this.A0L = threadThemeInfo2.A0L;
        this.A0Z = threadThemeInfo2.A0Z;
        this.A0M = threadThemeInfo2.A0M;
        this.A0T = threadThemeInfo2.A0T;
        A06(interfaceC56752gU.BJH());
        this.A0N = threadThemeInfo2.A0N;
        this.A0O = threadThemeInfo2.A0O;
        this.A0P = threadThemeInfo2.A0P;
        this.A0Q = threadThemeInfo2.A0Q;
        A07(interfaceC56752gU.BLV());
        this.A0l = threadThemeInfo2.A0l;
        this.A0R = threadThemeInfo2.A0R;
    }

    public static void A00(C56772gW c56772gW, String str) {
        if (c56772gW.A0m.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c56772gW.A0m);
        c56772gW.A0m = hashSet;
        hashSet.add(str);
    }

    @NeverInline
    public void A01(ImmutableList immutableList) {
        this.A0a = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "backgroundGradientColors");
        throw C0RU.createAndThrow();
    }

    public void A02(ImmutableList immutableList) {
        this.A0b = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "gradientColors");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public void A03(ImmutableList immutableList) {
        this.A0c = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "hashProviders");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public void A04(ImmutableList immutableList) {
        this.A0d = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "inboundMessageGradientColors");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public void A05(String str) {
        this.A0g = str;
        if (str != null) {
            A00(this, "appColorMode");
        } else {
            C2N6.A07(str, "appColorMode");
            throw C0RU.createAndThrow();
        }
    }

    @NeverInline
    public void A06(String str) {
        this.A0j = str;
        C2N6.A07(str, "threadViewMode");
        A00(this, "threadViewMode");
    }

    @NeverInline
    public void A07(String str) {
        this.A0k = str;
        if (str != null) {
            A00(this, "type");
        } else {
            C2N6.A07(str, "type");
            throw C0RU.createAndThrow();
        }
    }

    public C56772gW() {
        this.A0m = new HashSet();
        this.A0f = "";
        this.A0a = ImmutableList.m410of();
        this.A0b = ImmutableList.m410of();
        this.A0c = ImmutableList.m410of();
        this.A0d = ImmutableList.m410of();
        this.A0S = -1L;
        this.A0e = ImmutableList.m410of();
        this.A0T = -1L;
    }
}
