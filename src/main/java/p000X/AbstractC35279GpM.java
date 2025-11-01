package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.GpM */
/* loaded from: classes7.dex */
public abstract class AbstractC35279GpM implements InterfaceC22215Ahs {
    public Context A00;
    public FbUserSession A01;
    public C8L0 A02;
    public C34027G0u A03;
    public HM6 A04;
    public FQZ A05;
    public C4H8 A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public GBA A09;

    @Override // p000X.InterfaceC22215Ahs
    public void AEA() {
        AbstractC35279GpM abstractC35279GpM;
        C8L0 c8l0;
        GIX gix = (GIX) C273418w.A0D(((F36) this).A01);
        C36051h5 c36051h5 = gix.A00;
        if (c36051h5 != null) {
            c36051h5.AEA();
            C34027G0u c34027G0u = gix.A01;
            if (c34027G0u == null || (c8l0 = (abstractC35279GpM = c34027G0u.A01).A02) == null) {
                return;
            }
            c8l0.A0d(abstractC35279GpM, false);
        }
    }

    @Override // p000X.InterfaceC22215Ahs
    public ImmutableList AwK() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22215Ahs
    public void ClA() {
        GBA gba = this.A09;
        if (gba != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(this.A08);
            while (c4ggA0e.hasNext()) {
                User userA0Z = C18N.A0Z(c4ggA0e);
                GJC gjc = new GJC();
                gjc.A03 = userA0Z;
                builder.add((Object) new EYC(gjc));
            }
            this.A07 = gba.A01(this.A01, C1C4.A01(builder));
            C8L0 c8l0 = this.A02;
            if (c8l0 != null) {
                c8l0.A0c(this);
            }
        }
    }

    @Override // p000X.InterfaceC22215Ahs
    public void D0r(C8L0 c8l0) {
        GBA gbaA0u;
        this.A02 = c8l0;
        F36 f36 = (F36) this;
        HRY hry = (HRY) AbstractC29061Hl.A06(AbstractC175878It.A00(f36.A00, "ScrimContactsSuggestionsListItemSource"), 98474);
        if (c8l0 != null) {
            FQZ fqz = this.A05;
            C35281GpO c35281GpO = (C35281GpO) hry;
            C24750yX.A0G(fqz, 0);
            Set set = c35281GpO.A0A;
            if (set.isEmpty()) {
                AbstractC165617oR.A0M(c35281GpO.A01).A03(c35281GpO.A05, C18170lm.A00);
            }
            set.add(fqz);
            ((InterfaceC89804Gu) AbstractC29061Hl.A06(AbstractC175878It.A00(f36.A00, "ScrimContactsSuggestionsListItemSource"), 65714)).A6Q(this.A06);
            Context contextA0b = c8l0.A0b();
            C24750yX.A0G(contextA0b, 0);
            gbaA0u = AbstractC22355AkG.A0H(731).A0u(contextA0b, this.A04);
        } else {
            FQZ fqz2 = this.A05;
            C35281GpO c35281GpO2 = (C35281GpO) hry;
            C24750yX.A0G(fqz2, 0);
            Set set2 = c35281GpO2.A0A;
            set2.remove(fqz2);
            if (set2.isEmpty()) {
                AbstractC165617oR.A0M(c35281GpO2.A01).A02(c35281GpO2.A05);
            }
            ((InterfaceC89804Gu) AbstractC29061Hl.A06(AbstractC175878It.A00(f36.A00, "ScrimContactsSuggestionsListItemSource"), 65714)).Coy(this.A06);
            gbaA0u = null;
        }
        this.A09 = gbaA0u;
    }

    @Override // p000X.InterfaceC22215Ahs
    public void DCM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A03 == null) {
            this.A03 = new C34027G0u(fbUserSession, this);
            ((GIX) C273418w.A0D(((F36) this).A01)).A01 = this.A03;
        }
        GIX gix = (GIX) C273418w.A0D(((F36) this).A01);
        C24750yX.A0G(gix, 1);
        C36051h5 c36051h5A00 = gix.A00;
        if (c36051h5A00 == null) {
            C273418w.A0G(gix.A02);
            c36051h5A00 = C36021h2.A00();
            c36051h5A00.A01 = new C34692Gdk(gix, 11);
            gix.A00 = c36051h5A00;
        }
        c36051h5A00.A0A();
    }
}
