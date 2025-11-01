package p000X;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.bugreporter.core.model.BugReportExtraDataInternal;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Failed;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Skipped;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Success;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Npo */
/* loaded from: classes9.dex */
public final class C49515Npo implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "BugReportUploadMethod";
    public Context A00;
    public Context A01;
    public AnonymousClass067 A02;
    public C0M4 A03;
    public C1Ae A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;

    public static final List A00(String str, String str2, List list) {
        String strLocaleSafe;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            File fileA0G = AnonymousClass001.A0G(((BugReportAttachment) obj).A03);
            if (fileA0G.exists() && fileA0G.canRead() && (strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s-%d.%s", str, Integer.valueOf(i), str2)) != null) {
                arrayListA0t.add(strLocaleSafe);
            }
            i = i2;
        }
        return arrayListA0t;
    }

    public static final C03R A01(List list) {
        C24750yX.A0G(list, 0);
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
        for (Object obj : list) {
            File fileA0G = AnonymousClass001.A0G(((BugReportAttachment) obj).A03);
            linkedHashMapA0s.put(obj, (fileA0G.exists() && fileA0G.canRead()) ? MGZ.A07 : MGZ.A03);
        }
        List listA0J = AbstractC20990qt.A0J(linkedHashMapA0s);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj2 : listA0J) {
            if (((C03R) obj2).second == MGZ.A07) {
                arrayListA0t.add(obj2);
            } else {
                arrayListA0t2.add(obj2);
            }
        }
        return C18N.A17(arrayListA0t, arrayListA0t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0101  */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.lang.Object, org.json.JSONObject] */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) throws JSONException, IOException {
        String str;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        File fileA0g;
        String str2;
        String serial;
        MWG mwg = (MWG) obj;
        if (mwg == null) {
            throw AnonymousClass001.A0L("BugReportUploadParams is null");
        }
        boolean zA00 = C1XO.A00();
        String str3 = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
        String str4 = str3;
        C06T c06tA02 = this.A02.A02();
        c06tA02.A0A(C06U.A00());
        C06T.A00(c06tA02, mwg.A0X, "log");
        C06T.A00(c06tA02, "json-strings", "format");
        boolean zEquals = ConstantsKt.CAMERA_ID_FRONT.equals(str3);
        if (zEquals || mwg.A0o) {
            str3 = mwg.A0n;
        }
        C06T.A00(c06tA02, str3, "user_identifier");
        C06T.A00(c06tA02, String.valueOf(System.currentTimeMillis() / 1000), "client_time");
        String str5 = mwg.A0P;
        if (str5 != null) {
            C06T.A00(c06tA02, str5, "claim");
        }
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        String str6 = mwg.A0g;
        if (str6 != null) {
            C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w2.A0r("t1", str6);
            c2l6A0w.A0i(c2l6A0w2, "Related Tasks");
        }
        c2l6A0w.A0r("Git_Hash", mwg.A0a);
        String str7 = mwg.A0Z;
        if (str7 != null) {
            c2l6A0w.A0r("Git_Branch", str7);
        }
        String str8 = mwg.A0N;
        if (str8 != null) {
            c2l6A0w.A0r("Build_Time", str8);
        }
        String str9 = mwg.A0h;
        c2l6A0w.A0r("Report_ID", str9);
        c2l6A0w.A0r("client_server_join_key", mwg.A0Q);
        if (!zA00) {
            c2l6A0w.A0r("Build_Num", mwg.A0M);
        }
        if (zA00) {
            String strA18 = Build.DISPLAY;
            C24750yX.A0F(strA18);
            int iA05 = AbstractC18130li.A05(strA18, ' ', AbstractC44810L6p.A02(strA18, 0) - 1);
            if (iA05 >= 0) {
                strA18 = AbstractC93734aB.A18(strA18, iA05 + 1);
            }
            c2l6A0w.A0r("Build_Num", strA18);
            c2l6A0w.A0r("OS_Version", strA18);
            C47674MmK c47674MmK = (C47674MmK) C273418w.A0D(this.A09);
            String str10 = XplatRemoteAsset.UNKNOWN;
            if (AbstractC08530Ft.A00(c47674MmK.A00, "android.permission.READ_PHONE_STATE") == 0) {
                serial = Build.getSerial();
                if (serial != null) {
                }
                c2l6A0w.A0r("Device_Serial", str10);
                if (!XplatRemoteAsset.UNKNOWN.equals(str10)) {
                    c2l6A0w.A0r("Continuous Logging URL", AbstractC10760Rg.A11("https://www.internalfb.com/intern/scuba/query/?dataset=aloha_logcat_logs_parsed&drillstate=%7B%22purposes%22%3A[]%2C%22sampleCols%22%3A[%22everstore_handle%22%2C%22userid%22%2C%22start_time%22%2C%22ds%22%2C%22end_time%22%2C%22device_identifier%22%2C%22trait_checker_tags%22%2C%22trait_checker_reasons%22%2C%22cluster_region%22]%2C%22cols%22%3A[]%2C%22derivedCols%22%3A[]%2C%22mappedCols%22%3A[]%2C%22enumCols%22%3A[]%2C%22hideEmptyColumns%22%3Afalse%2C%22session_properties%22%3A%22%22%2C%22smc_override%22%3A%22%22%2C%22start%22%3A%22-1%20day%22%2C%22end%22%3A%22now%22%2C%22timezone%22%3A%22America%2FLos_Angeles%22%2C%22num_samples%22%3A%22100%22%2C%22aggregateList%22%3A[]%2C%22param_dimensions%22%3A[]%2C%22modifiers%22%3A[]%2C%22order%22%3A%22none%22%2C%22order_desc%22%3Atrue%2C%22filterMode%22%3A%22DEFAULT%22%2C%22constraints%22%3A[[%7B%22column%22%3A%22device_identifier%22%2C%22op%22%3A%22eq%22%2C%22value%22%3A[%22[%5C%22", str10, "%5C%22]%22]%7D%2C%7B%22column%22%3A%22start_time%22%2C%22op%22%3A%22gt%22%2C%22value%22%3A[%22[%5C%220%5C%22]%22]%7D%2C%7B%22column%22%3A%22end_time%22%2C%22op%22%3A%22lt%22%2C%22value%22%3A[%22[%5C%22", "%5C%22]%22]%7D]]%2C%22c_constraints%22%3A[[]]%2C%22b_constraints%22%3A[[]]%2C%22metrik_view_params%22%3A%7B%22should_use_legacy_colors%22%3Afalse%2C%22columns_skip_formatting%22%3A[]%2C%22width%22%3A%22100%25%22%2C%22height%22%3A%22100%25%22%2C%22tableID%22%3A%22aloha_logcat_logs_parsed%22%2C%22format_tooltip_in_percent%22%3Afalse%2C%22use_y_axis_hints_as_limits%22%3Atrue%2C%22has_dynamic_context_menu%22%3Atrue%2C%22has_context_menu%22%3Afalse%2C%22legend_mode%22%3A%22nongrid%22%2C%22connect_nulls%22%3Atrue%2C%22timezone_offset%22%3A420%2C%22timezone%22%3A%22America%2FLos_Angeles%22%2C%22y_min_hint%22%3A0%2C%22should_render_plugins_menu%22%3Afalse%7D%7D&pool=presto%3Aaloha&view=samples_client&normalized=1621523147", Calendar.getInstance().getTimeInMillis() / 1000));
                }
                c2l6A0w.A0r("Owners_userid", mwg.A0f);
            } else {
                serial = XplatRemoteAsset.UNKNOWN;
            }
            str10 = serial;
            c2l6A0w.A0r("Device_Serial", str10);
            if (!XplatRemoteAsset.UNKNOWN.equals(str10)) {
            }
            c2l6A0w.A0r("Owners_userid", mwg.A0f);
        } else {
            c2l6A0w.A0r("OS_Version", Build.VERSION.RELEASE);
        }
        c2l6A0w.A0n("m_target_sdk_version", this.A00.getApplicationInfo().targetSdkVersion);
        c2l6A0w.A0r("Manufacturer", Build.MANUFACTURER);
        c2l6A0w.A0r("Model", Build.MODEL);
        c2l6A0w.A0r("Carrier", ((TelephonyManager) C273418w.A0D(this.A0A)).getNetworkOperatorName());
        C273418w.A0G(this.A07);
        Locale locale = Locale.getDefault();
        Locale locale2 = Locale.US;
        c2l6A0w.A0r("Device Locale", locale.getDisplayName(locale2));
        c2l6A0w.A0r("App Locale", ((C1D3) C273418w.A0D(this.A07)).A04().getDisplayName(locale2));
        Object obj2 = ((C1FG) C273418w.A0D(this.A08)).A00.get();
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        c2l6A0w.A0r("LanguagePacksDisabled", AnonymousClass001.A1U(obj2) ? "True" : "False");
        C0M4 c0m4 = this.A03;
        if (C18N.A1X(C18N.A0N(c0m4), 2342153590449635984L)) {
            AbstractC44810L6p.A1I(AbstractC93744aC.A0f(this.A04, 65552));
            C47906MqG c47906MqG = (C47906MqG) C273418w.A0D(this.A06);
            String str11 = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
            StringBuilder sbA0o = AnonymousClass001.A0o("https://our.intern.facebook.com/intern/feedtools/feed_debugger?uid=");
            sbA0o.append(str11);
            sbA0o.append("&start_time=");
            C0M4 c0m42 = c47906MqG.A01.A00;
            long jA0F = C18P.A0F(c0m42);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            C0M4 c0m43 = c47906MqG.A00;
            sbA0o.append(jA0F - timeUnit.toMillis(C18N.A0B(C18N.A0N(c0m43), 36592056212717926L)));
            sbA0o.append("&end_time=");
            sbA0o.append(C18P.A0F(c0m42) + timeUnit.toMillis(C18N.A0B(C18N.A0N(c0m43), 36592056212783463L)));
            c2l6A0w.A0r("Feed Debugger", C24750yX.A03(sbA0o));
        }
        c2l6A0w.A0r("Sent_On_Retry", mwg.A0q ? "True" : "False");
        c2l6A0w.A0r("Creation_Time", mwg.A0S);
        c2l6A0w.A0r("Send_Time", Calendar.getInstance().getTime().toString());
        c2l6A0w.A0r("Timed_Out_Attachments", mwg.A0m);
        c2l6A0w.A0r("App_Session_Id", mwg.A0L);
        c2l6A0w.A0r("Loom Trace Id", mwg.A0b);
        c2l6A0w.A0n("Feed_UI_Count", mwg.A02);
        c2l6A0w.A0n("Feed_Pool_Count", mwg.A01);
        c2l6A0w.A0n("Feed_DB_Count", mwg.A00);
        c2l6A0w.A0r("Feed_UI_Summary", mwg.A0c);
        c2l6A0w.A0r("Feed_Pool_Summary", mwg.A0Y);
        c2l6A0w.A0r("Feed_DB_Summary", mwg.A0T);
        Boolean bool4 = mwg.A0K;
        c2l6A0w.A0r("raw_has_complete_logs_consent", String.valueOf(bool4));
        String str12 = mwg.A0i;
        if (!AbstractC29281Ij.A09(str12)) {
            c2l6A0w.A0r("story_card_is_from_server", str12);
        }
        String str13 = mwg.A0j;
        if (!AbstractC29281Ij.A09(str13)) {
            c2l6A0w.A0r("story_card_photo_url", str13);
        }
        String str14 = mwg.A0l;
        if (!AbstractC29281Ij.A09(str14)) {
            c2l6A0w.A0r("story_viewer_viewport_width", str14);
        }
        String str15 = mwg.A0k;
        if (!AbstractC29281Ij.A09(str15)) {
            c2l6A0w.A0r("story_viewer_viewport_height", str15);
        }
        if (bool4 != null) {
            c2l6A0w.A0s("privacy_consent", bool4.booleanValue());
        }
        c2l6A0w.A0r("insight_context_path", AbstractC44810L6p.A0W(c38941mF).toString());
        if (C18N.A1X(C18N.A0N(c0m4), 36314021503115293L)) {
            C77413if c77413if = (C77413if) C272118f.A01(132462);
            C77443ii c77443iiA01 = c77413if.A01();
            c2l6A0w.A0n("Burmese_Font_Signals_Aforementioned_Width", c77443iiA01.A00);
            c2l6A0w.A0n("Burmese_Font_Signals_Ka_Virama_Ka_Width", c77443iiA01.A01);
            c2l6A0w.A0n("Burmese_Font_Signals_Ka_Width", c77443iiA01.A02);
            switch (c77413if.A02().intValue()) {
                case 0:
                    str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    break;
                case 1:
                    str2 = "UNICODE";
                    break;
                case 2:
                    str2 = "ZAWGYI";
                    break;
                default:
                    str2 = "NONE";
                    break;
            }
            c2l6A0w.A0r("Burmese_Font_Detected", str2);
        }
        Iterator itA15 = ECH.A15(mwg.A0E);
        while (itA15.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA15);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String strA0i = AnonymousClass001.A0i(entryA13);
            if (strA0j != null && strA0i != null) {
                c2l6A0w.A0r(strA0j, strA0i);
            }
        }
        String str16 = mwg.A0R;
        if (str16 != null) {
            C06T.A00(c06tA02, str16, FalcoACSProvider.CONFIG_ID);
        }
        String str17 = mwg.A0V;
        if (str17 != null) {
            C06T.A00(c06tA02, str17, "duplicate_bug_id");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        ImmutableList immutableList = mwg.A0A;
        Set setEntrySet = mwg.A0B.entrySet();
        C24750yX.A0C(setEntrySet);
        if (C18N.A0B(C18N.A0N(c0m4), 36592056215339373L) > 0) {
            ?? A0t = AnonymousClass001.A0t();
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(it);
                List listA00 = AbstractC47096McE.A00(AbstractC44814L6t.A0g(AnonymousClass001.A0i(entryA132)), new C43769Kkr(entryA132, 17), true);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA00);
                Iterator it2 = listA00.iterator();
                while (it2.hasNext()) {
                    String name = ((File) it2.next()).getName();
                    Object value = entryA132.getValue();
                    C50203OGl c50203OGl = new C50203OGl();
                    c50203OGl.A00 = name;
                    c50203OGl.A01 = value;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c50203OGl);
                }
                AbstractC11850Vz.A05(arrayListA1R, A0t);
            }
            setEntrySet = A0t;
        }
        Iterator it3 = setEntrySet.iterator();
        while (it3.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(it3);
            String str18 = (String) entryA133.getKey();
            File fileA0g2 = AbstractC44814L6t.A0g(AnonymousClass001.A0i(entryA133));
            if (!fileA0g2.exists() || fileA0g2.length() <= 0) {
                C18960nH.A0C(C49515Npo.class, "Dropping invalid async attachment: %s", str18);
            } else {
                c2l6A0w3.A0n(str18, 1);
            }
        }
        ImmutableMap immutableMap = mwg.A0C;
        Iterator itA152 = ECH.A15(immutableMap);
        while (itA152.hasNext()) {
            Map.Entry entryA134 = AnonymousClass001.A13(itA152);
            String strA0j2 = AnonymousClass001.A0j(entryA134);
            File fileA0g3 = AbstractC44814L6t.A0g(AnonymousClass001.A0i(entryA134));
            if (!fileA0g3.exists() || fileA0g3.length() <= 0) {
                C18960nH.A0C(C49515Npo.class, "Dropping invalid sync attachment: %s", strA0j2);
            } else {
                c2l6A0w3.A0n(strA0j2, 1);
                C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w4.A0r("attachment_name", strA0j2);
                c2l6A0w4.A0r(Property.SYMBOL_Z_ORDER_SOURCE, immutableList.contains(strA0j2) ? "CLIENT_USER_GENERATED" : "CLIENT_DIAGNOSTIC");
                jSONArrayA12.put(c2l6A0w4);
            }
        }
        ImmutableList immutableListA0c = mwg.A05;
        if (immutableListA0c == null) {
            immutableListA0c = C18N.A0c();
        }
        List listA002 = A00("screenshot", "png", immutableListA0c);
        int size = listA002.size();
        Iterator it4 = listA002.iterator();
        while (it4.hasNext()) {
            c2l6A0w3.A0n(AnonymousClass001.A0h(it4), 1);
        }
        c2l6A0w.A0r("photos_count", String.valueOf(size));
        ImmutableList immutableListA0c2 = mwg.A06;
        if (immutableListA0c2 == null) {
            immutableListA0c2 = C18N.A0c();
        }
        List listA003 = A00("video", "mp4", immutableListA0c2);
        int size2 = listA003.size();
        Iterator it5 = listA003.iterator();
        while (it5.hasNext()) {
            c2l6A0w3.A0n(AnonymousClass001.A0h(it5), 1);
        }
        BugReportAttachment bugReportAttachment = mwg.A0J;
        if (bugReportAttachment != null) {
            File fileA0G = AnonymousClass001.A0G(bugReportAttachment.A03);
            if (fileA0G.exists() && fileA0G.canRead()) {
                size2++;
                c2l6A0w3.A0n("screencast.mp4", 1);
            }
        }
        c2l6A0w.A0r("videos_count", String.valueOf(size2));
        boolean z = mwg.A0p;
        c2l6A0w.A0r("is_sessionless", z ? "True" : "False");
        Iterator itA153 = ECH.A15(immutableMap);
        while (itA153.hasNext()) {
            Map.Entry entryA135 = AnonymousClass001.A13(itA153);
            String strA0j3 = AnonymousClass001.A0j(entryA135);
            String strA0i2 = AnonymousClass001.A0i(entryA135);
            try {
                fileA0g = AbstractC44814L6t.A0g(strA0i2);
            } catch (IllegalArgumentException e) {
                C18960nH.A08(C49515Npo.class, "Attachment has invalid URI: %s", e, strA0j3);
            } catch (URISyntaxException e2) {
                C18960nH.A08(C49515Npo.class, "Ignoring invalid debug attachment: %s", e2, strA0j3);
                sbA0k.append(AbstractC059703u.A00(e2));
                sbA0k.append("\n");
            }
            if (!fileA0g.exists()) {
                C18960nH.A0B(C49515Npo.class, "Ignoring invalid debug attachment: %s", strA0i2);
                sbA0k.append("Attachment file not found, skipping: ");
            } else if (fileA0g.length() == 0) {
                C18960nH.A0B(C49515Npo.class, "Ignoring empty debug attachment: %s", strA0i2);
                sbA0k.append("Attachment file is empty, skipping: ");
            } else {
                C24750yX.A0F(strA0j3);
                String strA04 = C24750yX.A04(strA0j3);
                String str19 = (AbstractC44810L6p.A1a(".jpg", strA04) || AbstractC44810L6p.A1a(AbstractC50862Ofx.A00(12), strA04)) ? "image/jpeg" : AbstractC44810L6p.A1a(".png", strA04) ? "image/png" : "text/plain";
                try {
                    C0M4 c0m44 = this.A03;
                    if (C18N.A1X(C18N.A0N(c0m44), 36310581239415450L) && !C24750yX.A0W("video/", 1, str19) && !C24750yX.A0W("image/", 1, str19)) {
                        fileA0g = C18N.A1X(C18N.A0N(c0m44), 36310581239546524L) ? AbstractC48463N6d.A01(fileA0g) : AbstractC48463N6d.A00(fileA0g);
                    }
                    String strA00 = AbstractC47441MiB.A00(fileA0g);
                    if (strA00 != null) {
                        str19 = strA00;
                    }
                    C18960nH.A0C(C49515Npo.class, "Successfully compressed sync attachment %s", strA0j3);
                } catch (IOException e3) {
                    C18960nH.A0C(C49515Npo.class, "Failed to compress sync attachment %s: %s", strA0j3, e3);
                    AnonymousClass001.A1F("Failed to compress sync attachment, proceeding with the original: ", strA0j3, "\n", sbA0k);
                }
                arrayListA0t.add(new C864240o(new C46049Loc(fileA0g, str19, strA0j3, 0L, fileA0g.length()), strA0j3));
            }
            sbA0k.append(strA0j3);
            sbA0k.append("\n");
        }
        if (sbA0k.length() > 0) {
            arrayListA0t.add(new C864240o(new C46046LoZ(AbstractC29281Ij.A0E(C24750yX.A03(sbA0k)), "text/plain", "missing_attachment_report.txt"), "missing_attachment_report.txt"));
        }
        String str20 = mwg.A0U;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("description", str20);
        jSONObjectA15.put(AnonymousClass000.A00(75), mwg.A0e);
        jSONObjectA15.put(AnonymousClass000.A00(252), mwg.A0d);
        BugReportExtraData bugReportExtraData = mwg.A03;
        if (bugReportExtraData != null) {
            BugReportExtraDataInternal bugReportExtraDataInternal = bugReportExtraData.A00;
            if (bugReportExtraDataInternal != null && (bool3 = bugReportExtraDataInternal.A02) != null) {
                c2l6A0w.A0s("Login_As_User_Permission", bool3.booleanValue());
            }
            BugReportExtraDataInternal bugReportExtraDataInternal2 = bugReportExtraData.A00;
            if (bugReportExtraDataInternal2 != null && (bool2 = bugReportExtraDataInternal2.A01) != null) {
                c2l6A0w.A0s("launch_blocking", bool2.booleanValue());
            }
            BugReportExtraDataInternal bugReportExtraDataInternal3 = bugReportExtraData.A00;
            if (bugReportExtraDataInternal3 != null && (bool = bugReportExtraDataInternal3.A00) != null) {
                c2l6A0w.A0s("assign_to_me", bool.booleanValue());
            }
            BugReportExtraDataInternal bugReportExtraDataInternal4 = bugReportExtraData.A00;
            if (bugReportExtraDataInternal4 != null && (str = bugReportExtraDataInternal4.A03) != null) {
                c2l6A0w.A0r("issue_category", str);
            }
        }
        String strA0d = AbstractC44813L6s.A0d(this.A0C);
        if (bool4 == null) {
            FN1 fn1 = mwg.A04;
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(this.A0B)).ACl("null_has_complete_logs_consent", 30545840);
            String str21 = fn1.description;
            if (str21 == null) {
                str21 = StrictModeDI.empty;
            }
            interfaceC09250JqACl.A8c(Property.SYMBOL_Z_ORDER_SOURCE, str21);
            interfaceC09250JqACl.A8c("client_server_join_key", str9);
            interfaceC09250JqACl.report();
        }
        if (!AbstractC29281Ij.A09(strA0d) && (!z || bool4 == null || bool4.booleanValue())) {
            c2l6A0w.A0r("device_id", strA0d);
            jSONObjectA15.put("device_id", strA0d);
        }
        String strA042 = ((C30841Pv) C273418w.A0D(this.A05)).A04(C1QL.A0W);
        if (!AbstractC29281Ij.A09(strA042)) {
            c2l6A0w.A0r("family_device_id", strA042);
        }
        if (C18N.A1X(C18N.A0N(c0m4), 36310581239022232L)) {
            ImmutableList immutableListA0c3 = mwg.A05;
            if (immutableListA0c3 == null) {
                immutableListA0c3 = C18N.A0c();
            }
            C03R c03rA01 = A01(immutableListA0c3);
            ImmutableList immutableListA0c4 = mwg.A06;
            if (immutableListA0c4 == null) {
                immutableListA0c4 = C18N.A0c();
            }
            C03R c03rA012 = A01(immutableListA0c4);
            ImmutableList immutableListM410of = bugReportAttachment == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) bugReportAttachment);
            C24750yX.A0F(immutableListM410of);
            C03R c03rA013 = A01(immutableListM410of);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            arrayListA0t2.addAll((Collection) c03rA01.first);
            arrayListA0t2.addAll((Collection) c03rA012.first);
            arrayListA0t2.addAll((Collection) c03rA013.first);
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            arrayListA0t3.addAll((Collection) c03rA01.second);
            arrayListA0t3.addAll((Collection) c03rA012.second);
            arrayListA0t3.addAll((Collection) c03rA013.second);
            ImmutableList immutableList2 = mwg.A08;
            ImmutableList immutableList3 = mwg.A07;
            ImmutableList immutableList4 = mwg.A09;
            AbstractC22360AkL.A1O(immutableList2, immutableList3);
            C24750yX.A0G(immutableList4, 5);
            C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
            AttachmentCounter attachmentCounterA00 = mwg.A0F;
            if (attachmentCounterA00 == null) {
                SerialDescriptor serialDescriptor = AttachmentCounter.A01;
                attachmentCounterA00 = AttachmentCounter.Companion.A00();
            }
            c2l6A0w5.A0n("screenshots_added", attachmentCounterA00.A00.size());
            AttachmentCounter attachmentCounterA002 = mwg.A0G;
            if (attachmentCounterA002 == null) {
                attachmentCounterA002 = AttachmentCounter.Companion.A00();
            }
            c2l6A0w5.A0n("screenshots_removed", attachmentCounterA002.A00.size());
            AttachmentCounter attachmentCounterA003 = mwg.A0H;
            if (attachmentCounterA003 == null) {
                attachmentCounterA003 = AttachmentCounter.Companion.A00();
            }
            c2l6A0w5.A0n("videos_added", attachmentCounterA003.A00.size());
            AttachmentCounter attachmentCounterA004 = mwg.A0I;
            if (attachmentCounterA004 == null) {
                attachmentCounterA004 = AttachmentCounter.Companion.A00();
            }
            c2l6A0w5.A0n("videos_removed", attachmentCounterA004.A00.size());
            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList4);
            Iterator it6 = immutableList4.iterator();
            while (it6.hasNext()) {
                AbstractC22356AkH.A1V(((BugReportAttachmentResult$Success) it6.next()).A00, MGZ.A07, arrayListA1S);
            }
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA1S, arrayListA0t2);
            List listA0e = C17700kr.A00;
            C50370OPb c50370OPb = C50370OPb.A00;
            C18O.A1O(listA0e, 3, c50370OPb);
            ?? A15 = AnonymousClass001.A15();
            Set setA0x = AbstractC12100Xa.A0x(listA0e);
            Iterator it7 = arrayListA0e.iterator();
            while (it7.hasNext()) {
                C03R c03rA12 = AbstractC22353AkE.A12(it7);
                String name2 = AnonymousClass001.A0G(((BugReportAttachment) c03rA12.first).A03).getName();
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("attachment_size_bytes", AnonymousClass001.A0G(((BugReportAttachment) c03rA12.first).A03).length());
                jSONObjectA152.put("file_hash_algo", "sha256");
                File fileA0G2 = AnonymousClass001.A0G(((BugReportAttachment) c03rA12.first).A03);
                L7E l7e = C1J8.A00;
                int length = (int) fileA0G2.length();
                Preconditions.checkArgument(C18O.A1S(length), "expectedInputSize must be >= 0 but was %s", length);
                L78 l78A00 = l7e.A00();
                FileInputStream fileInputStream = new FileInputStream(fileA0G2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i != -1) {
                            l78A00.A06(bArr, 0, i);
                        } else {
                            fileInputStream.close();
                            JSONObject jSONObjectA0r = AbstractC44811L6q.A0r(C24750yX.A03(l78A00.A03()), "file_hash", jSONObjectA152);
                            jSONObjectA0r.put("media_type", ((BugReportAttachment) c03rA12.first).A01);
                            jSONObjectA0r.put("media_source", ((BugReportAttachment) c03rA12.first).A00);
                            if (setA0x.contains(c03rA12)) {
                                jSONObjectA0r.put("demoted_sync_attachment", true);
                            }
                            jSONObjectA152.put("debug_info", jSONObjectA0r);
                            jSONObjectA152.put("client_attachment_generator_name", ((BugReportAttachment) c03rA12.first).A02);
                            A15.put(name2, jSONObjectA152);
                        }
                    }
                } finally {
                }
            }
            Iterable iterableA0t = mwg.A05;
            if (iterableA0t == null) {
                iterableA0t = AnonymousClass001.A0t();
            }
            AbstractC88604Ay abstractC88604AyA01 = AbstractC88604Ay.A01(iterableA0t);
            C4NR c4nrA02 = AbstractC88604Ay.A02((Iterable) abstractC88604AyA01.A00.mo10or(abstractC88604AyA01), Arrays.asList(mwg.A0J));
            Iterable iterableA0t2 = mwg.A06;
            if (iterableA0t2 == null) {
                iterableA0t2 = AnonymousClass001.A0t();
            }
            ImmutableList immutableListA05 = AbstractC88604Ay.A02((Iterable) ((AbstractC88604Ay) c4nrA02).A00.mo10or(c4nrA02), iterableA0t2).A04(Predicates.ObjectPredicate.NOT_NULL).A05();
            C24750yX.A0C(immutableListA05);
            List listA0e2 = listA0e;
            Iterator it8 = immutableListA05.iterator();
            while (it8.hasNext()) {
                BugReportAttachment bugReportAttachment2 = (BugReportAttachment) it8.next();
                listA0e2 = AbstractC12100Xa.A0e(C24750yX.A07(C18N.A17(bugReportAttachment2.A01, bugReportAttachment2.A00)), listA0e2);
            }
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            for (Object obj3 : listA0e2) {
                if (((C03R) obj3).first == BugReportAttachmentMediaType.A04) {
                    arrayListA0t4.add(obj3);
                }
            }
            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
            for (Object obj4 : listA0e2) {
                if (((C03R) obj4).first == BugReportAttachmentMediaType.A05) {
                    arrayListA0t5.add(obj4);
                }
            }
            AttachmentCounter attachmentCounterA005 = mwg.A0F;
            if (attachmentCounterA005 == null) {
                attachmentCounterA005 = AttachmentCounter.Companion.A00();
            }
            int size3 = attachmentCounterA005.A00.size();
            AttachmentCounter attachmentCounterA006 = mwg.A0G;
            if (attachmentCounterA006 == null) {
                attachmentCounterA006 = AttachmentCounter.Companion.A00();
            }
            int size4 = (size3 - attachmentCounterA006.A00.size()) - arrayListA0t4.size();
            AttachmentCounter attachmentCounterA007 = mwg.A0H;
            if (attachmentCounterA007 == null) {
                attachmentCounterA007 = AttachmentCounter.Companion.A00();
            }
            int size5 = attachmentCounterA007.A00.size();
            AttachmentCounter attachmentCounterA008 = mwg.A0I;
            if (attachmentCounterA008 == null) {
                attachmentCounterA008 = AttachmentCounter.Companion.A00();
            }
            int size6 = (size5 - attachmentCounterA008.A00.size()) - arrayListA0t5.size();
            if (size6 >= 0 && size4 >= 0) {
                AttachmentCounter attachmentCounterA009 = mwg.A0F;
                if (attachmentCounterA009 == null) {
                    attachmentCounterA009 = AttachmentCounter.Companion.A00();
                }
                ArrayList arrayList = attachmentCounterA009.A00;
                AttachmentCounter attachmentCounterA0010 = mwg.A0G;
                if (attachmentCounterA0010 == null) {
                    attachmentCounterA0010 = AttachmentCounter.Companion.A00();
                }
                ArrayList arrayList2 = attachmentCounterA0010.A00;
                List listA0n = AbstractC12100Xa.A0n(arrayList);
                Iterator it9 = arrayList2.iterator();
                while (it9.hasNext()) {
                    listA0n.remove(it9.next());
                }
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t4);
                Iterator it10 = arrayListA0t4.iterator();
                while (it10.hasNext()) {
                    arrayListA1S2.add(AbstractC22353AkE.A12(it10).second);
                }
                Iterator it11 = arrayListA1S2.iterator();
                while (it11.hasNext()) {
                    listA0n.remove(it11.next());
                }
                AttachmentCounter attachmentCounterA0011 = mwg.A0H;
                if (attachmentCounterA0011 == null) {
                    attachmentCounterA0011 = AttachmentCounter.Companion.A00();
                }
                ArrayList arrayList3 = attachmentCounterA0011.A00;
                AttachmentCounter attachmentCounterA0012 = mwg.A0I;
                if (attachmentCounterA0012 == null) {
                    attachmentCounterA0012 = AttachmentCounter.Companion.A00();
                }
                ArrayList arrayList4 = attachmentCounterA0012.A00;
                List listA0n2 = AbstractC12100Xa.A0n(arrayList3);
                Iterator it12 = arrayList4.iterator();
                while (it12.hasNext()) {
                    listA0n2.remove(it12.next());
                }
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA0t5);
                Iterator it13 = arrayListA0t5.iterator();
                while (it13.hasNext()) {
                    arrayListA1S3.add(AbstractC22353AkE.A12(it13).second);
                }
                Iterator it14 = arrayListA1S3.iterator();
                while (it14.hasNext()) {
                    listA0n2.remove(it14.next());
                }
                ArrayList arrayListA1S4 = AnonymousClass177.A1S(listA0n);
                Iterator it15 = listA0n.iterator();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (it15.hasNext()) {
                        Object next = it15.next();
                        int i4 = i3 + 1;
                        if (i3 >= 0) {
                            C47R[] c47rArr = BugReportAttachment.A05;
                            AbstractC22356AkH.A1V(new BugReportAttachment((BugReportAttachmentMediaSource) next, BugReportAttachmentMediaType.A04, AbstractC10760Rg.A0V("screenshot_missing_", i3), "missing_attachment", true), MGZ.A04, arrayListA1S4);
                            i3 = i4;
                        }
                    } else {
                        ArrayList arrayListA1S5 = AnonymousClass177.A1S(listA0n2);
                        for (Object obj5 : listA0n2) {
                            int i5 = i2 + 1;
                            if (i2 >= 0) {
                                C47R[] c47rArr2 = BugReportAttachment.A05;
                                AbstractC22356AkH.A1V(new BugReportAttachment((BugReportAttachmentMediaSource) obj5, BugReportAttachmentMediaType.A05, AbstractC10760Rg.A0V("video_missing_", i2), "missing_attachment", true), MGZ.A04, arrayListA1S5);
                                i2 = i5;
                            }
                        }
                        listA0e = AbstractC12100Xa.A0e(arrayListA1S5, arrayListA1S4);
                    }
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Invariant violated: missingScreenshots=");
            sbA0k2.append(size4);
            sbA0k2.append(", missingVideos=");
            sbA0k2.append(size6);
            sbA0k2.append(", attachedScreenshots=");
            sbA0k2.append(arrayListA0t4.size());
            sbA0k2.append(", attachedVideos=");
            c50370OPb.invoke(AbstractC93734aB.A1A(sbA0k2, arrayListA0t5.size()));
            Iterator it16 = AbstractC12100Xa.A0e(listA0e, arrayListA0t3).iterator();
            while (it16.hasNext()) {
                C03R c03rA122 = AbstractC22353AkE.A12(it16);
                String name3 = AnonymousClass001.A0G(((BugReportAttachment) c03rA122.first).A03).getName();
                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                jSONObjectA153.put("missing_reason", ((MGZ) c03rA122.second).name());
                jSONObjectA153.put("is_skipped_intentionally", false);
                JSONObject jSONObjectA154 = AnonymousClass001.A15();
                jSONObjectA154.put("media_type", ((BugReportAttachment) c03rA122.first).A01);
                jSONObjectA154.put("media_source", ((BugReportAttachment) c03rA122.first).A00);
                jSONObjectA153.put("debug_info", jSONObjectA154);
                A15.put(name3, jSONObjectA153);
            }
            ArrayList arrayListA0t6 = AnonymousClass001.A0t();
            Iterator it17 = immutableList2.iterator();
            while (it17.hasNext()) {
                BugReportAttachmentResult$Skipped bugReportAttachmentResult$Skipped = (BugReportAttachmentResult$Skipped) it17.next();
                String str22 = bugReportAttachmentResult$Skipped.A02;
                if (str22 != null) {
                    MZM mzm = new MZM();
                    mzm.A01 = str22;
                    mzm.A00 = bugReportAttachmentResult$Skipped;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t6.add(mzm);
                }
            }
            Iterator it18 = arrayListA0t6.iterator();
            while (it18.hasNext()) {
                MZM mzm2 = (MZM) it18.next();
                String str23 = mzm2.A01;
                JSONObject jSONObjectA155 = AnonymousClass001.A15();
                jSONObjectA155.put("missing_reason", "FILE_SKIPPED");
                jSONObjectA155.put("is_skipped_intentionally", true);
                BugReportAttachmentResult$Skipped bugReportAttachmentResult$Skipped2 = (BugReportAttachmentResult$Skipped) mzm2.A00;
                JSONObject jSONObjectA0r2 = AbstractC44811L6q.A0r(bugReportAttachmentResult$Skipped2.A04, "skip_reason", jSONObjectA155);
                jSONObjectA0r2.put("media_type", bugReportAttachmentResult$Skipped2.A01);
                jSONObjectA0r2.put("media_source", bugReportAttachmentResult$Skipped2.A00);
                jSONObjectA0r2.put("generator_name", bugReportAttachmentResult$Skipped2.A03);
                jSONObjectA155.put("debug_info", jSONObjectA0r2);
                A15.put(str23, jSONObjectA155);
            }
            ArrayList arrayListA0t7 = AnonymousClass001.A0t();
            Iterator it19 = immutableList3.iterator();
            while (it19.hasNext()) {
                BugReportAttachmentResult$Failed bugReportAttachmentResult$Failed = (BugReportAttachmentResult$Failed) it19.next();
                String str24 = bugReportAttachmentResult$Failed.A03;
                if (str24 != null) {
                    MZM mzm3 = new MZM();
                    mzm3.A01 = str24;
                    mzm3.A00 = bugReportAttachmentResult$Failed;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t7.add(mzm3);
                }
            }
            Iterator it20 = arrayListA0t7.iterator();
            while (it20.hasNext()) {
                MZM mzm4 = (MZM) it20.next();
                String str25 = mzm4.A01;
                JSONObject jSONObjectA156 = AnonymousClass001.A15();
                jSONObjectA156.put("missing_reason", "FILE_FAILED");
                jSONObjectA156.put("is_skipped_intentionally", false);
                BugReportAttachmentResult$Failed bugReportAttachmentResult$Failed2 = (BugReportAttachmentResult$Failed) mzm4.A00;
                JSONObject jSONObjectA0r3 = AbstractC44811L6q.A0r(bugReportAttachmentResult$Failed2.A02, "error_message", jSONObjectA156);
                jSONObjectA0r3.put("media_type", bugReportAttachmentResult$Failed2.A01);
                jSONObjectA0r3.put("media_source", bugReportAttachmentResult$Failed2.A00);
                jSONObjectA0r3.put("generator_name", bugReportAttachmentResult$Failed2.A04);
                jSONObjectA156.put("debug_info", jSONObjectA0r3);
                A15.put(str25, jSONObjectA156);
            }
            c2l6A0w5.A0r("client_attachment_metadata", A15.toString());
            c2l6A0w._children.putAll(c2l6A0w5._children);
        }
        String str26 = mwg.A0O;
        if (str26 == null) {
            str26 = "638416879508499";
        }
        jSONObjectA15.put("category_id", str26);
        if (!zA00) {
            jSONObjectA15.put(AnonymousClass000.A00(212), mwg.A0M);
        }
        jSONObjectA15.put(Property.SYMBOL_Z_ORDER_SOURCE, mwg.A04.description);
        String str27 = mwg.A0W;
        if (str27 != null) {
            jSONObjectA15.put("endpoint", str27);
        }
        AbstractC44814L6t.A1R(c2l6A0w3, "attachment_file_names", jSONObjectA15);
        AbstractC44814L6t.A1R(jSONArrayA12, "request_attachment_metadata", jSONObjectA15);
        AbstractC44814L6t.A1R(c2l6A0w, "misc_info", jSONObjectA15);
        jSONObjectA15.put("has_complete_logs_consent", bool4);
        ImmutableMap immutableMap2 = mwg.A0D;
        if (immutableMap2 != null) {
            Iterator itA154 = ECH.A15(immutableMap2);
            while (itA154.hasNext()) {
                Map.Entry entryA136 = AnonymousClass001.A13(itA154);
                String strA0j4 = AnonymousClass001.A0j(entryA136);
                String strA0i3 = AnonymousClass001.A0i(entryA136);
                if (strA0i3 != null && strA0i3.length() != 0) {
                    jSONObjectA15.put(strA0j4, strA0i3);
                }
            }
        }
        C06T.A00(c06tA02, jSONObjectA15.toString(), "metadata");
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "bugReportUploadGraph");
        c864640tA0G.A01 = c06tA02;
        c864640tA0G.A06 = C0RG.A01;
        c864640tA0G.A0I = arrayListA0t;
        if (z) {
            C272118f.A01(131140);
            c864640tA0G.A0F = AbstractC10760Rg.A0Z("256002347743983", "/bugs");
            c864640tA0G.A0Q = true;
            c864640tA0G.A0L = true;
        } else {
            if (zEquals) {
                str4 = null;
            } else {
                ViewerContext viewerContextB4H = ((AnonymousClass497) C273418w.A0D(this.A0D)).B4H();
                if (viewerContextB4H != null) {
                    str4 = viewerContextB4H.mUserId;
                }
            }
            c864640tA0G.A0F = AbstractC10760Rg.A0Z(str4, "/bugs");
        }
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        Optional present;
        MX8 mx8;
        C24750yX.A0G(c867842a, 1);
        int i = c867842a.A00;
        if (i != 200) {
            Integer numValueOf = Integer.valueOf(i);
            Object obj2 = c867842a.A03;
            C18960nH.A02(C49515Npo.class, StringLocaleUtil.A00("Bug report upload failed: %s", StringFormatUtil.formatStrLocaleSafe("error code: %d, msg: %s", numValueOf, obj2.toString())));
            String string = obj2.toString();
            C24750yX.A0G(string, 1);
            Absent absent = Absent.INSTANCE;
            C24750yX.A0C(absent);
            Optional optionalM407of = Optional.m407of(numValueOf);
            present = new Present(string);
            mx8 = new MX8();
            mx8.A00 = absent;
            mx8.A01 = optionalM407of;
        } else {
            String strA11 = ECG.A11(c867842a.A01(), "id");
            AbstractC93754aD.A1J(strA11);
            Present present2 = new Present(strA11);
            present = Absent.INSTANCE;
            C24750yX.A0C(present);
            mx8 = new MX8();
            mx8.A00 = present2;
            mx8.A01 = present;
        }
        mx8.A02 = present;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mx8;
    }
}
