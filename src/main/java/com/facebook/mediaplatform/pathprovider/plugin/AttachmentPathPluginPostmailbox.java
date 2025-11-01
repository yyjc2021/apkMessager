package com.facebook.mediaplatform.pathprovider.plugin;

import com.facebook.msys.mci.AccountSession;
import p000X.C143006mP;
import p000X.C24750yX;
import p000X.C57488SoM;

/* loaded from: classes11.dex */
public final class AttachmentPathPluginPostmailbox extends Postmailbox {
    public static final C57488SoM Companion = new C57488SoM();
    public static final String TAG = "[MP] AttachmentPathPluginPostmailbox";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachmentPathPluginPostmailbox(AccountSession accountSession) {
        super(accountSession);
        C24750yX.A0G(accountSession, 1);
    }

    @Override // com.facebook.mediaplatform.pathprovider.plugin.Postmailbox
    public String ACTAttachmentPathProviderImpl_ACTAttachmentPathCreateFromSeed(String str) {
        C24750yX.A0G(str, 0);
        return C143006mP.A01(str);
    }

    @Override // com.facebook.mediaplatform.pathprovider.plugin.Postmailbox
    public void AttachmentPathPluginExtensionsDestroy() {
    }
}
