package com.facebook.mediaplatform.pathprovider.plugin;

import com.facebook.msys.mci.AccountSession;
import p000X.C143006mP;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public abstract class Postmailbox {
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession) {
        this.mPluginContext = accountSession;
    }

    private String ACTAttachmentPathProviderImpl_ACTAttachmentPathCreateFromSeedJNI(String str) {
        C24750yX.A0G(str, 0);
        return C143006mP.A01(str);
    }

    public abstract String ACTAttachmentPathProviderImpl_ACTAttachmentPathCreateFromSeed(String str);

    public abstract void AttachmentPathPluginExtensionsDestroy();
}
