package com.facebook.growth.attribution;

import android.content.Context;
import android.content.Intent;
import com.facebook.proxygen.TraceFieldType;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C46882MUg;
import p000X.C48375N0t;
import p000X.C4T5;
import p000X.NCW;
import p000X.O9P;

/* loaded from: classes9.dex */
public final class AttributionUriMapper extends C4T5 {
    public final C273418w A00 = C273518x.A00(131488);

    @Override // p000X.C4T5
    public Intent A00(Context context, Intent intent) throws JSONException {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        C46882MUg c46882MUgA00 = ((C48375N0t) C273418w.A0D(this.A00)).A00();
        NCW ncw = c46882MUgA00.A04;
        if (ncw != null) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put(TraceFieldType.AdhocEventName, "flush");
            NCW.A01(C24750yX.A03(jSONObjectA15), "info", ncw);
        }
        c46882MUgA00.A03.execute(new O9P(c46882MUgA00));
        return null;
    }
}
