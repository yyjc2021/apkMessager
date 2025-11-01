package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.profilo.provider.qpl.QplEventsProvider;

/* loaded from: classes11.dex */
public interface UBL {
    public static final C275219w A09 = AbstractC93734aB.A0R("_id", "INTEGER PRIMARY KEY");
    public static final C275219w A00 = AbstractC93734aB.A0R("confirmed_model", "INTEGER NOT NULL");
    public static final C275219w A03 = AbstractC93734aB.A0R("optimistic_model", "INTEGER NOT NULL");
    public static final C275219w A02 = AbstractC93734aB.A0R("model_type", "BLOB NOT NULL");
    public static final C275219w A04 = AbstractC93734aB.A0R("session_id", "TEXT NOT NULL");
    public static final C275219w A07 = AbstractC93734aB.A0R("user_id", "TEXT NOT NULL");
    public static final C275219w A01 = AbstractC93734aB.A0R("flags", "INTEGER");
    public static final C275219w A08 = AbstractC93734aB.A0R(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, "INTEGER NOT NULL");
    public static final C275219w A05 = AbstractC93734aB.A0R("sort_key", "TEXT NOT NULL");
    public static final C275219w A06 = AbstractC93734aB.A0R(QplEventsProvider.TAG_IDENTIFIER, "TEXT");
}
