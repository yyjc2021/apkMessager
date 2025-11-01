package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.9wt */
/* loaded from: classes5.dex */
public final class C209149wt {
    public FOS A00;
    public EnumC32517FNt A01;
    public FOQ A02;
    public FOP A03;
    public String A04;
    public String A05;
    public Set A06 = AnonymousClass001.A0x();

    @NeverInline
    public C209149wt() {
    }

    @NeverInline
    public void A00(EnumC32517FNt enumC32517FNt) {
        this.A01 = enumC32517FNt;
        if (this.A06.contains("creationVersion")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A06);
        this.A06 = hashSetA0y;
        hashSetA0y.add("creationVersion");
    }
}
