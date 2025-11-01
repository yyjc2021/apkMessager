package p000X;

import java.io.Serializable;
import java.security.MessageDigest;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O3B implements OSO, Serializable {
    public MessageDigest zza;
    public int zzb;
    public boolean zzc;
    public String zzd;

    public O3B() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final String toString() {
        return this.zzd;
    }
}
