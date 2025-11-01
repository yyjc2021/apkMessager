package p000X;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Set;

/* renamed from: X.4JG, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4JG implements C0LK {
    public final Set A01 = AbstractC061004r.A0G(new String[]{"FamilyAppsUserValuesProvider", "FirstPartyUserValuesProvider/user_values"});
    public final Set A00 = AbstractC061104s.A00(AbstractC061004r.A0G(new String[]{"m.facebook.com", "com.whatsapp"}), AbstractC28621Fn.A00);

    public static final void A00(C4SF c4sf, C4JG c4jg, String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(c4jg.A01(), "mobile_privacy_uii_detection_data_read");
        if (c62112rgA0A.isSampled()) {
            C4PP c4pp = new C4PP();
            c4pp.A07(AbstractC93724aA.A00(1096), str);
            c4pp.A07("access_handler_info", str2);
            c4pp.A07("originating_app_referrer", str3);
            c62112rgA0A.A7h(c4pp, "deep_link_payload");
            C4PO c4po = new C4PO();
            C4SH c4sh = C4SH.DEEPLINK;
            c4po.A01(c4sh, "framework_name");
            c62112rgA0A.A7h(c4po, "data_source_info");
            c62112rgA0A.A5q(c4sh, "data_source_common_name");
            c62112rgA0A.A5q(c4sf, "cross_app_data_access_context");
            c62112rgA0A.Beo();
        }
    }

    public InterfaceC12540aG A01() {
        return (InterfaceC12540aG) ((C4S5) this).A01.A00.get();
    }

    public boolean A02() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324569942218444L);
    }

    @Override // p000X.C0LK
    public void BjO(Context context, ProviderInfo providerInfo, Cursor cursor, Uri uri) {
        C0H5 c0h5A01;
        String strA05;
        String strValueOf;
        C24750yX.A0G(uri, 0);
        C24750yX.A0J(providerInfo, context);
        if (!A02() || cursor == null) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(A01(), "mobile_privacy_uii_detection_data_read");
        if (c62112rgA0A.isSampled()) {
            Set set = this.A01;
            Object objA0X = AbstractC12100Xa.A0X(C18O.A0w(C24750yX.A03(uri), ".", 0));
            if (objA0X == null) {
                objA0X = "";
            }
            if (set.contains(objA0X) || (c0h5A01 = C0H4.A01(context, null, null, DexStore.DAYS_TO_MS_FACTOR, 0L)) == null || (strA05 = c0h5A01.A05()) == null || !AbstractC28621Fn.A00.contains(C24750yX.A04(strA05))) {
                return;
            }
            C4PN c4pn = new C4PN();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String[] columnNames = cursor.getColumnNames();
            if (cursor.moveToFirst()) {
                C24750yX.A0F(columnNames);
                for (String str : columnNames) {
                    sbA0k.append(str);
                    sbA0k.append(":");
                    int columnIndex = cursor.getColumnIndex(str);
                    try {
                        try {
                            try {
                                strValueOf = cursor.getString(columnIndex);
                                C24750yX.A0F(strValueOf);
                            } catch (Exception unused) {
                                strValueOf = String.valueOf(cursor.getInt(columnIndex));
                            }
                        } catch (Exception unused2) {
                            strValueOf = String.valueOf(cursor.getLong(columnIndex));
                        }
                    } catch (Exception unused3) {
                        strValueOf = "";
                    }
                    sbA0k.append(strValueOf);
                    sbA0k.append(";");
                }
            }
            cursor.moveToFirst();
            c4pn.A07("key_value_pairs", C24750yX.A03(sbA0k));
            c4pn.A07("storage_url", uri.toString());
            c4pn.A07("origin_class_name", ((PackageItemInfo) providerInfo).name);
            c4pn.A07("origin_authority", providerInfo.authority);
            c4pn.A07("caller_app_identity", strA05);
            c62112rgA0A.A7h(c4pn, "android_shared_storage_payload");
            c62112rgA0A.A5q(C4SH.SHAREDSTORAGE, "data_source_common_name");
            c62112rgA0A.A5q(C4SF.WRITE, "cross_app_data_access_context");
            C4PO c4po = new C4PO();
            c4po.A01(C4SH.CONTENTPROVIDER, "framework_name");
            c62112rgA0A.A7h(c4po, "data_source_info");
            c62112rgA0A.Beo();
        }
    }
}
