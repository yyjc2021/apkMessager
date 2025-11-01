package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import fxcache.model.FxCalAccount;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class H96 implements OXM {
    public final /* synthetic */ GBc A00;
    public final /* synthetic */ ReachabilitySettingsData A01;

    public H96(GBc gBc, ReachabilitySettingsData reachabilitySettingsData) {
        this.A00 = gBc;
        this.A01 = reachabilitySettingsData;
    }

    @Override // p000X.OXM
    public void C4y() {
        GBc.A00(this.A00, "Refreshing FX service cache failed");
    }

    @Override // p000X.OXM
    public void onSuccess() {
        GBc gBc = this.A00;
        List listA01 = ((C4BT) C273418w.A0D(gBc.A03)).A01(CallerContext.A0B("ReachabilitySettingsPresenter"), "msgr_android_linking_cache_mwb_reachability_settings");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA01.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(String.valueOf(((FxCalAccount) it.next()).A01));
        }
        if (!arrayListA0t.isEmpty()) {
            LinkedHashMap linkedHashMapA02 = ((CIM) C273418w.A0D(gBc.A05)).A00().A02(CallerContext.A0B("ReachabilitySettingsPresenter"), "msgr_android_linking_cache_mwb_reachability_settings", AbstractC93734aB.A0y("MESSAGING_REACHABILITY_SETTINGS"));
            Type type = new C32425FJs().type;
            if (!linkedHashMapA02.isEmpty()) {
                Gson gson = new Gson();
                Map map = (Map) linkedHashMapA02.get("MESSAGING_REACHABILITY_SETTINGS");
                gBc.A0C = (HashMap) gson.A07(map != null ? AnonymousClass001.A0c(C24750yX.A04("IG_FOLLOWEES"), map) : null, type);
                Gson gson2 = new Gson();
                Map map2 = (Map) linkedHashMapA02.get("MESSAGING_REACHABILITY_SETTINGS");
                gBc.A0D = (HashMap) gson2.A07(map2 != null ? AbstractC93744aC.A0t(C24750yX.A04("IG_FOLLOWERS"), map2) : null, type);
            }
            C33979FzH c33979FzH = new C33979FzH(gBc);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Set setKeySet = gBc.A0C.keySet();
            C24750yX.A0C(setKeySet);
            arrayListA0t2.addAll(setKeySet);
            Set setKeySet2 = gBc.A0D.keySet();
            C24750yX.A0C(setKeySet2);
            arrayListA0t2.addAll(setKeySet2);
            FUa fUa = (FUa) C273418w.A0D(gBc.A04);
            FbUserSession fbUserSession = gBc.A01;
            C24750yX.A0G(fbUserSession, 0);
            FZ7 fz7 = (FZ7) C273418w.A0D(fUa.A01);
            ED5 ed5 = new ED5(c33979FzH, 7);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t2);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("caller_name", AbstractC22351AkC.A00(533));
            C24750yX.A0F(immutableListCopyOf);
            C24750yX.A0G(immutableListCopyOf, 0);
            graphQlQueryParamSetA0U.A07("obfuscated_id_list_1", immutableListCopyOf);
            C24750yX.A0F(immutableListCopyOf2);
            C24750yX.A0G(immutableListCopyOf2, 0);
            graphQlQueryParamSetA0U.A07("obfuscated_id_list_2", immutableListCopyOf2);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30736Eb9.class, null, "FxFBCompareObIdListQuery", null, "fbandroid", null, -1056529878, 0, 2355023683L, 2355023683L, false, true));
            c84793wtA0F.A04 = 0L;
            C273418w.A0G(fz7.A02);
            ECH.A0d(fz7.A03).A05(ed5, ECJ.A0Z(fz7.A01, ECW.A01(new E3Z(fz7, 40), 16), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F)), fz7.getClass().toString(), C273418w.A0E(fz7.A01));
        }
        ReachabilitySettingsData reachabilitySettingsData = this.A01;
        F4E f4e = gBc.A0A;
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 1);
        if (!reachabilitySettingsData.equals(ReachabilitySettingsData.A03)) {
            f4e.A04 = reachabilitySettingsData;
        }
        f4e.A05 = num;
        f4e.A1d();
        C273418w.A0G(gBc.A06);
        FbUserSession fbUserSession2 = gBc.A01;
        Bundle bundle = f4e.mArguments;
        C9ZN c9zn = (C9ZN) (bundle != null ? bundle.getSerializable("entry_point") : null);
        C24750yX.A0G(fbUserSession2, 0);
        C1NF c1nf = (C1NF) AbstractC187008qz.A00();
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "messenger_interop_reachability_settings_client_view");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A5q(c9zn, "entry_point");
            c62112rgA00.Beo();
        }
        GRg gRg = (GRg) C273418w.A0D(gBc.A08);
        if (GRg.A02(gRg, ((FbUserSessionImpl) fbUserSession2).A02)) {
            C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(gRg.A01), "msgr_teen_accounts_settings_client_events");
            if (c62112rgA0K.isSampled()) {
                c62112rgA0K.A5q(FO3.SCREEN_IMPRESSION, TraceFieldType.AdhocEventName);
                c62112rgA0K.A5q(EnumC32515FNr.MSGR_NIDO_SETTINGS_IMPRESSION, "event_type");
                c62112rgA0K.A5q(FO2.MESSENGER_NIDO_STORY_CONTROL_SCREEN, "current_module");
                c62112rgA0K.A7f(TraceFieldType.RequestID, "");
                c62112rgA0K.A5q(FNX.MESSENGER_SETTINGS_PAGE, "entry_point");
                c62112rgA0K.A5q(null, "teen_setting_access");
                c62112rgA0K.Beo();
            }
        }
    }
}
