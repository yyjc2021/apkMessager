package p000X;

import android.content.Context;
import android.content.UriMatcher;
import android.database.MatrixCursor;
import android.net.Uri;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.ipc.model.FacebookUser;
import com.facebook.ipc.model.FacebookUserCoverPhoto;
import com.facebook.katana.model.FacebookSessionInfo;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NNG {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C1Ed A07;
    public static final String[] A0A = {"value"};
    public static final String[] A09 = {"id"};
    public static final String A08 = AbstractC10760Rg.A0Z("com.facebook.orca", ".provider.FamilyAppsUserValuesProvider");

    public NNG(int i) {
    }

    private final MatrixCursor A00(List list, String[] strArr) throws JSONException {
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C57L c57l = (C57L) it.next();
            try {
                C24750yX.A0G(c57l, 0);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                String str = c57l.A02;
                JSONObject jSONObjectA0r = AbstractC44811L6q.A0r(str, "access_token", jSONObjectA15);
                jSONObjectA0r.put("uid", c57l.A03);
                jSONObjectA0r.put("name", str);
                jSONObjectA0r.put("profile_pic_url", "");
                jSONObjectA15.put("profile", jSONObjectA0r);
                arrayListA0t.add(C24750yX.A03(jSONObjectA15));
            } catch (JSONException unused) {
            }
        }
        try {
            String strA0T = ((C47P) C273418w.A0D(this.A04)).A0T(arrayListA0t);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            arrayListA0t2.add("name='all_session_info'");
            arrayListA0t2.add(strA0T);
            matrixCursor.addRow(arrayListA0t2);
        } catch (AbstractC79203mA unused2) {
        }
        return matrixCursor;
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MatrixCursor A01(Uri uri, String str, String[] strArr) {
        FacebookSessionInfo facebookSessionInfo;
        MatrixCursor matrixCursor;
        ArrayList arrayListA0t;
        String strValueOf;
        String[] strArr2 = strArr;
        C1BN.A0A();
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI(A08, "device_values", 1);
        if (uriMatcher.match(uri) == 1) {
            if (C24750yX.areEqual(str, "machine_id_value")) {
                String strA02 = ((C59362mL) C273418w.A0D(this.A02)).A02();
                if (strA02 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (strArr == null) {
                    strArr2 = A09;
                }
                matrixCursor = new MatrixCursor(strArr2);
                arrayListA0t = AnonymousClass001.A0t();
                C09U c09uA00 = C09T.A00(strArr2);
                while (c09uA00.hasNext()) {
                    if (!"id".equals(c09uA00.next())) {
                        throw AnonymousClass001.A0L("Only id is supported in the projection map");
                    }
                    arrayListA0t.add(strA02);
                }
            } else {
                C1QO c1qoA00 = C30851Pw.A00((C30851Pw) C273418w.A0D(this.A06));
                if (strArr == null) {
                    strArr2 = A09;
                }
                matrixCursor = new MatrixCursor(strArr2);
                arrayListA0t = AnonymousClass001.A0t();
                C09U c09uA002 = C09T.A00(strArr2);
                while (c09uA002.hasNext()) {
                    Object next = c09uA002.next();
                    if ("id".equals(next)) {
                        strValueOf = c1qoA00.A01;
                    } else {
                        if (!"timestamp".equals(next)) {
                            throw AnonymousClass001.A0L("Only id and timestamp are supported in the projection map");
                        }
                        strValueOf = String.valueOf(c1qoA00.A00);
                    }
                    arrayListA0t.add(strValueOf);
                }
            }
            matrixCursor.addRow(arrayListA0t.toArray(new String[0]));
        } else {
            if (str == null || str.length() == 0) {
                throw AnonymousClass001.A0q("No selection found.");
            }
            if (!str.equals("name='active_session_info'")) {
                if (str.equals("name='saved_session_info'")) {
                    try {
                        C47720Mn5 c47720Mn5 = (C47720Mn5) C273418w.A0D(this.A03);
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        EnumC1081956b enumC1081956b = EnumC1081956b.A0B;
                        EnumC1082056c enumC1082056c = EnumC1082056c.A05;
                        MTE mte = new MTE();
                        mte.A01 = enumC1081956b;
                        mte.A02 = enumC1082056c;
                        mte.A00 = "";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t2.add(mte);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        C36263HLo c36263HLo = (C36263HLo) C273418w.A0D(c47720Mn5.A00);
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        Iterator it = arrayListA0t2.iterator();
                        while (it.hasNext()) {
                            MTE mte2 = (MTE) it.next();
                            arrayListA0t4.add(AbstractC10760Rg.A0k(mte2.A01.prefPrefix, mte2.A02.prefPrefix, mte2.A00));
                        }
                        c36263HLo.A00(arrayListA0t4, arrayListA0t3);
                        return A00(arrayListA0t3, strArr2);
                    } catch (JSONException unused) {
                        throw AnonymousClass001.A0q("No account found.");
                    }
                }
                try {
                    C47720Mn5 c47720Mn52 = (C47720Mn5) C273418w.A0D(this.A03);
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    EnumC1081956b enumC1081956b2 = EnumC1081956b.A0B;
                    EnumC1082056c enumC1082056c2 = EnumC1082056c.A05;
                    MTE mte3 = new MTE();
                    mte3.A01 = enumC1081956b2;
                    mte3.A02 = enumC1082056c2;
                    mte3.A00 = "";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t5.add(mte3);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                    C36263HLo c36263HLo2 = (C36263HLo) C273418w.A0D(c47720Mn52.A00);
                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                    Iterator it2 = arrayListA0t5.iterator();
                    while (it2.hasNext()) {
                        MTE mte4 = (MTE) it2.next();
                        arrayListA0t7.add(AbstractC10760Rg.A0k(mte4.A01.prefPrefix, mte4.A02.prefPrefix, mte4.A00));
                    }
                    c36263HLo2.A00(arrayListA0t7, arrayListA0t6);
                    return A00(arrayListA0t6, strArr2);
                } catch (JSONException unused2) {
                    throw AnonymousClass001.A0q("No account found.");
                }
            }
            C43D c43d = (C43D) C273418w.A0D(this.A05);
            C0M4 c0m4 = c43d.A04.A00;
            if (((C4BJ) c0m4.get()).BYw()) {
                ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c0m4.get()).Ax1();
                ImmutableList immutableListA00 = ((C43Z) C273418w.A0D(c43d.A06)).A00(viewerContextAx1.mSessionCookiesString);
                User userAwz = ((C4BJ) c0m4.get()).Awz();
                if (userAwz != null) {
                    long jA09 = AbstractC93734aB.A09(viewerContextAx1.mUserId);
                    Name name = userAwz.A0a;
                    String str2 = name.firstName;
                    String str3 = name.lastName;
                    String str4 = name.displayName;
                    String strA06 = userAwz.A06();
                    String str5 = userAwz.A15;
                    FacebookUserCoverPhoto facebookUserCoverPhoto = new FacebookUserCoverPhoto();
                    facebookUserCoverPhoto.coverID = -1L;
                    facebookUserCoverPhoto.source = str5;
                    facebookUserCoverPhoto.offsetX = Float.NaN;
                    facebookUserCoverPhoto.offsetY = Float.NaN;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FacebookUser facebookUser = new FacebookUser();
                    facebookUser.mUserId = jA09;
                    facebookUser.mFirstName = str2;
                    facebookUser.mLastName = str3;
                    facebookUser.mDisplayName = str4;
                    facebookUser.mImageUrl = strA06;
                    facebookUser.mCoverPhoto = facebookUserCoverPhoto;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String str6 = viewerContextAx1.mUsername;
                    String str7 = viewerContextAx1.mSessionKey;
                    String str8 = viewerContextAx1.mSessionSecret;
                    String str9 = viewerContextAx1.mAuthToken;
                    long jA092 = AbstractC93734aB.A09(viewerContextAx1.mUserId);
                    String strA022 = ((C59362mL) C273418w.A0D(c43d.A01)).A02();
                    C0NH c0nhA06 = C273418w.A06(c43d.A00);
                    String str10 = viewerContextAx1.A00;
                    facebookSessionInfo = new FacebookSessionInfo();
                    facebookSessionInfo.username = str6;
                    facebookSessionInfo.sessionKey = str7;
                    facebookSessionInfo.sessionSecret = str8;
                    facebookSessionInfo.oAuthToken = str9;
                    facebookSessionInfo.userId = jA092;
                    facebookSessionInfo.machineID = strA022;
                    facebookSessionInfo.errorData = null;
                    facebookSessionInfo.mFilterKey = null;
                    facebookSessionInfo.mMyself = facebookUser;
                    facebookSessionInfo.A01 = immutableListA00;
                    facebookSessionInfo.A00 = c0nhA06;
                    facebookSessionInfo.analyticsClaim = str10;
                    facebookSessionInfo.activeUserId = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    facebookSessionInfo = null;
                }
                String strA0T = null;
                if (facebookSessionInfo != null) {
                    try {
                        strA0T = ((C47P) C273418w.A0D(this.A04)).A0T(facebookSessionInfo);
                    } catch (AbstractC79203mA unused3) {
                    }
                }
                matrixCursor = new MatrixCursor(strArr2);
                if (strA0T != null) {
                    if (strArr == null) {
                        strArr2 = A0A;
                    }
                    ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                    C09U c09uA003 = C09T.A00(strArr2);
                    while (c09uA003.hasNext()) {
                        Object next2 = c09uA003.next();
                        if ("name".equals(next2)) {
                            arrayListA0t8.add(AbstractC76793hO.A00(361));
                        } else {
                            if (!"value".equals(next2)) {
                                throw AnonymousClass001.A0L("Only name and value are supported in the projection map");
                            }
                            arrayListA0t8.add(strA0T);
                        }
                    }
                    matrixCursor.addRow(arrayListA0t8.toArray(new String[0]));
                    if (arrayListA0t8.size() >= 2) {
                        Object obj = arrayListA0t8.get(1);
                        C24750yX.A0C(obj);
                        String str11 = (String) obj;
                        if (this.A07.Ac4(18301302325061603L)) {
                            String name2 = C23930wc.class.getName();
                            C24750yX.A0C(name2);
                            Context context = this.A00;
                            String[] strArrA00 = context != null ? C23930wc.A00(context, name2, "sso_data") : new String[0];
                            try {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                mapA0w.put("reason", "LITE_VALIDATION");
                                AbstractC44810L6p.A1O("legacy_data_exists", mapA0w, C18O.A1T(str11.length()));
                                AbstractC44810L6p.A1O("lite_data_exists", mapA0w, strArrA00.length != 0);
                                JSONObject jSONObjectA18 = C18N.A18(str11);
                                mapA0w.put("token_match", "false");
                                for (String str12 : strArrA00) {
                                    if (C24750yX.areEqual(C18N.A18(str12).getString("accessToken"), jSONObjectA18.getString("access_token"))) {
                                        mapA0w.put("token_match", "true");
                                    }
                                }
                                if (C24750yX.areEqual(mapA0w.get("token_match"), "false")) {
                                    ((L9J) C273418w.A0D(this.A01)).A06(C0RG.A05, "MESSENGER", "ACTIVE_ACCOUNT", mapA0w);
                                    return matrixCursor;
                                }
                            } catch (JSONException e) {
                                C18960nH.A0N("MSGRContentProviderManager", "Parsing error", e.getMessage());
                                return matrixCursor;
                            }
                        }
                    }
                }
            }
        }
        return matrixCursor;
    }

    public NNG() {
        this.A03 = C273318u.A00(132321);
        this.A05 = C273318u.A00(132323);
        this.A04 = C273518x.A00(98421);
        this.A02 = C273518x.A00(67732);
        this.A06 = AbstractC22354AkF.A0M();
        this.A00 = FbInjector.A00();
        this.A01 = C273318u.A00(99738);
        this.A07 = C1CO.A06();
    }
}
