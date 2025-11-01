package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ITr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38650ITr extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("NTFDSToggleButtonComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38650ITr() {
        super("NTFDSToggleButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        AbstractC93764aE.A13(c41681s6, l02, c118825ig);
        return JCM.A00(c41681s6, l02, c118825ig).A0T(A02);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
