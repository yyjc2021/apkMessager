package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.3wp */
/* loaded from: classes3.dex */
public final class C84753wp {
    public C84763wq A00;

    /* JADX WARN: Removed duplicated region for block: B:64:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(Context context, Uri uri, GamesStartConfig gamesStartConfig) {
        String authority;
        String strA00;
        int i;
        String queryParameter;
        C84763wq c84763wq;
        ThreadKey threadKeyA0A;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        MJ1 mj1;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC76803hP.A0G(context));
        if (uri != null && (authority = uri.getAuthority()) != null) {
            switch (authority.hashCode()) {
                case -2004813920:
                    strA00 = C18M.A00(195);
                    if (authority.equals(strA00)) {
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString("trigger", "games_list");
                        return new C15450fI(new C16070gR("android.intent.action.VIEW", 0, bundleA0G)).Bd4(context, uri);
                    }
                    break;
                case -248737408:
                    i = 47;
                    if (authority.equals(AnonymousClass000.A00(i)) && (queryParameter = uri.getQueryParameter("game_id")) != null && queryParameter.length() != 0) {
                        c84763wq = this.A00;
                        C24750yX.A0G(fbUserSessionA08, 0);
                        threadKeyA0A = gamesStartConfig.A01;
                        queryParameter2 = uri.getQueryParameter("game_id");
                        if (queryParameter2 != null && queryParameter2.length() != 0) {
                            queryParameter3 = uri.getQueryParameter("context_type");
                            String queryParameter5 = uri.getQueryParameter("context_id");
                            String queryParameter6 = uri.getQueryParameter("payload");
                            queryParameter4 = uri.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                            String queryParameter7 = uri.getQueryParameter("metadata");
                            String queryParameter8 = uri.getQueryParameter("custom_update_id");
                            String queryParameter9 = uri.getQueryParameter("content_identifier");
                            String queryParameter10 = uri.getQueryParameter("click_identifier");
                            String queryParameter11 = uri.getQueryParameter("entrypoint_feature");
                            String queryParameter12 = uri.getQueryParameter("gd_impression_id");
                            String queryParameter13 = uri.getQueryParameter("play_style");
                            mj1 = MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            if (EnumHelper.A00(queryParameter3, mj1) != MJ1.SOLO) {
                                threadKeyA0A = null;
                            } else if (EnumHelper.A00(queryParameter3, mj1) == MJ1.THREAD && queryParameter5 != null) {
                                threadKeyA0A = ThreadKey.A0A(Long.parseLong(queryParameter5));
                            }
                            if (queryParameter4 != null || queryParameter4.length() == 0) {
                                queryParameter4 = gamesStartConfig.A0E;
                            }
                            String str = gamesStartConfig.A0G;
                            boolean z = gamesStartConfig.A0M;
                            boolean z2 = gamesStartConfig.A0L;
                            C52V c52v = gamesStartConfig.A00;
                            String str2 = gamesStartConfig.A0K;
                            c84763wq.A00.DCE(context, new GamesStartConfig(c52v, threadKeyA0A, gamesStartConfig.A02, gamesStartConfig.A03, queryParameter10, queryParameter9, queryParameter5, queryParameter3, queryParameter8, queryParameter6, queryParameter11, queryParameter12, queryParameter2, gamesStartConfig.A0D, queryParameter4, gamesStartConfig.A0F, str, queryParameter7, queryParameter13, gamesStartConfig.A0J, str2, z2, z));
                            return true;
                        }
                    }
                    break;
                case 3599307:
                    strA00 = "user";
                    if (authority.equals(strA00)) {
                    }
                    break;
                case 655232739:
                    i = 71;
                    if (authority.equals(AnonymousClass000.A00(i))) {
                        c84763wq = this.A00;
                        C24750yX.A0G(fbUserSessionA08, 0);
                        threadKeyA0A = gamesStartConfig.A01;
                        queryParameter2 = uri.getQueryParameter("game_id");
                        if (queryParameter2 != null) {
                            queryParameter3 = uri.getQueryParameter("context_type");
                            String queryParameter52 = uri.getQueryParameter("context_id");
                            String queryParameter62 = uri.getQueryParameter("payload");
                            queryParameter4 = uri.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                            String queryParameter72 = uri.getQueryParameter("metadata");
                            String queryParameter82 = uri.getQueryParameter("custom_update_id");
                            String queryParameter92 = uri.getQueryParameter("content_identifier");
                            String queryParameter102 = uri.getQueryParameter("click_identifier");
                            String queryParameter112 = uri.getQueryParameter("entrypoint_feature");
                            String queryParameter122 = uri.getQueryParameter("gd_impression_id");
                            String queryParameter132 = uri.getQueryParameter("play_style");
                            mj1 = MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            if (EnumHelper.A00(queryParameter3, mj1) != MJ1.SOLO) {
                            }
                            if (queryParameter4 != null) {
                                queryParameter4 = gamesStartConfig.A0E;
                                break;
                            }
                            String str3 = gamesStartConfig.A0G;
                            boolean z3 = gamesStartConfig.A0M;
                            boolean z22 = gamesStartConfig.A0L;
                            C52V c52v2 = gamesStartConfig.A00;
                            String str22 = gamesStartConfig.A0K;
                            c84763wq.A00.DCE(context, new GamesStartConfig(c52v2, threadKeyA0A, gamesStartConfig.A02, gamesStartConfig.A03, queryParameter102, queryParameter92, queryParameter52, queryParameter3, queryParameter82, queryParameter62, queryParameter112, queryParameter122, queryParameter2, gamesStartConfig.A0D, queryParameter4, gamesStartConfig.A0F, str3, queryParameter72, queryParameter132, gamesStartConfig.A0J, str22, z22, z3));
                            return true;
                        }
                        break;
                    }
                    break;
            }
        }
        return false;
    }
}
