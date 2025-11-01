package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.profilecard.api.EffectProfileCardParams;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wq */
/* loaded from: classes5.dex */
public final class C209119wq {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public C209119wq() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        C24750yX.A0C(contextA00);
        this.A05 = C27791Ba.A00(contextA00, 49494);
        this.A02 = C273318u.A00(68171);
        this.A01 = C273318u.A00(67104);
        this.A03 = C273318u.A00(66461);
        this.A04 = C273318u.A01(contextA00, 69423);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture A00(Context context, Intent intent, FbUserSession fbUserSession, C83493uC c83493uC) {
        int i;
        C21748AZj c21748AZj;
        int i2;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c83493uC, 3);
        Uri data = intent.getData();
        String scheme = intent.getScheme();
        if (data == null) {
            throw AnonymousClass001.A0O();
        }
        List<String> pathSegments = data.getPathSegments();
        C24750yX.A0C(pathSegments);
        if (!"fb-messenger".equals(scheme) || pathSegments.isEmpty()) {
            i = 1;
            if (pathSegments.size() <= 1) {
                AbstractC165617oR.A1T((C133746Pz) C273418w.A0D(this.A05), 2132018707);
            }
            return AbstractC76803hP.A0E(true);
        }
        i = 0;
        String strA0w = C18N.A0w(pathSegments, i);
        if (strA0w != null) {
            String queryParameter = data.getQueryParameter("crypto_hash");
            SettableFuture settableFutureA0f = C18N.A0f();
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 == null || (str = c80113nmA00.A04) == null || !((C8BV) C273418w.A0D(this.A02)).A01(fbUserSession, C0RG.A00)) {
                if (C18N.A1X(AbstractC93744aC.A0L(((C205359oj) C273418w.A0D(this.A01)).A00), 36318587052373998L)) {
                    c21748AZj = new C21748AZj(c83493uC, settableFutureA0f, fbUserSession, this, intent, queryParameter, 4);
                    i2 = 24;
                } else {
                    EffectItem effectItemA04 = ((C8HU) C1C7.A05(fbUserSession, 66018)).A04(strA0w);
                    if (effectItemA04 != null) {
                        Bundle bundleA0G = C18N.A0G();
                        EffectProfileCardParams effectProfileCardParams = new EffectProfileCardParams();
                        effectProfileCardParams.A01 = queryParameter;
                        effectProfileCardParams.A00 = effectItemA04;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bundleA0G.putParcelable("EXTRA_SHOW_AR_EFFECT_PROFILE_CARD_PARAMS", effectProfileCardParams);
                        bundleA0G.putBoolean("EXTRA_SHOW_AR_EFFECT_PROFILE_CARD", true);
                        ListenableFuture listenableFutureA0A = c83493uC.A0A(this.A00, intent, bundleA0G, 0);
                        C24750yX.A0C(listenableFutureA0A);
                        return listenableFutureA0A;
                    }
                    c21748AZj = new C21748AZj(c83493uC, settableFutureA0f, fbUserSession, this, intent, queryParameter, 5);
                    i2 = 25;
                }
                A14.A00(fbUserSession, new C21144AAa(c21748AZj, new C190528y9(settableFutureA0f, i2)), (A14) C273418w.A0D(this.A04), null, strA0w, queryParameter, true);
                return settableFutureA0f;
            }
            Intent intentA00 = ((C8MG) C273418w.A0D(this.A03)).A00(context, C8MK.A03, str).A00();
            intentA00.putExtra("APPLY_EFFECT_ID", strA0w);
            intentA00.putExtra("EFFECT_TRIGGER", "USER_ACTION");
            intentA00.putExtra(AbstractC76793hO.A00(281), "EFFECT_LINK");
            intentA00.putExtra("EFFECT_CRYPTO_HASH", queryParameter);
            AbstractC10200Or.A09(context, intentA00);
        }
        return AbstractC76803hP.A0E(true);
    }
}
