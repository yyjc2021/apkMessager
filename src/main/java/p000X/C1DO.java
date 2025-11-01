package p000X;

import com.facebook.mobileconfig.factory.MobileConfigValueSource;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1DO */
/* loaded from: classes2.dex */
public final class C1DO extends AbstractC62132rj implements Cloneable {
    public static final C1DO A07;
    public static final C1DO A08;
    public static final C1DO A09 = new C1DO();
    public static final C1DO A0A;
    public C24M A03 = null;
    public boolean A05 = false;
    public boolean A06 = false;
    public C1B8 A04 = C1B8.A01;
    public long A01 = 0;
    public long A02 = 0;
    public long A00 = 0;

    static {
        C1DO c1doA01 = A01(new C1DO());
        c1doA01.A05 = true;
        A07 = c1doA01;
        C1DO c1doA012 = A01(new C1DO());
        ((AbstractC62132rj) c1doA012).A00 = true;
        A0A = c1doA012;
        C1DO c1doA013 = A01(new C1DO());
        c1doA013.A05 = true;
        C1DO c1doA014 = A01(c1doA013);
        ((AbstractC62132rj) c1doA014).A00 = true;
        A08 = c1doA014;
    }

    public static C1DO A00() {
        return new C1DO();
    }

    public static C1DO A01(C1DO c1do) {
        if (c1do != A09 && c1do != A07 && c1do != A0A) {
            return c1do;
        }
        try {
            return (C1DO) c1do.clone();
        } catch (CloneNotSupportedException unused) {
            throw AnonymousClass001.A0T("");
        }
    }

    public C1DO A02() {
        C1DO c1doA01 = A01(this);
        c1doA01.A05 = true;
        return c1doA01;
    }

    @NeverInline
    public void A03(MobileConfigValueSource mobileConfigValueSource) {
        this.A04 = new C1B8(mobileConfigValueSource);
    }
}
