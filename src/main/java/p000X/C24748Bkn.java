package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24748Bkn extends C1H4 {
    public FbUserSession A00;
    public Note A01;
    public BRQ A02;
    public C27186CqH A03;
    public EB0 A04;
    public InterfaceC1518978u A05;
    public C137236bs A06;
    public C146356sR A07;

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0129 A[PHI: r26
      0x0129: PHI (r26v2 boolean) = (r26v0 boolean), (r26v3 boolean), (r26v3 boolean) binds: [B:38:0x0127, B:52:0x0185, B:54:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0181 A[PHI: r26
      0x0181: PHI (r26v3 boolean) = (r26v0 boolean), (r26v4 boolean) binds: [B:38:0x0127, B:36:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0052  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean zA1X;
        float fA01;
        boolean z4;
        C24750yX.A0G(c479229a, 0);
        InterfaceC1518978u interfaceC1518978u = this.A05;
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
        AbstractC272018e.A05(68418);
        FbUserSession fbUserSession = this.A00;
        Object objA06 = AbstractC29061Hl.A06(fbUserSession, 83211);
        BRQ brq = this.A02;
        if (brq.A09) {
            if (C18N.A1X(((C36251hR) C272118f.A01(98436)).A00, 36322959330332212L)) {
                boolean z5 = brq.A0A ? false : true;
                C29Y c29y = C29X.A02;
                InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
                int iCsH = interfaceC22548AnS.CsH(C0RG.A0u);
                Integer num = C0RG.A00;
                C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iCsH), 2), num, new C22409Al9(18, this, z5));
                if (this.A02.A09) {
                    C272118f.A01(98436);
                }
                long jA01 = AbstractC480029j.A01(c479229a);
                long jA03 = AbstractC480029j.A03(c479229a);
                boolean zA1X2 = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340576556422702L);
                Integer num2 = C0RG.A0C;
                C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, num2, 0.0f, 1), num, C28u.STRETCH, 1);
                Integer num3 = C0RG.A1G;
                C29X c29xA012 = C61692qy.A01(AbstractC22362AkN.A0U(c29xA01, AbstractC165607oQ.A0s(num3, 0, jA01), 0, jA03), num2, zA1X2 ? C2H0.LTR : C2H0.INHERIT, 1);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                Note note = this.A01;
                if (note == null) {
                    z = false;
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
                    int dimensionPixelSize = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2;
                    if (z) {
                        dimensionPixelSize += AbstractC165637oT.A05(c2h4A0V, 44.0d);
                    }
                    int i = resourcesA09.getDisplayMetrics().widthPixels;
                    if (note == null && AbstractC22359AkK.A1W(note)) {
                        z2 = true;
                        if (!C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72343394047502245L)) {
                        }
                    } else {
                        z2 = false;
                        if (note != null) {
                            z3 = false;
                            FbUserSession fbUserSession2 = this.A00;
                            zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 0), 72340576551048714L);
                            int iA08 = (note == null && AbstractC22359AkK.A1W(note)) ? C18N.A08(C1CO.A03(), 72624869023942367L) : 0;
                            boolean zA1X3 = C18N.A1X(C1CO.A03(), 72343394048681902L);
                            float f = i;
                            if (zA1X) {
                                float f2 = f * 0.55f;
                                if (iA08 != 0) {
                                    float fA05 = (AbstractC165637oT.A05(c2h4A0V, 32.0d) + AbstractC165617oR.A02(c2h4A0V, AbstractC480029j.A02(c2h4A0V))) * 1.0f;
                                    if (iA08 != 1) {
                                        fA05 = iA08 == 2 ? -fA05 : 0.0f;
                                    }
                                    fA01 = f2 + fA05;
                                }
                            } else {
                                float fA052 = (f - (AbstractC165637oT.A05(c2h4A0V, 30.0d) * 2.5f)) - (AbstractC22358AkJ.A01(c2h4A0V, AbstractC480029j.A02(c2h4A0V)) * 4.0f);
                                if (this.A02.A09) {
                                    C272118f.A01(98436);
                                }
                                fA01 = (fA052 - AbstractC22358AkJ.A01(c2h4A0V, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19000e))) - AbstractC165637oT.A05(c2h4A0V, 12.0d);
                            }
                            JLD jld = new JLD();
                            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                            boolean zA1X4 = C18N.A1X(C1CO.A03(), 72340576556422702L);
                            Boolean bool = (iA08 != 0 || anonymousClass705.A03) ? null : false;
                            C2H0 c2h0 = !zA1X4 ? C2H0.LTR : C2H0.INHERIT;
                            C29X c29xA00 = c29xA012.A00(C61682qx.A00(null, C0RG.A03, 0, AbstractC165617oR.A05()));
                            C28u c28u = C28u.CENTER;
                            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                            if (!z) {
                                long jDoubleToRawLongBits = Double.doubleToRawLongBits(-1.0d);
                                long jA04 = AbstractC165617oR.A04();
                                C29X c29xA013 = C61692qy.A01(null, num2, c2h0, 1);
                                C41681s6 c41681s63 = c2h4A0V2.A00;
                                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                                z4 = anonymousClass705.A03;
                                C29X c29xA002 = C61682qx.A00(null, num, 0, (!z4 ? i - dimensionPixelSize : (int) fA01) | 9221401712017801216L);
                                C41681s6 c41681s64 = c2h4A0V3.A00;
                                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                                C137236bs c137236bs = this.A06;
                                InterfaceC1518978u interfaceC1518978u2 = this.A05;
                                C146356sR c146356sR = this.A07;
                                DX5 dx5 = (DX5) interfaceC1518978u2.AW9(DX5.class);
                                C22477AmH c22477AmH = new C22477AmH(8, this, objA06);
                                EB0 eb0 = this.A04;
                                C27186CqH c27186CqH = this.A03;
                                C18O.A1M(c137236bs, 2, c146356sR);
                                C24750yX.A0G(dx5, 7);
                                C25122Bqp c25122Bqp = new C25122Bqp();
                                c25122Bqp.A00 = fbUserSession2;
                                c25122Bqp.A05 = c137236bs;
                                c25122Bqp.A04 = interfaceC1518978u2;
                                c25122Bqp.A07 = c146356sR;
                                c25122Bqp.A06 = anonymousClass705;
                                c25122Bqp.A08 = c147186tn;
                                c25122Bqp.A02 = dx5;
                                c25122Bqp.A0A = c22477AmH;
                                c25122Bqp.A03 = eb0;
                                c25122Bqp.A01 = c27186CqH;
                                c25122Bqp.A0B = zA1X4;
                                c25122Bqp.A09 = bool;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC165627oS.A1I(c25122Bqp, c41681s64, c2h4A0V4, c2h4A0V3, c29xA002);
                                if (!z4) {
                                    boolean z6 = z3;
                                    E45 e45 = new E45(jld, this, z6, zA1X3);
                                    C24561Bhm c24561Bhm = new C24561Bhm();
                                    c24561Bhm.A00 = fbUserSession2;
                                    c24561Bhm.A03 = z6;
                                    c24561Bhm.A02 = zA1X;
                                    c24561Bhm.A04 = z2;
                                    c24561Bhm.A01 = e45;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c2h4A0V3.A00(c24561Bhm);
                                }
                                c2h4A0V2.A00(new BtZ(C2H5.A0W(c41681s63, c2h4A0V3, c29xA013), null, jld, null, null, 1, jA04, jDoubleToRawLongBits, false, false));
                            } else if (note != null) {
                                AbstractC22363AkO.A0w(c45761zkA0O.A0A(EnumC34131dQ.A6K, interfaceC22548AnS.CsH(C0RG.A0F)), c2h4A0V2.A00, c2h4A0V2, C61692qy.A01(AbstractC165627oS.A0Y(AbstractC22361AkM.A0K(AbstractC22362AkN.A0d(AbstractC22362AkN.A0O(C61692qy.A01(null, num, c28u, 1), 12.0d, 0), c2h4A0V2, 2132021065, 0), 0), num, new C22394Aku(1, note, this, objA06)), num3, new C22394Aku(2, note, this, objA06), 2), 0);
                                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(-1.0d);
                                long jA042 = AbstractC165617oR.A04();
                                C29X c29xA0132 = C61692qy.A01(null, num2, c2h0, 1);
                                C41681s6 c41681s632 = c2h4A0V2.A00;
                                C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s632);
                                z4 = anonymousClass705.A03;
                                C29X c29xA0022 = C61682qx.A00(null, num, 0, (!z4 ? i - dimensionPixelSize : (int) fA01) | 9221401712017801216L);
                                C41681s6 c41681s642 = c2h4A0V32.A00;
                                C2H4 c2h4A0V42 = AbstractC165627oS.A0V(c41681s642);
                                C137236bs c137236bs2 = this.A06;
                                InterfaceC1518978u interfaceC1518978u22 = this.A05;
                                C146356sR c146356sR2 = this.A07;
                                DX5 dx52 = (DX5) interfaceC1518978u22.AW9(DX5.class);
                                C22477AmH c22477AmH2 = new C22477AmH(8, this, objA06);
                                EB0 eb02 = this.A04;
                                C27186CqH c27186CqH2 = this.A03;
                                C18O.A1M(c137236bs2, 2, c146356sR2);
                                C24750yX.A0G(dx52, 7);
                                C25122Bqp c25122Bqp2 = new C25122Bqp();
                                c25122Bqp2.A00 = fbUserSession2;
                                c25122Bqp2.A05 = c137236bs2;
                                c25122Bqp2.A04 = interfaceC1518978u22;
                                c25122Bqp2.A07 = c146356sR2;
                                c25122Bqp2.A06 = anonymousClass705;
                                c25122Bqp2.A08 = c147186tn;
                                c25122Bqp2.A02 = dx52;
                                c25122Bqp2.A0A = c22477AmH2;
                                c25122Bqp2.A03 = eb02;
                                c25122Bqp2.A01 = c27186CqH2;
                                c25122Bqp2.A0B = zA1X4;
                                c25122Bqp2.A09 = bool;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC165627oS.A1I(c25122Bqp2, c41681s642, c2h4A0V42, c2h4A0V32, c29xA0022);
                                if (!z4) {
                                }
                                c2h4A0V2.A00(new BtZ(C2H5.A0W(c41681s632, c2h4A0V32, c29xA0132), null, jld, null, null, 1, jA042, jDoubleToRawLongBits2, false, false));
                            }
                            return AbstractC165607oQ.A0Y(C2H5.A0W(c41681s62, c2h4A0V2, c29xA00), c41681s6, c2h4A0V, c29xA0Y);
                        }
                        if (AbstractC22359AkK.A1W(note)) {
                            z3 = true;
                            if (!C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72343394047633319L)) {
                            }
                            FbUserSession fbUserSession22 = this.A00;
                            zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession22, 0), 72340576551048714L);
                            if (note == null) {
                                boolean zA1X32 = C18N.A1X(C1CO.A03(), 72343394048681902L);
                                float f3 = i;
                                if (zA1X) {
                                }
                                JLD jld2 = new JLD();
                                C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
                                boolean zA1X42 = C18N.A1X(C1CO.A03(), 72340576556422702L);
                                if (iA08 != 0) {
                                }
                                if (!zA1X42) {
                                }
                                C29X c29xA003 = c29xA012.A00(C61682qx.A00(null, C0RG.A03, 0, AbstractC165617oR.A05()));
                                C28u c28u2 = C28u.CENTER;
                                C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s62);
                                if (!z) {
                                }
                                return AbstractC165607oQ.A0Y(C2H5.A0W(c41681s62, c2h4A0V22, c29xA003), c41681s6, c2h4A0V, c29xA0Y);
                            }
                        }
                    }
                } else if (C35791gc.A02(this.A00)) {
                    boolean z7 = note.A0O ? false : true;
                    NoteTypeEnum noteTypeEnum = note.A0C;
                    if ((noteTypeEnum != NoteTypeEnum.A07 || note.A0N.isEmpty()) && (!AbstractC56632gB.A00(noteTypeEnum) || !z7)) {
                        z = true;
                    }
                    C41681s6 c41681s622 = c2h4A0V.A00;
                    Resources resourcesA092 = AbstractC165607oQ.A09(c41681s622);
                    int dimensionPixelSize2 = resourcesA092.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2;
                    if (z) {
                    }
                    int i2 = resourcesA092.getDisplayMetrics().widthPixels;
                    if (note == null) {
                        z2 = false;
                        if (note != null) {
                        }
                    }
                }
            }
        }
    }
}
