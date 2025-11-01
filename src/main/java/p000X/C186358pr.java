package p000X;

import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.8pr */
/* loaded from: classes5.dex */
public final class C186358pr extends C0JW {

    /* renamed from: $t */
    public final int f415$t = 0;
    public Object A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public C186358pr(MigComposerColorTheme migComposerColorTheme, C142566lf c142566lf, Capabilities capabilities, C130886Ds c130886Ds, C60X c60x, int i) {
        C142566lf c142566lf2 = c142566lf;
        Capabilities capabilities2 = capabilities;
        C130886Ds c130886Ds2 = c130886Ds;
        c130886Ds2 = (i & 4) != 0 ? null : c130886Ds2;
        this(new C186398pv((List) null, 3), migComposerColorTheme, (i & 16) != 0 ? InterfaceC187508ru.A00 : c142566lf2, (i & 8) != 0 ? null : capabilities2, c130886Ds2, new C74F(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, C17700kr.A00, 0), c60x);
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (this.f415$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186358pr)) {
                return false;
            }
            C186358pr c186358pr = (C186358pr) obj;
            if (c186358pr.f415$t != 1 || !C24750yX.areEqual(this.A01, c186358pr.A01) || !C24750yX.areEqual(this.A05, c186358pr.A05) || !C24750yX.areEqual(this.A06, c186358pr.A06) || !C24750yX.areEqual(this.A04, c186358pr.A04) || !C24750yX.areEqual(this.A00, c186358pr.A00) || !C24750yX.areEqual(this.A03, c186358pr.A03)) {
                return false;
            }
            obj2 = this.A02;
            obj3 = c186358pr.A02;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186358pr)) {
                return false;
            }
            C186358pr c186358pr2 = (C186358pr) obj;
            if (c186358pr2.f415$t != 0 || !C24750yX.areEqual(this.A06, c186358pr2.A06) || !C24750yX.areEqual(this.A05, c186358pr2.A05) || !C24750yX.areEqual(this.A02, c186358pr2.A02) || !C24750yX.areEqual(this.A03, c186358pr2.A03) || !C24750yX.areEqual(this.A04, c186358pr2.A04) || !C24750yX.areEqual(this.A01, c186358pr2.A01)) {
                return false;
            }
            obj2 = this.A00;
            obj3 = c186358pr2.A00;
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA03;
        Object obj;
        if (this.f415$t != 0) {
            iA03 = AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A00, (((((C18N.A06(this.A01) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AbstractC93734aB.A02(this.A04)) * 31));
            obj = this.A02;
        } else {
            iA03 = AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A05, C18N.A06(this.A06))))));
            obj = this.A00;
        }
        return C18N.A07(obj, iA03);
    }

    public String toString() {
        if (this.f415$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TitleBarProfileImageDynamicState(translationY=");
        sbA0k.append(this.A06);
        sbA0k.append(", translationX=");
        sbA0k.append(this.A05);
        sbA0k.append(", scaleX=");
        sbA0k.append(this.A02);
        sbA0k.append(", scaleY=");
        sbA0k.append(this.A03);
        sbA0k.append(", shadowElevation=");
        sbA0k.append(this.A04);
        sbA0k.append(", viewOutlineProvider=");
        sbA0k.append(this.A01);
        sbA0k.append(", badgeAlpha=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C186358pr(C45441zC c45441zC, C45441zC c45441zC2, C45441zC c45441zC3, C45441zC c45441zC4, C45441zC c45441zC5, C45441zC c45441zC6, C138056dN c138056dN) {
        this.A06 = c45441zC;
        this.A05 = c45441zC2;
        this.A02 = c45441zC3;
        this.A03 = c45441zC4;
        this.A04 = c45441zC5;
        this.A01 = c138056dN;
        this.A00 = c45441zC6;
    }

    @NeverInline
    public C186358pr(C186398pv c186398pv, MigComposerColorTheme migComposerColorTheme, C142566lf c142566lf, Capabilities capabilities, C130886Ds c130886Ds, C74F c74f, C60X c60x) {
        C24750yX.A0G(c60x, 1);
        C24750yX.A0G(c142566lf, 5);
        this.A01 = c60x;
        this.A05 = migComposerColorTheme;
        this.A06 = c130886Ds;
        this.A04 = capabilities;
        this.A00 = c142566lf;
        this.A03 = c186398pv;
        this.A02 = c74f;
    }
}
