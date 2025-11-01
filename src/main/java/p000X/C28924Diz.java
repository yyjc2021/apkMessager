package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: X.Diz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28924Diz implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f1404$t;
    public final Object A00;

    public C28924Diz(C34491e2 c34491e2, int i) {
        this.f1404$t = i;
        this.A00 = c34491e2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException, NumberFormatException {
        C34491e2 c34491e2;
        C27616Cyg c27616Cyg;
        if (this.f1404$t != 0) {
            c34491e2 = (C34491e2) this.A00;
            if (obj == EnumC680638i.READ) {
                c34491e2.A1b();
            } else if (obj == EnumC680638i.UNREAD) {
                c34491e2.A1c();
            } else if (obj == EnumC680638i.DELETE) {
                c34491e2.A1Y();
            } else if (obj == EnumC680638i.HIDE && c34491e2.A0O == EnumC28011By.A0F) {
                ImmutableSet immutableSetA08 = ImmutableSet.A08(c34491e2.A0S.A02);
                C24750yX.A0C(immutableSetA08);
                FbUserSession fbUserSession = c34491e2.A01;
                if (fbUserSession != null && (c27616Cyg = c34491e2.A0A) != null) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableSetA08);
                    Iterator<E> it = immutableSetA08.iterator();
                    while (it.hasNext()) {
                        C18N.A1R(arrayListA1R, ((ThreadKey) it.next()).A0w());
                    }
                    ImmutableSet immutableSetA02 = ImmutableSet.A02(arrayListA1R);
                    C24750yX.A0C(immutableSetA02);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it2 = c27616Cyg.A00.iterator();
                    while (it2.hasNext()) {
                        long j = Long.parseLong(((BT0) it2.next()).A00);
                        ImmutableMap.Builder builder = new ImmutableMap.Builder();
                        Long lValueOf = Long.valueOf(j);
                        builder.put("community_id", lValueOf);
                        builder.put("is_hidden", AbstractC22353AkE.A0q(immutableSetA02.contains(lValueOf)));
                        arrayListA0t.add(AbstractC93744aC.A0R(builder));
                    }
                    C26797Cji c26797Cji = (C26797Cji) C273418w.A0D(c27616Cyg.A06);
                    Set set = c27616Cyg.A01;
                    Set set2 = c27616Cyg.A02;
                    C24750yX.A0H(set, 0, set2);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    Iterator it3 = set.iterator();
                    while (it3.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it3);
                        if (immutableSetA02.contains(C18O.A0c(strA0h))) {
                            arrayListA0t2.add(strA0h);
                            if (set2.contains(strA0h)) {
                                arrayListA0t4.add(strA0h);
                            }
                        } else {
                            arrayListA0t3.add(strA0h);
                            if (!set2.contains(strA0h)) {
                                arrayListA0t5.add(strA0h);
                            }
                        }
                    }
                    AbstractC22357AkI.A0S(c26797Cji.A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "ia_inbox", "messenger", "manage_communities_submit", null, null, AbstractC165637oT.A10("removed", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t5, C29812Dyt.A00, -1), C18N.A17("isVisible", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t2, C29809Dyq.A00, -1)), C18N.A17("isHidden", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t3, C29810Dyr.A00, -1)), C18N.A17("added", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t4, C29811Dys.A00, -1)))));
                    ((C52742Wq) C1C7.A02(null, fbUserSession, 65699)).A0O(AbstractC07670Bu.A00(arrayListA0t));
                }
                c34491e2.A1Z();
            }
        } else {
            boolean zA1U = AnonymousClass001.A1U(obj);
            c34491e2 = (C34491e2) this.A00;
            if (zA1U) {
                c34491e2.A1a();
            } else {
                c34491e2.A1Z();
            }
        }
        return C0Es.A00;
    }
}
