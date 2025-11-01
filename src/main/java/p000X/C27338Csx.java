package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreSubscriptionServiceImpl;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Csx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27338Csx {
    public MDCoreThreadMetadataSubscriptionImpl A00;
    public final EnumC28011By A01;
    public final ThreadKey A02;
    public final MDCoreSubscriptionServiceImpl A03;
    public final Function0 A04;
    public final C4D0 A05;
    public final C0WC A06;

    public C27338Csx(EnumC28011By enumC28011By, ThreadKey threadKey, MDCoreSubscriptionServiceImpl mDCoreSubscriptionServiceImpl, Function0 function0, C4D0 c4d0) {
        AbstractC22360AkL.A1N(enumC28011By, c4d0);
        this.A01 = enumC28011By;
        this.A02 = threadKey;
        this.A03 = mDCoreSubscriptionServiceImpl;
        this.A05 = c4d0;
        this.A04 = function0;
        this.A06 = AbstractC07270Ab.A00(null);
    }
}
