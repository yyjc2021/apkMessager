package com.facebook.privacy.e2ee.backupregister;

import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.MHF;

/* loaded from: classes11.dex */
public final class RegisterBackupKeypairInput extends RegisterBackupSecretInput {
    public final KeyPairVersion keyPairVersion;
    public final MHF pkeVersion;

    public final KeyPairVersion getKeyPairVersion() {
        return this.keyPairVersion;
    }

    public final MHF getPkeVersion() {
        return this.pkeVersion;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegisterBackupKeypairInput(String str, String str2, String str3) {
        this(str, str2, str3, (byte) 0, (String) null);
        C24750yX.A0J(str2, str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegisterBackupKeypairInput(String str, String str2, String str3, byte b) {
        this(str, str2, str3, b, (String) null);
        C24750yX.A0J(str2, str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegisterBackupKeypairInput(String str, String str2, String str3, String str4) {
        this(str, str2, str3, (byte) 0, str4);
        C24750yX.A0J(str2, str3);
    }

    public /* synthetic */ RegisterBackupKeypairInput(String str, String str2, String str3, MHF mhf, byte b, String str4, KeyPairVersion keyPairVersion, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, mhf, b, str4, (i & 64) != 0 ? null : keyPairVersion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterBackupKeypairInput(String str, String str2, String str3, MHF mhf, byte b) {
        super(str, str2, str3, b, null);
        AbstractC93764aE.A0k(2, str2, str3, mhf);
        this.pkeVersion = mhf;
        this.keyPairVersion = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterBackupKeypairInput(String str, String str2, String str3, MHF mhf, byte b, String str4, KeyPairVersion keyPairVersion) {
        super(str, str2, str3, b, str4);
        AbstractC93764aE.A0k(2, str2, str3, mhf);
        this.pkeVersion = mhf;
        this.keyPairVersion = keyPairVersion;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegisterBackupKeypairInput(String str, String str2, String str3, byte b, String str4) {
        this(str, str2, str3, MHF.A03, b, str4, (KeyPairVersion) null);
        C24750yX.A0J(str2, str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegisterBackupKeypairInput(String str, String str2, String str3, MHF mhf, byte b, String str4) {
        this(str, str2, str3, mhf, b, str4, (KeyPairVersion) null);
        AbstractC93764aE.A0k(2, str2, str3, mhf);
    }

    public /* synthetic */ RegisterBackupKeypairInput(String str, String str2, String str3, byte b, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? (byte) 0 : b, (i & 16) != 0 ? null : str4);
    }
}
