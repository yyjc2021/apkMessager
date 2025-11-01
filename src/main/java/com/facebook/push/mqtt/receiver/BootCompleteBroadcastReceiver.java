package com.facebook.push.mqtt.receiver;

import p000X.C63012tB;
import p000X.EDG;
import p000X.InterfaceC09450Kv;

/* loaded from: classes7.dex */
public class BootCompleteBroadcastReceiver extends C63012tB {
    public static final InterfaceC09450Kv A00 = new EDG();

    /* JADX WARN: Illegal instructions before constructor call */
    public BootCompleteBroadcastReceiver() {
        InterfaceC09450Kv interfaceC09450Kv = A00;
        super(interfaceC09450Kv, interfaceC09450Kv, "android.intent.action.BOOT_COMPLETED", "android.intent.action.MY_PACKAGE_REPLACED");
    }
}
