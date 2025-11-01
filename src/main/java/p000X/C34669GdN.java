package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.GdN */
/* loaded from: classes7.dex */
public final class C34669GdN implements CallerContextable {
    public static final String __redex_internal_original_name = "LegacyMigSegmentedTabsSpec";

    /* JADX WARN: Removed duplicated region for block: B:103:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2GI A00(C41681s6 c41681s6, MigColorScheme migColorScheme, CharSequence charSequence, Integer num, Integer num2, List list, List list2, int i, int i2, int i3, boolean z, boolean z2) {
        boolean z3;
        int i4;
        boolean zA1Y = AbstractC22357AkI.A1Y(charSequence);
        ShapeDrawable shapeDrawableA05 = z ? AbstractC50172Iv.A05(49.0f, migColorScheme.Aoq()) : null;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (list == null || i3 >= list.size()) {
            z3 = false;
        } else {
            z3 = true;
            if (list.get(i3) == null) {
            }
        }
        boolean z4 = (list2 == null || i3 >= list2.size() || list2.get(i3) == null) ? false : true;
        Object objA2N = null;
        drawable = null;
        Drawable drawable = null;
        if (z3) {
            if (list2 != null && i3 < list2.size()) {
                drawable = (Drawable) list2.get(i3);
            }
            Uri uri = (Uri) list.get(i3);
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2P(uri);
            c53eA06.A2T(C32026Exm.A0G);
            if (num != null) {
                c53eA06.A19(num.intValue());
            }
            if (num2 != null) {
                int iIntValue = num2.intValue();
                c53eA06.A1J(iIntValue);
                c53eA06.A1y(AnonymousClass277.END, iIntValue / 2);
            }
            if (drawable != null) {
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A08(drawable, InterfaceC84623wX.A01);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
            }
            c53eA06.A0D();
            objA2N = c53eA06.A00;
        } else {
            if (!z4) {
                i4 = i2;
                C89744Gn c89744GnA0F = c41681s6.A0F(C32026Exm.class, "LegacyMigSegmentedTabs", AnonymousClass001.A1Z(i3));
                C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, charSequence, zA1Y);
                c2heA0i.A2o(C29T.A0E);
                c2heA0i.A2n(!z2 ? z ? C29V.A09 : C29V.A0B : C29V.A05);
                c2heA0i.A2p(migColorScheme);
                c2heA0i.A2M(z2);
                c2heA0i.A10(i4);
                AbstractC165617oR.A1C(c2heA0i, EnumC45451zD.A07);
                c2heA0i.A2Q();
                c2heA0i.A1x(AnonymousClass277.ALL, AbstractC22353AkE.A01());
                c2heA0i.A1a(c89744GnA0F);
                c2heA0i.A1Q(null);
                AbstractC165607oQ.A1M(c2heA0i);
                c2heA0i.A2J(z);
                c2heA0i.A2g(1);
                if (i > 0) {
                    c2heA0i.A1J(i);
                }
                builderA0x.add((Object) c2heA0i.A2N());
                C2GK c2gkA05 = C2GI.A05(c41681s6);
                c2gkA05.A2Q(builderA0x.build());
                c2gkA05.A1Q(shapeDrawableA05);
                if (objA2N != null) {
                    c2gkA05.A10(i2);
                }
                c2gkA05.A0D();
                C2GI c2gi = c2gkA05.A01;
                C24750yX.A0C(c2gi);
                return c2gi;
            }
            Drawable drawable2 = (Drawable) list2.get(i3);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, zA1Y ? 1 : 0);
            c49312FhA05.A2S(drawable2);
            if (num != null) {
                c49312FhA05.A19(num.intValue());
            }
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                c49312FhA05.A1J(iIntValue2);
                c49312FhA05.A1y(AnonymousClass277.END, iIntValue2 / 2);
            }
            objA2N = c49312FhA05.A2N();
        }
        C24750yX.A0C(objA2N);
        builderA0x.add(objA2N);
        i4 = 0;
        C89744Gn c89744GnA0F2 = c41681s6.A0F(C32026Exm.class, "LegacyMigSegmentedTabs", AnonymousClass001.A1Z(i3));
        C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, charSequence, zA1Y);
        c2heA0i2.A2o(C29T.A0E);
        c2heA0i2.A2n(!z2 ? z ? C29V.A09 : C29V.A0B : C29V.A05);
        c2heA0i2.A2p(migColorScheme);
        c2heA0i2.A2M(z2);
        c2heA0i2.A10(i4);
        AbstractC165617oR.A1C(c2heA0i2, EnumC45451zD.A07);
        c2heA0i2.A2Q();
        c2heA0i2.A1x(AnonymousClass277.ALL, AbstractC22353AkE.A01());
        c2heA0i2.A1a(c89744GnA0F2);
        c2heA0i2.A1Q(null);
        AbstractC165607oQ.A1M(c2heA0i2);
        c2heA0i2.A2J(z);
        c2heA0i2.A2g(1);
        if (i > 0) {
        }
        builderA0x.add((Object) c2heA0i2.A2N());
        C2GK c2gkA052 = C2GI.A05(c41681s6);
        c2gkA052.A2Q(builderA0x.build());
        c2gkA052.A1Q(shapeDrawableA05);
        if (objA2N != null) {
        }
        c2gkA052.A0D();
        C2GI c2gi2 = c2gkA052.A01;
        C24750yX.A0C(c2gi2);
        return c2gi2;
    }
}
