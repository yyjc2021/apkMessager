package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25631Bzj extends AbstractC874845h {
    public static final MigColorScheme A07 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25631Bzj() {
        super("PreviewBubbleShareItemsSection");
        this.A01 = A07;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        ImmutableList immutableList = this.A03;
        boolean z = this.A06;
        boolean z2 = this.A05;
        ImmutableList immutableList2 = this.A02;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(c44101wk, 0);
        C18O.A1P(fbUserSession, 1, migColorScheme);
        C272118f.A01(82052);
        C51502Pv c51502PvA00 = null;
        AbstractC272018e.A05(82046);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (z2) {
            c51502PvA00 = C2Pu.A00(c44101wk);
            C2HE c2heA05 = C2H9.A05(c44101wk, 0);
            c2heA05.A2h(2132032204);
            c2heA05.A2V();
            c2heA05.A2W();
            c2heA05.A2g(3);
            c2heA05.A2p(migColorScheme);
            AbstractC93744aC.A1D(c2heA05, EnumC45451zD.A03);
            c2heA05.A0y(14.0f);
            c51502PvA00.A04(c2heA05);
        }
        c45131yYA0W.A00(c51502PvA00);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        C26u c26uA00 = C26D.A00(c44101wk);
        c26uA00.A0x(10.0f);
        C25402Bw2 c25402Bw2 = new C25402Bw2();
        BY2 by2 = new BY2(c25402Bw2, c44101wk, 0, 0);
        by2.A03 = new String[]{"imageUri", "userSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        by2.A02 = bitSetA1D;
        by2.A01 = c25402Bw2;
        by2.A00 = c44101wk;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25402Bw2.A01 = fbUserSession;
        bitSetA1D.set(1);
        c25402Bw2.A08 = str;
        c25402Bw2.A03 = immutableList;
        Uri uriA00 = C0CP.A00(C01892.bubble_thumbnail);
        C25402Bw2 c25402Bw22 = by2.A01;
        c25402Bw22.A00 = uriA00;
        by2.A02.set(0);
        c25402Bw22.A06 = 80;
        c25402Bw22.A04 = Boolean.valueOf(z);
        String string = AbstractC165607oQ.A09(c44101wk).getString(2132032195);
        C25402Bw2 c25402Bw23 = by2.A01;
        c25402Bw23.A07 = string;
        c25402Bw23.A02 = migColorScheme;
        c25402Bw23.A09 = true;
        c25402Bw23.A05 = 822083583;
        c26uA00.A2O(by2);
        c51502PvA002.A04(c26uA00);
        c45131yYA0W.A00(c51502PvA002);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        c25590Bz4.A00 = fbUserSession;
        if (immutableList2 != null) {
            List listA0t = c25590Bz4.A01;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c25590Bz4.A01 = listA0t;
            }
            listA0t.add(immutableList2);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        c45141yZ.A00.add(c25590Bz4);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25631Bzj c25631Bzj = (C25631Bzj) abstractC874845h;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c25631Bzj.A01;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                if (this.A05 == c25631Bzj.A05 && this.A06 == c25631Bzj.A06) {
                    ImmutableList immutableList = this.A02;
                    ImmutableList immutableList2 = c25631Bzj.A02;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ImmutableList immutableList3 = this.A03;
                    ImmutableList immutableList4 = c25631Bzj.A03;
                    if (immutableList3 != null) {
                        if (!immutableList3.equals(immutableList4)) {
                            return false;
                        }
                    } else if (immutableList4 != null) {
                        return false;
                    }
                    String str = this.A04;
                    String str2 = c25631Bzj.A04;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c25631Bzj.A00;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
