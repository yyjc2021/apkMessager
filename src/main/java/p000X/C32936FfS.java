package p000X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.FfS */
/* loaded from: classes7.dex */
public final class C32936FfS {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public void A00(Uri uri, FbUserSession fbUserSession) {
        Context context;
        Intent intentAu1;
        C10E c10eA0F;
        ListenableFuture listenableFutureA0E;
        C08860Hi c08860Hi;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, uri);
        try {
            Uri uriA04 = C0C4.A04(uri.toString());
            if (uriA04 != null) {
                if (C18N.A1X(C1CO.A03(), 2378185312338715233L)) {
                    synchronized (C08860Hi.A01) {
                        if (C08860Hi.A00 == null) {
                            C08860Hi.A00 = new C08860Hi();
                            C08860Hi.A02.add(new C08880Hk());
                        }
                        c08860Hi = C08860Hi.A00;
                        if (c08860Hi == null) {
                            C24750yX.A0K(c08860Hi, "null cannot be cast to non-null type com.facebook.secure.deeplink.GlobalUriResolver");
                            throw C0RU.createAndThrow();
                        }
                    }
                    context = this.A00;
                    intentAu1 = c08860Hi.A00(context, AbstractC18700mg.A00(), uriA04.toString(), null);
                } else {
                    HQV hqv = (HQV) C273418w.A0D(this.A05);
                    context = this.A00;
                    intentAu1 = hqv.Au1(context, uriA04.toString());
                }
                if (intentAu1 == null) {
                    intentAu1 = AbstractC93734aB.A0D(uriA04);
                    intentAu1.addFlags(268468224);
                } else if (AbstractC17990lQ.A01(uriA04)) {
                    String scheme = uriA04.getScheme();
                    intentAu1 = AbstractC76803hP.A03().setData(uriA04).addFlags(268468224).addCategory("android.intent.category.DEFAULT");
                    C24750yX.A0C(intentAu1);
                    if ("fb-messenger".equals(scheme) || "fb-messenger-sametask".equals(scheme)) {
                        intentAu1.setAction("com.facebook.orca.notify.SECURE_VIEW");
                    } else if ("fb-messenger-secure".equals(scheme)) {
                        intentAu1.setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE");
                    }
                }
                if (!(context instanceof Activity)) {
                    intentAu1.addFlags(268435456);
                }
                try {
                    Uri data = intentAu1.getData();
                    if (!AbstractC17990lQ.A00(uriA04) || (!(data == null || AbstractC17990lQ.A00(data)) || intentAu1.getBooleanExtra("force_external_browser", false))) {
                        c10eA0F = C53A.A01(uriA04) ? (C10E) ((C06I) C273418w.A0D(this.A04)).A03.get() : (C10E) ((C06I) C273418w.A0D(this.A04)).A01.get();
                        C24750yX.A0F(c10eA0F);
                    } else {
                        if (AnonymousClass001.A1Q(uriA04, "fb-service")) {
                            ECI.A0c(this.A04).A0E(context, intentAu1);
                            return;
                        }
                        if (AbstractC17990lQ.A03(uriA04)) {
                            c10eA0F = AbstractC93754aD.A0c(this.A04).A0F("MESSENGER_VIDEO_CALL");
                        } else if (AbstractC17990lQ.A04(uriA04)) {
                            c10eA0F = AbstractC93754aD.A0c(this.A04).A0F("MESSENGER_MEETUP_REQUEST");
                        } else {
                            if (!AnonymousClass001.A1Q(uriA04, AnonymousClass000.A00(232)) || !"fb_mib".equals(uriA04.getAuthority())) {
                                String strA00 = AnonymousClass000.A00(208);
                                try {
                                    if (AnonymousClass001.A1Q(uriA04, "fb-messenger") && AnonymousClass000.A00(117).equals(uriA04.getAuthority()) && uriA04.getQueryParameter(strA00) != null) {
                                        if (AbstractC061004r.A0I(uriA04.getQueryParameter(strA00), new String[]{"com.bloks.www.survey_platform.survey_screen"})) {
                                            c10eA0F = AbstractC93754aD.A0c(this.A04).A0F("MESSENGER_QP_PLATFORM_BLOKS_MESSENGER_REQUEST");
                                        }
                                    }
                                } catch (UnsupportedOperationException unused) {
                                }
                                if (AnonymousClass001.A1Q(uriA04, "fb") && C273418w.A0D(this.A03) == C02P.A0Q) {
                                    C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
                                    Context context2 = this.A00;
                                    C24750yX.A0G(context2, zA0Q ? 1 : 0);
                                    listenableFutureA0E = C2AA.A01(new H7B(0, context2, uriA04, fbUserSession, c45611zVA0f), c45611zVA0f.A0D(context2, fbUserSession));
                                } else {
                                    listenableFutureA0E = AbstractC76803hP.A0E(false);
                                }
                                C273418w.A0J(this.A01, ED8.A00(this, intentAu1, 78), listenableFutureA0E);
                                return;
                            }
                            c10eA0F = AbstractC93754aD.A0c(this.A04).A0F("FACEBOOK_MIB_FRIENDING_URI");
                        }
                    }
                    c10eA0F.A0B(context, intentAu1);
                } catch (ActivityNotFoundException | SecurityException e) {
                    C273418w.A06(this.A02).softReport("QuickPromotion_action", e);
                }
            }
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
    }
}
