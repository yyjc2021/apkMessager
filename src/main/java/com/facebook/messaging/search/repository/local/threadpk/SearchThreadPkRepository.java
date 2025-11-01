package com.facebook.messaging.search.repository.local.threadpk;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C273418w;
import p000X.C32866Fde;
import p000X.HIZ;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class SearchThreadPkRepository {
    public FbUserSession A00;
    public C273418w A01;
    public Map A02;
    public Map A03;

    /* JADX WARN: Removed duplicated region for block: B:43:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg, long j) {
        HIZ hiz;
        SearchThreadPkRepository searchThreadPkRepository;
        if (HIZ.A01(1, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(this, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = hiz.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = hiz.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            objA00 = this.A02.get(new Long(j));
            if (objA00 == null) {
                C32866Fde c32866Fde = (C32866Fde) C273418w.A0D(this.A01);
                hiz.A02 = this;
                hiz.A01 = j;
                hiz.A00 = 1;
                objA00 = c32866Fde.A00(hiz, j, true);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                searchThreadPkRepository = this;
            }
            return objA00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        j = hiz.A01;
        searchThreadPkRepository = (SearchThreadPkRepository) hiz.A02;
        C0AX.A01(objA00);
        if (objA00 != null) {
            searchThreadPkRepository.A02.put(Long.valueOf(j), objA00);
        }
        return objA00;
    }
}
