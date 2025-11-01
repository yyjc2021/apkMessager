package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.proxygen.TraceFieldType;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class I2C extends AbstractC40131J1v {
    public C2GO A00;
    public CharSequence A01;
    public final C41681s6 A02;
    public final C41731sB A03;

    public I2C(C41681s6 c41681s6) {
        this.A02 = c41681s6;
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        this.A03 = c41731sB;
    }

    public static final C2GO A00(I2C i2c) {
        C2GO c2go = i2c.A00;
        if (c2go != null) {
            return c2go;
        }
        C2GO c2goA00 = C2GL.A00(i2c.A02);
        i2c.A00 = c2goA00;
        return c2goA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC88894Cm A01(C40132J1w c40132J1w) {
        String str;
        I2F i2fA00;
        EnumC39922Ix5 enumC39922Ix5;
        I25 i25;
        I25 i252;
        C41716JmM c41716JmM;
        I25 i253;
        C1GB c1gbA02;
        I2A i2a;
        if (this instanceof I27) {
            I27 i27 = (I27) this;
            C24750yX.A0G(c40132J1w, 0);
            AbstractC165637oT.A12(i27.A02.A0C);
            C41681s6 c41681s6 = ((I2C) i27).A02;
            C26u c26uA00 = C26D.A00(c41681s6);
            int iIntValue = i27.A05.intValue();
            if (iIntValue == 0) {
                C24750yX.A0G(c41681s6, 0);
                I25 i2e = new I2E(c41681s6);
                c41716JmM = AbstractC40537JIe.A00;
                i2e.A00 = c41716JmM;
                i253 = i2e;
            } else if (iIntValue == 1 || iIntValue == 2 || iIntValue == 3) {
                C24750yX.A0G(c41681s6, 0);
                I2B i2b = new I2B(c41681s6);
                c41716JmM = AbstractC40537JIe.A00;
                ((I25) i2b).A00 = c41716JmM;
                EnumC39921Ix4 enumC39921Ix4 = EnumC39921Ix4.A03;
                i2b.A00 = enumC39921Ix4;
                int iIntValue2 = i27.A05.intValue();
                if (iIntValue2 == 1) {
                    enumC39921Ix4 = EnumC39921Ix4.A05;
                } else if (iIntValue2 == 2) {
                    enumC39921Ix4 = EnumC39921Ix4.A02;
                } else if (iIntValue2 != 3) {
                    enumC39921Ix4 = EnumC39921Ix4.A04;
                }
                i2b.A00 = enumC39921Ix4;
                i253 = i2b;
            } else {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                C24750yX.A0G(c41681s6, 0);
                I25 i2a2 = new I2A(c41681s6);
                c41716JmM = AbstractC40537JIe.A00;
                i2a2.A00 = c41716JmM;
                i253 = i2a2;
            }
            C41716JmM c41716JmM2 = i27.A01;
            C24750yX.A0G(c41716JmM2, 0);
            i253.A00 = c41716JmM2;
            CharSequence charSequence = i27.A04;
            if (charSequence != null) {
                i253.A01 = charSequence;
                c26uA00.A2P(i253.A02(c40132J1w.A00));
                CharSequence charSequence2 = i27.A03;
                if (charSequence2 != null) {
                    int iIntValue3 = i27.A05.intValue();
                    if (iIntValue3 == 0 || iIntValue3 == 1 || iIntValue3 == 2 || iIntValue3 == 3) {
                        I2A i2a3 = new I2A(c41681s6);
                        ((I25) i2a3).A00 = c41716JmM;
                        i2a = i2a3;
                    } else {
                        if (iIntValue3 != 4) {
                            throw C18N.A16();
                        }
                        I2F i2fA002 = JD3.A00(c41681s6);
                        i2fA002.A02 = EnumC39842Ivn.A0A;
                        i2fA002.A03 = EnumC39843Ivo.A0C;
                        i2a = i2fA002;
                    }
                    C41716JmM c41716JmM3 = i27.A00;
                    C24750yX.A0G(c41716JmM3, 0);
                    ((I25) i2a).A00 = c41716JmM3;
                    ((I25) i2a).A01 = charSequence2;
                    c1gbA02 = i2a.A02(c40132J1w.A00);
                } else {
                    c1gbA02 = null;
                }
                c26uA00.A2P(c1gbA02);
                return c26uA00;
            }
            str = "heading";
        } else if (this instanceof I2A) {
            I25 i254 = (I25) this;
            C24750yX.A0G(c40132J1w, 0);
            i2fA00 = JD3.A00(((I2C) i254).A02);
            CharSequence charSequence3 = i254.A01;
            if (charSequence3 != null) {
                ((I25) i2fA00).A01 = charSequence3;
                C41716JmM c41716JmM4 = i254.A00;
                C24750yX.A0G(c41716JmM4, 0);
                ((I25) i2fA00).A00 = c41716JmM4;
                i2fA00.A03 = EnumC39843Ivo.A0B;
                i2fA00.A02 = EnumC39842Ivn.A09;
                i252 = i254;
                ((I25) i2fA00).A02 = i252.A02;
                return i2fA00.A01(c40132J1w);
            }
            str = "text";
        } else if (this instanceof I2B) {
            I2B i2b2 = (I2B) this;
            C24750yX.A0G(c40132J1w, 0);
            i2fA00 = JD3.A00(((I2C) i2b2).A02);
            CharSequence charSequence4 = ((I25) i2b2).A01;
            if (charSequence4 != null) {
                ((I25) i2fA00).A01 = charSequence4;
                C41716JmM c41716JmM5 = ((I25) i2b2).A00;
                C24750yX.A0G(c41716JmM5, 0);
                ((I25) i2fA00).A00 = c41716JmM5;
                i2fA00.A02 = EnumC39842Ivn.A03;
                EnumC39843Ivo enumC39843Ivo = i2b2.A00.size;
                C24750yX.A0G(enumC39843Ivo, 0);
                i2fA00.A03 = enumC39843Ivo;
                enumC39922Ix5 = i2b2.A00.weight;
                C24750yX.A0G(enumC39922Ix5, 0);
                i25 = i2b2;
                i2fA00.A00 = enumC39922Ix5;
                i252 = i25;
                ((I25) i2fA00).A02 = i252.A02;
                return i2fA00.A01(c40132J1w);
            }
            str = "text";
        } else if (this instanceof I2E) {
            I25 i255 = (I25) this;
            C24750yX.A0G(c40132J1w, 0);
            i2fA00 = JD3.A00(((I2C) i255).A02);
            CharSequence charSequence5 = i255.A01;
            if (charSequence5 != null) {
                ((I25) i2fA00).A01 = charSequence5;
                C41716JmM c41716JmM6 = i255.A00;
                C24750yX.A0G(c41716JmM6, 0);
                ((I25) i2fA00).A00 = c41716JmM6;
                i2fA00.A02 = EnumC39842Ivn.A09;
                i2fA00.A03 = EnumC39843Ivo.A04;
                if (AbstractC47152MdF.A00(AbstractC40582JJy.A00)) {
                    enumC39922Ix5 = EnumC39922Ix5.A04;
                    i25 = i255;
                } else {
                    enumC39922Ix5 = EnumC39922Ix5.A05;
                    i25 = i255;
                }
                i2fA00.A00 = enumC39922Ix5;
                i252 = i25;
                ((I25) i2fA00).A02 = i252.A02;
                return i2fA00.A01(c40132J1w);
            }
            str = "text";
        } else {
            if (!(this instanceof I2F)) {
                if (!(this instanceof I28)) {
                    I26 i26 = (I26) this;
                    C24750yX.A0G(c40132J1w, 0);
                    C2GO c2goA00 = C2GL.A00(((I2C) i26).A02);
                    Drawable drawable = i26.A00;
                    String str2 = i26.A04;
                    EnumC39900Iwj enumC39900Iwj = i26.A01;
                    if (enumC39900Iwj == null) {
                        enumC39900Iwj = EnumC39900Iwj.A03;
                    }
                    HV6 hv6 = new HV6(i26, 42);
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 10);
                    C38534IPb c38534IPb = new C38534IPb();
                    c38534IPb.A00 = drawable;
                    c38534IPb.A03 = str2;
                    c38534IPb.A02 = num;
                    c38534IPb.A01 = enumC39900Iwj;
                    c38534IPb.A04 = hv6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2goA00.A2P(c38534IPb);
                    return c2goA00;
                }
                I28 i28 = (I28) this;
                C24750yX.A0G(c40132J1w, 0);
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(i28.A04.A0C);
                C41681s6 c41681s62 = ((I2C) i28).A02;
                C38609ISb c38609ISb = new C38609ISb();
                C38314IGp c38314IGp = new C38314IGp(c38609ISb, c41681s62, 0, 0);
                c38314IGp.A03 = new String[]{"borderColor", "borderWidth", "callerContext", "fbUserSession", "hasBorder", "iconBackgroundDrawable", "iconColor", "iconDrawable", "iconSize", "isDisabled", "mediaBrand", "mediaRatio", "mediaSize", "overlayIconColor", "overlayIconDrawable", "scaleType", TraceFieldType.Uri, "uriPlaceholderDrawable"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(18);
                c38314IGp.A02 = bitSetA1D;
                c38314IGp.A00 = c38609ISb;
                c38314IGp.A01 = c41681s62;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38609ISb.A01 = fbUserSessionA0G;
                bitSetA1D.set(3);
                c38609ISb.A02 = c40132J1w.A00;
                bitSetA1D.set(2);
                c38609ISb.A06 = i28.A05;
                bitSetA1D.set(11);
                c38609ISb.A00 = i28.A00;
                bitSetA1D.set(12);
                bitSetA1D.set(7);
                c38609ISb.A04 = i28.A02;
                bitSetA1D.set(6);
                c38609ISb.A07 = i28.A06;
                bitSetA1D.set(16);
                bitSetA1D.set(17);
                bitSetA1D.set(14);
                c38609ISb.A05 = i28.A03;
                bitSetA1D.set(13);
                bitSetA1D.set(5);
                bitSetA1D.set(8);
                c38609ISb.A03 = i28.A01;
                bitSetA1D.set(15);
                bitSetA1D.set(10);
                bitSetA1D.set(4);
                bitSetA1D.set(0);
                bitSetA1D.set(1);
                bitSetA1D.set(9);
                return c38314IGp;
            }
            I2F i2f = (I2F) this;
            C41681s6 c41681s63 = ((I2C) i2f).A02;
            ISY isy = new ISY();
            C38316IGr c38316IGr = new C38316IGr(isy, c41681s63, 0, 0);
            str = "text";
            c38316IGr.A03 = new String[]{"fontWeight", "isDisabled", "isInverted", "text", "textColor", "textOptions", "textSize"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(7);
            c38316IGr.A02 = bitSetA1D2;
            c38316IGr.A00 = isy;
            c38316IGr.A01 = c41681s63;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            CharSequence charSequence6 = ((I25) i2f).A01;
            if (charSequence6 != null) {
                isy.A05 = charSequence6;
                bitSetA1D2.set(3);
                isy.A01 = ((I25) i2f).A00;
                bitSetA1D2.set(5);
                isy.A04 = i2f.A03;
                bitSetA1D2.set(6);
                isy.A03 = i2f.A02;
                bitSetA1D2.set(4);
                isy.A06 = ((I25) i2f).A02;
                bitSetA1D2.set(1);
                bitSetA1D2.set(2);
                isy.A00 = i2f.A00;
                bitSetA1D2.set(0);
                isy.A02 = i2f.A01;
                return c38316IGr;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0028, code lost:
    
        if (((p000X.I27) r5).A04 == null) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1GB A02(CallerContext callerContext) {
        Object obj;
        I26 i26;
        String str;
        C24750yX.A0G(callerContext, 0);
        boolean z = this instanceof I27;
        if (!z && !(this instanceof I2A) && !(this instanceof I2B) && !(this instanceof I2E)) {
            boolean z2 = this instanceof I2F;
        }
        C40132J1w c40132J1w = new C40132J1w();
        c40132J1w.A00 = callerContext;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!z) {
            if (!(this instanceof I25)) {
                if (this instanceof I28) {
                    I28 i28 = (I28) this;
                    obj = i28.A06;
                    i26 = i28;
                } else if (this instanceof I26) {
                    I26 i262 = (I26) this;
                    if (i262.A04 == null) {
                        obj = ((I2C) i262).A01;
                        i26 = i262;
                    }
                }
                if (obj == null) {
                    ((AbstractC40131J1v) i26).A00 = true;
                }
            } else if (((I25) this).A01 == null) {
                str = "text";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            AbstractC88894Cm abstractC88894CmA01 = A01(c40132J1w);
            if (abstractC88894CmA01 == null) {
                return null;
            }
            C41681s6 c41681s6 = this.A02;
            C2GO c2go = this.A00;
            if (c2go != null) {
                c2go.A2P(abstractC88894CmA01.A2N());
                abstractC88894CmA01 = c2go;
            }
            C24750yX.A0G(c41681s6, 0);
            if (super.A00) {
                return null;
            }
            return abstractC88894CmA01.A2N();
        }
        str = "heading";
    }

    public void A03(AnonymousClass277 anonymousClass277, float f) {
        A00(this).A1y(anonymousClass277, this.A03.A01(f));
    }
}
