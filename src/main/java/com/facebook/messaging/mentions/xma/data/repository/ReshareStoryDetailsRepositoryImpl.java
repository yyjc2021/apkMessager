package com.facebook.messaging.mentions.xma.data.repository;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mentions.xma.data.datasource.ReshareStoryDetailsDataSourceImpl;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import p000X.AbstractC26039CPi;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36434HSp;
import p000X.AbstractC46997MZt;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29006Dkw;
import p000X.C41873Jqt;
import p000X.C43327KdU;
import p000X.InterfaceC09350Kg;
import p000X.N22;

/* loaded from: classes6.dex */
public final class ReshareStoryDetailsRepositoryImpl {
    public final C273418w A00 = C273518x.A00(82719);

    /* JADX WARN: Removed duplicated region for block: B:47:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, FbUserSession fbUserSession, ReshareStoryDetailsRepositoryImpl reshareStoryDetailsRepositoryImpl, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(29, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(reshareStoryDetailsRepositoryImpl, interfaceC09350Kg, 29);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                return null;
            }
            ListenableFuture listenableFutureA02 = ((C41873Jqt) AbstractC93744aC.A0a(114956)).A02(context, uriA04, ((N22) AbstractC29061Hl.A06(fbUserSession, 114893)).A01(AbstractC36434HSp.A00(340), ".tmp"));
            C24750yX.A0C(listenableFutureA02);
            c29006DkwA00.A00 = 1;
            objA00 = AbstractC46997MZt.A00(listenableFutureA02, c29006DkwA00);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return Uri.fromFile((File) objA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        ReshareStoryDetailsRepositoryImpl reshareStoryDetailsRepositoryImpl;
        if (C22712AqD.A02(17, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 17);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ReshareStoryDetailsDataSourceImpl reshareStoryDetailsDataSourceImpl = (ReshareStoryDetailsDataSourceImpl) C273418w.A0D(this.A00);
            C22712AqD.A00(this, fbUserSession, context, c22712AqD, 1);
            objA00 = reshareStoryDetailsDataSourceImpl.A00(context, fbUserSession, str, c22712AqD);
            if (objA00 != c0ay) {
                reshareStoryDetailsRepositoryImpl = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            return objA00;
        }
        context = (Context) c22712AqD.A03;
        fbUserSession = (FbUserSession) c22712AqD.A02;
        reshareStoryDetailsRepositoryImpl = (ReshareStoryDetailsRepositoryImpl) c22712AqD.A01;
        C0AX.A01(objA00);
        C43327KdU c43327KdU = new C43327KdU(context, fbUserSession, reshareStoryDetailsRepositoryImpl, null);
        c22712AqD.A01 = null;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 2;
        Object objA02 = ResourceCoroutineExtKt.A02((AbstractC26039CPi) objA00, c22712AqD, c43327KdU);
        return objA02 != c0ay ? objA02 : c0ay;
    }
}
