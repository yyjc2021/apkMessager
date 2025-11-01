package p000X;

import com.facebook.privacy.acs.falco.FalcoACSProvider;

/* loaded from: classes9.dex */
public interface OZL {
    public static final C275219w A01 = AbstractC93734aB.A0R(FalcoACSProvider.TAG, "TEXT NOT NULL");
    public static final C275219w A00 = AbstractC93734aB.A0R("node_id", "INTEGER NOT NULL REFERENCES edges(_id) ON DELETE CASCADE");
}
