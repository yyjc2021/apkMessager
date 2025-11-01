package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.1yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45011yM extends AbstractC874845h {

    @Comparable(type = 15)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC874845h A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C45011yM() {
        super("MigColorSchemeWrapperSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45111yW A0P(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(migColorScheme, 1);
        c45111yWA00.A03(MigColorScheme.class, migColorScheme);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        AbstractC874845h abstractC874845h = this.A00;
        C24750yX.A0G(abstractC874845h, 1);
        C45131yY c45131yY = new C45131yY();
        c45131yY.A01(abstractC874845h);
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C45011yM c45011yM = (C45011yM) super.A0k(z);
        AbstractC874845h abstractC874845h = c45011yM.A00;
        c45011yM.A00 = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
        return c45011yM;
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
                C45011yM c45011yM = (C45011yM) abstractC874845h;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c45011yM.A01;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                AbstractC874845h abstractC874845h2 = this.A00;
                AbstractC874845h abstractC874845h3 = c45011yM.A00;
                if (abstractC874845h2 != null) {
                    if (!abstractC874845h2.A0m(abstractC874845h3, abstractC874845h2.A0B)) {
                        return false;
                    }
                } else if (abstractC874845h3 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
