package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bz7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25593Bz7 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26078CQv A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35254Gon A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C25593Bz7() {
        super("BusinessProfileSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        C35254Gon c35254Gon = this.A03;
        C26078CQv c26078CQv = this.A01;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(c44101wk, 0);
        AbstractC22363AkO.A1U(fbUserSession, str, c35254Gon, c26078CQv);
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(migColorScheme, 5);
        C25606BzK c25606BzK = new C25606BzK();
        c25606BzK.A00 = fbUserSession;
        c25606BzK.A04 = str;
        c25606BzK.A01 = c26078CQv;
        c25606BzK.A03 = c35254Gon;
        c25606BzK.A02 = migColorScheme;
        c45131yYA0N.A01(c25606BzK);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C51762Ra c51762RaA05 = C2RZ.A05(c44101wk);
        c51762RaA05.A2P(0);
        c51762RaA05.A0T();
        c51762RaA05.A0a(12.0f);
        c51502PvA00.A05(c51762RaA05.A2N());
        c45131yYA0N.A00(c51502PvA00);
        C25633Bzl c25633Bzl = new C25633Bzl();
        c25633Bzl.A00 = fbUserSession;
        c25633Bzl.A04 = str;
        c25633Bzl.A01 = c26078CQv;
        c25633Bzl.A03 = c35254Gon;
        c25633Bzl.A02 = migColorScheme;
        return AbstractC22356AkH.A0O(c45131yYA0N, c25633Bzl);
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
                C25593Bz7 c25593Bz7 = (C25593Bz7) abstractC874845h;
                C26078CQv c26078CQv = this.A01;
                C26078CQv c26078CQv2 = c25593Bz7.A01;
                if (c26078CQv == null) {
                    if (c26078CQv2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25593Bz7.A02;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C35254Gon c35254Gon = this.A03;
                C35254Gon c35254Gon2 = c25593Bz7.A03;
                if (c35254Gon != null) {
                    if (!c35254Gon.equals(c35254Gon2)) {
                        return false;
                    }
                } else if (c35254Gon2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25593Bz7.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                String str = this.A04;
                String str2 = c25593Bz7.A04;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
