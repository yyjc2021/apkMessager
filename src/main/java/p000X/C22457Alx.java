package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.res.Resources;
import android.text.Editable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob;
import com.facebook.fxwaffleholdoutgating.startup.FXFBWaffleHoldoutGatingAppJob;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mqtt.service.ipc.IMqttPublishListener;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Alx */
/* loaded from: classes6.dex */
public final class C22457Alx extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f928$t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22457Alx(int i, int i2, Object obj) {
        super(0);
        this.f928$t = i2;
        this.A00 = i;
        this.A01 = obj;
    }

    public static Object A00(C22457Alx c22457Alx) {
        C22454Alu c22454Alu;
        Object value;
        AiBotCreationViewModel aiBotCreationViewModel = ((C0C) c22457Alx.A01).A0A;
        if (aiBotCreationViewModel != null) {
            int i = c22457Alx.A00;
            C0WC c0wc = aiBotCreationViewModel.A0G;
            C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc);
            if (c22456AlwA0Y != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
                ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu.A05);
                if (!arrayListA0r.isEmpty() && i >= 0 && i < arrayListA0r.size()) {
                    arrayListA0r.remove(i);
                    C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, null, AbstractC12100Xa.A0m(arrayListA0r), null, null, null, 503);
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A01(C22457Alx c22457Alx) {
        C22454Alu c22454Alu;
        Object value;
        AiBotCreationViewModel aiBotCreationViewModel = ((C0C) c22457Alx.A01).A0A;
        if (aiBotCreationViewModel != null) {
            int i = c22457Alx.A00;
            C0WC c0wc = aiBotCreationViewModel.A0G;
            C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc);
            if (c22456AlwA0Y != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
                ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu.A03);
                if (!arrayListA0r.isEmpty() && i >= 0 && i < arrayListA0r.size()) {
                    arrayListA0r.remove(i);
                    C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, null, null, AbstractC12100Xa.A0m(arrayListA0r), null, null, 495);
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A02(C22457Alx c22457Alx) throws JSONException {
        String userData;
        JSONObject jSONObject;
        C30034E5x c30034E5x = (C30034E5x) c22457Alx.A01;
        c30034E5x.A0C("Fetch Waffle Holdout Status");
        List list = c30034E5x.A0B;
        list.clear();
        AccountManager accountManager = c30034E5x.A00;
        if (accountManager != null) {
            String strA00 = C18M.A00(42);
            Account[] accountsByType = accountManager.getAccountsByType(strA00);
            c30034E5x.A06 = accountsByType;
            String str = "accounts";
            if (accountsByType != null) {
                if (accountsByType.length == 0) {
                    list.add("no waffle holdout data found in account manager");
                    c30034E5x.A0E(c30034E5x.A0G(c22457Alx.A00));
                } else {
                    int i = 0;
                    int i2 = c22457Alx.A00;
                    for (Account account : accountsByType) {
                        AccountManager accountManager2 = c30034E5x.A00;
                        if (accountManager2 != null) {
                            String userData2 = accountManager2.getUserData(account, "sso_data");
                            if (userData2 == null || userData2.length() == 0) {
                                list.add("no waffle holdout data found in account manager");
                                i++;
                                Account[] accountArr = c30034E5x.A06;
                                if (accountArr != null) {
                                    if (i == accountArr.length) {
                                        c30034E5x.A0E(c30034E5x.A0G(i2));
                                    }
                                }
                            } else {
                                FXFBWaffleHoldoutGatingAppJob fXFBWaffleHoldoutGatingAppJob = (FXFBWaffleHoldoutGatingAppJob) C273418w.A0D(c30034E5x.A09);
                                if (c30034E5x.A01 == null) {
                                    str = "fbUserSession";
                                } else {
                                    String strA002 = AbstractC93724aA.A00(247);
                                    C58E c58e = C18N.A1X(C1CO.A08(), 36324389553198614L) ? C58E.A02 : C58E.A04;
                                    AccountManager accountManager3 = AccountManager.get(FbInjector.A00().getApplicationContext());
                                    Account[] accountsByType2 = accountManager3.getAccountsByType(strA00);
                                    C24750yX.A0C(accountsByType2);
                                    for (Account account2 : accountsByType2) {
                                        try {
                                            userData = accountManager3.getUserData(account2, "sso_data");
                                        } catch (Exception e) {
                                            C18960nH.A0H(strA002, AbstractC93724aA.A00(913), e);
                                            C18960nH.A0E(C30034E5x.__redex_internal_original_name, "Update failed");
                                            list.add("MC fetch failed");
                                            i++;
                                            Account[] accountArr2 = c30034E5x.A06;
                                            if (accountArr2 != null) {
                                                if (i == accountArr2.length) {
                                                    c30034E5x.A0E(c30034E5x.A0G(i2));
                                                }
                                            }
                                        }
                                        if (userData == null || userData.length() == 0) {
                                            C18960nH.A0E(C30034E5x.__redex_internal_original_name, "Update failed");
                                            list.add("MC fetch failed");
                                            i++;
                                            Account[] accountArr3 = c30034E5x.A06;
                                            if (accountArr3 != null) {
                                                if (i == accountArr3.length) {
                                                    c30034E5x.A0E(c30034E5x.A0G(i2));
                                                }
                                            }
                                            C24750yX.A0O("accounts");
                                        } else {
                                            String strA003 = AbstractC93724aA.A00(1702);
                                            String userData3 = accountManager3.getUserData(account2, strA003);
                                            if (userData3 == null || userData3.length() == 0) {
                                                jSONObject = new JSONObject();
                                                jSONObject.put("timestamp", -1);
                                            } else {
                                                jSONObject = new JSONObject(userData3);
                                            }
                                            jSONObject.optLong("timestamp", -1L);
                                            long jA00 = C273418w.A00(fXFBWaffleHoldoutGatingAppJob.A00);
                                            jSONObject.put(AbstractC93724aA.A00(1703), c58e);
                                            jSONObject.put("timestamp", jA00);
                                            accountManager3.setUserData(account2, strA003, jSONObject.toString());
                                            AccountManager accountManager4 = c30034E5x.A00;
                                            if (accountManager4 == null) {
                                                C24750yX.A0O("accountManager");
                                            } else {
                                                String userData4 = accountManager4.getUserData(account, strA003);
                                                if (userData4 == null) {
                                                    userData4 = "no data";
                                                }
                                                list.add(userData4);
                                                i++;
                                                Account[] accountArr4 = c30034E5x.A06;
                                                if (accountArr4 != null) {
                                                    if (i == accountArr4.length) {
                                                        c30034E5x.A0E(c30034E5x.A0G(i2));
                                                    }
                                                }
                                                C24750yX.A0O("accounts");
                                            }
                                        }
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            }
                        } else {
                            C24750yX.A0O("accountManager");
                        }
                    }
                }
                return C0Es.A00;
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("accountManager");
        }
        throw C0RU.createAndThrow();
    }

    public static Object A03(C22457Alx c22457Alx) {
        C30034E5x c30034E5x = (C30034E5x) c22457Alx.A01;
        c30034E5x.A0C("Fetching SSO Settings");
        List list = c30034E5x.A0A;
        list.clear();
        AccountManager accountManager = c30034E5x.A00;
        if (accountManager != null) {
            Account[] accountsByType = accountManager.getAccountsByType(C18M.A00(42));
            c30034E5x.A06 = accountsByType;
            String str = "accounts";
            if (accountsByType != null) {
                if (accountsByType.length == 0) {
                    list.add("no sso data found in account manager");
                    c30034E5x.A0E(c30034E5x.A0F(c22457Alx.A00));
                } else {
                    C0CN c0cn = new C0CN();
                    int i = c22457Alx.A00;
                    for (Account account : accountsByType) {
                        AccountManager accountManager2 = c30034E5x.A00;
                        if (accountManager2 != null) {
                            String userData = accountManager2.getUserData(account, "sso_data");
                            if (userData == null || userData.length() == 0) {
                                list.add("no sso data found in account manager");
                                int i2 = c0cn.element + 1;
                                c0cn.element = i2;
                                Account[] accountArr = c30034E5x.A06;
                                if (accountArr != null) {
                                    if (i2 == accountArr.length) {
                                        c30034E5x.A0E(c30034E5x.A0F(i));
                                    }
                                }
                            } else {
                                FXFBAccessLibrarySSOAndRegFlagAppJob fXFBAccessLibrarySSOAndRegFlagAppJob = (FXFBAccessLibrarySSOAndRegFlagAppJob) C273418w.A0D(c30034E5x.A08);
                                FbUserSession fbUserSession = c30034E5x.A01;
                                if (fbUserSession == null) {
                                    str = "fbUserSession";
                                } else {
                                    fXFBAccessLibrarySSOAndRegFlagAppJob.A01(fbUserSession, new C28969Djn(account, c30034E5x, c0cn, i), true);
                                }
                            }
                        } else {
                            C24750yX.A0O("accountManager");
                        }
                    }
                }
                return C0Es.A00;
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("accountManager");
        }
        throw C0RU.createAndThrow();
    }

    public static Object A04(C22457Alx c22457Alx, int i) {
        int i2;
        CQLResultSet cQLResultSet;
        int i3;
        int i4;
        switch (i) {
            case 30:
                Object obj = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj).mResultSet;
                i3 = 57;
                break;
            case 31:
                Object obj2 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj2).mResultSet;
                i3 = 64;
                break;
            case 32:
                Object obj3 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj3).mResultSet;
                i3 = 65;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 44:
            case 46:
            case 47:
            default:
                return AbstractC480029j.A07((C479229a) c22457Alx.A01, c22457Alx.A00);
            case 34:
                return ((ECS) ((C6DJ) c22457Alx.A01)).mResultSet.getNullableLong(c22457Alx.A00, 71);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Object obj4 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj4).mResultSet;
                i3 = 68;
                break;
            case 36:
                Object obj5 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj5).mResultSet;
                i3 = 67;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Object obj6 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj6).mResultSet;
                i3 = 45;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((ECS) ((C6DJ) c22457Alx.A01)).mResultSet.getNullableInteger(c22457Alx.A00, 43);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return ((ECS) ((C6DJ) c22457Alx.A01)).mResultSet.getNullableLong(c22457Alx.A00, 51);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Object obj7 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj7).mResultSet;
                i3 = 48;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Object obj8 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj8).mResultSet;
                i3 = 47;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Object obj9 = (C6DJ) c22457Alx.A01;
                i2 = c22457Alx.A00;
                cQLResultSet = ((ECS) obj9).mResultSet;
                i3 = 54;
                break;
            case 45:
                return ((ECS) ((C6DJ) c22457Alx.A01)).mResultSet.getNullableInteger(c22457Alx.A00, 53);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                IN8 in8 = (IN8) c22457Alx.A01;
                if (in8.A04.A06 || (i4 = c22457Alx.A00) <= 0) {
                    return null;
                }
                return C41960JsV.A00.A02(in8.A03, i4);
            case 49:
                ArrayList arrayListA0c = AbstractC12100Xa.A0c(((IRA) c22457Alx.A01).A04, c22457Alx.A00);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = arrayListA0c.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof List) {
                        arrayListA0t.add(next);
                    }
                }
                return arrayListA0t;
        }
        return cQLResultSet.getString(i2, i3);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        C30034E5x c30034E5x;
        C41795Jni c41795JniA05;
        String str;
        int i = this.f928$t;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) this.A01;
                if (function1 != null) {
                    AbstractC22353AkE.A1V(function1, this.A00);
                }
                return C0Es.A00;
            case 1:
                AiBotCreationViewModel aiBotCreationViewModel = ((C0C) this.A01).A0A;
                if (aiBotCreationViewModel != null) {
                    int i2 = this.A00;
                    C0WC c0wc = aiBotCreationViewModel.A0F;
                    ArrayList arrayListA0r = AbstractC22352AkD.A0r(AbstractC22353AkE.A0P(c0wc).A01);
                    if (!arrayListA0r.isEmpty() && i2 >= 0 && i2 < arrayListA0r.size()) {
                        arrayListA0r.remove(i2);
                        while (!C22455Alv.A02(arrayListA0r, c0wc)) {
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                AiBotCreationViewModel aiBotCreationViewModel2 = ((C0C) this.A01).A0A;
                if (aiBotCreationViewModel2 != null) {
                    int i3 = this.A00;
                    C0WC c0wc2 = aiBotCreationViewModel2.A0F;
                    ArrayList arrayListA0r2 = AbstractC22352AkD.A0r(AbstractC22353AkE.A0P(c0wc2).A03);
                    if (!arrayListA0r2.isEmpty() && i3 >= 0 && i3 < arrayListA0r2.size()) {
                        arrayListA0r2.remove(i3);
                        while (!C22455Alv.A03(arrayListA0r2, c0wc2)) {
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                return A01(this);
            case 4:
                return A00(this);
            case 5:
                D8Q d8q = (D8Q) this.A01;
                AbstractC93744aC.A0O(d8q.A02).flowAnnotate(d8q.A00, "did_select_people", this.A00);
                return C0Es.A00;
            case 6:
                C141126iu c141126iu = (C141126iu) this.A01;
                Long lA01 = C141126iu.A01(c141126iu, this.A00);
                if (lA01 != null) {
                    C141126iu.A00(c141126iu).flowEndTimeout(lA01.longValue());
                    C141126iu.A02(c141126iu);
                }
                return C0Es.A00;
            case 7:
                ((C141126iu) this.A01).A03(this.A00, "new_marker_started");
                return C0Es.A00;
            case 8:
                AbstractC22353AkE.A1V(((C24482BgV) this.A01).A04, this.A00);
                return AbstractC165627oS.A0S(13);
            case 9:
                c30034E5x = (C30034E5x) this.A01;
                c30034E5x.A0C("Fetching Threads Auth Data");
                ((AbstractC30035E5y) c30034E5x).A02 = AbstractC22355AkG.A0x(AbstractC47460MiU.A00(c30034E5x.requireContext(), "fx_msgr_android_linking_native_auth_token_verification", "lite_content_provider", C18N.A13(EnumC1081956b.A02), C18N.A13(EnumC1082056c.A02)).get());
                int i4 = this.A00;
                int iA02 = AbstractC30035E5y.A02(c30034E5x, i4);
                c41795JniA05 = AbstractC30035E5y.A05("Threads Accounts", new JRA("Fetch Threads Auth Data", new C22457Alx(iA02, 9, c30034E5x)), iA02);
                if (i4 > 0) {
                    C30034E5x.A01(c30034E5x, c41795JniA05);
                    List list = ((AbstractC30035E5y) c30034E5x).A02;
                    if (list == null) {
                        str = "barcelonaAccounts";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC30035E5y.A07("", list, c41795JniA05);
                }
                c30034E5x.A0E(c41795JniA05);
                return C0Es.A00;
            case 10:
                c30034E5x = (C30034E5x) this.A01;
                c30034E5x.A0C("Fetching FB Auth Data");
                c30034E5x.A02 = (List) AbstractC47460MiU.A00(c30034E5x.requireContext(), "fx_msgr_android_linking_native_auth_token_verification", "account_manager", C18N.A13(EnumC1081956b.A03), C18N.A13(EnumC1082056c.A02)).get();
                int i5 = this.A00;
                int iA022 = AbstractC30035E5y.A02(c30034E5x, i5);
                c41795JniA05 = AbstractC30035E5y.A05("FB Accounts", new JRA("Fetch FB Auth Data", new C22457Alx(iA022, 10, c30034E5x)), iA022);
                if (i5 > 0) {
                    C30034E5x.A01(c30034E5x, c41795JniA05);
                    List list2 = c30034E5x.A02;
                    if (list2 == null) {
                        str = "fbAccounts";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC30035E5y.A07("", list2, c41795JniA05);
                }
                c30034E5x.A0E(c41795JniA05);
                return C0Es.A00;
            case 11:
                Fragment fragment = (Fragment) this.A01;
                AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22587Ao6(fragment, null, this.A00, 8), AbstractC22355AkG.A0D(fragment), 2);
                return C0Es.A00;
            case 12:
                c30034E5x = (C30034E5x) this.A01;
                c30034E5x.A0C("Fetching Messenger Auth Data");
                ((AbstractC30035E5y) c30034E5x).A03 = AbstractC22355AkG.A0x(AbstractC47460MiU.A00(c30034E5x.requireContext(), "fx_msgr_android_linking_native_auth_token_verification", "account_manager", C18N.A13(EnumC1081956b.A0B), C18N.A13(EnumC1082056c.A02)).get());
                int i6 = this.A00;
                int iA023 = AbstractC30035E5y.A02(c30034E5x, i6);
                c41795JniA05 = AbstractC30035E5y.A05("Messenger Accounts", new JRA("Fetch Messenger Auth Data", new C22457Alx(iA023, 12, c30034E5x)), iA023);
                if (i6 > 0) {
                    C30034E5x.A01(c30034E5x, c41795JniA05);
                    List list3 = ((AbstractC30035E5y) c30034E5x).A03;
                    if (list3 == null) {
                        str = "messengerAccounts";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC30035E5y.A07("", list3, c41795JniA05);
                }
                c30034E5x.A0E(c41795JniA05);
                return C0Es.A00;
            case 13:
                c30034E5x = (C30034E5x) this.A01;
                c30034E5x.A0C("Fetching Mwa Auth Data");
                ((AbstractC30035E5y) c30034E5x).A04 = AbstractC22355AkG.A0x(AbstractC47460MiU.A00(c30034E5x.requireContext(), "fx_msgr_android_linking_native_auth_token_verification", "content_provider", C18N.A13(EnumC1081956b.A0F), C18N.A13(EnumC1082056c.A02)).get());
                int i7 = this.A00;
                int iA024 = AbstractC30035E5y.A02(c30034E5x, i7);
                c41795JniA05 = AbstractC30035E5y.A05("Mwa Accounts", new JRA("Fetch Mwa Auth Data", new C22457Alx(iA024, 13, c30034E5x)), iA024);
                if (i7 > 0) {
                    C30034E5x.A01(c30034E5x, c41795JniA05);
                    List list4 = ((AbstractC30035E5y) c30034E5x).A04;
                    if (list4 == null) {
                        str = "mwaAccounts";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC30035E5y.A07("", list4, c41795JniA05);
                }
                c30034E5x.A0E(c41795JniA05);
                return C0Es.A00;
            case 14:
                return A03(this);
            case 15:
                c30034E5x = (C30034E5x) this.A01;
                c30034E5x.A0C("Fetching Twilight Auth Data");
                ((AbstractC30035E5y) c30034E5x).A05 = AbstractC22355AkG.A0x(AbstractC47460MiU.A00(c30034E5x.requireContext(), "fx_msgr_android_linking_native_auth_token_verification", "content_provider", C18N.A13(EnumC1081956b.A0G), C18N.A13(EnumC1082056c.A02)).get());
                int i8 = this.A00;
                int iA025 = AbstractC30035E5y.A02(c30034E5x, i8);
                c41795JniA05 = AbstractC30035E5y.A05("Twilight Accounts", new JRA("Fetch Twilight Auth Data", new C22457Alx(iA025, 15, c30034E5x)), iA025);
                if (i8 > 0) {
                    C30034E5x.A01(c30034E5x, c41795JniA05);
                    List list5 = ((AbstractC30035E5y) c30034E5x).A05;
                    if (list5 == null) {
                        str = "twilightAccounts";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC30035E5y.A07("", list5, c41795JniA05);
                }
                c30034E5x.A0E(c41795JniA05);
                return C0Es.A00;
            case 16:
                return A02(this);
            case 17:
                return Integer.valueOf(C09670Ly.A00(this.A00 / ((INL) this.A01).A05.A00));
            case 18:
                return new C23047Aw2(this.A00, 0, this.A01);
            case 19:
                IMqttPublishListener iMqttPublishListener = (IMqttPublishListener) this.A01;
                if (iMqttPublishListener != null) {
                    iMqttPublishListener.onSuccess(this.A00);
                }
                return C0Es.A00;
            case 20:
                View view = (View) this.A01;
                int layerType = view.getLayerType();
                int i9 = this.A00;
                if (layerType != i9) {
                    view.setLayerType(i9, null);
                }
                return C0Es.A00;
            case 21:
                return AbstractC93744aC.A0k(((C37034HhT) this.A01).A00, this.A00);
            case 22:
                CharSequence text = ((C37034HhT) this.A01).A00.getText(this.A00);
                C24750yX.A0C(text);
                return text;
            case 23:
                ((AbstractC54591RCk) this.A01).A01 = this.A00;
                return C0Es.A00;
            case 24:
                DAM dam = (DAM) this.A01;
                EBO ebo = dam.A09;
                CharSequence text2 = ebo.getText();
                int i10 = this.A00;
                if (i10 >= 0 && i10 < text2.length()) {
                    char cCharAt = text2.charAt(i10);
                    if (Character.valueOf(cCharAt) != null && cCharAt == '\u200b') {
                        ebo.CqE("", i10, i10 + 1, false);
                    }
                }
                ebo.removeSpan(dam.A0B.getValue());
                ebo.D4U(EBO.A00(ebo), EBO.A00(ebo));
                return C0Es.A00;
            case 25:
                int i11 = this.A00;
                if (i11 != -1) {
                    DAM dam2 = (DAM) this.A01;
                    EBO ebo2 = dam2.A09;
                    ebo2.CqE("", i11, EBO.A00(ebo2), true);
                    ebo2.removeSpan(dam2.A0B.getValue());
                }
                return C0Es.A00;
            case 26:
                Editable editable = (Editable) this.A01;
                editable.replace(this.A00, editable.length(), "");
                return C0Es.A00;
            case 27:
                C24708Bk9 c24708Bk9 = (C24708Bk9) this.A01;
                EmojiSet emojiSet = c24708Bk9.A04;
                boolean zA00 = emojiSet.A00();
                List list6 = emojiSet.A03.A01;
                return zA00 ? AbstractC12100Xa.A0p(list6, this.A00 * c24708Bk9.A01) : list6;
            case 28:
                return ((ECS) ((C6DJ) this.A01)).mResultSet.getNullableLong(this.A00, 61);
            case 29:
                return ((ECS) ((C6DJ) this.A01)).mResultSet.getString(this.A00, 58);
            case 30:
            case 31:
            case 32:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return A04(this, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((ECS) ((C6DJ) this.A01)).mResultSet.getNullableInteger(this.A00, 63);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ((ECS) ((C6DJ) this.A01)).mResultSet.getString(this.A00, 44);
            case 44:
                return ((ECS) ((C6DJ) this.A01)).mResultSet.getString(this.A00, 55);
        }
    }
}
