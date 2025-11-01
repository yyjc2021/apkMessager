package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.I1b */
/* loaded from: classes8.dex */
public abstract class AbstractC37931I1b extends AbstractC42040JuP implements InterfaceC44609KzT {
    public C41601rw A00;
    public boolean A01;
    public JTH A02;
    public C2GO A03;
    public final C41681s6 A04;
    public final C41731sB A05;

    public AbstractC37931I1b(C41681s6 c41681s6) {
        this.A04 = c41681s6;
        if (c41681s6.A0C == null) {
            throw AnonymousClass001.A0P("Android Context is required!");
        }
        this.A05 = c41681s6.A0E;
    }

    public static final C2GO A02(AbstractC37931I1b abstractC37931I1b) {
        C2GO c2go = abstractC37931I1b.A03;
        if (c2go != null) {
            return c2go;
        }
        C2GO c2goA00 = C2GL.A00(abstractC37931I1b.A04);
        abstractC37931I1b.A03 = c2goA00;
        return c2goA00;
    }

    public final JWP A0Q(SY2 sy2) {
        K4Z k4z = (K4Z) C273418w.A0D(A0R().A04);
        if (k4z == null || sy2 == null) {
            return null;
        }
        if (sy2.ordinal() == 0) {
            k4z.A02.get();
            return JWP.A02;
        }
        JWP jwp = new JWP();
        jwp.A00 = sy2;
        jwp.A01 = "___NOT_AN_ICON";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jwp;
    }

    public final JTH A0R() {
        JTH jth = this.A02;
        if (jth != null) {
            return jth;
        }
        JTH jth2 = new JTH(this.A04);
        this.A02 = jth2;
        return jth2;
    }

    public abstract AbstractC88894Cm A0S(C40334JAd c40334JAd);

    public final C1GB A0T(CallerContext callerContext) {
        if (callerContext == null) {
            super.A00 = true;
        }
        if (callerContext == null) {
            return null;
        }
        C41681s6 c41681s6 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C41922Jrn c41922Jrn = new C41922Jrn((C40122J1l) c41681s6.A0M(C40122J1l.class), C41829JpK.A00);
        J7c j7c = new J7c();
        j7c.A05 = c41681s6;
        j7c.A04 = c41922Jrn;
        j7c.A01 = new C41673JlX(EnumC41571rt.A29);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        j7c.A03 = this.A00;
        j7c.A00 = callerContext;
        j7c.A06 = A0U();
        AbstractC88894Cm abstractC88894CmACd = ACd(j7c.A00());
        if (abstractC88894CmACd != null) {
            return abstractC88894CmACd.A2N();
        }
        return null;
    }

    public String A0U() {
        return this instanceof I15 ? "FDSProgressRing" : this instanceof I18 ? ((I18) this) instanceof C37930I1a ? "FDSInstantFeedbackProfilePhotoAddOn" : "FDSProfilePhoto" : this instanceof I13 ? "FDSIcon" : this instanceof I1A ? "FDSTextPairing" : this instanceof C37919I0p ? "FDSTextInput" : this instanceof I14 ? "FDSText" : this instanceof C37916I0j ? "FDSTable" : this instanceof C37918I0o ? "FDSBaselineAlignedRow" : this instanceof AbstractC37923I0t ? "FDSContainedIcon" : this instanceof C37925I0v ? "FDSCardDecorator" : this instanceof AbstractC37926I0w ? ((AbstractC37926I0w) this) instanceof I1O ? "FDSPressedStateExperimental" : "FDSPressedState" : this instanceof C37915I0i ? "FB4ACustomPivotLinks" : this instanceof C37921I0r ? "FDSNullState" : this instanceof C37913I0g ? "FDSInstantFeedbackErrorAddOn" : this instanceof I10 ? "FDSInstantFeedback" : this instanceof I19 ? "FDSFacepile" : this instanceof C37929I0z ? "FDSFailedLoadingState" : this instanceof C37912I0f ? "FDSDivider" : this instanceof I0n ? "FDSInternalSwitch" : this instanceof I0m ? "FDSInternalRadioButton" : this instanceof I0l ? "FDSInternalCheckBox" : this instanceof C37928I0y ? "FDSContextualMessage" : this instanceof C37927I0x ? "FDSHeader" : this instanceof I1D ? "FDSToggleListCell" : this instanceof I1B ? "FDSToggleButton" : this instanceof I1F ? "FDSListCell" : this instanceof AbstractC37920I0q ? "FDSInternalPillButton" : this instanceof I17 ? "FDSInternalIconButton" : this instanceof I16 ? "FDSInternalActionTextButton" : this instanceof AbstractC37922I0s ? "FDSIconToggleButton" : this instanceof C37917I0k ? "FDSContextRow" : this instanceof C37924I0u ? "FDSContainedIconButton" : this instanceof I12 ? "FDSButtonGroup" : this instanceof I1C ? "FDSButton" : this instanceof I11 ? "FDSInternalBottomSheetHeader" : this instanceof I1E ? "FDSInternalActionCell" : "ColoredAddOnIcon";
    }

