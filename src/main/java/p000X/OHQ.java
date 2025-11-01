package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.util.Pair;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OHQ implements Callable {

    /* renamed from: $t */
    public final int f3023$t;
    public final Object A00;
    public final String A01;

    public OHQ(FbUserSession fbUserSession, String str, int i) {
        this.f3023$t = i;
        if (3 - i != 0) {
            this.A01 = str;
            this.A00 = fbUserSession;
        } else {
            this.A00 = fbUserSession;
            this.A01 = str;
        }
    }

    public Boolean A00() {
        C273518x c273518x = C273518x.A00;
        return Boolean.valueOf(((InterfaceC50588Ob4) C273518x.A01(196620)).AEC((FbUserSession) this.A00, this.A01));
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Throwable {
        Account[] accountsByType;
        String hostAddress;
        HttpURLConnection httpURLConnection;
        switch (this.f3023$t) {
            case 0:
                return ((ShortcutInfoCompatSaverImpl) this.A00).A04.get(this.A01);
            case 1:
                Context context = (Context) this.A00;
                String str = this.A01;
                HashMap mapA0w = AnonymousClass001.A0w();
                if (context.checkCallingOrSelfPermission("android.permission.GET_ACCOUNTS") == 0) {
                    accountsByType = AccountManager.get(context).getAccountsByType("com.google");
                    C24750yX.A0C(accountsByType);
                } else {
                    accountsByType = new Account[0];
                }
                for (Account account : accountsByType) {
                    String strA03 = null;
                    try {
                        String strA0Z = AbstractC10760Rg.A0Z("audience:server:client_id:", str);
                        LG0.A07(context, LG0.A03(account, context, strA0Z));
                        strA03 = LG0.A03(account, context, strA0Z);
                    } catch (Exception unused) {
                    }
                    String str2 = account.name;
                    if (strA03 == null) {
                        strA03 = "";
                    }
                    mapA0w.put(str2, strA03);
                }
                return mapA0w;
            case 2:
                return ((NjO) this.A00).A2A(this.A01);
            case 3:
                return A00();
            case 4:
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                String str3 = this.A01;
                C06T c06tA02 = anonymousClass067.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str3, "instant_games_match_players_queue_id");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45747LjS.class, "InstantGameMatchPlayerLeaveQueueMutation", null, "input", "fbandroid", -829809386, 384, 1310148119L, 1310148119L, false, true));
                C1OB c1ob = (C1OB) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 16586);
                AbstractC36438HSt.A1N(c99824lLA02);
                return c1ob.A04(c99824lLA02);
            case 5:
                AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
                String str4 = this.A01;
                C06T c06tA022 = anonymousClass0672.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E2 = AbstractC93744aC.A0E(c06tA022, str4, "instant_games_match_players_queue_id");
                GraphQlQueryParamSet.A00(c06tA022, graphQlQueryParamSetA0E2, "input");
                C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0E2, new C84803wu(C45890Llu.class, "InstantGameMatchPlayerPollQueueStatusMutation", null, "input", "fbandroid", 403972061, 384, 1269372857L, 1269372857L, false, true));
                C1OB c1ob2 = (C1OB) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 16586);
                AbstractC36438HSt.A1N(c99824lLA022);
                return c1ob2.A06(c99824lLA022);
            default:
                HttpURLConnection httpURLConnection2 = null;
                try {
                    String str5 = this.A01;
                    hostAddress = InetAddress.getByName(str5).getHostAddress();
                    httpURLConnection = (HttpURLConnection) AbstractC44812L6r.A17(AbstractC10760Rg.A0Z("https://", str5));
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    httpURLConnection.setRequestProperty("X-FB-Client-IP", "True");
                    C0F9.A02(httpURLConnection, -1619110917);
                } catch (IOException unused3) {
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return new Pair("", "");
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
                if (httpURLConnection.getResponseCode() != 204) {
                    httpURLConnection.disconnect();
                    return new Pair("", "");
                }
                String headerField = httpURLConnection.getHeaderField("X-FB-Client-IP-Forwarded");
                if (headerField == null) {
                    headerField = "";
                }
                if (hostAddress == null) {
                    hostAddress = "";
                }
                Pair pairA0e = AbstractC36435HSq.A0e(headerField, hostAddress);
                httpURLConnection.disconnect();
                return pairA0e;
        }
    }

    @NeverInline
    public OHQ(String str, Object obj, int i) {
        this.f3023$t = i;
        this.A00 = obj;
        this.A01 = str;
    }
}
