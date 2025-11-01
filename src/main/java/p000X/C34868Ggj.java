package p000X;

/* renamed from: X.Ggj */
/* loaded from: classes7.dex */
public final class C34868Ggj implements InterfaceC162207iM {
    public final /* synthetic */ InterfaceC36334HOj A00;
    public final /* synthetic */ String A01;

    public C34868Ggj(InterfaceC36334HOj interfaceC36334HOj, String str) {
        this.A00 = interfaceC36334HOj;
        this.A01 = str;
    }

    public static void A00(C34868Ggj c34868Ggj, String str) {
        C18960nH.A0E("MediaReceiverFetchGraphQLFetcher", str);
        c34868Ggj.A00.onFailure(new IllegalStateException(str));
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4A0I;
        HT4 ht4A0J;
        if (interfaceC50532OXf == null || (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0J = C18N.A0J(ht4A0I, C30785Ebw.class, 842496950, 74680136)) == null || ht4A0J.A0t(635999837) == null || ht4A0J.A0t(-531309313) == null || ht4A0J.A0t(-196041627) == null || !ht4A0J.hasFieldValue(113126854) || !ht4A0J.hasFieldValue(-1221029593)) {
            A00(this, AbstractC22351AkC.A00(322));
            return;
        }
        String strA0t = ht4A0J.A0t(-531309313);
        if (strA0t == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Long lA0g = AbstractC18180ln.A0g(strA0t);
        String strA0t2 = ht4A0J.A0t(635999837);
        if (strA0t2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (strA0t2.length() == 0 || lA0g == null) {
            A00(this, "GraphQL response contained invalid URL and/or timestamp");
            return;
        }
        String strA0t3 = ht4A0J.A0t(-1744190369);
        Long lA0g2 = strA0t3 != null ? AbstractC18180ln.A0g(strA0t3) : null;
        if (ht4A0J.A0t(202915261) != null) {
            String strA0t4 = ht4A0J.A0t(202915261);
            if (strA0t4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (strA0t4.length() == 0 || lA0g2 == null) {
                A00(this, "GraphQL response contained invalid lottie URL and/or lottie timestamp");
                return;
            }
        }
        if (!C24750yX.areEqual(ht4A0J.A0t(-1063043824), this.A01)) {
            A00(this, "GraphQL response receiverFetchId does not match");
            return;
        }
        InterfaceC36334HOj interfaceC36334HOj = this.A00;
        String strA0t5 = ht4A0J.A0t(635999837);
        if (strA0t5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0t6 = ht4A0J.A0t(202915261);
        long jLongValue = lA0g.longValue();
        String strA0t7 = ht4A0J.A0t(-196041627);
        if (strA0t7 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC36334HOj.CYI(ht4A0J.hasFieldValue(-1679296380) ? ECH.A0q(ht4A0J, -1679296380) : null, lA0g2, strA0t5, strA0t6, strA0t7, ht4A0J.getIntValue(113126854), ht4A0J.getIntValue(-1221029593), jLongValue);
    }
}
