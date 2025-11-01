package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8s8 */
/* loaded from: classes5.dex */
public abstract class AbstractC187598s8 {
    public static final C5W0 A0H = new C5W0(null, null, null, null, null, null, null, "", "", null, "", null, AnonymousClass001.A0x(), 0, 0, 0);
    public int A00;
    public long A01;
    public long A02;
    public C5W1 A03;
    public C2ZY A04;
    public C5W0 A05;
    public Long A06;
    public Long A07;
    public String A08;
    public String A09;
    public String A0A;
    public List A0B;
    public List A0C;
    public Map A0D;
    public Map A0E;
    public boolean A0F;
    public boolean A0G;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC187598s8(AbstractC187088rA abstractC187088rA) {
        this();
        C24750yX.A0G(abstractC187088rA, 1);
        this.A08 = abstractC187088rA.A08;
        this.A0A = abstractC187088rA.A0A;
        this.A05 = abstractC187088rA.A05;
        this.A0G = abstractC187088rA.A0F;
        this.A02 = abstractC187088rA.A02;
        this.A01 = abstractC187088rA.A01;
        this.A07 = abstractC187088rA.A07;
        this.A0E = abstractC187088rA.A0D;
        this.A0D = null;
        this.A04 = abstractC187088rA.A04;
        this.A0C = AbstractC12100Xa.A0m(abstractC187088rA.A0C);
        this.A03 = abstractC187088rA.A03;
        this.A00 = abstractC187088rA.A00;
        this.A0F = abstractC187088rA.A0E;
        this.A09 = abstractC187088rA.A09;
        this.A0B = AbstractC12100Xa.A0m(abstractC187088rA.A0B);
        this.A06 = abstractC187088rA.A06;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC164647mX A00() {
        CharSequence charSequence;
        C198059Wy c198059Wy;
        if (this instanceof C9Ws) {
            C198039Ww c198039Ww = new C198039Ww(this);
            c198039Ww.A00 = C5W3.A08;
            c198059Wy = c198039Ww;
        } else {
            if (this instanceof C198029Wv) {
                C198029Wv c198029Wv = (C198029Wv) this;
                C9Wz c9Wz = new C9Wz(c198029Wv);
                InterfaceC21902AcM interfaceC21902AcM = c198029Wv.A00;
                if (interfaceC21902AcM == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                c9Wz.A00 = interfaceC21902AcM;
                CharSequence charSequence2 = c198029Wv.A01;
                if (charSequence2 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                c9Wz.A01 = charSequence2;
                if (interfaceC21902AcM == C5W3.A0F || interfaceC21902AcM == C5W3.A0G) {
                    charSequence = c198029Wv.A02;
                    if (charSequence == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                } else {
                    charSequence = c198029Wv.A02;
                }
                c9Wz.A02 = charSequence;
                C5W3 c5w3 = C5W3.A0G;
                CharSequence charSequence3 = c198029Wv.A03;
                if (interfaceC21902AcM == c5w3 && charSequence3 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                c9Wz.A03 = charSequence3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c9Wz;
            }
            if (!(this instanceof C198019Wu)) {
                if (!(this instanceof C198009Wt)) {
                    return new C81X((C81W) this);
                }
                C198009Wt c198009Wt = (C198009Wt) this;
                C198049Wx c198049Wx = new C198049Wx(c198009Wt);
                c198049Wx.A00 = C5W3.A05;
                String str = c198009Wt.A01;
                if (str == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                c198049Wx.A02 = str;
                Photo photo = c198009Wt.A00;
                if (photo == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                c198049Wx.A01 = photo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c198049Wx;
            }
            C198019Wu c198019Wu = (C198019Wu) this;
            C198059Wy c198059Wy2 = new C198059Wy(c198019Wu);
            c198059Wy2.A01 = C5W3.A0Q;
            c198059Wy2.A02 = c198019Wu.A01;
            c198059Wy2.A00 = c198019Wu.A00;
            c198059Wy = c198059Wy2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c198059Wy;
    }

    public final void A01(InterfaceC21907AcR interfaceC21907AcR, InterfaceC118405he interfaceC118405he) {
        C24750yX.A0G(interfaceC21907AcR, 0);
        Map c06a = this.A0D;
        if (c06a == null) {
            Map map = this.A0E;
            if (map == null) {
                throw C18N.A0j();
            }
            c06a = new C06A(map.size());
            c06a.putAll(map);
            this.A0D = c06a;
        }
        c06a.put(interfaceC21907AcR, interfaceC118405he);
    }

    public final void A02(C5W0 c5w0) {
        C24750yX.A0G(c5w0, 0);
        this.A05 = c5w0;
    }

    public final void A03(String str) {
        C24750yX.A0G(str, 0);
        this.A08 = str;
    }

    public final void A04(List list) {
        C24750yX.A0G(list, 0);
        this.A0C = ImmutableList.copyOf((Collection) list);
    }

    public AbstractC187598s8() {
        this.A05 = A0H;
        this.A04 = C2ZY.A05;
        this.A03 = C5W1.A05;
        C17700kr c17700kr = C17700kr.A00;
        this.A0C = c17700kr;
        this.A0D = new C06A(0);
        this.A0B = c17700kr;
    }
}
