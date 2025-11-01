package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.common.sharing.GamesContextPickerFilterParams;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;
import com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nz9 implements OZA {
    public final FbUserSession A00;
    public final /* synthetic */ LT8 A01;

    public Nz9(FbUserSession fbUserSession, LT8 lt8) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = lt8;
        this.A00 = fbUserSession;
    }

    public static boolean A00(LT8 lt8) {
        return ((C48352Mzq) lt8.A13.A00.get()).A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a A[PHI: r5
      0x006a: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v7 java.lang.String), (r5v7 java.lang.String) binds: [B:6:0x000d, B:10:0x0015, B:12:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(String str, String str2, String str3) {
        String str4;
        if (str == null || str.length() == 0) {
            LT8 lt8 = this.A01;
            NH0 nh0 = lt8.A0E;
            str = null;
            if (nh0 == null) {
                NP2 np2 = lt8.A08;
                if (np2 != null) {
                    np2.A0J("async_share_failure", "No link or game ID could be found for share url");
                }
                if (str2 != null) {
                    if (str == null) {
                        str = null;
                    } else {
                        try {
                            Uri uriA0C = AbstractC44812L6r.A0C(str);
                            if (uriA0C != null) {
                                Uri.Builder builderBuildUpon = uriA0C.buildUpon();
                                builderBuildUpon.appendQueryParameter("payload", str2);
                                str = builderBuildUpon.build().toString();
                            }
                        } catch (NullPointerException e) {
                            NP2 np22 = lt8.A08;
                            if (np22 != null) {
                                NP2.A04(np22, "Error appending json payload to url", e);
                            }
                        }
                    }
                }
            } else {
                str = nh0.A0N;
                if (str == null) {
                    C48215Mw4 c48215Mw4 = nh0.A09;
                    if (c48215Mw4 != null && (str4 = c48215Mw4.A0f) != null) {
                        str = AbstractC10760Rg.A0Z("https://fb.gg/play/", str4);
                    }
                }
                if (str2 != null) {
                }
            }
        }
        LT8 lt82 = this.A01;
        NH0 nh02 = lt82.A0E;
        C48215Mw4 c48215Mw42 = nh02 != null ? nh02.A09 : null;
        if (str != null && c48215Mw42 != null) {
            AbstractC272018e.A05(147497);
            return;
        }
        InterfaceC50565OYz interfaceC50565OYz = lt82.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.Cmi(str3, "There was an error while opening the share dialog", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        }
    }

    @Override // p000X.OZA
    public void BqW(FbUserSession fbUserSession, String str) throws JSONException {
        C24750yX.A0G(fbUserSession, 0);
        LT8 lt8 = this.A01;
        Context context = lt8.getContext();
        MZ2 mz2 = context == null ? null : (MZ2) C28231Dh.A01(context, 132800);
        JSONObject jSONObjectA01 = null;
        if (mz2 != null && mz2.A06 != null) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "ToS already active", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                return;
            }
            return;
        }
        if (((C48290Myh) C273418w.A0D(lt8.A0x)).A01()) {
            BqW(fbUserSession, str);
            return;
        }
        InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
        if (interfaceC50565OYz2 != null) {
            NQ6 nq6 = lt8.A0F;
            if (nq6 != null) {
                jSONObjectA01 = NQ6.A01(nq6);
                try {
                    String str2 = nq6.A0L;
                    if (str2 != null) {
                        jSONObjectA01.put("playerID", str2);
                    }
                } catch (JSONException unused) {
                }
            }
            interfaceC50565OYz2.CsM(str, jSONObjectA01);
        }
    }

    @Override // p000X.OZA
    public void Brg(int i) {
        LT8 lt8 = this.A01;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0Y);
        }
        C273418w.A07(lt8.A0j).A06(new C46425Lzw(lt8, i));
    }

    @Override // p000X.OZA
    public void Bsy(String str) throws JSONException {
        LT8 lt8;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            lt8 = this.A01;
            jSONObjectA15.put("canCreateShortcut", ((NjB) C273418w.A0D(lt8.A1A)).A02());
        } catch (JSONException unused) {
            lt8 = this.A01;
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "Unknown client error", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            }
        }
        InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
        if (interfaceC50565OYz2 != null) {
            interfaceC50565OYz2.CsM(str, jSONObjectA15);
        }
    }

    @Override // p000X.OZA
    public void Btx(String str, String str2) {
        NQ6 nq6 = this.A01.A0F;
        if (nq6 != null) {
            nq6.A0M(str, str2);
        }
    }

    @Override // p000X.OZA
    public void Bxl(String str, String str2) {
        C24750yX.A0G(str2, 1);
        LT8 lt8 = this.A01;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A04);
        }
        ((C48407N3n) C273418w.A0D(lt8.A0z)).A05(this.A00, str, str2);
    }

    @Override // p000X.OZA
    public void By8(GamesContextPickerFilterParams gamesContextPickerFilterParams, String str) throws JSONException {
        N36 n36;
        MJ1 mj1A00;
        N36 n362;
        MJ1 mj1A002;
        LT8 lt8 = this.A01;
        C273418w.A0G(lt8.A0y);
        try {
            if (NPR.A01()) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                NH0 nh0 = lt8.A0E;
                if (nh0 != null && (n362 = nh0.A0B) != null && (mj1A002 = n362.A00()) != null) {
                    int iOrdinal = mj1A002.ordinal();
                    if (iOrdinal == 7) {
                        jSONObjectA15.put("thread_id", n362.A00);
                    } else if (iOrdinal == 2) {
                        jSONObjectA15.put("group_id", n362.A00);
                    }
                }
                Map mapM424of = ImmutableMap.m424of((Object) "game_play_context", (Object) jSONObjectA15);
                if (gamesContextPickerFilterParams == null) {
                    lt8.A1b("context_choose", str, "NT Context Choose Dialog", mapM424of, null);
                    return;
                }
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("min_thread_size", gamesContextPickerFilterParams.A02);
                jSONObjectA152.put("max_thread_size", gamesContextPickerFilterParams.A01);
                AbstractC44811L6q.A1Q("filters", gamesContextPickerFilterParams.A00, jSONObjectA152);
                C24750yX.A0F(mapM424of);
                mapM424of.put("filter_params", jSONObjectA152);
                throw null;
            }
            AbstractC44811L6q.A1M(lt8);
            C46938MXc c46938MXc = lt8.A0J;
            if (c46938MXc == null) {
                C24750yX.A0O("ntViewQueryHelper");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSession = this.A00;
            JSONObject jSONObjectA00 = c46938MXc.A00("context_choose", str, null);
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            NH0 nh02 = lt8.A0E;
            if (nh02 != null && (n36 = nh02.A0B) != null && (mj1A00 = n36.A00()) != null) {
                int iOrdinal2 = mj1A00.ordinal();
                if (iOrdinal2 == 7) {
                    jSONObjectA153.put("thread_id", n36.A00);
                } else if (iOrdinal2 == 2) {
                    jSONObjectA153.put("group_id", n36.A00);
                }
            }
            jSONObjectA00.put("game_play_context", jSONObjectA153);
            if (gamesContextPickerFilterParams != null) {
                JSONObject jSONObjectA154 = AnonymousClass001.A15();
                jSONObjectA154.put("min_thread_size", gamesContextPickerFilterParams.A02);
                jSONObjectA154.put("max_thread_size", gamesContextPickerFilterParams.A01);
                AbstractC44811L6q.A1Q("filters", gamesContextPickerFilterParams.A00, jSONObjectA154);
                jSONObjectA00.put("filter_params", jSONObjectA154);
            }
            C40294J8p c40294J8p = lt8.A0N;
            if (c40294J8p != null) {
                c40294J8p.A01(fbUserSession, lt8.A0I, new NzF(lt8, 1), LT8.A01(lt8), "context_choose", jSONObjectA00.toString(), str);
            }
        } catch (JSONException e) {
            AbstractC44811L6q.A1N(lt8);
            NP2 np2 = lt8.A08;
            if (np2 != null) {
                np2.A0L("json_exception", "Error parsing JSON payload for NT Context Choose dialog", e);
            }
        }
    }

    @Override // p000X.OZA
    public void ByA(String str, JSONArray jSONArray) {
        C24750yX.A0G(jSONArray, 1);
        LT8 lt8 = this.A01;
        C273418w.A0G(lt8.A0y);
        if (NPR.A01()) {
            NQ6 nq6 = lt8.A0F;
            HashSet hashSetA0D = nq6 != null ? nq6.A0D(jSONArray) : AnonymousClass001.A0x();
            NQ6 nq62 = lt8.A0F;
            lt8.A1b("context_create", str, "NT Context Create Dialog", ImmutableMap.m424of((Object) "participant_ids", (Object) new JSONArray((Collection) (nq62 != null ? nq62.A0C(hashSetA0D) : null))), null);
            return;
        }
        AbstractC44811L6q.A1M(lt8);
        try {
            C46938MXc c46938MXc = lt8.A0J;
            if (c46938MXc == null) {
                C24750yX.A0O("ntViewQueryHelper");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSession = this.A00;
            JSONObject jSONObjectA00 = c46938MXc.A00("context_create", str, null);
            NQ6 nq63 = lt8.A0F;
            HashSet hashSetA0D2 = nq63 != null ? nq63.A0D(jSONArray) : AnonymousClass001.A0x();
            NQ6 nq64 = lt8.A0F;
            AbstractC44811L6q.A1Q("participant_ids", nq64 != null ? nq64.A0C(hashSetA0D2) : null, jSONObjectA00);
            C40294J8p c40294J8p = lt8.A0N;
            if (c40294J8p != null) {
                c40294J8p.A01(fbUserSession, lt8.A0I, new NzF(lt8, 2), LT8.A01(lt8), "context_create", jSONObjectA00.toString(), str);
            }
        } catch (JSONException e) {
            AbstractC44811L6q.A1N(lt8);
            NP2 np2 = lt8.A08;
            if (np2 != null) {
                NP2.A04(np2, "Error rendering NT Context Create Dialog", e);
            }
        }
    }

    @Override // p000X.OZA
    public void ByC(String str, String str2) throws JSONException {
        C24750yX.A0G(str2, 1);
        LT8 lt8 = this.A01;
        C273418w.A0G(lt8.A0y);
        if (NPR.A01()) {
            lt8.A1b("context_switch", null, "NT Context Switch Dialog", ImmutableMap.m424of((Object) "context_token_id", (Object) str2), null);
            return;
        }
        AbstractC44811L6q.A1M(lt8);
        try {
            C46938MXc c46938MXc = lt8.A0J;
            if (c46938MXc == null) {
                C24750yX.A0O("ntViewQueryHelper");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSession = this.A00;
            JSONObject jSONObjectA00 = c46938MXc.A00("context_switch", str, null);
            jSONObjectA00.put("context_token_id", str2);
            NH0 nh0 = lt8.A0E;
            jSONObjectA00.put("source_context_token_id", nh0 != null ? nh0.A0G : null);
            C40294J8p c40294J8p = lt8.A0N;
            if (c40294J8p != null) {
                c40294J8p.A01(fbUserSession, lt8.A0I, new NzF(lt8, 0), LT8.A01(lt8), "context_switch", jSONObjectA00.toString(), str);
            }
        } catch (JSONException e) {
            AbstractC44811L6q.A1N(lt8);
            NP2 np2 = lt8.A08;
            if (np2 != null) {
                NP2.A04(np2, "Error rendering NT Context Switch Dialog", e);
            }
        }
    }

    @Override // p000X.OZA
    public void Byj(String str) {
        C48215Mw4 c48215Mw4;
        LT8 lt8 = this.A01;
        C0M4 c0m4 = lt8.A1A.A00;
        if (!((NjB) c0m4.get()).A02()) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "User cannot create shortcut", "INVALID_OPERATION");
                return;
            }
            return;
        }
        Integer num = C0RG.A00;
        ((NjB) c0m4.get()).A01();
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0B(EnumC46668MKu.A0z, num, str);
        }
        InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
        if (interfaceC50565OYz2 != null) {
            interfaceC50565OYz2.CsM(str, lt8.A0F != null ? AnonymousClass001.A15() : null);
        }
        NH0 nh0 = lt8.A0E;
        if (nh0 != null && (c48215Mw4 = nh0.A09) != null && c48215Mw4.A0f != null) {
            ((MX0) C273418w.A0D(lt8.A0w)).A00(AbstractC44813L6s.A0B(lt8), c48215Mw4.A0f);
        }
        ((NjB) c0m4.get()).A07 = true;
    }

    @Override // p000X.OZA
    public void C57(String str) {
        ((C48407N3n) C273418w.A0D(this.A01.A0z)).A03(this.A00, str);
    }

    @Override // p000X.OZA
    public void C59(String str) {
        NQ6 nq6 = this.A01.A0F;
        if (nq6 != null) {
            nq6.A0I(str);
        }
    }

    @Override // p000X.OZA
    public void C5H(String str) {
        ((C48407N3n) C273418w.A0D(this.A01.A0z)).A04(this.A00, str);
    }

    @Override // p000X.OZA
    public void C6O(String str) {
        LT8 lt8 = this.A01;
        C273418w.A07(lt8.A0j).A06(new C46427Lzy(lt8, str));
    }

    @Override // p000X.OZA
    public void C7N() {
        LT8 lt8 = this.A01;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0O);
        }
        C0M4 c0m4 = lt8.A15.A00;
        C49151Nhb c49151Nhb = (C49151Nhb) c0m4.get();
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        c49151Nhb.A03 = num;
        ((C49151Nhb) c0m4.get()).A00 = 100;
        C273418w.A07(lt8.A0j).A06(new C46424Lzv(lt8));
    }

    @Override // p000X.OZA
    public void C7e(String str, String str2, String str3, String str4) throws JSONException {
        String str5;
        String str6;
        String str7;
        Context context;
        boolean z;
        Resources resources;
        Configuration configuration;
        C48215Mw4 c48215Mw4;
        C24750yX.A0G(str2, 1);
        C18O.A1L(str3, 2, str4);
        LT8 lt8 = this.A01;
        NH0 nh0 = lt8.A0E;
        if (nh0 == null || nh0.A09 == null) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "game information is unavailable", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                return;
            }
            return;
        }
        MY8 my8 = lt8.A0A;
        if (my8 == null) {
            C24750yX.A0O("genericActionUtils");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.A00;
        Context context2 = lt8.getContext();
        NH0 nh02 = lt8.A0E;
        if (nh02 == null || (c48215Mw4 = nh02.A09) == null) {
            str5 = null;
            if (nh02 == null) {
                str6 = null;
            }
            str7 = "";
            C47971MrM c47971MrM = new C47971MrM(lt8, str);
            context = lt8.getContext();
            z = false;
            if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                z = true;
            }
            C273418w.A0J(my8.A01, new C49932O4r(4, context2, fbUserSession, c47971MrM, my8, z), my8.A00(fbUserSession, str, str2, str3, str4, str5, str6, str7, null));
        }
        str5 = c48215Mw4.A0f;
        str6 = nh02.A0G;
        str7 = nh02.A0K;
        if (str7 == null) {
            str7 = "";
        }
        C47971MrM c47971MrM2 = new C47971MrM(lt8, str);
        context = lt8.getContext();
        z = false;
        if (context != null) {
            z = true;
        }
        C273418w.A0J(my8.A01, new C49932O4r(4, context2, fbUserSession, c47971MrM2, my8, z), my8.A00(fbUserSession, str, str2, str3, str4, str5, str6, str7, null));
    }

    @Override // p000X.OZA
    public void C7g(String str, String str2, String str3, String str4) throws JSONException {
        C18P.A1I(str2, str3);
        C24750yX.A0G(str4, 3);
        LT8 lt8 = this.A01;
        NH0 nh0 = lt8.A0E;
        C48215Mw4 c48215Mw4 = nh0 != null ? nh0.A09 : null;
        if (c48215Mw4 == null) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "Unable to perform this operation in this game session.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                return;
            }
            return;
        }
        C273418w.A0G(lt8.A0y);
        if (NPR.A01()) {
            ImmutableList immutableList = c48215Mw4.A0I;
            if (immutableList == null || !immutableList.contains(AbstractC93754aD.A0t(str2))) {
                C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(lt8.A0u);
                if (c41911Jra != null) {
                    c41911Jra.A05(str4);
                }
                lt8.A1b(str2, str, "NT Generic Dialog", ImmutableMap.m424of((Object) "data", (Object) str4), new C22410AlA(str, lt8, 42));
                return;
            }
        } else {
            AbstractC44811L6q.A1M(lt8);
            ImmutableList immutableListM410of = c48215Mw4.A0I;
            if (immutableListM410of == null) {
                immutableListM410of = ImmutableList.m410of();
            }
            if (!immutableListM410of.contains(AbstractC93754aD.A0t(str2))) {
                try {
                    C46938MXc c46938MXc = lt8.A0J;
                    if (c46938MXc == null) {
                        C24750yX.A0O("ntViewQueryHelper");
                        throw C0RU.createAndThrow();
                    }
                    FbUserSession fbUserSession = this.A00;
                    JSONObject jSONObjectA00 = c46938MXc.A00(str2, str, str3);
                    jSONObjectA00.put("data", str4);
                    C41911Jra c41911Jra2 = (C41911Jra) C273418w.A0D(lt8.A0u);
                    if (c41911Jra2 != null) {
                        c41911Jra2.A05(str4);
                    }
                    C40294J8p c40294J8p = lt8.A0N;
                    if (c40294J8p != null) {
                        c40294J8p.A01(fbUserSession, lt8.A0I, new NzG(lt8, str, 0), LT8.A01(lt8), str2, jSONObjectA00.toString(), str);
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    AbstractC44811L6q.A1N(lt8);
                    InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
                    if (interfaceC50565OYz2 != null) {
                        interfaceC50565OYz2.Cmi(str, "Something went wrong", "INVALID_PARAM");
                    }
                    NP2 np2 = lt8.A08;
                    if (np2 != null) {
                        NP2.A04(np2, "Error rendering NT Generic Dialog", e);
                        return;
                    }
                    return;
                }
            }
        }
        AbstractC44811L6q.A1N(lt8);
        InterfaceC50565OYz interfaceC50565OYz3 = lt8.A0L;
        if (interfaceC50565OYz3 != null) {
            interfaceC50565OYz3.Cmi(str, "Unable to perform this operation in this game session.", "OPERATION_SUPPRESSED");
        }
    }

    @Override // p000X.OZA
    public void C7o(String str) throws JSONException {
        ClipData primaryClip;
        LT8 lt8 = this.A01;
        Context context = lt8.getContext();
        if (context != null) {
            CharSequence text = "";
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            boolean z = false;
            if (clipboardManager != null && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() > 0 && primaryClip.getItemAt(0) != null) {
                text = primaryClip.getItemAt(0).getText();
                z = true;
            }
            try {
                if (!z) {
                    InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
                    if (interfaceC50565OYz != null) {
                        interfaceC50565OYz.Cmi(str, "Can't read text from Android clipboard", "CLIENT_UNSUPPORTED_OPERATION");
                        return;
                    }
                    return;
                }
                String string = text.toString();
                C273418w.A0G(lt8.A0y);
                C1BN.A09();
                String strA00 = AbstractC47365Mgu.A00(string, C18N.A0B(C1CO.A08(), 36594049080625099L));
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("text", strA00);
                InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
                if (interfaceC50565OYz2 != null) {
                    interfaceC50565OYz2.CsM(str, jSONObjectA15);
                }
            } catch (JSONException unused) {
                InterfaceC50565OYz interfaceC50565OYz3 = lt8.A0L;
                if (interfaceC50565OYz3 != null) {
                    interfaceC50565OYz3.Cmi(str, "Can't read text from Android clipboard", "CLIENT_UNSUPPORTED_OPERATION");
                }
            }
        }
    }

    @Override // p000X.OZA
    public void C7q(String str) {
        NQ6 nq6 = this.A01.A0F;
        if (nq6 != null) {
            nq6.A0J(str);
        }
    }

    @Override // p000X.OZA
    public void C7v(String str, String str2) {
        LT8 lt8 = this.A01;
        FragmentActivity activity = lt8.getActivity();
        if (!A00(lt8) || activity == null) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
                return;
            }
            return;
        }
        InterfaceC50558OYn interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lt8.A12);
        if (interfaceC50558OYn != null) {
            interfaceC50558OYn.BTh(activity, new C49774Nyd(lt8, str), str2);
        }
    }

    @Override // p000X.OZA
    public void C7x(String str, List list) {
        LT8 lt8 = this.A01;
        C273418w.A07(lt8.A0j).A06(new M03(lt8, str, list));
    }

    @Override // p000X.OZA
    public void C7z(String str, String str2) {
        LT8 lt8 = this.A01;
        FragmentActivity activity = lt8.getActivity();
        if (!A00(lt8) || ((InterfaceC50558OYn) C273418w.A0D(lt8.A12)) == null || activity == null) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
                return;
            }
            return;
        }
        InterfaceC50558OYn interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lt8.A12);
        if (interfaceC50558OYn != null) {
            interfaceC50558OYn.BTm(activity, new C49774Nyd(lt8, str), str2);
        }
    }

    @Override // p000X.OZA
    public void C81(String str, String str2) {
        LT8 lt8 = this.A01;
        FragmentActivity activity = lt8.getActivity();
        if (!A00(lt8) || activity == null) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
                return;
            }
            return;
        }
        InterfaceC50558OYn interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lt8.A12);
        if (interfaceC50558OYn != null) {
            interfaceC50558OYn.BTn(activity, new C49774Nyd(lt8, str), str2);
        }
    }

    @Override // p000X.OZA
    public void C83(String str, String str2) {
        C24750yX.A0G(str2, 1);
        NQ6 nq6 = this.A01.A0F;
        if (nq6 != null) {
            nq6.A0K(str, str2);
        }
    }

    @Override // p000X.OZA
    public void C8N(String str) {
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320429597081970L);
        LT8 lt8 = this.A01;
        View view = lt8.A00;
        if (((InterfaceC50558OYn) C273418w.A0D(lt8.A12)) != null && view != null) {
            C273418w.A07(lt8.A0j).A06(new M08(view, this, lt8, str, zA1X));
            return;
        }
        InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
        }
    }

    @Override // p000X.OZA
    public void C9L(String str, String str2) {
        C24750yX.A0G(str2, 1);
        LT8 lt8 = this.A01;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0X);
        }
        C273418w.A07(lt8.A0j).A06(new M04(lt8, str, str2));
    }

    @Override // p000X.OZA
    public void CBw(String str, String str2, String str3) {
        String str4;
        LT8 lt8 = this.A01;
        if (!A00(lt8) || ((InterfaceC50558OYn) C273418w.A0D(lt8.A12)) == null) {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
                return;
            }
            return;
        }
        InterfaceC50558OYn interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lt8.A12);
        if (interfaceC50558OYn != null) {
            NQ6 nq6 = lt8.A0F;
            String str5 = nq6 != null ? nq6.A0L : null;
            NH0 nh0 = lt8.A0E;
            if (nh0 == null || (str4 = nh0.A0K) == null) {
                str4 = "";
            }
            interfaceC50558OYn.Bdz(new C49774Nyd(lt8, str), str2, str5, str4, str3);
        }
    }

    @Override // p000X.OZA
    public void CBy(String str, String str2, String str3) {
        String strA04 = str3;
        C24750yX.A0G(str3, 2);
        LT8 lt8 = this.A01;
        FragmentActivity activity = lt8.getActivity();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320429597081970L);
        if (zA1X) {
            strA04 = C24750yX.A04(C0RG.A01.intValue() != 0 ? "BOTTOM" : "TOP");
        }
        if (A00(lt8) && ((InterfaceC50558OYn) C273418w.A0D(lt8.A12)) != null && activity != null) {
            C273418w.A07(lt8.A0j).A06(new M09(activity, this, lt8, str2, str, strA04, zA1X));
            return;
        }
        InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.Cmi(str, "Client does not support ads in Instant Games", "CLIENT_REQUIRES_UPDATE");
        }
    }

    @Override // p000X.OZA
    public void CDn(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2) {
        LT8 lt8 = this.A01;
        if (lt8.A0S == null) {
            lt8.A0S = str;
            lt8.A0T = str2;
            C273418w.A07(lt8.A0j).A06(new M0B(lt8, str3, str4, str5, str6, str7, str8, str9, str10, z, z2));
        } else {
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.Cmi(str, "Existing request pending", "PENDING_REQUEST");
            }
        }
    }

    @Override // p000X.OZA
    public void CJc(String str) {
        LT8 lt8 = this.A01;
        Context context = lt8.getContext();
        if (context != null) {
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            if (vibrator == null || !vibrator.hasVibrator()) {
                InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
                if (interfaceC50565OYz != null) {
                    interfaceC50565OYz.Cmi(str, "Device does not support haptic feedback", "CLIENT_UNSUPPORTED_OPERATION");
                    return;
                }
                return;
            }
            vibrator.vibrate(VibrationEffect.createOneShot(100L, -1));
            InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
            if (interfaceC50565OYz2 != null) {
                interfaceC50565OYz2.CsM(str, AnonymousClass001.A15());
            }
        }
    }

    @Override // p000X.OZA
    public void CMy(int i) {
        LT8 lt8 = this.A01;
        C273418w.A07(lt8.A0j).A06(new C46428Lzz(lt8, i));
    }

    @Override // p000X.OZA
    public void CNN(String str, String str2, String str3) {
        C24750yX.A0G(str2, 1);
        LT8 lt8 = this.A01;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0d);
        }
        FragmentActivity activity = lt8.getActivity();
        if (activity != null) {
            ((C48407N3n) C273418w.A0D(lt8.A0z)).A01(activity, this.A00, str, str2, str3);
        }
    }

    @Override // p000X.OZA
    public void CNk() {
        this.A01.A1Y();
    }

    @Override // p000X.OZA
    public void COg() {
        LT8 lt8 = this.A01;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0i);
        }
        C0M4 c0m4 = lt8.A18.A00;
        ((L8T) c0m4.get()).A03();
        QuicksilverScreenshotDetector quicksilverScreenshotDetector = (QuicksilverScreenshotDetector) c0m4.get();
        quicksilverScreenshotDetector.A00.add(new NzL(lt8));
        C47970MrL c47970MrL = lt8.A03;
        if (c47970MrL != null) {
            QuicksilverActivity quicksilverActivity = c47970MrL.A01;
            quicksilverActivity.A0I = true;
            C43961wV c43961wV = quicksilverActivity.A0G;
            if (c43961wV != null && c43961wV.A05()) {
                QuicksilverActivity.A1G(quicksilverActivity);
            } else if (quicksilverActivity.A0A != null) {
                QuicksilverActivity.A1N(quicksilverActivity, true);
            }
        }
    }

    @Override // p000X.OZA
    public void CTT(String str, String str2, String str3, String str4, boolean z) throws IOException {
        C18Q.A0W(str2, str3, str4);
        NQ6 nq6 = this.A01.A0F;
        if (nq6 != null) {
            nq6.A0N(str, str2, str3, str4, z);
        }
    }

    @Override // p000X.OZA
    public void CTo(String str, String str2) {
        C24750yX.A0G(str2, 1);
        LT8 lt8 = this.A01;
        Context context = lt8.getContext();
        if (context != null) {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            ClipData clipDataNewPlainText = ClipData.newPlainText("Copied text from the game", str2);
            if (clipboardManager == null) {
                InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
                if (interfaceC50565OYz != null) {
                    interfaceC50565OYz.Cmi(str, "Can't write text in Android clipboard", "CLIENT_UNSUPPORTED_OPERATION");
                    return;
                }
                return;
            }
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
            InterfaceC50565OYz interfaceC50565OYz2 = lt8.A0L;
            if (interfaceC50565OYz2 != null) {
                interfaceC50565OYz2.CsM(str, AnonymousClass001.A15());
            }
        }
    }

    @Override // p000X.OZA
    public void CTv(String str, JSONObject jSONObject) {
        LT8 lt8 = this.A01;
        C273418w.A07(lt8.A0j).A06(new M05(lt8, str, jSONObject));
    }

    @Override // p000X.OZA
    public void CTx(String str) {
        NH0 nh0 = this.A01.A0E;
        if (nh0 != null) {
            nh0.A0J = str;
        }
    }

    @Override // p000X.OZA
    public void CU6(InstantGameShareMedia instantGameShareMedia, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, boolean z) throws JSONException, Resources.NotFoundException {
        LT8 lt8;
        NP2 np2;
        String str6;
        ArrayList arrayListA0t;
        LT8 lt8A00;
        Context context;
        C24750yX.A0G(str2, 1);
        if (instantGameShareMedia instanceof InstantGameImageShareMedia) {
            try {
                jSONObject.put("image", ((InstantGameImageShareMedia) instantGameShareMedia).A00);
                lt8 = this.A01;
                C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(lt8.A0u);
                if (c41911Jra != null) {
                    c41911Jra.A05(jSONObject.toString());
                }
            } catch (Exception e) {
                lt8 = this.A01;
                NP2 np22 = lt8.A08;
                if (np22 != null) {
                    NP2.A04(np22, "Error rendering share dialog", e);
                }
            }
            C4A5 c4a5A03 = C1CO.A03();
            if (z) {
                C273418w.A07(lt8.A0j).A06(new OG5(this, lt8, instantGameShareMedia, str, str2, str3, str4, str5, z));
                return;
            }
            C18N.A1X(c4a5A03, 72339786274376597L);
            Context contextRequireContext = lt8.requireContext();
            NH0 nh0 = lt8.A0E;
            C48215Mw4 c48215Mw4 = nh0 != null ? nh0.A09 : null;
            if (c48215Mw4 == null) {
                np2 = lt8.A08;
                if (np2 == null) {
                    return;
                } else {
                    str6 = "game information is null";
                }
            } else {
                if (lt8.A0K == null) {
                    A01(null, str3, str);
                    return;
                }
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str3 == null ? "{}" : str3, "payload");
                C06T.A00(c06tA0Q, str2, "preview_description");
                String str7 = c48215Mw4.A0f;
                if (str7 != null) {
                    C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, str7, "app_id");
                    c06tA0Q2.A0I(c06tA0Q, "link_params");
                    C41721JmR c41721JmR = lt8.A0K;
                    if (c41721JmR != null) {
                        FbUserSession fbUserSession = this.A00;
                        Nz1 nz1 = new Nz1(contextRequireContext, this, lt8, instantGameShareMedia, str3, str);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U, "input");
                        C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45884Llo.class, "FBGamingCreatePlayLinkMutation", null, "input", "fbandroid", -1890021152, 384, 3641187944L, 3641187944L, false, true));
                        AbstractC36438HSt.A1N(c99824lLA02);
                        c41721JmR.A01.A04(new OE2(nz1, c41721JmR, c1obA0f.A06(c99824lLA02)));
                        return;
                    }
                    return;
                }
                np2 = lt8.A08;
                if (np2 == null) {
                    return;
                } else {
                    str6 = "game id is null";
                }
            }
            np2.A0J("share_link_data_fetch_error", str6);
            return;
        }
        LT8 lt82 = this.A01;
        AbstractC40275J7u abstractC40275J7u = lt82.A0I;
        if (abstractC40275J7u != null) {
            C38984Idi c38984Idi = (C38984Idi) abstractC40275J7u;
            arrayListA0t = AnonymousClass001.A0t();
            C48285Myc c48285Myc = (C48285Myc) AbstractC93744aC.A0c(c38984Idi.A00, 1, 132790);
            if (c48285Myc != null && (lt8A00 = c48285Myc.A00()) != null && (context = lt8A00.getContext()) != null) {
                String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132031316);
                Integer numValueOf = Integer.valueOf(C01892.fb_ic_app_messenger_outline_24);
                MXR mxr = new MXR();
                mxr.A00 = 2132031316;
                mxr.A02 = strA0k;
                mxr.A01 = numValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(mxr);
                if (((C34190GBr) C273418w.A0D(c38984Idi.A03)).A00()) {
                    String strA0k2 = AbstractC93744aC.A0k(context.getResources(), 2132031315);
                    Integer numValueOf2 = Integer.valueOf(C01903.fb_ic_app_facebook_circle_24);
                    MXR mxr2 = new MXR();
                    mxr2.A00 = 120609;
                    mxr2.A02 = strA0k2;
                    mxr2.A01 = numValueOf2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(mxr2);
                }
            }
        } else {
            arrayListA0t = AnonymousClass001.A0t();
        }
        if (arrayListA0t.size() < 2) {
            AbstractC40275J7u abstractC40275J7u2 = lt82.A0I;
            if (abstractC40275J7u2 != null) {
                abstractC40275J7u2.A01(instantGameShareMedia, str, str2, str3);
                return;
            }
            return;
        }
        if (lt82.A0L != null) {
            C273418w.A0G(lt82.A10);
            Object obj = lt82.A0L;
            C24750yX.A0K(obj, C18M.A00(0));
            View view = (View) obj;
            Integer num = C0RG.A0C;
            C24750yX.A0G(view, 0);
            C37909Hzz c37909Hzz = new C37909Hzz(AbstractC93734aB.A0B(view));
            c37909Hzz.A0A(view);
            c37909Hzz.A0G(num);
            MenuC37281HmM menuC37281HmMA0J = c37909Hzz.A0J();
            C24750yX.A0C(menuC37281HmMA0J);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                MXR mxr3 = (MXR) it.next();
                int i = mxr3.A00;
                String str8 = mxr3.A02;
                C24750yX.A0G(str8, 3);
                MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(menuC37281HmMA0J, str8, i, 0);
                menuC37281HmMA0J.A01(menuItemC42184Jz3);
                Integer num2 = mxr3.A01;
                if (num2 != null) {
                    menuItemC42184Jz3.A02(num2.intValue());
                }
            }
            view.setOnClickListener(new K07(c37909Hzz, 39));
            ((I03) c37909Hzz).A02 = new JTS(lt82, instantGameShareMedia, str, str2, str3);
            c37909Hzz.A0K = new C49336NmL(lt82, str);
            c37909Hzz.A08();
        }
    }

    @Override // p000X.OZA
    public void CUJ(String str, String str2) {
        InterfaceC50565OYz interfaceC50565OYz;
        String str3;
        String str4;
        Integer num = C0RG.A01;
        LT8 lt8 = this.A01;
        NH0 nh0 = lt8.A0E;
        if (nh0 == null || num != nh0.A0E) {
            interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz == null) {
                return;
            }
            str3 = "Cannot call showAd before startGameAsync resolves";
            str4 = "INVALID_OPERATION";
        } else {
            if (A00(lt8) && ((InterfaceC50558OYn) C273418w.A0D(lt8.A12)) != null) {
                InterfaceC50558OYn interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lt8.A12);
                if (interfaceC50558OYn != null) {
                    interfaceC50558OYn.D9P(new C49774Nyd(lt8, str), str2);
                    return;
                }
                return;
            }
            interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz == null) {
                return;
            }
            str3 = "Client does not support ads in Instant Games";
            str4 = "CLIENT_REQUIRES_UPDATE";
        }
        interfaceC50565OYz.Cmi(str, str3, str4);
    }

    @Override // p000X.OZA
    public void CXZ(String str) {
        LT8 lt8 = this.A01;
        C273418w.A07(lt8.A0j).A06(new M06(this, lt8, str));
    }

    @Override // p000X.OZA
    public void CZ1(String str, String str2, String str3) throws JSONException {
        String str4;
        C48215Mw4 c48215Mw4;
        C18P.A1I(str2, str3);
        LT8 lt8 = this.A01;
        NH0 nh0 = lt8.A0E;
        if (nh0 == null || (c48215Mw4 = nh0.A09) == null || (str4 = c48215Mw4.A0f) == null) {
            str4 = "";
        }
        C273418w.A0G(lt8.A0y);
        if (NPR.A01()) {
            ImmutableMap.Builder builderA0O = C18O.A0O();
            builderA0O.put("game_id", str2);
            builderA0O.put("source_game_id", str4);
            lt8.A1b("game_switch", str, "NT Game Switch Dialog", ECF.A16(builderA0O, "entry_point", str3), null);
            return;
        }
        AbstractC44811L6q.A1M(lt8);
        try {
            C46938MXc c46938MXc = lt8.A0J;
            if (c46938MXc == null) {
                C24750yX.A0O("ntViewQueryHelper");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSession = this.A00;
            JSONObject jSONObjectA00 = c46938MXc.A00("game_switch", str, null);
            jSONObjectA00.put("game_id", str2);
            jSONObjectA00.put("source_game_id", str4);
            jSONObjectA00.put("entry_point", str3);
            C40294J8p c40294J8p = lt8.A0N;
            if (c40294J8p != null) {
                c40294J8p.A01(fbUserSession, lt8.A0I, new NzF(lt8, 3), LT8.A01(lt8), "game_switch", jSONObjectA00.toString(), str);
            }
        } catch (JSONException e) {
            AbstractC44811L6q.A1N(lt8);
            NP2 np2 = lt8.A08;
            if (np2 != null) {
                NP2.A04(np2, "Error rendering NT Game Switch Dialog", e);
            }
        }
    }

    @Override // p000X.OZA
    public void CcO(JSONObject jSONObject) throws JSONException {
        LT8 lt8 = this.A01;
        NQ6 nq6 = lt8.A0F;
        if (nq6 != null) {
            nq6.A0H(null);
        }
        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(lt8.A0u);
        if (c41911Jra != null) {
            c41911Jra.A04(this.A00, jSONObject);
        }
        NQ6 nq62 = lt8.A0F;
        if (nq62 != null) {
            JSONObject jSONObjectA0F = nq62.A0F();
            InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.CvB(MJD.A0M, jSONObjectA0F);
            }
        }
    }
}
