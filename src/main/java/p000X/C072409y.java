package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import org.json.JSONException;

/* renamed from: X.09y */
/* loaded from: classes.dex */
public final class C072409y extends AnonymousClass103 {
    public boolean A02 = false;
    public boolean A03 = false;
    public String A01 = null;
    public C061504w A00 = null;

    @Override // p000X.AnonymousClass103
    public /* bridge */ /* synthetic */ void A05(Intent intent, ClassLoader classLoader) {
        super.A05(intent, null);
    }

    public void A0B() {
        this.A02 = true;
        this.A03 = false;
        this.A01 = null;
    }

    public void A0C(Intent intent) {
        A05(intent, null);
    }

    public void A08() {
        super.A01 |= 8;
    }

    public void A09() {
        super.A01 = super.A01 | 1 | 2;
    }

    public void A0A() {
        super.A01 |= 1;
    }

    @Override // p000X.AnonymousClass103
    public Intent A04(Context context) throws JSONException {
        AbstractC18500mL abstractC18500mL;
        String str;
        Bundle extras;
        Intent intentA04 = super.A04(context);
        if (this.A02) {
            boolean zA01 = false;
            if ((!this.A03 || (extras = intentA04.getExtras()) == null || extras.getParcelable("_ci_") == null) && (((abstractC18500mL = this.A09) == null || abstractC18500mL.A01(this.A06)) && (4 & super.A01) == 0 && (str = intentA04.getPackage()) != null)) {
                if (str.equals(context.getPackageName())) {
                    zA01 = true;
                } else if (this.A00 != null) {
                    try {
                        zA01 = C061504w.A01(context, C0H5.A03(C0DR.A01(context, str), AnonymousClass001.A0x(), false), this.A00);
                    } catch (Exception e) {
                        AnonymousClass119 anonymousClass119 = this.A08;
                        if (anonymousClass119 != null) {
                            anonymousClass119.CqO(AbstractC10760Rg.A0L(e, "Exception checking identity of package=", str, ": "));
                        }
                    }
                }
            }
            if (zA01) {
                AnonymousClass119 anonymousClass1192 = this.A08;
                String str2 = this.A01;
                if (anonymousClass1192 != null) {
                    AbstractC07730Ca.A02(context, intentA04, anonymousClass1192, str2);
                    return intentA04;
                }
                try {
                    AbstractC07730Ca.A03(context, intentA04, str2);
                } catch (C0FY unused) {
                }
            }
        }
        return intentA04;
    }

    @Override // p000X.AnonymousClass103
    public /* bridge */ /* synthetic */ void A06(Bundle bundle, ClassLoader classLoader) {
        super.A06(bundle, classLoader);
    }

    @Override // p000X.AnonymousClass103
    public /* bridge */ /* synthetic */ void A07(AbstractC18500mL abstractC18500mL) {
        super.A07(abstractC18500mL);
    }

    public void A0D(Intent intent, ClassLoader classLoader) {
        super.A05(intent, classLoader);
    }
}
