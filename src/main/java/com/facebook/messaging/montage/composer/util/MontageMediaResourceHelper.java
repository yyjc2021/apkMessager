package com.facebook.messaging.montage.composer.util;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C22378Ake;
import p000X.C29006Dkw;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MontageMediaResourceHelper {
    public static final MontageMediaResourceHelper A00 = new MontageMediaResourceHelper();

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, CallerContext callerContext, MontageMediaResourceHelper montageMediaResourceHelper, MediaResource mediaResource, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(34, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(montageMediaResourceHelper, interfaceC09350Kg, 34);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("mediaResource", mediaResource);
            bundleA0G.putBoolean("transcode", true);
            bundleA0G.putBoolean("shouldRetrieveFrame", true);
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C22378Ake c22378Ake = new C22378Ake(bundleA0G, callerContext, fbUserSession, (InterfaceC09350Kg) null, 30);
            c29006DkwA00.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29006DkwA00, abstractC63382trA14, c22378Ake);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        MediaResource mediaResource2 = (MediaResource) ((OperationResult) objA00).A09();
        if (mediaResource2 != null) {
            return mediaResource2.A0G;
        }
        return null;
    }
}
