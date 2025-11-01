package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKO {
    public final C273418w A00;
    public final ThreadSummary A01;
    public final InterfaceC36423HSd A02;
    public final InterfaceC162297iV A03;
    public final E7D A04;
    public final ThreadKey A05;
    public final C30417EMf A06;
    public final EMC A07;

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GKO(E7D e7d, ThreadSummary threadSummary, InterfaceC36423HSd interfaceC36423HSd, C30417EMf c30417EMf) throws Resources.NotFoundException {
        InterfaceC162297iV interfaceC162297iVA00;
        this.A06 = c30417EMf;
        this.A01 = threadSummary;
        this.A02 = interfaceC36423HSd;
        this.A04 = e7d;
        this.A00 = ECG.A0H();
        EMC emc = c30417EMf.A04;
        this.A07 = emc;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        this.A05 = threadKeyA0b;
        if (!threadSummary.A2L) {
            if (threadKeyA0b.A1A()) {
                C273418w.A0G(this.A00);
            } else if (threadKeyA0b.A1B()) {
                boolean zA1F = threadKeyA0b.A1F();
                if (threadKeyA0b.A15() || threadKeyA0b.A1E()) {
                    C273418w.A0G(emc.A0F);
                    GIG gig = (GIG) C273418w.A0D(emc.A0D);
                    C273418w.A0G(gig.A01);
                    interfaceC162297iVA00 = EML.A00(GIG.A00(gig), C0RG.A01, true);
                } else {
                    GIG gig2 = (GIG) C273418w.A0D(emc.A0D);
                    if (zA1F) {
                        Integer num = C0RG.A01;
                        C273418w.A0G(gig2.A01);
                        interfaceC162297iVA00 = EML.A00(GIG.A00(gig2), num, true);
                    } else {
                        interfaceC162297iVA00 = null;
                    }
                }
            }
            if (C2TH.A06(threadSummary)) {
                String str = threadSummary.A20;
                if (str == null) {
                }
                if (AbstractC22359AkK.A1Y(threadSummary.A1M)) {
                }
            }
        } else if (!C2TH.A06(threadSummary) || C2TH.A09(threadSummary)) {
            String str2 = threadSummary.A20;
            String strA0Z = str2 == null ? AbstractC10760Rg.A0Z(" \u2022 ", str2) : "";
            if (AbstractC22359AkK.A1Y(threadSummary.A1M)) {
                interfaceC162297iVA00 = AnonymousClass570.A00(AbstractC10760Rg.A0Z(threadSummary.A1k, strA0Z));
            } else {
                interfaceC162297iVA00 = AnonymousClass570.A00(threadSummary.A1k);
                Drawable drawableA00 = EMC.A00(emc);
                EnumC45451zD enumC45451zD = EnumC45451zD.A09;
                int iA00 = enumC45451zD.A00();
                int iA002 = enumC45451zD.A00();
                AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(strA0Z);
                if (interfaceC162297iVA00 != null) {
                    C109975Do c109975Do = new C109975Do();
                    ((AbstractC158707cQ) c109975Do).A00 = interfaceC162297iVA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c109975Do.A04 = drawableA00;
                    c109975Do.A02 = iA00;
                    c109975Do.A03 = iA002;
                    c109975Do.A01 = 20.0f;
                    c109975Do.A00 = 20.0f;
                    c109975Do.A05 = anonymousClass571A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC162297iVA00 = c109975Do;
                }
            }
        } else {
            interfaceC162297iVA00 = EMC.A01(threadSummary, emc);
        }
        this.A03 = interfaceC162297iVA00;
    }

    public C1083656w A00() {
        C30417EMf c30417EMf = this.A06;
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A05(c30417EMf.A05);
        ThreadSummary threadSummary = this.A01;
        ThreadKey threadKey = threadSummary.A0i;
        c1083656wA0c.A00 = threadKey.A0w();
        c1083656wA0c.A03 = this.A04;
        c1083656wA0c.A03(this.A07.A0B(threadSummary));
        if (this.A02 == EL0.A0F && (ThreadKey.A0a(threadKey) || C2TH.A04(threadSummary))) {
            return c1083656wA0c;
        }
        c1083656wA0c.A02 = this.A03;
        return c1083656wA0c;
    }

    public GKO(ThreadSummary threadSummary, InterfaceC36423HSd interfaceC36423HSd, InterfaceC36301HNc interfaceC36301HNc, C30417EMf c30417EMf, UserKey userKey, HashMap map) {
        E7D e7dA0Z;
        Integer num;
        EnumC51172Oe enumC51172OeA05;
        AbstractC93764aE.A0k(1, c30417EMf, interfaceC36423HSd, userKey);
        EMC emc = c30417EMf.A04;
        C24750yX.A0G(emc, 0);
        MontageBucketPreview montageBucketPreview = (MontageBucketPreview) map.get(userKey);
        if (montageBucketPreview != null) {
            long j = montageBucketPreview.A03.A00;
            if (((C2P2) C273418w.A0D(emc.A09)).A00(montageBucketPreview)) {
                if (montageBucketPreview.A0B) {
                    num = C0RG.A01;
                } else {
                    num = C0RG.A0C;
                }
            } else {
                num = C0RG.A00;
            }
            C24750yX.A0G(num, 1);
            EMC.A08(emc);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36313403027365016L);
            C36571hz c36571hz = (C36571hz) C273418w.A0D(emc.A0F);
            if (zA1X) {
                C51282Os c51282Os = (C51282Os) C273418w.A0D(emc.A0G);
                boolean z = !emc.A00;
                EMC.A08(emc);
                enumC51172OeA05 = c51282Os.A05(userKey, C18N.A08(C1CO.A08(), 36594878004267531L), z, true);
            } else {
                enumC51172OeA05 = ((C51282Os) c36571hz.A0B.get()).A05(userKey, 0, false, true);
            }
            C51332Ox c51332OxA0M = c36571hz.A0M(userKey, enumC51172OeA05, num);
            C24750yX.A0F(c51332OxA0M);
            e7dA0Z = new C5CZ(EMC.A05(emc, AbstractC53282Ze.A06, c51332OxA0M), new Gv6(interfaceC36301HNc, j));
        } else {
            e7dA0Z = ECI.A0Z(threadSummary, emc);
        }
        this(e7dA0Z, threadSummary, interfaceC36423HSd, c30417EMf);
    }
}
