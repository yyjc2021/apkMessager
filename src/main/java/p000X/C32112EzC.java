package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EzC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32112EzC extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    public C32112EzC() {
        super("SearchEditRecentSearchesSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C32080Eye) abstractC64162vT2).A00 = ((C32080Eye) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C32080Eye) super.A03).A00 = C273318u.A00(81997);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) throws Resources.NotFoundException {
        C32080Eye c32080Eye = (C32080Eye) super.A03;
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableList = this.A03;
        View.OnClickListener onClickListener = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C0M4 c0m4 = c32080Eye.A00;
        C24750yX.A0G(c44101wk, 0);
        C18O.A1N(fbUserSession, 1, c0m4);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        Resources resourcesA09 = AbstractC165607oQ.A09(c44101wk);
        String strA0k = AbstractC93744aC.A0k(resourcesA09, 2132026041);
        String strA0k2 = AbstractC93744aC.A0k(resourcesA09, 2132026040);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0O();
        }
        String string = resourcesA09.getString(2132026042);
        C29Y c29y = C29X.A02;
        c51502PvA00.A05(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, C18O.A05(EnumC45451zD.A06)), 0, C18O.A05(EnumC45451zD.A04)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, string, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        ((C4DK) c51502PvA00).A00.A07 = "description_key";
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        C58H c58hA05 = C58G.A05(c44101wk);
        EMK emk = (EMK) c0m4.get();
        emk.A01 = strA0k.hashCode();
        emk.A07 = strA0k;
        emk.A05 = strA0k2;
        emk.A02 = onClickListener;
        emk.A04 = migColorScheme;
        c58hA05.A2P(emk.A01());
        c51502PvA002.A05(c58hA05.A2N());
        ((C4DK) c51502PvA002).A00.A07 = "section_header_key";
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA002);
        if (immutableList != null && !immutableList.isEmpty()) {
            C22599AoI c22599AoI = new C22599AoI();
            c22599AoI.A00 = fbUserSession;
            c22599AoI.A01 = immutableList;
            c22599AoI.A07 = "recent_searches_list_key";
            c45131yYA0W.A01(c22599AoI);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C32080Eye();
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
                C32112EzC c32112EzC = (C32112EzC) abstractC874845h;
                View.OnClickListener onClickListener = this.A00;
                View.OnClickListener onClickListener2 = c32112EzC.A00;
                if (onClickListener == null) {
                    if (onClickListener2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c32112EzC.A02;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c32112EzC.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A03;
                ImmutableList immutableList2 = c32112EzC.A03;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
