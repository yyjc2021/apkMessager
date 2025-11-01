package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.MarketplaceMetaAITrustNewMessagesEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.AfterTextChangedEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZ9 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final EBO A02;

    public DZ9(EBO ebo) {
        Preconditions.checkNotNull(ebo);
        this.A02 = ebo;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class, AfterTextChangedEvent.class, MarketplaceMetaAITrustNewMessagesEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MarketplaceMetaAIPillPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0096  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C72W c72w;
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C74F) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C74F c74f = (C74F) obj;
                C72W c72w2 = (C72W) InterfaceC1518978u.A00(interfaceC1518978u, C72W.class);
                boolean zA1Y = C18O.A1Y(c74f.A02, C24750yX.A0V(c74f, c72w2));
                String str = c74f.A0E;
                String str2 = c74f.A0F;
                String str3 = c74f.A0D;
                String str4 = c74f.A0C;
                boolean zA1X = AbstractC22359AkK.A1X(c74f.A05);
                boolean zA1X2 = AbstractC22359AkK.A1X(c74f.A04);
                boolean zA1X3 = AbstractC22359AkK.A1X(c74f.A03);
                boolean zA1X4 = AbstractC22359AkK.A1X(c74f.A07);
                boolean zA1X5 = AbstractC22359AkK.A1X(c74f.A06);
                boolean zA1X6 = AbstractC22359AkK.A1X(c74f.A08);
                int i = c74f.A00;
                Long l = c74f.A0A;
                Long l2 = c74f.A0B;
                boolean zA1X7 = AbstractC22359AkK.A1X(c74f.A01);
                Integer num = c74f.A09;
                List list = c74f.A0G;
                boolean z = c72w2.A0A;
                boolean z2 = c72w2.A0B;
                boolean z3 = c72w2.A0G;
                C24750yX.A0G(list, 19);
                c72w = new C72W(num, l, l2, str, str2, str3, str4, list, i, z, z2, zA1Y, zA1X3, zA1X, zA1X2, zA1X4, zA1X5, zA1X6, z3, zA1X7);
            } else if (composerEvent instanceof AfterTextChangedEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                EBO ebo = this.A02;
                C72W c72w3 = (C72W) InterfaceC1518978u.A00(interfaceC1518978u, C72W.class);
                C24750yX.A0I(ebo, c72w3);
                boolean zA1T = C18O.A1T(EBO.A00(ebo));
                boolean z4 = c72w3.A0A;
                boolean z5 = c72w3.A0C;
                String str5 = c72w3.A06;
                String str6 = c72w3.A07;
                String str7 = c72w3.A05;
                String str8 = c72w3.A04;
                int i2 = c72w3.A00;
                boolean z6 = c72w3.A0D;
                boolean z7 = c72w3.A0F;
                boolean z8 = c72w3.A0E;
                boolean z9 = c72w3.A0I;
                boolean z10 = c72w3.A0H;
                boolean z11 = c72w3.A0J;
                Long l3 = c72w3.A02;
                Long l4 = c72w3.A03;
                boolean z12 = c72w3.A0G;
                boolean z13 = c72w3.A09;
                Integer num2 = c72w3.A01;
                List list2 = c72w3.A08;
                C24750yX.A0G(list2, 19);
                c72w = new C72W(num2, l3, l4, str5, str6, str7, str8, list2, i2, zA1T, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13);
            } else {
                if (!(composerEvent instanceof MarketplaceMetaAITrustNewMessagesEvent)) {
                    return;
                }
                if (!this.A01) {
                    this.A01 = true;
                }
                MarketplaceMetaAITrustNewMessagesEvent marketplaceMetaAITrustNewMessagesEvent = (MarketplaceMetaAITrustNewMessagesEvent) composerEvent;
                C72W c72w4 = (C72W) InterfaceC1518978u.A00(interfaceC1518978u, C72W.class);
                boolean zA0V = C24750yX.A0V(marketplaceMetaAITrustNewMessagesEvent, c72w4);
                List list3 = marketplaceMetaAITrustNewMessagesEvent.A00;
                if (list3.isEmpty()) {
                    return;
                }
                int iA00 = AbstractC26590CgF.A00(c72w4.A02, list3);
                long jA07 = AnonymousClass001.A07(AbstractC12100Xa.A0W(list3));
                int i3 = c72w4.A00 + iA00;
                Long lValueOf = Long.valueOf(jA07);
                boolean z14 = c72w4.A0A;
                boolean z15 = c72w4.A0B;
                boolean z16 = c72w4.A0C;
                String str9 = c72w4.A06;
                String str10 = c72w4.A07;
                String str11 = c72w4.A05;
                String str12 = c72w4.A04;
                boolean z17 = c72w4.A0D;
                boolean z18 = c72w4.A0F;
                boolean z19 = c72w4.A0E;
                boolean z20 = c72w4.A0I;
                boolean z21 = c72w4.A0H;
                boolean z22 = c72w4.A0J;
                Long l5 = c72w4.A03;
                boolean z23 = c72w4.A09;
                Integer num3 = c72w4.A01;
                List list4 = c72w4.A08;
                C24750yX.A0G(list4, 19);
                c72w = new C72W(num3, lValueOf, l5, str9, str10, str11, str12, list4, i3, z14, z15, z16, z17, z18, z19, z20, z21, z22, zA0V, z23);
            }
        }
        interfaceC1518978u.Cvj(c72w);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
