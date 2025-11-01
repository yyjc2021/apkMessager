package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import java.util.Set;

/* renamed from: X.GpN */
/* loaded from: classes7.dex */
public abstract class AbstractC35280GpN implements InterfaceC22215Ahs {
    public FbUserSession A00;
    public HM6 A01;
    public FQZ A02;
    public C4H8 A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public String A06;
    public Map A07;
    public C8L0 A08;
    public GBA A09;
    public boolean A0A;

    public static final void A00(AbstractC35280GpN abstractC35280GpN) {
        C4GG c4ggA0e = C18N.A0e(abstractC35280GpN.A05);
        boolean z = false;
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            Map map = abstractC35280GpN.A07;
            if (map.containsKey(next)) {
                Object obj = map.get(next);
                C24750yX.A0F(obj);
                if (AnonymousClass001.A1U(obj)) {
                    z = true;
                }
            }
        }
        if (abstractC35280GpN.A0A != z) {
            abstractC35280GpN.A0A = z;
            C8L0 c8l0 = abstractC35280GpN.A08;
            if (c8l0 != null) {
                c8l0.A0d(abstractC35280GpN, z);
            }
        }
    }

    @Override // p000X.InterfaceC22215Ahs
    public void AEA() {
        C4GG c4ggA0e = C18N.A0e(this.A05);
        while (c4ggA0e.hasNext()) {
            GJ4 gj4 = (GJ4) c4ggA0e.next();
            AbstractC22356AkH.A1W(gj4.A06);
            GJ4.A01(gj4, false);
        }
    }

    @Override // p000X.InterfaceC22215Ahs
    public ImmutableList AwK() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22215Ahs
    public void ClA() {
        if (this.A09 != null) {
            C78343kV.A03.A05("ScrimContactsSearchListItemSource", "rebuildListItems from loaded data", C18N.A1Z());
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(this.A05);
            while (c4ggA0e.hasNext()) {
                GJ4 gj4 = (GJ4) c4ggA0e.next();
                GBA gba = this.A09;
                C24750yX.A0F(gba);
                builderA0x.addAll(gba.A01(this.A00, gj4.A05));
            }
            this.A04 = builderA0x.build();
            C8L0 c8l0 = this.A08;
            if (c8l0 != null) {
                c8l0.A0c(this);
            }
        }
    }

    @Override // p000X.InterfaceC22215Ahs
    public void D0r(C8L0 c8l0) {
        GBA gbaA0u;
        this.A08 = c8l0;
        F37 f37 = (F37) this;
        InterfaceC89804Gu interfaceC89804Gu = (InterfaceC89804Gu) C273418w.A0D(f37.A04);
        C4H8 c4h8 = this.A03;
        if (c8l0 != null) {
            interfaceC89804Gu.A6Q(c4h8);
            HRY hry = (HRY) C273418w.A0D(f37.A02);
            FQZ fqz = this.A02;
            C35281GpO c35281GpO = (C35281GpO) hry;
            C24750yX.A0G(fqz, 0);
            Set set = c35281GpO.A0A;
            if (set.isEmpty()) {
                AbstractC165617oR.A0M(c35281GpO.A01).A03(c35281GpO.A05, C18170lm.A00);
            }
            set.add(fqz);
            Context contextA0b = c8l0.A0b();
            C24750yX.A0G(contextA0b, 0);
            gbaA0u = ((HTL) C273318u.A05(f37.A00, 731)).A0u(contextA0b, ((AbstractC35280GpN) f37).A01);
        } else {
            interfaceC89804Gu.Coy(c4h8);
            HRY hry2 = (HRY) C273418w.A0D(f37.A02);
            FQZ fqz2 = this.A02;
            C35281GpO c35281GpO2 = (C35281GpO) hry2;
            C24750yX.A0G(fqz2, 0);
            Set set2 = c35281GpO2.A0A;
            set2.remove(fqz2);
            if (set2.isEmpty()) {
                AbstractC165617oR.A0M(c35281GpO2.A01).A02(c35281GpO2.A05);
            }
            gbaA0u = null;
        }
        this.A09 = gbaA0u;
    }

    @Override // p000X.InterfaceC22215Ahs
    public void DCM(FbUserSession fbUserSession) {
    }
}
