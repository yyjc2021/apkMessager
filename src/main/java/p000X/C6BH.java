package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6BH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BH implements InterfaceC163217k5 {
    public final Context A00;
    public final C273418w A01;

    public C6BH(Context context) {
        this.A00 = context;
        this.A01 = C273318u.A01(context, 65552);
    }

    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(final C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        C24750yX.A0G(c6ba, 1);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A01.A00.get());
        if (!(interfaceC164647mX instanceof C5W2)) {
            return interfaceC164647mX;
        }
        final C5W2 c5w2 = (C5W2) interfaceC164647mX;
        return (InterfaceC164647mX) C6E1.A00(AbstractC130916Dv.A00(new InterfaceC162707jE() { // from class: X.6E2
            @Override // p000X.InterfaceC162707jE
            public /* bridge */ /* synthetic */ Object get() {
                SpannableStringBuilder spannableStringBuilder;
                C6BA c6ba2 = c6ba;
                C5W2 c5w22 = c5w2;
                String strAMf = c6ba2.AMf(c5w22.A03);
                C24750yX.A0C(strAMf);
                FbUserSession fbUserSession2 = fbUserSessionA06;
                C6BH c6bh = this;
                C130946Dy c130946Dy = C130946Dy.A00;
                C130956Dz c130956Dz = (C130956Dz) c5w22.B09(c130946Dy);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(c130956Dz != null ? c130956Dz.A00 : Spannable.Factory.getInstance().newSpannable(AbstractC18130li.A0A(strAMf).toString()));
                Context context = c6bh.A00;
                C24750yX.A0G(fbUserSession2, 0);
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324539877119654L)) {
                    return c5w22;
                }
                if (spannableStringBuilder2 instanceof Editable) {
                    spannableStringBuilder = spannableStringBuilder2;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilder2 instanceof Spannable ? spannableStringBuilder2 : new SpannableString(spannableStringBuilder2));
                }
                spannableStringBuilder.insert(0, (CharSequence) "_");
                Drawable drawable = context.getDrawable(C01892.fb_ic_face_happy_filled_24);
                if (drawable == null) {
                    throw AnonymousClass001.A0O();
                }
                spannableStringBuilder.setSpan(new C37180Hjy(drawable), 0, 1, 33);
                C113905Vz c113905Vz = new C113905Vz(c5w22);
                c113905Vz.A01(c130946Dy, new C130956Dz(spannableStringBuilder2));
                return new C5W2(c113905Vz);
            }
        }, ZonePolicy.A0F), C0RG.A0H);
    }
}
