package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121045n7 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function0 A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Function1 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C08R A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C08R A04;

    public C121045n7() {
        super("CollectionGroupSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        C08R c08r = this.A03;
        if (c08r != null) {
            c08r.invoke(Boolean.valueOf(z), Boolean.valueOf(z2), Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        Function0 function0 = this.A00;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0d(C44101wk c44101wk) {
        Function0 function0 = this.A01;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        C08R c08r = this.A04;
        if (c08r != null) {
            c08r.invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        Function1 function1 = this.A02;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(function1, 1);
        C45141yZ c45141yZ = ((C45131yY) function1.invoke(c44101wk)).A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C121045n7 c121045n7 = (C121045n7) abstractC874845h;
                Function1 function1 = this.A02;
                Function1 function12 = c121045n7.A02;
                if (function1 == null) {
                    if (function12 != null) {
                        return false;
                    }
                }
                Function0 function0 = this.A00;
                Function0 function02 = c121045n7.A00;
                if (function0 != null) {
                    if (!function0.equals(function02)) {
                        return false;
                    }
                } else if (function02 != null) {
                    return false;
                }
                C08R c08r = this.A03;
                C08R c08r2 = c121045n7.A03;
                if (c08r != null) {
                    if (!c08r.equals(c08r2)) {
                        return false;
                    }
                } else if (c08r2 != null) {
                    return false;
                }
                Function0 function03 = this.A01;
                Function0 function04 = c121045n7.A01;
                if (function03 != null) {
                    if (!function03.equals(function04)) {
                        return false;
                    }
                } else if (function04 != null) {
                    return false;
                }
                C08R c08r3 = this.A04;
                C08R c08r4 = c121045n7.A04;
                if (c08r3 != null) {
                    if (!c08r3.equals(c08r4)) {
                        return false;
                    }
                } else if (c08r4 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
