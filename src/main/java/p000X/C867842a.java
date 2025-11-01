package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;

/* renamed from: X.42a */
/* loaded from: classes3.dex */
public final class C867842a {
    public final int A00;
    public final C864740u A01;
    public final ImmutableList A02;
    public final Object A03;
    public final C30631Ou A04;

    @NeverInline
    public C867842a(C864740u c864740u, C30631Ou c30631Ou, Object obj, List list, int i, long j, long j2) {
        this.A01 = c864740u;
        this.A00 = i;
        this.A03 = obj;
        this.A04 = c30631Ou;
        this.A02 = ImmutableList.copyOf((Collection) list);
    }

    public AbstractC78133k5 A00() {
        Object obj = this.A03;
        boolean z = obj instanceof AbstractC78133k5;
        if (z) {
            return (AbstractC78133k5) obj;
        }
        Preconditions.checkState(z, "No response json parser.");
        throw C0RU.createAndThrow();
    }

    public AbstractC38141kx A01() {
        Object obj = this.A03;
        boolean z = obj instanceof AbstractC38141kx;
        if (z) {
            A03();
            return (AbstractC38141kx) obj;
        }
        Preconditions.checkState(z, "No response json node.");
        throw C0RU.createAndThrow();
    }

    public String A02() {
        Object obj = this.A03;
        Preconditions.checkState(obj instanceof String, "No response body.");
        A03();
        return (String) obj;
    }

    public void A03() {
        Object obj = this.A03;
        if (obj instanceof String) {
            this.A04.A07((String) obj);
            return;
        }
        if (obj instanceof AbstractC38141kx) {
            C30631Ou c30631Ou = this.A04;
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) obj;
            if (abstractC38141kx != null) {
                try {
                    C30631Ou.A03(c30631Ou, abstractC38141kx);
                } catch (AbstractC79203mA unused) {
                }
            }
        }
    }

    public C867842a(C864740u c864740u, C30631Ou c30631Ou, Object obj, List list, int i) {
        this.A01 = c864740u;
        this.A00 = i;
        this.A03 = obj;
        this.A04 = c30631Ou;
        this.A02 = ImmutableList.copyOf((Collection) list);
    }
}
