package p000X;

/* renamed from: X.9gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201249gl {
    /* JADX WARN: Multi-variable type inference failed */
    public void A00() {
        InterfaceC21880Abz c175828In;
        C8GH c8gh;
        if (this instanceof C1916491f) {
            C1916491f c1916491f = (C1916491f) this;
            switch (c1916491f.f622$t) {
                case 0:
                    C8GI c8gi = (C8GI) c1916491f.A00;
                    if (!AbstractC165617oR.A0O(c8gi.A0Q).A02 && C8J7.A05(C8GI.A08(c8gi), true)) {
                        C8GI.A08(c8gi).A0A(C0RG.A00);
                    }
                    c175828In = new C8KW(C8GI.A06(c8gi));
                    c8gh = c8gi;
                    break;
                case 1:
                    C176168Kf.A03((C176168Kf) c1916491f.A00);
                    return;
                case 2:
                    C8HQ.A02(c1916491f.A00);
                    return;
                case 3:
                    C8GH c8gh2 = (C8GH) c1916491f.A00;
                    C175818Im c175818ImA01 = C8GH.A01(c8gh2);
                    c175818ImA01.A0E = AbstractC165617oR.A0O(c8gh2.A0X).A02;
                    c175828In = new C175828In(c175818ImA01);
                    c8gh = c8gh2;
                    break;
                default:
                    C176138Kc.A06((C176138Kc) c1916491f.A00);
                    return;
            }
            c8gh.A0a(c175828In);
        }
    }

    public void A01() {
        if (!(this instanceof C1916491f)) {
            C176278Kw.A00(((C9RK) this).A00);
            return;
        }
        C1916491f c1916491f = (C1916491f) this;
        if (c1916491f.f622$t == 0) {
            C8GI c8gi = (C8GI) c1916491f.A00;
            C8KV c8kvA06 = C8GI.A06(c8gi);
            c8kvA06.A0C = AbstractC165617oR.A0O(c8gi.A0Q).A01;
            C8KV.A00(c8kvA06, "mediaGridSize");
            C8KW.A00(c8kvA06, c8gi);
        }
    }
}
