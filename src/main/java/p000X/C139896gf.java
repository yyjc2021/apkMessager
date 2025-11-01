package p000X;

import android.net.Uri;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139896gf {
    public static final C139896gf A00 = new C139896gf();
    public static final List A01 = AbstractC16250gj.A1H("directory_title", "directory_section_type", "directory_item_id");

    public final boolean A00(Uri uri) {
        if (C24750yX.areEqual(uri.getAuthority(), "facebook.com") || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("m.", "facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("m.", "alpha.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("m.", "beta.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("m.", "prod.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("mbasic.", "facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("mbasic.", "alpha.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("mbasic.", "beta.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("mbasic.", "prod.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("www.", "facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("www.", "alpha.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("www.", "beta.facebook.com")) || C24750yX.areEqual(uri.getAuthority(), AbstractC10760Rg.A0Z("www.", "prod.facebook.com"))) {
            return uri.getQueryParameterNames().containsAll(A01) || uri.getQueryParameterNames().contains("profile_field_type");
        }
        return false;
    }

    @NeverInline
    public final boolean A01(Uri uri) {
        C272118f.A01(69011);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342711147111467L)) {
            return A00(uri);
        }
        return false;
    }
}
