package com.facebook.messenger.plugins.minosregistermekplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.messenger.plugins.minosregistermekplugin.OrcaMinosRegisterMessageEncryptionKeyPluginCallbacks;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class Premailbox {
    public MessengerSessionedMCPContext mAppContext;

    public Premailbox(MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: OrcaMinosRegisterMessageEncryptionKeyPlugin_MinosRegisterMessageEncryptionKeyJNI */
    private boolean m178x74784776(String str, String str2, String str3, Number number, String str4, String str5, String str6, List list, List list2, List list3, Number number2, boolean z, long j, OrcaMinosRegisterMessageEncryptionKeyPluginCallbacks.MinosRegisterMessageEncryptionKeyCallback minosRegisterMessageEncryptionKeyCallback) {
        return mo177xef7645af(str, str2, str3, number, str4, str5, str6, list, list2, list3, number2, z, j, minosRegisterMessageEncryptionKeyCallback);
    }

    /* renamed from: OrcaMinosRegisterMessageEncryptionKeyPluginPremailboxExtensionsDestroy */
    public abstract void mo176x28a7c355();

    /* renamed from: OrcaMinosRegisterMessageEncryptionKeyPlugin_MinosRegisterMessageEncryptionKey */
    public abstract boolean mo177xef7645af(String str, String str2, String str3, Number number, String str4, String str5, String str6, List list, List list2, List list3, Number number2, boolean z, long j, OrcaMinosRegisterMessageEncryptionKeyPluginCallbacks.MinosRegisterMessageEncryptionKeyCallback minosRegisterMessageEncryptionKeyCallback);
}
