package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashSet;

/* renamed from: X.4nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101134nr {
    public LinkedHashSet A00 = null;
    public boolean A01;
    public boolean A02;
    public final C101094nn A03;

    public C101134nr(C101094nn c101094nn) {
        this.A03 = c101094nn;
    }

    public void A00(ThreadKey threadKey) {
        this.A03.A01();
        LinkedHashSet linkedHashSet = this.A00;
        if (linkedHashSet != null) {
            linkedHashSet.remove(threadKey);
        }
    }
}
