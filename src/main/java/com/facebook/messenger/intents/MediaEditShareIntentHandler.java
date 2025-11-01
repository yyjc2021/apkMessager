package com.facebook.messenger.intents;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messenger.intents.MediaEditShareIntentHandler;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.Executors;
import p000X.AbstractC10190Oq;
import p000X.AbstractC10200Or;
import p000X.AbstractC272018e;
import p000X.AbstractC93724aA;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C271918d;
import p000X.C32994Fgt;
import p000X.C41804Jnv;
import p000X.GUS;
import p000X.GUU;

/* loaded from: classes7.dex */
public class MediaEditShareIntentHandler extends FbFragmentActivity {
    public C32994Fgt A00;
    public final C0M4 A01 = C271918d.A00(83179);

    public static void A1A(MediaEditShareIntentHandler mediaEditShareIntentHandler, int i) {
        C41804Jnv c41804Jnv = new C41804Jnv(mediaEditShareIntentHandler);
        c41804Jnv.A03(2132023193);
        c41804Jnv.A02(i);
        c41804Jnv.A05(GUS.A00(mediaEditShareIntentHandler, 88), 2132021612);
        c41804Jnv.A01.A06 = new GUU(mediaEditShareIntentHandler, 12);
        c41804Jnv.A01();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        super.A30(intent);
        finish();
        Intent intent2 = new Intent(intent);
        intent2.setComponent(new ComponentName(this, (Class<?>) MediaEditShareIntentHandler.class));
        intent2.setSelector(null);
        AbstractC10200Or.A09(this, intent2);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        AbstractC10190Oq.A00(this, AbstractC93724aA.A00(318));
        final FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        if (bundle == null || C18N.A1X(C1CO.A03(), 72340842836268999L)) {
            final Intent intent = getIntent();
            if (intent.getExtras() != null) {
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: X.HEO
                    public static final String __redex_internal_original_name = "MediaEditShareIntentHandler$$ExternalSyntheticLambda0";

                    /* JADX WARN: Removed duplicated region for block: B:19:0x009b A[Catch: SecurityException -> 0x00cf, IOException -> 0x00f5, TryCatch #0 {IOException -> 0x00f5, blocks: (B:3:0x0008, B:5:0x0015, B:8:0x002f, B:10:0x003b, B:12:0x0043, B:17:0x005c, B:19:0x009b, B:21:0x00af, B:22:0x00b6, B:25:0x00d0, B:14:0x0053, B:27:0x00dc), top: B:35:0x0008 }] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        String str;
                        MediaEditShareIntentHandler mediaEditShareIntentHandler = this;
                        FbUserSession fbUserSession = fbUserSessionA06;
                        Intent intent2 = intent;
                        try {
                            try {
                                Parcelable parcelableExtra = intent2.getParcelableExtra(AnonymousClass000.A00(1));
                                if (parcelableExtra instanceof Uri) {
                                    C0MD c0md = new C0MD();
                                    c0md.A0B(mediaEditShareIntentHandler, (Uri) parcelableExtra);
                                    Uri uriFromFile = Uri.fromFile(c0md.A0A());
                                    String type = intent2.getType();
                                    if (uriFromFile != null && type != null) {
                                        boolean zEquals = "android.intent.action.SEND".equals(intent2.getAction());
                                        if (zEquals) {
                                            str = "image/";
                                            if (!type.startsWith("image/")) {
                                            }
                                            C32994Fgt c32994Fgt = mediaEditShareIntentHandler.A00;
                                            Preconditions.checkNotNull(c32994Fgt);
                                            MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c32994Fgt.A00(uriFromFile, uriFromFile, str));
                                            try {
                                                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("message_montage");
                                                MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                                                builder.A0E = C6HV.A0q;
                                                builder.A0D = C6HY.A02;
                                                builder.A0A = C6HZ.A05;
                                                builder.A04(Collections.emptyList());
                                                builder.A0Z = true;
                                                builder.A0G = mediaResourceA0p;
                                                Intent intentA1A = MontageComposerActivity.A1A(mediaEditShareIntentHandler, builder.A00(), navigationTriggerA03);
                                                intentA1A.setAction(intent2.getAction());
                                                intentA1A.setType(intent2.getType());
                                                if (intent2.getExtras() != null) {
                                                    mediaEditShareIntentHandler.A01.get();
                                                    if (!C18N.A1X(C1CO.A05(fbUserSession), 72341328170588972L)) {
                                                        intentA1A.putExtras(intent2.getExtras());
                                                    }
                                                }
                                                intentA1A.addFlags(1);
                                                intentA1A.setPackage(mediaEditShareIntentHandler.getPackageName());
                                                C09a.A00().A0B().A0B(mediaEditShareIntentHandler, intentA1A);
                                                mediaEditShareIntentHandler.finish();
                                                return;
                                            } catch (SecurityException e) {
                                                C18960nH.A0J("MediaEditShareIntentHandler", "Security error when launching share flow", e);
                                                MediaEditShareIntentHandler.A1A(mediaEditShareIntentHandler, 2132032737);
                                                return;
                                            }
                                        }
                                        if (zEquals) {
                                            str = "video/";
                                            if (type.startsWith("video/")) {
                                                C32994Fgt c32994Fgt2 = mediaEditShareIntentHandler.A00;
                                                Preconditions.checkNotNull(c32994Fgt2);
                                                MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c32994Fgt2.A00(uriFromFile, uriFromFile, str));
                                                NavigationTrigger navigationTriggerA032 = NavigationTrigger.A03("message_montage");
                                                MontageComposerFragmentParams.Builder builder2 = new MontageComposerFragmentParams.Builder();
                                                builder2.A0E = C6HV.A0q;
                                                builder2.A0D = C6HY.A02;
                                                builder2.A0A = C6HZ.A05;
                                                builder2.A04(Collections.emptyList());
                                                builder2.A0Z = true;
                                                builder2.A0G = mediaResourceA0p2;
                                                Intent intentA1A2 = MontageComposerActivity.A1A(mediaEditShareIntentHandler, builder2.A00(), navigationTriggerA032);
                                                intentA1A2.setAction(intent2.getAction());
                                                intentA1A2.setType(intent2.getType());
                                                if (intent2.getExtras() != null) {
                                                }
                                                intentA1A2.addFlags(1);
                                                intentA1A2.setPackage(mediaEditShareIntentHandler.getPackageName());
                                                C09a.A00().A0B().A0B(mediaEditShareIntentHandler, intentA1A2);
                                                mediaEditShareIntentHandler.finish();
                                                return;
                                            }
                                        }
                                    }
                                }
                                MediaEditShareIntentHandler.A1A(mediaEditShareIntentHandler, 2132023193);
                                C18960nH.A0G("MediaEditShareIntentHandler", "Error getting media resource");
                            } catch (SecurityException e2) {
                                C18960nH.A0S("MediaEditShareIntentHandler", e2, "shared url pointing to internal file");
                                MediaEditShareIntentHandler.A1A(mediaEditShareIntentHandler, 2132032737);
                            }
                        } catch (IOException e3) {
                            C18960nH.A0R("MediaEditShareIntentHandler", e3, "IO exception: unable to access media content shared url pointing to");
                            mediaEditShareIntentHandler.finish();
                        }
                    }
                });
            } else {
                C18960nH.A0F("MediaEditShareIntentHandler", "error when launching share flow encountered null");
                finish();
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A00 = (C32994Fgt) AbstractC272018e.A07(this, 100992);
    }
}
