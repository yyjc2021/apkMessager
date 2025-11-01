package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.player.RichVideoPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6IB */
/* loaded from: classes4.dex */
public final class C6IB {
    public InterfaceC90164Io A00;
    public C6IC A01;
    public final FbUserSession A02;
    public final C1CI A03;
    public final C186218pd A04;
    public final C186218pd A05;
    public final C186198pb A06;
    public final C186198pb A07;
    public final C186198pb A08;
    public final C186198pb A09;
    public final C186198pb A0A;
    public final C186198pb A0B;
    public final C186198pb A0C;
    public final C186198pb A0D;
    public final C186198pb A0E;
    public final C186198pb A0F;
    public final C186198pb A0G;
    public final C186198pb A0H;
    public final C186198pb A0I;
    public final C186198pb A0J;
    public final C186198pb A0K;
    public final C186198pb A0L;
    public final C186208pc A0M;
    public final WeakReference A0N;
    public final List A0O;

    /* JADX WARN: Type inference failed for: r0v10, types: [X.8pd] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.8pd] */
    public C6IB(FbUserSession fbUserSession, C1CI c1ci, RichVideoPlayer richVideoPlayer) {
        final int i = 1;
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c1ci, 3);
        this.A02 = fbUserSession;
        this.A03 = c1ci;
        this.A06 = new C186198pb(this, 15);
        this.A07 = new C186198pb(this, 16);
        this.A08 = new C186198pb(this, 17);
        this.A09 = new C186198pb(this, 18);
        this.A0A = new C186198pb(this, 19);
        this.A0B = new C186198pb(this, 20);
        this.A0M = new C186208pc(fbUserSession, this);
        this.A0C = new C186198pb(this, 21);
        final int i2 = 0;
        this.A04 = new AbstractC197819Vd(this, i2) { // from class: X.8pd

            /* renamed from: $t */
            public final int f401$t;
            public final Object A00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
                this.f401$t = i2;
                this.A00 = this;
            }

            @Override // p000X.HVH
            public Class A05() {
                return this.f401$t != 0 ? C6IM.class : C6IL.class;
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
                if (this.f401$t != 0) {
                    throw AnonymousClass001.A0R("shouldDisableIndicator");
                }
                if (((C6IB) this.A00).A0N.get() != null) {
                    List list = RichVideoPlayer.A0o;
                }
            }
        };
        this.A05 = new AbstractC197819Vd(this, i) { // from class: X.8pd

            /* renamed from: $t */
            public final int f401$t;
            public final Object A00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
                this.f401$t = i;
                this.A00 = this;
            }

            @Override // p000X.HVH
            public Class A05() {
                return this.f401$t != 0 ? C6IM.class : C6IL.class;
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
                if (this.f401$t != 0) {
                    throw AnonymousClass001.A0R("shouldDisableIndicator");
                }
                if (((C6IB) this.A00).A0N.get() != null) {
                    List list = RichVideoPlayer.A0o;
                }
            }
        };
        this.A0E = new C186198pb(this, 23);
        this.A0F = new C186198pb(this, 26);
        this.A0G = new C186198pb(this, 27);
        this.A0J = new C186198pb(this, 28);
        this.A0H = new C186198pb(this, 25);
        this.A0K = new C186198pb(this, 29);
        this.A0D = new C186198pb(this, 22);
        this.A0L = new C186198pb(this, 30);
        this.A0I = new C186198pb(this, 24);
        this.A0N = new WeakReference(richVideoPlayer);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.A06);
        arrayList.add(this.A07);
        arrayList.add(this.A08);
        arrayList.add(this.A09);
        arrayList.add(this.A0A);
        arrayList.add(this.A0B);
        arrayList.add(this.A0M);
        arrayList.add(this.A0C);
        arrayList.add(this.A04);
        arrayList.add(this.A05);
        arrayList.add(this.A0E);
        arrayList.add(this.A0F);
        arrayList.add(this.A0G);
        arrayList.add(this.A0J);
        arrayList.add(this.A0H);
        arrayList.add(this.A0K);
        arrayList.add(this.A0D);
        arrayList.add(this.A0I);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.A0L);
        arrayList.addAll(arrayList2);
        this.A0O = arrayList;
    }
}
