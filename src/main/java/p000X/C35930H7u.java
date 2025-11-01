package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.shortlink.ThirdPartyShortlinkIntentHandler;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.H7u, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35930H7u implements InterfaceC878647k {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThirdPartyShortlinkIntentHandler A03;
    public final /* synthetic */ C83493uC A04;

    public C35930H7u(Context context, Intent intent, FbUserSession fbUserSession, ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler, C83493uC c83493uC) {
        this.A03 = thirdPartyShortlinkIntentHandler;
        this.A02 = fbUserSession;
        this.A04 = c83493uC;
        this.A00 = context;
        this.A01 = intent;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) throws Resources.NotFoundException {
        Object obj2;
        Object obj3;
        C82663sU c82663sU = (C82663sU) obj;
        if (c82663sU == null || (obj2 = c82663sU.A00) == null || (obj3 = c82663sU.A01) == null || AnonymousClass001.A1U(obj3)) {
            return GCX.A00(this.A03.A0F);
        }
        ImmutableList immutableListM411of = ImmutableList.m411of(obj2);
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) "REQUEST", (Object) "SEND");
        ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler = this.A03;
        NG7 ng7 = (NG7) thirdPartyShortlinkIntentHandler.A0A.get();
        FbUserSession fbUserSession = this.A02;
        TriState triState = TriState.UNSET;
        Intent intentA02 = ng7.A02(fbUserSession, triState, triState, immutableListM411of, immutableListM412of, null, null, null, "p2p_personal_deeplink", "USD", null, false);
        if (!immutableListM411of.isEmpty() && !AbstractC29281Ij.A0A((CharSequence) immutableListM411of.get(0)) && intentA02 != null) {
            return this.A04.A06(this.A00, this.A01, intentA02);
        }
        C18N.A0I(thirdPartyShortlinkIntentHandler.A05).DBI("personal-payment-deeplink-request-failed", intentA02.toString());
        return AbstractC76803hP.A0E(false);
    }
}
