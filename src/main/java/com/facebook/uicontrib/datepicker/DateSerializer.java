package com.facebook.uicontrib.datepicker;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class DateSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new DateSerializer(), Date.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Date date = (Date) obj;
        if (date == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        int i = date.year;
        c4mk.A16("year");
        c4mk.A0q(i);
        AbstractC39481nm.A0C(c4mk, date.month, "month");
        AbstractC39481nm.A0C(c4mk, date.dayOfMonth, "day");
        c4mk.A0j();
    }
}
