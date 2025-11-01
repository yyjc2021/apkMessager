package com.facebook.payments.p2m.informationalbottomsheet;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.proxygen.TraceFieldType;
import com.google.gson.Gson;
import p000X.AbstractC165607oQ;
import p000X.AbstractC55342df;
import p000X.AbstractC76803hP;
import p000X.C05A;
import p000X.C24750yX;
import p000X.C32426FJt;
import p000X.C34595Gc6;
import p000X.C44827L7j;
import p000X.N3I;

/* loaded from: classes7.dex */
public final class P2mInformationalBottomSheetActivity extends FbFragmentActivity {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        Float fValueOf;
        String stringExtra;
        float f;
        float f2;
        super.A31(bundle);
        overridePendingTransition(0, 0);
        AbstractC55342df.A00(this, 1);
        String stringExtra2 = getIntent().getStringExtra(TraceFieldType.ContentType);
        String stringExtra3 = getIntent().getStringExtra("target_id");
        String stringExtra4 = getIntent().getStringExtra("bottom_sheet_pct_height");
        if (stringExtra4 != null && (fValueOf = Float.valueOf((f2 = Float.parseFloat(stringExtra4)))) != null && f2 > 0.0f && f2 < 100.0f) {
            f = (f2 > 1.0f && f2 < 100.0f) ? f2 / 100.0f : 1.0f;
            Gson gson = new Gson();
            stringExtra = getIntent().getStringExtra("extra_data");
            Object objA0E = C05A.A0E();
            if (stringExtra != null) {
                objA0E = gson.A07(stringExtra, new C32426FJt().type);
            }
            N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.payments.p2m.p2m_informational_message_bottom_sheet");
            n3iA0D.A02(TraceFieldType.ContentType, stringExtra2);
            n3iA0D.A02("target_id", stringExtra3);
            C24750yX.A0G(objA0E, 1);
            n3iA0D.A06.put("extra_data", objA0E);
            C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
            if (C24750yX.A0R(fValueOf, 1.0f)) {
                C44827L7j.A02(this, BH4(), new C34595Gc6(this, 2), c44827L7jA06, n3iA0D.A00(), (int) (fValueOf.floatValue() * 100.0f), 32);
                return;
            } else {
                AbstractC165607oQ.A1F(this, c44827L7jA06, n3iA0D);
                finish();
                return;
            }
        }
        fValueOf = Float.valueOf(f);
        Gson gson2 = new Gson();
        stringExtra = getIntent().getStringExtra("extra_data");
        Object objA0E2 = C05A.A0E();
        if (stringExtra != null) {
        }
        N3I n3iA0D2 = AbstractC165607oQ.A0D("com.bloks.www.payments.p2m.p2m_informational_message_bottom_sheet");
        n3iA0D2.A02(TraceFieldType.ContentType, stringExtra2);
        n3iA0D2.A02("target_id", stringExtra3);
        C24750yX.A0G(objA0E2, 1);
        n3iA0D2.A06.put("extra_data", objA0E2);
        C44827L7j c44827L7jA062 = AbstractC76803hP.A06();
        if (C24750yX.A0R(fValueOf, 1.0f)) {
        }
    }
}
