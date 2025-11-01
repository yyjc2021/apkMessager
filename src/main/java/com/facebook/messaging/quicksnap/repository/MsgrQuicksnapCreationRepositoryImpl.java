package com.facebook.messaging.quicksnap.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapCreationDataSource;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import p000X.AbstractC26039CPi;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C273418w;
import p000X.C29007Dkx;
import p000X.C29707Dx0;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapCreationRepositoryImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        Object obj;
        Object obj2;
        if (C29007Dkx.A03(37, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MsgrQuicksnapCreationDataSource msgrQuicksnapCreationDataSource = (MsgrQuicksnapCreationDataSource) C273418w.A0D(this.A02);
            FbUserSession fbUserSession = this.A00;
            Context contextA0D = C18N.A0D();
            C29007Dkx.A00(this, msgrQuicksnapCreationInfo, c29007Dkx, 1);
            objA00 = msgrQuicksnapCreationDataSource.A00(contextA0D, fbUserSession, msgrQuicksnapCreationInfo, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
            obj = this;
            obj2 = msgrQuicksnapCreationInfo;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj3 = c29007Dkx.A02;
            obj = c29007Dkx.A01;
            C0AX.A01(objA00);
            obj2 = obj3;
        }
        return ResourceCoroutineExtKt.A00((AbstractC26039CPi) objA00, new C29707Dx0(6, obj2, obj));
    }
}
