package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.screensharing.ScreenSharingImplementation;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.ABz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21195ABz implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f765$t;
    public final Object A00;

    @NeverInline
    public C21195ABz(Object obj, int i) {
        this.f765$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6 A[PHI: r1 r2 r4
      0x00a6: PHI (r1v9 X.9Z8) = (r1v7 X.9Z8), (r1v12 X.9Z8) binds: [B:39:0x009d, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r2v9 java.lang.String) = (r2v4 java.lang.String), (r2v12 java.lang.String) binds: [B:39:0x009d, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r4v4 X.8KB) = (r4v3 X.8KB), (r4v7 X.8KB) binds: [B:39:0x009d, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // p000X.InterfaceC75793dd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CQL(User user) throws Resources.NotFoundException {
        C8KB c8kb;
        C194939Hi c194939Hi;
        String string;
        C9Z8 c9z8;
        EnumC34131dQ enumC34131dQ;
        boolean z;
        switch (this.f765$t) {
            case 0:
                if (user == null || !user.A0E()) {
                    return;
                }
                C9WR c9wr = (C9WR) this.A00;
                AnonymousClass289 anonymousClass289 = C9WR.A08;
                if (c9wr.A06.getAndSet(true) || c9wr.A07.get() != null) {
                    return;
                }
                AtomicReference atomicReference = c9wr.A07;
                C95214d3 c95214d3 = (C95214d3) C273418w.A0D(c9wr.A02);
                FbUserSession fbUserSession = c9wr.A01;
                ThreadKey threadKey = c9wr.A05;
                String strA0W = AbstractC10760Rg.A0W("managing_kid_banner_", threadKey.A04);
                String strA15 = AbstractC93734aB.A15(threadKey);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("userid", strA15);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9GC.class, null, "NeoApprovedConnectionRequestsQuery", null, "fbandroid", null, -743560936, 0, 219287918L, 219287918L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                InterfaceC44248KtU interfaceC44248KtU = (InterfaceC44248KtU) atomicReference.getAndSet(c95214d3.A09(fbUserSession, C21168AAy.A00, new C21169AAz(c9wr, 0), c84793wtA0F, strA0W, C273418w.A0E(c9wr.A04)));
                if (interfaceC44248KtU != null) {
                    interfaceC44248KtU.cancel();
                    return;
                }
                return;
            case 1:
                if (user != null) {
                    ((InterfaceC21952AdB) this.A00).Ccy(user);
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                C40881JWk c40881JWk = (C40881JWk) this.A00;
                if (user != null) {
                    z = user.A02() != C2MA.NOT_BLOCKED;
                }
                c40881JWk.A00(z);
                return;
            case 4:
                InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = (InteractiveEffectNotificationFeature) this.A00;
                EffectItem effectItem = ((C175558Hj) C273418w.A0D(interactiveEffectNotificationFeature.A04))._requestedInteractiveEffectItem;
                if (effectItem == null) {
                    C24750yX.A0O("_requestedInteractiveEffectItem");
                    throw C0RU.createAndThrow();
                }
                InteractiveEffectMetadata interactiveEffectMetadata = effectItem.A0F;
                if (user == null || interactiveEffectMetadata == null || (c8kb = ((AbstractC199529br) interactiveEffectNotificationFeature).A00) == null) {
                    return;
                }
                C9Z8 c9z82 = C9Z8.A0m;
                String strA0t = AbstractC165617oR.A0t(interactiveEffectNotificationFeature.A00.getResources(), user.A0a.firstName, interactiveEffectMetadata.A00, 2132032110);
                C24750yX.A0C(strA0t);
                c194939Hi = new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, null, null, c9z82, strA0t, null, C17700kr.A00, 0, 0, 3000L, false);
                c8kb.A03(c194939Hi);
                return;
            case 5:
                ScreenSharingImplementation screenSharingImplementation = (ScreenSharingImplementation) this.A00;
                if (user == null) {
                    string = screenSharingImplementation.A01.getResources().getString(2132032357);
                    C24750yX.A0C(string);
                    c8kb = ((AbstractC199529br) screenSharingImplementation).A00;
                    if (c8kb != null) {
                        return;
                    }
                    c9z8 = C9Z8.A0u;
                    enumC34131dQ = C8J0.A00(screenSharingImplementation.A03) ? EnumC34131dQ.A6c : null;
                    c194939Hi = C194939Hi.A00(enumC34131dQ, c9z8, string);
                } else {
                    String str = user.A0D() ? user.A0a.displayName : user.A0a.firstName;
                    if (str != null && str.length() != 0) {
                        string = AbstractC93744aC.A0l(screenSharingImplementation.A01.getResources(), str, 2132032358);
                    }
                    C24750yX.A0C(string);
                    c8kb = ((AbstractC199529br) screenSharingImplementation).A00;
                    if (c8kb != null) {
                    }
                }
                c8kb.A03(c194939Hi);
                return;
            case 6:
                ScreenSharingImplementation screenSharingImplementation2 = (ScreenSharingImplementation) this.A00;
                if (user == null) {
                    string = screenSharingImplementation2.A01.getResources().getString(2132032359);
                    C24750yX.A0C(string);
                    c8kb = ((AbstractC199529br) screenSharingImplementation2).A00;
                    if (c8kb != null) {
                        return;
                    }
                    c9z8 = C9Z8.A0w;
                    if (C8J0.A00(screenSharingImplementation2.A03)) {
                        enumC34131dQ = EnumC34131dQ.A6b;
                    }
                    c194939Hi = C194939Hi.A00(enumC34131dQ, c9z8, string);
                } else {
                    String str2 = user.A0D() ? user.A0a.displayName : user.A0a.firstName;
                    if (str2 != null && str2.length() != 0) {
                        string = AbstractC93744aC.A0l(screenSharingImplementation2.A01.getResources(), str2, 2132032360);
                    }
                    C24750yX.A0C(string);
                    c8kb = ((AbstractC199529br) screenSharingImplementation2).A00;
                    if (c8kb != null) {
                    }
                }
                c8kb.A03(c194939Hi);
                return;
        }
    }
}
