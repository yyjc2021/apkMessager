package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectManifest;
import com.google.common.collect.ImmutableMap;
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class R3N implements InterfaceC55903Rs5 {
    public Context A00;
    public FbUserSession A01;
    public EffectManifest A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C52447PnX A0A;
    public C41694Jlv A0B;
    public K4H A0C;
    public C53385QEw A0D;
    public C53386QEx A0E;
    public C40761JRg A0F;
    public C174978Eu A0G;
    public C43961wV A0H;
    public ImmutableMap A0I;
    public ImmutableMap A0J;
    public Integer A0K;
    public String A0L;
    public String A0M;
    public boolean A0N;

    public static QXL A00(R3N r3n) {
        return (QXL) r3n.A05.A00.get();
    }

    @Override // p000X.InterfaceC55903Rs5
    public void BSS() {
        Integer num = this.A0K;
        if (num == C0RG.A01 || num == C0RG.A0C) {
            C41694Jlv c41694Jlv = this.A0B;
            c41694Jlv.A06 = false;
            c41694Jlv.A03.A03();
            this.A0K = C0RG.A0C;
        }
    }

    @Override // p000X.InterfaceC55903Rs5
    public void D6j(PfZ pfZ, List list) {
        Integer num;
        C24750yX.A0G(pfZ, 0);
        if (pfZ == PfZ.FindFace) {
            C41694Jlv c41694Jlv = this.A0B;
            c41694Jlv.A06 = true;
            c41694Jlv.A05.execute(c41694Jlv.A04);
        } else {
            if (pfZ != PfZ.None || this.A0L == null) {
                Integer num2 = this.A0K;
                if (num2 == C0RG.A00 || num2 == C0RG.A0C) {
                    C41694Jlv c41694Jlv2 = this.A0B;
                    c41694Jlv2.A06 = false;
                    c41694Jlv2.A03.A03();
                    num = C0RG.A0C;
                    this.A0K = num;
                }
                return;
            }
            C41694Jlv c41694Jlv3 = this.A0B;
            c41694Jlv3.A06 = false;
            c41694Jlv3.A03.A03();
            c41694Jlv3.A02(this.A0L);
        }
        num = C0RG.A00;
        this.A0K = num;
    }

    @Override // p000X.InterfaceC55903Rs5
    public void DAF(String str) throws Resources.NotFoundException {
        C41694Jlv c41694Jlv;
        EnumSet enumSetNoneOf;
        String strA0n;
        C24750yX.A0G(str, 0);
        this.A0K = C0RG.A01;
        ImmutableMap immutableMap = this.A0I;
        if (immutableMap != null) {
            C53433QHc c53433QHc = (C53433QHc) immutableMap.get(str);
            if (c53433QHc == null) {
                return;
            }
            c41694Jlv = this.A0B;
            C24750yX.A0G(this.A01, 0);
            if (c41694Jlv.A06) {
                return;
            }
            enumSetNoneOf = EnumSet.noneOf(EnumC39739Iu8.class);
            String str2 = c53433QHc.A01;
            if (str2 != null && str2.length() != 0) {
                enumSetNoneOf.add(EnumC39739Iu8.A03);
                C41694Jlv.A00(c41694Jlv, c53433QHc.A01);
            }
            if (c53433QHc.A00 != null) {
                enumSetNoneOf.add(EnumC39739Iu8.A02);
                C41694Jlv.A01(c41694Jlv, c53433QHc.A00);
            }
        } else {
            HT4 ht4 = (HT4) this.A0J.get(str);
            if (ht4 == null) {
                return;
            }
            c41694Jlv = this.A0B;
            C24750yX.A0G(this.A01, 0);
            if (c41694Jlv.A06) {
                return;
            }
            enumSetNoneOf = EnumSet.noneOf(EnumC39739Iu8.class);
            String strA0k = ht4.A0k();
            if (strA0k != null && strA0k.length() != 0) {
                enumSetNoneOf.add(EnumC39739Iu8.A03);
                C41694Jlv.A00(c41694Jlv, strA0k);
            }
            HT4 ht42 = (HT4) ht4.A0R(C58462jc.class, -1529203920);
            if (ht42 != null && (strA0n = ht42.A0n()) != null) {
                C41694Jlv.A01(c41694Jlv, strA0n);
                enumSetNoneOf.add(EnumC39739Iu8.A02);
            }
        }
        ExecutorService executorService = c41694Jlv.A05;
        C24750yX.A0F(enumSetNoneOf);
        executorService.execute(new RunnableC43015KUp(c41694Jlv, enumSetNoneOf));
    }

    @Override // p000X.InterfaceC55903Rs5
    public void DAG(String str) {
        this.A0K = AbstractC50866Og1.A0m(str);
        this.A0B.A02(str);
    }
}
