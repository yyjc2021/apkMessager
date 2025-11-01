package com.facebook.privacy.e2ee;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18O;
import p000X.C21500rl;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class KeyPairVersion extends C0JW {
    public static final Companion Companion = new Companion();
    public static final long UINT32MAX = 4294967295L;
    public final long versionNumber;

    public KeyPairVersion(long j) {
        this.versionNumber = j;
        C21500rl c21500rl = new C21500rl(0L, UINT32MAX);
        if (c21500rl.A00 > j || j > c21500rl.A01) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0W("Invalid keyPairVersion: ", j));
        }
    }

    public static /* synthetic */ KeyPairVersion copy$default(KeyPairVersion keyPairVersion, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = keyPairVersion.versionNumber;
        }
        return new KeyPairVersion(j);
    }

    public static final KeyPairVersion decodeFromString(String str) {
        return Companion.decodeFromString(str);
    }

    public final long component1() {
        return this.versionNumber;
    }

    public final KeyPairVersion copy(long j) {
        return new KeyPairVersion(j);
    }

    public final String encodeToString() {
        return String.valueOf(this.versionNumber);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KeyPairVersion) && this.versionNumber == ((KeyPairVersion) obj).versionNumber);
    }

    public final long getVersionNumber() {
        return this.versionNumber;
    }

    public int hashCode() {
        return C18O.A00(this.versionNumber);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("KeyPairVersion{keyPairVersion=", '}', this.versionNumber);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final KeyPairVersion decodeFromString(String str) {
            C24750yX.A0G(str, 0);
            return new KeyPairVersion(Long.parseLong(str));
        }

        public Companion() {
        }
    }
}
