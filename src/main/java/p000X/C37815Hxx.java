package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.pages.common.requesttime.shared.cancelappointment.RejectAppointmentActivity;
import com.facebook.widget.text.BetterButton;

/* renamed from: X.Hxx */
/* loaded from: classes8.dex */
public final class C37815Hxx extends C45I {

    /* renamed from: $t */
    public final int f2224$t;
    public final Object A00;
    public final String A01;

    public C37815Hxx(String str, Object obj, int i) {
        this.f2224$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4;
        C38110I7z c38110I7z;
        C38110I7z c38110I7z2;
        C38039I5g c38039I5gA0w;
        C38110I7z c38110I7z3;
        C38039I5g c38039I5gA0w2;
        String strA0t;
        C38110I7z c38110I7z4;
        C38039I5g c38039I5gA0w3;
        C38039I5g c38039I5gA0w4;
        if (this.f2224$t != 0) {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            String strA0t2 = null;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && ht4.A0T(C38110I7z.class, -344852347) != null && (c38110I7z = (C38110I7z) ht4.A0T(C38110I7z.class, -344852347)) != null && c38110I7z.A0w() != null && (c38110I7z2 = (C38110I7z) ht4.A0T(C38110I7z.class, -344852347)) != null && (c38039I5gA0w = c38110I7z2.A0w()) != null) {
                EnumC39976Ixx enumC39976Ixx = EnumC39976Ixx.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                if (c38039I5gA0w.A0h(enumC39976Ixx, 81273360) != null) {
                    C38110I7z c38110I7z5 = (C38110I7z) ht4.A0T(C38110I7z.class, -344852347);
                    if (((c38110I7z5 == null || (c38039I5gA0w4 = c38110I7z5.A0w()) == null) ? null : c38039I5gA0w4.A0h(enumC39976Ixx, 81273360)) == EnumC39976Ixx.SMS && (c38110I7z3 = (C38110I7z) ht4.A0T(C38110I7z.class, -344852347)) != null && (c38039I5gA0w2 = c38110I7z3.A0w()) != null && (strA0t = c38039I5gA0w2.A0t(-1711529327)) != null && strA0t.length() != 0 && (c38110I7z4 = (C38110I7z) ht4.A0T(C38110I7z.class, -344852347)) != null && (c38039I5gA0w3 = c38110I7z4.A0w()) != null) {
                        strA0t2 = c38039I5gA0w3.A0t(-1711529327);
                    }
                }
            }
            RejectAppointmentActivity.A1B((RejectAppointmentActivity) this.A00, this.A01, strA0t2);
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        if (this.f2224$t == 0) {
            C39223Ijg c39223Ijg = (C39223Ijg) this.A00;
            CallerContext callerContext = C39223Ijg.A08;
            BetterButton betterButton = c39223Ijg.A07;
            if (betterButton == null) {
                C24750yX.A0O("actionButton");
                throw C0RU.createAndThrow();
            }
            betterButton.setText(this.A01);
        }
    }
}
