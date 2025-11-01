package p000X;

import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SSO extends AbstractRunnableC59741Twc {
    public static final String __redex_internal_original_name = "zzan";
    public final /* synthetic */ AnonymousClass415 A00;
    public final /* synthetic */ C3H2 A01;
    public final /* synthetic */ C60602ow A02;
    public final /* synthetic */ Collection A03;
    public final /* synthetic */ Collection A04;

    public SSO(AnonymousClass415 anonymousClass415, AnonymousClass415 anonymousClass4152, C3H2 c3h2, C60602ow c60602ow, Collection collection, Collection collection2) {
        this.A02 = c60602ow;
        this.A03 = collection;
        this.A04 = collection2;
        this.A01 = c3h2;
        this.A00 = anonymousClass4152;
        super.A00 = anonymousClass415;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
