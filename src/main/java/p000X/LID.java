package p000X;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.quicksilver.common.sharing.GamesContextPickerFilterParams;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameVideoShareMedia;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebook.quicksilver.webviewservice.QuicksilverMatchOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverNTDialogOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverPaymentsActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverShareNTOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverStartScreenOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverSubscribeBotOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverToSOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverTournamentDialogOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LID extends Handler implements OZA {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public NH0 A0K;
    public NQ6 A0L;
    public QuicksilverWebviewService A0M;
    public boolean A0N;

    public static BaseBundle A00(Bundle bundle) {
        return (BaseBundle) bundle.getParcelable("content");
    }

    public static final String A01(String str) {
        File fileA0G = AnonymousClass001.A0G(str);
        try {
            FileReader fileReader = new FileReader(fileA0G);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String line = bufferedReader.readLine();
            bufferedReader.close();
            fileReader.close();
            return line != null ? line : "";
        } catch (IOException unused) {
            return "";
        } finally {
            fileA0G.delete();
        }
    }

    public static final String A02(String str, JSONObject jSONObject) throws JSONException {
        String string = null;
        if (jSONObject.isNull(str)) {
            return null;
        }
        try {
            string = jSONObject.getString(str);
            return string;
        } catch (JSONException unused) {
            return string;
        }
    }

    public static void A03(Context context, LID lid, Class cls) {
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setFlags(268500992);
        AbstractC10200Or.A09(lid.A0M, intent);
    }

    public static final void A04(LID lid) {
        if (lid.A0M == null || ((C48412N3v) C273418w.A0D(lid.A0J)).A0G) {
            return;
        }
        ((C48412N3v) C273418w.A0D(lid.A0J)).A0G = true;
        A03(lid.A0M, lid, QuicksilverTournamentDialogOverlayActivity.class);
    }

    @Override // p000X.OZA
    public void BqW(FbUserSession fbUserSession, String str) throws JSONException {
        MZ2 mz2;
        C24750yX.A0G(fbUserSession, 0);
        if (this.A0M != null) {
            WeakReference weakReference = ((C48412N3v) C273418w.A0D(this.A0J)).A0A;
            if (weakReference != null && weakReference.get() != null) {
                QuicksilverWebviewService quicksilverWebviewService = this.A0M;
                if (quicksilverWebviewService != null) {
                    quicksilverWebviewService.Cmi(str, "ToS already active", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                    return;
                }
                return;
            }
            if (!C48290Myh.A00(this.A06)) {
                QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
                if (quicksilverWebviewService2 != null) {
                    NQ6 nq6 = this.A0L;
                    JSONObject jSONObjectA01 = NQ6.A01(nq6);
                    try {
                        String str2 = nq6.A0L;
                        if (str2 != null) {
                            jSONObjectA01.put("playerID", str2);
                        }
                    } catch (JSONException unused) {
                    }
                    quicksilverWebviewService2.CsM(str, jSONObjectA01);
                    return;
                }
                return;
            }
            QuicksilverWebviewService quicksilverWebviewService3 = this.A0M;
            if (quicksilverWebviewService3 == null || (mz2 = (MZ2) C28231Dh.A01(quicksilverWebviewService3, 132800)) == null) {
                return;
            }
            mz2.A06 = str;
            mz2.A05 = new C47978MrT(fbUserSession, this);
            QuicksilverWebviewService quicksilverWebviewService4 = this.A0M;
            if (quicksilverWebviewService4 != null) {
                LJR ljr = mz2.A04;
                if (ljr == null) {
                    Context context = mz2.A00;
                    ljr = new LJR(context, null, 0);
                    View.inflate(ljr.getContext(), C01932._name_removed__res_0x7f1e06a8, ljr);
                    ljr.A00 = AbstractC22352AkD.A0R(ljr, R.id._name_removed__res_0x7f0b0144);
                    FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
                    LithoView lithoView = ljr.A00;
                    if (lithoView != null) {
                        lithoView.setVisibility(0);
                        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                        BuM buM = new BuM();
                        C46128Lri c46128Lri = new C46128Lri(buM, c41681s6A0L, 0, 0);
                        String[] strArr = {"fbUserSession"};
                        c46128Lri.A03 = strArr;
                        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                        c46128Lri.A02 = bitSetA1D;
                        c46128Lri.A01 = buM;
                        c46128Lri.A00 = c41681s6A0L;
                        bitSetA1D.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        buM.A00 = fbUserSessionA0N;
                        bitSetA1D.set(0);
                        AbstractC88894Cm.A05(bitSetA1D, strArr, 1);
                        c46128Lri.A0D();
                        lithoView.A10(c46128Lri.A01);
                    }
                    mz2.A04 = ljr;
                }
                quicksilverWebviewService4.A06 = ljr;
            }
            A03(this.A0M, this, QuicksilverToSOverlayActivity.class);
        }
    }

    @Override // p000X.OZA
    public void Brg(int i) {
        C48410N3t c48410N3t;
        NMD nmd;
        AbstractC44810L6p.A0Q(this.A08).A0A(EnumC46668MKu.A0Y);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService == null || (c48410N3t = quicksilverWebviewService.A0B) == null || (nmd = c48410N3t.A01) == null) {
            return;
        }
        nmd.A02.D18(i);
    }

    @Override // p000X.OZA
    public void Bsy(String str) throws JSONException {
        if (this.A0M != null) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                jSONObjectA15.put("canCreateShortcut", ((NjB) this.A09.get()).A02());
            } catch (JSONException unused) {
                QuicksilverWebviewService quicksilverWebviewService = this.A0M;
                if (quicksilverWebviewService != null) {
                    quicksilverWebviewService.Cmi(str, "Unknown client error", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                    return;
                }
            }
            QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
            if (quicksilverWebviewService2 != null) {
                quicksilverWebviewService2.CsM(str, jSONObjectA15);
            }
        }
    }

    @Override // p000X.OZA
    public void Btx(String str, String str2) {
        this.A0L.A0M(str, str2);
    }

    @Override // p000X.OZA
    public void Bxl(String str, String str2) {
        C24750yX.A0G(str2, 1);
        AbstractC44810L6p.A0Q(this.A08).A0A(EnumC46668MKu.A04);
        ((C48407N3n) this.A07.get()).A05(AbstractC93754aD.A0M(this.A00), str, str2);
    }

    @Override // p000X.OZA
    public void By8(GamesContextPickerFilterParams gamesContextPickerFilterParams, String str) throws JSONException {
        N36 n36;
        MJ1 mj1A00;
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            quicksilverWebviewService.A0V = str;
            try {
                ((C19p) C272118f.A01(66011)).A02();
                C46938MXc c46938MXc = quicksilverWebviewService.A0I;
                JSONObject jSONObjectA00 = c46938MXc != null ? c46938MXc.A00("context_choose", str, null) : null;
                quicksilverWebviewService.A0W = jSONObjectA00;
                if (jSONObjectA00 != null) {
                    jSONObjectA00.put("dialog_type", "context_choose");
                }
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                NH0 nh0 = quicksilverWebviewService.A0E;
                if (nh0 != null && (n36 = nh0.A0B) != null && (mj1A00 = n36.A00()) != null) {
                    int iOrdinal = mj1A00.ordinal();
                    if (iOrdinal == 7) {
                        jSONObjectA15.put("thread_id", n36.A00);
                    } else if (iOrdinal == 2) {
                        jSONObjectA15.put("group_id", n36.A00);
                    }
                }
                JSONObject jSONObject = quicksilverWebviewService.A0W;
                if (jSONObject != null) {
                    jSONObject.put("game_play_context", jSONObjectA15);
                }
                if (gamesContextPickerFilterParams != null) {
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    jSONObjectA152.put("min_thread_size", gamesContextPickerFilterParams.A02);
                    jSONObjectA152.put("max_thread_size", gamesContextPickerFilterParams.A01);
                    AbstractC44811L6q.A1Q("filters", gamesContextPickerFilterParams.A00, jSONObjectA152);
                    JSONObject jSONObject2 = quicksilverWebviewService.A0W;
                    if (jSONObject2 != null) {
                        jSONObject2.put("filter_params", jSONObjectA152);
                    }
                }
            } catch (JSONException e) {
                NP2.A04((NP2) C273418w.A0D(quicksilverWebviewService.A12), "Error parsing JSON payload for NT Context Choose dialog", e);
            }
            A03(this.A0M, this, QuicksilverNTDialogOverlayActivity.class);
        }
    }

    @Override // p000X.OZA
    public void ByA(String str, JSONArray jSONArray) throws JSONException {
        C24750yX.A0G(jSONArray, 1);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            quicksilverWebviewService.A0V = str;
            try {
                ((C19p) C272118f.A01(66011)).A02();
                C46938MXc c46938MXc = quicksilverWebviewService.A0I;
                quicksilverWebviewService.A0W = c46938MXc != null ? c46938MXc.A00("context_create", str, null) : null;
                NQ6 nq6 = quicksilverWebviewService.A0F;
                HashSet hashSetA0D = nq6 != null ? nq6.A0D(jSONArray) : AnonymousClass001.A0x();
                JSONObject jSONObject = quicksilverWebviewService.A0W;
                if (jSONObject != null) {
                    jSONObject.put("dialog_type", "context_create");
                }
                JSONObject jSONObject2 = quicksilverWebviewService.A0W;
                if (jSONObject2 != null) {
                    NQ6 nq62 = quicksilverWebviewService.A0F;
                    AbstractC44811L6q.A1Q("participant_ids", nq62 != null ? nq62.A0C(hashSetA0D) : null, jSONObject2);
                }
            } catch (JSONException e) {
                NP2.A04((NP2) C273418w.A0D(quicksilverWebviewService.A12), "Error rendering NT Context Create Dialog", e);
            }
            A03(this.A0M, this, QuicksilverNTDialogOverlayActivity.class);
        }
    }

    @Override // p000X.OZA
    public void ByC(String str, String str2) throws JSONException {
        C24750yX.A0G(str2, 1);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            quicksilverWebviewService.A0V = str;
            try {
                ((C19p) C272118f.A01(66011)).A02();
                C46938MXc c46938MXc = quicksilverWebviewService.A0I;
                JSONObject jSONObjectA00 = c46938MXc != null ? c46938MXc.A00("context_switch", str, null) : null;
                quicksilverWebviewService.A0W = jSONObjectA00;
                if (jSONObjectA00 != null) {
                    jSONObjectA00.put("dialog_type", "context_switch");
                }
                JSONObject jSONObject = quicksilverWebviewService.A0W;
                if (jSONObject != null) {
                    jSONObject.put("context_token_id", str2);
                }
                JSONObject jSONObject2 = quicksilverWebviewService.A0W;
                if (jSONObject2 != null) {
                    NH0 nh0 = quicksilverWebviewService.A0E;
                    jSONObject2.put("source_context_token_id", nh0 != null ? nh0.A0G : null);
                }
            } catch (JSONException e) {
                C40294J8p c40294J8p = quicksilverWebviewService.A0L;
                if (c40294J8p != null) {
                    c40294J8p.A00();
                }
                NP2.A04((NP2) C273418w.A0D(quicksilverWebviewService.A12), "Error rendering NT Context Switch Dialog", e);
            }
            A03(this.A0M, this, QuicksilverNTDialogOverlayActivity.class);
        }
    }

    @Override // p000X.OZA
    public void Byj(String str) {
        QuicksilverWebviewService quicksilverWebviewService;
        QuicksilverIntentExtras quicksilverIntentExtras;
        if (this.A0M != null) {
            C0M4 c0m4 = this.A09;
            if (((NjB) c0m4.get()).A02() && ((quicksilverWebviewService = this.A0M) == null || (quicksilverIntentExtras = quicksilverWebviewService.A0K) == null || (!quicksilverIntentExtras.A0O && !quicksilverIntentExtras.A0N))) {
                C47979MrU c47979MrU = new C47979MrU(this, str);
                if (quicksilverWebviewService != null) {
                    quicksilverWebviewService.A0C(c47979MrU, C0RG.A00, str);
                }
                ((NjB) c0m4.get()).A07 = true;
                return;
            }
            QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
            if (quicksilverWebviewService2 != null) {
                quicksilverWebviewService2.Cmi(str, "User cannot create shortcut", "INVALID_OPERATION");
            }
        }
    }

    @Override // p000X.OZA
    public void C57(String str) {
        ((C48407N3n) this.A07.get()).A03(AbstractC93754aD.A0M(this.A00), str);
    }

    @Override // p000X.OZA
    public void C59(String str) {
        this.A0L.A0I(str);
    }

    @Override // p000X.OZA
    public void C5H(String str) {
        ((C48407N3n) this.A07.get()).A04(AbstractC93754aD.A0M(this.A00), str);
    }

    @Override // p000X.OZA
    public void C6O(String str) {
        C273418w.A07(this.A0C).A06(new OCD(this, str));
    }

    @Override // p000X.OZA
    public void C7N() {
        AbstractC44810L6p.A0Q(this.A08).A0A(EnumC46668MKu.A0O);
        C49151Nhb c49151Nhb = (C49151Nhb) C273418w.A0D(this.A0I);
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        c49151Nhb.A03 = num;
        ((C49151Nhb) C273418w.A0D(this.A0I)).A00 = 100;
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            if (quicksilverWebviewService.A0E() || quicksilverWebviewService.A0F()) {
                quicksilverWebviewService.A09();
                return;
            }
            C48410N3t c48410N3t = quicksilverWebviewService.A0B;
            if (c48410N3t != null) {
                c48410N3t.A01();
            }
        }
    }

    @Override // p000X.OZA
    public void C7e(String str, String str2, String str3, String str4) {
        String str5;
        C48215Mw4 c48215Mw4;
        C18Q.A0W(str2, str3, str4);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            QuicksilverIntentExtras quicksilverIntentExtras = quicksilverWebviewService.A0K;
            String str6 = null;
            String str7 = quicksilverIntentExtras != null ? quicksilverIntentExtras.A0I : null;
            NH0 nh0 = quicksilverWebviewService.A0E;
            String str8 = (nh0 == null || (c48215Mw4 = nh0.A09) == null) ? null : c48215Mw4.A0f;
            MY8 my8 = (MY8) AbstractC272018e.A07(quicksilverWebviewService, 132677);
            FbUserSession fbUserSessionA0K = C18P.A0K();
            NH0 nh02 = quicksilverWebviewService.A0E;
            if (nh02 != null) {
                str5 = nh02.A0G;
                str6 = nh02.A0K;
            } else {
                str5 = null;
            }
            C1E6.A0E(new C49925O4k(quicksilverWebviewService, str2, str8, 2), my8.A00(fbUserSessionA0K, str, str2, str3, str4, str8, str5, str6, str7), AbstractC93734aB.A1F(16436));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0109 A[Catch: JSONException -> 0x0111, TryCatch #0 {JSONException -> 0x0111, blocks: (B:128:0x0042, B:130:0x0050, B:131:0x0054, B:134:0x005b, B:135:0x0060, B:138:0x006a, B:140:0x0075, B:142:0x0079, B:144:0x007d, B:145:0x008b, B:147:0x0099, B:149:0x009f, B:151:0x00aa, B:153:0x00b0, B:155:0x00b6, B:157:0x00bc, B:158:0x00c0, B:160:0x00c8, B:162:0x00ce, B:168:0x00f9, B:163:0x00d4, B:165:0x00e3, B:167:0x00f5, B:166:0x00e6, B:169:0x00fd, B:170:0x0105, B:171:0x0109, B:173:0x010d), top: B:204:0x0042, inners: #1 }] */
    @Override // p000X.OZA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C7g(String str, String str2, String str3, String str4) throws JSONException {
        View view;
        C8IE c8ie;
        String strA03;
        JSONObject jSONObject;
        QuicksilverWebviewService quicksilverWebviewService;
        String str5;
        String str6;
        AbstractC93764aE.A0j(1, str2, str3, str4);
        C48215Mw4 c48215Mw4 = this.A0K.A09;
        if (this.A0M == null || c48215Mw4 == null) {
            return;
        }
        ImmutableList immutableList = c48215Mw4.A0I;
        if (immutableList != null && immutableList.contains(AbstractC93754aD.A0t(str2))) {
            quicksilverWebviewService = this.A0M;
            if (quicksilverWebviewService == null) {
                return;
            }
            str5 = "Unable to perform this operation in this game session.";
            str6 = "OPERATION_SUPPRESSED";
        } else {
            if (!c48215Mw4.A0S.contains(str2)) {
                QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
                if (quicksilverWebviewService2 != null) {
                    quicksilverWebviewService2.A0V = str;
                    try {
                        ((C19p) C272118f.A01(66011)).A02();
                        C46938MXc c46938MXc = quicksilverWebviewService2.A0I;
                        strA03 = null;
                        JSONObject jSONObjectA00 = c46938MXc != null ? c46938MXc.A00(str2, str, str3) : null;
                        quicksilverWebviewService2.A0W = jSONObjectA00;
                        if (jSONObjectA00 != null) {
                            jSONObjectA00.put("dialog_type", str2);
                        }
                    } catch (JSONException e) {
                        NP2.A04((NP2) C273418w.A0D(quicksilverWebviewService2.A12), "Error rendering generic dialog", e);
                    }
                    if (str2.equals("custom_invite")) {
                        C273418w.A0G(quicksilverWebviewService2.A0v);
                        if (!NPR.A06() || (jSONObject = quicksilverWebviewService2.A0W) == null) {
                            JSONObject jSONObject2 = quicksilverWebviewService2.A0W;
                            if (jSONObject2 != null) {
                                jSONObject2.put("data", str4);
                            }
                        } else {
                            if (quicksilverWebviewService2.A0I != null) {
                                String strA00 = AbstractC36434HSp.A00(363);
                                String strA002 = AbstractC76793hO.A00(593);
                                try {
                                    JSONObject jSONObjectA18 = C18N.A18(str4);
                                    String strOptString = jSONObjectA18.optString(strA002);
                                    String strOptString2 = jSONObjectA18.optString("extra");
                                    if (strOptString != null && strOptString.length() != 0) {
                                        jSONObjectA18.put("text", strOptString);
                                        jSONObjectA18.remove(strA002);
                                    }
                                    if (strOptString2 != null && strOptString2.length() != 0) {
                                        JSONObject jSONObjectA182 = C18N.A18(strOptString2);
                                        if (strOptString != null && strOptString.length() != 0) {
                                            JSONObject jSONObjectOptJSONObject = jSONObjectA182.optJSONObject(strA00);
                                            String strA003 = AbstractC36434HSp.A00(419);
                                            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
                                                jSONObjectA182.remove(strA003);
                                            } else {
                                                jSONObjectA182.put(strA003, jSONObjectOptJSONObject);
                                                jSONObjectA182.remove(strA00);
                                            }
                                        }
                                        jSONObjectA182.remove(AbstractC36434HSp.A00(298));
                                        if (jSONObjectA182.length() != 0) {
                                            AbstractC44814L6t.A1R(jSONObjectA182, "extra", jSONObjectA18);
                                        } else {
                                            jSONObjectA18.remove("extra");
                                        }
                                    }
                                    jSONObjectA18.remove("image");
                                    jSONObjectA18.remove("cta");
                                    strA03 = C24750yX.A03(jSONObjectA18);
                                } catch (JSONException unused) {
                                    C18960nH.A0G("InstantGameNTViewQueryHelper", "Failed to remove message content from sdk data");
                                    strA03 = str4;
                                }
                            }
                            jSONObject.put("data", strA03);
                        }
                        ((C41911Jra) C273418w.A0D(quicksilverWebviewService2.A0q)).A05(str4);
                    }
                }
                if (!this.A0N) {
                    A03(this.A0M, this, QuicksilverNTDialogOverlayActivity.class);
                    return;
                }
                QuicksilverWebviewService quicksilverWebviewService3 = this.A0M;
                if (quicksilverWebviewService3 != null) {
                    Activity activityA0D = ((C1GO) C273418w.A0D(quicksilverWebviewService3.A0g)).A0D();
                    C24750yX.A0F(activityA0D);
                    HT8 ht8 = new HT8(activityA0D);
                    if (str2.equals("play_in_calls_custom_update_consent")) {
                        C47980MrV c47980MrV = new C47980MrV(quicksilverWebviewService3, str);
                        C24750yX.A0G(activityA0D, 1);
                        LJV ljv = new LJV(activityA0D);
                        ljv.A02 = c47980MrV;
                        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(activityA0D);
                        LayoutInflater.from(activityA0D).inflate(C01932._name_removed__res_0x7f1e0158, ljv);
                        LithoView lithoViewA0R = AbstractC22352AkD.A0R(ljv, R.id._name_removed__res_0x7f0b062a);
                        ljv.A01 = lithoViewA0R;
                        if (lithoViewA0R != null) {
                            C24750yX.A0G(fbUserSessionA08, 1);
                            C24900BnF c24900BnF = new C24900BnF();
                            c24900BnF.A00 = fbUserSessionA08;
                            c24900BnF.A01 = ljv;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoViewA0R.A10(c24900BnF);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        view = ljv;
                    } else {
                        C37343HoH c37343HoHA05 = quicksilverWebviewService3.A05(activityA0D);
                        view = c37343HoHA05;
                        if (c37343HoHA05 == null) {
                            return;
                        }
                    }
                    ht8.A0I(view);
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = ht8.A0L();
                    if (view instanceof LJV) {
                        ((LJV) view).A00 = dialogInterfaceC37358HogA0L;
                        dialogInterfaceC37358HogA0L.setOnDismissListener(new DialogInterfaceOnDismissListenerC48750NQw(quicksilverWebviewService3, str));
                        quicksilverWebviewService3.A07 = dialogInterfaceC37358HogA0L;
                    }
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog = quicksilverWebviewService3.A08;
                    if (dialogInterfaceC37358Hog != null && (c8ie = quicksilverWebviewService3.A0A) != null && c8ie.A0C) {
                        dialogInterfaceC37358Hog.dismiss();
                        quicksilverWebviewService3.A08 = null;
                    }
                    quicksilverWebviewService3.A08 = dialogInterfaceC37358HogA0L;
                    dialogInterfaceC37358HogA0L.show();
                    return;
                }
                return;
            }
            quicksilverWebviewService = this.A0M;
            if (quicksilverWebviewService == null) {
                return;
            }
            str5 = "Can not perform this operation in this game environment.";
            str6 = "INVALID_OPERATION";
        }
        quicksilverWebviewService.Cmi(str, str5, str6);
    }

    @Override // p000X.OZA
    public void C7o(String str) throws JSONException {
        ClipData primaryClip;
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            CharSequence text = "";
            ClipboardManager clipboardManager = (ClipboardManager) quicksilverWebviewService.getSystemService("clipboard");
            boolean z = false;
            if (clipboardManager != null && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() > 0 && primaryClip.getItemAt(0) != null) {
                text = primaryClip.getItemAt(0).getText();
                z = true;
            }
            try {
                if (!z) {
                    QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
                    if (quicksilverWebviewService2 != null) {
                        quicksilverWebviewService2.Cmi(str, "Can't read text from Android clipboard", "CLIENT_UNSUPPORTED_OPERATION");
                        return;
                    }
                    return;
                }
                String string = text.toString();
                C273418w.A0G(this.A0F);
                C1BN.A09();
                String strA00 = AbstractC47365Mgu.A00(string, C18N.A0B(C1CO.A08(), 36594049080625099L));
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("text", strA00);
                QuicksilverWebviewService quicksilverWebviewService3 = this.A0M;
                if (quicksilverWebviewService3 != null) {
                    quicksilverWebviewService3.CsM(str, jSONObjectA15);
                }
            } catch (JSONException unused) {
                QuicksilverWebviewService quicksilverWebviewService4 = this.A0M;
                if (quicksilverWebviewService4 != null) {
                    quicksilverWebviewService4.Cmi(str, "Can't read text from Android clipboard", "CLIENT_UNSUPPORTED_OPERATION");
                }
            }
        }
    }

    @Override // p000X.OZA
    public void C7q(String str) {
        this.A0L.A0J(str);
    }

    @Override // p000X.OZA
    public void C7v(String str, String str2) {
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(this.A0H);
        if (c48352Mzq != null && c48352Mzq.A00() && quicksilverWebviewService != null && ((InterfaceC50558OYn) C273418w.A0D(this.A0G)) != null) {
            ((C4C8) C273418w.A0D(this.A0D)).Chn(new OF3(this, quicksilverWebviewService, str2, str));
            return;
        }
        QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
        if (quicksilverWebviewService2 != null) {
            quicksilverWebviewService2.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
        }
    }

    @Override // p000X.OZA
    public void C7x(String str, List list) {
        C273418w.A07(this.A0C).A06(new OE8(this, str, list));
    }

    @Override // p000X.OZA
    public void C7z(String str, String str2) {
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(this.A0H);
        if (c48352Mzq != null && c48352Mzq.A00() && quicksilverWebviewService != null && ((InterfaceC50558OYn) C273418w.A0D(this.A0G)) != null) {
            ((C4C8) C273418w.A0D(this.A0D)).Chn(new OF4(this, quicksilverWebviewService, str2, str));
            return;
        }
        QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
        if (quicksilverWebviewService2 != null) {
            quicksilverWebviewService2.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
        }
    }

    @Override // p000X.OZA
    public void C81(String str, String str2) {
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(this.A0H);
        if (c48352Mzq != null && c48352Mzq.A00() && quicksilverWebviewService != null && ((InterfaceC50558OYn) C273418w.A0D(this.A0G)) != null) {
            ((C4C8) C273418w.A0D(this.A0D)).Chn(new OF5(this, quicksilverWebviewService, str2, str));
            return;
        }
        QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
        if (quicksilverWebviewService2 != null) {
            quicksilverWebviewService2.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
        }
    }

    @Override // p000X.OZA
    public void C83(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A0L.A0K(str, str2);
    }

    @Override // p000X.OZA
    public void C8N(String str) {
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(this.A0H);
            if (c48352Mzq == null || !c48352Mzq.A00() || ((InterfaceC50558OYn) C273418w.A0D(this.A0G)) == null) {
                quicksilverWebviewService.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
            } else {
                ((C4C8) C273418w.A0D(this.A0D)).Chn(new OCE(quicksilverWebviewService, str));
            }
        }
    }

    @Override // p000X.OZA
    public void C9L(String str, String str2) {
        C48410N3t c48410N3t;
        C24750yX.A0G(str2, 1);
        AbstractC44810L6p.A0Q(this.A08).A0A(EnumC46668MKu.A0X);
        C273418w.A07(this.A0C).A06(new OE9(this, str, str2));
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService == null || quicksilverWebviewService.A0E() || quicksilverWebviewService.A0F()) {
            return;
        }
        AbstractC93754aD.A14(this.A00);
        if (((C48412N3v) C273418w.A0D(this.A0J)).A0F) {
            return;
        }
        ((C48412N3v) C273418w.A0D(this.A0J)).A0F = true;
        QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
        if (quicksilverWebviewService2 == null || (c48410N3t = quicksilverWebviewService2.A0B) == null) {
            return;
        }
        LJU lju = c48410N3t.A05;
        C24750yX.A0K(lju, "null cannot be cast to non-null type android.view.ViewGroup");
        quicksilverWebviewService2.A05 = lju;
        Intent intentA0E = C18N.A0E(quicksilverWebviewService2, QuicksilverStartScreenOverlayActivity.class);
        intentA0E.setFlags(268500992);
        c48410N3t.A02();
        AbstractC10200Or.A09(quicksilverWebviewService2, intentA0E);
    }

    @Override // p000X.OZA
    public void CBw(String str, String str2, String str3) {
        String str4 = this.A0L.A0L;
        C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(this.A0H);
        if (c48352Mzq != null && c48352Mzq.A00() && this.A0M != null && ((InterfaceC50558OYn) C273418w.A0D(this.A0G)) != null) {
            ((C4C8) C273418w.A0D(this.A0D)).Chn(new OFX(this, str2, str4, str, str3));
            return;
        }
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            quicksilverWebviewService.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
        }
    }

    @Override // p000X.OZA
    public void CBy(String str, String str2, String str3) {
        boolean zA1Z = AbstractC22357AkI.A1Z(str3);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(this.A0H);
            if (c48352Mzq != null && c48352Mzq.A00() == zA1Z && ((InterfaceC50558OYn) C273418w.A0D(this.A0G)) != null) {
                ((C4C8) C273418w.A0D(this.A0D)).Chn(new OFY(this, quicksilverWebviewService, str, str2, str3));
                return;
            }
            QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
            if (quicksilverWebviewService2 != null) {
                quicksilverWebviewService2.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0045  */
    @Override // p000X.OZA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CDn(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2) {
        C45007LJn c45007LJn;
        C48215Mw4 c48215Mw4;
        C48215Mw4 c48215Mw42;
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            quicksilverWebviewService.A0U = str;
            NH0 nh0 = quicksilverWebviewService.A0E;
            String str11 = null;
            EnumC25981CMb enumC25981CMb = (nh0 == null || (c48215Mw42 = nh0.A09) == null) ? null : c48215Mw42.A09;
            C45007LJn c45007LJn2 = quicksilverWebviewService.A0Q;
            if (c45007LJn2 != null) {
                c45007LJn2.setVisibility(0);
                c45007LJn = quicksilverWebviewService.A0Q;
                if (c45007LJn != null) {
                    NzP nzP = new NzP(quicksilverWebviewService);
                    NH0 nh02 = quicksilverWebviewService.A0E;
                    if (nh02 != null && (c48215Mw4 = nh02.A09) != null) {
                        str11 = c48215Mw4.A0i;
                    }
                    c45007LJn.A00(nzP, str11, str3, str4, str5, str6);
                }
            } else if (enumC25981CMb != null) {
                ContextThemeWrapper contextThemeWrapper = quicksilverWebviewService.A03;
                if (contextThemeWrapper == null) {
                    contextThemeWrapper = new ContextThemeWrapper(quicksilverWebviewService, C01942._name_removed__res_0x7f1f0310);
                    quicksilverWebviewService.A03 = contextThemeWrapper;
                }
                c45007LJn2 = new C45007LJn(contextThemeWrapper, null, 0);
                EnumC25981CMb enumC25981CMb2 = EnumC25981CMb.LANDSCAPE;
                Context context = c45007LJn2.getContext();
                int i = C01932._name_removed__res_0x7f1e06a1;
                if (enumC25981CMb == enumC25981CMb2) {
                    i = C01932._name_removed__res_0x7f1e06a2;
                }
                View.inflate(context, i, c45007LJn2);
                quicksilverWebviewService.A0Q = c45007LJn2;
                c45007LJn2.setVisibility(0);
                c45007LJn = quicksilverWebviewService.A0Q;
                if (c45007LJn != null) {
                }
            }
            A03(this.A0M, this, QuicksilverMatchOverlayActivity.class);
        }
    }

    @Override // p000X.OZA
    public void CJc(String str) {
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            Vibrator vibrator = (Vibrator) quicksilverWebviewService.getSystemService("vibrator");
            if (vibrator == null || !vibrator.hasVibrator()) {
                QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
                if (quicksilverWebviewService2 != null) {
                    quicksilverWebviewService2.Cmi(str, "Device does not support haptic feedback", "CLIENT_UNSUPPORTED_OPERATION");
                    return;
                }
                return;
            }
            vibrator.vibrate(VibrationEffect.createOneShot(200L, -1));
            QuicksilverWebviewService quicksilverWebviewService3 = this.A0M;
            if (quicksilverWebviewService3 != null) {
                quicksilverWebviewService3.CsM(str, AnonymousClass001.A15());
            }
        }
    }

    @Override // p000X.OZA
    public void CMy(int i) {
        C48410N3t c48410N3t;
        NMD nmd;
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null && (c48410N3t = quicksilverWebviewService.A0B) != null && (nmd = c48410N3t.A01) != null) {
            nmd.A02.D0x(i);
        }
        ((C49151Nhb) C273418w.A0D(this.A0I)).A00 = i;
    }

    @Override // p000X.OZA
    public void CNN(String str, String str2, String str3) {
        C24750yX.A0G(str2, 1);
        AbstractC44810L6p.A0Q(this.A08).A0A(EnumC46668MKu.A0d);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            Intent intentA0E = C18N.A0E(quicksilverWebviewService, QuicksilverPaymentsActivity.class);
            intentA0E.setFlags(268500992);
            intentA0E.putExtra("promiseID", str);
            intentA0E.putExtra("productID", str2);
            intentA0E.putExtra("developerPayload", str3);
            AbstractC10200Or.A09(this.A0M, intentA0E);
        }
    }

    @Override // p000X.OZA
    public void CNk() {
        ((C4C8) C273418w.A0D(this.A0D)).Chn(new RunnableC50027O8v(this));
    }

    @Override // p000X.OZA
    public void COg() {
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0A(EnumC46668MKu.A0i);
            C0M4 c0m4 = quicksilverWebviewService.A15.A00;
            L8T l8t = (L8T) c0m4.get();
            if (l8t != null) {
                l8t.A03();
            }
            QuicksilverScreenshotDetector quicksilverScreenshotDetector = (QuicksilverScreenshotDetector) c0m4.get();
            if (quicksilverScreenshotDetector != null) {
                quicksilverScreenshotDetector.A00.add(new NzM(quicksilverWebviewService));
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("showscreenshoticon", true);
            quicksilverWebviewService.A0B(bundleA0G, MJD.A0S);
        }
    }

    @Override // p000X.OZA
    public void CTT(String str, String str2, String str3, String str4, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        ImmutableSet immutableSet;
        AbstractC93764aE.A0j(1, str2, str3, str4);
        C48215Mw4 c48215Mw4 = this.A0K.A09;
        if (c48215Mw4 != null && (immutableSet = c48215Mw4.A0T) != null && immutableSet.contains(str2)) {
            QuicksilverWebviewService quicksilverWebviewService = this.A0M;
            if (quicksilverWebviewService != null) {
                quicksilverWebviewService.Cmi(str, "Can not perform this operation in this game environment.", "INVALID_OPERATION");
                return;
            }
            return;
        }
        if (!z) {
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A00);
            NPc nPcA0R = AbstractC44810L6p.A0R(((C48407N3n) this.A07.get()).A03);
            C24750yX.A0G(fbUserSessionA0M, 0);
            if (str2.equals("SDK_EVENT")) {
                try {
                    JSONArray jSONArrayOptJSONArray = C18N.A18(str4).optJSONArray("events");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject2 != null && C24750yX.areEqual(jSONObjectOptJSONObject2.optString("type"), "API") && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("type");
                                String strOptString2 = jSONObjectOptJSONObject.optString("name");
                                String strOptString3 = jSONObjectOptJSONObject.optString("extra_data");
                                LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("request", str2), C18N.A17("sdk_version", str3), C18N.A17("data", strOptString3));
                                if (C24750yX.areEqual(strOptString, "api_begin_async") && C24750yX.areEqual(strOptString2, "payments_getCatalogAsync")) {
                                    nPcA0R.A0C(linkedHashMapA07, false);
                                } else if (C24750yX.areEqual(strOptString, "api_begin_async") && C24750yX.areEqual(strOptString2, "payments_getPurchasesAsync")) {
                                    nPcA0R.A0E(linkedHashMapA07, false);
                                } else if (C24750yX.areEqual(strOptString, "api_begin_async") && C24750yX.areEqual(strOptString2, "payments_consumePurchaseAsync")) {
                                    C24750yX.A0F(strOptString3);
                                    nPcA0R.A08(strOptString3, linkedHashMapA07, false);
                                } else if (C24750yX.areEqual(strOptString, "api_resolve_async") && C24750yX.areEqual(strOptString2, "payments_getCatalogAsync")) {
                                    nPcA0R.A0D(linkedHashMapA07, false);
                                } else if (C24750yX.areEqual(strOptString, "api_resolve_async") && C24750yX.areEqual(strOptString2, "payments_getPurchasesAsync")) {
                                    nPcA0R.A0F(linkedHashMapA07, false);
                                } else if (C24750yX.areEqual(strOptString, "api_resolve_async") && C24750yX.areEqual(strOptString2, "payments_consumePurchaseAsync")) {
                                    C24750yX.A0F(strOptString3);
                                    nPcA0R.A09(strOptString3, linkedHashMapA07, false);
                                } else if (C24750yX.areEqual(strOptString, "api_reject_async")) {
                                    String strOptString4 = jSONObjectOptJSONObject.optString("code");
                                    String strOptString5 = jSONObjectOptJSONObject.optString("errorMessage");
                                    linkedHashMapA07.put("code", strOptString4);
                                    linkedHashMapA07.put("errorMessage", strOptString5);
                                    if (strOptString2 != null) {
                                        int iHashCode = strOptString2.hashCode();
                                        if (iHashCode != -527362450) {
                                            if (iHashCode != 623234353) {
                                                if (iHashCode == 810276679 && strOptString2.equals("payments_getCatalogAsync")) {
                                                    C24750yX.A0F(strOptString5);
                                                    nPcA0R.A0A(strOptString5, linkedHashMapA07, false);
                                                }
                                            } else if (strOptString2.equals("payments_consumePurchaseAsync")) {
                                                C24750yX.A0F(strOptString3);
                                                C24750yX.A0F(strOptString5);
                                            }
                                        } else if (strOptString2.equals("payments_getPurchasesAsync")) {
                                            C24750yX.A0F(strOptString5);
                                            nPcA0R.A0B(strOptString5, linkedHashMapA07, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        ((C4C8) C273418w.A0D(this.A0D)).Chn(new RunnableC50178OFm(this, str, str2, str3, str4, z));
    }

    @Override // p000X.OZA
    public void CTo(String str, String str2) {
        C24750yX.A0G(str2, 1);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            ClipboardManager clipboardManager = (ClipboardManager) quicksilverWebviewService.getSystemService("clipboard");
            if (clipboardManager == null) {
                QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
                if (quicksilverWebviewService2 != null) {
                    quicksilverWebviewService2.Cmi(str, "Can't write text in Android clipboard", "CLIENT_UNSUPPORTED_OPERATION");
                    return;
                }
                return;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied text from the game", str2));
            QuicksilverWebviewService quicksilverWebviewService3 = this.A0M;
            if (quicksilverWebviewService3 != null) {
                quicksilverWebviewService3.CsM(str, AnonymousClass001.A15());
            }
        }
    }

    @Override // p000X.OZA
    public void CTv(String str, JSONObject jSONObject) {
        C273418w.A07(this.A0C).A06(new OEA(this, str, jSONObject));
    }

    @Override // p000X.OZA
    public void CTx(String str) {
        this.A0K.A0J = str;
    }

    @Override // p000X.OZA
    public void CU6(InstantGameShareMedia instantGameShareMedia, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, boolean z) throws JSONException {
        QuicksilverWebviewService quicksilverWebviewService;
        C24750yX.A0G(str2, 1);
        if (!(instantGameShareMedia instanceof InstantGameImageShareMedia) || (quicksilverWebviewService = this.A0M) == null) {
            C41708JmD c41708JmD = (C41708JmD) this.A01.get();
            if (C41708JmD.A00(c41708JmD)) {
                C273418w.A0C(c41708JmD.A00).markerPoint(57544077, "NonMediaNotSupportedState");
            }
            QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
            if (quicksilverWebviewService2 != null) {
                quicksilverWebviewService2.Cmi(str, "NonImage Shares not supported", "CLIENT_UNSUPPORTED_OPERATION");
                return;
            }
            return;
        }
        try {
            jSONObject.put("image", ((InstantGameImageShareMedia) instantGameShareMedia).A00);
            ((C41911Jra) C273418w.A0D(quicksilverWebviewService.A0q)).A05(jSONObject.toString());
        } catch (Exception e) {
            NP2.A04((NP2) C273418w.A0D(quicksilverWebviewService.A12), "Error rendering share dialog", e);
        }
        MVQ mvq = new MVQ();
        mvq.A03 = str;
        mvq.A01 = str3;
        mvq.A02 = str4;
        mvq.A04 = str5;
        mvq.A05 = str2;
        mvq.A06 = z;
        mvq.A00 = instantGameShareMedia;
        quicksilverWebviewService.A0S = mvq;
        A03(this.A0M, this, QuicksilverShareNTOverlayActivity.class);
    }

    @Override // p000X.OZA
    public void CUJ(String str, String str2) {
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(this.A0H);
        if (c48352Mzq != null && c48352Mzq.A00() && quicksilverWebviewService != null && ((InterfaceC50558OYn) C273418w.A0D(this.A0G)) != null) {
            ((C4C8) C273418w.A0D(this.A0D)).Chn(new OF6(this, quicksilverWebviewService, str2, str));
            return;
        }
        QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
        if (quicksilverWebviewService2 != null) {
            quicksilverWebviewService2.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
        }
    }

    @Override // p000X.OZA
    public void CXZ(String str) {
        C48322MzG c48322MzG;
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            FbUserSession fbUserSessionA0K = C18P.A0K();
            NFN nfn = quicksilverWebviewService.A0C;
            quicksilverWebviewService.A0H = nfn != null ? nfn.A01(quicksilverWebviewService, fbUserSessionA0K, quicksilverWebviewService, str) : null;
            QuicksilverWebviewService quicksilverWebviewService2 = this.A0M;
            if (quicksilverWebviewService2 == null || C273418w.A0D(quicksilverWebviewService2.A0z) == null) {
                A03(this.A0M, this, QuicksilverSubscribeBotOverlayActivity.class);
                return;
            }
            QuicksilverWebviewService quicksilverWebviewService3 = this.A0M;
            if (quicksilverWebviewService3 == null || (c48322MzG = (C48322MzG) C273418w.A0D(quicksilverWebviewService3.A0z)) == null) {
                return;
            }
            Integer num = C0RG.A01;
            NzT nzT = new NzT(this);
            C24750yX.A0G(num, 0);
            MRN mrn = new MRN();
            mrn.A01 = num;
            mrn.A00 = nzT;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c48322MzG.A00(mrn, C0RG.A00);
        }
    }

    @Override // p000X.OZA
    public void CZ1(String str, String str2, String str3) throws JSONException {
        C48215Mw4 c48215Mw4;
        C18P.A1I(str2, str3);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            quicksilverWebviewService.A0V = str;
            try {
                ((C19p) C272118f.A01(66011)).A02();
                C46938MXc c46938MXc = quicksilverWebviewService.A0I;
                String str4 = null;
                JSONObject jSONObjectA00 = c46938MXc != null ? c46938MXc.A00("game_switch", str, null) : null;
                quicksilverWebviewService.A0W = jSONObjectA00;
                if (jSONObjectA00 != null) {
                    jSONObjectA00.put("game_id", str2);
                }
                JSONObject jSONObject = quicksilverWebviewService.A0W;
                if (jSONObject != null) {
                    jSONObject.put("dialog_type", "game_switch");
                }
                JSONObject jSONObject2 = quicksilverWebviewService.A0W;
                if (jSONObject2 != null) {
                    NH0 nh0 = quicksilverWebviewService.A0E;
                    if (nh0 != null && (c48215Mw4 = nh0.A09) != null) {
                        str4 = c48215Mw4.A0f;
                    }
                    jSONObject2.put("source_game_id", str4);
                }
                JSONObject jSONObject3 = quicksilverWebviewService.A0W;
                if (jSONObject3 != null) {
                    jSONObject3.put("entry_point", str3);
                }
            } catch (JSONException e) {
                NP2.A04((NP2) C273418w.A0D(quicksilverWebviewService.A12), "Error rendering NT Game Switch Dialog", e);
            }
            A03(this.A0M, this, QuicksilverNTDialogOverlayActivity.class);
        }
    }

    @Override // p000X.OZA
    public void CcO(JSONObject jSONObject) throws JSONException {
        NQ6 nq6 = this.A0L;
        nq6.A0H(null);
        ((C41911Jra) this.A04.get()).A04(AbstractC93754aD.A0M(this.A00), jSONObject);
        QuicksilverWebviewService quicksilverWebviewService = this.A0M;
        if (quicksilverWebviewService != null) {
            quicksilverWebviewService.CvB(MJD.A0M, nq6.A0F());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:1037:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:1135:0x0905 A[Catch: JSONException -> 0x0915, TryCatch #2 {JSONException -> 0x0915, blocks: (B:1113:0x0874, B:1115:0x0884, B:1117:0x088a, B:1118:0x088e, B:1120:0x08b3, B:1122:0x08bd, B:1124:0x08c7, B:1126:0x08cd, B:1128:0x08d3, B:1130:0x08df, B:1136:0x090c, B:1134:0x08f7, B:1133:0x08ed, B:1135:0x0905), top: B:1150:0x0874, inners: #3, #4 }] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) throws JSONException {
        QuicksilverWebviewService quicksilverWebviewService;
        String str;
        C49Y c49y;
        String str2;
        C48215Mw4 c48215Mw4;
        QuicksilverWebviewService quicksilverWebviewService2;
        QuicksilverWebviewService quicksilverWebviewService3;
        C48215Mw4 c48215Mw42;
        String strA0Z;
        String string;
        String strA0Z2;
        String strA0Z3;
        String strA0Z4;
        String strA0Z5;
        String strA0Z6;
        String strA0Z7;
        String strA0Z8;
        String strA0Z9;
        String strA0Z10;
        String strA0Z11;
        String strA0Z12;
        InstantGameShareMedia instantGameShareMedia;
        String string2;
        String strA0Z13;
        String string3;
        String strA0Z14;
        String strA0Z15;
        String strA0Z16;
        String string4;
        String strA0Z17;
        String strA0Z18;
        C48322MzG c48322MzG;
        String str3;
        String strA0Z19;
        QuicksilverWebviewService quicksilverWebviewService4;
        C24750yX.A0G(message, 0);
        Object obj = message.obj;
        C24750yX.A0K(obj, "null cannot be cast to non-null type android.os.Bundle");
        Bundle bundle = (Bundle) obj;
        bundle.setClassLoader(C18O.A0Q(this));
        Serializable serializable = bundle.getSerializable("type");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum");
        WebViewToServiceMessageEnum webViewToServiceMessageEnum = (WebViewToServiceMessageEnum) serializable;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A00);
        if (!WebViewToServiceMessageEnum.A00.contains(webViewToServiceMessageEnum)) {
            Object parcelable = bundle.getParcelable("content");
            NH0 nh0 = this.A0K;
            C48215Mw4 c48215Mw43 = nh0.A09;
            if (c48215Mw43 == null || !c48215Mw43.A0U.contains(webViewToServiceMessageEnum.name())) {
                MRL mrlA03 = nh0.A03(webViewToServiceMessageEnum.toString(), parcelable instanceof Bundle ? ((BaseBundle) parcelable).getString("request") : null);
                if (!mrlA03.A01) {
                    str3 = mrlA03.A00;
                    if (str3 == null) {
                        str3 = "Can not perform this operation for unknown reason.";
                    }
                }
            } else {
                str3 = "Can not perform this operation in this game environment.";
            }
            BaseBundle baseBundle = (BaseBundle) bundle.getParcelable("content");
            if (baseBundle == null || (strA0Z19 = AbstractC44813L6s.A0Z(baseBundle)) == null || (quicksilverWebviewService4 = this.A0M) == null) {
                return;
            }
            quicksilverWebviewService4.Cmi(strA0Z19, str3, "INVALID_OPERATION");
        }
        String strA0Z20 = "url";
        if (this.A0M != null) {
            Object obj2 = message.obj;
            C24750yX.A0K(obj2, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle2 = (Bundle) obj2;
            try {
                try {
                } catch (IllegalArgumentException | JSONException unused) {
                    return;
                }
            } catch (JSONException unused2) {
                quicksilverWebviewService = this.A0M;
                if (quicksilverWebviewService == null) {
                    return;
                } else {
                    str = "Missing or malformed object data";
                }
            }
            switch (webViewToServiceMessageEnum == null ? -1 : webViewToServiceMessageEnum.ordinal()) {
                case 0:
                    QuicksilverWebviewService quicksilverWebviewService5 = this.A0M;
                    if (quicksilverWebviewService5 != null) {
                        quicksilverWebviewService5.A0Z = true;
                    }
                    Messenger messenger = message.replyTo;
                    if (quicksilverWebviewService5 != null) {
                        quicksilverWebviewService5.A02 = messenger;
                        quicksilverWebviewService5.A0A();
                    }
                    QuicksilverWebviewService quicksilverWebviewService6 = this.A0M;
                    if (quicksilverWebviewService6 != null) {
                        NH0 nh02 = quicksilverWebviewService6.A0E;
                        if (nh02 != null && (c48215Mw4 = nh02.A09) != null) {
                            FbUserSession fbUserSessionA0K = C18P.A0K();
                            C40340JAj c40340JAj = (C40340JAj) C273418w.A0D(quicksilverWebviewService6.A0t);
                            String str4 = c48215Mw4.A0f;
                            NH0 nh03 = quicksilverWebviewService6.A0E;
                            c40340JAj.A02(fbUserSessionA0K, new NzC(quicksilverWebviewService6), str4, nh03 != null ? nh03.A0G : null, null);
                            break;
                        }
                    }
                    break;
                case 1:
                    BaseBundle baseBundleA00 = A00(bundle2);
                    if (baseBundleA00 != null) {
                        String string5 = baseBundleA00.getString("logTag", "");
                        String string6 = baseBundleA00.getString("message", "");
                        NP2 np2A0Q = AbstractC44810L6p.A0Q(this.A08);
                        C24750yX.A0F(string5);
                        C24750yX.A0F(string6);
                        np2A0Q.A0J(string5, string6);
                        break;
                    }
                    break;
                case 2:
                    BaseBundle baseBundleA002 = A00(bundle2);
                    if (baseBundleA002 != null) {
                        String string7 = baseBundleA002.getString("logTag", "");
                        C24750yX.A0F(string7);
                        AbstractC44810L6p.A0Q(this.A08).A0A(EnumC46668MKu.valueOf(string7));
                        break;
                    }
                    break;
                case 3:
                    C48215Mw4 c48215Mw44 = this.A0K.A09;
                    if (c48215Mw44 != null && c48215Mw44.A10 && (quicksilverWebviewService3 = this.A0M) != null) {
                        QuicksilverIntentExtras quicksilverIntentExtras = quicksilverWebviewService3.A0K;
                        if (quicksilverIntentExtras == null || (!quicksilverIntentExtras.A0O && !quicksilverIntentExtras.A0N)) {
                            C02S c02s = (C02S) this.A03.get();
                            if ((c02s != null ? c02s.A02 : null) == C02P.A0D) {
                                QuicksilverWebviewService quicksilverWebviewService7 = this.A0M;
                                if (quicksilverWebviewService7 != null) {
                                    quicksilverWebviewService7.A06();
                                    break;
                                }
                            }
                            quicksilverWebviewService2 = this.A0M;
                            if (quicksilverWebviewService2 == null) {
                                quicksilverWebviewService2.A07();
                                break;
                            }
                        }
                    }
                    break;
                case 4:
                    AbstractC44810L6p.A0Q(this.A08).A0M(false);
                    QuicksilverWebviewService quicksilverWebviewService8 = this.A0M;
                    if (quicksilverWebviewService8 != null) {
                        NH0 nh04 = quicksilverWebviewService8.A0E;
                        boolean z = false;
                        if ((nh04 != null ? nh04.A09 : null) != null && (nh04 == null || (c48215Mw42 = nh04.A09) == null || !c48215Mw42.A0s)) {
                            z = true;
                        }
                        quicksilverWebviewService8.A0X = z;
                        break;
                    }
                    break;
                case 5:
                    AbstractC44810L6p.A0Q(this.A08).A0M(false);
                    break;
                case 6:
                    AbstractC44810L6p.A0Q(this.A08).A0A(EnumC46668MKu.A0n);
                    break;
                case 7:
                    C46952MXu c46952MXu = (C46952MXu) this.A0B.get();
                    if (c46952MXu.A04) {
                        NP2 np2 = (NP2) C273418w.A0D(c46952MXu.A02);
                        MI0 mi0 = MI0.A02;
                        np2.A0F = false;
                        np2.A02 = C273418w.A01(np2.A08);
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("cause", mi0.resumeTag);
                        np2.A0C(EnumC46668MKu.A0E, mapA0w);
                    }
                    c46952MXu.A04 = false;
                    break;
                case 8:
                    C46952MXu c46952MXu2 = (C46952MXu) this.A0B.get();
                    if (!c46952MXu2.A04) {
                        AbstractC44810L6p.A1I(C273318u.A05(c46952MXu2.A00, 65552));
                        NP2 np22 = (NP2) C273418w.A0D(c46952MXu2.A02);
                        MI0 mi02 = MI0.A02;
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        mapA0w2.put("cause", mi02.pauseTag);
                        np22.A0C(EnumC46668MKu.A0C, mapA0w2);
                        np22.A0F = true;
                    }
                    c46952MXu2.A04 = true;
                    break;
                case 9:
                    if (this.A0M != null) {
                        C7g("generalSharePromiseId", "general_game_share", "", "");
                        break;
                    }
                    break;
                case 10:
                    QuicksilverWebviewService quicksilverWebviewService9 = this.A0M;
                    if (quicksilverWebviewService9 != null) {
                        long jA00 = C273418w.A00(quicksilverWebviewService9.A0k);
                        ((C461020s) C273418w.A0D(quicksilverWebviewService9.A19)).CaX(jA00);
                        ((C80973pS) C273418w.A0D(quicksilverWebviewService9.A0r)).CaX(jA00);
                        break;
                    }
                    break;
                case 11:
                    quicksilverWebviewService2 = this.A0M;
                    if (quicksilverWebviewService2 == null) {
                    }
                    break;
                case 12:
                    c49y = (C49Y) C273418w.A0D(this.A0E);
                    str2 = "PLAY_GAME_PAUSED";
                    c49y.Cus(str2);
                    break;
                case 13:
                    c49y = (C49Y) C273418w.A0D(this.A0E);
                    str2 = "PLAY_GAME_RESUMED";
                    c49y.Cus(str2);
                    break;
                case 14:
                    BaseBundle baseBundleA003 = A00(bundle2);
                    if (baseBundleA003 != null) {
                        String strA0Z21 = AbstractC44813L6s.A0Z(baseBundleA003);
                        String string8 = baseBundleA003.getString("sdkVersion", "");
                        if (strA0Z21 != null) {
                            C24750yX.A0F(string8);
                            C9L(strA0Z21, string8);
                            break;
                        }
                    }
                    break;
                case 15:
                    BaseBundle baseBundleA004 = A00(bundle2);
                    if (baseBundleA004 != null) {
                        Brg(baseBundleA004.getInt("data"));
                        break;
                    }
                    break;
                case 16:
                    BaseBundle baseBundleA005 = A00(bundle2);
                    if (baseBundleA005 != null) {
                        CMy(baseBundleA005.getInt("data"));
                        break;
                    }
                    break;
                case 17:
                    C7N();
                    break;
                case 18:
                    BaseBundle baseBundleA006 = A00(bundle2);
                    if (baseBundleA006 != null) {
                        baseBundleA006.getInt("data");
                        break;
                    }
                    break;
                case 19:
                    BaseBundle baseBundleA007 = A00(bundle2);
                    if (baseBundleA007 != null) {
                        CTx(AbstractC44810L6p.A0i(baseBundleA007, "data", ""));
                        break;
                    }
                    break;
                case 20:
                    BaseBundle baseBundleA008 = A00(bundle2);
                    if (baseBundleA008 != null) {
                        String strA0Z22 = AbstractC44813L6s.A0Z(baseBundleA008);
                        String string9 = baseBundleA008.getString("placementID");
                        if (strA0Z22 != null && string9 != null) {
                            C7v(strA0Z22, string9);
                            break;
                        }
                    }
                    break;
                case 21:
                    BaseBundle baseBundleA009 = A00(bundle2);
                    if (baseBundleA009 != null) {
                        String strA0Z23 = AbstractC44813L6s.A0Z(baseBundleA009);
                        String string10 = baseBundleA009.getString("placementID");
                        if (strA0Z23 != null && string10 != null) {
                            C81(strA0Z23, string10);
                            break;
                        }
                    }
                    break;
                case 22:
                    BaseBundle baseBundleA0010 = A00(bundle2);
                    if (baseBundleA0010 != null) {
                        String strA0Z24 = AbstractC44813L6s.A0Z(baseBundleA0010);
                        String string11 = baseBundleA0010.getString("placementID");
                        if (strA0Z24 != null && string11 != null) {
                            C7z(strA0Z24, string11);
                            break;
                        }
                    }
                    break;
                case 23:
                    BaseBundle baseBundleA0011 = A00(bundle2);
                    if (baseBundleA0011 != null) {
                        String strA0Z25 = AbstractC44813L6s.A0Z(baseBundleA0011);
                        String string12 = baseBundleA0011.getString("adInstanceID");
                        String string13 = baseBundleA0011.getString("userIntentLevel");
                        if (strA0Z25 != null && string12 != null) {
                            CBw(strA0Z25, string12, string13);
                            break;
                        }
                    }
                    break;
                case 24:
                    BaseBundle baseBundleA0012 = A00(bundle2);
                    if (baseBundleA0012 != null) {
                        String strA0Z26 = AbstractC44813L6s.A0Z(baseBundleA0012);
                        String string14 = baseBundleA0012.getString("adInstanceID");
                        if (strA0Z26 != null && string14 != null) {
                            CUJ(strA0Z26, string14);
                            break;
                        }
                    }
                    break;
                case 25:
                    BaseBundle baseBundleA0013 = A00(bundle2);
                    if (baseBundleA0013 != null) {
                        String strA0Z27 = AbstractC44813L6s.A0Z(baseBundleA0013);
                        String string15 = baseBundleA0013.getString("placementID");
                        String string16 = baseBundleA0013.getString("bannerPosition");
                        if (strA0Z27 != null && string15 != null && string16 != null) {
                            CBy(strA0Z27, string15, string16);
                            break;
                        }
                    }
                    break;
                case 26:
                    BaseBundle baseBundleA0014 = A00(bundle2);
                    if (baseBundleA0014 != null && (strA0Z4 = AbstractC44813L6s.A0Z(baseBundleA0014)) != null) {
                        C8N(strA0Z4);
                        break;
                    }
                    break;
                case 27:
                    BaseBundle baseBundleA0015 = A00(bundle2);
                    if (baseBundleA0015 != null && (strA0Z5 = AbstractC44813L6s.A0Z(baseBundleA0015)) != null) {
                        C57(strA0Z5);
                        break;
                    }
                    break;
                case 28:
                    BaseBundle baseBundleA0016 = A00(bundle2);
                    if (baseBundleA0016 != null && (strA0Z6 = AbstractC44813L6s.A0Z(baseBundleA0016)) != null) {
                        C5H(strA0Z6);
                        break;
                    }
                    break;
                case 29:
                    BaseBundle baseBundleA0017 = A00(bundle2);
                    if (baseBundleA0017 != null) {
                        String strA0Z28 = AbstractC44813L6s.A0Z(baseBundleA0017);
                        String string17 = baseBundleA0017.getString("token");
                        if (strA0Z28 != null && string17 != null) {
                            Bxl(strA0Z28, string17);
                            break;
                        }
                    }
                    break;
                case 30:
                    BaseBundle baseBundleA0018 = A00(bundle2);
                    if (baseBundleA0018 != null) {
                        String strA0Z29 = AbstractC44813L6s.A0Z(baseBundleA0018);
                        String string18 = baseBundleA0018.getString("productID");
                        String string19 = baseBundleA0018.getString("developerPayload");
                        if (strA0Z29 != null && string18 != null) {
                            CNN(strA0Z29, string18, string19);
                            break;
                        }
                    }
                    break;
                case 31:
                    BaseBundle baseBundleA0019 = A00(bundle2);
                    if (baseBundleA0019 != null) {
                        String strA0Z30 = AbstractC44813L6s.A0Z(baseBundleA0019);
                        String string20 = baseBundleA0019.getString("data");
                        if (strA0Z30 != null && string20 != null) {
                            CTv(strA0Z30, C18N.A18(string20));
                            break;
                        }
                    }
                    break;
                case 32:
                    BaseBundle baseBundleA0020 = A00(bundle2);
                    if (baseBundleA0020 != null && (strA0Z = AbstractC44813L6s.A0Z(baseBundleA0020)) != null && (string = baseBundleA0020.getString(PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE)) != null) {
                        JSONArray jSONArray = new JSONArray(string);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            String string21 = jSONArray.getString(i);
                            C24750yX.A0C(string21);
                            arrayListA0t.add(string21);
                        }
                        C7x(strA0Z, arrayListA0t);
                        break;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    BaseBundle baseBundleA0021 = A00(bundle2);
                    if (baseBundleA0021 != null && (strA0Z2 = AbstractC44813L6s.A0Z(baseBundleA0021)) != null) {
                        C7q(strA0Z2);
                        break;
                    }
                    break;
                case 34:
                    BaseBundle baseBundleA0022 = A00(bundle2);
                    if (baseBundleA0022 != null && (strA0Z3 = AbstractC44813L6s.A0Z(baseBundleA0022)) != null) {
                        C6O(strA0Z3);
                        break;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    BaseBundle baseBundleA0023 = A00(bundle2);
                    if (baseBundleA0023 != null && (strA0Z7 = AbstractC44813L6s.A0Z(baseBundleA0023)) != null) {
                        String string22 = baseBundleA0023.getString("request", "");
                        String string23 = baseBundleA0023.getString("sdkVersion", "");
                        String strA0i = AbstractC44810L6p.A0i(baseBundleA0023, "data", "");
                        String string24 = baseBundleA0023.getString("file_path");
                        if (string24 != null && strA0i.length() == 0) {
                            strA0i = A01(string24);
                        }
                        boolean z2 = baseBundleA0023.getBoolean("isSecureShieldRequest");
                        C24750yX.A0F(string22);
                        C24750yX.A0F(string23);
                        CTT(strA0Z7, string22, string23, strA0i, z2);
                        break;
                    }
                    break;
                case 36:
                    BaseBundle baseBundleA0024 = A00(bundle2);
                    if (baseBundleA0024 != null && (strA0Z8 = AbstractC44813L6s.A0Z(baseBundleA0024)) != null) {
                        Bsy(strA0Z8);
                        break;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    BaseBundle baseBundleA0025 = A00(bundle2);
                    if (baseBundleA0025 != null && (strA0Z9 = AbstractC44813L6s.A0Z(baseBundleA0025)) != null) {
                        Byj(strA0Z9);
                        break;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    BaseBundle baseBundleA0026 = A00(bundle2);
                    if (baseBundleA0026 != null) {
                        String strA0Z31 = AbstractC44813L6s.A0Z(baseBundleA0026);
                        String string25 = baseBundleA0026.getString("app_id");
                        String string26 = baseBundleA0026.getString("payload");
                        if (strA0Z31 != null && string25 != null) {
                            CZ1(strA0Z31, string25, string26 != null ? string26 : "");
                            break;
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    BaseBundle baseBundleA0027 = A00(bundle2);
                    if (baseBundleA0027 != null) {
                        String strA0Z32 = AbstractC44813L6s.A0Z(baseBundleA0027);
                        String string27 = baseBundleA0027.getString("requestPayload");
                        if (strA0Z32 != null && string27 != null) {
                            C83(strA0Z32, string27);
                            break;
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    BaseBundle baseBundle2 = (BaseBundle) bundle2.getParcelable("content");
                    if (baseBundle2 != null && (string3 = baseBundle2.getString("content")) != null) {
                        try {
                            JSONObject jSONObjectA18 = C18N.A18(string3);
                            String string28 = baseBundle2.getString("file_path");
                            if (string28 != null && string28.length() != 0) {
                                jSONObjectA18.put("image", A01(string28));
                            }
                            CcO(jSONObjectA18);
                            break;
                        } catch (JSONException unused3) {
                            AbstractC44810L6p.A0Q(this.A08).A0J("javascript_interface_error", AbstractC10760Rg.A0Z("Invalid JSON content received by onEnd: ", string3));
                            return;
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    BaseBundle baseBundleA0028 = A00(bundle2);
                    if (baseBundleA0028 != null && (strA0Z10 = AbstractC44813L6s.A0Z(baseBundleA0028)) != null && baseBundleA0028.getString("message") != null) {
                        By8(this.A0K.A02(C18N.A18(baseBundleA0028.getString("message"))), strA0Z10);
                        break;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    BaseBundle baseBundleA0029 = A00(bundle2);
                    if (baseBundleA0029 != null) {
                        String strA0Z33 = AbstractC44813L6s.A0Z(baseBundleA0029);
                        String string29 = baseBundleA0029.getString("id");
                        if (strA0Z33 != null && string29 != null) {
                            ByC(strA0Z33, string29);
                            break;
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    BaseBundle baseBundleA0030 = A00(bundle2);
                    if (baseBundleA0030 != null) {
                        String strA0Z34 = AbstractC44813L6s.A0Z(baseBundleA0030);
                        String string30 = baseBundleA0030.getString("contextTokenID");
                        String str5 = (string30 == null || !string30.equals(StrictModeDI.empty)) ? string30 : null;
                        if (strA0Z34 != null) {
                            Btx(strA0Z34, str5);
                            break;
                        }
                    }
                    break;
                case 44:
                    BaseBundle baseBundle3 = (BaseBundle) bundle2.getParcelable("content");
                    if (baseBundle3 != null && (strA0Z11 = AbstractC44813L6s.A0Z(baseBundle3)) != null && baseBundle3.getString("message") != null) {
                        JSONObject jSONObjectA182 = C18N.A18(baseBundle3.getString("message"));
                        JSONObject jSONObject = jSONObjectA182.getJSONObject("content");
                        JSONArray jSONArray2 = jSONObject.has("playerIDs") ? jSONObject.getJSONArray("playerIDs") : AbstractC44810L6p.A12();
                        jSONObjectA182.optBoolean("shouldCreateGroup", false);
                        ByA(strA0Z11, jSONArray2);
                        break;
                    }
                    break;
                case 45:
                    BaseBundle baseBundleA0031 = A00(bundle2);
                    if (baseBundleA0031 != null && (strA0Z12 = AbstractC44813L6s.A0Z(baseBundleA0031)) != null) {
                        C59(strA0Z12);
                        break;
                    }
                    break;
                case 46:
                    BaseBundle baseBundle4 = (BaseBundle) bundle2.getParcelable("content");
                    if (baseBundle4 != null) {
                        String strA0Z35 = AbstractC44813L6s.A0Z(baseBundle4);
                        String string31 = baseBundle4.getString("message");
                        if (strA0Z35 != null && string31 != null) {
                            JSONObject jSONObject2 = C18N.A18(string31).getJSONObject("content");
                            C24750yX.A0F(jSONObject2);
                            CDn(strA0Z35, A02("matchTag", jSONObject2), A02("dialogTitle", jSONObject2), A02("dialogTextLineOne", jSONObject2), A02("dialogTextLineTwo", jSONObject2), A02("dialogButtonText", jSONObject2), A02("bannerSearchText", jSONObject2), A02("bannerRetryText", jSONObject2), A02("bannerMatchFoundText", jSONObject2), A02("bannerUserAlreadyInThreadText", jSONObject2), jSONObject2.optBoolean("switchContextWhenMatched", false), jSONObject2.optBoolean("offlineMatch", false));
                            break;
                        }
                    }
                    break;
                case 47:
                    BaseBundle baseBundle5 = (BaseBundle) bundle2.getParcelable("content");
                    if (baseBundle5 != null) {
                        String strA0Z36 = AbstractC44813L6s.A0Z(baseBundle5);
                        String string32 = baseBundle5.getString("content");
                        if (strA0Z36 != null && string32 != null) {
                            C0M4 c0m4 = this.A01;
                            C41708JmD c41708JmD = (C41708JmD) c0m4.get();
                            if (C41708JmD.A00(c41708JmD)) {
                                c41708JmD.A01();
                            }
                            C273418w.A0C(c41708JmD.A00).markerStart(57544077);
                            try {
                                JSONObject jSONObjectA183 = C18N.A18(string32);
                                String strA0r = AbstractC44810L6p.A0r("image", jSONObjectA183);
                                String string33 = baseBundle5.getString("file_path");
                                if (string33 != null && strA0r.length() == 0) {
                                    strA0r = A01(string33);
                                }
                                String string34 = jSONObjectA183.getString("text");
                                String strA02 = A02("data", jSONObjectA183);
                                String strA022 = A02("pollID", jSONObjectA183);
                                String strA023 = A02("shareDestination", jSONObjectA183);
                                boolean zOptBoolean = jSONObjectA183.optBoolean("switchContext", false);
                                if (jSONObjectA183.has("media")) {
                                    JSONObject jSONObject3 = jSONObjectA183.getJSONObject("media");
                                    if (jSONObject3.has("video")) {
                                        JSONObject jSONObject4 = jSONObject3.getJSONObject("video");
                                        if (jSONObject4.has("url") && (string2 = jSONObject4.getString("url")) != null && URLUtil.isHttpsUrl(string2) && C24750yX.areEqual(MimeTypeMap.getFileExtensionFromUrl(string2), "mp4")) {
                                            try {
                                                try {
                                                    Uri uriA0F = AbstractC93734aB.A0F(string2);
                                                    InstantGameVideoShareMedia instantGameVideoShareMedia = new InstantGameVideoShareMedia();
                                                    instantGameVideoShareMedia.A00 = uriA0F;
                                                    instantGameShareMedia = instantGameVideoShareMedia;
                                                } catch (SecurityException unused4) {
                                                    ((C41708JmD) c0m4.get()).A01();
                                                }
                                            } catch (IllegalArgumentException e) {
                                                ((C41708JmD) c0m4.get()).A01();
                                                C18960nH.A0H("QuicksilverWebviewService", "IllegalArgumentException parsing video url onShareAsync", e);
                                            }
                                        } else {
                                            InstantGameImageShareMedia instantGameImageShareMedia = new InstantGameImageShareMedia();
                                            instantGameImageShareMedia.A00 = strA0r;
                                            instantGameShareMedia = instantGameImageShareMedia;
                                        }
                                    }
                                }
                                C24750yX.A0F(string34);
                                CU6(instantGameShareMedia, strA0Z36, string34, strA02, strA022, strA023, jSONObjectA183, zOptBoolean);
                                break;
                            } catch (JSONException e2) {
                                ((C41708JmD) c0m4.get()).A01();
                                C18960nH.A0H("QuicksilverWebviewService", "Exception in onShareAsync", e2);
                                return;
                            }
                        }
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    BaseBundle baseBundleA0032 = A00(bundle2);
                    if (baseBundleA0032 != null && (strA0Z13 = AbstractC44813L6s.A0Z(baseBundleA0032)) != null) {
                        CXZ(strA0Z13);
                        break;
                    }
                    break;
                case 49:
                    BaseBundle baseBundleA0033 = A00(bundle2);
                    if (baseBundleA0033 != null && (strA0Z14 = AbstractC44813L6s.A0Z(baseBundleA0033)) != null) {
                        String string35 = baseBundleA0033.getString("request", "");
                        String string36 = baseBundleA0033.getString("sdkVersion", "");
                        String strA0i2 = AbstractC44810L6p.A0i(baseBundleA0033, "data", "");
                        String string37 = baseBundleA0033.getString("file_path");
                        if (string37 != null && strA0i2.length() == 0) {
                            strA0i2 = A01(string37);
                        }
                        if (C24750yX.areEqual(string35, "custom_share")) {
                            C0M4 c0m42 = this.A01;
                            C41708JmD c41708JmD2 = (C41708JmD) c0m42.get();
                            if (C41708JmD.A00(c41708JmD2)) {
                                c41708JmD2.A01();
                            }
                            C273418w.A0C(c41708JmD2.A00).markerStart(57544077);
                            C41708JmD c41708JmD3 = (C41708JmD) c0m42.get();
                            if (C41708JmD.A00(c41708JmD3)) {
                                C273418w.A0C(c41708JmD3.A00).markerAnnotate(57544077, "UseGenericDialog", true);
                            }
                        }
                        if (C24750yX.areEqual(string35, "share_tournament")) {
                            C40161J3a c40161J3a = (C40161J3a) this.A0A.get();
                            if (C273418w.A0C(c40161J3a.A01).isMarkerOn(57542984)) {
                                AbstractC44810L6p.A1I(C273318u.A05(c40161J3a.A00, 65552));
                                if (C273418w.A0C(c40161J3a.A01).isMarkerOn(57542984)) {
                                    C273418w.A0C(c40161J3a.A01).markerEnd(57542984, (short) 3);
                                }
                            }
                            C273418w.A0C(c40161J3a.A01).markerStart(57542984);
                        }
                        C24750yX.A0F(string35);
                        C24750yX.A0F(string36);
                        C7g(strA0Z14, string35, string36, strA0i2);
                        break;
                    }
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    BaseBundle baseBundleA0034 = A00(bundle2);
                    if (baseBundleA0034 != null && (strA0Z15 = AbstractC44813L6s.A0Z(baseBundleA0034)) != null) {
                        String string38 = baseBundleA0034.getString("request", "");
                        String string39 = baseBundleA0034.getString("sdkVersion", "");
                        String string40 = baseBundleA0034.getString("data", "");
                        C24750yX.A0F(string38);
                        C24750yX.A0F(string39);
                        C24750yX.A0F(string40);
                        C7e(strA0Z15, string38, string39, string40);
                        break;
                    }
                    break;
                case 51:
                    QuicksilverWebviewService quicksilverWebviewService10 = this.A0M;
                    if (quicksilverWebviewService10 == null || C273418w.A0D(quicksilverWebviewService10.A0z) == null) {
                        A04(this);
                        break;
                    } else {
                        QuicksilverWebviewService quicksilverWebviewService11 = this.A0M;
                        if (quicksilverWebviewService11 != null && (c48322MzG = (C48322MzG) C273418w.A0D(quicksilverWebviewService11.A0z)) != null) {
                            Integer num = C0RG.A0C;
                            NzU nzU = new NzU(fbUserSessionA0M, this);
                            C24750yX.A0G(num, 1);
                            MRN mrn = new MRN();
                            mrn.A01 = num;
                            mrn.A00 = nzU;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c48322MzG.A00(mrn, C0RG.A00);
                            break;
                        }
                    }
                    break;
                case 52:
                    BaseBundle baseBundleA0035 = A00(bundle2);
                    if (baseBundleA0035 != null && (strA0Z16 = AbstractC44813L6s.A0Z(baseBundleA0035)) != null) {
                        CJc(strA0Z16);
                        break;
                    }
                    break;
                case 53:
                    BaseBundle baseBundleA0036 = A00(bundle2);
                    if (baseBundleA0036 != null && (strA0Z20 = AbstractC44813L6s.A0Z(baseBundleA0036)) != null && (string4 = baseBundleA0036.getString("effectID")) != null) {
                        String string41 = baseBundleA0036.getString("payload");
                        quicksilverWebviewService = this.A0M;
                        if (quicksilverWebviewService != null) {
                            if (string4.equals("")) {
                                str = "Effect id is empty.";
                                quicksilverWebviewService.Cmi(strA0Z20, str, "INVALID_PARAM");
                                break;
                            } else {
                                Intent intentA03 = AbstractC76803hP.A03();
                                C48215Mw4 c48215Mw45 = this.A0K.A09;
                                String str6 = c48215Mw45 != null ? c48215Mw45.A0f : null;
                                Context context = this.A00;
                                intentA03.setClassName(context, "com.facebook.inspiration.urilauncher.InspirationUriLauncherActivity");
                                intentA03.putExtra("effect_id", string4);
                                intentA03.putExtra("reason", "feed_cta");
                                intentA03.putExtra("ar_game_id", str6);
                                intentA03.putExtra("ar_game_payload", string41);
                                intentA03.putExtra("device_position", "front");
                                intentA03.putExtra(AbstractC50862Ofx.A00(192), strA0Z20);
                                AbstractC10200Or.A09(context, intentA03);
                                break;
                            }
                        }
                    }
                    break;
                case 54:
                    COg();
                    break;
                case 55:
                    BaseBundle baseBundleA0037 = A00(bundle2);
                    if (baseBundleA0037 != null && (strA0Z17 = AbstractC44813L6s.A0Z(baseBundleA0037)) != null) {
                        BqW(fbUserSessionA0M, strA0Z17);
                        break;
                    }
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    BaseBundle baseBundleA0038 = A00(bundle2);
                    if (baseBundleA0038 != null) {
                        String strA0Z37 = AbstractC44813L6s.A0Z(baseBundleA0038);
                        String string42 = baseBundleA0038.getString("text");
                        if (strA0Z37 != null && string42 != null) {
                            CTo(strA0Z37, string42);
                            break;
                        }
                    }
                    break;
                case 57:
                    BaseBundle baseBundleA0039 = A00(bundle2);
                    if (baseBundleA0039 != null && (strA0Z18 = AbstractC44813L6s.A0Z(baseBundleA0039)) != null) {
                        C7o(strA0Z18);
                        break;
                    }
                    break;
                case 58:
                    CNk();
                    break;
                case 59:
                    BaseBundle baseBundleA0040 = A00(bundle2);
                    if (baseBundleA0040 != null) {
                        String string43 = baseBundleA0040.getString("genericActionType", "");
                        String string44 = baseBundleA0040.getString("app_id", "");
                        if ("messenger_game_updates_winback".equals(string43)) {
                            ((C46935MWz) this.A05.get()).A00(fbUserSessionA0M, null, string44, "AUTO_OPT_IN_WINBACK", true);
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