    public void A0V(float f) {
        A02(this).A0Y(f);
    }

    @Override // p000X.InterfaceC44609KzT
    /* renamed from: A0W */
    public void AUx(float f) {
        A02(this).A0Z(f);
    }

    public final void A0X(float f) {
        A02(this).A19(this.A05.A01(f));
    }

    public final void A0Y(float f) {
        A02(this).A1H(this.A05.A01(f));
    }

    public final void A0Z(float f) {
        A02(this).A1J(this.A05.A01(f));
    }

    public void A0a(int i) {
        if (this instanceof I17) {
            I17 i17 = (I17) this;
            i17.A07 = ((AbstractC37931I1b) i17).A05.A0C(i);
            return;
        }
        if (this instanceof I16) {
            I16 i16 = (I16) this;
            String strA0C = ((AbstractC37931I1b) i16).A05.A0C(i);
            if (strA0C == null) {
                ((AbstractC42040JuP) i16).A00 = true;
                strA0C = null;
            }
            i16.A04 = strA0C;
            return;
        }
        if (this instanceof C37924I0u) {
            C37924I0u c37924I0u = (C37924I0u) this;
            c37924I0u.A06 = ((AbstractC37931I1b) c37924I0u).A05.A0C(i);
        } else if (!(this instanceof I1C)) {
            A0k(ECG.A0v(this.A04.A0C, i));
        } else {
            I1C i1c = (I1C) this;
            i1c.A07 = ECG.A0v(((AbstractC37931I1b) i1c).A04.A0C, i);
        }
    }

    public void A0b(C89744Gn c89744Gn) {
        A02(this).A1h(c89744Gn);
    }

    public final void A0c(C29X c29x) {
        C2GO c2goA00 = this.A03;
        if (c2goA00 == null) {
            c2goA00 = C2GL.A00(this.A04);
            this.A03 = c2goA00;
        }
        if (c29x != null) {
            AbstractC49322Fi.A00(c2goA00, c29x);
        }
    }

    @Override // p000X.InterfaceC44609KzT
    /* renamed from: A0d */
    public void A89(C28u c28u) {
        C24750yX.A0G(c28u, 0);
        A02(this).A1o(c28u);
    }

    public void A0e(AnonymousClass277 anonymousClass277, float f) {
        if (this instanceof I14) {
            ((I14) this).A0s(anonymousClass277, f);
        } else {
            C24750yX.A0G(anonymousClass277, 0);
            A0h(anonymousClass277, this.A05.A01(f));
        }
    }

    public final void A0f(AnonymousClass277 anonymousClass277, float f) {
        A02(this).A22(anonymousClass277, this.A05.A01(f));
    }

