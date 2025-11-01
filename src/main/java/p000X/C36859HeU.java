package p000X;

import android.content.Context;
import android.os.Handler;
import android.widget.FrameLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HeU */
/* loaded from: classes8.dex */
public final class C36859HeU {
    public FrameLayout A00;
    public final Context A01;
    public final Handler A02 = AnonymousClass001.A09();
    public final InterfaceC44077Kqi A03;
    public final InterfaceC44385Kvo A04;
    public final InterfaceC44388Kvr A05;

    public C36859HeU(Context context, InterfaceC44077Kqi interfaceC44077Kqi, InterfaceC44385Kvo interfaceC44385Kvo, InterfaceC44388Kvr interfaceC44388Kvr) {
        this.A01 = context;
        this.A05 = interfaceC44388Kvr;
        this.A04 = interfaceC44385Kvo;
        this.A03 = interfaceC44077Kqi;
    }

    @NeverInline
    public final void A00(FrameLayout frameLayout, boolean z, boolean z2) {
        C24750yX.A0G(frameLayout, 0);
        this.A02.post(new KXJ(frameLayout, this, z, z2));
    }
}
