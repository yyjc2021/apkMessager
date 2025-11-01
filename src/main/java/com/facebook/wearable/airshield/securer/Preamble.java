package com.facebook.wearable.airshield.securer;

import com.facebook.jni.HybridData;
import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.datax.Connection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C53235Q8i;
import p000X.Q92;
import p000X.QTD;

/* loaded from: classes10.dex */
public final class Preamble {
    public static final C53235Q8i Companion = new C53235Q8i();
    public Connection connection;
    public final Object connectionLock;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public Preamble(HybridData hybridData) {
        this.connectionLock = AnonymousClass001.A0S();
        this.mHybridData = hybridData == null ? initHybrid() : hybridData;
    }

    private final native void acceptAuthenticationNative(byte[] bArr, boolean z);

    private final native boolean asMainNative();

    private final native long connectionNative();

    private final Connection createConnection() {
        Q92 q92 = Connection.Companion;
        return new Connection(connectionNative());
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    private final native boolean isEncryptedNative();

    private final native void rejectAuthenticationNative(int i);

    private final native byte[] rxChallengeNative();

    private final native int streamIdNative();

    private final native byte[] txChallengeNative();

    public final void acceptAuthentication(byte[] bArr, boolean z) {
        C24750yX.A0G(bArr, 0);
        acceptAuthenticationNative(bArr, z);
    }

    public final boolean getAsMain() {
        return asMainNative();
    }

    public final Connection getConnection() {
        Connection connectionCreateConnection;
        synchronized (this.connectionLock) {
            connectionCreateConnection = this.connection;
            if (connectionCreateConnection == null) {
                connectionCreateConnection = createConnection();
                this.connection = connectionCreateConnection;
            }
        }
        return connectionCreateConnection;
    }

    public final Hash getRxChallenge() {
        QTD qtd = Hash.Companion;
        return QTD.A00(rxChallengeNative());
    }

    public final int getStreamId() {
        return streamIdNative();
    }

    public final Hash getTxChallenge() {
        QTD qtd = Hash.Companion;
        return QTD.A00(txChallengeNative());
    }

    public final boolean isEncrypted() {
        return isEncryptedNative();
    }

    public final void rejectAuthentication(int i) {
        rejectAuthenticationNative(i);
    }

    public /* synthetic */ Preamble(HybridData hybridData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : hybridData);
    }
}
