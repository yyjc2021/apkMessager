package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.stickers.p111ui.StickerDraweeView;

/* renamed from: X.94q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1923194q extends AbstractC63432tz {
    public static final InterfaceC84623wX A0B = InterfaceC84623wX.A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6T5 A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC21881Ac0 A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8ZL A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C181488gO A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C82W A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C1923194q() {
        super("HotLikeStickerDraweeComponent");
        this.A03 = A0B;
        this.A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C208169uS c208169uS;
        View view = (View) obj;
        FbUserSession fbUserSession = this.A02;
        C8ZL c8zl = this.A06;
        C181488gO c181488gO = this.A07;
        C6T5 c6t5 = this.A04;
        InterfaceC21881Ac0 interfaceC21881Ac0 = this.A05;
        AbstractC93764aE.A13(c41681s6, view, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(114766);
        if (c6t5 != null) {
            if (c181488gO == null && c8zl == null) {
                return;
            }
            C4MP c4mp = (C4MP) c271918dA00.get();
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            AbstractC272018e.A0F(c4mp);
            try {
                C1923394t c1923394t = new C1923394t(resourcesA09, view, interfaceC21881Ac0);
                if (c181488gO != null) {
                    c208169uS = (C208169uS) c6t5.A09.get(c181488gO.A03.A1q);
                    if (c208169uS == null) {
                        View view2 = c1923394t.A00;
                        view2.setRotation(0.0f);
                        view2.requestLayout();
                        return;
                    }
                } else if (c8zl == null || (c208169uS = (C208169uS) c6t5.A09.get(c8zl.A01)) == null) {
                    return;
                }
                c1923394t.A00(c208169uS);
                c208169uS.A02 = c1923394t;
            } finally {
                AbstractC272018e.A0D();
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws Resources.NotFoundException, NumberFormatException {
        StickerDraweeView stickerDraweeView = (StickerDraweeView) obj;
        FbUserSession fbUserSession = this.A02;
        Drawable drawable = this.A01;
        CharSequence charSequence = this.A09;
        C82W c82w = this.A08;
        int i = this.A00;
        InterfaceC84623wX interfaceC84623wX = this.A03;
        boolean z = this.A0A;
        AbstractC93764aE.A13(c41681s6, stickerDraweeView, fbUserSession);
        if (drawable == null && c82w == null) {
            throw AbstractC93744aC.A0V();
        }
        stickerDraweeView.setColorFilter(i);
        stickerDraweeView.A01.A01(interfaceC84623wX);
        int iA04 = z ? AbstractC165627oS.A04(c41681s6.A0C) : 0;
        C127185yz c127185yz = new C127185yz();
        c127185yz.A00(iA04);
        C53G c53g = stickerDraweeView.A01;
        ((HTF) c53g).A05 = AbstractC1282962h.A01(c127185yz, false);
        ((HTF) c53g).A04 = AbstractC1282962h.A00(c127185yz);
        if (drawable != null) {
            stickerDraweeView.A03(drawable);
            if (charSequence != null) {
                stickerDraweeView.setContentDescription(charSequence);
            }
            if (c82w == null) {
                return;
            }
        } else if (c82w == null) {
            return;
        } else {
            stickerDraweeView.A04(fbUserSession, c82w);
        }
        stickerDraweeView.setAlpha(c82w.A00);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        StickerDraweeView stickerDraweeView = (StickerDraweeView) obj;
        C24750yX.A0G(stickerDraweeView, 1);
        stickerDraweeView.A02();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C1923194q c1923194q = (C1923194q) c1gb;
                Drawable drawable = this.A01;
                Drawable drawable2 = c1923194q.A01;
                if (drawable != null) {
                    if (drawable.equals(drawable2)) {
                    }
                } else if (drawable2 != null) {
                    return false;
                }
                CharSequence charSequence = this.A09;
                CharSequence charSequence2 = c1923194q.A09;
                if (charSequence != null) {
                    if (!charSequence.equals(charSequence2)) {
                        return false;
                    }
                } else if (charSequence2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c1923194q.A02;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C8ZL c8zl = this.A06;
                C8ZL c8zl2 = c1923194q.A06;
                if (c8zl != null) {
                    if (!c8zl.equals(c8zl2)) {
                        return false;
                    }
                } else if (c8zl2 != null) {
                    return false;
                }
                C6T5 c6t5 = this.A04;
                C6T5 c6t52 = c1923194q.A04;
                if (c6t5 != null) {
                    if (!c6t5.equals(c6t52)) {
                        return false;
                    }
                } else if (c6t52 != null) {
                    return false;
                }
                InterfaceC21881Ac0 interfaceC21881Ac0 = this.A05;
                InterfaceC21881Ac0 interfaceC21881Ac02 = c1923194q.A05;
                if (interfaceC21881Ac0 != null) {
                    if (!interfaceC21881Ac0.equals(interfaceC21881Ac02)) {
                        return false;
                    }
                } else if (interfaceC21881Ac02 != null) {
                    return false;
                }
                if (this.A0A == c1923194q.A0A) {
                    C181488gO c181488gO = this.A07;
                    C181488gO c181488gO2 = c1923194q.A07;
                    if (c181488gO != null) {
                        if (!c181488gO.equals(c181488gO2)) {
                            return false;
                        }
                    } else if (c181488gO2 != null) {
                        return false;
                    }
                    C82W c82w = this.A08;
                    C82W c82w2 = c1923194q.A08;
                    if (c82w != null) {
                        if (!c82w.equals(c82w2)) {
                            return false;
                        }
                    } else if (c82w2 != null) {
                        return false;
                    }
                    InterfaceC84623wX interfaceC84623wX = this.A03;
                    InterfaceC84623wX interfaceC84623wX2 = c1923194q.A03;
                    if (interfaceC84623wX != null) {
                        if (!interfaceC84623wX.equals(interfaceC84623wX2)) {
                            return false;
                        }
                    } else if (interfaceC84623wX2 != null) {
                        return false;
                    }
                    if (this.A00 != c1923194q.A00) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new StickerDraweeView(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C1923194q c1923194q = (C1923194q) c1gb;
        C1923194q c1923194q2 = (C1923194q) c1gb2;
        Drawable drawable = c1923194q == null ? null : c1923194q.A01;
        Drawable drawable2 = c1923194q2 == null ? null : c1923194q2.A01;
        C82W c82w = c1923194q == null ? null : c1923194q.A08;
        C82W c82w2 = c1923194q2 == null ? null : c1923194q2.A08;
        Integer numValueOf = c1923194q == null ? null : Integer.valueOf(c1923194q.A00);
        Integer numValueOf2 = c1923194q2 == null ? null : Integer.valueOf(c1923194q2.A00);
        InterfaceC84623wX interfaceC84623wX = c1923194q == null ? null : c1923194q.A03;
        InterfaceC84623wX interfaceC84623wX2 = c1923194q2 == null ? null : c1923194q2.A03;
        Boolean boolValueOf = c1923194q == null ? null : Boolean.valueOf(c1923194q.A0A);
        Boolean boolValueOf2 = c1923194q2 != null ? Boolean.valueOf(c1923194q2.A0A) : null;
        if (drawable == drawable2 && ((numValueOf == null || numValueOf2 == null || numValueOf.equals(numValueOf2)) && interfaceC84623wX == interfaceC84623wX2 && boolValueOf == boolValueOf2)) {
            if (c82w == null || c82w2 == null) {
                return !C24750yX.areEqual(c82w, c82w2);
            }
            if (C24750yX.areEqual(c82w.A06, c82w2.A06) && C24750yX.areEqual(c82w.A04, c82w2.A04)) {
                return false;
            }
        }
        return true;
    }
}
