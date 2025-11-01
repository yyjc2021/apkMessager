package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* renamed from: X.Glt */
/* loaded from: classes7.dex */
public final class C35179Glt implements InterfaceC30073E7k {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Intent A02;
    public final /* synthetic */ Uri A03;
    public final /* synthetic */ Uri A04;
    public final /* synthetic */ FbUserSession A05;
    public final /* synthetic */ C45611zV A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    public C35179Glt(Context context, Intent intent, Uri uri, Uri uri2, FbUserSession fbUserSession, C45611zV c45611zV, Integer num, String str, long j, boolean z) {
        this.A06 = c45611zV;
        this.A05 = fbUserSession;
        this.A00 = j;
        this.A01 = context;
        this.A03 = uri;
        this.A02 = intent;
        this.A04 = uri2;
        this.A07 = num;
        this.A08 = str;
        this.A09 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01b0 A[EDGE_INSN: B:163:0x01b0->B:164:0x01b1 BREAK  A[LOOP:3: B:175:0x01de->B:221:?]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC30073E7k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean CVg(List list) {
        boolean z;
        String str;
        UserFlowLogger userFlowLoggerA01;
        String str2;
        boolean zA1U;
        C24750yX.A0G(list, 0);
        C45611zV c45611zV = this.A06;
        C62172rn c62172rnA03 = C45611zV.A03(c45611zV);
        FbUserSession fbUserSession = this.A05;
        long j = this.A00;
        C62172rn.A01(c62172rnA03).flowAnnotate(j, "num_sessions", list.size());
        C62172rn.A01(c62172rnA03).flowMarkPoint(j, "POINT_FETCH_SESSIONS_COMPLETE");
        Context context = this.A01;
        Uri uri = this.A03;
        Intent intent = this.A02;
        Uri uri2 = this.A04;
        Integer num = this.A07;
        String str3 = this.A08;
        boolean z2 = this.A09;
        C45611zV.A01(c45611zV).A00("DeepLinkLauncher", "Start launchActivityOrIAB");
        boolean zA0B = C45611zV.A0B(str3, list);
        boolean z3 = true;
        if (zA0B) {
            z = z2;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) it.next();
            ImmutableList immutableList = C45611zV.A0A;
            String str4 = firstPartySsoSessionInfo.A04.A03;
            if (immutableList.contains(str4) && C24750yX.areEqual(str3, firstPartySsoSessionInfo.A08) && str4 != null) {
                arrayListA0t.add(str4);
            }
        }
        C62162rm c62162rmA02 = C45611zV.A02(c45611zV);
        C24750yX.A0G(num, 0);
        Integer num2 = C0RG.A0Y;
        if (num == num2) {
            C62162rm.A02(c62162rmA02).markerAnnotate(263198927, "is_there_a_user_match_in_other_app_sessions", zA0B);
        }
        C62162rm c62162rmA022 = C45611zV.A02(c45611zV);
        if (num == num2) {
            C62162rm.A02(c62162rmA022).markerAnnotate(263198927, "is_deep_link_intent_resolvable_to_one_component", z2);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it2));
            sbA0k.append(";");
        }
        C62172rn.A01(C45611zV.A03(c45611zV)).flowAnnotate(j, "matching_sso_sources", C24750yX.A03(sbA0k));
        C62162rm c62162rmA023 = C45611zV.A02(c45611zV);
        String strA03 = C24750yX.A03(sbA0k);
        if (num == num2) {
            C62162rm.A02(c62162rmA023).markerAnnotate(263198927, "apps_with_matching_user_ids", strA03);
        }
        C08060Dl c08060DlA00 = GI2.A00(intent, context.getApplicationInfo(), context.getPackageManager());
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        Iterator<E> it3 = c08060DlA00.iterator();
        while (it3.hasNext()) {
            String str5 = ((PackageItemInfo) it3.next()).packageName;
            if (str5 != null) {
                sbA0k2.append(str5);
                sbA0k2.append(";");
            }
        }
        String strA032 = C24750yX.A03(sbA0k2);
        C62162rm c62162rmA024 = C45611zV.A02(c45611zV);
        if (num == num2) {
            C62162rm.A02(c62162rmA024).markerAnnotate(263198927, "safe_intents_for_deep_link", strA032);
        }
        C62172rn.A01(C45611zV.A03(c45611zV)).flowAnnotate(j, "safe_intent_handlers", strA032);
        UserFlowLogger userFlowLoggerA012 = C62172rn.A01(C45611zV.A03(c45611zV));
        if (!z) {
            userFlowLoggerA012.flowAnnotate(j, "iab_account_mismatch", 1);
            C4A5 c4a5A03 = C1CO.A03();
            if (C18N.A1X(c4a5A03, 72340434814243842L)) {
                if (!arrayListA0t.isEmpty()) {
                    C21742AZd c21742AZd = new C21742AZd(c4a5A03, 32);
                    C08060Dl c08060DlA002 = GI2.A00(intent, context.getApplicationInfo(), context.getPackageManager());
                    if (c08060DlA002.isEmpty() && AnonymousClass001.A1U(c21742AZd.invoke())) {
                        z3 = false;
                        C62162rm c62162rmA025 = C45611zV.A02(c45611zV);
                        if (num == num2) {
                        }
                        C62172rn.A01(C45611zV.A03(c45611zV)).flowAnnotate(j, !z3 ? "iab_account_match_new_method" : "iab_account_mismatch_new_method", 1);
                        if (!z3) {
                        }
                    } else {
                        Iterator<E> it4 = c08060DlA002.iterator();
                        while (it4.hasNext()) {
                            if (!arrayListA0t.contains(((PackageItemInfo) it4.next()).packageName)) {
                                z3 = false;
                                break;
                            }
                        }
                        C62162rm c62162rmA0252 = C45611zV.A02(c45611zV);
                        if (num == num2) {
                            C62162rm.A02(c62162rmA0252).markerAnnotate(263198927, "is_deep_link_intent_resolvable_to_packages_with_matching_user_ids", z3);
                        }
                        C62172rn.A01(C45611zV.A03(c45611zV)).flowAnnotate(j, !z3 ? "iab_account_match_new_method" : "iab_account_mismatch_new_method", 1);
                        if (!z3) {
                        }
                    }
                }
                C45611zV.A03(c45611zV).A03(j, !zA1U);
                C45611zV.A00(c45611zV).A08();
                return zA1U;
            }
            if (num == C0RG.A0A || num == C0RG.A0B || num == C0RG.A0D) {
                try {
                    zA1U = AnonymousClass001.A1U(ECF.A1D(C2AA.A01(new H7G(context, uri, uri2, fbUserSession, c45611zV, num, j), AbstractC33560Fre.A00.A01(context, fbUserSession, AbstractC33003Fhe.A00(num == num2 ? C0RG.A0C : C0RG.A01), null))));
                } catch (InterruptedException e) {
                    e = e;
                    str = "InterruptedException during auto login eligibility check";
                    AbstractC19000nL.A05("DeepLinkLauncher", e, str);
                    userFlowLoggerA01 = C62172rn.A01(C45611zV.A03(c45611zV));
                    str2 = "iab_profile_switch_fail";
                    userFlowLoggerA01.flowAnnotate(j, str2, 1);
                    c45611zV.A0F(context, uri2, fbUserSession, num);
                    zA1U = false;
                    C45611zV.A03(c45611zV).A03(j, !zA1U);
                    C45611zV.A00(c45611zV).A08();
                    return zA1U;
                } catch (ExecutionException e2) {
                    e = e2;
                    str = "ExecutionException during auto login eligibility check";
                    AbstractC19000nL.A05("DeepLinkLauncher", e, str);
                    userFlowLoggerA01 = C62172rn.A01(C45611zV.A03(c45611zV));
                    str2 = "iab_profile_switch_fail";
                    userFlowLoggerA01.flowAnnotate(j, str2, 1);
                    c45611zV.A0F(context, uri2, fbUserSession, num);
                    zA1U = false;
                    C45611zV.A03(c45611zV).A03(j, !zA1U);
                    C45611zV.A00(c45611zV).A08();
                    return zA1U;
                }
            } else {
                if (num == num2) {
                    C273418w.A0G(c45611zV.A01);
                    C1BN.A0A();
                    if (C18N.A1X(C1CO.A03(), 72341229384309408L)) {
                    }
                    userFlowLoggerA01.flowAnnotate(j, str2, 1);
                    c45611zV.A0F(context, uri2, fbUserSession, num);
                    zA1U = false;
                }
                userFlowLoggerA01 = C62172rn.A01(C45611zV.A03(c45611zV));
                str2 = "iab_default";
                userFlowLoggerA01.flowAnnotate(j, str2, 1);
                c45611zV.A0F(context, uri2, fbUserSession, num);
                zA1U = false;
            }
            C45611zV.A03(c45611zV).A03(j, !zA1U);
            C45611zV.A00(c45611zV).A08();
            return zA1U;
        }
        userFlowLoggerA012.flowAnnotate(j, "iab_account_match", 1);
        C45611zV.A00(c45611zV).A09(C0RG.A0j);
        C45611zV.A01(c45611zV).A00("DeepLinkLauncher", "launchSameKeyActivity: OpenNativeApp");
        C45651zZ.A01(context, intent, c45611zV, num);
        zA1U = true;
        C45611zV.A03(c45611zV).A03(j, !zA1U);
        C45611zV.A00(c45611zV).A08();
        return zA1U;
    }
}
