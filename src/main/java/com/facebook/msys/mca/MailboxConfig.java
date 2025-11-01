package com.facebook.msys.mca;

import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mcs.DasmConfigCreator;
import com.facebook.simplejni.NativeHolder;
import java.util.List;
import p000X.C1TH;

/* loaded from: classes2.dex */
public class MailboxConfig {
    public static final MailboxConfig $redex_init_class = null;
    public final NativeHolder mNativeHolder;

    static {
        C1TH.A00();
    }

    public MailboxConfig(SlimMailbox slimMailbox, AccountSession accountSession, NetworkSession networkSession, String str, String str2, String str3, int i, boolean z, int i2, int i3, boolean z2, long j, boolean z3, long j2, int i4, boolean z4, long j3, int i5, int i6, boolean z5, int i7, boolean z6, DasmConfigCreator dasmConfigCreator, List list, List list2, SyncChannelOverrideCallback syncChannelOverrideCallback, boolean z7, int i8, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, DatabaseConfig databaseConfig, MailboxMessengerMediaSendManagerConfig mailboxMessengerMediaSendManagerConfig, int i9, String str4) {
        this.mNativeHolder = initNativeHolder(slimMailbox, accountSession, networkSession, str, str2, str3, 0, false, 2, 0, false, 500L, true, 500L, 0, false, 500L, 2, 0, false, i7, z6, dasmConfigCreator, list, list2, null, false, i8, false, z9, false, false, z12, z13, z14, false, z16, z17, databaseConfig, mailboxMessengerMediaSendManagerConfig, -1, str4);
    }

    private native NativeHolder initNativeHolder(SlimMailbox slimMailbox, AccountSession accountSession, NetworkSession networkSession, String str, String str2, String str3, int i, boolean z, int i2, int i3, boolean z2, long j, boolean z3, long j2, int i4, boolean z4, long j3, int i5, int i6, boolean z5, int i7, boolean z6, DasmConfigCreator dasmConfigCreator, List list, List list2, SyncChannelOverrideCallback syncChannelOverrideCallback, boolean z7, int i8, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, DatabaseConfig databaseConfig, MailboxMessengerMediaSendManagerConfig mailboxMessengerMediaSendManagerConfig, int i9, String str4);
}
