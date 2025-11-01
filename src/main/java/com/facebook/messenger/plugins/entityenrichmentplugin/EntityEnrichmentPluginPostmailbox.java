package com.facebook.messenger.plugins.entityenrichmentplugin;

import com.facebook.mantle.messenger.voltronmanager.MantleVoltronManager;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.List;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C072509z;
import p000X.C0K4;
import p000X.C0K8;
import p000X.C0RG;
import p000X.C123945sU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22377Akd;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C47245Mes;
import p000X.C54652c6;
import p000X.C6CC;
import p000X.L9S;
import p000X.MjN;

/* loaded from: classes9.dex */
public final class EntityEnrichmentPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(EntityEnrichmentPluginPostmailbox.class, "mantleManager", "getMantleManager()Lcom/facebook/mantle/messenger/manager/MessengerMantleManager;"), new C072509z(EntityEnrichmentPluginPostmailbox.class, "mantleVoltronManager", "getMantleVoltronManager()Lcom/facebook/mantle/messenger/voltronmanager/MantleVoltronManager;")};
    public static final C47245Mes Companion = new C47245Mes();
    public static final String DB_FILE_EXTENSION = "db";
    public static final String DB_FILE_NAME = "magical_messenger_entity_lookup";
    public final C0K4 localDbFilePath$delegate;
    public final C273418w mantleManager$delegate;
    public final C273418w mantleVoltronManager$delegate;
    public final MessengerSessionedMCPContext sessionedAppContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityEnrichmentPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.sessionedAppContext = messengerSessionedMCPContext;
        this.localDbFilePath$delegate = AnonymousClass016.A00(C0RG.A0C, new C22377Akd(this, 8));
        this.mantleManager$delegate = AbstractC29061Hl.A02(messengerSessionedMCPContext.fbUserSession, 131871);
        this.mantleVoltronManager$delegate = C273518x.A00(131927);
    }

    @NeverInline
    public final String generateLocalDbFilePath() {
        File file = L9S.A03(L9S.A0C, AbstractC44814L6t.A0F(), C0RG.A00).A01;
        file.mkdirs();
        String path = AnonymousClass001.A0F(file, "magical_messenger_entity_lookup.db").getPath();
        C24750yX.A0C(path);
        return path;
    }

    private final boolean getEnableEntityEnrichment() {
        C6CC c6cc = (C6CC) C272118f.A01(67919);
        C24750yX.A0G(this.sessionedAppContext.fbUserSession, 0);
        if (C6CC.A00(c6cc)) {
            return false;
        }
        return C18N.A1X(C1CO.A08(), 36323766783660660L) || C18N.A1X(C1CO.A08(), 36323766783595123L);
    }

    private final String getLocalDbFilePath() {
        return (String) this.localDbFilePath$delegate.getValue();
    }

    private final C123945sU getMantleManager() {
        return (C123945sU) C273418w.A0D(this.mantleManager$delegate);
    }

    private final MantleVoltronManager getMantleVoltronManager() {
        return (MantleVoltronManager) C273418w.A0D(this.mantleVoltronManager$delegate);
    }

    @Override // com.facebook.messenger.plugins.entityenrichmentplugin.Postmailbox
    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyCreateDbFilePath */
    public String mo113x91e682b1() {
        if (getEnableEntityEnrichment()) {
            return getLocalDbFilePath();
        }
        return null;
    }

    @Override // com.facebook.messenger.plugins.entityenrichmentplugin.Postmailbox
    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyCreateRemoteDbFilePath */
    public String mo114x94e53217() {
        if (getEnableEntityEnrichment()) {
            return ((C54652c6) MjN.A00).A00.A02;
        }
        return null;
    }

    @Override // com.facebook.messenger.plugins.entityenrichmentplugin.Postmailbox
    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyInitializeMantle */
    public void mo115x514bff39() {
        if (getEnableEntityEnrichment()) {
            getMantleManager().A00();
            getMantleVoltronManager().fetchExecuTorchVoltronModule();
        }
    }

    @Override // com.facebook.messenger.plugins.entityenrichmentplugin.Postmailbox
    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyOnTaskFinished */
    public void mo116x15b1f44c(List list, boolean z, List list2, List list3) {
    }
}
