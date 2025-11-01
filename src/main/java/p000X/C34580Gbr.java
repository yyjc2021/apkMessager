package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.implementations.plugins.core.openurl.BloksOpenURLImplementation;
import com.facebook.common.dextricks.Constants;
import com.facebook.secure.intentswitchoff.ActivityIntentSwitchOffDI;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Gbr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34580Gbr implements InterfaceC44628Kzm {
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ C0K4 A03;
    public final /* synthetic */ C0K4 A04;
    public final /* synthetic */ C0K4 A05;
    public final /* synthetic */ C0K4 A06;
    public final /* synthetic */ C0K4 A07;
    public final /* synthetic */ C0K4 A08;
    public final /* synthetic */ C0K4 A09;
    public final /* synthetic */ C0K4 A0A;
    public final /* synthetic */ C0K4 A0B;

    public C34580Gbr(Uri uri, C36624HaZ c36624HaZ, String str, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44, C0K4 c0k45, C0K4 c0k46, C0K4 c0k47, C0K4 c0k48, C0K4 c0k49) {
        this.A00 = uri;
        this.A01 = c36624HaZ;
        this.A03 = c0k4;
        this.A09 = c0k42;
        this.A04 = c0k43;
        this.A02 = str;
        this.A05 = c0k44;
        this.A0A = c0k45;
        this.A08 = c0k46;
        this.A07 = c0k47;
        this.A0B = c0k48;
        this.A06 = c0k49;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) throws JSONException {
        Intent intentAddCategory;
        C10E c10eA0F;
        String string;
        C24750yX.A0G(context, 0);
        ActivityIntentSwitchOffDI activityIntentSwitchOffDI = (ActivityIntentSwitchOffDI) ECJ.A0d(this.A03);
        Uri uri = this.A00;
        String packageName = context.getPackageName();
        C17I c17i = ((AnonymousClass114) activityIntentSwitchOffDI).A00;
        if (c17i.D7W() && c17i.Aj4().containsKey("com.facebook.bloks.messenger.implementations.plugins.core.openurl.BloksOpenURLImplementation") && ((C0D4) c17i.Aj4().get("com.facebook.bloks.messenger.implementations.plugins.core.openurl.BloksOpenURLImplementation")).A01(uri.getScheme(), uri.getAuthority()) != C0RG.A00) {
            C56332fO c56332fOA00 = FhI.A00(AbstractC93734aB.A0J(activityIntentSwitchOffDI.A00));
            if (C0JZ.A00(c56332fOA00)) {
                c56332fOA00.A0C("app_name", AbstractC10760Rg.A0k(packageName, "/", "com.facebook.bloks.messenger.implementations.plugins.core.openurl.BloksOpenURLImplementation"));
                c56332fOA00.A0C("scheme", uri.getScheme());
                c56332fOA00.A0C("authority", uri.getAuthority());
                c56332fOA00.A0C("path", new C0Ha().A03(uri, AnonymousClass089.A04).A00);
                c56332fOA00.Beo();
                return;
            }
            return;
        }
        String scheme = uri.getScheme();
        String strA04 = scheme != null ? C24750yX.A04(scheme) : null;
        C36624HaZ c36624HaZ = this.A01;
        C56332fO c56332fOA03 = C56332fO.A03(C273418w.A03(AbstractC93734aB.A0X()));
        String str = c36624HaZ.A0B;
        String string2 = "";
        if (str != null && str.length() != 0) {
            JSONObject jSONObjectA18 = C18N.A18(str);
            if (jSONObjectA18.has("callsite") && (string = jSONObjectA18.getString("callsite")) != null && string.length() != 0) {
                JSONObject jSONObjectA182 = C18N.A18(jSONObjectA18.getString("callsite"));
                if (jSONObjectA182.has(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE)) {
                    string2 = jSONObjectA182.getString(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
                }
            }
        }
        String strA03 = C24750yX.A03(uri);
        Locale locale = Locale.ROOT;
        String strA1B = AbstractC93734aB.A1B(locale, strA03);
        Set set = BloksOpenURLImplementation.A00;
        boolean z = false;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (C24750yX.A0W(AnonymousClass001.A0h(it), 1, strA1B)) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        String scheme2 = uri.getScheme();
        if (!z && C0JZ.A00(c56332fOA03) && scheme2 != null) {
            c56332fOA03.A0C("sanitized_url", scheme2);
            c56332fOA03.A0C(Property.SYMBOL_Z_ORDER_SOURCE, AbstractC10760Rg.A0o("com.facebook.bloks.messenger.implementations.plugins.core.openurl.BloksOpenURLImplementation", "3rdpartyschemas", string2, ';', ';'));
            c56332fOA03.Beo();
        }
        if (strA04 != null && strA04.equals("tel")) {
            if (uri.getSchemeSpecificPart() != null) {
                try {
                    Uri uriA04 = C0C4.A04(AbstractC10760Rg.A0b(uri.getScheme(), uri.getSchemeSpecificPart(), ':'));
                    if (uriA04 != null) {
                        ((C06I) ECJ.A0d(this.A09)).A03().A0B(context, new Intent("android.intent.action.DIAL", uriA04));
                        return;
                    }
                    return;
                } catch (SecurityException | UnsupportedOperationException unused) {
                    return;
                }
            }
            return;
        }
        String authority = uri.getAuthority();
        String strA1B2 = authority != null ? AbstractC93734aB.A1B(locale, authority) : null;
        if (strA04 == null || strA04.length() == 0 || strA1B2 == null || strA1B2.length() == 0) {
            return;
        }
        Intent intentA02 = AbstractC83583uP.A02(context, null, uri.toString());
        if (intentA02 == null) {
            intentA02 = AbstractC83583uP.A02(context, null, AbstractC10760Rg.A0k(strA04, "://", strA1B2));
        }
        List listA0l = AbstractC12100Xa.A0l(AbstractC12100Xa.A0i(((EN6) ECJ.A0d(this.A04)).A01()));
        String str2 = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0l) {
            if (AbstractC18140lj.A0d(str2, (String) obj, false)) {
                arrayListA0t.add(obj);
            }
        }
        boolean zEquals = "fb-messenger".equals(strA04);
        if ((zEquals || "fb-messenger-secure".equals(strA04)) && !(arrayListA0t.isEmpty() && intentA02 == null)) {
            intentAddCategory = AbstractC76803hP.A03().setData(uri).addFlags(268435456).addFlags(Constants.LOAD_RESULT_PGO).addCategory("android.intent.category.DEFAULT");
            C24750yX.A0C(intentAddCategory);
            if (zEquals) {
                intentAddCategory.setAction("com.facebook.orca.notify.SECURE_VIEW");
            } else if (!"fb-messenger-secure".equals(strA04)) {
                return;
            } else {
                intentAddCategory.setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE");
            }
            c10eA0F = AbstractC93754aD.A0c((C273418w) this.A09.getValue()).A0F("MESSENGER_BLOKS_URI_MODULE");
        } else if ("fb".equals(strA04)) {
            intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.DEFAULT").addCategory("android.intent.category.BROWSABLE");
            C24750yX.A0C(intentAddCategory);
            c10eA0F = (C10E) ((C06I) ECJ.A0d(this.A09)).A06.get();
        } else {
            C0K4 c0k4 = this.A05;
            ((C273418w) c0k4.getValue()).get();
            Uri uriA00 = GST.A00(uri);
            C24750yX.A0C(uriA00);
            if (AbstractC33113FkC.A00(uriA00)) {
                ((G9U) ECJ.A0d(c0k4)).A00(context, GST.A00(uri));
                return;
            }
            C0K4 c0k42 = this.A0A;
            ((C273418w) c0k42.getValue()).get();
            String host = uri.getHost();
            if ((AbstractC93724aA.A00(214).equalsIgnoreCase(host) || AbstractC93724aA.A00(213).equalsIgnoreCase(host)) && C18N.A1X((InterfaceC88924Cq) ECJ.A0d(this.A08), 72339614475487497L)) {
                ((G9V) ECJ.A0d(c0k42)).A00(context, uri);
                return;
            }
            C0K4 c0k43 = this.A07;
            ((C273418w) c0k43.getValue()).get();
            if (C7UR.A00(uri)) {
                FbUserSession fbUserSession = C19p.A07;
                ((C34148G9i) ECJ.A0d(c0k43)).A00(context, uri, C1BN.A06((InterfaceC90234Iy) this.A0B.getValue()));
                return;
            }
            if (intentA02 != null || (!"https".equals(strA04) && !"http".equals(strA04))) {
                intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.DEFAULT").addCategory("android.intent.category.BROWSABLE");
                C24750yX.A0C(intentAddCategory);
                c10eA0F = ((C06I) ECJ.A0d(this.A09)).A03();
            } else if (!GST.A04(uri)) {
                FbUserSession fbUserSession2 = C19p.A07;
                ((GTB) this.A06.getValue()).A0D(context, uri, C1BN.A06((InterfaceC90234Iy) this.A0B.getValue()), EnumC93794aH.A1V);
                return;
            } else {
                intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.DEFAULT");
                C24750yX.A0C(intentAddCategory);
                c10eA0F = ((C06I) ECJ.A0d(this.A09)).A02();
            }
        }
        c10eA0F.A0B(context, intentAddCategory);
    }
}
