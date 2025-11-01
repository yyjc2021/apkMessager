package p000X;

import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.2Oq */
/* loaded from: classes2.dex */
public final class C51262Oq {
    public volatile int A00;
    public volatile long A01;
    public volatile long A02;
    public volatile UserKey A06;
    public volatile boolean A08;
    public volatile boolean A09;
    public volatile TriState A05 = TriState.UNSET;
    public volatile long A03 = -1;
    public volatile long A04 = -1;
    public volatile ImmutableMap A07 = RegularImmutableMap.A03;

    public synchronized void A00(ThreadKey threadKey, C7TK c7tk) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.putAll(AnonymousClass272.A01(new C65662yC(threadKey, this, 1), this.A07));
        if (c7tk != null) {
            builderA0O.put(threadKey, c7tk);
        }
        this.A07 = builderA0O.build();
    }
}
