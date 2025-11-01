package com.facebook.tigon.nativeservice.authed.p114fb;

import com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder;
import com.facebook.tigon.tigonhuc.HucClient;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0L4;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.OH1;

/* loaded from: classes9.dex */
public class NativeFBAuthedWithClientTokenTigonServiceHolder extends NativeAuthedTigonServiceHolder {
    public final C0M4 A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeFBAuthedWithClientTokenTigonServiceHolder() {
        C0L4 c0l4A05 = AbstractC44811L6q.A05();
        if (c0l4A05 == null) {
            throw AnonymousClass001.A0J("Tigon native authed client token stack is initialized without appType information");
        }
        c0l4A05.AZO();
        c0l4A05.AZU();
        super(AbstractC29281Ij.A06("|", c0l4A05.AZO(), c0l4A05.AZU()), new OH1(3), new OH1(4));
        this.A00 = AbstractC93744aC.A0G();
    }

    @Override // com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder
    public void broadcastInvalidToken(String str, String str2, String str3) {
        String strA0Z = AbstractC10760Rg.A0Z(C18M.A00(273), str);
        C18960nH.A0F("NativeFBAuthedWithClientTokenTigonServiceHolder", strA0Z);
        C18N.A0I(this.A00).DBJ("NativeFBAuthedWithClientTokenTigonServiceHolder", strA0Z, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    }
}
