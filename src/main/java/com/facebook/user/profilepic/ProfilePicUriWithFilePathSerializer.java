package com.facebook.user.profilepic;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes2.dex */
public class ProfilePicUriWithFilePathSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ProfilePicUriWithFilePathSerializer(), ProfilePicUriWithFilePath.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ProfilePicUriWithFilePath profilePicUriWithFilePath = (ProfilePicUriWithFilePath) obj;
        if (profilePicUriWithFilePath == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "profilePicUri", profilePicUriWithFilePath.profilePicUri);
        AbstractC39481nm.A0E(c4mk, "filePath", profilePicUriWithFilePath.filePath);
        c4mk.A0j();
    }
}
