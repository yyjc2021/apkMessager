package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.FeD */
/* loaded from: classes7.dex */
public final class C32893FeD {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    public final void A00(EnumC39969Ixq enumC39969Ixq, FbUserSession fbUserSession, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, long j) throws JSONException, J03, NumberFormatException {
        Number number;
        ArrayList arrayListA1S;
        C5XE c5xe;
        JSONObject jSONObjectA15;
        Object objA0a;
        String str9 = str6;
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72339348187710555L);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        long j2 = Long.parseLong(fbUserSessionImpl.A00);
        ArrayList arrayListA1S2 = null;
        if (enumC39969Ixq != EnumC39969Ixq.GROUP_THREAD) {
            if (!fbUserSessionImpl.A04) {
                C273418w.A0G(this.A02);
                C112715Pz c112715Pz = (C112715Pz) C1C7.A02(null, fbUserSession, 66406);
                C24750yX.A0G(c112715Pz, 0);
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) Long.valueOf(j2), (Object) Long.valueOf(j));
                SettableFuture settableFutureA0f = C18N.A0f();
                ECr eCr = new ECr(settableFutureA0f, 6);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c112715Pz, 0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCr);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new EDN(mailboxFutureImplA06, c112715Pz, immutableListM412of, 56), false);
                number = (Number) settableFutureA0f.get();
            }
            throw new J03("Tam thread PK not found when sending gaming XMA message via e2ee channel");
        }
        C273418w.A0G(this.A02);
        C112715Pz c112715Pz2 = (C112715Pz) C1C7.A02(null, fbUserSession, 66406);
        C24750yX.A0G(c112715Pz2, 0);
        SettableFuture settableFutureA0f2 = C18N.A0f();
        c112715Pz2.A02(new ECr(settableFutureA0f2, 4), j);
        number = (Number) settableFutureA0f2.get();
        if (number != null) {
            if (number.equals(AbstractC22354AkF.A0r())) {
                throw new J03("Tam thread PK was -1");
            }
            int iIntValue = num != null ? num.intValue() : 0;
            ECF.A1Q(this.A01, 100920);
            C142156ku c142156ku = new C142156ku(this.A00, fbUserSession, null);
            if (list == null || list.size() != 2) {
                arrayListA1S = null;
            } else {
                arrayListA1S = AnonymousClass177.A1S(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strA12 = ECI.A12(it);
                    if (strA12 == null) {
                        strA12 = "";
                    }
                    arrayListA1S.add(strA12);
                }
                arrayListA1S2 = AnonymousClass177.A1S(list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayListA1S2.add(!C24750yX.areEqual(ECI.A12(it2), String.valueOf(j2)) ? "GAME" : null);
                }
            }
            if (zA1X) {
                if (arrayListA1S == null) {
                    c5xe = null;
                } else {
                    int size = arrayListA1S.size();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(size);
                    int i = 0;
                    while (true) {
                        jSONObjectA15 = AnonymousClass001.A15();
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayListA1S.get(i);
                        if (obj == null) {
                            try {
                                AbstractC93734aB.A1Z("id", jSONObjectA15);
                            } catch (JSONException unused) {
                            }
                        } else {
                            jSONObjectA15.put("id", obj);
                        }
                        try {
                            jSONObjectA15.put("size", "MEDIUM");
                        } catch (JSONException unused2) {
                        }
                        if (arrayListA1S2 != null && !arrayListA1S2.isEmpty() && (objA0a = AbstractC12100Xa.A0a(arrayListA1S2, i)) != null) {
                            try {
                                jSONObjectA15.put(AbstractC93724aA.A00(1696), objA0a);
                            } catch (JSONException unused3) {
                            }
                        }
                        arrayListA0u.add(new EZT(jSONObjectA15));
                        i++;
                    }
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    try {
                        jSONObjectA153.put(AbstractC93724aA.A00(984), "MEDIUM");
                    } catch (JSONException unused4) {
                    }
                    String strA00 = AbstractC93724aA.A00(985);
                    try {
                        JSONArray jSONArray = new JSONArray();
                        Iterator it3 = arrayListA0u.iterator();
                        while (it3.hasNext()) {
                            jSONArray.put(((EEM) it3.next()).A00);
                        }
                        jSONObjectA153.put(strA00, jSONArray);
                    } catch (JSONException unused5) {
                    }
                    try {
                        jSONObjectA153.put(AbstractC93724aA.A00(1594), true);
                    } catch (JSONException unused6) {
                    }
                    try {
                        jSONObjectA152.put(AbstractC93724aA.A00(983), jSONObjectA153);
                    } catch (JSONException unused7) {
                    }
                    try {
                        jSONObjectA152.put("__typename", "XMSGDxmaExtension");
                    } catch (JSONException unused8) {
                    }
                    try {
                        jSONObjectA15.put("extension", jSONObjectA152);
                    } catch (JSONException unused9) {
                    }
                    c5xe = new C5XE(jSONObjectA15);
                }
                str9 = null;
            } else {
                c5xe = null;
            }
            c142156ku.A01(null, c5xe, new SendTamXMAMessageParams(null, null, null, null, "none", str3, null, null, null, str2, str, str5, str8, str9, null, null, null, null, null, null, null, iIntValue, 2005, false), false, null, null, str4, null, AnonymousClass000.A00(71), null, null, null, null, str7, null, null, null, number.longValue());
            return;
        }
        throw new J03("Tam thread PK not found when sending gaming XMA message via e2ee channel");
    }
}
