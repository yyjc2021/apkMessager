package p000X;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Ncl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48889Ncl implements Observer {

    /* renamed from: $t */
    public final int f2862$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C48889Ncl(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2862$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A04 = str;
        this.A01 = obj4;
        this.A03 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws Throwable {
        int i;
        if (this.f2862$t != 0) {
            NPO npo = (NPO) obj;
            Throwable th = npo.A02;
            boolean z = th instanceof OKA;
            if (!z || ((i = ((OKA) th).code) != 7 && i != 9 && i != 13)) {
                if (z && ((OKA) th).code == 104) {
                    return;
                }
                ((LLs) this.A00).A02.postValue(NPO.A00(npo, Boolean.valueOf(NPO.A07(npo))));
                return;
            }
            LLs lLs = (LLs) this.A00;
            lLs.A02.removeSource((LiveData) this.A02);
            ND8 nd8 = (ND8) lLs.A04.getValue();
            if (nd8 != null) {
                Object obj2 = nd8.A01;
                C06D.A02(obj2);
                C48701NLn c48701NLn = ((C48371N0o) obj2).A03;
                if (c48701NLn != null) {
                    c48701NLn.A01();
                }
            }
            lLs.A02((Bundle) this.A03, this.A04, ((C48643NDz) this.A01).A07);
            return;
        }
        MX4 mx4 = (MX4) obj;
        C24750yX.A0G(mx4, 0);
        AbstractC44810L6p.A19(this, this.A01);
        Throwable th2 = mx4.A01;
        boolean zA1T = AnonymousClass001.A1T(th2);
        NG9 ng9 = (NG9) this.A00;
        C99434ki c99434ki = ng9.A0J;
        String str = ng9.A07.A03.A03;
        EnumC99524kr enumC99524kr = EnumC99524kr.A06;
        if (zA1T) {
            String str2 = this.A04;
            EnumC46598MHg enumC46598MHg = (EnumC46598MHg) this.A02;
            C24750yX.A0G(c99434ki, 0);
            AbstractC22360AkL.A1N(str, enumC46598MHg);
            C99544kt c99544kt = new C99544kt(C0RG.A0u, C0RG.A08, C0RG.A00, C0RG.A01, str);
            c99544kt.A01("data_type", enumC99524kr.value);
            c99544kt.A01("ent_id", str2);
            c99544kt.A01(Property.SYMBOL_Z_ORDER_SOURCE, enumC46598MHg.value);
            AbstractC44810L6p.A1D(c99544kt, c99434ki);
            ((C48372N0p) this.A03).A01();
            return;
        }
        String str3 = this.A04;
        EnumC46598MHg enumC46598MHg2 = (EnumC46598MHg) this.A02;
        String message = th2 != null ? th2.getMessage() : null;
        C24750yX.A0G(c99434ki, 0);
        AbstractC22360AkL.A1N(str, enumC46598MHg2);
        C99544kt c99544kt2 = new C99544kt(C0RG.A0u, C0RG.A08, C0RG.A00, C0RG.A0C, str);
        c99544kt2.A01("data_type", enumC99524kr.value);
        c99544kt2.A01("ent_id", str3);
        c99544kt2.A01(TraceFieldType.Error, message);
        c99544kt2.A01(Property.SYMBOL_Z_ORDER_SOURCE, enumC46598MHg2.value);
        AbstractC44810L6p.A1D(c99544kt2, c99434ki);
    }
}
