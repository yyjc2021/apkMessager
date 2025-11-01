package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bze */
/* loaded from: classes6.dex */
public final class C25626Bze extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Fragment A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C146426sY A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22548AnS A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public COR A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC163967lM A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CKJ A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    public C25626Bze() {
        super("StickerPackSectionComponent");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 239257522) {
            return null;
        }
        C2QO c2qo = (C2QO) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C44101wk c44101wk = (C44101wk) c1gf.A00;
        Sticker sticker = (Sticker) c2qo.A01;
        int i = c2qo.A00;
        C25626Bze c25626Bze = (C25626Bze) c4aq;
        FbUserSession fbUserSession = c25626Bze.A02;
        InterfaceC22548AnS interfaceC22548AnS = c25626Bze.A05;
        boolean z = c25626Bze.A0E;
        COR cor = c25626Bze.A06;
        Fragment fragment = c25626Bze.A01;
        View view = c25626Bze.A00;
        C146426sY c146426sY = c25626Bze.A04;
        InterfaceC163967lM interfaceC163967lM = c25626Bze.A07;
        C18O.A1K(c44101wk, 0, fbUserSession);
        C24750yX.A0G(cor, 4);
        C24750yX.A0G(sticker, 10);
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        BZS bzsA05 = C25482BxK.A05(c44101wk);
        bzsA05.A2Q(fbUserSession);
        bzsA05.A2R(sticker);
        C25482BxK c25482BxK = bzsA05.A01;
        c25482BxK.A0H = z;
        c25482BxK.A0G = false;
        bzsA05.A27(sticker);
        C89744Gn c89744Gn2 = c44101wk.A0V() == null ? null : ((C25626Bze) c44101wk.A0V()).A03;
        C25482BxK c25482BxK2 = bzsA05.A01;
        c25482BxK2.A08 = c89744Gn2;
        c25482BxK2.A0C = cor;
        c25482BxK2.A05 = fragment;
        c25482BxK2.A04 = view;
        int iOrdinal = cor.ordinal();
        c25482BxK2.A0E = iOrdinal != 4 ? iOrdinal != 10 ? CKJ.A08 : CKJ.A02 : CKJ.A05;
        c25482BxK2.A09 = c146426sY;
        c25482BxK2.A0B = interfaceC22548AnS;
        bzsA05.A2P(i);
        c25482BxK2.A0D = interfaceC163967lM;
        c25482BxK2.A01 = C01882._name_removed__res_0x7f190004;
        return AbstractC22354AkF.A0d(bzsA05.A2N(), c2q5A0X);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        boolean z3 = this.A0D;
        List list = this.A09;
        C24750yX.A0G(c44101wk, 0);
        if (!z3 || z2 || list == null || list.isEmpty()) {
            return;
        }
        AbstractC90174Ip.A0I(c44101wk, 0);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        boolean z = this.A0D;
        List list = this.A09;
        C24750yX.A0G(c44101wk, 0);
        if (list == null || list.isEmpty() || !z) {
            return;
        }
        AbstractC90174Ip.A0I(c44101wk, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000f  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C44101wk c44101wk) {
        boolean z;
        List list = this.A09;
        C24750yX.A0G(c44101wk, 0);
        if (list != null) {
            z = list.isEmpty();
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x001d  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        boolean z;
        C2Pu c2PuA01;
        FbUserSession fbUserSession = this.A02;
        List list = this.A09;
        InterfaceC22548AnS interfaceC22548AnS = this.A05;
        Function1 function1 = this.A0A;
        boolean z2 = this.A0B;
        boolean z3 = this.A0C;
        boolean zA0V = C24750yX.A0V(c44101wk, fbUserSession);
        if (list != null) {
            z = list.isEmpty();
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, z);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (!z2 || list == null || AbstractC165607oQ.A1b(list) != zA0V || interfaceC22548AnS == null) {
            c2PuA01 = null;
        } else {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            c51502PvA00.A05(new C25187Brs(z3 ? EnumC34141dR.A2n : EnumC34141dR.A3Q, null, interfaceC22548AnS, C28u.CENTER, null, null, new C22461Am1(function1, 34), 78.0f, 2132018330));
            c2PuA01 = c51502PvA00.A01();
        }
        c45131yYA0W.A01(c2PuA01);
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(new C44101wk(c44101wk), list);
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, C25626Bze.class, "StickerPackSectionComponent"));
        return AbstractC22356AkH.A0O(c45131yYA0W, c2q1A0U.A01());
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25626Bze c25626Bze = (C25626Bze) abstractC874845h;
                InterfaceC22548AnS interfaceC22548AnS = this.A05;
                InterfaceC22548AnS interfaceC22548AnS2 = c25626Bze.A05;
                if (interfaceC22548AnS != null) {
                    if (interfaceC22548AnS.equals(interfaceC22548AnS2)) {
                    }
                } else if (interfaceC22548AnS2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c25626Bze.A02;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                Fragment fragment = this.A01;
                Fragment fragment2 = c25626Bze.A01;
                if (fragment != null) {
                    if (!fragment.equals(fragment2)) {
                        return false;
                    }
                } else if (fragment2 != null) {
                    return false;
                }
                Function1 function1 = this.A0A;
                Function1 function12 = c25626Bze.A0A;
                if (function1 != null) {
                    if (!function1.equals(function12)) {
                        return false;
                    }
                } else if (function12 != null) {
                    return false;
                }
                if (this.A0B == c25626Bze.A0B && this.A0C == c25626Bze.A0C && this.A0D == c25626Bze.A0D) {
                    C146426sY c146426sY = this.A04;
                    C146426sY c146426sY2 = c25626Bze.A04;
                    if (c146426sY != null) {
                        if (!c146426sY.equals(c146426sY2)) {
                            return false;
                        }
                    } else if (c146426sY2 != null) {
                        return false;
                    }
                    InterfaceC163967lM interfaceC163967lM = this.A07;
                    InterfaceC163967lM interfaceC163967lM2 = c25626Bze.A07;
                    if (interfaceC163967lM != null) {
                        if (!interfaceC163967lM.equals(interfaceC163967lM2)) {
                            return false;
                        }
                    } else if (interfaceC163967lM2 != null) {
                        return false;
                    }
                    COR cor = this.A06;
                    COR cor2 = c25626Bze.A06;
                    if (cor != null) {
                        if (!cor.equals(cor2)) {
                            return false;
                        }
                    } else if (cor2 != null) {
                        return false;
                    }
                    List list = this.A09;
                    List list2 = c25626Bze.A09;
                    if (list != null) {
                        if (!list.equals(list2)) {
                            return false;
                        }
                    } else if (list2 != null) {
                        return false;
                    }
                    if (this.A0E == c25626Bze.A0E) {
                        CKJ ckj = this.A08;
                        CKJ ckj2 = c25626Bze.A08;
                        if (ckj != null) {
                            if (!ckj.equals(ckj2)) {
                                return false;
                            }
                        } else if (ckj2 != null) {
                            return false;
                        }
                        View view = this.A00;
                        View view2 = c25626Bze.A00;
                        if (view != null) {
                            if (!view.equals(view2)) {
                                return false;
                            }
                        } else if (view2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
