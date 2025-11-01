package com.facebook.msys.mca;

import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mcs.DasmConfigCreator;
import com.facebook.simplejni.NativeHolder;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class MessageSyncServiceConfig {
    public final NativeHolder mNativeHolder;

    public static native NativeHolder initNativeHolder(String str, String str2, AccountSession accountSession, SlimMailbox slimMailbox, DatabaseConfig databaseConfig, NetworkSession networkSession, DasmConfigCreator dasmConfigCreator, MailboxMessengerMediaSendManagerConfig mailboxMessengerMediaSendManagerConfig, String str3, List list, int i, int i2, boolean z, int i3, boolean z2, long j, boolean z3, long j2, int i4, boolean z4, long j3, int i5, boolean z5);
}