    public final void A0g(AnonymousClass277 anonymousClass277, float f) {
        A02(this).A24(anonymousClass277, this.A05.A01(f));
    }

    public void A0h(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        A02(this).A1y(anonymousClass277, i);
    }

    public void A0i(AnonymousClass277 anonymousClass277, int i) {
        A0h(anonymousClass277, this.A05.A05(i));
    }

    public final void A0j(C2GD c2gd) {
        A02(this).A25(c2gd);
    }

    public void A0k(CharSequence charSequence) {
        A02(this).A2L(charSequence);
    }

    public void A0l(Object obj) {
        if (this instanceof C37919I0p) {
            ((C37919I0p) this).A09 = obj;
        } else {
            A02(this).A27(obj);
        }
    }

    public void A0m(String str) {
        if (this instanceof AbstractC37926I0w) {
            ((AbstractC37926I0w) this).A09 = str;
        } else if (this instanceof I1F) {
            ((I1F) this).A0D = str;
        } else {
            A02(this).A28(str);
        }
    }

    public final void A0n(String str) {
        A02(this).A2A(str);
    }

    public final void A0o(boolean z) {
        A02(this).A2D(z);
    }

    public final void A0p(boolean z) {
        A02(this).A2H(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0158  */
    @Override // p000X.InterfaceC44609KzT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm ACd(C40334JAd c40334JAd) {
        boolean z;
        String str;
        EnumC39945IxS enumC39945IxSBGW;
        L0K l0k;
        EnumC39945IxS enumC39945IxSBGW2;
        EnumC39928IxB enumC39928IxB;
        I1C i1c;
        CharSequence charSequence;
        I1C i1c2;
        CharSequence charSequence2;
        CharSequence charSequence3;
        C24750yX.A0G(c40334JAd, 0);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        c03gA0x.element = c40334JAd;
        C2GO c2go = null;
        if (this.A00 != null) {
            J7c j7cA02 = c40334JAd.A02();
            j7cA02.A03 = this.A00;
            c03gA0x.element = j7cA02.A00();
        }
        if (!(this instanceof I1A)) {
            if (this instanceof I19) {
                I19 i19 = (I19) this;
                ImmutableList immutableList = i19.A07;
                if (immutableList != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        C40125J1o c40125J1o = (C40125J1o) c4ggA0e.next();
                        if (i19.A0B) {
                            I1Y i1y = c40125J1o.A00;
                            i19.A0P(!AnonymousClass001.A1S(i1y.A0C), "Photo click handler is only supported on non-overlapping facepiles");
                            i19.A0P(!AnonymousClass001.A1S(i1y.A08), "Badges are only supported on non-overlapping facepiles");
                        }
                    }
                }
            } else if (this instanceof C37928I0y) {
                C37928I0y c37928I0y = (C37928I0y) this;
                CharSequence charSequence4 = c37928I0y.A05.A02;
                z = ((charSequence4 == null || charSequence4.length() == 0) && ((charSequence = c37928I0y.A04.A02) == null || charSequence.length() == 0)) ? false : true;
                str = "Both headline text and body text cannot be null";
                i1c2 = c37928I0y;
            } else {
                if (this instanceof I1B) {
                    I1B i1b = (I1B) this;
                    z = true;
                    if (i1b.A09 != null) {
                        boolean z2 = i1b.A0A != null;
                        if (i1b.A07 != null) {
                            boolean z3 = i1b.A08 != null;
                            if (i1b.A00 == null) {
                                boolean z4 = z2;
                                i1b.A0P(z4, "At least one of Icon and Label must be set.");
                                i1c = i1b;
                                i1c = i1b;
                                if (!z2 && !z3) {
                                    z = false;
                                    i1c = i1b;
                                }
                            }
                        }
                    }
                } else if (this instanceof C37924I0u) {
                    C37924I0u c37924I0u = (C37924I0u) this;
                    if (c37924I0u.A07 == null || (enumC39928IxB = c37924I0u.A03) == EnumC39928IxB.A06 || enumC39928IxB == EnumC39928IxB.A05) {
                        z = true;
                        str = "Label is only available on medium, large and extra large sizes";
                        i1c2 = c37924I0u;
                    } else {
                        z = false;
                        if (enumC39928IxB == EnumC39928IxB.A03) {
                        }
                        str = "Label is only available on medium, large and extra large sizes";
                        i1c2 = c37924I0u;
                    }
                } else if (this instanceof I12) {
                    I12 i12 = (I12) this;
                    L0K l0k2 = i12.A01;
                    if (l0k2 == null || (enumC39945IxSBGW = l0k2.BGW()) == null || !enumC39945IxSBGW.isPrimary || (l0k = i12.A02) == null || (enumC39945IxSBGW2 = l0k.BGW()) == null) {
                        z = true;
                        str = "Only one 'Primary' button is allowed.";
                        i1c2 = i12;
                    } else {
                        z = false;
                        if (!enumC39945IxSBGW2.isPrimary) {
                        }
                        str = "Only one 'Primary' button is allowed.";
                        i1c2 = i12;
                    }
                } else if (this instanceof I1C) {
                    I1C i1c3 = (I1C) this;
                    z = false;
                    if (i1c3.A08 == null) {
                        CharSequence charSequence5 = i1c3.A07;
                        i1c = i1c3;
                        if (charSequence5 != null) {
                            z = true;
                            i1c = i1c3;
                        }
                    }
                }
                str = "Accessibility label must be set for icon-only buttons.";
                i1c2 = i1c;
            }
            if (!super.A00) {
                C41681s6 c41681s6 = this.A04;
                C41797Jnk c41797Jnk = new C41797Jnk();
                String strA0U = A0U();
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                AbstractC88894Cm abstractC88894CmA00 = AbstractC41013Jak.A00(AbstractC36436HSr.A0i(new KYO(this, c41797Jnk, strA0U, c03gA0x2, c03gA0x), strA0U, c03gA0x2), c41681s6, strA0U);
                if (abstractC88894CmA00 != null) {
                    c2go = this.A03;
                    if (c2go == null) {
                        return abstractC88894CmA00;
                    }
                    c2go.A2P(abstractC88894CmA00.A2N());
                }
            }
            return c2go;
        }
        I1A i1a = (I1A) this;
        CharSequence charSequence6 = i1a.A09;
        z = ((charSequence6 == null || charSequence6.length() == 0) && ((charSequence2 = i1a.A08) == null || charSequence2.length() == 0) && ((charSequence3 = i1a.A0A) == null || charSequence3.length() == 0)) ? false : true;
        str = "One of the text fields must be set.";
        i1c2 = i1a;
        i1c2.A0P(z, str);
        if (!super.A00) {
        }
        return c2go;
    }

