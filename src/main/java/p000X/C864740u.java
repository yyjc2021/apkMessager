package p000X;

import android.net.Uri;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.40u */
/* loaded from: classes3.dex */
public final class C864740u {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final long A06;
    public final C06T A07;
    public final C30261Mx A08;
    public final C92224Sv A09;
    public final EnumC61472qa A0A;
    public final ImmutableList A0B;
    public final ImmutableList A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Object A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final List A0Y;

    /* JADX WARN: Removed duplicated region for block: B:52:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C864740u(C864640t c864640t) {
        String str = c864640t.A0D;
        if (str != null) {
            String str2 = c864640t.A0E;
            if (str2 != null) {
                String str3 = c864640t.A0F;
                if (str3 != null) {
                    List list = c864640t.A0J;
                    if (list == null) {
                        boolean z = c864640t.A01 != null;
                        if (z) {
                            boolean z2 = list == null || c864640t.A01 == null;
                            if (z2) {
                                this.A0H = str;
                                this.A0L = str2;
                                this.A0M = str3;
                                this.A0N = c864640t.A0G;
                                this.A0B = c864640t.A05;
                                this.A08 = C864640t.A00(c864640t);
                                List list2 = c864640t.A0J;
                                String str4 = null;
                                this.A0C = list2 != null ? ImmutableList.copyOf((Collection) list2) : null;
                                this.A07 = c864640t.A01;
                                this.A0D = c864640t.A06;
                                this.A0Y = c864640t.A0I;
                                this.A0G = c864640t.A09;
                                this.A0U = c864640t.A0T;
                                this.A0Q = c864640t.A0N;
                                this.A0X = c864640t.A0Y;
                                this.A0V = c864640t.A0U;
                                this.A0W = c864640t.A0X;
                                this.A0R = c864640t.A0O;
                                this.A0S = c864640t.A0P;
                                this.A00 = c864640t.A0L;
                                this.A05 = c864640t.A0Q;
                                this.A0P = c864640t.A0M;
                                this.A0E = c864640t.A07;
                                Integer num = c864640t.A08;
                                if (num != null) {
                                    this.A0F = num;
                                    this.A09 = c864640t.A03;
                                    boolean z3 = c864640t.A0R;
                                    this.A0T = z3;
                                    if (z3) {
                                        str4 = c864640t.A0H;
                                        Preconditions.checkNotNull(str4);
                                    }
                                    this.A0O = str4;
                                    this.A06 = c864640t.A00;
                                    this.A0A = c864640t.A04;
                                    this.A04 = c864640t.A0W;
                                    this.A03 = c864640t.A0V;
                                    this.A0K = c864640t.A0C;
                                    this.A01 = c864640t.A0K;
                                    this.A02 = c864640t.A0S;
                                    this.A0I = c864640t.A0A;
                                    this.A0J = c864640t.A0B;
                                    return;
                                }
                                Preconditions.checkNotNull(num);
                            } else {
                                Preconditions.checkArgument(z2, "Conflict detected: both setParameters and setPoolableParameters used");
                            }
                        } else {
                            Preconditions.checkArgument(z, "Either setParameters or setPoolableParameters must be used");
                        }
                    }
                } else {
                    Preconditions.checkNotNull(str3);
                }
            } else {
                Preconditions.checkNotNull(str2);
            }
        } else {
            Preconditions.checkNotNull(str);
        }
        throw C0RU.createAndThrow();
    }

    public List A00() {
        List list = this.A0Y;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    @Deprecated
    public C864740u(RequestPriority requestPriority, Integer num, String str, String str2, String str3, List list) {
        this.A0H = str;
        this.A0L = str2;
        this.A0M = str3;
        this.A0N = null;
        this.A0B = null;
        this.A08 = C1NK.A00(requestPriority, str);
        this.A0C = ImmutableList.copyOf((Collection) list);
        this.A07 = null;
        this.A0D = num;
        this.A0Y = ImmutableList.m410of();
        this.A0G = null;
        this.A0U = false;
        this.A0Q = false;
        this.A0X = false;
        this.A0T = false;
        this.A0V = false;
        this.A0W = false;
        this.A0R = false;
        this.A0S = false;
        this.A00 = false;
        this.A05 = false;
        this.A0P = true;
        this.A0E = C0RG.A00;
        this.A0F = C864640t.A0a;
        this.A09 = null;
        this.A0O = null;
        this.A06 = 0L;
        this.A0A = EnumC61472qa.A0D;
        this.A04 = false;
        this.A03 = false;
        this.A01 = true;
        this.A0I = null;
        this.A0J = null;
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.encodedAuthority("rupload.facebook.com");
        this.A0K = builder.toString();
    }

    @Deprecated
    public C864740u(Integer num, String str, String str2, String str3, List list) {
        this(null, num, str, str2, str3, list);
    }
}
