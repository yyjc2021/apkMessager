package p000X;

import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gdn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34695Gdn implements C4G2 {

    /* renamed from: $t */
    public final int f1827$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C34695Gdn(int i, Object obj, Object obj2, Object obj3) {
        this.f1827$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        if (this.f1827$t == 0) {
            if (th != null) {
                C273418w.A06(((C35130Gl5) this.A02).A02).softReport("TopFriendsLoader failure", "for group create", th);
            }
        } else {
            Go0 go0 = (Go0) this.A00;
            C18N.A0I(go0.A01).softReport("TopFriendsLoader failure", "", th);
            C4G2 c4g2 = go0.A00;
            if (c4g2 != null) {
                c4g2.CCM(this.A02, th);
            }
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        ImmutableList immutableListM410of;
        C36061h6 c36061h6 = (C36061h6) obj2;
        if (this.f1827$t == 0) {
            if (c36061h6 == null || c36061h6.equals(C36061h6.A0F)) {
                return;
            }
            EnumC36031h3 enumC36031h3 = (EnumC36031h3) this.A00;
            int iOrdinal = enumC36031h3.ordinal();
            if (iOrdinal == 0) {
                immutableListM410of = c36061h6.A09;
            } else {
                if (iOrdinal != 9) {
                    throw AnonymousClass002.A05(enumC36031h3, "Unsupported friend list type: ", AnonymousClass001.A0k());
                }
                immutableListM410of = c36061h6.A07;
            }
            if (immutableListM410of == null) {
                immutableListM410of = ImmutableList.m410of();
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableListM410of);
            while (c4ggA0e.hasNext()) {
                User userA0Z = C18N.A0Z(c4ggA0e);
                if (!userA0Z.A1s) {
                    builder.add((Object) userA0Z);
                }
            }
            C33767FvO c33767FvO = (C33767FvO) this.A01;
            ImmutableList immutableListA01 = C1C4.A01(builder);
            EVk eVk = c33767FvO.A00;
            if (eVk.getContext() != null) {
                eVk.A0C = immutableListA01;
                EVk.A03(eVk);
                eVk.A03.getViewTreeObserver().addOnPreDrawListener(eVk.A0E);
                return;
            }
            return;
        }
        if (c36061h6 == C36061h6.A0F) {
            C4G2 c4g2 = ((Go0) this.A00).A00;
            if (c4g2 != null) {
                Object obj3 = this.A02;
                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                C33847Fwp c33847Fwp = new C33847Fwp();
                Preconditions.checkNotNull(immutableListM410of2);
                c33847Fwp.A00 = immutableListM410of2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4g2.CCl(obj3, c33847Fwp);
                return;
            }
            return;
        }
        ImmutableList immutableList = c36061h6.A09;
        if (immutableList != null) {
            LinkedList<User> linkedList = new LinkedList(immutableList);
            Go0 go0 = (Go0) this.A00;
            C32906FeW c32906FeW = (C32906FeW) go0.A02.get();
            EnumC32537FOn enumC32537FOn = EnumC32537FOn.A0U;
            C32797Fc5 c32797Fc5 = (C32797Fc5) this.A02;
            boolean z = c32797Fc5.A06;
            ImmutableList.Builder builder2 = ImmutableList.builder();
            for (User user : linkedList) {
                ECF.A0t(user);
                builder2.add((Object) c32906FeW.A00(enumC32537FOn, user, z));
            }
            ImmutableList immutableListBuild = builder2.build();
            C4G2 c4g22 = go0.A00;
            if (c4g22 != null) {
                C33847Fwp c33847Fwp2 = new C33847Fwp();
                Preconditions.checkNotNull(immutableListBuild);
                c33847Fwp2.A00 = immutableListBuild;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4g22.CCl(c32797Fc5, c33847Fwp2);
            }
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        C4G2 c4g2;
        if (this.f1827$t == 0 || (c4g2 = ((Go0) this.A00).A00) == null) {
            return;
        }
        c4g2.CD3(listenableFuture, this.A02);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        C36061h6 c36061h6;
        ImmutableList immutableList;
        if (this.f1827$t != 0 || (c36061h6 = (C36061h6) obj2) == null || c36061h6.equals(C36061h6.A0F)) {
            return;
        }
        EnumC36031h3 enumC36031h3 = (EnumC36031h3) this.A00;
        int iOrdinal = enumC36031h3.ordinal();
        if (iOrdinal == 0) {
            immutableList = c36061h6.A09;
        } else {
            if (iOrdinal != 9) {
                throw AnonymousClass002.A05(enumC36031h3, "Unsupported friend list type: ", AnonymousClass001.A0k());
            }
            immutableList = c36061h6.A07;
        }
        if (immutableList == null) {
            ImmutableList.m410of();
        }
    }
}
