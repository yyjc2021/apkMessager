package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class S7F extends AbstractC56446S6v implements UCI {
    public long A00 = 0;
    public InterfaceC60141UAh A01;
    public Map A02;
    public final C56375S3u A03;
    public final C58688Tb0 A04;
    public final S7C A05;

    public S7F(S7C s7c) {
        this.A05 = s7c;
        C58688Tb0 c58688Tb0 = new C58688Tb0();
        c58688Tb0.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c58688Tb0;
        C56375S3u c56375S3u = AbstractC57734SuI.A00;
        this.A03 = C56375S3u.A02();
    }

    public static final void A05(InterfaceC60141UAh interfaceC60141UAh, S7F s7f) {
        Map map;
        s7f.A0U(interfaceC60141UAh != null ? AbstractC56224RyX.A0K(interfaceC60141UAh.getWidth(), interfaceC60141UAh.getHeight()) : 0L);
        if (!C24750yX.areEqual(s7f.A01, interfaceC60141UAh) && interfaceC60141UAh != null && (((map = s7f.A02) != null && !map.isEmpty()) || !interfaceC60141UAh.AYY().isEmpty())) {
            Map mapAYY = interfaceC60141UAh.AYY();
            if (!C24750yX.areEqual(mapAYY, s7f.A02)) {
                C56444S6t c56444S6t = s7f.A05.A0K.A0Y.A05;
                C24750yX.A0F(c56444S6t);
                c56444S6t.A05.A02();
                Map linkedHashMap = s7f.A02;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    s7f.A02 = linkedHashMap;
                }
                linkedHashMap.clear();
                linkedHashMap.putAll(mapAYY);
            }
        }
        s7f.A01 = interfaceC60141UAh;
    }

    public static final void A06(S7F s7f, long j) {
        if (s7f.A00 != j) {
            s7f.A00 = j;
            S7C s7c = s7f.A05;
            C56444S6t c56444S6t = s7c.A0K.A0Y.A05;
            if (c56444S6t != null) {
                c56444S6t.A0Y();
            }
            AbstractC56446S6v.A04(s7c);
        }
        if (((AbstractC56446S6v) s7f).A04) {
            return;
        }
        s7f.A0e(s7f.A0b());
    }

    @Override // p000X.TUX
    public final void A0X(Function1 function1, float f, long j) {
        A06(this, j);
        if (super.A05) {
            return;
        }
        if (!(this instanceof S7D)) {
            A0b().ChG();
            return;
        }
        C56444S6t c56444S6t = this.A05.A0K.A0Y.A05;
        C24750yX.A0F(c56444S6t);
        c56444S6t.A0Z();
    }

    public final long A0f(S7F s7f) {
        long jA00 = 0;
        S7F s7fA0j = this;
        while (!C24750yX.areEqual(s7fA0j, s7f)) {
            jA00 = C58542TMw.A00(jA00, s7fA0j.A00);
            S7C s7c = s7fA0j.A05.A08;
            C24750yX.A0F(s7c);
            s7fA0j = s7c.A0j();
            C24750yX.A0F(s7fA0j);
        }
        return jA00;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A05.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A05.ApI();
    }

    @Override // p000X.InterfaceC60176UCg
    public EnumC56738STv Avp() {
        return this.A05.A0K.A0I;
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biw(int i) {
        if (this instanceof S7E) {
            S7E s7e = (S7E) this;
            S81 s81 = s7e.A00;
            return s81.A01.Biy(TUX.A0P(s81), s7e, i);
        }
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A05.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.Bix(c58734Tbl.A0a.A09, c58734Tbl.A0H(), i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biz(int i) {
        if (this instanceof S7E) {
            S7E s7e = (S7E) this;
            S81 s81 = s7e.A00;
            return s81.A01.Bj1(TUX.A0P(s81), s7e, i);
        }
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A05.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.Bj0(c58734Tbl.A0a.A09, c58734Tbl.A0H(), i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkH(int i) {
        if (this instanceof S7E) {
            S7E s7e = (S7E) this;
            S81 s81 = s7e.A00;
            return s81.A01.BkJ(TUX.A0P(s81), s7e, i);
        }
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A05.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.BkI(c58734Tbl.A0a.A09, c58734Tbl.A0H(), i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkK(int i) {
        if (this instanceof S7E) {
            S7E s7e = (S7E) this;
            S81 s81 = s7e.A00;
            return s81.A01.BkM(TUX.A0P(s81), s7e, i);
        }
        C57125Seu c57125SeuA00 = C58734Tbl.A00(this.A05.A0K);
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) c57125SeuA00.A00.getValue();
        C58734Tbl c58734Tbl = c57125SeuA00.A01;
        return interfaceC60140UAg.BkL(c58734Tbl.A0a.A09, c58734Tbl.A0H(), i);
    }
}
