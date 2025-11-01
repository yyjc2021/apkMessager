package com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin;

import android.net.Uri;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import java.util.Map;
import p000X.AbstractC93734aB;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2DT;
import p000X.C33457Fpw;
import p000X.C6UZ;

/* loaded from: classes7.dex */
public final class MsysOpenMessagingAttachmentDeletionPluginPostmailbox extends Postmailbox {
    public static final String ATTACHMENT_TYPE = "attachment_type";
    public static final String PLAYABLE_URL = "playable_url";
    public static final String PREVIEW_URL = "preview_url";
    public final C273418w audioCache$delegate;
    public final C273418w imagePipeline$delegate;
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.class, "audioCache", "getAudioCache()Lcom/facebook/messaging/audio/cache/AudioCache;"), new C072509z(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.class, "imagePipeline", "getImagePipeline()Lcom/facebook/imagepipeline/core/ImagePipeline;")};
    public static final C33457Fpw Companion = new C33457Fpw();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysOpenMessagingAttachmentDeletionPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.audioCache$delegate = C273518x.A00(131146);
        this.imagePipeline$delegate = C273518x.A00(32785);
    }

    private final C6UZ getAudioCache() {
        return (C6UZ) C273418w.A0D(this.audioCache$delegate);
    }

    private final C2DT getImagePipeline() {
        return (C2DT) C273418w.A0D(this.imagePipeline$delegate);
    }

    private final void removeFromCache(Object obj, int i) {
        if (obj instanceof String) {
            Uri uriA0F = AbstractC93734aB.A0F((String) obj);
            if (i == 2) {
                getImagePipeline().A0G(uriA0F);
            } else if (i == 5) {
                getAudioCache().A02(uriA0F);
            }
        }
    }

    @Override // com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.Postmailbox
    /* renamed from: MsysOpenMessagingAttachmentCleanupExtensionsImpl_MsysOpenMessagingAttachmentCleanupProxyDeleteAttachment */
    public void mo271x980c05f1(Map map) {
        C24750yX.A0G(map, 0);
        Object obj = map.get(ATTACHMENT_TYPE);
        if (obj instanceof Integer) {
            Number number = (Number) obj;
            removeFromCache(map.get(PLAYABLE_URL), number.intValue());
            removeFromCache(map.get(PREVIEW_URL), number.intValue());
        }
    }
}
