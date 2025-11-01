package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class ON7 extends C0RQ implements Function0 {
    public static final ON7 A00 = new ON7();

    public ON7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C0K4 c0k4 = NP7.A0C;
        return C05A.A06(C18N.A17("cc-number", AbstractC44813L6s.A0o("cc[_\\-\\s]?num|card[_\\-\\s]?no|number[_\\-\\s]?cc|card[_\\-\\s]?num|num.*card|cc[_\\-\\s]?no|credit[_\\-\\s]?num|num.*cartao|numer[_\\-\\s]?karty|n[u\u00fa]m[e\u00e9]ro.+tarjeta|n[u\u00fa]m[e\u00e9]ro.+carte|\n^[0123456789xX\u2022]{4}[- ][0123456789xX\u2022]{4}[- ][0123456789xX\u2022]{4}[- ][0123456789xX\u2022]{4}$|^ccpan$|^paymentformpan$|^pan$|^card[_\\-\\s]?pan$", AbstractC44813L6s.A0n(c0k4))), C18N.A17("cc-csc", AbstractC44813L6s.A0o("cc[\\-_\\s]?csc|card.*code|payment[\\-_\\s:]?ccv|cv[vnc]|secur.*code|card.*secur|(?=.*cartao)(.*codigo)|vericacao|cod.*segur", AbstractC44813L6s.A0n(c0k4))), C18N.A17("cc-exp-month", AbstractC44813L6s.A0o("exp[\\-_\\s]?month|expir.*month|post.*month|card.*month|expm|expmm|mmexp|duedatemonth|ddlexpiremm|ddlccmonth", AbstractC44813L6s.A0n(c0k4))), C18N.A17("cc-exp-year", AbstractC44813L6s.A0o("exp.*year|expir.*year|credit.*card.*year|post.*year|card.*year|expy|expyy|myexp|duedateyear|ddlexpireyy|ddlccyear", AbstractC44813L6s.A0n(c0k4))), C18N.A17("cc-exp", AbstractC44813L6s.A0o("ccexp|expirydate|expiry|expiration|^expire$|^expiracy$|expiraci[o\u00f3]?n|expirare|expirace|vigencia|expir.*date|exp.*date|card.*expir|(card|expir).*(.)\\2 *[/] *(.)\\3\\3?\\3?|mmaa|mmyy|aayy|(?=.*card)(.*date)|valida[dt]e|card.*validity|validdate|duedate|cdate|cardexp.*|vencimento|sonkullanmatarihi|cardmonthyear", AbstractC44813L6s.A0n(c0k4))));
    }
}
