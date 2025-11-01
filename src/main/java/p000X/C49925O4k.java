package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.O4k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49925O4k implements C4LW {

    /* renamed from: $t */
    public final int f2997$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public C49925O4k(Object obj, String str, String str2, int i) {
        this.f2997$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2997$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C18960nH.A0N("ChatEntityLogger", th.getMessage(), "logChatEntityVideoMessageClick is failed.");
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("MessengerConsentBloksActionLauncher", th, "Failure in prefetching consent bloks payload");
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        String strA0t;
        switch (this.f2997$t) {
            case 0:
                Map map = (Map) obj;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "chat_entity_click");
                if (!c62112rgA0A.isSampled() || map == null) {
                    C18960nH.A0E("ChatEntityLogger", "logChatEntityVideoMessageClick - result is null.");
                    return;
                }
                Object obj2 = map.get("ENTITY_ID");
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                c62112rgA0A.A7f("entity_id", (String) obj2);
                MKB[] mkbArrValues = MKB.values();
                String strA0c = AnonymousClass001.A0c("ENTITY_TYPE", map);
                c62112rgA0A.A5q(mkbArrValues[strA0c != null ? Integer.parseInt(strA0c) : 0], "entity_type");
                c62112rgA0A.A0J("tap_surface_type");
                c62112rgA0A.A7f("thread_id", this.A02);
                c62112rgA0A.A6Z("extra", ImmutableMap.m424of((Object) "media_id", (Object) this.A01));
                c62112rgA0A.Beo();
                return;
            case 1:
                JT1 jt1 = (JT1) obj;
                if (jt1 != null) {
                    ((NDl) this.A00).A05.put(this.A01, new BTR(jt1, this.A02));
                    return;
                }
                return;
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C45771Ljq.class, 974327812, -1993266963)) == null || (strA0t = ht4A0J.A0t(1008899913)) == null || strA0t.length() == 0) {
                    return;
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("genericActionMessageString", ht4A0J.A0t(1008899913));
                bundleA0G.putString("genericActionCtaString", ht4A0J.A0t(1879075104));
                bundleA0G.putString("genericActionType", this.A02);
                bundleA0G.putString("app_id", this.A01);
                ((QuicksilverWebviewService) this.A00).A0B(bundleA0G, MJD.A0P);
                return;
        }
    }
}
