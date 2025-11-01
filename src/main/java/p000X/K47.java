package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* loaded from: classes8.dex */
public final class K47 implements OW7 {

    /* renamed from: $t */
    public final int f2358$t = 1;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public K47(OW7 ow7, C40290J8l c40290J8l, ImmutableList immutableList) {
        this.A02 = c40290J8l;
        this.A01 = ow7;
        this.A00 = immutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OW7
    public void C4T(MMH mmh) {
        if (this.f2358$t == 0) {
            C24750yX.A0G(mmh, 0);
            ((InterfaceC44414KwI) this.A01).BnD();
            return;
        }
        C24750yX.A0G(mmh, 0);
        C40290J8l c40290J8l = (C40290J8l) this.A02;
        ImmutableList immutableList = (ImmutableList) this.A00;
        synchronized (c40290J8l) {
            ARRequestAsset aRRequestAsset = (ARRequestAsset) immutableList.get(0);
            if (aRRequestAsset != null) {
                Map map = c40290J8l.A05;
                String str = aRRequestAsset.A02.A09;
                C24750yX.A0C(str);
                map.put(str, EnumC39817IvO.A04);
            }
        }
        ((OW7) this.A01).C4T(mmh);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OW7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        QJU qju;
        if (this.f2358$t != 0) {
            C40290J8l c40290J8l = (C40290J8l) this.A02;
            ImmutableList immutableList = (ImmutableList) this.A00;
            synchronized (c40290J8l) {
                ARRequestAsset aRRequestAsset = (ARRequestAsset) immutableList.get(0);
                if (aRRequestAsset != null) {
                    Map map = c40290J8l.A05;
                    String str = aRRequestAsset.A02.A09;
                    C24750yX.A0C(str);
                    map.put(str, EnumC39817IvO.A02);
                }
            }
            ((OW7) this.A01).onSuccess(obj);
            return;
        }
        C52788PtO c52788PtO = (C52788PtO) obj;
        if (c52788PtO != null && (qju = (QJU) this.A02) != null) {
            QJU qju2 = c52788PtO.A02;
            qju2.A03 = qju.A03;
            qju2.A02 = qju.A02;
            qju2.A00 = qju.A00;
            qju2.A01 = qju.A01;
        }
        ((InterfaceC44414KwI) this.A01).BnE();
        ((C51661OxE) this.A00).A0B(c52788PtO);
    }

    public K47(QJU qju, InterfaceC44414KwI interfaceC44414KwI, C51661OxE c51661OxE) {
        this.A02 = qju;
        this.A01 = interfaceC44414KwI;
        this.A00 = c51661OxE;
    }
}
