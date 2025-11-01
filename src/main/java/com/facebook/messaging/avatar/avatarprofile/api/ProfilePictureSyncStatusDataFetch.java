package com.facebook.messaging.avatar.avatarprofile.api;

import p000X.C1279360w;
import p000X.C152567Br;
import p000X.C24750yX;
import p000X.C34870Ggl;
import p000X.C35713Gzg;
import p000X.C4XT;
import p000X.ECK;
import p000X.FEW;
import p000X.InterfaceC164817mo;
import p000X.S21;

/* loaded from: classes7.dex */
public final class ProfilePictureSyncStatusDataFetch extends C4XT {
    public FEW A00;
    public C1279360w A01;

    public static ProfilePictureSyncStatusDataFetch create(C1279360w c1279360w, FEW few) {
        ProfilePictureSyncStatusDataFetch profilePictureSyncStatusDataFetch = new ProfilePictureSyncStatusDataFetch();
        profilePictureSyncStatusDataFetch.A01 = c1279360w;
        profilePictureSyncStatusDataFetch.A00 = few;
        return profilePictureSyncStatusDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A01;
        C24750yX.A0G(c1279360w, 0);
        C152567Br c152567Br = new C152567Br(null, new C34870Ggl());
        c152567Br.A01(0L);
        return S21.A01(ECK.A0h(c1279360w, c152567Br, 160562339816799L), c1279360w, new C35713Gzg(c1279360w));
    }
}
