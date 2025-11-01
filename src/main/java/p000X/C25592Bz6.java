package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bz6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25592Bz6 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26788CjZ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableMap A03;

    public C25592Bz6() {
        super("CategoryListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        ImmutableMap immutableMap = this.A03;
        C26788CjZ c26788CjZ = this.A01;
        C24750yX.A0G(c44101wk, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, immutableMap, c26788CjZ);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        Iterator it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            Object key = entryA13.getKey();
            C24750yX.A0C(key);
            BVI bvi = (BVI) key;
            Object value = entryA13.getValue();
            C24750yX.A0C(value);
            int iA01 = AnonymousClass001.A01(value);
            C24750yX.A0G(bvi, 3);
            C24481BgU c24481BgU = new C24481BgU();
            c24481BgU.A01 = fbUserSession;
            c24481BgU.A04 = migColorScheme;
            c24481BgU.A03 = bvi;
            c24481BgU.A00 = iA01;
            c24481BgU.A02 = c26788CjZ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51502PvA00.A05(c24481BgU);
            c45131yYA0W.A00(c51502PvA00);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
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
                C25592Bz6 c25592Bz6 = (C25592Bz6) abstractC874845h;
                ImmutableMap immutableMap = this.A03;
                ImmutableMap immutableMap2 = c25592Bz6.A03;
                if (immutableMap == null) {
                    if (immutableMap2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25592Bz6.A02;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25592Bz6.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C26788CjZ c26788CjZ = this.A01;
                C26788CjZ c26788CjZ2 = c25592Bz6.A01;
                if (c26788CjZ != null) {
                    if (!c26788CjZ.equals(c26788CjZ2)) {
                        return false;
                    }
                } else if (c26788CjZ2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