    @Override // p000X.InterfaceC44609KzT
    public /* bridge */ /* synthetic */ void AUw() {
        A0V(0.0f);
    }

    @Override // p000X.InterfaceC44609KzT
    public int AbJ(C40334JAd c40334JAd) {
        EnumC39791Iuy enumC39791Iuy;
        int iA01;
        int iRound;
        if (this instanceof I1A) {
            I1A i1a = (I1A) this;
            EnumC39791Iuy enumC39791Iuy2 = i1a.A00;
            if (enumC39791Iuy2 == null) {
                throw AnonymousClass001.A0q("hierarchyLevel not set");
            }
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1a).A04;
            C41922Jrn c41922Jrn = c40334JAd.A04;
            int iA00 = AbstractC40398JCp.A00(c41922Jrn, AbstractC41012Jaj.A01(enumC39791Iuy2, i1a.A0B), c41681s6);
            if (i1a.A04 != EnumC39737Iu6.A03) {
                return iA00;
            }
            if (i1a.A0I.A01 != 1) {
                throw AnonymousClass001.A0q("maxLines > 1 is not supported");
            }
            iA01 = iA00 + AbstractC40398JCp.A00(c41922Jrn, I1A.A01(enumC39791Iuy2), c41681s6);
            iRound = ((AbstractC37931I1b) i1a).A05.A01(AbstractC41930Jrv.A00(enumC39791Iuy2, c41681s6));
        } else {
            if (this instanceof I14) {
                I14 i14 = (I14) this;
                C41681s6 c41681s62 = ((AbstractC37931I1b) i14).A04;
                C41922Jrn c41922Jrn2 = c40334JAd.A04;
                EnumC40022Iym enumC40022Iym = i14.A04;
                if (enumC40022Iym != null) {
                    return AbstractC40398JCp.A00(c41922Jrn2, enumC40022Iym, c41681s62);
                }
                throw AnonymousClass001.A0O();
            }
            if (!(this instanceof I17)) {
                if (!(this instanceof I16)) {
                    return 0;
                }
                I16 i16 = (I16) this;
                C41681s6 c41681s63 = ((AbstractC37931I1b) i16).A04;
                C41922Jrn c41922Jrn3 = c40334JAd.A04;
                EnumC39856Iw1 enumC39856Iw1 = i16.A00;
                if ((enumC39856Iw1 == null || (enumC39791Iuy = enumC39856Iw1.hierarchyLevel) == null) && (enumC39791Iuy = c40334JAd.A02) == null) {
                    enumC39791Iuy = EnumC39791Iuy.A04;
                }
                return AbstractC40398JCp.A00(c41922Jrn3, I16.A00(enumC39791Iuy), c41681s63);
            }
            I17 i17 = (I17) this;
            C41681s6 c41681s64 = ((AbstractC37931I1b) i17).A04;
            C41922Jrn c41922Jrn4 = c40334JAd.A04;
            EnumC39791Iuy enumC39791Iuy3 = c40334JAd.A02;
            if (enumC39791Iuy3 == null) {
                enumC39791Iuy3 = EnumC39791Iuy.A04;
            }
            int iA002 = AbstractC40398JCp.A00(c41922Jrn4, AbstractC41012Jaj.A01(enumC39791Iuy3, C0RG.A00), c41681s64);
            C41731sB c41731sB = ((AbstractC37931I1b) i17).A05;
            EnumC39929IxC enumC39929IxC = i17.A02;
            if (enumC39929IxC == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0G(enumC39929IxC.iconSize, 0);
            iA01 = c41731sB.A01(r0.mSizeDp / 2.0f);
            iRound = Math.round(iA002 / 2.0f);
        }
        return iA01 + iRound;
    }

    @Override // p000X.InterfaceC44609KzT
    public /* bridge */ /* synthetic */ void Bi7(AnonymousClass277 anonymousClass277, float f) {
        if (this instanceof I14) {
            ((I14) this).A0s(anonymousClass277, f);
        } else {
            A0e(anonymousClass277, f);
        }
    }

    @Override // p000X.InterfaceC44609KzT
    public /* bridge */ /* synthetic */ void Bi8(AnonymousClass277 anonymousClass277, int i) {
        if (this instanceof I14) {
            ((I14) this).A0h(anonymousClass277, i);
        } else {
            A0h(anonymousClass277, i);
        }
    }

    @Override // p000X.InterfaceC44609KzT
    public /* bridge */ /* synthetic */ void Bj6(float f) {
        A02(this).A0f(f);
    }

    @Override // p000X.InterfaceC44609KzT
    public /* bridge */ /* synthetic */ void BkN(float f) {
        A02(this).A0i(f);
    }

    @Override // p000X.InterfaceC44609KzT
    public /* bridge */ /* synthetic */ void DKR(Object obj) {
        if (this instanceof C37919I0p) {
            ((C37919I0p) this).A09 = obj;
        } else {
            A0l(obj);
        }
    }
}
