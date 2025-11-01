package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Collections;

/* renamed from: X.2to */
/* loaded from: classes2.dex */
public abstract class AbstractC63372to implements InterfaceC76043eP, Serializable {
    public static final long serialVersionUID = 2;
    public final C38361lJ _base;
    public final long _mapperFeatures;
    public static final C38661ln A01 = C38661ln.A00;
    public static final C38801m1 A00 = C38801m1.A01;

    public AbstractC63372to(C38361lJ c38361lJ, AbstractC63372to abstractC63372to) {
        this._base = c38361lJ;
        this._mapperFeatures = abstractC63372to._mapperFeatures;
    }

    public abstract C38801m1 A00(Class cls);

    public abstract C38661ln A01(Class cls);

    public AbstractC72713Vx A02() {
        return (this._mapperFeatures & EnumC38841m5.A0S._mask) != 0 ? this._base._annotationIntrospector : AbstractC51878P7t.A00;
    }

    public abstract C4UN A03(Class cls);

    public abstract C78103k0 A04();

    public C38421lP A05(AbstractC38111ku abstractC38111ku) {
        C38421lP c38421lPA01 = C63352tm.A01(abstractC38111ku, this);
        return c38421lPA01 == null ? new C38421lP(abstractC38111ku, this, C83133tJ.A00(abstractC38111ku, this, this), Collections.emptyList()) : c38421lPA01;
    }

    public abstract C4BI A06(C38381lL c38381lL, Class cls);

    @NeverInline
    public final boolean A07() {
        return (this._mapperFeatures & EnumC38841m5.A0F._mask) != 0;
    }

    public final boolean A08() {
        return (this._mapperFeatures & EnumC38841m5.A0S._mask) != 0;
    }

    public final boolean A09(EnumC38841m5 enumC38841m5) {
        return (this._mapperFeatures & enumC38841m5._mask) != 0;
    }

    public AbstractC63372to(AbstractC63372to abstractC63372to, long j) {
        this._base = abstractC63372to._base;
        this._mapperFeatures = j;
    }

    public AbstractC63372to(C38361lJ c38361lJ, long j) {
        this._base = c38361lJ;
        this._mapperFeatures = j;
    }
}
